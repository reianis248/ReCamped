package net.boundeddev.recamped.common.item;

import net.boundeddev.recamped.ReCamped;
import net.boundeddev.recamped.common.item.special.ReCampedFoodProperties;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ReCampedFood {
    public static final DeferredRegister.Items EDIBLE = DeferredRegister.createItems(ReCamped.MOD_ID);

    /* RAW MEAT */
    public static final DeferredItem<Item> BEAR = EDIBLE.register(
            "bear",
            () -> new Item(new Item.Properties()
                    .food(ReCampedFoodProperties.RAW_COMMON_MEAT)));
    public static final DeferredItem<Item> FOX = EDIBLE.register(
            "fox",
            () -> new Item(new Item.Properties()
                    .food(ReCampedFoodProperties.RAW_COMMON_MEAT)));

    /* COOKED MEAT */
    public static final DeferredItem<Item> COOKED_BEAR = EDIBLE.register(
            "cooked_bear",
            () -> new Item(new Item.Properties()
                    .food(ReCampedFoodProperties.COOKED_COMMON_MEAT))
    );
    public static final DeferredItem<Item> COOKED_FOX = EDIBLE.register(
            "cooked_fox",
            () -> new Item(new Item.Properties()
                    .food(ReCampedFoodProperties.COOKED_COMMON_MEAT))
    );

    /* SWEETS */
    public static final DeferredItem<Item> MARSHMALLOW = EDIBLE.register(
            "marshmallow",
            () -> new Item(new Item.Properties()
                    .food(ReCampedFoodProperties.SWEET)));
    public static final DeferredItem<Item> MARSHMALLOW_ON_A_TWIG = EDIBLE.register(
            "marshmallow_on_a_twig",
            () -> new Item(new Item.Properties()
                    .food(ReCampedFoodProperties.SWEET_TWO)));


    public static void register(IEventBus eventBus) {
        EDIBLE.register(eventBus);
    }
}
