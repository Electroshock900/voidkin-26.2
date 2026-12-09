package net.voidkin.voidkin.entity;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.vehicle.boat.Boat;
import net.minecraft.world.entity.vehicle.boat.ChestBoat;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.voidkin.voidkin.Voidkin;
import net.voidkin.voidkin.entity.projectiles.*;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.voidkin.voidkin.entity.custom.*;
import net.voidkin.voidkin.item.ModItems;

import java.util.function.Supplier;

public class ModEntities {
    public static DeferredRegister<EntityType<?>> ENTITY_TYPES = DeferredRegister.create(BuiltInRegistries.ENTITY_TYPE, Voidkin.MODID);


    public static final ResourceKey<EntityType<?>> ARES_ARROW_KEY = ResourceKey.create(Registries.ENTITY_TYPE,
        Identifier.fromNamespaceAndPath(Voidkin.MODID, "aresarrow"));
    public static final Supplier<EntityType<AresArrow>> ARESARROW = ENTITY_TYPES.register("aresarrow",
        ()->EntityType.Builder.of((EntityType.EntityFactory<AresArrow>) AresArrow::new, MobCategory.MISC)
                .sized(0.5F, 0.5F)
                .clientTrackingRange(4)
                .updateInterval(20)
                .build(ARES_ARROW_KEY));

    /*public static final ResourceKey<EntityType<?>> THROWN_CHAKRAM_KEY = ResourceKey.create(Registries.ENTITY_TYPE,
            Identifier.fromNamespaceAndPath(Voidkin.MODID, "chakram"));
    public static final Supplier<EntityType<Thrown_Chakram>> CHAKRAM = ENTITY_TYPES.register("chakram",
            () -> EntityType.Builder.<Thrown_Chakram>of( Thrown_Chakram::new,
                            MobCategory.MISC).sized(0.5F, 0.5F).clientTrackingRange(4)
                    .updateInterval(20).build(THROWN_CHAKRAM_KEY));
*/

    public static final ResourceKey<EntityType<?>> CACTUS_SPINE_KEY = ResourceKey.create(Registries.ENTITY_TYPE,
            Identifier.fromNamespaceAndPath(Voidkin.MODID, "cactus_spine"));
    public static final Supplier<EntityType<Cactus_Spine>> SPINE = ENTITY_TYPES.register("spine",
            ()->EntityType.Builder.of((EntityType.EntityFactory<Cactus_Spine>) Cactus_Spine::new, MobCategory.MISC)
                    .sized(0.5F, 0.5F)
                    .clientTrackingRange(4)
                    .updateInterval(20)
                    .build(CACTUS_SPINE_KEY));

    public static final ResourceKey<EntityType<?>> ANTI_SPINE_KEY = ResourceKey.create(Registries.ENTITY_TYPE,
            Identifier.fromNamespaceAndPath(Voidkin.MODID, "anti_spine"));
    public static final Supplier<EntityType<Anti_Cactus_Spine>> ANTI_SPINE = ENTITY_TYPES.register("anti_spine",
            ()->EntityType.Builder.of((EntityType.EntityFactory<Anti_Cactus_Spine>) Anti_Cactus_Spine::new, MobCategory.MISC)
                    .sized(0.5F, 0.5F)
                    .clientTrackingRange(4)
                    .updateInterval(20)
                    .build(ANTI_SPINE_KEY));

