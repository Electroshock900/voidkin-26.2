package net.voidkin.voidkin;

import net.minecraft.client.Minecraft;
import net.minecraft.client.model.object.boat.BoatModel;
import net.minecraft.client.renderer.block.FluidModel;
import net.minecraft.client.renderer.blockentity.HangingSignRenderer;
import net.minecraft.client.renderer.blockentity.StandingSignRenderer;
import net.minecraft.client.renderer.entity.BoatRenderer;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraft.client.resources.model.sprite.Material;
import net.minecraft.resources.Identifier;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.*;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;
import net.voidkin.voidkin.block.ModBlockEntities;
import net.voidkin.voidkin.block.entity.renderer.PedestalBlockEntityRenderer;
import net.voidkin.voidkin.datagen.ModDataComponents;
import net.voidkin.voidkin.entity.ModEntities;
import net.voidkin.voidkin.entity.ModModelLayers;
import net.voidkin.voidkin.entity.client.model.*;
import net.voidkin.voidkin.entity.client.render.*;
import net.voidkin.voidkin.fluid.ModFluids;
import net.voidkin.voidkin.item.ModItems;
import net.voidkin.voidkin.item.component.ItemBoundContainer;
import net.voidkin.voidkin.item.component.QuiverContent;
import net.voidkin.voidkin.item.custom.QuiverItem;
import net.voidkin.voidkin.menu.ModMenuTypes;
import net.voidkin.voidkin.menu.screens.CrystallizerScreen;

import net.voidkin.voidkin.menu.screens.PedestalScreen;
import net.voidkin.voidkin.menu.screens.entity.WarTortoiseScreen;
import net.voidkin.voidkin.menu.screens.entity.WarTurtleScreen;
import net.voidkin.voidkin.particles.*;
import net.voidkin.voidkin.util.KeyBindings;

// This class will not load on dedicated servers. Accessing client side code from here is safe.
@Mod(value = Voidkin.MODID, dist = Dist.CLIENT)
// You can use EventBusSubscriber to automatically register all static methods in the class annotated with @SubscribeEvent
@EventBusSubscriber(modid = Voidkin.MODID, value = Dist.CLIENT)
public class VoidkinClient {
    public VoidkinClient(ModContainer container) {
        // Allows NeoForge to create a config screen for this mod's configs.
        // The config screen is accessed by going to the Mods screen > clicking on your mod > clicking on config.
        // Do not forget to add translations for your config options to the en_us.json file.
        container.registerExtensionPoint(IConfigScreenFactory.class, ConfigurationScreen::new);
    }

