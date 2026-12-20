package net.boundeddev.recamped.common.datagen.lang;

import net.boundeddev.recamped.ReCamped;
import net.boundeddev.recamped.common.block.ReCampedBlocks;
import net.boundeddev.recamped.common.block.ReCampedNaturalBlocks;
import net.boundeddev.recamped.common.block.plant.ReCampedSaplingBlocks;
import net.boundeddev.recamped.common.item.ReCampedFood;
import net.boundeddev.recamped.common.item.ReCampedFruits;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.LanguageProvider;

public class RCPLanguageProviderEnglish extends LanguageProvider {
    public RCPLanguageProviderEnglish(PackOutput output, String locale) {
        super(output, ReCamped.MOD_ID, "en_us");
    }

    @Override protected void addTranslations() {
        add("creative.recamped.recamped", "ReCamped");

        add("biome.recamped.aspen_forest", "Aspen Forest");
        add("biome.recamped.red_oak_forest", "Red Oak Forest");
        add("biome.recamped.autumn_oak_forest", "Autumn Oak Forest");
        add("biome.recamped.golden_birch_forest", "Golden Birch Forest");
        add("biome.recamped.huge_oak_field", "Huge Oak Field");
        add("biome.recamped.lavender_pine_forest", "Lavender Pine Forest");

        add(ReCampedNaturalBlocks.ASPEN_LOG.get(), "Aspen Log");
        add(ReCampedNaturalBlocks.STRIPPED_ASPEN_LOG.get(), "Stripped Aspen Log");
        add(ReCampedNaturalBlocks.ASPEN_WOOD.get(), "Aspen Wood");
        add(ReCampedNaturalBlocks.STRIPPED_ASPEN_WOOD.get(), "Stripped Aspen Wood");

        add(ReCampedNaturalBlocks.LAVENDER_PINE_LOG.get(), "Lavender Pine Log");
        add(ReCampedNaturalBlocks.LAVENDER_PINE_WOOD.get(), "Lavender Pine Wood");
        add(ReCampedNaturalBlocks.STRIPPED_LAVENDER_PINE_LOG.get(), "Stripped Lavender Pine Log");
        add(ReCampedNaturalBlocks.STRIPPED_LAVENDER_PINE_WOOD.get(), "Stripped Lavender Pine Wood");
        add(ReCampedBlocks.LAVENDER_PINE_PLANKS.get(), "Lavender Pine Planks");
        add(ReCampedBlocks.LAVENDER_PINE_STAIRS.get(), "Lavender Pine Stairs");
        add(ReCampedBlocks.LAVENDER_PINE_SLAB.get(), "Lavender Pine Slab");
        add(ReCampedBlocks.LAVENDER_PINE_FENCE.get(), "Lavender Pine Fence");
        add(ReCampedBlocks.LAVENDER_PINE_FENCE_GATE.get(), "Lavender Pine Fence Gate");
        add(ReCampedBlocks.LAVENDER_PINE_PRESSURE_PLATE.get(), "Lavender Pine Pressure Plate");
        add(ReCampedBlocks.LAVENDER_PINE_BUTTON.get(), "Lavender Pine Button");


        add(ReCampedNaturalBlocks.RED_OAK_LEAVES.get(), "Red Oak Leaves");
        add(ReCampedNaturalBlocks.ORANGE_OAK_LEAVES.get(), "Orange Oak Leaves");
        add(ReCampedNaturalBlocks.YELLOW_OAK_LEAVES.get(), "Yellow Oak Leaves");
        add(ReCampedNaturalBlocks.GOLDEN_BIRCH_LEAVES.get(), "Golden Birch Leaves");
        add(ReCampedNaturalBlocks.DARK_GOLDEN_BIRCH_LEAVES.get(), "Dark Golden Birch Leaves");
        add(ReCampedNaturalBlocks.LAVENDER_PINE_LEAVES.get(), "Lavender Pine Leaves");


        add(ReCampedSaplingBlocks.ASPEN_SAPLING.get(), "Aspen Sapling");
        add(ReCampedSaplingBlocks.RED_OAK_SAPLING.get(), "Red Oak Sapling");
        add(ReCampedSaplingBlocks.AUTUMN_OAK_SAPLING.get(), "Autumn Oak Sapling");
        add(ReCampedSaplingBlocks.GOLDEN_BIRCH_SAPLING.get(), "Golden Birch Sapling");
        add(ReCampedSaplingBlocks.HUGE_OAK_SAPLING.get(), "Huge Oak Sapling");
        add(ReCampedSaplingBlocks.LAVENDER_PINE_SAPLING.get(), "Lavender Pine Sapling");


        add(ReCampedFood.BEAR.get(), "Raw Bear");
        add(ReCampedFood.COOKED_BEAR.get(), "Cooked Bear");
        add(ReCampedFood.FOX.get(), "Raw Bear");
        add(ReCampedFood.COOKED_FOX.get(), "Cooked Fox");
        add(ReCampedFruits.ORANGE.get(), "Orange");
        add(ReCampedFruits.TOMATO.get(), "Tomato");
        add(ReCampedFruits.CUCUMBER.get(), "Cucumber");
        add(ReCampedFruits.PLUM.get(), "Plum");
    }
}
