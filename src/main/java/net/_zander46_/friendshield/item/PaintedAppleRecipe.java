package net._zander46_.friendshield.item;

import net._zander46_.friendshield.FriendShield;
import net._zander46_.friendshield.ModCommandManager;
import net._zander46_.friendshield.misc.CraftingTracker;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.recipe.RecipeSerializer;
import net.minecraft.recipe.SpecialCraftingRecipe;
import net.minecraft.recipe.book.CraftingRecipeCategory;
import net.minecraft.recipe.input.CraftingRecipeInput;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.world.World;

public class PaintedAppleRecipe extends SpecialCraftingRecipe {

    public PaintedAppleRecipe(CraftingRecipeCategory category) {
        super(category);
    }

    // Проверяем, выложена ли правильная сетка (форма золотого яблока)
    @Override
    public boolean matches(CraftingRecipeInput input, World world) {
        if (input.getWidth() != 3 || input.getHeight() != 3) return false;
        if (!input.getStackInSlot(4).isOf(Items.APPLE)) return false;

        for (int i = 0; i < input.getSize(); i++) {
            if (i == 4) continue;
            if (!input.getStackInSlot(i).isOf(Items.GOLD_INGOT)) return false;
        }

        // Если геймрул выключен, этот рецепт не работает
        if (!ModCommandManager.isBannedGApplesMixinEnabled()) return false;

        // Если VPN ЕСТЬ -> запрещаем этот рецепт (будет работать ванильный)
        if (CraftingTracker.isVpnActive()) {
            return false;
        }

        // Если VPN НЕТ -> разрешаем
        return true;
    }

    @Override
    public boolean fits(int width, int height) {
        return width >= 3 && height >= 3;
    }

    // Что выдавать в качестве результата
    @Override
    public ItemStack craft(CraftingRecipeInput input, RegistryWrapper.WrapperLookup registries) {
        // Замените на ваш предмет FriendShieldMod.PAINTED_APPLE
        return new ItemStack(ModItems.PAINTED_APPLE);
    }

    @Override
    public RecipeSerializer<? extends SpecialCraftingRecipe> getSerializer() {
        return FriendShield.PAINTED_APPLE_SERIALIZER;
    }
}
