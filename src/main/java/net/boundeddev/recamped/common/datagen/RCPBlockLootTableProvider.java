package net.boundeddev.recamped.common.datagen;

import net.boundeddev.recamped.common.block.ReCampedBlocks;
import net.boundeddev.recamped.common.block.ReCampedNaturalBlocks;
import net.boundeddev.recamped.common.block.ReCampedBaitCrate;
import net.boundeddev.recamped.common.block.plant.ReCampedSaplingBlocks;
import net.boundeddev.recamped.common.utility.RCPTags;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.TagEntry;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;

import java.util.Set;
import java.util.stream.Stream;

public class RCPBlockLootTableProvider extends BlockLootSubProvider {
    protected RCPBlockLootTableProvider(HolderLookup.Provider registries) {
        super(Set.of(), FeatureFlags.REGISTRY.allFlags(), registries);
    }

    @Override
    protected void generate() {

// Drops The Block Itself.
//        dropSelf(CaveMineralBlocks.EXAMPLE_BLOCK.get());


// Drops a Minimum to Maximum Amount of Item(s).
//        add(CaveMineralBlocks.TIDE_CRYSTAL_ORE.get(),
//                block -> createMultipleOreDrops(CaveMineralBlocks.TIDE_CRYSTAL_ORE.get(), CaveMineralItems.TIDE_CRYSTAL.get(), 1, 3));

// Drops ONE item from the specified Loot Table.
//        this.add(CampedBaitCrate.BASIC_BAIT_CRATE.get(),
//                block -> LootTable.lootTable().withPool(
//                        LootPool.lootPool()
//                                .setRolls(ConstantValue.exactly(1.0F))
//                                .add(TagEntry.expandTag(CPTags.Items.COMMON_BAIT))));

// Drops a Random Amount of an item from the specified Loot Table.
//        this.add(CampedBaitCrate.BASIC_BAIT_CRATE.get(),
//                block -> LootTable.lootTable().withPool(
//                        LootPool.lootPool()
//                                .setRolls(UniformGenerator.between(1.0F, 5.0f))
//                                .add(TagEntry.expandTag(CPTags.Items.COMMON_BAIT))));


        add(ReCampedBaitCrate.WOODEN_BAIT_CRATE.get(),
                block -> LootTable.lootTable().withPool(
                        LootPool.lootPool()
                                .setRolls(UniformGenerator.between(1.0F, 5.0F))
                                .add(TagEntry.expandTag(RCPTags.Items.COMMON_BAIT).setWeight(85))
                                .add(TagEntry.expandTag(RCPTags.Items.RARE_BAIT).setWeight(15))));
        add(ReCampedBaitCrate.STONE_BAIT_CRATE.get(),
                block -> LootTable.lootTable().withPool(
                        LootPool.lootPool()
                                .setRolls(UniformGenerator.between(1.0F, 3.0F))
                                .add(TagEntry.expandTag(RCPTags.Items.COMMON_BAIT).setWeight(20))
                                .add(TagEntry.expandTag(RCPTags.Items.RARE_BAIT).setWeight(80))
                ));


        dropSelf(ReCampedNaturalBlocks.ASPEN_LOG.get());
        dropSelf(ReCampedNaturalBlocks.ASPEN_WOOD.get());
        dropSelf(ReCampedNaturalBlocks.STRIPPED_ASPEN_LOG.get());
        dropSelf(ReCampedNaturalBlocks.STRIPPED_ASPEN_WOOD.get());

        dropSelf(ReCampedNaturalBlocks.LAVENDER_PINE_LOG.get());
        dropSelf(ReCampedNaturalBlocks.LAVENDER_PINE_WOOD.get());
        dropSelf(ReCampedNaturalBlocks.STRIPPED_LAVENDER_PINE_LOG.get());
        dropSelf(ReCampedNaturalBlocks.STRIPPED_LAVENDER_PINE_WOOD.get());


        dropSelf(ReCampedSaplingBlocks.ASPEN_SAPLING.get());
        dropSelf(ReCampedSaplingBlocks.RED_OAK_SAPLING.get());
        dropSelf(ReCampedSaplingBlocks.AUTUMN_OAK_SAPLING.get());
        dropSelf(ReCampedSaplingBlocks.GOLDEN_BIRCH_SAPLING.get());
        dropSelf(ReCampedSaplingBlocks.HUGE_OAK_SAPLING.get());
        dropSelf(ReCampedSaplingBlocks.LAVENDER_PINE_SAPLING.get());


        dropSelf((ReCampedBlocks.ASPEN_PLANKS.get()));
        dropSelf((ReCampedBlocks.ASPEN_STAIRS.get()));
        add(ReCampedBlocks.ASPEN_SLAB.get(),
                block -> createSlabItemTable(ReCampedBlocks.ASPEN_SLAB.get()));
        dropSelf((ReCampedBlocks.ASPEN_FENCE.get()));
        dropSelf((ReCampedBlocks.ASPEN_FENCE_GATE.get()));
        dropSelf((ReCampedBlocks.ASPEN_PRESSURE_PLATE.get()));
        dropSelf((ReCampedBlocks.ASPEN_BUTTON.get()));
        dropSelf((ReCampedBlocks.ASPEN_DOOR.get()));
        dropSelf((ReCampedBlocks.ASPEN_TRAPDOOR.get()));

        dropSelf((ReCampedBlocks.LAVENDER_PINE_PLANKS.get()));
        dropSelf((ReCampedBlocks.LAVENDER_PINE_STAIRS.get()));
        add(ReCampedBlocks.LAVENDER_PINE_SLAB.get(),
                block -> createSlabItemTable(ReCampedBlocks.LAVENDER_PINE_SLAB.get()));
        dropSelf((ReCampedBlocks.LAVENDER_PINE_FENCE.get()));
        dropSelf((ReCampedBlocks.LAVENDER_PINE_FENCE_GATE.get()));
        dropSelf((ReCampedBlocks.LAVENDER_PINE_PRESSURE_PLATE.get()));
        dropSelf((ReCampedBlocks.LAVENDER_PINE_BUTTON.get()));


        add(ReCampedNaturalBlocks.ORANGE_OAK_LEAVES.get(), block ->
                createOakLeavesDrops(block, ReCampedSaplingBlocks.AUTUMN_OAK_SAPLING.get(), NORMAL_LEAVES_SAPLING_CHANCES));
        add(ReCampedNaturalBlocks.YELLOW_OAK_LEAVES.get(), block ->
                createOakLeavesDrops(block, ReCampedSaplingBlocks.AUTUMN_OAK_SAPLING.get(), NORMAL_LEAVES_SAPLING_CHANCES));

        add(ReCampedNaturalBlocks.GOLDEN_BIRCH_LEAVES.get(), block ->
                createLeavesDrops(block, ReCampedSaplingBlocks.GOLDEN_BIRCH_SAPLING.get(), NORMAL_LEAVES_SAPLING_CHANCES));
        add(ReCampedNaturalBlocks.DARK_GOLDEN_BIRCH_LEAVES.get(), block ->
                createLeavesDrops(block, ReCampedSaplingBlocks.GOLDEN_BIRCH_SAPLING.get(), NORMAL_LEAVES_SAPLING_CHANCES));

        add(ReCampedNaturalBlocks.ASPEN_LEAVES.get(), block ->
                createLeavesDrops(block, ReCampedSaplingBlocks.ASPEN_SAPLING.get(), NORMAL_LEAVES_SAPLING_CHANCES));
        add(ReCampedNaturalBlocks.RED_OAK_LEAVES.get(), block ->
                createOakLeavesDrops(block, ReCampedSaplingBlocks.RED_OAK_SAPLING.get(), NORMAL_LEAVES_SAPLING_CHANCES));
        add(ReCampedNaturalBlocks.LAVENDER_PINE_LEAVES.get(), block ->
                createOakLeavesDrops(block, ReCampedSaplingBlocks.LAVENDER_PINE_SAPLING.get(), NORMAL_LEAVES_SAPLING_CHANCES));
    }

    @Override
    protected Iterable<Block> getKnownBlocks() {
        // Collect entries from all your block registries
        return Stream.of(
                        ReCampedBaitCrate.BAITCRATE,
                        ReCampedNaturalBlocks.NATURALBLOCK,
                        ReCampedBlocks.BLOCK,
                        ReCampedSaplingBlocks.SAPLINGBLOCK
                )
                .flatMap(deferredRegister -> deferredRegister.getEntries().stream())
                .map(Holder::value)
                .toList();
    }

}