    public static final ResourceKey<EntityType<?>> BLOOD_SPINE_KEY = ResourceKey.create(Registries.ENTITY_TYPE,
            Identifier.fromNamespaceAndPath(Voidkin.MODID, "blood_spine"));
    public static final Supplier<EntityType<Blood_Spine>> BLOODSPINE = ENTITY_TYPES.register("blood_spine",
            ()->EntityType.Builder.of((EntityType.EntityFactory<Blood_Spine>) Blood_Spine::new, MobCategory.MISC)
                    .sized(0.5F, 0.5F)
                    .clientTrackingRange(4)
                    .updateInterval(20)
                    .build(BLOOD_SPINE_KEY));
/*
    public static final ResourceKey<EntityType<?>> TOMAHAWK_KEY = ResourceKey.create(Registries.ENTITY_TYPE,
            Identifier.fromNamespaceAndPath(Voidkin.MODID, "tomahawk"));
    public static final Supplier<EntityType<TomahawkProjectileEntity>> TOMAHAWK =
            ENTITY_TYPES.register("tomahawk", () -> EntityType.Builder.<TomahawkProjectileEntity>of(TomahawkProjectileEntity::new, MobCategory.MISC)
                    .sized(0.5f, 1.15f).build(TOMAHAWK_KEY));
*/


    //Cactus Buddy
    public static final ResourceKey<EntityType<?>> CACTUS_BUDDY_KEY = ResourceKey.create(Registries.ENTITY_TYPE,
            Identifier.fromNamespaceAndPath(Voidkin.MODID, "cactus_buddy"));
    public static final Supplier<EntityType<Cactus_Buddy>> CACTUS_BUDDY =
            ENTITY_TYPES.register("cactus_buddy", () -> EntityType.Builder.of(Cactus_Buddy::new, MobCategory.MISC)
                            .sized(0.4f, 0.4f)
                            .build(CACTUS_BUDDY_KEY));

    public static final ResourceKey<EntityType<?>> CELESTIAL_TURTLE_KEY = ResourceKey.create(Registries.ENTITY_TYPE,
            Identifier.fromNamespaceAndPath(Voidkin.MODID, "celestial_turtle"));
    public static final Supplier<EntityType<CelestialTurtle>> CELESTIAL_TURTLE =
        ENTITY_TYPES.register("celestial_turtle", ()-> EntityType.Builder.of(CelestialTurtle::new, MobCategory.MISC)
                .sized(4f, 4f)
                .build(CELESTIAL_TURTLE_KEY));

    public static final ResourceKey<EntityType<?>> SKULL_KEY = ResourceKey.create(Registries.ENTITY_TYPE,
            Identifier.fromNamespaceAndPath(Voidkin.MODID, "skull"));
    public static final Supplier<EntityType<Skull_Entity>> SKULL =
            ENTITY_TYPES.register("skull",
                    () -> EntityType.Builder.of(Skull_Entity::new, MobCategory.MONSTER)
                            .sized(1.0f, 1.0f)
                            .build(SKULL_KEY));
    public static final ResourceKey<EntityType<?>> MINI_SKULL_KEY = ResourceKey.create(Registries.ENTITY_TYPE,
            Identifier.fromNamespaceAndPath(Voidkin.MODID, "mini_skull"));
    public static final Supplier<EntityType<Mini_Skull_Entity>> MINI_SKULL =
            ENTITY_TYPES.register("mini_skull",
                    ()-> EntityType.Builder.of(Mini_Skull_Entity::new, MobCategory.MONSTER)
                            .sized(1.0F,1.0F)
                            .build(MINI_SKULL_KEY)
            );

    /*public static final Supplier<EntityType<CheeseHorse>> CHEESE_HORSE =
            ENTITY_TYPES.register("cheese_horse",
                    ()-> EntityType.Builder.of(CheeseHorse::new, MobCategory.CREATURE)
                            .sized(1.3964844F, 1.6F)
                            .eyeHeight(1.52F)
                            .passengerAttachments(1.44375F)
                            .clientTrackingRange(10)
                            .build(Identifier.fromNamespaceAndPath(Voidkin.MODID, "cheese_horse").toString()));

    public static final Supplier<EntityType<MeatDonkey>> MEAT_DONKEY =
            ENTITY_TYPES.register("meat_donkey",
                    ()-> EntityType.Builder.of(MeatDonkey::new, MobCategory.CREATURE)
                            .sized(1.3964844F, 1.5F)
                            .eyeHeight(1.425F)
                            .passengerAttachments(1.1125F)
                            .clientTrackingRange(10)
                            .build(Identifier.fromNamespaceAndPath(Voidkin.MODID, "meat_donkey").toString()));

    public static final Supplier<EntityType<HoagieMule>> HOAGIE_MULE =
            ENTITY_TYPES.register("hoagie_mule",
                    ()-> EntityType.Builder.of(HoagieMule::new, MobCategory.CREATURE)
                            .sized(1.3964844F, 1.6F)
                            .eyeHeight(1.52F)
                            .passengerAttachments(1.2125F)
                            .clientTrackingRange(8)
                            .build(Identifier.fromNamespaceAndPath(Voidkin.MODID, "hoagie_mule").toString()));*/


