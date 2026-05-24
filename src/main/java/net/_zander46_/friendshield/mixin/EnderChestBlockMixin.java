package net._zander46_.friendshield.mixin;


import net._zander46_.friendshield.ModCommandManager;
import net._zander46_.friendshield.misc.EnderChestDelayManager;
import net._zander46_.friendshield.misc.VpnHelper;
import net.minecraft.block.BlockState;
import net.minecraft.block.EnderChestBlock;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.sound.SoundEvent;
import net.minecraft.text.Text;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Formatting;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(EnderChestBlock.class)
public class EnderChestBlockMixin {

    @Inject(method = "onUse", at = @At("HEAD"), cancellable = true)
    private void onUseEnderChest(BlockState state, World world, BlockPos pos, PlayerEntity player, BlockHitResult hit, CallbackInfoReturnable<ActionResult> cir) {
        if (!world.isClient() && player instanceof ServerPlayerEntity serverPlayer && ModCommandManager.isBannedEchestMixinEnabled()) {

            if(VpnHelper.isVpnNearby(world, pos)){return;}

            // Чтобы триггерилось только один раз (от основной руки)
            if (!EnderChestDelayManager.isWaiting(serverPlayer)) {
                EnderChestDelayManager.startDelay(serverPlayer, pos);

                // Первая секунда
                Text text = Text.literal("[РКН]: ").formatted(Formatting.RED)
                        .append(Text.literal("Соединение с защищенным шлюзом...").formatted(Formatting.WHITE));
                serverPlayer.sendMessage(text, true);
                // Возвращаем SUCCESS (или CONSUME), чтобы прекратить стандартное открытие интерфейса
                cir.setReturnValue(ActionResult.SUCCESS);
            }
            else {
            // Блокируем, если идет ожидание
                cir.setReturnValue(ActionResult.CONSUME);
            }
        }
    }
}