    @SubscribeEvent
    static void onClientSetup(FMLClientSetupEvent event) {
        // Some client setup code
        Voidkin.LOGGER.info("HELLO FROM CLIENT SETUP");
        Voidkin.LOGGER.info("MINECRAFT NAME >> {}", Minecraft.getInstance().getUser().getName());
        EntityRenderers.register(ModEntities.SPINE.get(), Spine_Renderer::new);
        EntityRenderers.register(ModEntities.ANTI_SPINE.get(), Anti_Spine_Renderer::new);
        EntityRenderers.register(ModEntities.BLOODSPINE.get(), Blood_Spine_Renderer::new);
        EntityRenderers.register(ModEntities.ARESARROW.get(), Ares_Arrow_Renderer::new);

        EntityRenderers.register(ModEntities.CACTUS_BUDDY.get(), Cactus_Buddy_Renderer::new);

        EntityRenderers.register(ModEntities.CELESTIAL_TURTLE.get(), CelestialTurtleRenderer::new);


        EntityRenderers.register(ModEntities.EYEBALL_MONSTER.get(), Eyeball_Monster_Renderer::new);
        EntityRenderers.register(ModEntities.SKULL.get(), Skull_Renderer::new);
        EntityRenderers.register(ModEntities.MINI_SKULL.get(), Mini_Skull_Renderer::new);
        EntityRenderers.register(ModEntities.LION_THING.get(), Lion_Thing_Renderer::new);

        EntityRenderers.register(ModEntities.MANTA_RAY.get(), Manta_Ray_Renderer::new);
        EntityRenderers.register(ModEntities.OWL.get(), OwlRenderer::new);
        EntityRenderers.register(ModEntities.HORNED_OWL.get(), Horned_Owl_Renderer::new);
        EntityRenderers.register(ModEntities.PENGUIN.get(), PenguinRenderer::new);

        EntityRenderers.register(ModEntities.WAR_TURTLE.get(), WarTurtleRenderer::new);
        EntityRenderers.register(ModEntities.WAR_TORTOISE.get(), War_Tortoise_Renderer::new);
        //EntityRenderers.register(ModEntities.WAR_TORTOISE_HYBRID.get(), War_Tortoise_Hybrid_Renderer::new);

        EntityRenderers.register(ModEntities.DARK_BOAT.get(), pContext -> new BoatRenderer(pContext, ModModelLayers.DARK_BOAT_LAYER));
        EntityRenderers.register(ModEntities.DARK_CHEST_BOAT.get(), pContext -> new BoatRenderer(pContext,ModModelLayers.DARK_CHEST_BOAT_LAYER));

        EntityRenderers.register(ModEntities.BLOOD_BOAT.get(), pContext -> new BoatRenderer(pContext, ModModelLayers.BLOOD_BOAT_LAYER));
        EntityRenderers.register(ModEntities.BLOOD_CHEST_BOAT.get(), pContext -> new BoatRenderer(pContext,ModModelLayers.BLOOD_CHEST_BOAT_LAYER));

        EntityRenderers.register(ModEntities.VOID_BOAT.get(), pContext -> new BoatRenderer(pContext, ModModelLayers.VOID_BOAT_LAYER));
        EntityRenderers.register(ModEntities.VOID_CHEST_BOAT.get(), pContext -> new BoatRenderer(pContext,ModModelLayers.VOID_CHEST_BOAT_LAYER));

        EntityRenderers.register(ModEntities.VERAWOOD_BOAT.get(), pContext -> new BoatRenderer(pContext, ModModelLayers.VERAWOOD_BOAT_LAYER));
        EntityRenderers.register(ModEntities.VERAWOOD_CHEST_BOAT.get(), pContext -> new BoatRenderer(pContext,ModModelLayers.VERAWOOD_CHEST_BOAT_LAYER));

    }

    @SubscribeEvent
    public static void registerLayer(EntityRenderersEvent.RegisterLayerDefinitions event){
        event.registerLayerDefinition(Cactus_Buddy_Model.LAYER_LOCATION, Cactus_Buddy_Model::createBodyLayer);
        event.registerLayerDefinition(ModModelLayers.CELESTIAL_TURTLE_LAYER, CelestialTurtleModel::createBodyLayer);
        event.registerLayerDefinition(ModModelLayers.SKULL_LAYER, Skull_Entity_Model::createBodyLayer);
        event.registerLayerDefinition(ModModelLayers.LION_THING_LAYER, Lion_Thing_Model::createBodyLayer);
        event.registerLayerDefinition(ModModelLayers.MINI_SKULL_LAYER, Mini_Skull_Entity_Model::createBodyLayer);
        event.registerLayerDefinition(ModModelLayers.EYEBALL_LAYER, Eyeball_Monster_Model::createBodyLayer);
        //event.registerLayerDefinition(Thrown_Chakram_Model.LAYER_LOCATION, Thrown_Chakram_Model::createBodyLayer);
        event.registerLayerDefinition(Manta_Ray_Model.LAYER_LOCATION, Manta_Ray_Model::createBodyLayer);
        event.registerLayerDefinition(Owl_Model.LAYER_LOCATION, Owl_Model::createBodyLayer);
        event.registerLayerDefinition(HornedOwlModel.LAYER_LOCATION, HornedOwlModel::createBodyLayer);
        event.registerLayerDefinition(Penguin_Model.LAYER_LOCATION, Penguin_Model::createBodyLayer);

        event.registerLayerDefinition(ModModelLayers.WAR_TURTLE_LAYER, WarTurtleModel::createBodyLayer);
        event.registerLayerDefinition(ModModelLayers.WAR_TURTLE_ARMOR, WarTurtleModel::createBodyLayer);
        event.registerLayerDefinition(War_Tortoise_Model.LAYER_LOCATION, War_Tortoise_Model::createBodyLayer);
        //event.registerLayerDefinition(War_Tortoise_Hybrid_Model.LAYER_LOCATION, War_Tortoise_Hybrid_Model::createBodyLayer);

        event.registerLayerDefinition(ModModelLayers.DARK_BOAT_LAYER, BoatModel::createBoatModel);
        event.registerLayerDefinition(ModModelLayers.DARK_CHEST_BOAT_LAYER, BoatModel::createChestBoatModel);
        event.registerLayerDefinition(ModModelLayers.BLOOD_BOAT_LAYER, BoatModel::createBoatModel);
        event.registerLayerDefinition(ModModelLayers.BLOOD_CHEST_BOAT_LAYER, BoatModel::createChestBoatModel);
        event.registerLayerDefinition(ModModelLayers.VOID_BOAT_LAYER, BoatModel::createBoatModel);
        event.registerLayerDefinition(ModModelLayers.VOID_CHEST_BOAT_LAYER, BoatModel::createChestBoatModel);
        event.registerLayerDefinition(ModModelLayers.VERAWOOD_BOAT_LAYER, BoatModel::createBoatModel);
        event.registerLayerDefinition(ModModelLayers.VERAWOOD_CHEST_BOAT_LAYER, BoatModel::createChestBoatModel);
    }



