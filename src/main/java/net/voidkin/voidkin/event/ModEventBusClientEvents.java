package net.voidkin.voidkin.event;

import net.minecraft.client.Minecraft;
import net.minecraft.client.model.object.boat.BoatModel;
import net.minecraft.client.renderer.blockentity.HangingSignRenderer;
import net.minecraft.client.renderer.blockentity.StandingSignRenderer;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.*;
import net.voidkin.voidkin.Voidkin;
import net.voidkin.voidkin.block.entity.renderer.*;
import net.voidkin.voidkin.datagen.ModDataComponents;
import net.voidkin.voidkin.entity.ModModelLayers;
import net.voidkin.voidkin.entity.client.model.*;
import net.voidkin.voidkin.item.ModItems;
import net.voidkin.voidkin.item.component.ItemBoundContainer;
import net.voidkin.voidkin.item.component.QuiverContent;
import net.voidkin.voidkin.item.custom.QuiverItem;
import net.voidkin.voidkin.particles.*;
import net.voidkin.voidkin.block.ModBlockEntities;
import net.voidkin.voidkin.particles.ModParticles;
import net.voidkin.voidkin.util.KeyBindings;


@EventBusSubscriber(modid= Voidkin.MODID, value = Dist.CLIENT)
public class ModEventBusClientEvents {


}
