package net.boundeddev.recamped.common.block.custom.holder;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import net.boundeddev.recamped.common.block.custom.type.RCPBlockSetType;
import net.boundeddev.recamped.common.block.custom.type.RCPWoodType;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.level.block.FenceGateBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.WoodType;
import org.jetbrains.annotations.Nullable;

public class RCPFenceGateBlock extends FenceGateBlock {
    private static final Map<RCPWoodType, WoodType> VANILLA_WOOD_TYPES = new ConcurrentHashMap<>();

    public static final MapCodec<FenceGateBlock> CODEC = RecordCodecBuilder.mapCodec((instance) ->
            instance.group(
                    RCPWoodType.CODEC.optionalFieldOf("wood_type").forGetter((fence) ->
                            fence instanceof RCPFenceGateBlock rcp ? Optional.ofNullable(rcp.rcpType) : Optional.empty()
                    ),
                    propertiesCodec(),
                    SoundEvent.DIRECT_CODEC.optionalFieldOf("open_sound").forGetter((fence) -> Optional.of(fence.openSound)),
                    SoundEvent.DIRECT_CODEC.optionalFieldOf("close_sound").forGetter((fence) -> Optional.of(fence.closeSound))
            ).apply(instance, RCPFenceGateBlock::new)
    );

    public final @Nullable RCPWoodType rcpType;

    public RCPFenceGateBlock(RCPWoodType type, BlockBehaviour.Properties properties) {
        this(Optional.of(type), properties.sound(type.soundType()), Optional.of(type.fenceGateOpen()), Optional.of(type.fenceGateClose()));
    }

    public RCPFenceGateBlock(Optional<RCPWoodType> type, BlockBehaviour.Properties properties, Optional<SoundEvent> openSound, Optional<SoundEvent> closeSound) {
        super(
                type.map(RCPFenceGateBlock::toVanillaWoodType).orElse(WoodType.OAK),
                properties
        );
        this.rcpType = type.orElse(null);
    }

    @Override
    public MapCodec<FenceGateBlock> codec() {
        return CODEC;
    }

    private static WoodType toVanillaWoodType(RCPWoodType type) {
        return VANILLA_WOOD_TYPES.computeIfAbsent(type, t -> {
            RCPBlockSetType set = t.setType();
            BlockSetType.PressurePlateSensitivity sensitivity = switch (set.pressurePlateSensitivity()) {
                case EVERYTHING -> BlockSetType.PressurePlateSensitivity.EVERYTHING;
                case MOBS -> BlockSetType.PressurePlateSensitivity.MOBS;
            };
            BlockSetType vanillaSet = BlockSetType.register(new BlockSetType(
                    set.name(),
                    set.canOpenByHand(),
                    set.canOpenByWindCharge(),
                    set.canButtonBeActivatedByArrows(),
                    sensitivity,
                    set.soundType(),
                    set.doorClose(),
                    set.doorOpen(),
                    set.trapdoorClose(),
                    set.trapdoorOpen(),
                    set.pressurePlateClickOff(),
                    set.pressurePlateClickOn(),
                    set.buttonClickOff(),
                    set.buttonClickOn()
            ));
            return WoodType.register(new WoodType(
                    t.name(),
                    vanillaSet,
                    t.soundType(),
                    t.hangingSignSoundType(),
                    t.fenceGateClose(),
                    t.fenceGateOpen()
            ));
        });
    }
}