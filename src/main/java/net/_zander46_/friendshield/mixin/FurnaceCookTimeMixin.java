package net._zander46_.friendshield.mixin;

import net._zander46_.friendshield.ModCommandManager;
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

    // Перехватываем статический метод получения времени готовки
    @Inject(method = "getCookTime", at = @At("RETURN"), cancellable = true)
    private static void onGetCookTime(ServerWorld world, AbstractFurnaceBlockEntity blockEntity, CallbackInfoReturnable<Integer> cir) {
        int originalCookTime = cir.getReturnValue();
        if (ModCommandManager.isBannedFurnaceMixinEnabled()) {
            // Возвращаем измененное в 2 раза значение
            cir.setReturnValue((int) (originalCookTime * 0.7));


        }

    }

    @Inject(method = "getFuelTime", at = @At("RETURN"), cancellable = true)
    private void onGetFuelTime(FuelRegistry fuelRegistry, ItemStack stack, CallbackInfoReturnable<Integer> cir) {
        int originalFuelTime = cir.getReturnValue();

        // Проверяем, что предмет вообще является топливом (чтобы не умножать 0)
        if (originalFuelTime > 0 && ModCommandManager.isBannedFurnaceMixinEnabled()) {
            cir.setReturnValue((int) (originalFuelTime * 0.7));
        }
    }
}
