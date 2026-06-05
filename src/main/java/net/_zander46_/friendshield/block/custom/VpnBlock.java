package net._zander46_.friendshield.block.custom;

import com.mojang.serialization.MapCodec;
import net._zander46_.friendshield.block.entity.ModBlockEntities;
import net._zander46_.friendshield.block.entity.custom.VpnBlockEntity;
import net.minecraft.block.*;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.BlockEntityTicker;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.client.sound.Sound;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.network.packet.s2c.play.ParticleS2CPacket;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.EnumProperty;
import net.minecraft.util.ActionResult;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;
import org.jspecify.annotations.Nullable;

public class VpnBlock extends BlockWithEntity implements BlockEntityProvider {
    public static final EnumProperty<Direction> FACING = HorizontalFacingBlock.FACING;

    private static final VoxelShape SHAPE =
            Block.createCuboidShape(0, 0, 0, 16, 18, 16);

    public static final MapCodec<VpnBlock> CODEC = VpnBlock.createCodec(VpnBlock::new);

    public VpnBlock(Settings settings) {
        super(settings);
    }

    @Override
    protected MapCodec<? extends BlockWithEntity> getCodec() {
        return CODEC;
    }

    @Override
    public @Nullable BlockEntity createBlockEntity(BlockPos pos, BlockState state) {
        return new VpnBlockEntity(pos, state);
    }

    @Override
    protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
        return SHAPE;
    }

    @Override
    protected BlockRenderType getRenderType(BlockState state) {
        return BlockRenderType.MODEL;
    }

    @Override
    public BlockState getPlacementState(ItemPlacementContext ctx) {
        return this.getDefaultState().with(FACING, ctx.getHorizontalPlayerFacing());
    }

    @Override
    protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
        builder.add(FACING);
    }

        @Override
    public @Nullable <T extends BlockEntity> BlockEntityTicker<T> getTicker(World world, BlockState state, BlockEntityType<T> type) {
        if(world.isClient()) return null;

        return validateTicker(type, ModBlockEntities.VPN_BE,
                (world1, pos, state1, blockEntity) -> blockEntity.tick(world1, pos, state1));
    }

    @Override
    protected ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, BlockHitResult hit) {

        // Проверяем, что мы на сервере и игрок является ServerPlayerEntity
        if (!world.isClient() && player instanceof ServerPlayerEntity serverPlayer) {

            double radius = 25.0;

            double cx = pos.getX() + 0.5;
            double cy = pos.getY() + 0.5;
            double cz = pos.getZ() + 0.5;

            double minX = cx - radius;
            double maxX = cx + radius;
            double minY = cy - radius;
            double maxY = cy + radius;
            double minZ = cz - radius;
            double maxZ = cz + radius;

            double step = 1.5;

            // 1. Рисуем 4 ребра, идущие вдоль оси X
            for (double x = minX; x <= maxX; x += step) {
                spawnForcedParticle(serverPlayer, x, minY, minZ);
                spawnForcedParticle(serverPlayer, x, maxY, minZ);
                spawnForcedParticle(serverPlayer, x, minY, maxZ);
                spawnForcedParticle(serverPlayer, x, maxY, maxZ);
            }

            // 2. Рисуем 4 ребра, идущие вдоль оси Y
            for (double y = minY; y <= maxY; y += step) {
                spawnForcedParticle(serverPlayer, minX, y, minZ);
                spawnForcedParticle(serverPlayer, maxX, y, minZ);
                spawnForcedParticle(serverPlayer, minX, y, maxZ);
                spawnForcedParticle(serverPlayer, maxX, y, maxZ);
            }

            // 3. Рисуем 4 ребра, идущие вдоль оси Z
            for (double z = minZ; z <= maxZ; z += step) {
                spawnForcedParticle(serverPlayer, minX, minY, z);
                spawnForcedParticle(serverPlayer, maxX, minY, z);
                spawnForcedParticle(serverPlayer, minX, maxY, z);
                spawnForcedParticle(serverPlayer, maxX, maxY, z);
            }
        }
        world.playSound(null, pos, SoundEvents.BLOCK_NOTE_BLOCK_PLING.value(), SoundCategory.BLOCKS, 1.0f, 1.15f);
        return ActionResult.SUCCESS;
    }
    private void spawnForcedParticle(ServerPlayerEntity player, double x, double y, double z) {
        ParticleS2CPacket packet = new ParticleS2CPacket(
                ParticleTypes.END_ROD,
                true, // forceSpawn: игнорирует стандартные лимиты расстояния
                true, // important: минимизирует шанс того, что частица будет отброшена клиентом при лагах
                x, y, z,
                0f, 0f, 0f, // Отклонения (deltaX, deltaY, deltaZ)
                0f,         // Скорость
                1           // Количество
        );
        player.networkHandler.sendPacket(packet);
    }
}
