package net.voidkin.voidkin.event;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.PotionBrewing;
import net.minecraft.world.item.alchemy.Potions;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.brewing.RegisterBrewingRecipesEvent;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;
import net.voidkin.voidkin.Voidkin;
import net.voidkin.voidkin.entity.custom.*;
import net.voidkin.voidkin.entity.ModEntities;
import net.voidkin.voidkin.item.ModItems;
import net.voidkin.voidkin.item.custom.BigHoeItem;
import net.voidkin.voidkin.item.custom.BigShovelItem;
import net.voidkin.voidkin.item.custom.HammerItem;
import net.voidkin.voidkin.util.ModPotions;

import java.util.HashSet;
import java.util.Set;

@EventBusSubscriber(modid= Voidkin.MODID)
public class  ModEventBusEvents {
    @SubscribeEvent
    public static void registerAttributes(EntityAttributeCreationEvent event){
        event.put(ModEntities.CACTUS_BUDDY.get(), Cactus_Buddy.setAttributes());
        event.put(ModEntities.CELESTIAL_TURTLE.get(), CelestialTurtle.setAttributes());
        event.put(ModEntities.EYEBALL_MONSTER.get(), Eyeball_Monster.setAttributes());
        event.put(ModEntities.LION_THING.get(), Lion_Thing.setAttributes());
        event.put(ModEntities.SKULL.get(), Skull_Entity.setAttributes());
        event.put(ModEntities.MINI_SKULL.get(), Mini_Skull_Entity.setAttributes());
        event.put(ModEntities.MANTA_RAY.get(), MantaRayEntity.setAttributes());
        event.put(ModEntities.HORNED_OWL.get(), HornedOwlEntity.setAttributes());
        event.put(ModEntities.OWL.get(), OwlEntity.setAttributes());
        event.put(ModEntities.PENGUIN.get(), PenguinEntity.setAttributes());
        event.put(ModEntities.WAR_TURTLE.get(), WarTurtle.createAttributes().build());
        event.put(ModEntities.WAR_TORTOISE.get(), WarTortoise.setAttributes());
        //event.put(ModEntities.WAR_TORTOISE_HYBRID.get(), WarTortoiseHybrid.setAttributes());
    }



    @SubscribeEvent
    public static void onBrewingRecipeRegister(RegisterBrewingRecipesEvent event){
        PotionBrewing.Builder builder = event.getBuilder();
        builder.addMix(Potions.WATER, ModItems.DARK_SHARD.get(), ModPotions.SPIDER_POTION);
        builder.addMix(Potions.NIGHT_VISION, Items.FERMENTED_SPIDER_EYE, ModPotions.HEADLESS_POTION);
        builder.addMix(ModPotions.HEADLESS_POTION, Items.FERMENTED_SPIDER_EYE, ModPotions.HEADLESS_POTION2);
        builder.addMix(Potions.AWKWARD, Blocks.DIRT.asItem(), ModPotions.STINKY_POTION);
    }

    private static final Set<BlockPos> HARVESTED_BLOCKS = new HashSet<>();

    // Done with the help of https://github.com/CoFH/CoFHCore/blob/1.19.x/src/main/java/cofh/core/event/AreaEffectEvents.java
    // Don't be a jerk License
    /*@SubscribeEvent
    public static void onHammerUsage(BlockEvent event) {
        Player player = event.getLevel().players().getFirst();
        ItemStack mainHandItem = player.getMainHandItem();

        if(mainHandItem.getItem() instanceof HammerItem hammer && player instanceof ServerPlayer serverPlayer) {
            BlockPos initialBlockPos = event.getPos();
            if(HARVESTED_BLOCKS.contains(initialBlockPos)) {
                return;
            }

            for(BlockPos pos : HammerItem.getBlocksToBeDestroyed(HammerItem.range, initialBlockPos, serverPlayer)) {
                if(pos == initialBlockPos || !hammer.isCorrectToolForDrops(mainHandItem, event.getLevel().getBlockState(pos))) {
                    continue;
                }

                HARVESTED_BLOCKS.add(pos);
                serverPlayer.gameMode.destroyBlock(pos);
                HARVESTED_BLOCKS.remove(pos);
            }
        }
    }
    @SubscribeEvent
    public static void onShovelUsage(BlockEvent event) {
        Player player = event.getLevel().players().getFirst();
        ItemStack mainHandItem = player.getMainHandItem();

        if(mainHandItem.getItem() instanceof BigShovelItem shovel && player instanceof ServerPlayer serverPlayer) {
            BlockPos initialBlockPos = event.getPos();
            if(HARVESTED_BLOCKS.contains(initialBlockPos)) {
                return;
            }

            for(BlockPos pos : BigShovelItem.getBlocksToBeDestroyed(BigShovelItem.range, initialBlockPos, serverPlayer)) {
                if(pos == initialBlockPos || !shovel.isCorrectToolForDrops(mainHandItem, event.getLevel().getBlockState(pos))) {
                    continue;
                }

                HARVESTED_BLOCKS.add(pos);
                serverPlayer.gameMode.destroyBlock(pos);
                HARVESTED_BLOCKS.remove(pos);
            }
        }
    }
    @SubscribeEvent
    public static void onHoeUsage(BlockEvent event) {
        Player player = event.getLevel().players().getFirst();
        ItemStack mainHandItem = player.getMainHandItem();

        if(mainHandItem.getItem() instanceof BigHoeItem shovel && player instanceof ServerPlayer serverPlayer) {
            BlockPos initialBlockPos = event.getPos();
            if(HARVESTED_BLOCKS.contains(initialBlockPos)) {
                return;
            }

            for(BlockPos pos : BigHoeItem.getBlocksToBeDestroyed(BigHoeItem.range, initialBlockPos, serverPlayer)) {
                if(pos == initialBlockPos || !shovel.isCorrectToolForDrops(mainHandItem, event.getLevel().getBlockState(pos))) {
                    continue;
                }

                HARVESTED_BLOCKS.add(pos);
                serverPlayer.gameMode.destroyBlock(pos);
                HARVESTED_BLOCKS.remove(pos);
            }
        }
    }*/


}
