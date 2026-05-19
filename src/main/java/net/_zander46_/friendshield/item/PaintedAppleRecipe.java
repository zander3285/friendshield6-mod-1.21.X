package net._zander46_.friendshield.item;

import net._zander46_.friendshield.FriendShield;
import net._zander46_.friendshield.ModCommandManager;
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

        // Центральный слот (индекс 4 при 3х3) должен быть яблоком
        if (!input.getStackInSlot(4).isOf(Items.APPLE)) return false;

        // Остальные слоты должны быть золотыми слитками
        for (int i = 0; i < input.size(); i++) {
            if (i == 4) continue;
            if (!input.getStackInSlot(i).isOf(Items.GOLD_INGOT)) return false;
        }

        // РЕЦЕПТ СРАБАТЫВАЕТ ТОЛЬКО ЕСЛИ ГЕЙМРУЛ = TRUE
        return ModCommandManager.isBannedGApplesMixinEnabled();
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