    public static final ResourceKey<EntityType<?>> EYEBALL_MONSTER_KEY = ResourceKey.create(Registries.ENTITY_TYPE,
            Identifier.fromNamespaceAndPath(Voidkin.MODID, "eyeball_monster"));
    public static final Supplier<EntityType<Eyeball_Monster>> EYEBALL_MONSTER =
            ENTITY_TYPES.register("eyeball_monster",
                    ()-> EntityType.Builder.of(Eyeball_Monster::new, MobCategory.MONSTER)
                            .sized(1f,1f)
                            .build(EYEBALL_MONSTER_KEY));

    public static final ResourceKey<EntityType<?>> LION_THING_KEY = ResourceKey.create(Registries.ENTITY_TYPE,
            Identifier.fromNamespaceAndPath(Voidkin.MODID, "lion_thing"));
    public static final Supplier<EntityType<Lion_Thing>> LION_THING =
            ENTITY_TYPES.register("lion_thing",
                    ()-> EntityType.Builder.of(Lion_Thing::new,MobCategory.MONSTER)
                            .sized(1f,1f)
                            .build(LION_THING_KEY)
            );

    public static final ResourceKey<EntityType<?>> MANTA_RAY_KEY = ResourceKey.create(Registries.ENTITY_TYPE,
            Identifier.fromNamespaceAndPath(Voidkin.MODID, "manta_ray"));
    public static final Supplier<EntityType<MantaRayEntity>> MANTA_RAY =
            ENTITY_TYPES.register("manta_ray",() ->
                    EntityType.Builder.of(MantaRayEntity::new,MobCategory.WATER_CREATURE)
                            .sized(2f,1f)
                            .build(MANTA_RAY_KEY)
                            );
    public static final ResourceKey<EntityType<?>> OWL_KEY = ResourceKey.create(Registries.ENTITY_TYPE,
            Identifier.fromNamespaceAndPath(Voidkin.MODID, "owl"));
    public static final Supplier<EntityType<OwlEntity>> OWL =
            ENTITY_TYPES.register("owl",() ->
                    EntityType.Builder.of(OwlEntity::new,MobCategory.AMBIENT)
                            .sized(1f,2f)
                            .build(OWL_KEY));

    public static final ResourceKey<EntityType<?>> HORNED_OWL_KEY = ResourceKey.create(Registries.ENTITY_TYPE,
            Identifier.fromNamespaceAndPath(Voidkin.MODID, "horned_owl"));
    public static final Supplier<EntityType<HornedOwlEntity>> HORNED_OWL =
            ENTITY_TYPES.register("horned_owl",() ->
                    EntityType.Builder.of(HornedOwlEntity::new,MobCategory.AMBIENT)
                            .sized(1f,2f)
                            .build(HORNED_OWL_KEY)
                            );

