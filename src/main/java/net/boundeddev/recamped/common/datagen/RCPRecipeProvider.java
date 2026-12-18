package net.boundeddev.recamped.common.datagen;

import net.boundeddev.recamped.common.block.ReCampedBlocks;
import net.boundeddev.recamped.common.block.ReCampedNaturalBlocks;
import net.boundeddev.recamped.common.utility.RCPTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.*;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.neoforged.neoforge.common.conditions.IConditionBuilder;

import java.util.concurrent.CompletableFuture;

public class RCPRecipeProvider extends RecipeProvider implements IConditionBuilder {
    public RCPRecipeProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }

    @Override
    protected void buildRecipes(RecipeOutput recipeOutput) {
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
}
