package net._zander46_.friendshield.entity.goal;


import net._zander46_.friendshield.entity.custom.RknChanEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.goal.Goal;

import java.util.EnumSet;

public class RknChanBossGoal extends Goal {
    private final RknChanEntity boss;
    private int attackCooldown = 0;

    public RknChanBossGoal(RknChanEntity boss) {
        this.boss = boss;
        this.setControls(EnumSet.of(Goal.Control.MOVE, Goal.Control.LOOK));
    }

    @Override
    public boolean canStart() {
        LivingEntity target = this.boss.getTarget();
        return target != null && target.isAlive();
    }

    @Override
    public void start() {
        this.attackCooldown = 20; // Задержка перед первой атакой
    }

    @Override
    public void stop() {
        this.boss.setAttackState(0);
    }

    @Override
    public void tick() {
        LivingEntity target = this.boss.getTarget();
        if (target == null) return;

        this.boss.getLookControl().lookAt(target, 30.0F, 30.0F);

        // Движение к цели, если босс сейчас не атакует
        if (this.boss.getAttackState() == 0) {
            this.boss.getNavigation().startMovingTo(target, 0.7);

            if (this.attackCooldown > 0) {
                this.attackCooldown--;
                return;
            }

            double distance = this.boss.squaredDistanceTo(target);

            // Если игрок достаточно близко (в радиусе ~6 блоков)
            if (distance < 36.0) {
                this.boss.getNavigation().stop(); // Останавливаемся для удара

                // Рандомизатор атак (от 1 до 4)
                int randomAttack = this.boss.getRandom().nextBetween(1, 4);
                this.boss.setAttackState(randomAttack);

                // Устанавливаем кулдаун (пока атака не завершится, этот Goal будет просто ждать)
                this.attackCooldown = 40; // Пауза после завершения атаки
            }
        } else {
            // Если атака идет, стоим на месте (или можно медленно идти, убрав эту строку)
            this.boss.getNavigation().stop();
        }
    }
}
