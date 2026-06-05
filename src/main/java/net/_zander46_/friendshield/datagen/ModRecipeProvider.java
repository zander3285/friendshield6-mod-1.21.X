package net._zander46_.friendshield.datagen;


import net._zander46_.friendshield.block.ModBlocks;
import net._zander46_.friendshield.item.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.block.Blocks;
import net.minecraft.data.recipe.RecipeExporter;
import net.minecraft.data.recipe.RecipeGenerator;
import net.minecraft.item.Items;
import net.minecraft.recipe.book.RecipeCategory;
import net.minecraft.registry.RegistryWrapper;

import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends FabricRecipeProvider {
    public ModRecipeProvider(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected RecipeGenerator getRecipeGenerator(RegistryWrapper.WrapperLookup wrapperLookup, RecipeExporter recipeExporter) {
        return new RecipeGenerator(wrapperLookup, recipeExporter) {
            @Override
            public void generate() {
                createShaped(RecipeCategory.MISC, ModItems.WOODEN_ELYTRA)
                        .pattern("FBF")
                        .pattern("BSB")
                        .pattern("BSB")
                        .input('B', Blocks.BIRCH_LOG)
                        .input('F', Items.FEATHER)
                        .input('S', Items.STRING)
                        .criterion(hasItem(Items.ELYTRA), conditionsFromItem(Items.ELYTRA))
                        .offerTo(exporter);
            }
        };
    }


    @Override
    public String getName() {
        return "FriendShield Recipes";
    }
}
