package net.boundeddev.recamped.common.block.plant;

import net.boundeddev.recamped.ReCamped;
import net.boundeddev.recamped.common.item.ReCampedItems;
import net.boundeddev.recamped.common.worldgen.tree.ReCampedTreeGrowers;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SaplingBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ReCampedSaplingBlocks {
    public static final DeferredRegister.Blocks SAPLINGBLOCK = DeferredRegister.createBlocks(ReCamped.MOD_ID);

    public static final DeferredBlock<Block> ASPEN_SAPLING = registerSaplingBlock("aspen_sapling",
            () -> new SaplingBlock(ReCampedTreeGrowers.ASPEN, BlockBehaviour.Properties.ofFullCopy(Blocks.BIRCH_SAPLING)));
    public static final DeferredBlock<Block> RED_OAK_SAPLING = registerSaplingBlock("red_oak_sapling",
            () -> new SaplingBlock(ReCampedTreeGrowers.RED_OAK, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SAPLING)));
    public static final DeferredBlock<Block> AUTUMN_OAK_SAPLING = registerSaplingBlock("autumn_oak_sapling",
            () -> new SaplingBlock(ReCampedTreeGrowers.AUTUMN_OAK, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SAPLING)));
    public static final DeferredBlock<Block> GOLDEN_BIRCH_SAPLING = registerSaplingBlock("golden_birch_sapling",
            () -> new SaplingBlock(ReCampedTreeGrowers.GOLDEN_BIRCH, BlockBehaviour.Properties.ofFullCopy(Blocks.BIRCH_SAPLING)));
    public static final DeferredBlock<Block> HUGE_OAK_SAPLING = registerSaplingBlock("huge_oak_sapling",
            () -> new SaplingBlock(ReCampedTreeGrowers.HUGE_OAK, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SAPLING)));
    public static final DeferredBlock<Block> LAVENDER_PINE_SAPLING = registerSaplingBlock("lavender_pine_sapling",
            () -> new SaplingBlock(ReCampedTreeGrowers.LAVENDER_PINE, BlockBehaviour.Properties.ofFullCopy(Blocks.SPRUCE_SAPLING)));

/**
    public static final DeferredBlock<Block> GOLDEN_BIRCH_SAPLING = registerBlock("golden_birch_sapling",
            () -> new DualGrowerSaplingBlock(CampedTreeGrowers.GOLDEN_BIRCH, CampedTreeGrowers.DARK_GOLDEN_BIRCH, BlockBehaviour.Properties.ofFullCopy(Blocks.BIRCH_SAPLING)));
**/


    private static <T extends Block> DeferredBlock<T> registerSaplingBlock(String name, Supplier<T> block) {
        DeferredBlock<T> toReturn = SAPLINGBLOCK.register(name, block);
        registerBlockItem(name, toReturn);
        return toReturn;
    }

    private static <T extends Block> void registerBlockItem(String name, DeferredBlock<T> block) {
        ReCampedItems.CAMPITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties()));
    }

    public static void register(IEventBus eventBus) {
        SAPLINGBLOCK.register(eventBus);
    }
}
