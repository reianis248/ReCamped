package net.boundeddev.recamped.common.block.custom.holder;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.boundeddev.recamped.common.block.custom.type.RCPBlockSetType;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BasePressurePlateBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;

public class RCPPressurePlateBlock extends BasePressurePlateBlock {
    public static final MapCodec<RCPPressurePlateBlock> CODEC = RecordCodecBuilder.mapCodec((instance) ->
            instance.group(
                    RCPBlockSetType.CODEC.fieldOf("block_set_type").forGetter((plate) -> plate.blockSetType),
                    propertiesCodec()
            ).apply(instance, RCPPressurePlateBlock::new)
    );

    public final RCPBlockSetType blockSetType;
    public static final BooleanProperty POWERED = BlockStateProperties.POWERED;

    public RCPPressurePlateBlock(RCPBlockSetType type, BlockBehaviour.Properties properties) {
        super(properties, toVanillaBlockSetType(type));
        this.blockSetType = type;
        this.registerDefaultState(this.stateDefinition.any().setValue(POWERED, false));
    }

    private static BlockSetType toVanillaBlockSetType(RCPBlockSetType type) {
        return switch (type.name()) {
            case "aspen" -> BlockSetType.BIRCH;
            case "lavender_pine" -> BlockSetType.SPRUCE;
            default -> BlockSetType.OAK;
        };
    }

    @Override
    public MapCodec<RCPPressurePlateBlock> codec() {
        return CODEC;
    }

    @Override
    protected int getSignalForState(BlockState state) {
        return state.getValue(POWERED) ? 15 : 0;
    }

    @Override
    protected BlockState setSignalForState(BlockState state, int strength) {
        return state.setValue(POWERED, strength > 0);
    }

    @Override
    protected int getSignalStrength(Level level, BlockPos pos) {
        Class<? extends Entity> entityClass = switch (this.blockSetType.pressurePlateSensitivity()) {
            case EVERYTHING -> Entity.class;
            case MOBS -> LivingEntity.class;
        };
        return getEntityCount(level, TOUCH_AABB.move(pos), entityClass) > 0 ? 15 : 0;
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(POWERED);
    }
}
