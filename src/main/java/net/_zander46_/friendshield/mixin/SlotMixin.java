package net._zander46_.friendshield.mixin;

import net._zander46_.friendshield.ModCommandManager;
import net.minecraft.inventory.EnderChestInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.screen.slot.Slot;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Slot.class)
public class SlotMixin {

    @Inject(method = "canInsert", at = @At("HEAD"), cancellable = true)
    private void onInsertToSlot(ItemStack stack, CallbackInfoReturnable<Boolean> cir) {
        Slot slot = (Slot) (Object) this;

        // Проверяем, принадлежит ли этот слот инвентарю Эндер-сундука
        if (slot.inventory instanceof EnderChestInventory) {
            // Если игрок пытается положить Элитру или Золотые Яблоки
            if (((
                    stack.isOf(Items.ELYTRA) && ModCommandManager.isBannedElytraMixinEnabled()) ||
                    (stack.isOf(Items.GOLDEN_APPLE) && ModCommandManager.isBannedGApplesMixinEnabled()))
                    && ModCommandManager.isBannedEchestMixinEnabled()) {
                cir.setReturnValue(false); // Запрещаем класть предмет в этот слот
            }
        }
    }
}
