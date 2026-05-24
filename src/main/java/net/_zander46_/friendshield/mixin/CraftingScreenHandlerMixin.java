package net._zander46_.friendshield.mixin;

import net._zander46_.friendshield.misc.CraftingTracker;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.inventory.CraftingResultInventory;
import net.minecraft.inventory.RecipeInputInventory;
import net.minecraft.recipe.CraftingRecipe;
import net.minecraft.recipe.RecipeEntry;
import net.minecraft.screen.CraftingScreenHandler;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.world.World;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(CraftingScreenHandler.class)
public abstract class CraftingScreenHandlerMixin {

    // Перехватываем момент ДО того, как игра начнет искать подходящий рецепт
    @Inject(method = "updateResult", at = @At("HEAD"))
    private static void onUpdateResultHead(ScreenHandler handler, ServerWorld world, PlayerEntity player, RecipeInputInventory craftingInventory, CraftingResultInventory resultInventory, @Nullable RecipeEntry<CraftingRecipe> recipe, CallbackInfo ci) {
        // Сохраняем мир и позицию игрока, который использует верстак
        CraftingTracker.setContext(world, player.getBlockPos());
    }

    // Очищаем данные СРАЗУ ПОСЛЕ того, как игра нашла рецепт
    @Inject(method = "updateResult", at = @At("RETURN"))
    private static void onUpdateResultTail(CallbackInfo ci) {
        CraftingTracker.clearContext();
    }
}