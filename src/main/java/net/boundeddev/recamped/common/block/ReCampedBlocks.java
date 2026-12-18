package net.boundeddev.recamped.common.block;

import net.boundeddev.recamped.ReCamped;
import net.boundeddev.recamped.common.block.custom.holder.RCPButtonBlock;
import net.boundeddev.recamped.common.block.custom.holder.RCPFenceGateBlock;
import net.boundeddev.recamped.common.block.custom.holder.RCPPressurePlateBlock;
import net.boundeddev.recamped.common.block.custom.type.RCPBlockSetType;
import net.boundeddev.recamped.common.block.custom.type.RCPWoodType;
import net.boundeddev.recamped.common.item.ReCampedItems;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ReCampedBlocks {
    public static final DeferredRegister.Blocks BLOCK = DeferredRegister.createBlocks(ReCamped.MOD_ID);

    public static final DeferredBlock<Block> ASPEN_PLANKS = registerBlock("aspen_planks",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.BIRCH_PLANKS)) {
                @Override
                public boolean isFlammable(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
                    return true;
                }

                @Override
                public int getFlammability(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
                    return 20;
                }

                @Override
                public int getFireSpreadSpeed(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
                    return 5;
                }
            });
    public static final DeferredBlock<StairBlock> ASPEN_STAIRS = registerBlock("aspen_stairs",
            () -> new StairBlock(ReCampedBlocks.ASPEN_PLANKS.get().defaultBlockState(),
                    BlockBehaviour.Properties.ofFullCopy(Blocks.BIRCH_STAIRS)));
    public static final DeferredBlock<SlabBlock> ASPEN_SLAB = registerBlock("aspen_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BIRCH_SLAB)));

    public static final DeferredBlock<FenceBlock> ASPEN_FENCE = registerBlock("aspen_fence",
            () -> new FenceBlock(BlockBehaviour.Properties.of().strength(2f).requiresCorrectToolForDrops()));
    public static final DeferredBlock<FenceGateBlock> ASPEN_FENCE_GATE = registerBlock("aspen_fence_gate",
            () -> new FenceGateBlock(WoodType.BIRCH,
                    BlockBehaviour.Properties.ofFullCopy(Blocks.BIRCH_FENCE_GATE)));

    public static final DeferredBlock<DoorBlock> ASPEN_DOOR = registerBlock("aspen_door",
            () -> new DoorBlock(BlockSetType.BIRCH,
                    BlockBehaviour.Properties.ofFullCopy(Blocks.BIRCH_DOOR)));
    public static final DeferredBlock<TrapDoorBlock> ASPEN_TRAPDOOR = registerBlock("aspen_trapdoor",
            () -> new TrapDoorBlock(BlockSetType.BIRCH,
                    BlockBehaviour.Properties.ofFullCopy(Blocks.BIRCH_TRAPDOOR)));

    public static final DeferredBlock<ButtonBlock> ASPEN_BUTTON = registerBlock("aspen_button",
            () -> new ButtonBlock(BlockSetType.BIRCH, 20,
                    BlockBehaviour.Properties.ofFullCopy(Blocks.BIRCH_BUTTON)));
    public static final DeferredBlock<PressurePlateBlock> ASPEN_PRESSURE_PLATE = registerBlock("aspen_pressure_plate",
            () -> new PressurePlateBlock(BlockSetType.BIRCH,
                    BlockBehaviour.Properties.ofFullCopy(Blocks.BIRCH_BUTTON)));


    public static final DeferredBlock<Block> LAVENDER_PINE_PLANKS = registerBlock("lavender_pine_planks",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.SPRUCE_PLANKS)) {
                @Override
                public boolean isFlammable(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
                    return true;
                }

                @Override
                public int getFlammability(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
                    return 20;
                }

                @Override
                public int getFireSpreadSpeed(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
                    return 5;
                }
            });
    public static final DeferredBlock<StairBlock> LAVENDER_PINE_STAIRS = registerBlock("lavender_pine_stairs",
            () -> new StairBlock(ReCampedBlocks.LAVENDER_PINE_PLANKS.get().defaultBlockState(),
                    BlockBehaviour.Properties.ofFullCopy(Blocks.SPRUCE_STAIRS)));
    public static final DeferredBlock<SlabBlock> LAVENDER_PINE_SLAB = registerBlock("lavender_pine_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.SPRUCE_SLAB)));

    public static final DeferredBlock<FenceBlock> LAVENDER_PINE_FENCE = registerBlock("lavender_pine_fence",
            () -> new FenceBlock(BlockBehaviour.Properties.of().strength(2f).requiresCorrectToolForDrops()));
    public static final DeferredBlock<RCPFenceGateBlock> LAVENDER_PINE_FENCE_GATE = registerBlock("lavender_pine_fence_gate",
            () -> new RCPFenceGateBlock(RCPWoodType.LAVENDER_PINE,
                    BlockBehaviour.Properties.ofFullCopy(Blocks.SPRUCE_FENCE_GATE)));

//    public static final DeferredBlock<DoorBlock> LAVENDER_PINE_DOOR = registerBlock("lavender_pine_door",
//            () -> new DoorBlock(BlockSetType.BIRCH,
//                    BlockBehaviour.Properties.ofFullCopy(Blocks.SPRUCE_DOOR)));
//    public static final DeferredBlock<TrapDoorBlock> LAVENDER_PINE_TRAPDOOR = registerBlock("lavender_pine_trapdoor",
//            () -> new TrapDoorBlock(BlockSetType.BIRCH,
//                    BlockBehaviour.Properties.ofFullCopy(Blocks.SPRUCE_TRAPDOOR)));

    public static final DeferredBlock<RCPButtonBlock> LAVENDER_PINE_BUTTON = registerBlock("lavender_pine_button",
            () -> new RCPButtonBlock(RCPBlockSetType.LAVENDER_PINE, 20,
                    BlockBehaviour.Properties.ofFullCopy(Blocks.SPRUCE_BUTTON)));
    public static final DeferredBlock<RCPPressurePlateBlock> LAVENDER_PINE_PRESSURE_PLATE = registerBlock("lavender_pine_pressure_plate",
            () -> new RCPPressurePlateBlock(RCPBlockSetType.LAVENDER_PINE,
                    BlockBehaviour.Properties.ofFullCopy(Blocks.SPRUCE_BUTTON)));



    private static <T extends Block> DeferredBlock<T> registerBlock(String name, Supplier<T> block) {
        DeferredBlock<T> toReturn = BLOCK.register(name, block);
        registerBlockItem(name, toReturn);
        return toReturn;
    }

    private static <T extends Block> void registerBlockItem(String name, DeferredBlock<T> block) {
        ReCampedItems.CAMPITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties()));
    }

    public static void register(IEventBus eventBus) {
        BLOCK.register(eventBus);
    }
}
