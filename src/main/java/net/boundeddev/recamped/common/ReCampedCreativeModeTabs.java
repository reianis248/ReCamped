package net.boundeddev.recamped.common;

import net.boundeddev.recamped.ReCamped;
import net.boundeddev.recamped.common.block.ReCampedBlocks;
import net.boundeddev.recamped.common.block.ReCampedNaturalBlocks;
import net.boundeddev.recamped.common.block.plant.ReCampedSaplingBlocks;
import net.boundeddev.recamped.common.item.ReCampedFood;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;


public class ReCampedCreativeModeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, ReCamped.MOD_ID);

    public static final Supplier<CreativeModeTab> RECAMPED = CREATIVE_MODE_TABS.register(ReCamped.MOD_ID,
            () -> CreativeModeTab.builder()
                    .title(Component.translatable("creative.recamped.recamped"))
                    .icon(() -> new ItemStack(ReCampedNaturalBlocks.RED_OAK_LEAVES.get()))
                    .displayItems(((parameters, output) -> {
                        /* Blocks */
//                        output.accept(CampedNaturalBlocks.ASPEN_LOG.get());
//                        output.accept(CampedNaturalBlocks.STRIPPED_ASPEN_LOG.get());
//                        output.accept(CampedBlocks.ASPEN_PLANKS.get());
//                        output.accept(CampedBlocks.ASPEN_SLAB.get());
//                        output.accept(CampedBlocks.ASPEN_STAIRS.get());
//                        output.accept(CampedBlocks.ASPEN_FENCE.get());
//                        output.accept(CampedBlocks.ASPEN_DOOR.get());
//                        output.accept(CampedBlocks.ASPEN_TRAPDOOR.get());

                        output.accept(ReCampedNaturalBlocks.LAVENDER_PINE_LOG.get());
                        output.accept(ReCampedNaturalBlocks.LAVENDER_PINE_WOOD.get());
                        output.accept(ReCampedNaturalBlocks.STRIPPED_LAVENDER_PINE_LOG.get());
                        output.accept(ReCampedNaturalBlocks.STRIPPED_LAVENDER_PINE_WOOD.get());
                        output.accept(ReCampedBlocks.LAVENDER_PINE_PLANKS.get());
                        output.accept(ReCampedBlocks.LAVENDER_PINE_STAIRS.get());
                        output.accept(ReCampedBlocks.LAVENDER_PINE_SLAB.get());
                        output.accept(ReCampedBlocks.LAVENDER_PINE_FENCE.get());
                        output.accept(ReCampedBlocks.LAVENDER_PINE_FENCE_GATE.get());
                        output.accept(ReCampedBlocks.LAVENDER_PINE_PRESSURE_PLATE.get());
                        output.accept(ReCampedBlocks.LAVENDER_PINE_BUTTON.get());
                        output.accept(ReCampedNaturalBlocks.LAVENDER_PINE_LEAVES.get());
                        output.accept(ReCampedSaplingBlocks.LAVENDER_PINE_SAPLING.get());


                        output.accept(ReCampedNaturalBlocks.RED_OAK_LEAVES.get());
                        output.accept(ReCampedSaplingBlocks.RED_OAK_SAPLING.get());

                        output.accept(ReCampedNaturalBlocks.ORANGE_OAK_LEAVES.get());
                        output.accept(ReCampedNaturalBlocks.YELLOW_OAK_LEAVES.get());
                        output.accept(ReCampedSaplingBlocks.AUTUMN_OAK_SAPLING.get());
                        output.accept(ReCampedSaplingBlocks.HUGE_OAK_SAPLING.get());

                        output.accept(ReCampedNaturalBlocks.GOLDEN_BIRCH_LEAVES.get());
                        output.accept(ReCampedNaturalBlocks.DARK_GOLDEN_BIRCH_LEAVES.get());
                        output.accept(ReCampedSaplingBlocks.GOLDEN_BIRCH_SAPLING.get());



                        /* Items */
//                        output.accept(CampedBurnableItem.LANTERN_OIL.get());
//                        output.accept(CampedBurnableItem.SUNFLOWER_OIL.get());
//                        output.accept(CampedBurnableItem.OLIVE_OIL.get());
//                        output.accept(CampedItems.FISHING_NET.get());
//                        output.accept(CampedItems.TWIG.get());
//                        output.accept(CampedItems.ROPE.get());
//                        output.accept(CampedItems.WOODEN_BEER_MUG.get());
                        output.accept(ReCampedFood.BEAR.get());
                        output.accept(ReCampedFood.COOKED_BEAR.get());
                        output.accept(ReCampedFood.FOX.get());
                        output.accept(ReCampedFood.COOKED_FOX.get());
                    })).build());

//    public static final Supplier<CreativeModeTab> CAMPED_BAIT = CREATIVE_MODE_TABS.register("camped_bait",
//            () -> CreativeModeTab.builder()
//                    .title(Component.translatable("creative.camped.camped_crates"))
//                    .icon(() -> new ItemStack(CampedFishingBait.WORM.get()))
//                    .displayItems(((parameters, output) -> {
                        /* Blocks */
//                        output.accept(CampedBaitCrate.WOODEN_BAIT_CRATE.get());
//                        output.accept(CampedBaitCrate.STONE_BAIT_CRATE.get());

                        /* Items */
//                        output.accept(CampedFishingBait.WORM.get());
//                    })).build());

//    public static final Supplier<CreativeModeTab> CAMPED_EDIBLES = CREATIVE_MODE_TABS.register("camped_edibles",
//            () -> CreativeModeTab.builder()
//                    .title(Component.translatable("creative.camped.camped_edibles"))
//                    .icon(() -> new ItemStack(CampedFood.MARSHMALLOW_ON_A_TWIG.get()))
//                    .displayItems(((parameters, output) -> {
                        /* Food */
//                        output.accept(CampedFood.MARSHMALLOW.get());
//                        output.accept(CampedFood.MARSHMALLOW_ON_A_TWIG.get());

                        /* Drink */
//                        output.accept(CampedDrinks.WOODEN_MUG_OF_BEER.get());
//                    })).build());

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }
}
