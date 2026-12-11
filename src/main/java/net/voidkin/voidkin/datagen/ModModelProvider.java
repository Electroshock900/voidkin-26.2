package net.voidkin.voidkin.datagen;

import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.client.data.models.model.TexturedModel;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.equipment.trim.TrimMaterial;
import net.minecraft.world.item.equipment.trim.TrimMaterials;
import net.voidkin.voidkin.Voidkin;
import net.voidkin.voidkin.block.ModBlocks;
import net.voidkin.voidkin.block.custom.DarkPlantCrop;
import net.voidkin.voidkin.block.custom.StrawberryBushBlock;
import net.voidkin.voidkin.item.ModItems;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceKey;
import net.voidkin.voidkin.util.ModArmorMaterials;

import java.util.LinkedHashMap;

public class ModModelProvider extends ModelProvider {

    public ModModelProvider(PackOutput output) {
        super(output, Voidkin.MODID);
    }


    @Override
    protected void registerModels(BlockModelGenerators blockModels, ItemModelGenerators itemModels){
        itemModels.generateFlatItem(ModItems.BOLT.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.ETERNAL_GOBLET.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.ETERNAL_GOBLET_ABYSS.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.ETERNAL_GOBLET_BLOOD.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.ETERNAL_GOBLET_DEITY.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.ETERNAL_GOBLET_DRAGON_BREATH.get(), ModelTemplates.FLAT_ITEM);

        itemModels.generateTrimmableItem(ModItems.AMETHYST_HELMET.get(), ModArmorMaterials.AMETHYST_KEY, ItemModelGenerators.TRIM_PREFIX_HELMET, false);
        itemModels.generateTrimmableItem(ModItems.AMETHYST_CHESTPLATE.get(), ModArmorMaterials.AMETHYST_KEY, ItemModelGenerators.TRIM_PREFIX_CHESTPLATE, false);
        itemModels.generateTrimmableItem(ModItems.AMETHYST_LEGGINGS.get(), ModArmorMaterials.AMETHYST_KEY, ItemModelGenerators.TRIM_PREFIX_LEGGINGS, false);
        itemModels.generateTrimmableItem(ModItems.AMETHYST_BOOTS.get(), ModArmorMaterials.AMETHYST_KEY, ItemModelGenerators.TRIM_PREFIX_BOOTS, false);

        //itemModels.generateFlatItem(ModItems.CHEESE_HORSE_EGG.get(), ModelTemplates.FLAT_ITEM);
        //itemModels.generateFlatItem(ModItems.MEAT_DONKEY_EGG.get(), ModelTemplates.FLAT_ITEM);
        //itemModels.generateFlatItem(ModItems.HOAGIE_MULE_EGG.get(), ModelTemplates.FLAT_ITEM);

        itemModels.generateFlatItem(ModItems.WAR_TURTLE_EGG.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.WAR_TORTOISE_EGG.get(), ModelTemplates.FLAT_ITEM);
        //itemModels.generateFlatItem(ModItems.WAR_TORTOISE_HYBRID_EGG.get(), ModelTemplates.FLAT_ITEM);


        itemModels.generateFlatItem(ModBlocks.VOID_LANTERN.get().asItem(), ModelTemplates.FLAT_ITEM);
        //itemModels.generateFlatItem(ModItems.DARK_SEEDS.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.DARK_STAR_FRUIT.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.DARK_SHARD_AND_STEEL.get(), ModelTemplates.FLAT_ITEM);



        /*BLOCKS*/

        blockModels.createTrivialCube(ModBlocks.BLEEDING_DEITY_BLOCK.get());
        blockModels.createTrivialCube(ModBlocks.BLACK_SAND.get());
        blockModels.createTrivialBlock(ModBlocks.BLACK_SANDSTONE.get(), TexturedModel.CUBE_TOP_BOTTOM);

        blockModels.family(ModBlocks.DARK_STONE.get())
                .stairs(ModBlocks.DARK_STONE_STAIRS.get())
                .slab(ModBlocks.DARK_STONE_SLAB.get())
                .wall(ModBlocks.DARK_STONE_WALL.get());
        blockModels.family(ModBlocks.DARK_COBBLESTONE.get())
                .stairs(ModBlocks.DARK_COBBLESTONE_STAIRS.get())
                .slab(ModBlocks.DARK_COBBLESTONE_SLAB.get())
                .wall(ModBlocks.DARK_COBBLESTONE_WALL.get());
        blockModels.family(ModBlocks.BLOOD_STONE.get())
                .stairs(ModBlocks.BLOOD_STONE_STAIRS.get())
                .slab(ModBlocks.BLOOD_STONE_SLAB.get())
                .wall(ModBlocks.BLOOD_STONE_WALL.get());
        blockModels.family(ModBlocks.BLOOD_COBBLESTONE.get())
                .stairs(ModBlocks.BLOOD_COBBLESTONE_STAIRS.get())
                .slab(ModBlocks.BLOOD_COBBLESTONE_SLAB.get())
                .wall(ModBlocks.BLOOD_COBBLESTONE_WALL.get());
        blockModels.family(ModBlocks.VOID_STONE.get())
                .stairs(ModBlocks.VOID_STONE_STAIRS.get())
                .slab(ModBlocks.VOID_STONE_SLAB.get())
                .wall(ModBlocks.VOID_STONE_WALL.get());
        blockModels.family(ModBlocks.VOID_COBBLESTONE.get())
                .stairs(ModBlocks.VOID_COBBLESTONE_STAIRS.get())
                .slab(ModBlocks.VOID_COBBLESTONE_SLAB.get())
                .wall(ModBlocks.VOID_COBBLESTONE_WALL.get());

        //blockModels.createTrivialCube(ModBlocks.SBLOCK.get());

        blockModels.createPlantWithDefaultItem(ModBlocks.DARK_SAPLING.get(), ModBlocks.POTTED_DARK_SAPLING.get(), BlockModelGenerators.PlantType.NOT_TINTED);
        blockModels.woodProvider(ModBlocks.DARK_LOG.get()).logWithHorizontal(ModBlocks.DARK_LOG.get()).wood(ModBlocks.DARK_WOOD.get());
        blockModels.woodProvider(ModBlocks.STRIPPED_DARK_LOG.get()).logWithHorizontal(ModBlocks.STRIPPED_DARK_LOG.get()).wood(ModBlocks.STRIPPED_DARK_WOOD.get());
        blockModels.createTintedLeaves(ModBlocks.DARK_LEAVES.get(), TexturedModel.LEAVES, -12012265);

        blockModels.createPlantWithDefaultItem(ModBlocks.BLOOD_SAPLING.get(), ModBlocks.POTTED_BLOOD_SAPLING.get(), BlockModelGenerators.PlantType.NOT_TINTED);
        blockModels.woodProvider(ModBlocks.BLOOD_LOG.get()).logWithHorizontal(ModBlocks.BLOOD_LOG.get()).wood(ModBlocks.BLOOD_WOOD.get());
        blockModels.woodProvider(ModBlocks.STRIPPED_BLOOD_LOG.get()).logWithHorizontal(ModBlocks.STRIPPED_BLOOD_LOG.get()).wood(ModBlocks.STRIPPED_BLOOD_WOOD.get());
        blockModels.createTintedLeaves(ModBlocks.BLOOD_LEAVES.get(), TexturedModel.LEAVES, -12012265);

        blockModels.createPlantWithDefaultItem(ModBlocks.VOID_SAPLING.get(), ModBlocks.POTTED_VOID_SAPLING.get(), BlockModelGenerators.PlantType.NOT_TINTED);
        blockModels.woodProvider(ModBlocks.VOID_LOG.get()).logWithHorizontal(ModBlocks.VOID_LOG.get()).wood(ModBlocks.VOID_WOOD.get());
        blockModels.woodProvider(ModBlocks.STRIPPED_VOID_LOG.get()).logWithHorizontal(ModBlocks.STRIPPED_VOID_LOG.get()).wood(ModBlocks.STRIPPED_VOID_WOOD.get());
        blockModels.createTintedLeaves(ModBlocks.VOID_LEAVES.get(), TexturedModel.LEAVES, -12012265);

        blockModels.createPlantWithDefaultItem(ModBlocks.VERAWOOD_SAPLING.get(), ModBlocks.POTTED_VERAWOOD_SAPLING.get(), BlockModelGenerators.PlantType.NOT_TINTED);
        blockModels.woodProvider(ModBlocks.VERAWOOD_LOG.get()).logWithHorizontal(ModBlocks.VERAWOOD_LOG.get()).wood(ModBlocks.VERAWOOD_WOOD.get());
        blockModels.woodProvider(ModBlocks.STRIPPED_VERAWOOD_LOG.get()).logWithHorizontal(ModBlocks.STRIPPED_VERAWOOD_LOG.get()).wood(ModBlocks.STRIPPED_VERAWOOD_WOOD.get());
        blockModels.createTintedLeaves(ModBlocks.VERAWOOD_LEAVES.get(), TexturedModel.LEAVES, -12012265);


        blockModels.family(ModBlocks.DARK_PLANKS.get())
                .stairs(ModBlocks.DARK_STAIRS.get())
                .slab(ModBlocks.DARK_SLAB.get())
                .button(ModBlocks.DARK_BUTTON.get())
                .pressurePlate(ModBlocks.DARK_PRESSURE_PLATE.get())
                .fence(ModBlocks.DARK_FENCE.get())
                .fenceGate(ModBlocks.DARK_FENCE_GATE.get())
                .wall(ModBlocks.DARK_WALL.get())
                .door(ModBlocks.DARK_DOOR.get())
                .trapdoor(ModBlocks.DARK_TRAPDOOR.get());
        blockModels.family(ModBlocks.BLOOD_PLANKS.get())
                .stairs(ModBlocks.BLOOD_STAIRS.get())
                .slab(ModBlocks.BLOOD_SLAB.get())
                .button(ModBlocks.BLOOD_BUTTON.get())
                .pressurePlate(ModBlocks.BLOOD_PRESSURE_PLATE.get())
                .fence(ModBlocks.BLOOD_FENCE.get())
                .fenceGate(ModBlocks.BLOOD_FENCE_GATE.get())
                .wall(ModBlocks.BLOOD_WALL.get())
                .door(ModBlocks.BLOOD_DOOR.get())
                .trapdoor(ModBlocks.BLOOD_TRAPDOOR.get());
        blockModels.family(ModBlocks.VOID_PLANKS.get())
                .stairs(ModBlocks.VOID_STAIRS.get())
                .slab(ModBlocks.VOID_SLAB.get())
                .button(ModBlocks.VOID_BUTTON.get())
                .pressurePlate(ModBlocks.VOID_PRESSURE_PLATE.get())
                .fence(ModBlocks.VOID_FENCE.get())
                .fenceGate(ModBlocks.VOID_FENCE_GATE.get())
                .wall(ModBlocks.VOID_WALL.get())
                .door(ModBlocks.VOID_DOOR.get())
                .trapdoor(ModBlocks.VOID_TRAPDOOR.get());
        blockModels.family(ModBlocks.VERAWOOD_PLANKS.get())
                .stairs(ModBlocks.VERAWOOD_STAIRS.get())
                .slab(ModBlocks.VERAWOOD_SLAB.get())
                .button(ModBlocks.VERAWOOD_BUTTON.get())
                .pressurePlate(ModBlocks.VERAWOOD_PRESSURE_PLATE.get())
                .fence(ModBlocks.VERAWOOD_FENCE.get())
                .fenceGate(ModBlocks.VERAWOOD_FENCE_GATE.get())
                .wall(ModBlocks.VERAWOOD_WALL.get())
                .door(ModBlocks.VERAWOOD_DOOR.get())
                .trapdoor(ModBlocks.VERAWOOD_TRAPDOOR.get());



        blockModels.createTrivialCube(ModBlocks.DARK_SHARD_ORE.get());
        blockModels.createTrivialCube(ModBlocks.DEEPSLATE_DARK_SHARD_ORE.get());
        blockModels.createTrivialCube(ModBlocks.NETHER_DARK_SHARD_ORE.get());
        blockModels.createTrivialCube(ModBlocks.END_DARK_SHARD_ORE.get());

        blockModels.createTrivialCube(ModBlocks.DARKNESS_BLOCK.get());
        blockModels.createTrivialCube(ModBlocks.RAW_DARKNESS_BLOCK.get());

        blockModels.createTrivialCube(ModBlocks.BBR.get());
        blockModels.createTrivialCube(ModBlocks.BBC.get());
        blockModels.createTrivialCube(ModBlocks.BCR.get());
        blockModels.createTrivialCube(ModBlocks.BCC.get());
        blockModels.createTrivialCube(ModBlocks.BMR.get());
        blockModels.createTrivialCube(ModBlocks.BMC.get());
        blockModels.createTrivialCube(ModBlocks.BPR.get());
        blockModels.createTrivialCube(ModBlocks.BPC.get());



        blockModels.createCropBlock(ModBlocks.DARK_PLANT.get(), DarkPlantCrop.AGE, 0, 1, 2, 3, 4, 5);
        blockModels.createCropBlock(ModBlocks.STRAWBERRY_BUSH.get(), StrawberryBushBlock.AGE, 0, 1, 2, 3);

        blockModels.blockStateOutput.accept(BlockModelGenerators.createSimpleBlock(ModBlocks.VOID_ALTAR.get(),
                BlockModelGenerators.plainVariant(Identifier.fromNamespaceAndPath(Voidkin.MODID, "block/pedestal"))));


        blockModels.blockStateOutput.accept(BlockModelGenerators.createSimpleBlock(ModBlocks.ETHEREAL_FIRE.get(),
                BlockModelGenerators.plainVariant(Identifier.fromNamespaceAndPath(Voidkin.MODID, "block/etheral_fire"))));
        blockModels.blockStateOutput.accept(BlockModelGenerators.createSimpleBlock(ModBlocks.CHAOTIC_FIRE.get(),
                BlockModelGenerators.plainVariant(Identifier.fromNamespaceAndPath(Voidkin.MODID, "block/chaotic_fire"))));
        blockModels.blockStateOutput.accept(BlockModelGenerators.createSimpleBlock(ModBlocks.DARK_FIRE.get(),
                BlockModelGenerators.plainVariant(Identifier.fromNamespaceAndPath(Voidkin.MODID, "block/dark_fire"))));

        blockModels.createPlantWithDefaultItem(ModBlocks.VOID_ROSE.get(), ModBlocks.POTTED_VOID_ROSE.get(), BlockModelGenerators.PlantType.NOT_TINTED);
        blockModels.createPlantWithDefaultItem(ModBlocks.CATMINT.get(), ModBlocks.POTTED_CATMINT.get(), BlockModelGenerators.PlantType.NOT_TINTED);
        blockModels.createPlantWithDefaultItem(ModBlocks.LOTUS.get(), ModBlocks.POTTED_LOTUS.get(), BlockModelGenerators.PlantType.NOT_TINTED);

        blockModels.createPlantWithDefaultItem(ModBlocks.ANTI_CACTUS.get(), ModBlocks.POTTED_ANTI_CACTUS.get(), BlockModelGenerators.PlantType.NOT_TINTED);
        blockModels.createPlantWithDefaultItem(ModBlocks.DARK_CACTUS.get(), ModBlocks.POTTED_DARK_CACTUS.get(), BlockModelGenerators.PlantType.NOT_TINTED);
        blockModels.createPlantWithDefaultItem(ModBlocks.END_CACTUS.get(), ModBlocks.POTTED_END_CACTUS.get(), BlockModelGenerators.PlantType.NOT_TINTED);
        blockModels.createPlantWithDefaultItem(ModBlocks.BLOOD_CACTUS.get(), ModBlocks.POTTED_BLOOD_CACTUS.get(), BlockModelGenerators.PlantType.NOT_TINTED);

    }


        private static LinkedHashMap<ResourceKey<TrimMaterial>, Float> trimMaterials = new LinkedHashMap<>();

    static {
        trimMaterials.put(TrimMaterials.QUARTZ, 0.1F);
        trimMaterials.put(TrimMaterials.IRON, 0.2F);
        trimMaterials.put(TrimMaterials.NETHERITE, 0.3F);
        trimMaterials.put(TrimMaterials.REDSTONE, 0.4F);
        trimMaterials.put(TrimMaterials.COPPER, 0.5F);
        trimMaterials.put(TrimMaterials.GOLD, 0.6F);
        trimMaterials.put(TrimMaterials.EMERALD, 0.7F);
        trimMaterials.put(TrimMaterials.DIAMOND, 0.8F);
        trimMaterials.put(TrimMaterials.LAPIS, 0.9F);
        trimMaterials.put(TrimMaterials.AMETHYST, 1.0F);
    }



}
