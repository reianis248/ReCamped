package net.boundeddev.recamped.common.block.noted;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.common.ItemAbility;
import net.boundeddev.recamped.common.block.ReCampedNaturalBlocks;
import org.jetbrains.annotations.Nullable;

public class RCPFlammableRotatedPillarBlock extends  RotatedPillarBlock {
    public RCPFlammableRotatedPillarBlock(Properties properties) {
        super(properties);
    }

    @Override
    public boolean isFlammable(BlockState state, BlockGetter level, BlockPos pos,  Direction direction) {
        return true;
    }

    @Override
    public int getFlammability(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
        return 5;
    }

    @Override
    public int getFireSpreadSpeed(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
        return 5;
    }

    @Override
    public @Nullable BlockState getToolModifiedState(BlockState state, UseOnContext context,
                                                     ItemAbility itemAbility, boolean simulate) {
        if(context.getItemInHand().getItem() instanceof AxeItem) {
            if(state.is(ReCampedNaturalBlocks.ASPEN_LOG)){
                return ReCampedNaturalBlocks.STRIPPED_ASPEN_LOG.get().defaultBlockState().setValue(AXIS, state.getValue(AXIS));
            }

            if(state.is(ReCampedNaturalBlocks.ASPEN_WOOD)){
                return ReCampedNaturalBlocks.STRIPPED_ASPEN_WOOD.get().defaultBlockState().setValue(AXIS, state.getValue(AXIS));
            }


            if(state.is(ReCampedNaturalBlocks.LAVENDER_PINE_LOG)){
                return ReCampedNaturalBlocks.STRIPPED_LAVENDER_PINE_LOG.get().defaultBlockState().setValue(AXIS, state.getValue(AXIS));
            }

            if(state.is(ReCampedNaturalBlocks.LAVENDER_PINE_WOOD)){
                return ReCampedNaturalBlocks.STRIPPED_LAVENDER_PINE_WOOD.get().defaultBlockState().setValue(AXIS, state.getValue(AXIS));
            }
        }

        return super.getToolModifiedState(state, context, itemAbility, simulate);
    }
}
