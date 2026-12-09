package net.voidkin.voidkin.datagen;

import net.minecraft.references.BlockIds;
import net.minecraft.references.BlockItemIds;
import net.minecraft.tags.BlockItemTags;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import net.voidkin.voidkin.Voidkin;
import net.voidkin.voidkin.block.ModBlocks;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;

import net.voidkin.voidkin.util.ModTags;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class ModBlockTagGenerator extends BlockTagsProvider {
    public ModBlockTagGenerator(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, lookupProvider, Voidkin.MODID);
    }

    @Override
    protected void addTags(HolderLookup.Provider pProvider) {

        this.tag(BlockTags.MINEABLE_WITH_PICKAXE)
                .add(
                        ModBlocks.getRK(ModBlocks.DARK_SHARD_ORE.get()),
                        ModBlocks.getRK(ModBlocks.DEEPSLATE_DARK_SHARD_ORE.get()),
                        ModBlocks.getRK(ModBlocks.NETHER_DARK_SHARD_ORE.get()),
                        ModBlocks.getRK(ModBlocks.DARKNESS_BLOCK.get()),
                        ModBlocks.getRK(ModBlocks.RAW_DARKNESS_BLOCK.get())
                        );
        this.tag(BlockTags.NEEDS_IRON_TOOL)
                .add(ModBlocks.getRK(ModBlocks.DARK_SHARD_ORE.get()))
                .add(ModBlocks.getRK(ModBlocks.DEEPSLATE_DARK_SHARD_ORE.get()));
        this.tag(BlockTags.NEEDS_DIAMOND_TOOL)
                .add(ModBlocks.getRK(ModBlocks.NETHER_DARK_SHARD_ORE.get()));
        this.tag(ModTags.Blocks.VOIDKIN_BLOCKS)
                .add(ModBlocks.getRK(ModBlocks.RAW_DARKNESS_BLOCK.get()));
        this.tag(BlockTags.BUTTONS)
                .add(ModBlocks.getRK(ModBlocks.DARK_BUTTON.get()))
                .add(ModBlocks.getRK(ModBlocks.BLOOD_BUTTON.get()))
                .add(ModBlocks.getRK(ModBlocks.VOID_BUTTON.get()))
                .add(ModBlocks.getRK(ModBlocks.VERAWOOD_BUTTON.get()));
        this.tag(BlockTags.FENCE_GATES)
                .add(ModBlocks.getRK(ModBlocks.DARK_FENCE_GATE.get()))
                .add(ModBlocks.getRK(ModBlocks.BLOOD_FENCE_GATE.get()))
                .add(ModBlocks.getRK(ModBlocks.VOID_FENCE_GATE.get()))
                .add(ModBlocks.getRK(ModBlocks.VERAWOOD_FENCE_GATE.get()));

        this.tag(BlockTags.FENCES)
                .add(ModBlocks.getRK(ModBlocks.DARK_FENCE.get()))
                .add(ModBlocks.getRK(ModBlocks.BLOOD_FENCE.get()))
                .add(ModBlocks.getRK(ModBlocks.VOID_FENCE.get()))
                .add(ModBlocks.getRK(ModBlocks.VERAWOOD_FENCE.get()));
        this.tag(BlockTags.WALLS)
                .add(ModBlocks.getRK(ModBlocks.DARK_WALL.get()))
                .add(ModBlocks.getRK(ModBlocks.BLOOD_WALL.get()))
                .add(ModBlocks.getRK(ModBlocks.VOID_WALL.get()))
                .add(ModBlocks.getRK(ModBlocks.VERAWOOD_WALL.get()));
        this.tag(BlockTags.LOGS)
                .add(ModBlocks.getRK(ModBlocks.DARK_LOG.get()))
                .add(ModBlocks.getRK(ModBlocks.DARK_WOOD.get()))
                .add(ModBlocks.getRK(ModBlocks.STRIPPED_DARK_LOG.get()))
                .add(ModBlocks.getRK(ModBlocks.STRIPPED_DARK_WOOD.get()))
                .add(ModBlocks.getRK(ModBlocks.BLOOD_LOG.get()))
                .add(ModBlocks.getRK(ModBlocks.BLOOD_WOOD.get()))
                .add(ModBlocks.getRK(ModBlocks.STRIPPED_BLOOD_LOG.get()))
                .add(ModBlocks.getRK(ModBlocks.STRIPPED_BLOOD_WOOD.get()))
                .add(ModBlocks.getRK(ModBlocks.VOID_LOG.get()))
                .add(ModBlocks.getRK(ModBlocks.VOID_WOOD.get()))
                .add(ModBlocks.getRK(ModBlocks.STRIPPED_VOID_LOG.get()))
                .add(ModBlocks.getRK(ModBlocks.STRIPPED_VOID_WOOD.get()))
                .add(ModBlocks.getRK(ModBlocks.VERAWOOD_LOG.get()))
                .add(ModBlocks.getRK(ModBlocks.VERAWOOD_WOOD.get()))
                .add(ModBlocks.getRK(ModBlocks.STRIPPED_VERAWOOD_LOG.get()))
                .add(ModBlocks.getRK(ModBlocks.STRIPPED_VERAWOOD_WOOD.get()))
                ;
        this.tag(BlockItemTags.LOGS_THAT_BURN.block())
                .add(ModBlocks.getRK(ModBlocks.DARK_LOG.get()))
                .add(ModBlocks.getRK(ModBlocks.DARK_WOOD.get()))
                .add(ModBlocks.getRK(ModBlocks.STRIPPED_DARK_LOG.get()))
                .add(ModBlocks.getRK(ModBlocks.STRIPPED_DARK_WOOD.get()))
                .add(ModBlocks.getRK(ModBlocks.BLOOD_LOG.get()))
                .add(ModBlocks.getRK(ModBlocks.BLOOD_WOOD.get()))
                .add(ModBlocks.getRK(ModBlocks.STRIPPED_BLOOD_LOG.get()))
                .add(ModBlocks.getRK(ModBlocks.STRIPPED_BLOOD_WOOD.get()))
                .add(ModBlocks.getRK(ModBlocks.VOID_LOG.get()))
                .add(ModBlocks.getRK(ModBlocks.VOID_WOOD.get()))
                .add(ModBlocks.getRK(ModBlocks.STRIPPED_VOID_LOG.get()))
                .add(ModBlocks.getRK(ModBlocks.STRIPPED_VOID_WOOD.get()))
                .add(ModBlocks.getRK(ModBlocks.VERAWOOD_LOG.get()))
                .add(ModBlocks.getRK(ModBlocks.VERAWOOD_WOOD.get()))
                .add(ModBlocks.getRK(ModBlocks.STRIPPED_VERAWOOD_LOG.get()))
                .add(ModBlocks.getRK(ModBlocks.STRIPPED_VERAWOOD_WOOD.get()))
        ;
        this.tag(BlockTags.PLANKS)
                .add(ModBlocks.getRK(ModBlocks.BLOOD_PLANKS.get()))
                .add(ModBlocks.getRK(ModBlocks.DARK_PLANKS.get()))
                .add(ModBlocks.getRK(ModBlocks.VOID_PLANKS.get()))
                .add(ModBlocks.getRK(ModBlocks.VERAWOOD_PLANKS.get()))
        ;
        this.tag(BlockTags.LEAVES)
                .add(ModBlocks.getRK(ModBlocks.DARK_LEAVES.get()))
                .add(ModBlocks.getRK(ModBlocks.BLOOD_LEAVES.get()))
                .add(ModBlocks.getRK(ModBlocks.VOID_LEAVES.get()))
                .add(ModBlocks.getRK(ModBlocks.VERAWOOD_LEAVES.get()));
        
        this.tag(BlockTags.SIGNS)
                .add(ModBlocks.getRK(ModBlocks.DARK_SIGN.get()))
                .add(ModBlocks.getRK(ModBlocks.BLOOD_SIGN.get()))
                .add(ModBlocks.getRK(ModBlocks.VOID_SIGN.get()))
                .add(ModBlocks.getRK(ModBlocks.VERAWOOD_SIGN.get()));
        this.tag(BlockTags.WALL_SIGNS)
                .add(ModBlocks.getRK(ModBlocks.DARK_WALL_SIGN.get()))
                .add(ModBlocks.getRK(ModBlocks.BLOOD_WALL_SIGN.get()))
                .add(ModBlocks.getRK(ModBlocks.VOID_WALL_SIGN.get()))
                .add(ModBlocks.getRK(ModBlocks.VERAWOOD_WALL_SIGN.get()));
        this.tag(BlockTags.CEILING_HANGING_SIGNS)
                .add(ModBlocks.getRK(ModBlocks.DARK_HANGING_SIGN.get()))
                .add(ModBlocks.getRK(ModBlocks.BLOOD_HANGING_SIGN.get()))
                .add(ModBlocks.getRK(ModBlocks.VOID_HANGING_SIGN.get()))
                .add(ModBlocks.getRK(ModBlocks.VERAWOOD_HANGING_SIGN.get()));
        this.tag(BlockTags.WALL_HANGING_SIGNS)
                .add(ModBlocks.getRK(ModBlocks.DARK_WALL_HANGING_SIGN.get()))
                .add(ModBlocks.getRK(ModBlocks.BLOOD_WALL_HANGING_SIGN.get()))
                .add(ModBlocks.getRK(ModBlocks.VOID_WALL_HANGING_SIGN.get()))
                .add(ModBlocks.getRK(ModBlocks.VERAWOOD_WALL_HANGING_SIGN.get()));


        this.tag(BlockTags.FLOWERS)
                .add(ModBlocks.getRK(ModBlocks.CATMINT.get()))
                .add(ModBlocks.getRK(ModBlocks.LOTUS.get()));
        //this.tag(ModTags.Blocks.VOID_ELEVATIONS)
                /*.add(ModBlocks.getRK(ModBlocks.VOID_ALTAR.get()))
                .add(ModBlocks.getRK(ModBlocks.VOID_PEDESTAL.get()));*/
        this.tag(ModTags.Blocks.VOIDKIN_BLOCKS)
                /*.add(ModBlocks.getRK(ModBlocks.VOID_ALTAR.get()))
                .add(ModBlocks.getRK(ModBlocks.VOID_PEDESTAL.get()))*/
                .add(ModBlocks.getRK(ModBlocks.BLOOD_WOOD.get()));
        this.tag(BlockTags.PORTALS);
                //.add(ModBlocks.getRK(ModBlocks.DEATH_PORTAL.get()));
                //.add(ModBlocks.getRK(ModBlocks.XION_PORTAL.get()));
        this.tag(ModTags.Blocks.PORTAL_POOL)
                .add(BlockIds.LAVA, ModBlocks.getRK(ModBlocks.SHIMMER_BLOCK.get()), ModBlocks.getRK(ModBlocks.BLOOD_BLOCK.get()),ModBlocks.getRK(ModBlocks.DEITY_BLOOD_BLOCK.get()));
        this.tag(ModTags.Blocks.INCORRECT_FOR_ABYSSAL_TOOLS)
                .addTag(BlockTags.LOGS)
                .addTag(BlockTags.LEAVES)
                .addTag(BlockTags.PLANKS)
                .remove(ModTags.Blocks.NEEDS_ABYSSAL_TOOLS);
        this.tag(ModTags.Blocks.NEEDS_ABYSSAL_TOOLS)
                .add(BlockItemIds.END_STONE.block())
                .add(ModBlocks.getRK(ModBlocks.DARKNESS_BLOCK.get()));
        this.tag(ModTags.Blocks.CACTI)
                .add(ModBlocks.getRK(ModBlocks.ANTI_CACTUS.get()),ModBlocks.getRK(ModBlocks.BLOOD_CACTUS.get()),ModBlocks.getRK(ModBlocks.DARK_CACTUS.get()),BlockItemIds.CACTUS.block());

        this.tag(BlockTags.CROPS)
                .add(ModBlocks.getRK(ModBlocks.DARK_PLANT.get()));
        this.tag(BlockTags.FLOWER_POTS)
                .add(ModBlocks.POTTED_DARK_SAPLING.getKey())
                .add(ModBlocks.POTTED_BLOOD_SAPLING.getKey())
                .add(ModBlocks.POTTED_VOID_SAPLING.getKey())
                .add(ModBlocks.POTTED_VERAWOOD_SAPLING.getKey())
                .add(ModBlocks.POTTED_DARK_CACTUS.getKey())
                .add(ModBlocks.POTTED_BLOOD_CACTUS.getKey())
                .add(ModBlocks.POTTED_ANTI_CACTUS.getKey())
                .add(ModBlocks.POTTED_END_CACTUS.getKey());


    }
}