    public static final ResourceKey<EntityType<?>> PENGUIN_KEY = ResourceKey.create(Registries.ENTITY_TYPE,
            Identifier.fromNamespaceAndPath(Voidkin.MODID, "penguin"));
    public static final Supplier<EntityType<PenguinEntity>> PENGUIN =
            ENTITY_TYPES.register("penguin",() ->
                    EntityType.Builder.of(PenguinEntity::new,MobCategory.AMBIENT)
                            .sized(1f,2f)
                            .build(PENGUIN_KEY)
                            );
    public static final ResourceKey<EntityType<?>> WAR_TORTOISE_KEY = ResourceKey.create(Registries.ENTITY_TYPE,
            Identifier.fromNamespaceAndPath(Voidkin.MODID, "war_tortoise"));
    public static final Supplier<EntityType<WarTortoise>> WAR_TORTOISE =
            ENTITY_TYPES.register("war_tortoise", ()->
                    EntityType.Builder.of(WarTortoise::new, MobCategory.MISC)
                            .sized(2f,1.3f)
                            .passengerAttachments(1.33375F)
                            .build(WAR_TORTOISE_KEY));

    public static final ResourceKey<EntityType<?>> WAR_TURTLE_KEY = ResourceKey.create(Registries.ENTITY_TYPE,
            Identifier.fromNamespaceAndPath(Voidkin.MODID, "war_turtle"));
    public static final Supplier<EntityType<WarTurtle>> WAR_TURTLE =
            ENTITY_TYPES.register("war_turtle", ()->
                    EntityType.Builder.of(WarTurtle::new, MobCategory.MISC)
                            .sized(2.5f,1.5f)
                            .passengerAttachments(1.33375F)
                            .build(WAR_TURTLE_KEY)
            );


    public static final ResourceKey<EntityType<?>> DARK_BOAT_KEY = ResourceKey.create(Registries.ENTITY_TYPE,
            Identifier.fromNamespaceAndPath(Voidkin.MODID, "dark_boat"));
    public static final Supplier<EntityType<Boat>> DARK_BOAT =
            ENTITY_TYPES.register("dark_boat", () -> EntityType.Builder.<Boat>of((entityType, level) -> new Boat((EntityType<? extends Boat>) entityType, level, ModItems.DARK_BOAT),
                            MobCategory.MISC).eyeHeight(0.5625F).clientTrackingRange(10).noLootTable()
                    .sized(1.375f, 0.5625f).build(DARK_BOAT_KEY));

    public static final ResourceKey<EntityType<?>> DARK_CHEST_BOAT_KEY = ResourceKey.create(Registries.ENTITY_TYPE,
            Identifier.fromNamespaceAndPath(Voidkin.MODID, "dark_chest_boat"));
    public static final Supplier<EntityType<ChestBoat>> DARK_CHEST_BOAT =
            ENTITY_TYPES.register("dark_chest_boat", () -> EntityType.Builder.<ChestBoat>of((entityType, level) -> new ChestBoat((EntityType<? extends ChestBoat>) entityType, level, ModItems.DARK_CHEST_BOAT),
                            MobCategory.MISC).eyeHeight(0.5625f).clientTrackingRange(10).noLootTable()
                    .sized(1.375f, 0.5625f).build(DARK_CHEST_BOAT_KEY));

public static final ResourceKey<EntityType<?>> BLOOD_BOAT_KEY = ResourceKey.create(Registries.ENTITY_TYPE,
            Identifier.fromNamespaceAndPath(Voidkin.MODID, "blood_boat"));
    public static final Supplier<EntityType<Boat>> BLOOD_BOAT =
            ENTITY_TYPES.register("blood_boat", () -> EntityType.Builder.<Boat>of((entityType, level) -> new Boat((EntityType<? extends Boat>) entityType, level, ModItems.BLOOD_BOAT),
                            MobCategory.MISC).eyeHeight(0.5625F).clientTrackingRange(10).noLootTable()
                    .sized(1.375f, 0.5625f).build(BLOOD_BOAT_KEY));

