//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

package net.boundeddev.recamped.common.block.custom.holder;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.function.BiConsumer;
import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Direction.Axis;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Explosion;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.FaceAttachedHorizontalDirectionalBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.AttachFace;
import net.boundeddev.recamped.common.block.custom.type.RCPBlockSetType;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public class RCPButtonBlock extends FaceAttachedHorizontalDirectionalBlock {
    public static final MapCodec<RCPButtonBlock> CODEC = RecordCodecBuilder.mapCodec((p_308803_) -> p_308803_.group(RCPBlockSetType.CODEC.fieldOf("block_set_type").forGetter((p_304607_) -> p_304607_.type), Codec.intRange(1, 1024).fieldOf("ticks_to_stay_pressed").forGetter((p_304953_) -> p_304953_.ticksToStayPressed), propertiesCodec()).apply(p_308803_, RCPButtonBlock::new));
    public static final BooleanProperty POWERED;
    private static final int PRESSED_DEPTH = 1;
    private static final int UNPRESSED_DEPTH = 2;
    protected static final int HALF_AABB_HEIGHT = 2;
    protected static final int HALF_AABB_WIDTH = 3;
    protected static final VoxelShape CEILING_AABB_X;
    protected static final VoxelShape CEILING_AABB_Z;
    protected static final VoxelShape FLOOR_AABB_X;
    protected static final VoxelShape FLOOR_AABB_Z;
    protected static final VoxelShape NORTH_AABB;
    protected static final VoxelShape SOUTH_AABB;
    protected static final VoxelShape WEST_AABB;
    protected static final VoxelShape EAST_AABB;
    protected static final VoxelShape PRESSED_CEILING_AABB_X;
    protected static final VoxelShape PRESSED_CEILING_AABB_Z;
    protected static final VoxelShape PRESSED_FLOOR_AABB_X;
    protected static final VoxelShape PRESSED_FLOOR_AABB_Z;
    protected static final VoxelShape PRESSED_NORTH_AABB;
    protected static final VoxelShape PRESSED_SOUTH_AABB;
    protected static final VoxelShape PRESSED_WEST_AABB;
    protected static final VoxelShape PRESSED_EAST_AABB;
    private final RCPBlockSetType type;
    private final int ticksToStayPressed;

    public MapCodec<RCPButtonBlock> codec() {
        return CODEC;
    }

    public RCPButtonBlock(RCPBlockSetType type, int ticksToStayPressed, BlockBehaviour.Properties properties) {
        super(properties.sound(type.soundType()));
        this.type = type;
        this.registerDefaultState((BlockState)((BlockState)((BlockState)((BlockState)this.stateDefinition.any()).setValue(FACING, Direction.NORTH)).setValue(POWERED, false)).setValue(FACE, AttachFace.WALL));
        this.ticksToStayPressed = ticksToStayPressed;
    }

    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        Direction direction = (Direction)state.getValue(FACING);
        boolean flag = (Boolean)state.getValue(POWERED);
        switch ((AttachFace)state.getValue(FACE)) {
            case FLOOR:
                if (direction.getAxis() == Axis.X) {
                    return flag ? PRESSED_FLOOR_AABB_X : FLOOR_AABB_X;
                }

                return flag ? PRESSED_FLOOR_AABB_Z : FLOOR_AABB_Z;
            case WALL:
                VoxelShape var10000;
                switch (direction) {
                    case EAST:
                        var10000 = flag ? PRESSED_EAST_AABB : EAST_AABB;
                        break;
                    case WEST:
                        var10000 = flag ? PRESSED_WEST_AABB : WEST_AABB;
                        break;
                    case SOUTH:
                        var10000 = flag ? PRESSED_SOUTH_AABB : SOUTH_AABB;
                        break;
                    case NORTH:
                    case UP:
                    case DOWN:
                        var10000 = flag ? PRESSED_NORTH_AABB : NORTH_AABB;
                        break;
                    default:
                        throw new MatchException((String)null, (Throwable)null);
                }

                return var10000;
            case CEILING:
            default:
                if (direction.getAxis() == Axis.X) {
                    return flag ? PRESSED_CEILING_AABB_X : CEILING_AABB_X;
                } else {
                    return flag ? PRESSED_CEILING_AABB_Z : CEILING_AABB_Z;
                }
        }
    }

    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hitResult) {
        if ((Boolean)state.getValue(POWERED)) {
            return InteractionResult.CONSUME;
        } else {
            this.press(state, level, pos, player);
            return InteractionResult.sidedSuccess(level.isClientSide);
        }
    }

    protected void onExplosionHit(BlockState state, Level level, BlockPos pos, Explosion explosion, BiConsumer<ItemStack, BlockPos> dropConsumer) {
        if (explosion.canTriggerBlocks() && !(Boolean)state.getValue(POWERED)) {
            this.press(state, level, pos, (Player)null);
        }

        super.onExplosionHit(state, level, pos, explosion, dropConsumer);
    }

    public void press(BlockState state, Level level, BlockPos pos, @Nullable Player player) {
        level.setBlock(pos, (BlockState)state.setValue(POWERED, true), 3);
        this.updateNeighbours(state, level, pos);
        level.scheduleTick(pos, this, this.ticksToStayPressed);
        this.playSound(player, level, pos, true);
        level.gameEvent(player, GameEvent.BLOCK_ACTIVATE, pos);
    }

    protected void playSound(@Nullable Player player, LevelAccessor level, BlockPos pos, boolean hitByArrow) {
        level.playSound(hitByArrow ? player : null, pos, this.getSound(hitByArrow), SoundSource.BLOCKS);
    }

    protected SoundEvent getSound(boolean isOn) {
        return isOn ? this.type.buttonClickOn() : this.type.buttonClickOff();
    }

    protected void onRemove(BlockState state, Level level, BlockPos pos, BlockState newState, boolean isMoving) {
        if (!isMoving && !state.is(newState.getBlock())) {
            if ((Boolean)state.getValue(POWERED)) {
                this.updateNeighbours(state, level, pos);
            }

            super.onRemove(state, level, pos, newState, isMoving);
        }

    }

    protected int getSignal(BlockState blockState, BlockGetter blockAccess, BlockPos pos, Direction side) {
        return (Boolean)blockState.getValue(POWERED) ? 15 : 0;
    }

    protected int getDirectSignal(BlockState blockState, BlockGetter blockAccess, BlockPos pos, Direction side) {
        return (Boolean)blockState.getValue(POWERED) && getConnectedDirection(blockState) == side ? 15 : 0;
    }

    protected boolean isSignalSource(BlockState state) {
        return true;
    }

    protected void tick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        if ((Boolean)state.getValue(POWERED)) {
            this.checkPressed(state, level, pos);
        }

    }

    protected void entityInside(BlockState state, Level level, BlockPos pos, Entity entity) {
        if (!level.isClientSide && this.type.canButtonBeActivatedByArrows() && !(Boolean)state.getValue(POWERED)) {
            this.checkPressed(state, level, pos);
        }

    }

    protected void checkPressed(BlockState state, Level level, BlockPos pos) {
        AbstractArrow abstractarrow = this.type.canButtonBeActivatedByArrows() ? (AbstractArrow)level.getEntitiesOfClass(AbstractArrow.class, state.getShape(level, pos).bounds().move(pos)).stream().findFirst().orElse(null) : null;
        boolean flag = abstractarrow != null;
        boolean flag1 = (Boolean)state.getValue(POWERED);
        if (flag != flag1) {
            level.setBlock(pos, (BlockState)state.setValue(POWERED, flag), 3);
            this.updateNeighbours(state, level, pos);
            this.playSound((Player)null, level, pos, flag);
            level.gameEvent(abstractarrow, flag ? GameEvent.BLOCK_ACTIVATE : GameEvent.BLOCK_DEACTIVATE, pos);
        }

        if (flag) {
            level.scheduleTick(new BlockPos(pos), this, this.ticksToStayPressed);
        }

    }

    private void updateNeighbours(BlockState state, Level level, BlockPos pos) {
        level.updateNeighborsAt(pos, this);
        level.updateNeighborsAt(pos.relative(getConnectedDirection(state).getOpposite()), this);
    }

    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(new Property[]{FACING, POWERED, FACE});
    }

    static {
        POWERED = BlockStateProperties.POWERED;
        CEILING_AABB_X = Block.box((double)6.0F, (double)14.0F, (double)5.0F, (double)10.0F, (double)16.0F, (double)11.0F);
        CEILING_AABB_Z = Block.box((double)5.0F, (double)14.0F, (double)6.0F, (double)11.0F, (double)16.0F, (double)10.0F);
        FLOOR_AABB_X = Block.box((double)6.0F, (double)0.0F, (double)5.0F, (double)10.0F, (double)2.0F, (double)11.0F);
        FLOOR_AABB_Z = Block.box((double)5.0F, (double)0.0F, (double)6.0F, (double)11.0F, (double)2.0F, (double)10.0F);
        NORTH_AABB = Block.box((double)5.0F, (double)6.0F, (double)14.0F, (double)11.0F, (double)10.0F, (double)16.0F);
        SOUTH_AABB = Block.box((double)5.0F, (double)6.0F, (double)0.0F, (double)11.0F, (double)10.0F, (double)2.0F);
        WEST_AABB = Block.box((double)14.0F, (double)6.0F, (double)5.0F, (double)16.0F, (double)10.0F, (double)11.0F);
        EAST_AABB = Block.box((double)0.0F, (double)6.0F, (double)5.0F, (double)2.0F, (double)10.0F, (double)11.0F);
        PRESSED_CEILING_AABB_X = Block.box((double)6.0F, (double)15.0F, (double)5.0F, (double)10.0F, (double)16.0F, (double)11.0F);
        PRESSED_CEILING_AABB_Z = Block.box((double)5.0F, (double)15.0F, (double)6.0F, (double)11.0F, (double)16.0F, (double)10.0F);
        PRESSED_FLOOR_AABB_X = Block.box((double)6.0F, (double)0.0F, (double)5.0F, (double)10.0F, (double)1.0F, (double)11.0F);
        PRESSED_FLOOR_AABB_Z = Block.box((double)5.0F, (double)0.0F, (double)6.0F, (double)11.0F, (double)1.0F, (double)10.0F);
        PRESSED_NORTH_AABB = Block.box((double)5.0F, (double)6.0F, (double)15.0F, (double)11.0F, (double)10.0F, (double)16.0F);
        PRESSED_SOUTH_AABB = Block.box((double)5.0F, (double)6.0F, (double)0.0F, (double)11.0F, (double)10.0F, (double)1.0F);
        PRESSED_WEST_AABB = Block.box((double)15.0F, (double)6.0F, (double)5.0F, (double)16.0F, (double)10.0F, (double)11.0F);
        PRESSED_EAST_AABB = Block.box((double)0.0F, (double)6.0F, (double)5.0F, (double)1.0F, (double)10.0F, (double)11.0F);
    }
}
