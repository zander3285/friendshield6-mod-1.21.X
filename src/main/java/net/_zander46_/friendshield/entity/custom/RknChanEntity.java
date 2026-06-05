package net._zander46_.friendshield.entity.custom;

import net._zander46_.friendshield.FriendShield;
import net._zander46_.friendshield.entity.goal.RknChanBossGoal;
import net.minecraft.entity.AnimationState;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.SpawnReason;
import net.minecraft.entity.ai.goal.*;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.boss.BossBar;
import net.minecraft.entity.boss.ServerBossBar;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.mob.PhantomEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public class RknChanEntity extends HostileEntity{
    private static final TrackedData<Integer> ATTACK_STATE = DataTracker.registerData(RknChanEntity.class, TrackedDataHandlerRegistry.INTEGER);

    public final AnimationState idleAnimationState = new AnimationState();
    public final AnimationState walkingAnimationState = new AnimationState();
    public final AnimationState attackingAnimationState = new AnimationState();
    public final AnimationState slamingAnimationState = new AnimationState();
    public final AnimationState spiningAnimationState = new AnimationState();
    public final AnimationState summoningAnimationState = new AnimationState();
    private int idleAnimationTimeout = 0;
    private int prevAttackState = 0;
    public int attackTicks = 0;

    private int lagAbilityCooldown = 400; // Кулдаун "Лагов" (20 секунд)
    private int lagTimer = -1; // Таймер удержания лага (3 секунды)

    private int shuffleAbilityCooldown = 300; // Кулдаун перемешивания инвентаря (15 секунд)

    // Хранилище позиций игроков для атаки "Лаги"
    private final Map<UUID, PlayerSnapshot> lagSnapshots = new HashMap<>();

    // Удобная структура для хранения координат и направления взгляда
    private record PlayerSnapshot(double x, double y, double z, float yaw, float pitch) {}

    public RknChanEntity(EntityType<? extends HostileEntity> entityType, World world) {
        super(entityType, world);
    }
    @Override
    protected void initDataTracker(DataTracker.Builder builder) {
        super.initDataTracker(builder);
        builder.add(ATTACK_STATE, 0);
    }

    @Override
    protected void initGoals() {
        this.goalSelector.add(1, new SwimGoal(this));
        this.goalSelector.add(2, new RknChanBossGoal(this));
        this.targetSelector.add(1, new ActiveTargetGoal<>(this, PlayerEntity.class, true));
        this.goalSelector.add(3, new WanderAroundGoal(this, 0.7D));
        this.goalSelector.add(4, new LookAtEntityGoal(this, PlayerEntity.class, 4.0F));
        this.goalSelector.add(5, new LookAroundGoal(this));

    }

    public static DefaultAttributeContainer.Builder createAttributes() {
        return MobEntity.createMobAttributes()
                .add(EntityAttributes.MAX_HEALTH, 1024)
                .add(EntityAttributes.MOVEMENT_SPEED, 0.7)
                .add(EntityAttributes.ATTACK_DAMAGE, 20)
                .add(EntityAttributes.KNOCKBACK_RESISTANCE, 0.9)
                .add(EntityAttributes.ARMOR, 15);
    }
    public int getAttackState() {
        return this.dataTracker.get(ATTACK_STATE);
    }

    public void setAttackState(int state) {
        this.dataTracker.set(ATTACK_STATE, state);
    }

    private void setupAnimationStates() {
        // Логика ходьбы
        if (this.getVelocity().horizontalLengthSquared() > 0.0001) {
            this.walkingAnimationState.startIfNotRunning(this.age);
        } else {
            this.walkingAnimationState.stop();
        }

        // Логика Idle
        if (this.idleAnimationTimeout <= 0) {
            this.idleAnimationTimeout = 80;
            this.idleAnimationState.start(this.age);
        } else {
            --this.idleAnimationTimeout;
        }

        // Логика атак (срабатывает при изменении стейта)
        int currentState = this.getAttackState();
        if (currentState != prevAttackState) {
            this.attackingAnimationState.stop();
            this.slamingAnimationState.stop();
            this.spiningAnimationState.stop();
            this.summoningAnimationState.stop();

            switch (currentState) {
                case 1 -> this.attackingAnimationState.start(this.age);
                case 2 -> this.slamingAnimationState.start(this.age);
                case 3 -> this.spiningAnimationState.start(this.age);
                case 4 -> this.summoningAnimationState.start(this.age);
            }
            this.prevAttackState = currentState;
        }
    }

    @Override
    public void tick() {
        super.tick();

        if (this.getEntityWorld().isClient()) {
            this.setupAnimationStates();
        } else {

            // --- ЛОГИКА АТАКИ 1: ЛАГИ (RUBBERBAND) ---
            if (this.lagAbilityCooldown > 0) {
                this.lagAbilityCooldown--;
            } else if (this.lagTimer == -1) {
                // Запускаем начало лагов (запоминаем позиции)
                this.startLagAttack();
                this.lagTimer = 60; // Ждем 3 секунды (60 тиков)
                // Устанавливаем новый случайный кулдаун от 20 до 30 секунд
                this.lagAbilityCooldown = 400 + this.getRandom().nextInt(200);
            }

            // Если лаг запущен, отсчитываем 3 секунды
            if (this.lagTimer > 0) {
                this.lagTimer--;
                if (this.lagTimer == 0) {
                    // Время вышло - телепортируем обратно
                    this.executeLagTeleport();
                    this.lagTimer = -1; // Сбрасываем таймер
                }
            }

            // --- ЛОГИКА АТАКИ 2: ПУТАНИЦА В ИНВЕНТАРЕ ---
            if (this.shuffleAbilityCooldown > 0) {
                this.shuffleAbilityCooldown--;
            } else {
                this.executeShuffleAttack();
                // Новый кулдаун от 15 до 25 секунд
                this.shuffleAbilityCooldown = 300 + this.getRandom().nextInt(200);
            }

            //this.bossBar.setPercent(this.getHealth() / this.getMaxHealth());
            // СЕРВЕРНАЯ ЛОГИКА АТАК
            int state = getAttackState();
            if (state != 0) {
                attackTicks++;
                executeAttackEffects(state);
            } else {
                attackTicks = 0;
            }
        }
    }
    private void executeAttackEffects(int state) {
        switch (state) {
            case 1: // ATTACK
                if (attackTicks == 25) {
                    LivingEntity target = this.getTarget();
                    if (target != null && this.distanceTo(target) < 3.0f) {
                        this.tryAttack((ServerWorld) this.getEntityWorld(), target);
                    }
                    this.getEntityWorld().playSound(null, this.getX(), this.getY(), this.getZ(), SoundEvents.BLOCK_ANVIL_LAND, SoundCategory.HOSTILE, 1.0f, 0.8f);
                }
                if (attackTicks >= 50) this.setAttackState(0);
                break;

            case 2: // SLAM (Подкидывание)
                if (attackTicks == 30) {
                    List<LivingEntity> entities = this.getEntityWorld().getEntitiesByClass(LivingEntity.class, this.getBoundingBox().expand(5.0), e -> e != this);
                    for (LivingEntity e : entities) {
                        // Сначала наносим урон
                        e.damage((ServerWorld) this.getEntityWorld(),this.getDamageSources().mobAttack(this),5.0f);

                        // Устанавливаем вертикальную скорость напрямую
                        // Это игнорирует незеритовую броню
                        e.setVelocity(e.getVelocity().x, 1.2, e.getVelocity().z);

                        // Форсируем обновление на клиенте (исправленное написание)
                        e.velocityDirty = true;
                    }
                    this.getEntityWorld().playSound(null, this.getX(), this.getY(), this.getZ(), SoundEvents.ITEM_MACE_SMASH_GROUND_HEAVY, SoundCategory.HOSTILE, 1.0f, 1.0f);
                }
                if (attackTicks >= 60) this.setAttackState(0);
                break;

            case 3: // SPIN (Отталкивание)
                if (attackTicks == 25) {
                    List<LivingEntity> entities = this.getEntityWorld().getEntitiesByClass(LivingEntity.class, this.getBoundingBox().expand(6.0), e -> e != this);
                    for (LivingEntity e : entities) {
                        // Рассчитываем направление от босса к цели
                        Vec3d bounceDir = e.getEntityPos().subtract(this.getEntityPos()).normalize().multiply(4.0);

                        // Наносим урон ПЕРЕД импульсом
                        e.damage((ServerWorld) this.getEntityWorld(),this.getDamageSources().mobAttack(this), 20.0f);

                        // Устанавливаем скорость.
                        // Добавляем 0.5 к Y, чтобы "оторвать" игрока от земли и убрать трение
                        e.setVelocity(bounceDir.x, 0.5, bounceDir.z);

                        e.velocityDirty = true;

                    }
                    this.getEntityWorld().playSound(
                            null,
                            this.getX(),
                            this.getY(),
                            this.getZ(),
                            SoundEvents.ENTITY_IRON_GOLEM_ATTACK, // Тяжелый металлический удар
                            SoundCategory.HOSTILE,
                            1.2f,
                            0.5f // Очень низкий питч, чтобы звучало "массивно"
                    );
                }
                if (attackTicks >= 51) this.setAttackState(0);
                break;

            case 4: // SUMMON
                if (attackTicks == 60) {
                    if (this.getEntityWorld() instanceof ServerWorld serverWorld) {
                        for (int i = 0; i < 8; i++) {
                            double angle = i * (Math.PI / 4);
                            double x = this.getX() + Math.cos(angle) * 4.0;
                            double z = this.getZ() + Math.sin(angle) * 4.0;
                            double y = this.getY() + 6.0;
                            this.getEntityWorld().playSound(
                                    null,
                                    this.getX(),
                                    this.getY(),
                                    this.getZ(),
                                    SoundEvents.ENTITY_EVOKER_CAST_SPELL,
                                    SoundCategory.HOSTILE,
                                    1.0f, 1.0f // Немного ниже тон, чтобы звучало "тяжелее"
                            );
                            PhantomEntity phantom = EntityType.PHANTOM.create(serverWorld, SpawnReason.MOB_SUMMONED);
                            if (phantom != null) {
                                phantom.refreshPositionAndAngles(x, y, z, 0, 0);
                                if (this.getTarget() != null) phantom.setTarget(this.getTarget());
                                serverWorld.spawnEntity(phantom);
                            }
                        }
                    }
                }
                if (attackTicks >= 110) this.setAttackState(0);
                break;
        }
    }

    private void startLagAttack() {
        this.lagSnapshots.clear();
        List<ServerPlayerEntity> players = this.getEntityWorld().getEntitiesByClass(ServerPlayerEntity.class, this.getBoundingBox().expand(30.0), p -> p.isAlive() && !p.isCreative());

        for (ServerPlayerEntity player : players) {
            this.lagSnapshots.put(
                    player.getUuid(),
                    new PlayerSnapshot(player.getX(), player.getY(), player.getZ(), player.getYaw(), player.getPitch())
            );
            // Можно добавить звук глитча/ошибки:
            // this.getWorld().playSound(null, player.getBlockPos(), SoundEvents.BLOCK_GLASS_BREAK, SoundCategory.HOSTILE, 1.0f, 0.5f);
        }
    }

    private void executeLagTeleport() {
        ServerWorld serverWorld = (ServerWorld) this.getEntityWorld();

        for (Map.Entry<UUID, PlayerSnapshot> entry : this.lagSnapshots.entrySet()) {
            ServerPlayerEntity player = (ServerPlayerEntity) serverWorld.getPlayerByUuid(entry.getKey());

            if (player != null && player.isAlive()) {
                PlayerSnapshot snap = entry.getValue();

                // Телепортируем игрока (надежный способ для сервера)
                player.requestTeleport(snap.x(), snap.y(), snap.z());
                // Принудительно устанавливаем камеру
                player.networkHandler.requestTeleport(snap.x(), snap.y(), snap.z(), snap.yaw(), snap.pitch());
                player.velocityDirty = true;
                this.getEntityWorld().playSound(
                        null,
                        player.getX(),
                        player.getY(),
                        player.getZ(),
                        SoundEvents.ENTITY_SHULKER_TELEPORT,
                        SoundCategory.HOSTILE,
                        1.0f, // Громкость
                        2.0f  // Питч 2.0 сделает звук очень быстрым и "писклявым", что имитирует цифровой сбой
                );
            }
        }
        this.lagSnapshots.clear();
    }

    private void executeShuffleAttack() {
        List<ServerPlayerEntity> players = this.getEntityWorld().getEntitiesByClass(ServerPlayerEntity.class, this.getBoundingBox().expand(30.0), p -> p.isAlive() && !p.isCreative());

        for (ServerPlayerEntity player : players) {
            PlayerInventory inv = player.getInventory();
            int selectedSlot = inv.getSelectedSlot(); // Текущий слот в хотбаре (от 0 до 8)

            // Выбираем случайный слот из основного инвентаря (0-35).
            // Это не затронет броню (36-39) и левую руку (40).
            int randomSlot = this.getRandom().nextInt(36);

            if (selectedSlot != randomSlot) {
                ItemStack currentItem = inv.getStack(selectedSlot);
                ItemStack randomItem = inv.getStack(randomSlot);

                // Меняем их местами
                inv.setStack(selectedSlot, randomItem);
                inv.setStack(randomSlot, currentItem);

            }
        }
        this.getEntityWorld().playSound(
                null,
                this.getX(),
                this.getY(),
                this.getZ(),
                SoundEvents.ENTITY_PLAYER_TELEPORT,
                SoundCategory.HOSTILE,
                1.0f, 1.0f
        );
    }

    @Override
    public void writeData(WriteView view) {
        super.writeData(view);
    }

    @Override
    public void readData(ReadView view) {
        super.readData(view);
    }

    private final ServerBossBar bossBar = new ServerBossBar(
            this.getDisplayName(),
            BossBar.Color.BLUE,          // Цвет (RED, PINK, BLUE, GREEN, YELLOW, PURPLE, WHITE)
            BossBar.Style.PROGRESS      // Стиль (PROGRESS, NOTCHED_6, NOTCHED_10, NOTCHED_12, NOTCHED_20)
    );

    // Вызывается, когда игрок подходит близко и начинает видеть сущность
    @Override
    public void onStartedTrackingBy(ServerPlayerEntity player) {
        super.onStartedTrackingBy(player);
        this.bossBar.addPlayer(player); // Показываем боссбар игроку
    }

    // Вызывается, когда игрок уходит далеко или босс погибает
    @Override
    public void onStoppedTrackingBy(ServerPlayerEntity player) {
        super.onStoppedTrackingBy(player);
        this.bossBar.removePlayer(player); // Прячем боссбар от игрока
    }
    @Override
    protected void mobTick(ServerWorld world) {
        super.mobTick(world);

        // Вычисляем процент здоровья (текущее / максимальное) от 0.0f до 1.0f
        this.bossBar.setPercent(this.getHealth() / this.getMaxHealth());
    }
}

