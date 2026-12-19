package net.boundeddev.recamped.common.utility;

import net.boundeddev.recamped.ReCamped;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

public class RCPTags {
    public static class Blocks {
        public static final TagKey<Block> FLOAT_MISC = createTag("float_misc");
        public static final TagKey<Block> BAIT_CRATE = createTag("bait_crate");

        public static final TagKey<Block> AUTUMN_OAK_LEAVES = createTag("autumn_oak_leaves");

        public static final TagKey<Block> LAVENDER_PINE_WOOD = createTag("lavender_pine_wood");


        private static TagKey<Block> createTag(String name) {
            return BlockTags.create(ResourceLocation.fromNamespaceAndPath(ReCamped.MOD_ID, name));
        }
    }

    public static class Items {
        public static final TagKey<Item> FISHING_BAIT = createTag("fishing_bait");
        public static final TagKey<Item> SPIDER = createTag("spider");

        public static final TagKey<Item> COMMON_BAIT = createTag("common_bait");
        public static final TagKey<Item> RARE_BAIT = createTag("rare_bait");

        public static final TagKey<Item> OIL = createTag("oil");

        public static final TagKey<Item> FRUIT = createTag("fruit");

        public static final TagKey<Item> LAVENDER_PINE_WOOD = createTag("lavender_pine_wood");


        private static TagKey<Item> createTag(String name) {
            return ItemTags.create(ResourceLocation.fromNamespaceAndPath(ReCamped.MOD_ID, name));
        }
    }
}
