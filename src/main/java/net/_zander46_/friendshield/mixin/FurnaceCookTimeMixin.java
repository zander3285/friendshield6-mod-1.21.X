package net._zander46_.friendshield.mixin;

import net._zander46_.friendshield.ModCommandManager;
import net._zander46_.friendshield.misc.IFurnaceBoostable;
import net.minecraft.block.entity.AbstractFurnaceBlockEntity;
import net.minecraft.item.FuelRegistry;
import net.minecraft.item.ItemStack;
import net.minecraft.server.world.ServerWorld;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(AbstractFurnaceBlockEntity.class)
public class FurnaceCookTimeMixin {

    @Inject(method = "getCookTime", at = @At("RETURN"), cancellable = true)
    private static void onGetCookTime(ServerWorld world, AbstractFurnaceBlockEntity blockEntity, CallbackInfoReturnable<Integer> cir) {
        // Кастим к интерфейсу и проверяем кэш
        if (((IFurnaceBoostable) blockEntity).friendshield$isVpnAbsent() && ModCommandManager.isBannedFurnaceMixinEnabled()) {
            cir.setReturnValue((int) (cir.getReturnValue() * 1.3));
        }
    }

    @Inject(method = "getFuelTime", at = @At("RETURN"), cancellable = true)
    private void onGetFuelTime(FuelRegistry fuelRegistry, ItemStack stack, CallbackInfoReturnable<Integer> cir) {
        // Здесь используем this, так как метод не статический
        if (cir.getReturnValue() > 0 && ((IFurnaceBoostable) this).friendshield$isVpnAbsent() && ModCommandManager.isBannedFurnaceMixinEnabled()) {
            cir.setReturnValue((int) (cir.getReturnValue() * 1.3));
        }
    }
}
