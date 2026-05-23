package net._zander46_.friendshield.mixin;

import net._zander46_.friendshield.ModCommandManager;
import net._zander46_.friendshield.misc.EnderChestDetector;
import net.minecraft.inventory.Inventory;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.screen.slot.Slot;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Slot.class)
public abstract class SlotMixin {

    @Shadow @Final public Inventory inventory;
    
    @Unique
    private boolean isForbidden(ItemStack stack) {
        if (stack == null || stack.isEmpty()) return false;

        return ((
                stack.isOf(Items.ELYTRA) && ModCommandManager.isBannedElytraMixinEnabled()) ||
                (stack.isOf(Items.GOLDEN_APPLE) && ModCommandManager.isBannedGApplesMixinEnabled()))
                && ModCommandManager.isBannedEchestMixinEnabled(); // Запрещаем класть предмет в этот слот
    }

    @Inject(method = "canInsert", at = @At("HEAD"), cancellable = true)
    private void blockEnderChestInsertion(ItemStack stack, CallbackInfoReturnable<Boolean> cir) {
        // Если это Эндер-сундук (и на клиенте, и на сервере теперь определяется верно)
        if (EnderChestDetector.isEnderChest(this.inventory)) {
            // И если предмет запрещен
            if (isForbidden(stack)) {
                // Жестко отменяем вставку
                cir.setReturnValue(false);
            }
        }
    }
}
