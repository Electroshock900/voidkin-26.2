package net.voidkin.voidkin.datagen;

import net.minecraft.advancements.Advancement;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.AbstractCookingRecipe;
import net.minecraft.world.item.crafting.CookingBookCategory;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.level.block.Blocks;
import net.voidkin.voidkin.Voidkin;
//import net.voidkin.voidkin.recipe.providers.builder.AltarRecipeBuilder;
import net.voidkin.voidkin.block.ModBlocks;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.*;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.ItemLike;
import net.voidkin.voidkin.item.ModItems;
import net.voidkin.voidkin.util.ModTags;

import javax.annotation.Nullable;
import java.util.List;
import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends RecipeProvider {

    private static final List<ItemLike> DARK_SHARD_SMELTABLES = List.of(ModBlocks.DARK_SHARD_ORE.get(),ModBlocks.DEEPSLATE_DARK_SHARD_ORE.get(),ModBlocks.NETHER_DARK_SHARD_ORE.get());

    protected ModRecipeProvider(HolderLookup.Provider registries, RecipeOutput output) {
        super(registries, output);
    }

    @Override
    protected void buildRecipes() {
        stairBuilder(ModBlocks.DARK_STONE_STAIRS.get(),Ingredient.of(ModBlocks.DARK_STONE))
                .unlockedBy(getHasName(ModBlocks.DARK_STONE.get()),has(ModBlocks.DARK_STONE.get()))
                .group("dark_stone").save(output);
        slab(RecipeCategory.BUILDING_BLOCKS, ModBlocks.DARK_STONE_SLAB.get(),ModBlocks.DARK_STONE.get());
        wall(RecipeCategory.BUILDING_BLOCKS,ModBlocks.DARK_STONE_WALL.get(),ModBlocks.DARK_STONE.get());

        stairBuilder(ModBlocks.DARK_COBBLESTONE_STAIRS.get(),Ingredient.of(ModBlocks.DARK_COBBLESTONE))
                .unlockedBy(getHasName(ModBlocks.DARK_COBBLESTONE.get()),has(ModBlocks.DARK_COBBLESTONE.get()))
                .group("dark_cobblestone").save(output);
        slab(RecipeCategory.BUILDING_BLOCKS, ModBlocks.DARK_COBBLESTONE_SLAB.get(),ModBlocks.DARK_COBBLESTONE.get());
        wall(RecipeCategory.BUILDING_BLOCKS,ModBlocks.DARK_COBBLESTONE_WALL.get(),ModBlocks.DARK_COBBLESTONE.get());

        stairBuilder(ModBlocks.BLOOD_STONE_STAIRS.get(),Ingredient.of(ModBlocks.BLOOD_STONE))
                .unlockedBy(getHasName(ModBlocks.BLOOD_STONE.get()),has(ModBlocks.BLOOD_STONE.get()))
                .group("blood_stone").save(output);
        slab(RecipeCategory.BUILDING_BLOCKS, ModBlocks.BLOOD_STONE_SLAB.get(),ModBlocks.BLOOD_STONE.get());
        wall(RecipeCategory.BUILDING_BLOCKS,ModBlocks.BLOOD_STONE_WALL.get(),ModBlocks.BLOOD_STONE.get());

        stairBuilder(ModBlocks.BLOOD_COBBLESTONE_STAIRS.get(),Ingredient.of(ModBlocks.BLOOD_COBBLESTONE))
                .unlockedBy(getHasName(ModBlocks.BLOOD_COBBLESTONE.get()),has(ModBlocks.BLOOD_COBBLESTONE.get()))
                .group("blood_cobblestone").save(output);
        slab(RecipeCategory.BUILDING_BLOCKS, ModBlocks.BLOOD_COBBLESTONE_SLAB.get(),ModBlocks.BLOOD_COBBLESTONE.get());
        wall(RecipeCategory.BUILDING_BLOCKS,ModBlocks.BLOOD_COBBLESTONE_WALL.get(),ModBlocks.BLOOD_COBBLESTONE.get());

        stairBuilder(ModBlocks.VOID_STONE_STAIRS.get(),Ingredient.of(ModBlocks.VOID_STONE))
                .unlockedBy(getHasName(ModBlocks.VOID_STONE.get()),has(ModBlocks.VOID_STONE.get()))
                .group("void_stone").save(output);
        slab(RecipeCategory.BUILDING_BLOCKS, ModBlocks.VOID_STONE_SLAB.get(),ModBlocks.VOID_STONE.get());
        wall(RecipeCategory.BUILDING_BLOCKS,ModBlocks.VOID_STONE_WALL.get(),ModBlocks.VOID_STONE.get());

        stairBuilder(ModBlocks.VOID_COBBLESTONE_STAIRS.get(),Ingredient.of(ModBlocks.VOID_COBBLESTONE))
                .unlockedBy(getHasName(ModBlocks.VOID_COBBLESTONE.get()),has(ModBlocks.VOID_COBBLESTONE.get()))
                .group("void_cobblestone").save(output);
        slab(RecipeCategory.BUILDING_BLOCKS, ModBlocks.VOID_COBBLESTONE_SLAB.get(),ModBlocks.VOID_COBBLESTONE.get());
        wall(RecipeCategory.BUILDING_BLOCKS,ModBlocks.VOID_COBBLESTONE_WALL.get(),ModBlocks.VOID_COBBLESTONE.get());




        smeltingResultFromBase(ModBlocks.DARK_STONE, ModBlocks.DARK_COBBLESTONE);
        smeltingResultFromBase(ModBlocks.BLOOD_STONE, ModBlocks.BLOOD_COBBLESTONE);
        smeltingResultFromBase(ModBlocks.VOID_STONE, ModBlocks.VOID_COBBLESTONE);

        woodFromLogs(ModBlocks.DARK_WOOD, ModBlocks.DARK_LOG);
        woodFromLogs(ModBlocks.STRIPPED_DARK_WOOD, ModBlocks.STRIPPED_DARK_LOG);
        woodFromLogs(ModBlocks.BLOOD_WOOD, ModBlocks.BLOOD_LOG);
        woodFromLogs(ModBlocks.STRIPPED_BLOOD_WOOD, ModBlocks.STRIPPED_BLOOD_LOG);
        woodFromLogs(ModBlocks.VOID_WOOD, ModBlocks.VOID_LOG);
        woodFromLogs(ModBlocks.STRIPPED_VOID_WOOD, ModBlocks.STRIPPED_VOID_LOG);
        woodFromLogs(ModBlocks.VERAWOOD_WOOD, ModBlocks.VERAWOOD_LOG);
        woodFromLogs(ModBlocks.STRIPPED_VERAWOOD_WOOD, ModBlocks.STRIPPED_VERAWOOD_LOG);

        planksFromLog(ModBlocks.DARK_PLANKS, ModTags.Items.DARK_LOGS, 4);
        planksFromLog(ModBlocks.BLOOD_PLANKS, ModTags.Items.BLOOD_LOGS, 4);
        planksFromLog(ModBlocks.VOID_PLANKS, ModTags.Items.VOID_LOGS, 4);
        planksFromLog(ModBlocks.VERAWOOD_PLANKS, ModTags.Items.VERAWOOD_LOGS, 4);

        shapeless(RecipeCategory.BUILDING_BLOCKS,ModBlocks.BLOOD_PLANKS,4)
                .requires(ModBlocks.BLOOD_LOG)
                .unlockedBy(getHasName(ModBlocks.BLOOD_LOG.asItem()), has(ModBlocks.BLOOD_PLANKS.asItem()))
                .save(output);
        shapeless(RecipeCategory.BUILDING_BLOCKS,ModBlocks.VOID_PLANKS,4)
                .requires(ModBlocks.VOID_LOG)
                .unlockedBy(getHasName(ModBlocks.VOID_LOG.asItem()), has(ModBlocks.VOID_PLANKS.asItem()))
                .save(output);
        shapeless(RecipeCategory.BUILDING_BLOCKS,ModBlocks.VERAWOOD_PLANKS,4)
                .requires(ModBlocks.VERAWOOD_LOG)
                .unlockedBy(getHasName(ModBlocks.VERAWOOD_LOG.asItem()), has(ModBlocks.VERAWOOD_PLANKS.asItem()))
                .save(output);


        shapeless(RecipeCategory.REDSTONE, ModBlocks.DARK_BUTTON.get())
                .requires(ModBlocks.DARK_PLANKS.get())
                .unlockedBy(getHasName(ModBlocks.DARK_PLANKS.get()),has(ModBlocks.DARK_PLANKS.get()))
                .save(output);

        shaped(RecipeCategory.DECORATIONS,ModItems.VERAWOOD_SIGN.get(),3)
                .pattern("DDD")
                .pattern("DDD")
                .pattern(" 3 ")
                .define('3', Items.STICK)
                .define('D', ModBlocks.VERAWOOD_PLANKS.get())
                .unlockedBy(getHasName(ModBlocks.VERAWOOD_PLANKS.get()),has(ModBlocks.VERAWOOD_PLANKS.get()))
                .save(output);
        shaped(RecipeCategory.DECORATIONS,ModItems.VERAWOOD_HANGING_SIGN.get(),6)
                .pattern("C C")
                .pattern("DDD")
                .pattern("DDD")
                .define('C', Blocks.IRON_CHAIN)
                .define('D', ModBlocks.STRIPPED_VERAWOOD_LOG.get())
                .unlockedBy(getHasName(Blocks.IRON_CHAIN),has(Blocks.IRON_CHAIN))
                .save(output);
        shaped(RecipeCategory.DECORATIONS,ModBlocks.VERAWOOD_STAIRS.get(),6)
                .pattern("C  ")
                .pattern("CC ")
                .pattern("CCC")
                .define('C', ModBlocks.VERAWOOD_PLANKS.asItem())
                .unlockedBy(getHasName(ModBlocks.VERAWOOD_STAIRS.get()),has(ModBlocks.VERAWOOD_PLANKS.get()))
                .save(output);


/*
//FOOD BLOCK COOKING
        oreSmelting(output, List.of(ModBlocks.BBR.get()), RecipeCategory.FOOD, ModBlocks.BBC.get(), 0.7F, 200, "bbr_bbc");
        oreSmelting(output, List.of(ModBlocks.BCR.get()), RecipeCategory.FOOD, ModBlocks.BCC.get(), 0.7F, 200, "bcr_bcc");
        oreSmelting(output, List.of(ModBlocks.BMR.get()), RecipeCategory.FOOD, ModBlocks.BMC.get(), 0.7F, 200, "bmr_bmc");
        oreSmelting(output, List.of(ModBlocks.BPR.get()), RecipeCategory.FOOD, ModBlocks.BPC.get(), 0.7F, 200, "bpr_bpc");

        oreSmelting(output, List.of(ModItems.RAW_DARK_SHARD.get()), RecipeCategory.BUILDING_BLOCKS, ModItems.DARK_SHARD.get(), 0.7F, 50, "rds_ds");
        oreBlasting(output, List.of(ModItems.RAW_DARK_SHARD.get()), RecipeCategory.BUILDING_BLOCKS, ModItems.DARK_SHARD.get(), 1.4F, 25, "rds_ds_blasting");

        oreSmelting(output, DARK_SHARD_SMELTABLES,RecipeCategory.MISC,ModItems.DARK_SHARD.get(),0.25F,200,"darkshard");
        oreBlasting(output, DARK_SHARD_SMELTABLES,RecipeCategory.MISC,ModItems.DARK_SHARD.get(),0.50F,100,"darkshard");
//FOOD BLOCKS
        nineBlockStorageRecipes(output,RecipeCategory.FOOD, Items.BEEF,RecipeCategory.FOOD, ModBlocks.BBR.get());
        nineBlockStorageRecipes(output,RecipeCategory.FOOD, Items.COOKED_BEEF,RecipeCategory.FOOD, ModBlocks.BBC.get());
        nineBlockStorageRecipes(output,RecipeCategory.FOOD, Items.CHICKEN,RecipeCategory.FOOD, ModBlocks.BCR.get());
        nineBlockStorageRecipes(output,RecipeCategory.FOOD, Items.COOKED_CHICKEN,RecipeCategory.FOOD, ModBlocks.BCC.get());
        nineBlockStorageRecipes(output,RecipeCategory.FOOD, Items.MUTTON,RecipeCategory.FOOD, ModBlocks.BMR.get());
        nineBlockStorageRecipes(output,RecipeCategory.FOOD, Items.COOKED_MUTTON,RecipeCategory.FOOD, ModBlocks.BMC.get());
        nineBlockStorageRecipes(output,RecipeCategory.FOOD, Items.PORKCHOP,RecipeCategory.FOOD, ModBlocks.BPR.get());
        nineBlockStorageRecipes(output,RecipeCategory.FOOD, Items.COOKED_PORKCHOP,RecipeCategory.FOOD, ModBlocks.BPC.get());
//DARK SHARDS
        nineBlockStorageRecipes(output,RecipeCategory.BUILDING_BLOCKS, ModItems.RAW_DARK_SHARD.get(),RecipeCategory.BUILDING_BLOCKS, ModBlocks.RAW_DARKNESS_BLOCK.get());
        nineBlockStorageRecipes(output,RecipeCategory.BUILDING_BLOCKS, ModItems.DARK_SHARD.get(),RecipeCategory.BUILDING_BLOCKS, ModBlocks.DARKNESS_BLOCK.get());
//CHAKRAM
        shaped(RecipeCategory.COMBAT, ModItems.CHAKRAM.get())
                .pattern("SSS")
                .pattern("SFS")
                .pattern("SSS")
                .define('S', ModItems.DARK_SHARD.get())
                .define('F', ModItems.FIRE_CHARM.get())
                .unlockedBy(getHasName(ModItems.CHAKRAM.get()),has(ModItems.CHAKRAM.get()))
                .unlockedBy(getHasName(ModItems.FIRE_CHARM.get()),has(ModItems.FIRE_CHARM.get()))
                .save(output,"chakram_recipe");

        nineBlockStorageRecipes(output,RecipeCategory.BUILDING_BLOCKS, ModItems.ANTI_SPINE.get(),RecipeCategory.BUILDING_BLOCKS, ModBlocks.ANTI_CACTUS.get());
        nineBlockStorageRecipes(output,RecipeCategory.BUILDING_BLOCKS, ModItems.BLOOD_SPINE.get(),RecipeCategory.BUILDING_BLOCKS, ModBlocks.DARK_CACTUS.get());
        nineBlockStorageRecipes(output,RecipeCategory.BUILDING_BLOCKS, ModItems.CACTUS_SPINE.get(),RecipeCategory.BUILDING_BLOCKS, Blocks.CACTUS );

        shaped(RecipeCategory.COMBAT, ModItems.ANTI_CACTUS_SWORD.get())
                        .pattern("  C")
                        .pattern(" C ")
                        .pattern("S  ")
                                .define('S',Items.STICK)
                                .define('C',ModBlocks.ANTI_CACTUS.get())
                .unlockedBy(getHasName(ModBlocks.ANTI_CACTUS.get()),has(ModBlocks.ANTI_CACTUS.get()))
                                        .save(output);
        shaped(RecipeCategory.COMBAT, ModItems.END_CACTUS_SWORD.get())
                        .pattern("  C")
                        .pattern(" C ")
                        .pattern("S  ")
                                .define('S',Items.STICK)
                                .define('C',ModBlocks.END_CACTUS.get())
                .unlockedBy(getHasName(ModBlocks.END_CACTUS.get()),has(ModBlocks.END_CACTUS.get()))
                                        .save(output);
        shaped(RecipeCategory.COMBAT, ModItems.BLOOD_CACTUS_SWORD.get())
                        .pattern("  C")
                        .pattern(" C ")
                        .pattern("S  ")
                                .define('S',Items.STICK)
                                .define('C',ModBlocks.DARK_CACTUS.get())
                .unlockedBy(getHasName(ModBlocks.DARK_CACTUS.get()),has(ModBlocks.DARK_CACTUS.get()))
                                        .save(output);
        shaped(RecipeCategory.COMBAT, ModItems.CACTUS_SWORD.get())
                        .pattern("  C")
                        .pattern(" C ")
                        .pattern("S  ")
                                .define('S',Items.STICK)
                                .define('C',Blocks.CACTUS)
                .unlockedBy(getHasName(Blocks.CACTUS),has(Blocks.CACTUS))
                                        .save(output);

        nineBlockStorageRecipes(output,RecipeCategory.BUILDING_BLOCKS,ModItems.SOUL_MUD.get(),RecipeCategory.BUILDING_BLOCKS,Blocks.SOUL_SOIL);

        shapeless(RecipeCategory.REDSTONE, ModBlocks.DARK_BUTTON.get())
                .requires(ModBlocks.DARK_PLANKS.get())
                .unlockedBy(getHasName(ModBlocks.DARK_PLANKS.get()),has(ModBlocks.DARK_PLANKS.get()))
                .save(output);
        shapeless(RecipeCategory.REDSTONE, ModBlocks.BLOOD_BUTTON.get())
                .requires(ModBlocks.BLOOD_PLANKS.get())
                .unlockedBy(getHasName(ModBlocks.BLOOD_PLANKS.get()),has(ModBlocks.BLOOD_PLANKS.get()))
                .save(output);
        shapeless(RecipeCategory.REDSTONE, ModBlocks.VOID_BUTTON.get())
                .requires(ModBlocks.VOID_PLANKS.get())
                .unlockedBy(getHasName(ModBlocks.VOID_PLANKS.get()),has(ModBlocks.VOID_PLANKS.get()))
                .save(output);
//SIGNS
        shaped(RecipeCategory.DECORATIONS,ModItems.DARK_SIGN.get(),3)
                .pattern("DDD")
                .pattern("DDD")
                .pattern(" 3 ")
                .define('3', Items.STICK)
                .define('D', ModBlocks.DARK_PLANKS.get())
                .unlockedBy(getHasName(ModBlocks.DARK_PLANKS.get()),has(ModBlocks.DARK_PLANKS.get()))

                .save(output);
        shaped(RecipeCategory.DECORATIONS,ModItems.BLOOD_SIGN.get(),3)
                .pattern("DDD")
                .pattern("DDD")
                .pattern(" 3 ")
                .define('3', Items.STICK)
                .define('D', ModBlocks.BLOOD_PLANKS.get())
                .unlockedBy(getHasName(ModBlocks.BLOOD_PLANKS.get()),has(ModBlocks.BLOOD_PLANKS.get()))

                .save(output);
        shaped(RecipeCategory.DECORATIONS,ModItems.VOID_SIGN.get(),3)
                .pattern("DDD")
                .pattern("DDD")
                .pattern(" 3 ")
                .define('3', Items.STICK)
                .define('D', ModBlocks.VOID_PLANKS.get())
                .unlockedBy(getHasName(ModBlocks.VOID_PLANKS.get()),has(ModBlocks.VOID_PLANKS.get()))
                .save(output);
        shaped(RecipeCategory.DECORATIONS,ModItems.BLOOD_HANGING_SIGN.get(),6)
                .pattern("C C")
                .pattern("DDD")
                .pattern("DDD")
                .define('C', Items.CHAIN)
                .define('D', ModBlocks.STRIPPED_BLOOD_LOG.get())
                .unlockedBy(getHasName(Blocks.CHAIN),has(Blocks.CHAIN))
                .save(output);
        shaped(RecipeCategory.DECORATIONS,ModItems.DARK_HANGING_SIGN.get(),6)
                .pattern("C C")
                .pattern("DDD")
                .pattern("DDD")
                .define('C', Items.CHAIN)
                .define('D', ModBlocks.STRIPPED_DARK_LOG.get())
                .unlockedBy(getHasName(Blocks.CHAIN),has(Blocks.CHAIN))
                .save(output);
        shaped(RecipeCategory.DECORATIONS,ModItems.VOID_HANGING_SIGN.get(),6)
                .pattern("C C")
                .pattern("DDD")
                .pattern("DDD")
                .define('C', Items.CHAIN)
                .define('D', ModBlocks.STRIPPED_VOID_LOG.get())
                .unlockedBy(getHasName(Blocks.CHAIN),has(Blocks.CHAIN))
                .save(output);
//WALLS
        shaped(RecipeCategory.BUILDING_BLOCKS,ModBlocks.BLOOD_WALL.get())
                .pattern("DDD")
                .pattern("DDD")
                .define('D',ModBlocks.BLOOD_WOOD.get())
                .unlockedBy(getHasName(ModBlocks.BLOOD_WALL.get()),has(ModBlocks.BLOOD_WALL.get()))
                .save(output);
        shaped(RecipeCategory.BUILDING_BLOCKS,ModBlocks.DARK_WALL.get())
                .pattern("DDD")
                .pattern("DDD")
                .define('D',ModBlocks.DARK_WOOD.get())
                .unlockedBy(getHasName(ModBlocks.DARK_WALL.get()),has(ModBlocks.DARK_WALL.get()))
                .save(output);
        shaped(RecipeCategory.BUILDING_BLOCKS,ModBlocks.VOID_WALL.get())
                .pattern("DDD")
                .pattern("DDD")
                .define('D',ModBlocks.VOID_WOOD.get())
                .unlockedBy(getHasName(ModBlocks.VOID_WALL.get()),has(ModBlocks.VOID_WALL.get()))
                .save(output);
//CHEST BOATS
        shapeless(RecipeCategory.MISC,ModItems.DARK_CHEST_BOAT.get())
                .requires(ModItems.DARK_BOAT.get())
                .requires(Items.CHEST)
                .unlockedBy(getHasName(ModItems.DARK_BOAT.get()),has(ModItems.DARK_BOAT.get()))
                .save(output);
        shapeless(RecipeCategory.MISC,ModItems.BLOOD_CHEST_BOAT.get())
                .requires(ModItems.BLOOD_BOAT.get())
                .requires(Items.CHEST)
                .unlockedBy(getHasName(ModItems.BLOOD_BOAT.get()),has(ModItems.BLOOD_BOAT.get()))
                .save(output);
        shapeless(RecipeCategory.MISC,ModItems.VOID_CHEST_BOAT.get())
                .requires(ModItems.VOID_BOAT.get())
                .requires(Items.CHEST)
                .unlockedBy(getHasName(ModItems.VOID_BOAT.get()),has(ModItems.VOID_BOAT.get()))
                .save(output);

        shaped(RecipeCategory.MISC,ModItems.DARK_BOAT.get())
                .pattern("D D")
                .pattern("DDD")
                .define('D', ModBlocks.DARK_PLANKS.get())
                .unlockedBy(getHasName(ModBlocks.DARK_PLANKS.get()), insideOf(Blocks.WATER))
                .save(output);
        shaped(RecipeCategory.MISC,ModItems.BLOOD_BOAT.get())
                .pattern("D D")
                .pattern("DDD")
                .define('D', ModBlocks.BLOOD_PLANKS.get())
                .unlockedBy(getHasName(ModBlocks.BLOOD_PLANKS.get()), insideOf(Blocks.WATER))
                .save(output);
        shaped(RecipeCategory.MISC,ModItems.VOID_BOAT.get())
                .pattern("D D")
                .pattern("DDD")
                .define('D', ModBlocks.VOID_PLANKS.get())
                .unlockedBy(getHasName(ModBlocks.VOID_PLANKS.get()), insideOf(Blocks.WATER))
                .save(output);*/
        /*AltarRecipeBuilder.altaring(3, ModItems.SCYTHE.get())
                .pattern("%$%")
                .pattern("%$%")
                .pattern("%$%")
                .define('%',ModItems.DARK_SHARD.get())
                .define('$',Items.STICK)
                //.save(output,"scythe");
        ;*/


/**
        shapeless(RecipeCategory.MISC,ModItems.DARK_SHARD.get(),9)
                .requires(ModBlocks.DARKNESS_BLOCK.get())
                .unlockedBy(getHasName(ModBlocks.DARKNESS_BLOCK.get()), has(ModBlocks.DARKNESS_BLOCK.get()))
                .save(output);
**/

    }

    @Override
    protected <T extends AbstractCookingRecipe> void oreCooking(AbstractCookingRecipe.Factory<T> factory, List<ItemLike> smeltables,
                                                                RecipeCategory craftingCategory, CookingBookCategory cookingCategory, ItemLike result,
                                                                float experience, int cookingTime, String group, String fromDesc) {
        for(ItemLike itemlike : smeltables) {
            SimpleCookingRecipeBuilder.generic(Ingredient.of(itemlike), craftingCategory, cookingCategory, result, experience, cookingTime, factory).group(group).unlockedBy(getHasName(itemlike), has(itemlike))
                    .save(output, Voidkin.MODID + ":" + getItemName(result) + fromDesc + "_" + getItemName(itemlike));
        }
    }

}
