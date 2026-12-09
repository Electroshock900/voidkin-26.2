package net.voidkin.voidkin.datagen;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.DataMapProvider;
import net.neoforged.neoforge.registries.datamaps.builtin.Compostable;
import net.neoforged.neoforge.registries.datamaps.builtin.NeoForgeDataMaps;
import net.neoforged.neoforge.registries.datamaps.builtin.Strippable;
import net.voidkin.voidkin.block.ModBlocks;
import net.voidkin.voidkin.item.ModItems;

import java.util.concurrent.CompletableFuture;

public class ModDataMapProvider extends DataMapProvider {
    /**
     * Create a new provider.
     *
     * @param packOutput     the output location
     * @param lookupProvider a {@linkplain CompletableFuture} supplying the registries
     */
    protected ModDataMapProvider(PackOutput packOutput, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(packOutput, lookupProvider);
    }

    @Override
    protected void gather(HolderLookup.Provider provider) {
        builder(NeoForgeDataMaps.COMPOSTABLES)
                .add(ModItems.STRAWBERRY_SEEDS.getId(), new Compostable(0.3f),false)
                .add(ModItems.STRAWBERRY.getId(), new Compostable(0.4f),false)
                .add(ModItems.DARK_SEEDS.getId(), new Compostable(0.5f),false)
                .add(ModItems.DARK_STAR_FRUIT.getId(), new Compostable(0.7f),false);
        builder(NeoForgeDataMaps.STRIPPABLES)
                .add(ModBlocks.DARK_LOG, new Strippable(ModBlocks.STRIPPED_DARK_LOG.get()), false)
                .add(ModBlocks.DARK_WOOD, new Strippable(ModBlocks.STRIPPED_DARK_WOOD.get()), false)
                .add(ModBlocks.BLOOD_LOG, new Strippable(ModBlocks.STRIPPED_BLOOD_LOG.get()), false)
                .add(ModBlocks.BLOOD_WOOD, new Strippable(ModBlocks.STRIPPED_BLOOD_WOOD.get()), false)
                .add(ModBlocks.VOID_LOG, new Strippable(ModBlocks.STRIPPED_VOID_LOG.get()), false)
                .add(ModBlocks.VOID_WOOD, new Strippable(ModBlocks.STRIPPED_VOID_WOOD.get()), false)
                .add(ModBlocks.VERAWOOD_LOG, new Strippable(ModBlocks.STRIPPED_VERAWOOD_LOG.get()), false)
                .add(ModBlocks.VERAWOOD_WOOD, new Strippable(ModBlocks.STRIPPED_VERAWOOD_WOOD.get()), false);

    }
}
