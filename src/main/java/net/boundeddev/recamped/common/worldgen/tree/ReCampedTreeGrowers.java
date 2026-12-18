package net.boundeddev.recamped.common.worldgen.tree;

import net.boundeddev.recamped.ReCamped;
import net.boundeddev.recamped.common.worldgen.RCPConfiguredFeatures;
import net.minecraft.world.level.block.grower.TreeGrower;

import java.util.Optional;

public class ReCampedTreeGrowers {
    public static final TreeGrower ASPEN = new TreeGrower(ReCamped.MOD_ID + ":aspen",
            Optional.empty(), Optional.of(RCPConfiguredFeatures.ASPEN_KEY), Optional.empty());
    public static final TreeGrower RED_OAK = new TreeGrower(ReCamped.MOD_ID + ":red_oak",
            Optional.empty(), Optional.of(RCPConfiguredFeatures.RED_OAK_KEY), Optional.empty());
    public static final TreeGrower AUTUMN_OAK = new TreeGrower(ReCamped.MOD_ID + ":autumn_oak",
            Optional.empty(), Optional.of(RCPConfiguredFeatures.AUTUMN_OAK_KEY), Optional.empty());
    public static final TreeGrower GOLDEN_BIRCH = new TreeGrower(ReCamped.MOD_ID + ":golden_birch",
            Optional.empty(), Optional.of(RCPConfiguredFeatures.GOLDEN_BIRCH_KEY), Optional.empty());
    public static final TreeGrower HUGE_OAK = new TreeGrower(ReCamped.MOD_ID + ":huge_oak",
            Optional.empty(), Optional.of(RCPConfiguredFeatures.HUGE_OAK_KEY), Optional.empty());
    public static final TreeGrower LAVENDER_PINE = new TreeGrower(ReCamped.MOD_ID + ":lavender_pine",
            Optional.empty(), Optional.of(RCPConfiguredFeatures.LAVENDER_PINE_KEY), Optional.empty());

/**
    public static final TreeGrower GOLDEN_BIRCH = new TreeGrower(Camped.MOD_ID + ":golden_birch",
            Optional.empty(), Optional.of(CPConfiguredFeatures.GOLDEN_BIRCH_KEY), Optional.empty());
    public static final TreeGrower DARK_GOLDEN_BIRCH = new TreeGrower(Camped.MOD_ID + ":dark_golden_birch",
            Optional.empty(), Optional.of(CPConfiguredFeatures.DARK_GOLDEN_BIRCH_KEY), Optional.empty());
**/

/**
    public static final TreeGrower GOLDEN_BIRCH = new TreeGrower(
            "golden_birch",
            0.5f, // 0.1f for 10% and 0.5f for 50% chance to grow into the secondary tree instead of the primary
            Optional.empty(), // mega tree
            Optional.empty(), // secondary mega tree
            Optional.of(CPConfiguredFeatures.GOLDEN_BIRCH_KEY), // primary tree
            Optional.empty(), // secondary flowers
            Optional.of(CPConfiguredFeatures.DARK_GOLDEN_BIRCH_KEY), // secondary tree
            Optional.empty()  // flowers
    );
**/
}
