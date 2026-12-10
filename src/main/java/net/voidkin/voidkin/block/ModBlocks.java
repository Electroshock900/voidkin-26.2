package net.voidkin.voidkin.block;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.ColorRGBA;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.voidkin.voidkin.Voidkin;
import net.voidkin.voidkin.block.custom.*;
import net.voidkin.voidkin.block.custom.flames.ChaoticFireBlock;
import net.voidkin.voidkin.block.custom.flames.DarkFlameBlock;
import net.voidkin.voidkin.block.custom.flames.EtherealFireBlock;
import net.voidkin.voidkin.block.custom.flowers.VoidRoseFlower;
import net.voidkin.voidkin.block.custom.fluids.ShimmerFluidBlock;
import net.voidkin.voidkin.block.custom.signs.ModHangingSignBlock;
import net.voidkin.voidkin.block.custom.signs.ModStandingSignBlock;
import net.voidkin.voidkin.block.custom.signs.ModWallHangingSignBlock;
import net.voidkin.voidkin.block.custom.signs.ModWallSignBlock;
import net.voidkin.voidkin.block.types.BloodDripBlock;
import net.voidkin.voidkin.block.types.ModFlammableRotatedPillarBlock;
import net.voidkin.voidkin.effect.ModEffects;
import net.voidkin.voidkin.fluid.ModFluids;
import net.voidkin.voidkin.item.ModItems;
import net.voidkin.voidkin.particles.ModParticles;
import net.voidkin.voidkin.sounds.ModSounds;
import net.voidkin.voidkin.util.ModWoodTypes;
import net.voidkin.voidkin.worldgen.tree.ModTreeGrowers;

import java.util.Optional;
import java.util.function.Function;

