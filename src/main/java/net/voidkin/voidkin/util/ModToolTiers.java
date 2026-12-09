package net.voidkin.voidkin.util;

import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.block.Blocks;

import net.neoforged.neoforge.common.Tags;
import net.voidkin.voidkin.item.ModItems;

public class ModToolTiers {
    public static final ToolMaterial DARKNESS = new ToolMaterial(ModTags.Blocks.ANTI_VOID_BLOCKS,1300,13.0F,6.5F,22,ModTags.Items.ABYSSAL_REPAIRABLE);
    public static final ToolMaterial CACTUS = new ToolMaterial(BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 13,130,3.0F,10, ModTags.Items.CACTUS);
    public static final ToolMaterial WOODEN_DARK = new ToolMaterial(ModTags.Blocks.VOIDKIN_BLOCKS, 13, 130, 1.3F, 5, ItemTags.PLANKS);


}
