package net._zander46_.friendshield.mixin;

import net._zander46_.friendshield.ModCommandManager;
import net._zander46_.friendshield.item.ModItems;
import net._zander46_.friendshield.misc.CraftingTracker;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.recipe.ShapedRecipe;
import net.minecraft.recipe.input.CraftingRecipeInput;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ShapedRecipe.class)
public class ShapedRecipeMixin {

    @Inject(method = "matches(Lnet/minecraft/recipe/input/CraftingRecipeInput;Lnet/minecraft/world/World;)Z", at = @At("HEAD"), cancellable = true)
    private void disableVanillaGoldenApple(CraftingRecipeInput input, World world, CallbackInfoReturnable<Boolean> cir) {
        if (!ModCommandManager.isBannedGApplesMixinEnabled()) return;

        ShapedRecipe recipe = (ShapedRecipe) (Object) this;
        ItemStack resultStack = recipe.craft(input, world.getRegistryManager());

        if (resultStack.isOf(Items.GOLDEN_APPLE)) {
            // Если VPN НЕТ -> жестко запрещаем ванильный крафт
            if (!CraftingTracker.isVpnActive()) {
                cir.setReturnValue(false);
            }
        }
    }

    @Inject(method = "matches(Lnet/minecraft/recipe/input/CraftingRecipeInput;Lnet/minecraft/world/World;)Z", at = @At("HEAD"), cancellable = true)
    private void EnableCraftingWoodenElytra(CraftingRecipeInput input, World world, CallbackInfoReturnable<Boolean> cir) {

        ShapedRecipe recipe = (ShapedRecipe) (Object) this;
        ItemStack resultStack = recipe.craft(input, world.getRegistryManager());

        if (resultStack.isOf(ModItems.WOODEN_ELYTRA)) {
            if (!ModCommandManager.isBannedElytraMixinEnabled()) {
                cir.setReturnValue(false);
            }
        }
    }
}