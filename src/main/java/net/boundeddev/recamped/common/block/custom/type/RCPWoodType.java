//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

package net.boundeddev.recamped.common.block.custom.type;

import com.mojang.serialization.Codec;
import it.unimi.dsi.fastutil.objects.Object2ObjectArrayMap;
import java.util.Map;
import java.util.stream.Stream;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.level.block.SoundType;

public record RCPWoodType(String name, RCPBlockSetType setType, SoundType soundType, SoundType hangingSignSoundType, SoundEvent fenceGateClose, SoundEvent fenceGateOpen) {
    public static final Map<String, RCPWoodType> TYPES = new Object2ObjectArrayMap();
    public static final Codec<RCPWoodType> CODEC  = Codec.stringResolver(RCPWoodType::name, TYPES::get);

    public static final RCPWoodType ASPEN;
    public static final RCPWoodType LAVENDER_PINE;

    public RCPWoodType(String p_273766_, RCPBlockSetType p_273104_) {
        this(p_273766_, p_273104_, SoundType.WOOD, SoundType.HANGING_SIGN, SoundEvents.FENCE_GATE_CLOSE, SoundEvents.FENCE_GATE_OPEN);
    }

    public static RCPWoodType register(RCPWoodType woodType) {
        TYPES.put(woodType.name(), woodType);
        return woodType;
    }

    public static Stream<RCPWoodType> values() {
        return TYPES.values().stream();
    }

    static {
        ASPEN = register(new RCPWoodType("aspen", RCPBlockSetType.ASPEN));
        LAVENDER_PINE = register(new RCPWoodType("lavender_pine", RCPBlockSetType.LAVENDER_PINE));
//        CHERRY = register(new RCPWoodType("cherry", BlockSetType.CHERRY, SoundType.CHERRY_WOOD, SoundType.CHERRY_WOOD_HANGING_SIGN, SoundEvents.CHERRY_WOOD_FENCE_GATE_CLOSE, SoundEvents.CHERRY_WOOD_FENCE_GATE_OPEN));
    }
}
