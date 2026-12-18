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

public record RCPBlockSetType(String name, boolean canOpenByHand, boolean canOpenByWindCharge, boolean canButtonBeActivatedByArrows, PressurePlateSensitivity pressurePlateSensitivity, SoundType soundType, SoundEvent doorClose, SoundEvent doorOpen, SoundEvent trapdoorClose, SoundEvent trapdoorOpen, SoundEvent pressurePlateClickOff, SoundEvent pressurePlateClickOn, SoundEvent buttonClickOff, SoundEvent buttonClickOn) {
    public static final Map<String, RCPBlockSetType> TYPES = new Object2ObjectArrayMap();
    public static final Codec<RCPBlockSetType> CODEC = Codec.stringResolver(RCPBlockSetType::name, TYPES::get);

    public static final RCPBlockSetType ASPEN;
    public static final RCPBlockSetType LAVENDER_PINE;


    public RCPBlockSetType(String p_272860_) {
        this(p_272860_, true, true, true, RCPBlockSetType.PressurePlateSensitivity.EVERYTHING, SoundType.WOOD, SoundEvents.WOODEN_DOOR_CLOSE, SoundEvents.WOODEN_DOOR_OPEN, SoundEvents.WOODEN_TRAPDOOR_CLOSE, SoundEvents.WOODEN_TRAPDOOR_OPEN, SoundEvents.WOODEN_PRESSURE_PLATE_CLICK_OFF, SoundEvents.WOODEN_PRESSURE_PLATE_CLICK_ON, SoundEvents.WOODEN_BUTTON_CLICK_OFF, SoundEvents.WOODEN_BUTTON_CLICK_ON);
    }

    public static RCPBlockSetType register(RCPBlockSetType value) {
        TYPES.put(value.name, value);
        return value;
    }

    public static Stream<RCPBlockSetType> values() {
        return TYPES.values().stream();
    }

    static {
        ASPEN = register(new RCPBlockSetType("aspen"));
        LAVENDER_PINE = register(new RCPBlockSetType("lavender_pine"));
//        CHERRY = register(new RCPBlockSetType("cherry", true, true, true, RCPBlockSetType.PressurePlateSensitivity.EVERYTHING, SoundType.CHERRY_WOOD, SoundEvents.CHERRY_WOOD_DOOR_CLOSE, SoundEvents.CHERRY_WOOD_DOOR_OPEN, SoundEvents.CHERRY_WOOD_TRAPDOOR_CLOSE, SoundEvents.CHERRY_WOOD_TRAPDOOR_OPEN, SoundEvents.CHERRY_WOOD_PRESSURE_PLATE_CLICK_OFF, SoundEvents.CHERRY_WOOD_PRESSURE_PLATE_CLICK_ON, SoundEvents.CHERRY_WOOD_BUTTON_CLICK_OFF, SoundEvents.CHERRY_WOOD_BUTTON_CLICK_ON));
    }

    public static enum PressurePlateSensitivity {
        EVERYTHING,
        MOBS;

        private PressurePlateSensitivity() {
        }
    }
}
