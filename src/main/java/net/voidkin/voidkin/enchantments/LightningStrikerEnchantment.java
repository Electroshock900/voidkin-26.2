package net.voidkin.voidkin.enchantments;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.*;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.enchantment.EnchantedItemInUse;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.effects.EnchantmentEntityEffect;
import net.minecraft.world.phys.Vec3;

public record LightningStrikerEnchantment() implements EnchantmentEntityEffect {
    public static final MapCodec<LightningStrikerEnchantment> CODEC = MapCodec.unit(LightningStrikerEnchantment::new);

    @Override
    public void apply(ServerLevel pLevel, int pEnchantmentLevel, EnchantedItemInUse pItem, Entity pEntity, Vec3 pOrigin) {
        BlockPos position = pEntity.blockPosition();

            if(pEnchantmentLevel == 1) {
                EntityTypes.LIGHTNING_BOLT.spawn(pLevel, pEntity.getOnPos(), EntitySpawnReason.TRIGGERED);
            }

            if(pEnchantmentLevel == 2) {
                EntityTypes.LIGHTNING_BOLT.spawn(pLevel, pEntity.getOnPos(), EntitySpawnReason.TRIGGERED);
                EntityTypes.LIGHTNING_BOLT.spawn(pLevel, pEntity.getOnPos(), EntitySpawnReason.TRIGGERED);
            }
            if(pEnchantmentLevel == 3) {
                EntityTypes.LIGHTNING_BOLT.spawn(pLevel, pEntity.getOnPos(), EntitySpawnReason.TRIGGERED);
                EntityTypes.LIGHTNING_BOLT.spawn(pLevel, pEntity.getOnPos(), EntitySpawnReason.TRIGGERED);
                EntityTypes.LIGHTNING_BOLT.spawn(pLevel, pEntity.getOnPos(), EntitySpawnReason.TRIGGERED);
            }
            if(pEnchantmentLevel == 4) {
                EntityTypes.LIGHTNING_BOLT.spawn(pLevel, pEntity.getOnPos(), EntitySpawnReason.TRIGGERED);
                EntityTypes.LIGHTNING_BOLT.spawn(pLevel, pEntity.getOnPos(), EntitySpawnReason.TRIGGERED);
                EntityTypes.LIGHTNING_BOLT.spawn(pLevel, pEntity.getOnPos(), EntitySpawnReason.TRIGGERED);
                EntityTypes.LIGHTNING_BOLT.spawn(pLevel, pEntity.getOnPos(), EntitySpawnReason.TRIGGERED);
            }
        }


    @Override
    public MapCodec<? extends EnchantmentEntityEffect> codec() {
        return CODEC;
    }
}
