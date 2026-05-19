package net._zander46_.friendshield.mixin;

import net._zander46_.friendshield.ModCommandManager;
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
        ShapedRecipe recipe = (ShapedRecipe) (Object) this;

        ItemStack resultStack = recipe.craft(input, world.getRegistryManager());

        // Проверяем, является ли результат обычным Золотым Яблоком
        if (resultStack.isOf(Items.GOLDEN_APPLE)) {
            // Если наш геймрул включен -> запрещаем крафт обычного золотого яблока
            if (ModCommandManager.isBannedGApplesMixinEnabled()) {
                cir.setReturnValue(false);
            }
        }
    }
}