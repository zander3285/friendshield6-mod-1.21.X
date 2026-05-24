package net._zander46_.friendshield.mixin;

import net._zander46_.friendshield.FriendShield;
import net._zander46_.friendshield.ModCommandManager;
import net._zander46_.friendshield.misc.EnderChestDetector;
import net._zander46_.friendshield.misc.VpnHelper;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.EnderChestBlockEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.inventory.EnderChestInventory;
import net.minecraft.inventory.Inventory;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.screen.PlayerScreenHandler;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Objects;

@Mixin(Slot.class)
public abstract class SlotMixin {

    @Shadow @Final public Inventory inventory;

    @Inject(method = "canInsert", at = @At("HEAD"), cancellable = true)
    private void blockEnderChestInsertion(ItemStack stack, CallbackInfoReturnable<Boolean> cir) {

        // 1. Используем твой мощный детектор.
        // Если это не эндер-сундук, нам не нужно ничего блокировать.
        if (!EnderChestDetector.isEnderChest(this.inventory)) {
            return;
        }

        // 2. Если предмет НЕ запрещен — разрешаем (return).
        if (!isForbidden(stack)) {
            return;
        }

        // 3. Предмет ЗАПРЕЩЕН, а это Эндер-сундук. Теперь проверяем VPN.
        // Мы все еще используем Accessor, чтобы получить доступ к активному блоку.
        if (this.inventory instanceof EnderChestInventory echestInv) {
            EnderChestBlockEntity be = ((EnderChestInventoryAccessor) echestInv).getActiveBlockEntity();

            // Если мы на клиенте и BE == null (информация не дошла),
            // или если мы просто не можем найти блок — ЗАПРЕЩАЕМ.
            // Это "безопасный" возврат: лучше запретить, чем позволить прыгнуть.
            if (be == null) {
                cir.setReturnValue(false);
                return;
            }

            // Проверяем VPN через твой хелпер.
            // Так как и сервер, и клиент видят мир, этот метод должен быть синхронизирован.
            if (VpnHelper.isVpnNearby(be.getWorld(), be.getPos())) {
                return; // VPN найден — разрешаем.
            }
        }

        // 4. Если дошли сюда, значит VPN не найден или что-то пошло не так.
        // Запрещаем. Теперь и клиент, и сервер вернут false, "прыжка" не будет.
        cir.setReturnValue(false);
    }

    @Unique
    private boolean isForbidden(ItemStack stack) {
        if (stack == null || stack.isEmpty()) return false;

        return ((stack.isOf(Items.ELYTRA) && ModCommandManager.isBannedElytraMixinEnabled()) ||
                (stack.isOf(Items.GOLDEN_APPLE) && ModCommandManager.isBannedGApplesMixinEnabled()))
                && ModCommandManager.isBannedEchestMixinEnabled();
    }
}
