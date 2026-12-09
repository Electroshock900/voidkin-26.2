package net.voidkin.voidkin.worldgen.dimension;

import net.minecraft.tags.TimelineTags;
import net.minecraft.util.ARGB;
import net.minecraft.world.attribute.EnvironmentAttribute;
import net.minecraft.world.attribute.EnvironmentAttributeMap;
import net.minecraft.world.attribute.EnvironmentAttributes;
import net.minecraft.world.clock.WorldClocks;
import net.minecraft.world.level.CardinalLighting;
import net.voidkin.voidkin.Voidkin;
import net.voidkin.voidkin.worldgen.biomes.ModBiomes;
import com.mojang.datafixers.util.Pair;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.valueproviders.ConstantInt;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.biome.*;
import net.minecraft.world.level.dimension.BuiltinDimensionTypes;
import net.minecraft.world.level.dimension.DimensionType;
import net.minecraft.world.level.dimension.LevelStem;
import net.minecraft.world.level.levelgen.NoiseBasedChunkGenerator;
import net.minecraft.world.level.levelgen.NoiseGeneratorSettings;

import java.util.List;
import java.util.Optional;
import java.util.OptionalLong;

public class ModDimensions {
    //LEVEL STEMS
    public static final ResourceKey<LevelStem> DEATH_DIM_KEY = ResourceKey.create(Registries.LEVEL_STEM,
            Identifier.fromNamespaceAndPath(Voidkin.MODID, "death_dim"));
    //LEVELS
    public static final ResourceKey<Level> DEATH_DIM_LEVEL_KEY = ResourceKey.create(Registries.DIMENSION,
            Identifier.fromNamespaceAndPath(Voidkin.MODID, "death_dim"));
    //DIMENSION TYPES
    public static final ResourceKey<DimensionType> DEATH_DIM_TYPE = ResourceKey.create(Registries.DIMENSION_TYPE,
            Identifier.fromNamespaceAndPath(Voidkin.MODID, "death_dim_type"));


    public static void bootstrapType(BootstrapContext<DimensionType> context) {
        var blocks = context.lookup(Registries.BLOCK);
        var timelines = context.lookup(Registries.TIMELINE);
        var clocks = context.lookup(Registries.WORLD_CLOCK);
        context.register(DEATH_DIM_TYPE, new DimensionType(
                false,
                true,
                false,
                false,
                13.0D,
                -64,
                320,
                320,
                blocks.getOrThrow(BlockTags.INFINIBURN_OVERWORLD),
                1.5f,
                new DimensionType.MonsterSettings(ConstantInt.of(0), 0),
                DimensionType.Skybox.END,
                CardinalLighting.Type.DEFAULT,
                EnvironmentAttributeMap.builder()
                        .set(EnvironmentAttributes.FOG_COLOR, ARGB.color(155, 25, 2, 36))
                        .set(EnvironmentAttributes.AMBIENT_LIGHT_COLOR, ARGB.color(155, 25, 2, 36))
                .build(),
                timelines.getOrThrow(TimelineTags.IN_OVERWORLD),
                Optional.of(clocks.getOrThrow(WorldClocks.OVERWORLD))
        ));
    }

    public static void bootstrapStem(BootstrapContext<LevelStem> context) {
        var biomeRegistry = context.lookup(Registries.BIOME);
        var dimTypes = context.lookup(Registries.DIMENSION_TYPE);
        var noiseGenSettings = context.lookup(Registries.NOISE_SETTINGS);

         NoiseBasedChunkGenerator wrappedChunkGenerator = new NoiseBasedChunkGenerator(
                 new FixedBiomeSource(biomeRegistry.getOrThrow(ModBiomes.DARK_BIOME)),
                noiseGenSettings.getOrThrow(NoiseGeneratorSettings.AMPLIFIED));

        NoiseBasedChunkGenerator noiseBasedChunkGenerator = new NoiseBasedChunkGenerator(
                MultiNoiseBiomeSource.createFromList(
                        new Climate.ParameterList<>(List.of(
                                Pair.of(Climate.parameters(0.4F, 0.0F, 0.2F, 0.1F, 0.3F, 0.7F, 0.2F), biomeRegistry.getOrThrow(ModBiomes.DARK_BIOME)),
                                Pair.of(Climate.parameters(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F), biomeRegistry.getOrThrow(ModBiomes.BLOOD_BIOME)),
                                //Pair.of(Climate.parameters(0.1F, 0.2F, 0.0F, 0.2F, 0.0F, 0.0F, 0.0F), biomeRegistry.getOrThrow(Biomes.BIRCH_FOREST)),
                                Pair.of(Climate.parameters(0.3F, 0.6F, 0.1F, 0.1F, 0.4F, 0.0F, 0.0F), biomeRegistry.getOrThrow(Biomes.OCEAN)),
                                Pair.of(Climate.parameters(0.1F, 0.6F, 0.1F, 0.1F, 0.0F, 0.0F, 0.0F), biomeRegistry.getOrThrow(ModBiomes.BLOOD_OCEAN)),

                                Pair.of(Climate.parameters(0.4F, 0.3F, 0.2F, 0.1F, 0.0F, 0.0F, 0.0F), biomeRegistry.getOrThrow(Biomes.DARK_FOREST)),
                                Pair.of(Climate.parameters(0.0F, 0.4F, 0.3F, 0.1F, 0.0F, 0.2F, 0.3F), biomeRegistry.getOrThrow(ModBiomes.DARKLANDS))

                        ))),
                noiseGenSettings.getOrThrow(NoiseGeneratorSettings.AMPLIFIED));

        //LevelStem stem = new LevelStem(dimTypes.getOrThrow(ModDimensions.DEATH_DIM_TYPE), wrappedChunkGenerator);
        LevelStem deathStem = new LevelStem(dimTypes.getOrThrow(ModDimensions.DEATH_DIM_TYPE), noiseBasedChunkGenerator);

        context.register(DEATH_DIM_KEY, deathStem);
    }
}


