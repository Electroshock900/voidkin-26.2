package net.voidkin.voidkin.datagen;

import net.minecraft.references.BlockItemIds;
import net.minecraft.references.ItemIds;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.data.ItemTagsProvider;
import net.voidkin.voidkin.Voidkin;
import net.voidkin.voidkin.block.ModBlocks;
import net.voidkin.voidkin.item.ModItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.level.block.Block;
import net.voidkin.voidkin.util.ModTags;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class ModItemTagGenerator extends ItemTagsProvider {
    public ModItemTagGenerator(PackOutput p_275343_, CompletableFuture<HolderLookup.Provider> p_275729_) {
        super(p_275343_, p_275729_, Voidkin.MODID);
    }

    @Override
    protected void addTags(HolderLookup.Provider pProvider) {
        this.tag(ItemTags.ARROWS)
                .add(ModItems.getRK(ModItems.ARESARROW.get()));
        //this.tag(ModTags.Items.CHAKRAM_ENCHANTABLE)
                //.add(ModItems.getRK(ModItems.CHAKRAM.get()));
        this.tag(ModTags.Items.VOIDKIN_CHANGEABLE)
                .add(ModItems.getRK(ModItems.ANTI_CACTUS_SWORD.get()))
                .add(ModItems.getRK(ModItems.CACTUS_SWORD.get()))
                .add(ItemIds.IRON_INGOT)
                .add(ItemIds.GOLD_INGOT);
        //this.tag(ItemTags.TRIDENT_ENCHANTABLE)
                //.add(ModItems.getRK(ModItems.CHAKRAM.get()));

        this.tag(ItemTags.TRIMMABLE_ARMOR)
                .add(
                        ModItems.getRK(ModItems.AMETHYST_HELMET.get()),
                        ModItems.getRK(ModItems.AMETHYST_CHESTPLATE.get()),
                        ModItems.getRK(ModItems.AMETHYST_LEGGINGS.get()),
                        ModItems.getRK(ModItems.AMETHYST_BOOTS.get())
                );
        this.tag(ItemTags.LOGS_THAT_BURN)
                .add(ModItems.getRK(ModBlocks.DARK_LOG.asItem()))
                .add(ModItems.getRK(ModBlocks.DARK_WOOD.asItem()))
                .add(ModItems.getRK(ModBlocks.BLOOD_LOG.asItem()))
                .add(ModItems.getRK(ModBlocks.BLOOD_WOOD.asItem()))
                .add(ModItems.getRK(ModBlocks.VOID_LOG.asItem()))
                .add(ModItems.getRK(ModBlocks.VOID_WOOD.asItem()))
                .add(ModItems.getRK(ModBlocks.VERAWOOD_LOG.asItem()))
                .add(ModItems.getRK(ModBlocks.VERAWOOD_WOOD.asItem()))
                .add(ModItems.getRK(ModBlocks.STRIPPED_DARK_LOG.asItem()))
                .add(ModItems.getRK(ModBlocks.STRIPPED_DARK_WOOD.asItem()))
                .add(ModItems.getRK(ModBlocks.STRIPPED_BLOOD_LOG.asItem()))
                .add(ModItems.getRK(ModBlocks.STRIPPED_BLOOD_WOOD.asItem()))
                .add(ModItems.getRK(ModBlocks.STRIPPED_VOID_LOG.asItem()))
                .add(ModItems.getRK(ModBlocks.STRIPPED_VOID_WOOD.asItem()))
                .add(ModItems.getRK(ModBlocks.STRIPPED_VERAWOOD_LOG.asItem()))
                .add(ModItems.getRK(ModBlocks.STRIPPED_VERAWOOD_WOOD.asItem()))
        ;
        this.tag(ItemTags.PLANKS)
                .add(ModItems.getRK(ModBlocks.DARK_PLANKS.asItem()))
                .add(ModItems.getRK(ModBlocks.BLOOD_PLANKS.asItem()))
                .add(ModItems.getRK(ModBlocks.VOID_PLANKS.asItem()))
                .add(ModItems.getRK(ModBlocks.VERAWOOD_PLANKS.asItem()))
        ;
        this.tag(ModTags.Items.DARK_LOGS)
                .add(ModItems.getRK(ModBlocks.DARK_LOG.asItem()))
                .add(ModItems.getRK(ModBlocks.DARK_WOOD.asItem()))
                .add(ModItems.getRK(ModBlocks.STRIPPED_DARK_LOG.asItem()))
                .add(ModItems.getRK(ModBlocks.STRIPPED_DARK_WOOD.asItem()));
        this.tag(ModTags.Items.BLOOD_LOGS)
                .add(ModItems.getRK(ModBlocks.BLOOD_LOG.asItem()))
                .add(ModItems.getRK(ModBlocks.BLOOD_WOOD.asItem()))
                .add(ModItems.getRK(ModBlocks.STRIPPED_BLOOD_LOG.asItem()))
                .add(ModItems.getRK(ModBlocks.STRIPPED_BLOOD_WOOD.asItem()));
        this.tag(ModTags.Items.VOID_LOGS)
                .add(ModItems.getRK(ModBlocks.VOID_LOG.asItem()))
                .add(ModItems.getRK(ModBlocks.VOID_WOOD.asItem()))
                .add(ModItems.getRK(ModBlocks.STRIPPED_VOID_LOG.asItem()))
                .add(ModItems.getRK(ModBlocks.STRIPPED_VOID_WOOD.asItem()));
        this.tag(ModTags.Items.VERAWOOD_LOGS)
                .add(ModItems.getRK(ModBlocks.VERAWOOD_LOG.asItem()))
                .add(ModItems.getRK(ModBlocks.VERAWOOD_WOOD.asItem()))
                .add(ModItems.getRK(ModBlocks.STRIPPED_VERAWOOD_LOG.asItem()))
                .add(ModItems.getRK(ModBlocks.STRIPPED_VERAWOOD_WOOD.asItem()));

        this.tag(ModTags.Items.PORTAL_ACTIVATOR)
                .addTag(Tags.Items.GEMS_DIAMOND)
                .addTag(ModTags.Items.VOIDKIN_CHANGEABLE)
                .add(ItemIds.IRON_INGOT);
        this.tag(ModTags.Items.ABYSSAL_REPAIRABLE).add(ModItems.getRK(ModItems.DARK_SHARD.get()));
        this.tag(ModTags.Items.CACTUS)
                .add(ModItems.getRK(ModBlocks.ANTI_CACTUS.asItem()),ModItems.getRK(ModBlocks.DARK_CACTUS.asItem()),ModItems.getRK(ModBlocks.BLOOD_CACTUS.asItem()), BlockItemIds.CACTUS.item());

        this.tag(ItemTags.SWORDS)
                .add(ModItems.getRK(ModItems.CACTUS_SWORD.get()),ModItems.getRK(ModItems.ANTI_CACTUS_SWORD.get()), ModItems.getRK(ModItems.BLOOD_CACTUS_SWORD.get()));
        this.tag(ItemTags.AXES).add(ModItems.getRK(ModItems.REGROWTHAXE.get()));
        this.tag(ItemTags.BOW_ENCHANTABLE).add(ModItems.getRK(ModItems.CACTUS_BOW.get()),ModItems.getRK(ModItems.BLOOD_CACTUS_BOW.get()),ModItems.getRK(ModItems.ARESBOW.get()));
        this.tag(ItemTags.ARROWS).add(ModItems.getRK(ModItems.ARESARROW.get()),ModItems.getRK(ModItems.CACTUS_SPINE.get()),ModItems.getRK(ModItems.BLOOD_SPINE.get()),ModItems.getRK(ModItems.ANTI_SPINE.get()));

        this.tag(ItemTags.HEAD_ARMOR).add(ModItems.getRK(ModItems.AMETHYST_HELMET.get()),ModItems.getRK(ModItems.ABYSS_HELMET.get()));
        this.tag(ItemTags.CHEST_ARMOR).add(ModItems.getRK(ModItems.AMETHYST_CHESTPLATE.get()),ModItems.getRK(ModItems.ABYSS_CHESTPLATE.get()));
        this.tag(ItemTags.LEG_ARMOR).add(ModItems.getRK(ModItems.AMETHYST_LEGGINGS.get()),ModItems.getRK(ModItems.ABYSS_LEGGINGS.get()));
        this.tag(ItemTags.FOOT_ARMOR).add(ModItems.getRK(ModItems.AMETHYST_BOOTS.get()),ModItems.getRK(ModItems.ABYSS_BOOTS.get()),ModItems.getRK(ModItems.BLOOD_BOOTS.get()));

        this.tag(ItemTags.BOATS).add(ModItems.getRK(ModItems.DARK_BOAT.get()),ModItems.getRK(ModItems.BLOOD_BOAT.get()),ModItems.getRK(ModItems.VOID_BOAT.get()),ModItems.getRK(ModItems.VERAWOOD_BOAT.get()));
        this.tag(ItemTags.CHEST_BOATS).add(ModItems.getRK(ModItems.DARK_CHEST_BOAT.get()),ModItems.getRK(ModItems.BLOOD_CHEST_BOAT.get()),ModItems.getRK(ModItems.VOID_CHEST_BOAT.get()),ModItems.getRK(ModItems.VERAWOOD_CHEST_BOAT.get()));


    }

}
