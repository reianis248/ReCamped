package net.boundeddev.recamped.common.datagen;

import net.boundeddev.recamped.ReCamped;
import net.boundeddev.recamped.common.block.ReCampedBlocks;
import net.boundeddev.recamped.common.block.ReCampedNaturalBlocks;
import net.boundeddev.recamped.common.item.ReCampedFood;
import net.boundeddev.recamped.common.utility.RCPTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.*;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.AbstractCookingRecipe;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.SmeltingRecipe;
import net.minecraft.world.level.ItemLike;
import net.neoforged.neoforge.common.conditions.IConditionBuilder;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public class RCPRecipeProvider extends RecipeProvider implements IConditionBuilder {
    public RCPRecipeProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }

    @Override
    protected void buildRecipes(RecipeOutput recipeOutput) {
        List<ItemLike> BEAR_COOKABLES = List.of(
                ReCampedFood.BEAR);
        List<ItemLike> FOX_COOKABLES = List.of(
                ReCampedFood.FOX);

        simpleCooking(recipeOutput, BEAR_COOKABLES, RecipeCategory.FOOD, ReCampedFood.COOKED_BEAR.get(),
                0.25f, 150, "cooked_bear");
        simpleCooking(recipeOutput, FOX_COOKABLES, RecipeCategory.FOOD, ReCampedFood.COOKED_FOX.get(),
                0.25f, 150, "cooked_fox");


        ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, ReCampedBlocks.LAVENDER_PINE_PLANKS, 4)
                .requires(RCPTags.Items.LAVENDER_PINE_WOOD)
                .unlockedBy("has_lavender_pine_wood", has(RCPTags.Items.LAVENDER_PINE_WOOD))
                .save(recipeOutput);
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ReCampedBlocks.LAVENDER_PINE_STAIRS, 4)
                .pattern("#  ")
                .pattern("## ")
                .pattern("###")
                .define('#', Ingredient.of(ReCampedBlocks.LAVENDER_PINE_PLANKS))
                .unlockedBy("has_lavender_pine_planks", has(ReCampedBlocks.LAVENDER_PINE_PLANKS))
                .save(recipeOutput);
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ReCampedBlocks.LAVENDER_PINE_SLAB, 6)
                .pattern("   ")
                .pattern("   ")
                .pattern("###")
                .define('#', Ingredient.of(ReCampedBlocks.LAVENDER_PINE_PLANKS))
                .unlockedBy("has_lavender_pine_planks", has(ReCampedBlocks.LAVENDER_PINE_PLANKS))
                .save(recipeOutput);
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ReCampedBlocks.LAVENDER_PINE_FENCE, 3)
                .pattern("   ")
                .pattern("#/#")
                .pattern("#/#")
                .define('#', Ingredient.of(ReCampedBlocks.LAVENDER_PINE_PLANKS))
                .define('/', Ingredient.of(Items.STICK))
                .unlockedBy("has_lavender_pine_planks", has(ReCampedBlocks.LAVENDER_PINE_PLANKS))
                .unlockedBy("has_stick", has(Items.STICK))
                .save(recipeOutput);
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ReCampedBlocks.LAVENDER_PINE_FENCE_GATE)
                .pattern("   ")
                .pattern("/#/")
                .pattern("/#/")
                .define('#', Ingredient.of(ReCampedBlocks.LAVENDER_PINE_PLANKS))
                .define('/', Ingredient.of(Items.STICK))
                .unlockedBy("has_lavender_pine_planks", has(ReCampedBlocks.LAVENDER_PINE_PLANKS))
                .unlockedBy("has_stick", has(Items.STICK))
                .save(recipeOutput);
        ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, ReCampedBlocks.LAVENDER_PINE_BUTTON)
                .requires(ReCampedBlocks.LAVENDER_PINE_PLANKS)
                .unlockedBy("has_lavender_pine_planks", has(ReCampedBlocks.LAVENDER_PINE_PLANKS))
                .save(recipeOutput);
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ReCampedBlocks.LAVENDER_PINE_PRESSURE_PLATE)
                .pattern("   ")
                .pattern("   ")
                .pattern("## ")
                .define('#', Ingredient.of(ReCampedBlocks.LAVENDER_PINE_PLANKS))
                .unlockedBy("has_lavender_pine_pressure_plate", has(ReCampedBlocks.LAVENDER_PINE_PLANKS))
                .save(recipeOutput);
    }

    protected static void simpleCooking(RecipeOutput recipeOutput, List<ItemLike> pIngredients, RecipeCategory pCategory, ItemLike pResult,
                                      float pExperience, int pCookingTIme, String pGroup) {
        oreCooking(recipeOutput, RecipeSerializer.SMELTING_RECIPE, SmeltingRecipe::new, pIngredients, pCategory, pResult,
                pExperience, pCookingTIme, pGroup, "_from_smelting");
    }

    protected static <T extends AbstractCookingRecipe> void extraSimpleCooking(RecipeOutput recipeOutput, RecipeSerializer<T> pCookingSerializer, AbstractCookingRecipe.Factory<T> factory, List<ItemLike> pIngredients, RecipeCategory pCategory, ItemLike pResult, float pExperience, int pCookingTime, String pGroup, String pRecipeName) {
        for (ItemLike itemlike : pIngredients) {
            SimpleCookingRecipeBuilder.generic(Ingredient.of(itemlike), pCategory, pResult, pExperience, pCookingTime, pCookingSerializer, factory).group(pGroup).unlockedBy(getHasName(itemlike), has(itemlike))
                    .save(recipeOutput, ReCamped.MOD_ID + ":" + getItemName(pResult) + pRecipeName + "_" + getItemName(itemlike));
        }
    }
}
