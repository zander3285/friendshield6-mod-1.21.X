package net._zander46_.friendshield.mixin;

import net._zander46_.friendshield.block.ModBlocks;
import net._zander46_.friendshield.misc.IFurnaceBoostable;
import net.minecraft.block.BlockState;
import net.minecraft.block.entity.AbstractFurnaceBlockEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AbstractFurnaceBlockEntity.class)
public abstract class AbstractFurnaceBlockEntityMixin implements IFurnaceBoostable {

    @Unique
    private boolean isVpnAbsent = true;
    @Unique private int checkTimer = 0;

    // Реализация интерфейса
    @Override public boolean friendshield$isVpnAbsent() { return this.isVpnAbsent; }
    @Override public void friendshield$setVpnAbsent(boolean b) { this.isVpnAbsent = b; }
    @Override public int friendshield$getCheckTimer() { return this.checkTimer; }
    @Override public void friendshield$setCheckTimer(int t) { this.checkTimer = t; }

    // Внедряемся в тики печки
    @Inject(method = "tick", at = @At("HEAD"))
    private static void onTick(ServerWorld world, BlockPos pos, BlockState state, AbstractFurnaceBlockEntity blockEntity, CallbackInfo ci) {
        if (world.isClient()) return; // Только на сервере

        // Кастим текущую печку к нашему интерфейсу
        IFurnaceBoostable boostable = (IFurnaceBoostable) blockEntity;

        boostable.friendshield$setCheckTimer(boostable.friendshield$getCheckTimer() - 1);
        if (boostable.friendshield$getCheckTimer() <= 0) {
            boostable.friendshield$setCheckTimer(100); // Проверка раз в 5 секунд (100 тиков)
            boostable.friendshield$setVpnAbsent(checkForVpnBlock(world, pos));
        }
    }

    @Unique
    private static boolean checkForVpnBlock(World world, BlockPos pos) {
        int radius = 20;
        BlockPos start = pos.add(-radius, -radius, -radius);
        BlockPos end = pos.add(radius, radius, radius);

        for (BlockPos currentPos : BlockPos.iterate(start, end)) {
            if (world.getBlockState(currentPos).isOf(ModBlocks.VPN_BLOCK)) {
                return false;
            }
        }
        return true;
    }
}