    public static final ResourceKey<EntityType<?>> BLOOD_CHEST_BOAT_KEY = ResourceKey.create(Registries.ENTITY_TYPE,
            Identifier.fromNamespaceAndPath(Voidkin.MODID, "blood_chest_boat"));
    public static final Supplier<EntityType<ChestBoat>> BLOOD_CHEST_BOAT =
            ENTITY_TYPES.register("blood_chest_boat", () -> EntityType.Builder.<ChestBoat>of((entityType, level) -> new ChestBoat((EntityType<? extends ChestBoat>) entityType, level, ModItems.BLOOD_CHEST_BOAT),
                            MobCategory.MISC).eyeHeight(0.5625f).clientTrackingRange(10).noLootTable()
                    .sized(1.375f, 0.5625f).build(BLOOD_CHEST_BOAT_KEY));

public static final ResourceKey<EntityType<?>> VOID_BOAT_KEY = ResourceKey.create(Registries.ENTITY_TYPE,
            Identifier.fromNamespaceAndPath(Voidkin.MODID, "void_boat"));
    public static final Supplier<EntityType<Boat>> VOID_BOAT =
            ENTITY_TYPES.register("void_boat", () -> EntityType.Builder.<Boat>of((entityType, level) -> new Boat((EntityType<? extends Boat>) entityType, level, ModItems.VOID_BOAT),
                            MobCategory.MISC).eyeHeight(0.5625F).clientTrackingRange(10).noLootTable()
                    .sized(1.375f, 0.5625f).build(VOID_BOAT_KEY));

    public static final ResourceKey<EntityType<?>> VOID_CHEST_BOAT_KEY = ResourceKey.create(Registries.ENTITY_TYPE,
            Identifier.fromNamespaceAndPath(Voidkin.MODID, "void_chest_boat"));
    public static final Supplier<EntityType<ChestBoat>> VOID_CHEST_BOAT =
            ENTITY_TYPES.register("void_chest_boat", () -> EntityType.Builder.<ChestBoat>of((entityType, level) -> new ChestBoat((EntityType<? extends ChestBoat>) entityType, level, ModItems.VOID_CHEST_BOAT),
                            MobCategory.MISC).eyeHeight(0.5625f).clientTrackingRange(10).noLootTable()
                    .sized(1.375f, 0.5625f).build(VOID_CHEST_BOAT_KEY));

public static final ResourceKey<EntityType<?>> VERAWOOD_BOAT_KEY = ResourceKey.create(Registries.ENTITY_TYPE,
            Identifier.fromNamespaceAndPath(Voidkin.MODID, "verawood_boat"));
    public static final Supplier<EntityType<Boat>> VERAWOOD_BOAT =
            ENTITY_TYPES.register("verawood_boat", () -> EntityType.Builder.<Boat>of((entityType, level) -> new Boat((EntityType<? extends Boat>) entityType, level, ModItems.VERAWOOD_BOAT),
                            MobCategory.MISC).eyeHeight(0.5625F).clientTrackingRange(10).noLootTable()
                    .sized(1.375f, 0.5625f).build(VERAWOOD_BOAT_KEY));

    public static final ResourceKey<EntityType<?>> VERAWOOD_CHEST_BOAT_KEY = ResourceKey.create(Registries.ENTITY_TYPE,
            Identifier.fromNamespaceAndPath(Voidkin.MODID, "verawood_chest_boat"));
    public static final Supplier<EntityType<ChestBoat>> VERAWOOD_CHEST_BOAT =
            ENTITY_TYPES.register("verawood_chest_boat", () -> EntityType.Builder.<ChestBoat>of((entityType, level) -> new ChestBoat((EntityType<? extends ChestBoat>) entityType, level, ModItems.VERAWOOD_CHEST_BOAT),
                            MobCategory.MISC).eyeHeight(0.5625f).clientTrackingRange(10).noLootTable()
                    .sized(1.375f, 0.5625f).build(VERAWOOD_CHEST_BOAT_KEY));


    public static void register(IEventBus eventbus) {
        ENTITY_TYPES.register(eventbus);}
}

