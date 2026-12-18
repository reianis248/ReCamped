package net.boundeddev.recamped.common.worldgen;

import net.boundeddev.recamped.ReCamped;
import net.boundeddev.recamped.common.block.ReCampedNaturalBlocks;
import net.boundeddev.recamped.common.init.ReCampedFeatures;
import net.boundeddev.recamped.common.utility.NbtTreeConfig;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.random.SimpleWeightedRandomList;
import net.minecraft.util.valueproviders.ConstantInt;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.TreeConfiguration;
import net.minecraft.world.level.levelgen.feature.featuresize.TwoLayersFeatureSize;
import net.minecraft.world.level.levelgen.feature.foliageplacers.BlobFoliagePlacer;
import net.minecraft.world.level.levelgen.feature.foliageplacers.MegaPineFoliagePlacer;
import net.minecraft.world.level.levelgen.feature.foliageplacers.PineFoliagePlacer;
import net.minecraft.world.level.levelgen.feature.foliageplacers.SpruceFoliagePlacer;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import net.minecraft.world.level.levelgen.feature.stateproviders.WeightedStateProvider;
import net.minecraft.world.level.levelgen.feature.trunkplacers.FancyTrunkPlacer;
import net.minecraft.world.level.levelgen.feature.trunkplacers.ForkingTrunkPlacer;
import net.minecraft.world.level.levelgen.feature.trunkplacers.GiantTrunkPlacer;
import net.minecraft.world.level.levelgen.feature.trunkplacers.StraightTrunkPlacer;

import java.util.List;


public class RCPConfiguredFeatures {
    public static final ResourceKey<ConfiguredFeature<?, ?>> ASPEN_KEY = registerKey("aspen");
    public static final ResourceKey<ConfiguredFeature<?, ?>> RED_OAK_KEY = registerKey("red_oak");
    public static final ResourceKey<ConfiguredFeature<?, ?>> AUTUMN_OAK_KEY = registerKey("autumn_oak");
    public static final ResourceKey<ConfiguredFeature<?, ?>> GOLDEN_BIRCH_KEY = registerKey("golden_birch");
//    public static final ResourceKey<ConfiguredFeature<?, ?>> DARK_GOLDEN_BIRCH_KEY = registerKey("dark_golden_birch");
//    public static final ResourceKey<ConfiguredFeature<?, ?>> HUGE_RED_OAK_KEY = registerKey("huge_red_oak");
//    public static final ResourceKey<ConfiguredFeature<?, ?>> HUGE_ORANGE_OAK_KEY = registerKey("huge_orange_oak");
//    public static final ResourceKey<ConfiguredFeature<?, ?>> HUGE_YELLOW_OAK_KEY = registerKey("huge_yellow_oak");
public static final ResourceKey<ConfiguredFeature<?, ?>> HUGE_OAK_KEY = registerKey("huge_oak");
    public static final ResourceKey<ConfiguredFeature<?, ?>> LAVENDER_PINE_KEY = registerKey("lavender_pine");

    public static final ResourceKey<ConfiguredFeature<?, ?>> CUSTOM_TREE_KEY =
            ResourceKey.create(Registries.CONFIGURED_FEATURE,
                    ResourceLocation.fromNamespaceAndPath(ReCamped.MOD_ID, "custom_tree"));


