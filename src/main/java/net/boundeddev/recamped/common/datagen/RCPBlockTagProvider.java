package net.boundeddev.recamped.common.datagen;

import net.boundeddev.recamped.ReCamped;
import net.boundeddev.recamped.common.block.ReCampedBlocks;
import net.boundeddev.recamped.common.block.ReCampedNaturalBlocks;
import net.boundeddev.recamped.common.block.ReCampedBaitCrate;
import net.boundeddev.recamped.common.block.plant.ReCampedSaplingBlocks;
import net.boundeddev.recamped.common.utility.RCPTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class RCPBlockTagProvider extends BlockTagsProvider {
    public RCPBlockTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, @Nullable ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, ReCamped.MOD_ID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        tag(RCPTags.Blocks.AUTUMN_OAK_LEAVES)
                .add(ReCampedNaturalBlocks.ORANGE_OAK_LEAVES.get())
                .add(ReCampedNaturalBlocks.YELLOW_OAK_LEAVES.get());

        tag(BlockTags.LEAVES)
                .add(ReCampedNaturalBlocks.ASPEN_LEAVES.get())
                .add(ReCampedNaturalBlocks.RED_OAK_LEAVES.get())
                .add(ReCampedNaturalBlocks.ORANGE_OAK_LEAVES.get())
                .add(ReCampedNaturalBlocks.YELLOW_OAK_LEAVES.get())
                .add(ReCampedNaturalBlocks.YELLOW_OAK_LEAVES.get())
                .add(ReCampedNaturalBlocks.GOLDEN_BIRCH_LEAVES.get())
                .add(ReCampedNaturalBlocks.DARK_GOLDEN_BIRCH_LEAVES.get())
                .add(ReCampedNaturalBlocks.LAVENDER_PINE_LEAVES.get());

        tag(BlockTags.SAPLINGS)
                .add(ReCampedSaplingBlocks.ASPEN_SAPLING.get())
                .add(ReCampedSaplingBlocks.RED_OAK_SAPLING.get())
                .add(ReCampedSaplingBlocks.AUTUMN_OAK_SAPLING.get())
                .add(ReCampedSaplingBlocks.GOLDEN_BIRCH_SAPLING.get())
                .add(ReCampedSaplingBlocks.HUGE_OAK_SAPLING.get())
                .add(ReCampedSaplingBlocks.LAVENDER_PINE_SAPLING.get());

        tag(BlockTags.LOGS_THAT_BURN)
                .add(ReCampedNaturalBlocks.ASPEN_LOG.get())
                .add(ReCampedNaturalBlocks.ASPEN_WOOD.get())
                .add(ReCampedNaturalBlocks.STRIPPED_ASPEN_LOG.get())
                .add(ReCampedNaturalBlocks.STRIPPED_ASPEN_WOOD.get())

                .add(ReCampedNaturalBlocks.LAVENDER_PINE_LOG.get())
                .add(ReCampedNaturalBlocks.LAVENDER_PINE_WOOD.get())
                .add(ReCampedNaturalBlocks.STRIPPED_LAVENDER_PINE_LOG.get())
                .add(ReCampedNaturalBlocks.STRIPPED_LAVENDER_PINE_WOOD.get());

        tag(BlockTags.LOGS)
                .add(ReCampedNaturalBlocks.ASPEN_LOG.get())
                .add(ReCampedNaturalBlocks.STRIPPED_ASPEN_LOG.get())

                .add(ReCampedNaturalBlocks.LAVENDER_PINE_LOG.get())
                .add(ReCampedNaturalBlocks.STRIPPED_LAVENDER_PINE_LOG.get());

        tag(BlockTags.PLANKS)
                .add(ReCampedBlocks.LAVENDER_PINE_PLANKS.get());

        tag(BlockTags.SLABS)
                .add(ReCampedBlocks.LAVENDER_PINE_SLAB.get());

        tag(RCPTags.Blocks.LAVENDER_PINE_WOOD)
                .add(ReCampedNaturalBlocks.LAVENDER_PINE_LOG.get())
                .add(ReCampedNaturalBlocks.STRIPPED_LAVENDER_PINE_LOG.get())
                .add(ReCampedNaturalBlocks.LAVENDER_PINE_WOOD.get())
                .add(ReCampedNaturalBlocks.STRIPPED_LAVENDER_PINE_WOOD.get());


        tag(BlockTags.MINEABLE_WITH_AXE)
                .add(ReCampedBaitCrate.WOODEN_BAIT_CRATE.get())

                .add(ReCampedNaturalBlocks.ASPEN_LOG.get())
                .add(ReCampedNaturalBlocks.ASPEN_WOOD.get())
                .add(ReCampedNaturalBlocks.STRIPPED_ASPEN_LOG.get())
                .add(ReCampedNaturalBlocks.STRIPPED_ASPEN_WOOD.get())
                .add(ReCampedBlocks.ASPEN_PLANKS.get())
                .add((ReCampedBlocks.ASPEN_STAIRS.get()))
                .add(ReCampedBlocks.ASPEN_SLAB.get())
                .add((ReCampedBlocks.ASPEN_FENCE.get()))
                .add((ReCampedBlocks.ASPEN_FENCE_GATE.get()))
                .add((ReCampedBlocks.ASPEN_PRESSURE_PLATE.get()))
                .add((ReCampedBlocks.ASPEN_BUTTON.get()))
                .add((ReCampedBlocks.ASPEN_DOOR.get()))
                .add((ReCampedBlocks.ASPEN_TRAPDOOR.get()))

                .add(ReCampedNaturalBlocks.LAVENDER_PINE_LOG.get())
                .add(ReCampedNaturalBlocks.LAVENDER_PINE_WOOD.get())
                .add(ReCampedNaturalBlocks.STRIPPED_LAVENDER_PINE_LOG.get())
                .add(ReCampedNaturalBlocks.STRIPPED_LAVENDER_PINE_WOOD.get())
                .add(ReCampedBlocks.LAVENDER_PINE_PLANKS.get())
                .add((ReCampedBlocks.LAVENDER_PINE_STAIRS.get()))
                .add(ReCampedBlocks.LAVENDER_PINE_SLAB.get())
                .add((ReCampedBlocks.LAVENDER_PINE_FENCE.get()))
                .add((ReCampedBlocks.LAVENDER_PINE_FENCE_GATE.get()))
                .add((ReCampedBlocks.LAVENDER_PINE_PRESSURE_PLATE.get()))
                .add((ReCampedBlocks.LAVENDER_PINE_BUTTON.get()));

        tag(BlockTags.MINEABLE_WITH_PICKAXE)
                .add(ReCampedBaitCrate.STONE_BAIT_CRATE.get());

        tag(BlockTags.FENCES)
                .add(ReCampedBlocks.ASPEN_FENCE.get())
                .add(ReCampedBlocks.LAVENDER_PINE_FENCE.get());
        tag(BlockTags.WOODEN_FENCES)
                .add(ReCampedBlocks.ASPEN_FENCE.get())
                .add(ReCampedBlocks.LAVENDER_PINE_FENCE.get());

        tag(BlockTags.FENCE_GATES)
                .add(ReCampedBlocks.ASPEN_FENCE_GATE.get())
                .add(ReCampedBlocks.LAVENDER_PINE_FENCE_GATE.get());
    }
}