    @SubscribeEvent
    public static void registerParticleFactories(RegisterParticleProvidersEvent event) {
        event.registerSpriteSet(ModParticles.CANDY_CANE_FLAME_PARTICLES.get(), CandyCaneFlameParticles.Provider::new);
        event.registerSpriteSet(ModParticles.DEATH_SKULLS.get(), DeathSkullParticles.Provider::new);
        event.registerSpriteSet(ModParticles.VOID_FLAME.get(), VoidFlameParticles.Provider::new);
        event.registerSpriteSet(ModParticles.SMALL_VOID_FLAME.get(), VoidFlameParticles.SmallFlameProvider::new);
        event.registerSpriteSet(ModParticles.SOUL_FLAME.get(), SoulFlameParticles.Provider::new);
        event.registerSpriteSet(ModParticles.ANTI_VOID.get(), Anti_Void_Particles.Provider::new);
        event.registerSpriteSet(ModParticles.SMALL_ANTI_VOID.get(), Anti_Void_Particles.SmallFlameProvider::new);

        event.registerSpriteSet(ModParticles.DRIP.get(), ModDripParticle.Provider::new);
        event.registerSpriteSet(ModParticles.DRIP_FALL.get(), ModDripParticle.Provider::new);
        event.registerSpriteSet(ModParticles.DRIP_LAND.get(), ModDripParticle.Provider::new);
/*
        event.registerSprite(ModParticles.DRIPPING_BLOOD.get(), ModDripParticle::createBloodDripHangParticle);
        event.registerSprite(ModParticles.FALLING_BLOOD.get(), ModDripParticle::createBloodDripFallParticle);
        event.registerSprite(ModParticles.LANDING_BLOOD.get(), ModDripParticle::createBloodDripLandParticle);

        event.registerSprite(ModParticles.DRIPPING_DEITY_BLOOD.get(), ModDripParticle::createDeityBloodDripHangParticle);
        event.registerSprite(ModParticles.FALLING_DEITY_BLOOD.get(), ModDripParticle::createDeityBloodDripFallParticle);
        event.registerSprite(ModParticles.LANDING_DEITY_BLOOD.get(), ModDripParticle::createDeityBloodDripLandParticle);
*/
    }

    @SubscribeEvent
    public static void registerBER(EntityRenderersEvent.RegisterRenderers event) {
        //event.registerBlockEntityRenderer(ModBlockEntities.POLISHER_BLOCK_ENTITY.get(), PolisherBlockEntityRenderer::new);
        //event.registerBlockEntityRenderer(ModBlockEntities.SPECIAL_FURNACE_BLOCK_ENTITY.get(), SpecialFurnaceBlockEntityRenderer::new);
        //event.registerBlockEntityRenderer(ModBlockEntities.CRYSTALLIZER.get(), CrystallizerB);
        //event.registerBlockEntityRenderer(ModBlockEntities.DOM_BE.get(), DomBER::new);
        event.registerBlockEntityRenderer(ModBlockEntities.VOID_ALTAR_BE.get(), PedestalBlockEntityRenderer::new);
        //event.registerBlockEntityRenderer(ModBlockEntities.PEDESTAL_2.get(), Pedestal2BlockEntityRenderer::new);

        //event.registerBlockEntityRenderer(ModBlockEntities.ABE.get(), AltarBER::new);

        event.registerBlockEntityRenderer(ModBlockEntities.MOD_SIGN.get(), StandingSignRenderer::new);
        event.registerBlockEntityRenderer(ModBlockEntities.MOD_HANGING_SIGN.get(), HangingSignRenderer::new);
    }