    public static void bootstrap(BootstrapContext<ConfiguredFeature<?, ?>> context) {

        SimpleWeightedRandomList.Builder<BlockState> autumnOakLeavesList = SimpleWeightedRandomList.builder();
        autumnOakLeavesList.add(ReCampedNaturalBlocks.ORANGE_OAK_LEAVES.get().defaultBlockState(), 1);
        autumnOakLeavesList.add(ReCampedNaturalBlocks.YELLOW_OAK_LEAVES.get().defaultBlockState(), 1);


        context.register(GOLDEN_BIRCH_KEY, new ConfiguredFeature<>(
                ReCampedFeatures.NBT_TREE.get(),
                new NbtTreeConfig(List.of(
                        ResourceLocation.fromNamespaceAndPath(ReCamped.MOD_ID, "birch_type/golden_birch"),
                        ResourceLocation.fromNamespaceAndPath(ReCamped.MOD_ID, "birch_type/dark_golden_birch")
                ))
        ));

        context.register(HUGE_OAK_KEY, new ConfiguredFeature<>(
                ReCampedFeatures.NBT_TREE.get(),
                new NbtTreeConfig(List.of(
                        ResourceLocation.fromNamespaceAndPath(ReCamped.MOD_ID, "huge_oak/huge_oak"),
                        ResourceLocation.fromNamespaceAndPath(ReCamped.MOD_ID, "huge_oak/huge_red_oak"),
                        ResourceLocation.fromNamespaceAndPath(ReCamped.MOD_ID, "huge_oak/huge_orange_oak"),
                        ResourceLocation.fromNamespaceAndPath(ReCamped.MOD_ID, "huge_oak/huge_yellow_oak")
                ))
        ));

        register(context, ASPEN_KEY, Feature.TREE, new TreeConfiguration.TreeConfigurationBuilder(
                BlockStateProvider.simple(ReCampedNaturalBlocks.ASPEN_LOG.get()),
                new StraightTrunkPlacer(8, 3, 2),

                BlockStateProvider.simple(ReCampedNaturalBlocks.ASPEN_LEAVES.get()),
                new PineFoliagePlacer(
                        ConstantInt.of(2),
                        ConstantInt.of(0),
                        ConstantInt.of(3)
                ),

                new TwoLayersFeatureSize(1, 0, 1)).ignoreVines().build()
        );
        register(context, RED_OAK_KEY, Feature.TREE, new TreeConfiguration.TreeConfigurationBuilder(
                BlockStateProvider.simple(Blocks.OAK_LOG),
                new StraightTrunkPlacer(4, 2, 0),

                BlockStateProvider.simple(ReCampedNaturalBlocks.RED_OAK_LEAVES.get()),
                new BlobFoliagePlacer(
                        ConstantInt.of(2),
                        ConstantInt.of(0),
                        3
                ),

                new TwoLayersFeatureSize(1, 0, 1)).ignoreVines().build()
        );
        register(context, AUTUMN_OAK_KEY, Feature.TREE, new TreeConfiguration.TreeConfigurationBuilder(
                BlockStateProvider.simple(Blocks.OAK_LOG),
                new ForkingTrunkPlacer(12, 2, 0),

                new WeightedStateProvider(autumnOakLeavesList.build()),
                new MegaPineFoliagePlacer(
                        ConstantInt.of(2),
                        ConstantInt.of(0),
                        ConstantInt.of(3)
                ),

                new TwoLayersFeatureSize(1, 0, 1)).ignoreVines().build()
        );
        register(context, LAVENDER_PINE_KEY, Feature.TREE, new TreeConfiguration.TreeConfigurationBuilder(
                BlockStateProvider.simple(ReCampedNaturalBlocks.LAVENDER_PINE_LOG.get()),
                new StraightTrunkPlacer(12, 2, 0),

                BlockStateProvider.simple(ReCampedNaturalBlocks.LAVENDER_PINE_LEAVES.get()),
                new SpruceFoliagePlacer(
                        ConstantInt.of(2), // Max radius: keeps the base slim (5x5 max width) instead of fat
                         ConstantInt.of(1), // Offset: adds a sharp 1-block leaf tip on top
                         ConstantInt.of(4)  // Bare trunk: leaves stretch all the way down to 4 blocks above ground
                ),

                new TwoLayersFeatureSize(1, 0, 1)).ignoreVines().build()
        );


//      Old Golden Birch
/**
        register(context, GOLDEN_BIRCH_KEY, Feature.TREE, new TreeConfiguration.TreeConfigurationBuilder(
                BlockStateProvider.simple(Blocks.BIRCH_LOG),
                new StraightTrunkPlacer(6, 2, 0),

                BlockStateProvider.simple(CampedNaturalBlocks.GOLDEN_BIRCH_LEAVES.get()),
                new PineFoliagePlacer(ConstantInt.of(2), ConstantInt.of(0), ConstantInt.of(3)),

                new TwoLayersFeatureSize(1, 2, 1)).ignoreVines().build()
        );
**/

//      Old Dark Golden Birch
/**
        register(context, DARK_GOLDEN_BIRCH_KEY, Feature.TREE, new TreeConfiguration.TreeConfigurationBuilder(
                BlockStateProvider.simple(Blocks.BIRCH_LOG),
                new StraightTrunkPlacer(6, 2, 0),

                BlockStateProvider.simple(CampedNaturalBlocks.DARK_GOLDEN_BIRCH_LEAVES.get()),
                new PineFoliagePlacer(ConstantInt.of(2), ConstantInt.of(0), ConstantInt.of(3)),

                new TwoLayersFeatureSize(1, 2, 1)).ignoreVines().build()
        );
**/
    }

    public static ResourceKey<ConfiguredFeature<?, ?>> registerKey(String name) {
        return ResourceKey.create(Registries.CONFIGURED_FEATURE, ResourceLocation.fromNamespaceAndPath(ReCamped.MOD_ID, name));
    }

    private static <FC extends FeatureConfiguration, F extends Feature<FC>> void register(BootstrapContext<ConfiguredFeature<?, ?>> context,
                                                                                          ResourceKey<ConfiguredFeature<?, ?>> key, F feature, FC configuration) {
        context.register(key, new ConfiguredFeature<>(feature, configuration));
    }
}
