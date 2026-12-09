package net.voidkin.voidkin.datagen;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.voidkin.voidkin.Voidkin;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.voidkin.voidkin.datagen.villager.ModVillagerTradeTags;

import java.util.concurrent.CompletableFuture;

@EventBusSubscriber(modid = Voidkin.MODID)
public class DataGenerators {
    @SubscribeEvent
    public static void gatherData(GatherDataEvent.Client event) {
        DataGenerator generator = event.getGenerator();
        PackOutput packOutput = generator.getPackOutput();
        CompletableFuture<HolderLookup.Provider> lookupProvider = event.getLookupProvider();


/*
        event.createDatapackRegistryObjects(ModDatapackProvider.WORLD_BUILDER);
        event.createDatapackRegistryObjects(ModDatapackProvider.RELOADABLE_BUILDER);*/
        generator.addProvider(true, ModLootTableProvider.create(packOutput, lookupProvider));
        generator.addProvider(true, new ModModelProvider(packOutput));

        generator.addProvider(true, new ModBlockTagGenerator(packOutput, lookupProvider));

        //generator.addProvider(true, new ModItemTagGenerator(packOutput, lookupProvider, blockTagsProvider.contentsGetter()));



        generator.addProvider(true, new ModFluidTagGenerator(packOutput,lookupProvider));
        //generator.addProvider(true, new ModGlobalLootModifiersProvider(packOutput));
        //generator.addProvider(true, new ModPoiTypeTagsProvider(packOutput, lookupProvider, existingFileHelper));

        generator.addProvider(true, new ModWorldGenProvider(packOutput, lookupProvider));

        generator.addProvider(true, new ModEquipmentAssetProvider(packOutput));

        generator.addProvider(true, new ModSoundsProvider(packOutput));
        generator.addProvider(true, new ModAdvancements(packOutput, lookupProvider));
        generator.addProvider(true, new ModVillagerTradeTags(packOutput, lookupProvider));


        generator.addProvider(true, new ModDatapackProvider(packOutput,lookupProvider));
        /*generator.addProvider(true, new PackMetadataGenerator(packOutput).add(PackMetadataSection.TYPE, new PackMetadataSection(
                Component.literal("Resources for Iron Chests"),
                DetectedVersion.BUILT_IN.getPackVersion(PackType.SERVER_DATA),
                Optional.of(new InclusiveRange<>(0, Integer.MAX_VALUE)))));*/
    }
}