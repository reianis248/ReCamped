package net.boundeddev.recamped.common.datagen;

import net.boundeddev.recamped.ReCamped;
import net.boundeddev.recamped.common.block.ReCampedBlocks;
import net.boundeddev.recamped.common.block.ReCampedNaturalBlocks;
import net.boundeddev.recamped.common.utility.RCPTags;
import net.boundeddev.recamped.common.item.ReCampedBurnableItem;
import net.boundeddev.recamped.common.item.ReCampedFishingBait;
import net.boundeddev.recamped.common.item.ReCampedFruits;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class RCPItemTagProvider extends ItemTagsProvider {
    public RCPItemTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider,
                              CompletableFuture<TagLookup<Block>> blockTags, @Nullable ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, blockTags, ReCamped.MOD_ID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        tag(RCPTags.Items.FRUIT)
                .add(Items.APPLE)
                .add(Items.BEETROOT)
                .add(Items.MELON)
                .add(Items.PUMPKIN)
                .add(ReCampedFruits.ORANGE.get())
                .add(ReCampedFruits.TOMATO.get())
                .add(ReCampedFruits.CUCUMBER.get())
                .add(ReCampedFruits.PLUM.get());

        tag(RCPTags.Items.FISHING_BAIT)
                .addTag(RCPTags.Items.COMMON_BAIT)
                .addTag(RCPTags.Items.RARE_BAIT);

        tag(RCPTags.Items.SPIDER)
                .add(ReCampedFishingBait.SPIDER.get())
                .add(ReCampedFishingBait.CAVE_SPIDER.get())
                .add(ReCampedFishingBait.TARANTULA.get())
                .add(ReCampedFishingBait.WOLF_SPIDER.get());

        tag(RCPTags.Items.COMMON_BAIT)
                .add(ReCampedFishingBait.WORM.get())
                .add(ReCampedFishingBait.BEETLE.get())
                .add(ReCampedFishingBait.HOUSEFLY.get())
                .add(ReCampedFishingBait.MAGGOT.get())
                .add(ReCampedFishingBait.SEAWEED.get())
                .add(ReCampedFishingBait.MINNOW.get())
                .add(ReCampedFishingBait.FISH_HEAD.get())
                .add(ReCampedFishingBait.CRICKET.get());

        tag(RCPTags.Items.RARE_BAIT)
                .add(ReCampedFishingBait.BAT.get())
                .add(Items.EGG)
                .add(ReCampedFishingBait.FISH_EGGS.get())
                .addTag(RCPTags.Items.SPIDER);

        tag(RCPTags.Items.OIL)
                .add(ReCampedBurnableItem.LANTERN_OIL.get())
                .add(ReCampedBurnableItem.SUNFLOWER_OIL.get());

        tag(ItemTags.LOGS_THAT_BURN)
                .add(ReCampedNaturalBlocks.ASPEN_LOG.get().asItem())
                .add(ReCampedNaturalBlocks.ASPEN_WOOD.get().asItem())
                .add(ReCampedNaturalBlocks.STRIPPED_ASPEN_LOG.get().asItem())
                .add(ReCampedNaturalBlocks.STRIPPED_ASPEN_WOOD.get().asItem());

        tag(ItemTags.PLANKS)
                .add(ReCampedBlocks.ASPEN_PLANKS.get().asItem())
                .add(ReCampedBlocks.LAVENDER_PINE_PLANKS.get().asItem());

        tag(RCPTags.Items.LAVENDER_PINE_WOOD)
                .add(ReCampedNaturalBlocks.LAVENDER_PINE_LOG.get().asItem())
                .add(ReCampedNaturalBlocks.STRIPPED_LAVENDER_PINE_LOG.get().asItem())
                .add(ReCampedNaturalBlocks.LAVENDER_PINE_WOOD.get().asItem())
                .add(ReCampedNaturalBlocks.STRIPPED_LAVENDER_PINE_WOOD.get().asItem());
    }
}