    @SubscribeEvent
    public static void registerScreens(RegisterMenuScreensEvent event){
        event.register(ModMenuTypes.VOID_ALTAR_MENU.get(), PedestalScreen::new);


        //event.register(ModMenuTypes.POLISHING_MENU.get(), PolisherScreen::new);
        event.register(ModMenuTypes.CRYSTALLIZER_MENU.get(), CrystallizerScreen::new);
        event.register(ModMenuTypes.WAR_TURTLE_MENU.get(), WarTurtleScreen::new);
        event.register(ModMenuTypes.WAR_TORTOISE_MENU.get(), WarTortoiseScreen::new);

        //event.register(ModMenuTypes.VOID_ALTAR_MENU.get(), VoidAltarScreen::new);
        //event.register(ModMenuTypes.VOID_PEDESTAL_MENU.get(), VoidPedestalScreen::new);
    }

    @SubscribeEvent
    public static void onComputeFovModifierEvent(ComputeFovModifierEvent event) {
        if(event.getPlayer().isUsingItem() && event.getPlayer().getUseItem().getItem() == ModItems.ARESBOW.get()) {
            float fovModifier = 1f;
            int ticksUsingItem = event.getPlayer().getTicksUsingItem();
            float deltaTicks = (float)ticksUsingItem / 20f;
            if(deltaTicks > 1f) {
                deltaTicks = 1f;
            } else {
                deltaTicks *= deltaTicks;
            }
            fovModifier *= 1f - deltaTicks * 0.15f;
            event.setNewFovModifier(fovModifier);
        }
    }

    @SubscribeEvent
    public static void onKeyInput(InputEvent.Key event) {
        if (KeyBindings.QUIVER_KEY.consumeClick()) {
            Minecraft.getInstance().player.openMenu(new ItemBoundContainer<>(QuiverItem.containerSize,
                    ModItems.QUIVER.toStack(), ModDataComponents.QUIVER_CONTENT, QuiverContent::new));
            //Minecraft.getInstance().player.openItemGui(new ItemStack(ModItems.QUIVER.get()), InteractionHand.OFF_HAND);
        }
    }

    @SubscribeEvent
    public static void registerKeymapping(RegisterKeyMappingsEvent event){
        event.register(KeyBindings.PRESS_QUIVER_KEY.get());
    }

    @SubscribeEvent
    public static void onClientTick(ClientTickEvent.Post event){
        while(KeyBindings.PRESS_QUIVER_KEY.get().consumeClick()){
            //IN HERE: WE ARE ON CLIENT!

        }
    }

    @SubscribeEvent
    public static void registerFluidModelsEvent(RegisterFluidModelsEvent event) {
        FluidModel.Unbaked customWaterModel = new FluidModel.Unbaked(
                new Material(Identifier.withDefaultNamespace("block/water_still")),
                new Material(Identifier.withDefaultNamespace("block/water_flow")),
                new Material(Identifier.withDefaultNamespace("block/water_overlay")),
                state -> 0xA1eb1734);

        event.register(customWaterModel, ModFluids.SOURCE_ENDER_BLOOD.get());
        event.register(customWaterModel, ModFluids.FLOWING_ENDER_BLOOD.get());
        event.register(customWaterModel, ModFluids.SOURCE_BLOOD.get());
        event.register(customWaterModel, ModFluids.FLOWING_BLOOD.get());
        event.register(customWaterModel, ModFluids.SOURCE_DEITY_BLOOD.get());
        event.register(customWaterModel, ModFluids.FLOWING_DEITY_BLOOD.get());
        event.register(customWaterModel, ModFluids.SOURCE_VOID_LAVA.get());
        event.register(customWaterModel, ModFluids.FLOWING_VOID_LAVA.get());
        event.register(customWaterModel, ModFluids.SOURCE_DARK_ESSENCE.get());
        event.register(customWaterModel, ModFluids.FLOWING_DARK_ESSENCE.get());
        event.register(customWaterModel, ModFluids.SOURCE_SHIMMER.get());
        event.register(customWaterModel, ModFluids.FLOWING_SHIMMER.get());
        event.register(customWaterModel, ModFluids.SOURCE_SOAP_WATER.get());
        event.register(customWaterModel, ModFluids.FLOWING_SOAP_WATER.get());

    }
}
