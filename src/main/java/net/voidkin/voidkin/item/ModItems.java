package net.voidkin.voidkin.item;

import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.equipment.ArmorMaterials;
import net.minecraft.world.item.equipment.ArmorType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.voidkin.voidkin.block.ModBlocks;
import net.voidkin.voidkin.entity.ModEntities;
import net.voidkin.voidkin.fluid.ModFluids;
import net.voidkin.voidkin.item.armor.*;
import net.voidkin.voidkin.item.custom.*;
import net.voidkin.voidkin.item.projectiles.Anti_Cactus_Spine_Item;
import net.voidkin.voidkin.item.projectiles.AresArrowItem;
import net.voidkin.voidkin.item.projectiles.Blood_Spine_Item;
import net.voidkin.voidkin.item.projectiles.Cactus_Spine_Item;
import net.voidkin.voidkin.sounds.ModSounds;
import net.minecraft.world.item.*;

import net.voidkin.voidkin.util.ModArmorMaterials;
import net.voidkin.voidkin.util.ModFoods;
import net.voidkin.voidkin.util.ModToolTiers;


import static net.voidkin.voidkin.Voidkin.MODID;

public class ModItems {

    // Create a Deferred Register to hold Items which will all be registered under the "voidkin" namespace
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MODID);

    //public static final DeferredRegister<Entity> ENTITIES = DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, MODID);
    //public static final DeferredItem<Item> VOID_TORCH = ITEMS.registerItem("void_torch", properties -> new StandingAndWallBlockItem(ModBlocks.VOID_TORCH.get(),ModBlocks.VOID_WALL_TORCH.get(), Direction.DOWN, new Item.Properties()));
    //public static final DeferredItem<Item> D_TORCH = ITEMS.registerItem("d_torch", properties -> new StandingAndWallBlockItem(ModBlocks.D_TORCH.get(),ModBlocks.D_WALL_TORCH.get(), Direction.DOWN, new Item.Properties()));

    public static final DeferredItem<Item> CANDY_CANE_SUGAR = ITEMS.registerItem("candy_cane_sugar", properties -> new ModFuelItem(new Item.Properties(),640));
    public static final DeferredItem<Item> SMILE = ITEMS.registerItem("smile", properties -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> FIRE_CHARM = ITEMS.registerItem("fire_charm", properties -> new Item(new Item.Properties().fireResistant()));
    public static final DeferredItem<Item> RAW_DARK_SHARD = ITEMS.registerItem("raw_dark_shard", properties -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> DARK_SHARD = ITEMS.registerItem("dark_shard", properties -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> ETERNAL_GOBLET = ITEMS.registerItem("eternal_goblet", properties -> new EternalGobletItem(new Item.Properties().stacksTo(13)));
    public static final DeferredItem<Item> ETERNAL_GOBLET_ABYSS = ITEMS.registerItem("eternal_goblet_abyss", properties -> new EternalGobletItem(new Item.Properties().stacksTo(13)));
    public static final DeferredItem<Item> ETERNAL_GOBLET_WATER = ITEMS.registerItem("eternal_goblet_water", properties -> new EternalGobletItem(new Item.Properties().stacksTo(13)));
    public static final DeferredItem<Item> ETERNAL_GOBLET_BLOOD = ITEMS.registerItem("eternal_goblet_blood", properties -> new EternalGobletItem(new Item.Properties().stacksTo(13)));
    public static final DeferredItem<Item> ETERNAL_GOBLET_DEITY = ITEMS.registerItem("eternal_goblet_deity", properties -> new EternalGobletItem(new Item.Properties().stacksTo(13)));
    public static final DeferredItem<Item> ETERNAL_GOBLET_DRAGON_BREATH = ITEMS.registerItem("eternal_goblet_dragon_breath", properties -> new EternalGobletItem(new Item.Properties().stacksTo(13)));


//Weapons and Shields
    public static final DeferredItem<Item> TURTLESHIELD = ITEMS.registerItem("turtle_shield", properties -> new ShieldItem(new Item.Properties()));

    public static final DeferredItem<Item> CACTUS_SWORD = ITEMS.registerItem("cactus_sword", properties -> new CactusSwordItem(properties.sword(ModToolTiers.CACTUS,3,2.0F)));
    public static final DeferredItem<Item> ANTI_CACTUS_SWORD = ITEMS.registerItem("anti_cactus_sword", properties -> new AntiCactusSwordItem(properties.sword(ModToolTiers.CACTUS,3,2.0F)));
    public static final DeferredItem<Item> BLOOD_CACTUS_SWORD = ITEMS.registerItem("cactus_blood_sword", properties -> new BloodCactusSwordItem(properties.sword(ModToolTiers.CACTUS,3,2.0F)));
    public static final DeferredItem<Item> END_CACTUS_SWORD = ITEMS.registerItem("cactus_end_sword", properties -> new EndCactusSwordItem(properties.sword(ModToolTiers.CACTUS,3,2.0F)));

    public static final DeferredItem<Item> CACTUS_BOW = ITEMS.registerItem("cactus_bow", properties -> new CactusBowItem(new Item.Properties().stacksTo(1)));
    public static final DeferredItem<Item> CACTUS_SPINE = ITEMS.registerItem("cactus_spine",properties ->new Cactus_Spine_Item(new Item.Properties().stacksTo(64)));
    public static final DeferredItem<Item> BLOOD_CACTUS_BOW = ITEMS.registerItem("blood_cactus_bow", properties -> new BloodCactusBowItem(new Item.Properties().stacksTo(1)));
    public static final DeferredItem<Item> BLOOD_SPINE = ITEMS.registerItem("blood_spine",properties ->new Blood_Spine_Item(new Item.Properties().stacksTo(64)));
    public static final DeferredItem<Item> ANTI_SPINE = ITEMS.registerItem("anti_spine",properties ->new Anti_Cactus_Spine_Item(new Item.Properties().stacksTo(64)));

    //public static final DeferredItem<Item> CHAKRAM = ITEMS.registerItem("chakram", properties -> new ChakramItem(properties.sword(ModToolTiers.DARKNESS,0,6.0F).fireResistant()));
    public static final DeferredItem<Item> SCYTHE = ITEMS.registerItem("scythe", properties -> new Item(properties.sword(ModToolTiers.DARKNESS,7.0f,-5f).stacksTo(1)));

    public static final DeferredItem<Item> ARESBOW = ITEMS.registerItem("aresbow", properties -> new AresBowItem(new Item.Properties().fireResistant().stacksTo(1)));
    public static final DeferredItem<Item> ARESARROW = ITEMS.registerItem("ares_arrow", properties -> new AresArrowItem(new Item.Properties().fireResistant().stacksTo(64)));

    public static final DeferredItem<Item> REGROWTHAXE = ITEMS.registerItem("regrowth_axe", properties -> new AxeOfRegrowthItem(properties.axe(ToolMaterial.IRON,1.5f,-3.2f).stacksTo(1)));
    //public static final DeferredItem<Item> TOMAHAWK = ITEMS.registerItem("tomahawk", properties -> new TomahawkItem(new Item.Properties().stacksTo(16)));



    public static final DeferredItem<Item> QUIVER = ITEMS.registerItem("quiver",
            properties -> new QuiverItem(new Item.Properties().stacksTo(1), 9));
    public static final DeferredItem<Item> BIG_QUIVER = ITEMS.registerItem("big_quiver",
            properties -> new QuiverItem(new Item.Properties().stacksTo(1), 27));
    public static final DeferredItem<Item> VOID_QUIVER = ITEMS.registerItem("void_quiver",
            properties -> new QuiverItem(new Item.Properties().stacksTo(1), 54));


    public static final DeferredItem<BackpackItem> BACKPACK = ITEMS.registerItem("backpack",
            properties -> new BackpackItem(new Item.Properties(), 27));

    public static final DeferredItem<BackpackItem> BIG_BACKPACK = ITEMS.registerItem("big_backpack",
            properties -> new BackpackItem(new Item.Properties(), 54));

    

    public static final DeferredItem<HammerItem> WOOD_HAMMER = ITEMS.registerItem("wood_hammer",
            properties -> new HammerItem(properties.pickaxe(ToolMaterial.WOOD,3f, -3.5F),1));

    public static final DeferredItem<HammerItem> DARKNESS_HAMMER = ITEMS.registerItem("dark_hammer",
            properties -> new HammerItem(properties.pickaxe(ModToolTiers.DARKNESS,7f, -3.5F)
            ,5));
    public static final DeferredItem<BigShovelItem> BIG_SHOVEL = ITEMS.registerItem("big_shovel",
            properties -> new BigShovelItem(properties.shovel(ModToolTiers.DARKNESS, 7f, -3.5F),1));

    public static final DeferredItem<Item> DARK_SEEDS = ITEMS.registerItem("dark_seeds",
            properties -> new BlockItem(ModBlocks.DARK_PLANT.get(), properties));

    public static final DeferredItem<Item> DARK_STAR_FRUIT = ITEMS.registerItem("dark_star_fruit",
            properties -> new Item(properties.food(ModFoods.DARK_STAR_FRUIT,ModFoods.DARK_STAR_FRUIT_CONSUMABLE)));

    public static final DeferredItem<Item> STRAWBERRY_SEEDS = ITEMS.registerItem("strawberry_seeds",
            properties -> new BlockItem(ModBlocks.STRAWBERRY_BUSH.get(), properties));

    public static final DeferredItem<Item> STRAWBERRY = ITEMS.registerItem("strawberry",
            properties -> new Item(properties.food(ModFoods.STRAWBERRY)));


    public static final DeferredItem<Item> BOLT = ITEMS.registerItem("lightning_bolt",
            properties -> new Lightning_Bolt(new Item.Properties()));


    public static final DeferredItem<Item> CHAINSAW =
            ITEMS.registerItem("chainsaw", properties -> new ChainsawItem(new Item.Properties().durability(32)));

    public static final DeferredItem<Item> BEETLEWINGS = ITEMS.registerItem("beetlewings", properties -> new BeetleWingsItem(new Item.Properties().durability(543).rarity(Rarity.UNCOMMON)));

    public static final DeferredItem<Item> SOUL_COIN = ITEMS.registerItem("soul_coin", properties -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> SOUL_MUD = ITEMS.registerItem("soul_mud", properties -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> DARK_SHARD_AND_STEEL = ITEMS.registerItem("dark_shard_and_steel", DarkShardAndSteelItem::new);
    public static final DeferredItem<Item> CHAOTIC_FLINT_AND_STEEL = ITEMS.registerItem("chaotic_flint_and_steel", ChaoticFlintAndSteelItem::new);
    public static final DeferredItem<Item> ETHEREAL_FLINT_AND_STEEL = ITEMS.registerItem("ethereal_flint_and_steel", EtherealFlintAndSteelItem::new);

//Spawn Eggs
    public static final DeferredItem<Item> CACTUS_EGG = ITEMS.registerItem("cactus_egg", properties -> new SpawnEggItem(properties.spawnEgg(ModEntities.CACTUS_BUDDY.get())/*,0x649832,0xbabf95*/));
    public static final DeferredItem<Item> CELESTIAL_TURTLE_EGG = ITEMS.registerItem("celestial_turtle_egg", properties -> new SpawnEggItem(properties.spawnEgg(ModEntities.CELESTIAL_TURTLE.get())));//0x150840, 0x001900
    //public static final DeferredItem<Item> CHEESE_HORSE_EGG = ITEMS.registerItem("cheese_horse_egg", properties -> new SpawnEggItem(properties.spawnEgg(ModEntities.CHEESE_HORSE.get())));//0xe6ca7c, 0xd9ac2c,
    //public static final DeferredItem<Item> MEAT_DONKEY_EGG = ITEMS.registerItem("meat_donkey_egg", properties -> new SpawnEggItem(properties.spawnEgg(ModEntities.MEAT_DONKEY.get())));//0xe67a7c, 0xd92c2c,
    //public static final DeferredItem<Item> HOAGIE_MULE_EGG = ITEMS.registerItem("hoagie_mule_egg", properties -> new SpawnEggItem(properties.spawnEgg(ModEntities.HOAGIE_MULE.get())));//0xe6ca7c, 0xd9ac2c,
    public static final DeferredItem<Item> EYEBALL_MONSTER_EGG = ITEMS.registerItem("eyeball_monster_egg", properties -> new SpawnEggItem(properties.spawnEgg(ModEntities.EYEBALL_MONSTER.get())));//0xffffff,0xf5ffc4,
    public static final DeferredItem<Item> SKULL_EGG = ITEMS.registerItem("skull_egg", properties -> new SpawnEggItem(properties.spawnEgg(ModEntities.SKULL.get())));
    public static final DeferredItem<Item> MINI_SKULL_EGG = ITEMS.registerItem("mini_skull_egg", properties -> new SpawnEggItem(properties.spawnEgg(ModEntities.MINI_SKULL.get())));//0x432f02,0xff24ff,
    public static final DeferredItem<Item> LION_THING_EGG = ITEMS.registerItem("lion_thing_egg", properties -> new SpawnEggItem(properties.spawnEgg(ModEntities.LION_THING.get())));//0x773d3d,0x2e2e2e,
    public static final DeferredItem<Item> MANTA_RAY_EGG = ITEMS.registerItem("manta_ray_egg", properties -> new SpawnEggItem(properties.spawnEgg(ModEntities.MANTA_RAY.get())));//0x773d3d,0x2e2e2e,
    public static final DeferredItem<Item> OWL_EGG = ITEMS.registerItem("owl_egg", properties -> new SpawnEggItem(properties.spawnEgg(ModEntities.OWL.get())));//0x773d3d,0xcba5a5,
    public static final DeferredItem<Item> HORNED_OWL_EGG = ITEMS.registerItem("horned_owl_egg", properties -> new SpawnEggItem(properties.spawnEgg(ModEntities.HORNED_OWL.get())));//0x773d3d,0xcba5a5,
    public static final DeferredItem<Item> PENGUIN_EGG = ITEMS.registerItem("penguin_egg", properties -> new SpawnEggItem(properties.spawnEgg(ModEntities.PENGUIN.get())));//0x473d77,0x756aa9,
    public static final DeferredItem<Item> WAR_TURTLE_EGG = ITEMS.registerItem("war_turtle_egg",properties -> new SpawnEggItem(  properties.spawnEgg(ModEntities.WAR_TURTLE.get())));//0x223f1e, 0x2e7f31,
    public static final DeferredItem<Item> WAR_TORTOISE_EGG = ITEMS.registerItem("war_tortoise_egg", properties -> new SpawnEggItem(properties.spawnEgg(ModEntities.WAR_TORTOISE.get())));//0x473d77,0x756aa9,
    //public static final DeferredItem<Item> WAR_TORTOISE_HYBRID_EGG = ITEMS.registerItem("war_tortoise_hybrid_egg", properties -> new SpawnEggItem(properties.spawnEgg(ModEntities.WAR_TORTOISE_HYBRID.get())));//0x473d77,0x756aa9,


//Buckets
    public static final DeferredItem<Item> SOAP_WATER_BUCKET = ITEMS.registerItem("soap_water_bucket",
            properties -> new BucketItem(ModFluids.SOURCE_SOAP_WATER.get(),
                    new Item.Properties().craftRemainder(Items.BUCKET).stacksTo(1)));
    public static final DeferredItem<Item> ENDER_BLOOD_BUCKET = ITEMS.registerItem("ender_blood_bucket",
            properties -> new BucketItem(ModFluids.SOURCE_ENDER_BLOOD.get(),
                    new Item.Properties().craftRemainder(Items.BUCKET).stacksTo(1)));
    public static final DeferredItem<Item> BLOOD_BUCKET = ITEMS.registerItem("blood_bucket",
            properties -> new BucketItem(ModFluids.SOURCE_BLOOD.get(),
                    new Item.Properties().craftRemainder(Items.BUCKET).stacksTo(1)));
   public static final DeferredItem<Item> DEITY_BLOOD_BUCKET = ITEMS.registerItem("deity_blood_bucket",
            properties -> new BucketItem(ModFluids.SOURCE_DEITY_BLOOD.get(),
                    new Item.Properties().craftRemainder(Items.BUCKET).stacksTo(1)));
    public static final DeferredItem<Item> DARK_ESSENCE_BUCKET = ITEMS.registerItem("dark_essense_bucket",
            properties -> new BucketItem(ModFluids.SOURCE_DARK_ESSENCE.get(),
                    new Item.Properties().craftRemainder(Items.BUCKET).stacksTo(1)));
    public static final DeferredItem<Item> VOID_LAVA_BUCKET = ITEMS.registerItem("void_lava_bucket",
            properties -> new BucketItem(ModFluids.SOURCE_VOID_LAVA.get(),
                    new Item.Properties().craftRemainder(Items.BUCKET).stacksTo(1)));
    public static final DeferredItem<Item> SHIMMER_BUCKET = ITEMS.registerItem("shimmer_bucket",
            properties -> new BucketItem(ModFluids.SOURCE_SHIMMER.get(),
                    new Item.Properties().craftRemainder(Items.BUCKET).stacksTo(1)));


//Armor
    public static final DeferredItem<Item> AMETHYST_HELMET = ITEMS.registerItem("amethyst_helmet",
            properties -> new Item(properties.humanoidArmor(ModArmorMaterials.AMETHYST, ArmorType.HELMET)));
    public static final DeferredItem<Item> AMETHYST_CHESTPLATE = ITEMS.registerItem("amethyst_chestplate",
            properties -> new Item(properties.humanoidArmor(ModArmorMaterials.AMETHYST, ArmorType.CHESTPLATE)));
    public static final DeferredItem<Item> AMETHYST_LEGGINGS = ITEMS.registerItem("amethyst_leggings",
            properties -> new Item(properties.humanoidArmor(ModArmorMaterials.AMETHYST, ArmorType.LEGGINGS)));
    public static final DeferredItem<Item> AMETHYST_BOOTS = ITEMS.registerItem("amethyst_boots",
            properties -> new Item(properties.humanoidArmor(ModArmorMaterials.AMETHYST, ArmorType.BOOTS)));

    public static final DeferredItem<Item> ABYSS_HELMET = ITEMS.registerItem("abyss_helmet",
            properties -> new AbyssArmorItem(properties.humanoidArmor(ModArmorMaterials.DARK,ArmorType.HELMET)));
    public static final DeferredItem<Item> ABYSS_CHESTPLATE = ITEMS.registerItem("abyss_chestplate",
            properties -> new AbyssArmorItem(properties.humanoidArmor(ModArmorMaterials.DARK, ArmorType.CHESTPLATE)));
    public static final DeferredItem<Item> ABYSS_LEGGINGS = ITEMS.registerItem("abyss_leggings",
            properties -> new AbyssArmorItem(properties.humanoidArmor(ModArmorMaterials.DARK, ArmorType.LEGGINGS)));
    public static final DeferredItem<Item> ABYSS_BOOTS = ITEMS.registerItem("abyss_boots",
            properties -> new AbyssArmorItem(properties.humanoidArmor(ModArmorMaterials.DARK, ArmorType.BOOTS)));

    public static final DeferredItem<Item> CACTUS_HELMET = ITEMS.registerItem("cactus_helmet",
            properties -> new Item(properties.humanoidArmor(ModArmorMaterials.CACTUS, ArmorType.HELMET)));
    public static final DeferredItem<Item> CACTUS_CHESTPLATE = ITEMS.registerItem("cactus_chestplate",
            properties -> new Item(properties.humanoidArmor(ModArmorMaterials.CACTUS, ArmorType.CHESTPLATE)));
    public static final DeferredItem<Item> CACTUS_LEGGINGS = ITEMS.registerItem("cactus_leggings",
            properties -> new Item(properties.humanoidArmor(ModArmorMaterials.CACTUS, ArmorType.LEGGINGS)));
    public static final DeferredItem<Item> CACTUS_BOOTS = ITEMS.registerItem("cactus_boots",
            properties -> new Item(properties.humanoidArmor(ModArmorMaterials.CACTUS, ArmorType.BOOTS)));

            //properties -> new AbyssArmorItem(ArmorType.BOOTS));
    //public static Map<ArmorType, DeferredItem<AbyssArmorItem>> ABYSS_ARMOR = AbstractArmorItem.createRegistry(ITEMS, "abyss", AbyssArmorItem::new);

    public static final DeferredItem<Item> BLOOD_BOOTS = ITEMS.registerItem("blood_boots",
            properties -> new Item(properties.humanoidArmor(ModArmorMaterials.BLOOD, ArmorType.BOOTS)));

    public static final DeferredItem<Item> FROSTBOOTS = ITEMS.registerItem("frost_boots",
            properties -> new Item(properties.humanoidArmor(ArmorMaterials.IRON, ArmorType.BOOTS).stacksTo(1)));


    public static final DeferredItem<Item> WAR_TORTOISE_ARMOR = ITEMS.registerItem("war_tortoise_armor",
            properties -> new Item(properties.stacksTo(1)));


//Boats
    public static final DeferredItem<Item> DARK_BOAT = ITEMS.registerItem("dark_boat",
            properties -> new BoatItem(ModEntities.DARK_BOAT.get(), new Item.Properties().stacksTo(1)));
    public static final DeferredItem<Item> DARK_CHEST_BOAT = ITEMS.registerItem("dark_chest_boat",
            properties -> new BoatItem(ModEntities.DARK_CHEST_BOAT.get(), new Item.Properties().stacksTo(1)));
    public static final DeferredItem<Item> BLOOD_BOAT = ITEMS.registerItem("blood_boat",
            properties -> new BoatItem(ModEntities.BLOOD_BOAT.get(), new Item.Properties().stacksTo(1)));
    public static final DeferredItem<Item> BLOOD_CHEST_BOAT = ITEMS.registerItem("blood_chest_boat",
            properties -> new BoatItem(ModEntities.BLOOD_CHEST_BOAT.get(), new Item.Properties().stacksTo(1)));
    public static final DeferredItem<Item> VOID_BOAT = ITEMS.registerItem("void_boat",
            properties -> new BoatItem(ModEntities.VOID_BOAT.get(), new Item.Properties().stacksTo(1)));
    public static final DeferredItem<Item> VOID_CHEST_BOAT = ITEMS.registerItem("void_chest_boat",
            properties -> new BoatItem(ModEntities.VOID_CHEST_BOAT.get(), new Item.Properties().stacksTo(1)));
    public static final DeferredItem<Item> VERAWOOD_BOAT = ITEMS.registerItem("verawood_boat",
            properties -> new BoatItem(ModEntities.VERAWOOD_BOAT.get(), new Item.Properties().stacksTo(1)));
    public static final DeferredItem<Item> VERAWOOD_CHEST_BOAT = ITEMS.registerItem("verawood_chest_boat",
            properties -> new BoatItem(ModEntities.VERAWOOD_CHEST_BOAT.get(), new Item.Properties().stacksTo(1)));


//MusicDiscs
    public static final DeferredItem<Item> BAR_BRAWL_MUSIC_DISC = ITEMS.registerItem("bar_brawl_music_disc",
            properties -> new Item(new Item.Properties().stacksTo(1).jukeboxPlayable(ModSounds.BAR_BRAWL_KEY)));
    public static final DeferredItem<Item> GRAVITY_MUSIC_DISC = ITEMS.registerItem("gravity_music_disc",
            properties -> new Item(new Item.Properties().stacksTo(1).jukeboxPlayable(ModSounds.GRAVITY_KEY)));
    public static final DeferredItem<Item> DAISIES_MUSIC_DISC = ITEMS.registerItem("daisies_music_disc",
            properties -> new Item(new Item.Properties().stacksTo(1).jukeboxPlayable(ModSounds.DAISIES_KEY)));
    public static final DeferredItem<Item> UPSIDE_DOWN_MUSIC_DISC = ITEMS.registerItem("upside_down_music_disc",
            properties -> new Item(new Item.Properties().stacksTo(1).jukeboxPlayable(ModSounds.UPSIDE_DOWN_KEY)));
    public static final DeferredItem<Item> ALASTOR_MASHUP_MUSIC_DISC = ITEMS.registerItem("alastor_mashup_music_disc",
            properties -> new Item(new Item.Properties().stacksTo(1).jukeboxPlayable(ModSounds.ALASTOR_KEY)));
    public static final DeferredItem<Item> LOSER_BABY_MUSIC_DISC = ITEMS.registerItem("loser_baby_music_disc",
            properties -> new Item(new Item.Properties().stacksTo(1).jukeboxPlayable(ModSounds.LOSER_BABY_KEY)));
    public static final DeferredItem<Item> LOSIN_STREAK_MUSIC_DISC = ITEMS.registerItem("losin_streak_music_disc",
            properties -> new Item(new Item.Properties().stacksTo(1).jukeboxPlayable(ModSounds.LOSIN_STREAK_KEY)));
    public static final DeferredItem<Item> HUSK_LOVE_MUSIC_DISC = ITEMS.registerItem("husk_love_music_disc",
            properties -> new Item(new Item.Properties().stacksTo(1).jukeboxPlayable(ModSounds.HUSK_LOVE_KEY)));
    public static final DeferredItem<Item> BRIGHTER_MUSIC_DISC = ITEMS.registerItem("brighter_music_disc",
            properties -> new Item(new Item.Properties().stacksTo(1).jukeboxPlayable(ModSounds.BRIGHTER_KEY)));

//Signs
    public static final DeferredItem<Item> DARK_SIGN = ITEMS.registerItem("dark_sign",
            properties -> new SignItem(ModBlocks.DARK_SIGN.get(),ModBlocks.DARK_WALL_SIGN.get(), new Item.Properties().stacksTo(16)));
    public static final DeferredItem<Item> DARK_HANGING_SIGN = ITEMS.registerItem("dark_hanging_sign",
            properties -> new HangingSignItem(ModBlocks.DARK_HANGING_SIGN.get(),ModBlocks.DARK_WALL_HANGING_SIGN.get(),new Item.Properties().stacksTo(16)));

    public static final DeferredItem<Item> BLOOD_SIGN = ITEMS.registerItem("blood_sign",
            properties -> new SignItem(ModBlocks.BLOOD_SIGN.get(),ModBlocks.BLOOD_WALL_SIGN.get(),new Item.Properties().stacksTo(16)));
    public static final DeferredItem<Item> BLOOD_HANGING_SIGN = ITEMS.registerItem("blood_hanging_sign",
            properties -> new HangingSignItem(ModBlocks.BLOOD_HANGING_SIGN.get(),ModBlocks.BLOOD_WALL_HANGING_SIGN.get(),new Item.Properties().stacksTo(16)));

    public static final DeferredItem<Item> VOID_SIGN = ITEMS.registerItem("void_sign",
            properties -> new SignItem(ModBlocks.VOID_SIGN.get(),ModBlocks.VOID_WALL_SIGN.get(), new Item.Properties().stacksTo(16)));
    public static final DeferredItem<Item> VOID_HANGING_SIGN = ITEMS.registerItem("void_hanging_sign",
            properties -> new HangingSignItem(ModBlocks.VOID_HANGING_SIGN.get(),ModBlocks.VOID_WALL_HANGING_SIGN.get(),new Item.Properties().stacksTo(16)));

    public static final DeferredItem<Item> VERAWOOD_SIGN = ITEMS.registerItem("verawood_sign",
            properties -> new SignItem(ModBlocks.VERAWOOD_SIGN.get(),ModBlocks.VERAWOOD_WALL_SIGN.get(), new Item.Properties().stacksTo(16)));
    public static final DeferredItem<Item> VERAWOOD_HANGING_SIGN = ITEMS.registerItem("verawood_hanging_sign",
            properties -> new HangingSignItem(ModBlocks.VERAWOOD_HANGING_SIGN.get(),ModBlocks.VERAWOOD_WALL_HANGING_SIGN.get(),new Item.Properties().stacksTo(16)));

    public static final DeferredItem<Item> IRON_WARTURTLE_ARMOR = ITEMS.registerItem("iron_warturtle_armor",
            properties -> new WarTurtleArmor(properties.stacksTo(1).durability(200)));
    public static final DeferredItem<Item> GOLD_WARTURTLE_ARMOR = ITEMS.registerItem("gold_warturtle_armor",
            properties -> new WarTurtleArmor(properties.stacksTo(1).durability(300)));
    public static final DeferredItem<Item> DIAMOND_WARTURTLE_ARMOR = ITEMS.registerItem("diamond_warturtle_armor",
            properties -> new WarTurtleArmor(properties.stacksTo(1).durability(800)));
    public static final DeferredItem<Item> NETHERITE_WARTURTLE_ARMOR = ITEMS.registerItem("netherite_warturtle_armor",
            properties -> new WarTurtleArmor(properties.stacksTo(1).durability(1000)));
    public static final DeferredItem<Item> DARK_WARTURTLE_ARMOR = ITEMS.registerItem("dark_warturtle_armor",
            properties -> new WarTurtleArmor(properties.stacksTo(1).durability(1300)));


    public static ResourceKey<Item> getRK(Item item) {
        return BuiltInRegistries.ITEM.getResourceKey(item).get();
    }


    public static void register(IEventBus eventbus) {ITEMS.register(eventbus);}

}