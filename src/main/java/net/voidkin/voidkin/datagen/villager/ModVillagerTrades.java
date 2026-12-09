package net.voidkin.voidkin.datagen.villager;

import net.minecraft.core.HolderSet;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.packs.resources.Resource;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.trading.TradeCost;
import net.minecraft.world.item.trading.VillagerTrade;
import net.minecraft.world.item.trading.VillagerTrades;
import net.voidkin.voidkin.Voidkin;
import net.voidkin.voidkin.enchantments.ModEnchantments;
import net.voidkin.voidkin.item.ModItems;

import java.util.List;
import java.util.Optional;

public class ModVillagerTrades {

    public static final ResourceKey<VillagerTrade> FARMER_1_EMERALD_DARK_SEEDS = createKey("farmer/1/emerald_dark_seeds");
    public static final ResourceKey<VillagerTrade> FARMER_1_STRAWBERRY_EMERALD = createKey("farmer/1/strawberry_emerald");

    public static final ResourceKey<VillagerTrade> FARMER_2_EMERALD_DARK_STAR_FRUIT = createKey("farmer/2/emerald_dark_star_fruit");

    public static final ResourceKey<VillagerTrade> LIBRARIAN_1_BOOK_AND_DARK_STAR_FRUIT_ENCHANTED_BOOK = createKey("librarian/1/book_and_dark_star_fruit_enchanted_book");
    public static void bootstrap(BootstrapContext<VillagerTrade> context){
        var items = context.lookup(Registries.ITEM);
        var enchantments = context.lookup(Registries.ENCHANTMENT);

        context.register(FARMER_1_EMERALD_DARK_SEEDS, new VillagerTrade(
                new TradeCost(Items.EMERALD, 4),
                new ItemStackTemplate(ModItems.DARK_SEEDS, 2),
                12, 12, 0.25f, Optional.empty(), List.of()
        ));
        context.register(FARMER_1_STRAWBERRY_EMERALD, new VillagerTrade(
                new TradeCost(ModItems.STRAWBERRY, 12),
                new ItemStackTemplate(Items.EMERALD, 2),
                12, 6, 0.05f, Optional.empty(), List.of()
        ));
        context.register(FARMER_2_EMERALD_DARK_STAR_FRUIT, new VillagerTrade(
                new TradeCost(Items.EMERALD, 12),
                new ItemStackTemplate(ModItems.DARK_STAR_FRUIT, 4),
                13, 24, 0.35f, Optional.empty(), List.of()
        ));

        context.register(LIBRARIAN_1_BOOK_AND_DARK_STAR_FRUIT_ENCHANTED_BOOK, new VillagerTrade(
                new TradeCost(Items.BOOK, 1),
                Optional.of(new TradeCost(ModItems.DARK_STAR_FRUIT,4)),
                new ItemStackTemplate(Items.ENCHANTED_BOOK, 1),
                12, 12, 0.25f, Optional.empty(),
                VillagerTrades.enchantedBook(items, HolderSet.direct(enchantments.getOrThrow(ModEnchantments.BLOOD_WALKER)))
        ));
    }

    private static ResourceKey<VillagerTrade> createKey(String name){
        return ResourceKey.create(Registries.VILLAGER_TRADE, Identifier.fromNamespaceAndPath(Voidkin.MODID, name));
    }
}
