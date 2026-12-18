package net.boundeddev.recamped.common.datagen;

import net.boundeddev.recamped.ReCamped;
import net.boundeddev.recamped.common.datagen.lang.RCPLanguageProviderEnglish;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.data.event.GatherDataEvent;

import java.util.Collections;
import java.util.List;
import java.util.concurrent.CompletableFuture;

@EventBusSubscriber(modid = ReCamped.MOD_ID, bus = EventBusSubscriber.Bus.MOD)
public class DataGenerators {
    @SubscribeEvent
    public static void gatherData(GatherDataEvent event) {
        DataGenerator generator = event.getGenerator();
        PackOutput packOutput = generator.getPackOutput();
        ExistingFileHelper existingFileHelper = event.getExistingFileHelper();
        CompletableFuture<HolderLookup.Provider> lookupProvider = event.getLookupProvider();

        generator.addProvider(event.includeServer(), new LootTableProvider(packOutput, Collections.emptySet(),
                List.of(new LootTableProvider.SubProviderEntry(RCPBlockLootTableProvider::new, LootContextParamSets.BLOCK)), lookupProvider));
        generator.addProvider(event.includeServer(), new RCPRecipeProvider(packOutput, lookupProvider));

        generator.addProvider(event.includeServer(), new RCPLanguageProviderEnglish(packOutput, "en_us"));

        generator.addProvider(event.includeServer(), new RCPDataMapProvider(packOutput, lookupProvider));
        BlockTagsProvider blockTagsProvider = new RCPBlockTagProvider(packOutput, lookupProvider, existingFileHelper);

        generator.addProvider(event.includeServer(), blockTagsProvider);
        generator.addProvider(event.includeServer(), new RCPItemTagProvider(packOutput, lookupProvider, blockTagsProvider.contentsGetter(), existingFileHelper));

        generator.addProvider(event.includeClient(), new RCPItemModelProvider(packOutput, existingFileHelper));
        generator.addProvider(event.includeClient(), new RCPBlockStateProvider(packOutput, existingFileHelper));

        generator.addProvider(event.includeServer(), new RCPDatapackProvider(packOutput, lookupProvider));
    }
}