public class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS =
            DeferredRegister.createBlocks(Voidkin.MOD_ID);

    public static final DeferredBlock<Block> DARK_SHARD_ORE = registerBlock("dark_shard_ore",
            properties -> new Block(properties.ofFullCopy(Blocks.STONE).strength(2.0f,2.0f).requiresCorrectToolForDrops()));
    public static final DeferredBlock<Block> DEEPSLATE_DARK_SHARD_ORE = registerBlock("deepslate_dark_shard_ore",
            properties -> new Block(properties.ofFullCopy(Blocks.STONE).strength(2.0f,2.0f).requiresCorrectToolForDrops()));
    public static final DeferredBlock<Block> NETHER_DARK_SHARD_ORE = registerBlock("nether_dark_shard_ore",
            properties -> new Block(properties.ofFullCopy(Blocks.STONE).strength(2.0f,2.0f).requiresCorrectToolForDrops()));
    public static final DeferredBlock<Block> END_DARK_SHARD_ORE = registerBlock("end_dark_shard_ore",
            properties -> new Block(properties.ofFullCopy(Blocks.STONE).strength(2.0f,2.0f).requiresCorrectToolForDrops()));


    public static final DeferredBlock<Block> DARKNESS_BLOCK = registerBlock("darkness_block",
            properties -> new Block(properties.ofFullCopy(Blocks.SNOW).strength(2.0f,2.0f).requiresCorrectToolForDrops()));
    public static final DeferredBlock<Block> RAW_DARKNESS_BLOCK = registerBlock("raw_darkness_block",
            properties -> new Block(properties.ofFullCopy(Blocks.SNOW).strength(2.0f,2.0f).requiresCorrectToolForDrops()));


    public static final DeferredBlock<Block> BCR = registerBlock("bchickenraw",
            properties -> new Block(properties.ofFullCopy(Blocks.SLIME_BLOCK)));
    public static final DeferredBlock<Block> BCC = registerBlock("bchickencooked",
            properties -> new Block(properties.ofFullCopy(Blocks.SLIME_BLOCK)));
    public static final DeferredBlock<Block> BPR = registerBlock("bporkchopraw",
            properties -> new Block(properties.ofFullCopy(Blocks.SLIME_BLOCK)));
    public static final DeferredBlock<Block> BPC = registerBlock("bporkchopcooked",
            properties -> new Block(properties.ofFullCopy(Blocks.SLIME_BLOCK)));
    public static final DeferredBlock<Block> BBR = registerBlock("bbeefraw",
            properties -> new Block(properties.ofFullCopy(Blocks.SLIME_BLOCK)));
    public static final DeferredBlock<Block> BBC = registerBlock("bbeefcooked",
            properties -> new Block(properties.ofFullCopy(Blocks.SLIME_BLOCK)));
    public static final DeferredBlock<Block> BMR = registerBlock("bmuttonraw",
            properties -> new Block(properties.ofFullCopy(Blocks.SLIME_BLOCK)));
    public static final DeferredBlock<Block> BMC = registerBlock("bmuttoncooked",
            properties -> new Block(properties.ofFullCopy(Blocks.SLIME_BLOCK)));


    public static final DeferredBlock<Block> DEATH_BLOCK = registerBlock("death_block",
            properties -> new Block(properties.ofFullCopy(Blocks.SNOW)));
    //CACTUS
    public static final DeferredBlock<Block> ANTI_CACTUS = registerBlock("anti_cactus",
            properties -> new CactusBlock(properties.ofFullCopy(Blocks.CACTUS)));
    public static final DeferredBlock<Block> DARK_CACTUS = registerBlock("dark_cactus",
            properties -> new CactusBlock(properties.ofFullCopy(Blocks.CACTUS)));
    public static final DeferredBlock<Block> BLOOD_CACTUS = registerBlock("blood_cactus",
            properties -> new CactusBlock(properties.ofFullCopy(Blocks.CACTUS)));
    public static final DeferredBlock<Block> END_CACTUS = registerBlock("end_cactus",
            properties -> new CactusBlock(properties.ofFullCopy(Blocks.CACTUS)));

  
    public static final DeferredBlock<Block> POTTED_ANTI_CACTUS = BLOCKS.registerBlock("potted_anti_cactus",
            properties -> new FlowerPotBlock(() -> ((FlowerPotBlock) Blocks.FLOWER_POT), ANTI_CACTUS,
                    properties.noOcclusion()));
    public static final DeferredBlock<Block> POTTED_DARK_CACTUS = BLOCKS.registerBlock("potted_dark_cactus",
            properties -> new FlowerPotBlock(() -> ((FlowerPotBlock) Blocks.FLOWER_POT), ModBlocks.DARK_CACTUS,
                    properties.ofFullCopy(Blocks.POTTED_CACTUS).noOcclusion()));
    public static final DeferredBlock<Block> POTTED_BLOOD_CACTUS = BLOCKS.registerBlock("potted_blood_cactus",
            properties -> new FlowerPotBlock(() -> ((FlowerPotBlock) Blocks.FLOWER_POT), ModBlocks.BLOOD_CACTUS,
                    properties.ofFullCopy(Blocks.POTTED_CACTUS).noOcclusion()));
    public static final DeferredBlock<Block> POTTED_END_CACTUS = BLOCKS.registerBlock("potted_end_cactus",
            properties -> new FlowerPotBlock(() -> ((FlowerPotBlock) Blocks.FLOWER_POT), ModBlocks.END_CACTUS,
                    properties.ofFullCopy(Blocks.POTTED_CACTUS).noOcclusion()));

    public static final DeferredBlock<Block> DARK_PLANT = BLOCKS.registerBlock("dark_plant",
            properties -> new DarkPlantCrop(properties.randomTicks().instabreak().noCollision().sound(SoundType.CROP).pushReaction(PushReaction.DESTROY)));

    public static final DeferredBlock<Block> STRAWBERRY_BUSH = BLOCKS.registerBlock("strawberry_bush",
            properties -> new StrawberryBushBlock(properties.randomTicks().noCollision().sound(SoundType.SWEET_BERRY_BUSH).pushReaction(PushReaction.DESTROY)));


    //DARK WOOD STUFF

    public static final DeferredBlock<Block> DARK_SAPLING = registerBlock("dark_sapling", properties -> new SaplingBlock(ModTreeGrowers.DARK, properties.ofFullCopy(Blocks.DARK_OAK_SAPLING)));
    public static final DeferredBlock<Block> POTTED_DARK_SAPLING = BLOCKS.registerBlock("potted_dark_sapling", properties -> new FlowerPotBlock(() -> ((FlowerPotBlock) Blocks.FLOWER_POT), DARK_SAPLING, properties
            .instabreak().noOcclusion().pushReaction(PushReaction.DESTROY)));
    public static final DeferredBlock<Block> DARK_LOG = registerBlock("dark_log", properties -> new ModFlammableRotatedPillarBlock(properties.ofFullCopy(Blocks.DARK_OAK_LOG).requiresCorrectToolForDrops().strength(5.0F)));
    public static final DeferredBlock<Block> DARK_WOOD = registerBlock("dark_wood", properties -> new ModFlammableRotatedPillarBlock(properties.ofFullCopy(Blocks.DARK_OAK_WOOD).requiresCorrectToolForDrops().strength(5.0F)));
    public static final DeferredBlock<Block> DARK_LEAVES = registerBlock("dark_leaves", properties -> new TintedParticleLeavesBlock(1.2f,properties.ofFullCopy(Blocks.DARK_OAK_LEAVES)));

    public static final DeferredBlock<Block> STRIPPED_DARK_LOG = registerBlock("stripped_dark_log", properties -> new ModFlammableRotatedPillarBlock(properties.ofFullCopy(Blocks.STRIPPED_DARK_OAK_LOG).requiresCorrectToolForDrops().strength(5.0F)));
    public static final DeferredBlock<Block> STRIPPED_DARK_WOOD = registerBlock("stripped_dark_wood", properties -> new ModFlammableRotatedPillarBlock(properties.ofFullCopy(Blocks.STRIPPED_DARK_OAK_WOOD).requiresCorrectToolForDrops().strength(5.0F)));
    public static final DeferredBlock<Block> DARK_PLANKS = registerBlock("dark_planks", properties -> new ModFlammableRotatedPillarBlock(properties.ofFullCopy(Blocks.DARK_OAK_PLANKS).requiresCorrectToolForDrops().strength(5.0F)));


    public static final DeferredBlock<Block> DARK_STAIRS = registerBlock("dark_stairs",
            properties -> new StairBlock(ModBlocks.DARK_PLANKS.get().defaultBlockState(),
                    properties.ofFullCopy(Blocks.DARK_OAK_STAIRS) ));

    public static final DeferredBlock<Block> DARK_SLAB = registerBlock("dark_slab",
            properties -> new SlabBlock(properties.ofFullCopy(Blocks.DARK_OAK_SLAB) ));

    public static final DeferredBlock<Block> DARK_BUTTON = registerBlock("dark_button",
            properties -> new ButtonBlock(BlockSetType.DARK_OAK, 10, properties.ofFullCopy(Blocks.STONE_BUTTON).sound(SoundType.WOOD) ));
    public static final DeferredBlock<Block> DARK_PRESSURE_PLATE = registerBlock("dark_pressure_plate",
            properties -> new PressurePlateBlock(BlockSetType.DARK_OAK, properties.ofFullCopy(Blocks.IRON_BLOCK).sound(SoundType.WOOD)));

    public static final DeferredBlock<Block> DARK_FENCE = registerBlock("dark_fence",
            properties -> new FenceBlock(properties.ofFullCopy(Blocks.DARK_OAK_FENCE) ));
    public static final DeferredBlock<Block> DARK_FENCE_GATE = registerBlock("dark_fence_gate",
            properties -> new FenceGateBlock(Optional.ofNullable(ModWoodTypes.DARK),properties.ofFullCopy(Blocks.IRON_BLOCK).sound(SoundType.WOOD), Optional.of(SoundEvents.ANVIL_PLACE), Optional.of(SoundEvents.ANVIL_BREAK)));
    public static final DeferredBlock<Block> DARK_WALL = registerBlock("dark_wall",
            properties -> new WallBlock(properties.ofFullCopy(Blocks.IRON_BLOCK).sound(SoundType.WOOD)));

    public static final DeferredBlock<Block> DARK_DOOR = registerBlock("dark_door",
            properties -> new DoorBlock(BlockSetType.DARK_OAK,properties.ofFullCopy(Blocks.IRON_BLOCK).sound(SoundType.WOOD).noOcclusion()));
    public static final DeferredBlock<Block> DARK_TRAPDOOR = registerBlock("dark_trapdoor",
            properties -> new TrapDoorBlock(BlockSetType.DARK_OAK,properties.ofFullCopy(Blocks.IRON_BLOCK).sound(SoundType.WOOD).noOcclusion()));


    //BLOOD WOOD STUFF

    public static final DeferredBlock<Block> BLOOD_SAPLING = registerBlock("blood_sapling", properties -> new SaplingBlock(ModTreeGrowers.BLOOD, properties.ofFullCopy(Blocks.DARK_OAK_SAPLING)));
    public static final DeferredBlock<Block> POTTED_BLOOD_SAPLING = BLOCKS.registerBlock("potted_blood_sapling", properties -> new FlowerPotBlock(() -> ((FlowerPotBlock) Blocks.FLOWER_POT), BLOOD_SAPLING, properties
            .instabreak().noOcclusion().pushReaction(PushReaction.DESTROY)));
    public static final DeferredBlock<Block> BLOOD_LOG = registerBlock("blood_log", properties -> new ModFlammableRotatedPillarBlock(properties.ofFullCopy(Blocks.DARK_OAK_LOG).requiresCorrectToolForDrops().strength(5.0F)));
    public static final DeferredBlock<Block> BLOOD_WOOD = registerBlock("blood_wood", properties -> new ModFlammableRotatedPillarBlock(properties.ofFullCopy(Blocks.DARK_OAK_WOOD).requiresCorrectToolForDrops().strength(5.0F)));
    public static final DeferredBlock<Block> STRIPPED_BLOOD_LOG = registerBlock("stripped_blood_log", properties -> new ModFlammableRotatedPillarBlock(properties.ofFullCopy(Blocks.STRIPPED_DARK_OAK_LOG).requiresCorrectToolForDrops().strength(5.0F)));
    public static final DeferredBlock<Block> STRIPPED_BLOOD_WOOD = registerBlock("stripped_blood_wood", properties -> new ModFlammableRotatedPillarBlock(properties.ofFullCopy(Blocks.STRIPPED_DARK_OAK_WOOD).requiresCorrectToolForDrops().strength(5.0F)));
    public static final DeferredBlock<Block> BLOOD_PLANKS = registerBlock("blood_planks", properties -> new ModFlammableRotatedPillarBlock(properties.ofFullCopy(Blocks.DARK_OAK_PLANKS).requiresCorrectToolForDrops().strength(5.0F)));
    public static final DeferredBlock<Block> BLOOD_LEAVES = registerBlock("blood_leaves", properties -> new UntintedParticleLeavesBlock(10f, ModParticles.DRIPPING_BLOOD.get(), properties.ofFullCopy(Blocks.DARK_OAK_LEAVES)));

    public static final DeferredBlock<Block> BLOOD_STAIRS = registerBlock("blood_stairs",
            properties -> new StairBlock(ModBlocks.BLOOD_PLANKS.get().defaultBlockState(),
                    properties.ofFullCopy(Blocks.DARK_OAK_STAIRS) ));
    public static final DeferredBlock<Block> BLOOD_SLAB = registerBlock("blood_slab",
            properties -> new SlabBlock(properties.ofFullCopy(Blocks.DARK_OAK_SLAB) ));
    public static final DeferredBlock<Block> BLOOD_DOOR = registerBlock("blood_door",
            properties -> new DoorBlock(BlockSetType.DARK_OAK,properties.ofFullCopy(Blocks.DARK_OAK_DOOR)));

    public static final DeferredBlock<Block> BLOOD_BUTTON = registerBlock("blood_button",
            properties -> new ButtonBlock(BlockSetType.DARK_OAK,10,properties.ofFullCopy(Blocks.STONE_BUTTON).sound(SoundType.WOOD)
            ));
    public static final DeferredBlock<Block> BLOOD_PRESSURE_PLATE = registerBlock("blood_pressure_plate",
            properties -> new PressurePlateBlock(BlockSetType.DARK_OAK,properties.ofFullCopy(Blocks.IRON_BLOCK).sound(SoundType.WOOD)
            ));

    public static final DeferredBlock<Block> BLOOD_FENCE = registerBlock("blood_fence",
            properties -> new FenceBlock(properties.ofFullCopy(Blocks.DARK_OAK_FENCE) ));
    public static final DeferredBlock<Block> BLOOD_FENCE_GATE = registerBlock("blood_fence_gate",
            properties -> new FenceGateBlock(Optional.ofNullable(ModWoodTypes.BLOOD),properties.ofFullCopy(Blocks.DARK_OAK_FENCE_GATE).sound(SoundType.WOOD), Optional.of(SoundEvents.ANVIL_PLACE), Optional.of(SoundEvents.ANVIL_BREAK)));
    public static final DeferredBlock<Block> BLOOD_WALL = registerBlock("blood_wall",
            properties -> new WallBlock(properties.ofFullCopy(Blocks.IRON_BLOCK).sound(SoundType.WOOD)));
    public static final DeferredBlock<Block> BLOOD_TRAPDOOR = registerBlock("blood_trapdoor",
            properties -> new TrapDoorBlock(BlockSetType.DARK_OAK,properties.ofFullCopy(Blocks.IRON_BLOCK).sound(SoundType.WOOD).noOcclusion()));


    //VOID WOOD STUFF

    public static final DeferredBlock<Block> VOID_SAPLING = registerBlock("void_sapling", properties -> new SaplingBlock(ModTreeGrowers.VOID, properties.ofFullCopy(Blocks.DARK_OAK_SAPLING)));
    public static final DeferredBlock<Block> POTTED_VOID_SAPLING = BLOCKS.registerBlock("potted_void_sapling", properties -> new FlowerPotBlock(() -> ((FlowerPotBlock) Blocks.FLOWER_POT), VOID_SAPLING, properties
            .instabreak().noOcclusion().pushReaction(PushReaction.DESTROY)));
    public static final DeferredBlock<Block> VOID_LOG = registerBlock("void_log", properties -> new ModFlammableRotatedPillarBlock(properties.ofFullCopy(Blocks.DARK_OAK_LOG).requiresCorrectToolForDrops().strength(5.0F)));
    public static final DeferredBlock<Block> VOID_WOOD = registerBlock("void_wood", properties -> new ModFlammableRotatedPillarBlock(properties.ofFullCopy(Blocks.DARK_OAK_WOOD).requiresCorrectToolForDrops().strength(5.0F)));
    public static final DeferredBlock<Block> STRIPPED_VOID_LOG = registerBlock("stripped_void_log", properties -> new ModFlammableRotatedPillarBlock(properties.ofFullCopy(Blocks.STRIPPED_DARK_OAK_LOG).requiresCorrectToolForDrops().strength(5.0F)));
    public static final DeferredBlock<Block> STRIPPED_VOID_WOOD = registerBlock("stripped_void_wood", properties -> new ModFlammableRotatedPillarBlock(properties.ofFullCopy(Blocks.STRIPPED_DARK_OAK_WOOD).requiresCorrectToolForDrops().strength(5.0F)));
    public static final DeferredBlock<Block> VOID_PLANKS = registerBlock("void_planks", properties -> new ModFlammableRotatedPillarBlock(properties.ofFullCopy(Blocks.DARK_OAK_PLANKS).requiresCorrectToolForDrops().strength(5.0F)));
    public static final DeferredBlock<Block> VOID_LEAVES = registerBlock("void_leaves", properties -> new UntintedParticleLeavesBlock(1.2f, ParticleTypes.PORTAL, properties.ofFullCopy(Blocks.DARK_OAK_LEAVES)));

    public static final DeferredBlock<Block> VOID_STAIRS = registerBlock("void_stairs",
            properties -> new StairBlock(ModBlocks.VOID_PLANKS.get().defaultBlockState(), properties.ofFullCopy(Blocks.DARK_OAK_STAIRS) ));
    public static final DeferredBlock<Block> VOID_SLAB = registerBlock("void_slab",
            properties -> new SlabBlock(properties.ofFullCopy(Blocks.DARK_OAK_SLAB) ));
    public static final DeferredBlock<Block> VOID_DOOR = registerBlock("void_door",
            properties -> new DoorBlock(BlockSetType.DARK_OAK,properties.ofFullCopy(Blocks.DARK_OAK_DOOR)));

    public static final DeferredBlock<Block> VOID_BUTTON = registerBlock("void_button",
            properties -> new ButtonBlock(BlockSetType.DARK_OAK, 10,properties.ofFullCopy(Blocks.STONE_BUTTON).sound(SoundType.WOOD)
            ));
    public static final DeferredBlock<Block> VOID_PRESSURE_PLATE = registerBlock("void_pressure_plate",
            properties -> new PressurePlateBlock(BlockSetType.DARK_OAK,properties.ofFullCopy(Blocks.IRON_BLOCK).sound(SoundType.WOOD)));

    public static final DeferredBlock<Block> VOID_FENCE = registerBlock("void_fence",
            properties -> new FenceBlock(properties.ofFullCopy(Blocks.DARK_OAK_FENCE) ));
    public static final DeferredBlock<Block> VOID_FENCE_GATE = registerBlock("void_fence_gate",
            properties -> new FenceGateBlock(Optional.ofNullable(ModWoodTypes.VOID),properties.ofFullCopy(Blocks.IRON_BLOCK).sound(SoundType.WOOD), Optional.of(SoundEvents.ANVIL_PLACE), Optional.of(SoundEvents.ANVIL_BREAK)));
    public static final DeferredBlock<Block> VOID_WALL = registerBlock("void_wall",
            properties -> new WallBlock(properties.ofFullCopy(Blocks.IRON_BLOCK).sound(SoundType.WOOD)));
    public static final DeferredBlock<Block> VOID_TRAPDOOR = registerBlock("void_trapdoor",
            properties -> new TrapDoorBlock(BlockSetType.DARK_OAK,properties.ofFullCopy(Blocks.IRON_BLOCK).sound(SoundType.WOOD).noOcclusion()));


    //VERAWOOD WOOD STUFF

    public static final DeferredBlock<Block> VERAWOOD_SAPLING = registerBlock("verawood_sapling", properties -> new SaplingBlock(ModTreeGrowers.VERAWOOD, properties.ofFullCopy(Blocks.DARK_OAK_SAPLING)));
    public static final DeferredBlock<Block> POTTED_VERAWOOD_SAPLING = BLOCKS.registerBlock("potted_verawood_sapling", properties -> new FlowerPotBlock(() -> ((FlowerPotBlock) Blocks.FLOWER_POT), VERAWOOD_SAPLING, properties
            .instabreak().noOcclusion().pushReaction(PushReaction.DESTROY)));
    public static final DeferredBlock<Block> VERAWOOD_LOG = registerBlock("verawood_log", properties -> new ModFlammableRotatedPillarBlock(properties.ofFullCopy(Blocks.DARK_OAK_LOG).requiresCorrectToolForDrops().strength(5.0F)));
    public static final DeferredBlock<Block> VERAWOOD_WOOD = registerBlock("verawood_wood", properties -> new ModFlammableRotatedPillarBlock(properties.ofFullCopy(Blocks.DARK_OAK_WOOD).requiresCorrectToolForDrops().strength(5.0F)));
    public static final DeferredBlock<Block> STRIPPED_VERAWOOD_LOG = registerBlock("stripped_verawood_log", properties -> new ModFlammableRotatedPillarBlock(properties.ofFullCopy(Blocks.STRIPPED_DARK_OAK_LOG).requiresCorrectToolForDrops().strength(5.0F)));
    public static final DeferredBlock<Block> STRIPPED_VERAWOOD_WOOD = registerBlock("stripped_verawood_wood", properties -> new ModFlammableRotatedPillarBlock(properties.ofFullCopy(Blocks.STRIPPED_DARK_OAK_WOOD).requiresCorrectToolForDrops().strength(5.0F)));
    public static final DeferredBlock<Block> VERAWOOD_PLANKS = registerBlock("verawood_planks", properties -> new ModFlammableRotatedPillarBlock(properties.ofFullCopy(Blocks.DARK_OAK_PLANKS).requiresCorrectToolForDrops().strength(5.0F)));
    public static final DeferredBlock<Block> VERAWOOD_LEAVES = registerBlock("verawood_leaves", properties -> new UntintedParticleLeavesBlock(0.01f, ParticleTypes.CHERRY_LEAVES, properties.ofFullCopy(Blocks.DARK_OAK_LEAVES)));

    public static final DeferredBlock<Block> VERAWOOD_STAIRS = registerBlock("verawood_stairs",
            properties -> new StairBlock(ModBlocks.VERAWOOD_PLANKS.get().defaultBlockState(), properties.ofFullCopy(Blocks.DARK_OAK_STAIRS) ));
    public static final DeferredBlock<Block> VERAWOOD_SLAB = registerBlock("verawood_slab",
            properties -> new SlabBlock(properties.ofFullCopy(Blocks.DARK_OAK_SLAB) ));
    public static final DeferredBlock<Block> VERAWOOD_DOOR = registerBlock("verawood_door",
            properties -> new DoorBlock(BlockSetType.DARK_OAK,properties.ofFullCopy(Blocks.DARK_OAK_DOOR)));

    public static final DeferredBlock<Block> VERAWOOD_BUTTON = registerBlock("verawood_button",
            properties -> new ButtonBlock(BlockSetType.DARK_OAK, 10,properties.ofFullCopy(Blocks.STONE_BUTTON).sound(SoundType.WOOD)
            ));
    public static final DeferredBlock<Block> VERAWOOD_PRESSURE_PLATE = registerBlock("verawood_pressure_plate",
            properties -> new PressurePlateBlock(BlockSetType.DARK_OAK,properties.ofFullCopy(Blocks.IRON_BLOCK).sound(SoundType.WOOD)));

    public static final DeferredBlock<Block> VERAWOOD_FENCE = registerBlock("verawood_fence",
            properties -> new FenceBlock(properties.ofFullCopy(Blocks.DARK_OAK_FENCE) ));
    public static final DeferredBlock<Block> VERAWOOD_FENCE_GATE = registerBlock("verawood_fence_gate",
            properties -> new FenceGateBlock(Optional.ofNullable(ModWoodTypes.VERAWOOD),properties.ofFullCopy(Blocks.IRON_BLOCK).sound(SoundType.WOOD), Optional.of(SoundEvents.ANVIL_PLACE), Optional.of(SoundEvents.ANVIL_BREAK)));
    public static final DeferredBlock<Block> VERAWOOD_WALL = registerBlock("verawood_wall",
            properties -> new WallBlock(properties.ofFullCopy(Blocks.IRON_BLOCK).sound(SoundType.WOOD)));
    public static final DeferredBlock<Block> VERAWOOD_TRAPDOOR = registerBlock("verawood_trapdoor",
            properties -> new TrapDoorBlock(BlockSetType.DARK_OAK,properties.ofFullCopy(Blocks.IRON_BLOCK).sound(SoundType.WOOD).noOcclusion()));


    //BUCKETS
    public static final DeferredBlock<LiquidBlock> SOAP_WATER_BLOCK = registerBlock("soap_water_block",
            properties -> new LiquidBlock(ModFluids.SOURCE_SOAP_WATER.get(), properties.ofFullCopy(Blocks.WATER).noLootTable()));
    public static final DeferredBlock<LiquidBlock> ENDER_BLOOD_BLOCK = registerBlock("ender_blood_block",
            properties -> new LiquidBlock(ModFluids.SOURCE_ENDER_BLOOD.get(), properties.ofFullCopy(Blocks.WATER).noLootTable()));
    public static final DeferredBlock<LiquidBlock> BLOOD_BLOCK = registerBlock("blood_block",
            properties -> new LiquidBlock(ModFluids.SOURCE_BLOOD.get(), properties.ofFullCopy(Blocks.WATER).noLootTable()));
    public static final DeferredBlock<LiquidBlock> DARK_ESSENCE_BLOCK = registerBlock("dark_essence_block",
            properties -> new LiquidBlock(ModFluids.SOURCE_DARK_ESSENCE.get(), properties.ofFullCopy(Blocks.WATER).noLootTable().pushReaction(PushReaction.DESTROY)));
    public static final DeferredBlock<LiquidBlock> DEITY_BLOOD_BLOCK = registerBlock("deity_blood_block",
            properties -> new LiquidBlock(ModFluids.SOURCE_DEITY_BLOOD.get(), properties.of().noLootTable().pushReaction(PushReaction.DESTROY)));

    public static final DeferredBlock<LiquidBlock> VOID_LAVA_BLOCK = registerBlock("void_lava_block",
            properties -> new LiquidBlock(ModFluids.SOURCE_VOID_LAVA.get(), properties.ofFullCopy(Blocks.WATER).noLootTable()));
    public static final DeferredBlock<LiquidBlock> SHIMMER_BLOCK = registerBlock("shimmer_block",
            properties -> new ShimmerFluidBlock(ModFluids.SOURCE_SHIMMER.get(), properties.ofFullCopy(Blocks.WATER).noLootTable()));
    /*public static final DeferredBlock<LiquidBlock> ESSENCE_BLOCK = registerBlock("dark_essence_block",
            properties -> new LiquidBlock(ModFluids.SOURCE_ESSENCE, properties.ofFullCopy(Blocks.WATER).noLootTable()));*/


    public static final DeferredBlock<Block> VOID_LANTERN = registerBlock("void_lantern",
            properties -> new LanternBlock(properties.of()));


    public static final DeferredBlock<Block> BLOOD_COAGULATED = registerBlock("blood_coagulated",
            properties -> new CoagulatedBloodBlock(properties.of()));
    public static final DeferredBlock<Block> BLOOD_CONGEALED = registerBlock("blood_congealed",
            properties -> new CongealedBloodBlock(properties.of()));
    public static final DeferredBlock<Block> BLEEDING_DEITY_BLOCK = registerBlock("bleeding_deity_block",
            properties -> new DeityBloodBlock(properties.of()));


    //DARK BIOME STUFF
    public static final DeferredBlock<Block> DARK_GRASS = registerBlock("dark_grass_block",
            properties -> new Block(properties.ofFullCopy(Blocks.GRASS_BLOCK)));
    public static final DeferredBlock<Block> DARK_DIRT = registerBlock("dark_dirt",
            properties -> new Block(properties.ofFullCopy(Blocks.DIRT)));

    public static final DeferredBlock<Block> DARK_STONE = registerBlock("dark_stone",
            properties -> new Block(properties.ofFullCopy(Blocks.STONE)));
    public static final DeferredBlock<Block> DARK_STONE_SLAB = registerBlock("dark_stone_slab",
            properties -> new SlabBlock(properties.ofFullCopy(Blocks.STONE_BRICK_WALL)));
    public static final DeferredBlock<Block> DARK_STONE_STAIRS = registerBlock("dark_stone_stairs",
            properties -> new StairBlock(ModBlocks.DARK_STONE.get().defaultBlockState(),properties.ofFullCopy(Blocks.STONE_SLAB)));
    public static final DeferredBlock<Block> DARK_STONE_WALL = registerBlock("dark_stone_wall",
            properties -> new WallBlock(properties.ofFullCopy(Blocks.IRON_BLOCK).sound(SoundType.WOOD)));


    public static final DeferredBlock<Block> DARK_COBBLESTONE = registerBlock("dark_cobblestone",
            properties -> new Block(properties.ofFullCopy(Blocks.STONE)));
    public static final DeferredBlock<Block> DARK_COBBLESTONE_SLAB = registerBlock("dark_cobblestone_slab",
            properties -> new SlabBlock(properties.ofFullCopy(Blocks.STONE_SLAB)));
    public static final DeferredBlock<Block> DARK_COBBLESTONE_STAIRS = registerBlock("dark_cobblestone_stairs",
            properties -> new StairBlock(ModBlocks.DARK_COBBLESTONE.get().defaultBlockState(),properties.ofFullCopy(Blocks.STONE_SLAB)));
    public static final DeferredBlock<Block> DARK_COBBLESTONE_WALL = registerBlock("dark_cobblestone_wall",
            properties -> new WallBlock(properties.ofFullCopy(Blocks.IRON_BLOCK).sound(SoundType.WOOD)));


    public static final DeferredBlock<Block> BLOOD_STONE = registerBlock("blood_stone",
            properties -> new Block(properties.ofFullCopy(Blocks.STONE)));
    public static final DeferredBlock<Block> BLOOD_STONE_SLAB = registerBlock("blood_stone_slab",
            properties -> new SlabBlock(properties.ofFullCopy(Blocks.STONE_BRICK_WALL)));
    public static final DeferredBlock<Block> BLOOD_STONE_STAIRS = registerBlock("blood_stone_stairs",
            properties -> new StairBlock(ModBlocks.BLOOD_STONE.get().defaultBlockState(),properties.ofFullCopy(Blocks.STONE_SLAB)));
    public static final DeferredBlock<Block> BLOOD_STONE_WALL = registerBlock("blood_stone_wall",
            properties -> new WallBlock(properties.ofFullCopy(Blocks.IRON_BLOCK).sound(SoundType.WOOD)));


    public static final DeferredBlock<Block> BLOOD_COBBLESTONE = registerBlock("blood_cobblestone",
            properties -> new Block(properties.ofFullCopy(Blocks.STONE)));
    public static final DeferredBlock<Block> BLOOD_COBBLESTONE_SLAB = registerBlock("blood_cobblestone_slab",
            properties -> new SlabBlock(properties.ofFullCopy(Blocks.STONE_SLAB)));
    public static final DeferredBlock<Block> BLOOD_COBBLESTONE_STAIRS = registerBlock("blood_cobblestone_stairs",
            properties -> new StairBlock(ModBlocks.BLOOD_COBBLESTONE.get().defaultBlockState(),properties.ofFullCopy(Blocks.STONE_SLAB)));
    public static final DeferredBlock<Block> BLOOD_COBBLESTONE_WALL = registerBlock("blood_cobblestone_wall",
            properties -> new WallBlock(properties.ofFullCopy(Blocks.IRON_BLOCK).sound(SoundType.WOOD)));


    public static final DeferredBlock<Block> VOID_STONE = registerBlock("void_stone",
            properties -> new Block(properties.ofFullCopy(Blocks.STONE)));
    public static final DeferredBlock<Block> VOID_STONE_SLAB = registerBlock("void_stone_slab",
            properties -> new SlabBlock(properties.ofFullCopy(Blocks.STONE_BRICK_WALL)));
    public static final DeferredBlock<Block> VOID_STONE_STAIRS = registerBlock("void_stone_stairs",
            properties -> new StairBlock(ModBlocks.VOID_STONE.get().defaultBlockState(),properties.ofFullCopy(Blocks.STONE_SLAB)));
    public static final DeferredBlock<Block> VOID_STONE_WALL = registerBlock("void_stone_wall",
            properties -> new WallBlock(properties.ofFullCopy(Blocks.IRON_BLOCK).sound(SoundType.WOOD)));


    public static final DeferredBlock<Block> VOID_COBBLESTONE = registerBlock("void_cobblestone",
            properties -> new Block(properties.ofFullCopy(Blocks.STONE)));
    public static final DeferredBlock<Block> VOID_COBBLESTONE_SLAB = registerBlock("void_cobblestone_slab",
            properties -> new SlabBlock(properties.ofFullCopy(Blocks.STONE_SLAB)));
    public static final DeferredBlock<Block> VOID_COBBLESTONE_STAIRS = registerBlock("void_cobblestone_stairs",
            properties -> new StairBlock(ModBlocks.VOID_COBBLESTONE.get().defaultBlockState(),properties.ofFullCopy(Blocks.STONE_SLAB)));
    public static final DeferredBlock<Block> VOID_COBBLESTONE_WALL = registerBlock("void_cobblestone_wall",
            properties -> new WallBlock(properties.ofFullCopy(Blocks.IRON_BLOCK).sound(SoundType.WOOD)));


    public static final DeferredBlock<Block> BLACK_SAND = registerBlock("black_sand",
            properties -> new ColoredFallingBlock(new ColorRGBA(-8356741), properties.of().instrument(NoteBlockInstrument.BASS).sound(SoundType.SAND)));
    public static final DeferredBlock<Block> BLACK_SANDSTONE = registerBlock("black_sandstone",
            properties -> new Block(properties.of()));



    //SIGNS

    public static final DeferredBlock<Block> DARK_SIGN = BLOCKS.registerBlock("dark_sign",
            properties -> new ModStandingSignBlock(properties.ofFullCopy(Blocks.OAK_SIGN), ModWoodTypes.DARK));
    public static final DeferredBlock<Block> DARK_WALL_SIGN = BLOCKS.registerBlock("dark_wall_sign",
            properties -> new ModWallSignBlock(properties.ofFullCopy(Blocks.OAK_WALL_SIGN), ModWoodTypes.DARK));
    public static final DeferredBlock<Block> DARK_HANGING_SIGN = BLOCKS.registerBlock("dark_hanging_sign",
            properties -> new ModHangingSignBlock(properties.ofFullCopy(Blocks.OAK_HANGING_SIGN), ModWoodTypes.DARK));
    public static final DeferredBlock<Block> DARK_WALL_HANGING_SIGN = BLOCKS.registerBlock("dark_wall_hanging_sign",
            properties -> new ModWallHangingSignBlock(properties.ofFullCopy(Blocks.OAK_WALL_HANGING_SIGN), ModWoodTypes.DARK));

    public static final DeferredBlock<Block> BLOOD_SIGN = BLOCKS.registerBlock("blood_sign",
            properties -> new ModStandingSignBlock(properties.ofFullCopy(Blocks.OAK_SIGN), ModWoodTypes.BLOOD));
    public static final DeferredBlock<Block> BLOOD_WALL_SIGN = BLOCKS.registerBlock("blood_wall_sign",
            properties -> new ModWallSignBlock(properties.ofFullCopy(Blocks.OAK_WALL_SIGN), ModWoodTypes.BLOOD));
    public static final DeferredBlock<Block> BLOOD_HANGING_SIGN = BLOCKS.registerBlock("blood_hanging_sign",
            properties -> new ModHangingSignBlock(properties.ofFullCopy(Blocks.OAK_HANGING_SIGN), ModWoodTypes.BLOOD));
    public static final DeferredBlock<Block> BLOOD_WALL_HANGING_SIGN = BLOCKS.registerBlock("blood_wall_hanging_sign",
            properties -> new ModWallHangingSignBlock(properties.ofFullCopy(Blocks.OAK_WALL_HANGING_SIGN), ModWoodTypes.BLOOD));

    public static final DeferredBlock<Block> VOID_SIGN = BLOCKS.registerBlock("void_sign",
            properties -> new ModStandingSignBlock(properties.ofFullCopy(Blocks.OAK_SIGN), ModWoodTypes.BLOOD));
    public static final DeferredBlock<Block> VOID_WALL_SIGN = BLOCKS.registerBlock("void_wall_sign",
            properties -> new ModWallSignBlock(properties.ofFullCopy(Blocks.OAK_WALL_SIGN), ModWoodTypes.BLOOD));
    public static final DeferredBlock<Block> VOID_HANGING_SIGN = BLOCKS.registerBlock("void_hanging_sign",
            properties -> new ModHangingSignBlock(properties.ofFullCopy(Blocks.OAK_HANGING_SIGN), ModWoodTypes.BLOOD));
    public static final DeferredBlock<Block> VOID_WALL_HANGING_SIGN = BLOCKS.registerBlock("void_wall_hanging_sign",
            properties -> new ModWallHangingSignBlock(properties.ofFullCopy(Blocks.OAK_WALL_HANGING_SIGN), ModWoodTypes.BLOOD));

    public static final DeferredBlock<Block> VERAWOOD_SIGN = BLOCKS.registerBlock("verawood_sign",
            properties -> new ModStandingSignBlock(properties.ofFullCopy(Blocks.OAK_SIGN), ModWoodTypes.VERAWOOD));
    public static final DeferredBlock<Block> VERAWOOD_WALL_SIGN = BLOCKS.registerBlock("verawood_wall_sign",
            properties -> new ModWallSignBlock(properties.ofFullCopy(Blocks.OAK_WALL_SIGN), ModWoodTypes.VERAWOOD));
    public static final DeferredBlock<Block> VERAWOOD_HANGING_SIGN = BLOCKS.registerBlock("verawood_hanging_sign",
            properties -> new ModHangingSignBlock(properties.ofFullCopy(Blocks.OAK_HANGING_SIGN), ModWoodTypes.VERAWOOD));
    public static final DeferredBlock<Block> VERAWOOD_WALL_HANGING_SIGN = BLOCKS.registerBlock("verawood_wall_hanging_sign",
            properties -> new ModWallHangingSignBlock(properties.ofFullCopy(Blocks.OAK_WALL_HANGING_SIGN), ModWoodTypes.VERAWOOD));


    //TORCHS


    public static final DeferredBlock<Block> DRIPPER =
            registerBlock("dripper",
                    properties -> new BloodDripBlock(properties.of().randomTicks()));

    public static final DeferredBlock<Block> CRYSTALLIZER = registerBlock("crystallizer",
            properties -> new CrystallizerBlock(properties.of().strength(2f).requiresCorrectToolForDrops().randomTicks()));


    public static final DeferredBlock<Block> CHAOTIC_FIRE = registerBlock("chaotic_fire",
            properties -> new ChaoticFireBlock(properties.of().mapColor(MapColor.FIRE).noOcclusion().noCollision().replaceable().instabreak().noLootTable().lightLevel((p_152605_) -> 15).sound(SoundType.WOOL).pushReaction(PushReaction.DESTROY)));

    public static final DeferredBlock<DarkFlameBlock> DARK_FIRE = registerBlock("dark_fire",
            properties -> new DarkFlameBlock(properties.of().mapColor(MapColor.FIRE).noCollision().noOcclusion().replaceable().instabreak().noLootTable().lightLevel((p_152605_) -> 15).sound(SoundType.WOOL).pushReaction(PushReaction.DESTROY)));

    public static final DeferredBlock<Block> ETHEREAL_FIRE = registerBlock("ethereal_fire",
            properties -> new EtherealFireBlock(properties.of().mapColor(MapColor.FIRE).noCollision().noOcclusion().replaceable().instabreak().noLootTable().lightLevel((p_152605_) -> 15).sound(SoundType.WOOL).pushReaction(PushReaction.DESTROY)));


    public static final DeferredBlock<Block> SOUND_BLOCK = registerBlock("sound_block",
            properties -> new BloodDripBlock(properties.ofFullCopy(Blocks.STONE).sound(ModSounds.SOUND_BLOCK_SOUNDS).randomTicks()));


    //PLANTS
    public static final DeferredBlock<Block> CATMINT = registerBlock("catmint",
            properties -> new FlowerBlock(MobEffects.LUCK, 5,
                    properties.ofFullCopy(Blocks.ALLIUM).noOcclusion().noCollision()));
    public static final DeferredBlock<Block> POTTED_CATMINT = BLOCKS.registerBlock("potted_catmint",
            properties -> new FlowerPotBlock(() -> ((FlowerPotBlock) Blocks.FLOWER_POT), ModBlocks.CATMINT,
                    properties.ofFullCopy(Blocks.ALLIUM).noOcclusion().noCollision()));

    public static final DeferredBlock<Block> LOTUS = registerBlock("lotus",
            properties -> new FlowerBlock(MobEffects.ABSORPTION, 5,
                    properties.ofFullCopy(Blocks.ALLIUM).noOcclusion().noCollision().instabreak()));
    public static final DeferredBlock<Block> POTTED_LOTUS = BLOCKS.registerBlock("potted_lotus",
            properties -> new FlowerPotBlock(() -> ((FlowerPotBlock) Blocks.FLOWER_POT), ModBlocks.LOTUS,
                    properties.ofFullCopy(Blocks.POTTED_ALLIUM).noOcclusion().noCollision()));

    public static final DeferredBlock<Block> VOID_ROSE = registerBlock("void_rose",
            properties -> new VoidRoseFlower(ModEffects.SPIDER_EFFECT, 20,
                    properties.of().noOcclusion().noCollision().instabreak()));
    public static final DeferredBlock<Block> POTTED_VOID_ROSE = BLOCKS.registerBlock("potted_void_rose",
            properties -> new FlowerPotBlock(() -> ((FlowerPotBlock) Blocks.FLOWER_POT), ModBlocks.VOID_ROSE,
                    properties.ofFullCopy(Blocks.POTTED_ALLIUM).noCollision()));



    public static final DeferredBlock<Block> VOID_ALTAR = registerBlock("void_altar",
            properties -> new PedestalBlock(properties.strength(2f).noOcclusion()));


    public static ResourceKey<Block> getRK(Block block) {
        return BuiltInRegistries.BLOCK.getResourceKey(block).get();
    }

    private static <T extends Block> DeferredBlock<T> registerBlock(String name, Function<BlockBehaviour.Properties, T> function) {
        DeferredBlock<T> toReturn = BLOCKS.registerBlock(name, function);
        registerBlockItem(name, toReturn);
        return toReturn;
    }

    private static <T extends Block> void registerBlockItem(String name, DeferredBlock<T> block) {
        ModItems.ITEMS.registerItem(name, properties -> new BlockItem(block.get(), properties.useBlockDescriptionPrefix()));
    }

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }
}
