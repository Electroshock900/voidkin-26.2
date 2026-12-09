package net.voidkin.voidkin.datagen;

import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.Identifier;
import net.minecraft.world.damagesource.DamageEffects;
import net.minecraft.world.damagesource.DamageScaling;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import net.voidkin.voidkin.Voidkin;
import net.voidkin.voidkin.util.EntityExcludedDamageSource;

import javax.annotation.Nullable;

public class ModDamageTypes {

    /*
      Store the RegistryKey of our DamageType into a new constant called CUSTOM_DAMAGE_TYPE
      The Identifier in use here points to our JSON file we created earlier.
     */

    public static final ResourceKey<DamageType> LIFE_STEALS = ResourceKey.create(Registries.DAMAGE_TYPE, Identifier.fromNamespaceAndPath(Voidkin.MODID, "life_steal"));
    public static final ResourceKey<DamageType> CHAKRAMS = ResourceKey.create(Registries.DAMAGE_TYPE, Identifier.fromNamespaceAndPath(Voidkin.MODID, "chakrams"));
    public static final ResourceKey<DamageType> STINKY = ResourceKey.create(Registries.DAMAGE_TYPE, Identifier.fromNamespaceAndPath(Voidkin.MODID, "stinky"));


    private static ResourceKey<DamageType> register(String name) {
        return ResourceKey.create(Registries.DAMAGE_TYPE, Identifier.fromNamespaceAndPath(Voidkin.MODID, name));
    }

    public static DamageSource create(Level level, ResourceKey<DamageType> type){
        return new DamageSource(level.registryAccess().lookupOrThrow(Registries.DAMAGE_TYPE).getOrThrow(type));
    }

    public static DamageSource getDamageSource(Level level, ResourceKey<DamageType> type, EntityType<?>... toIgnore) {
        return getEntityDamageSource(level, type, null, toIgnore);
    }

    public static DamageSource getEntityDamageSource(Level level, ResourceKey<DamageType> type, @Nullable Entity attacker, EntityType<?>... toIgnore) {
        return getIndirectEntityDamageSource(level, type, attacker, attacker, toIgnore);
    }

    public static DamageSource getIndirectEntityDamageSource(Level level, ResourceKey<DamageType> type, @Nullable Entity attacker, @Nullable Entity indirectAttacker, EntityType<?>... toIgnore) {
        return toIgnore.length > 0 ? new EntityExcludedDamageSource(level.registryAccess().lookupOrThrow(Registries.DAMAGE_TYPE).getOrThrow(type), toIgnore) : new DamageSource(level.registryAccess().lookupOrThrow(Registries.DAMAGE_TYPE).getOrThrow(type), attacker, indirectAttacker);
    }
    public static void bootstrap(BootstrapContext<DamageType> pContext) {
        pContext.register(LIFE_STEALS, new DamageType("voidkin.life_steal.message", DamageScaling.ALWAYS, 2.0F, DamageEffects.HURT));
        pContext.register(CHAKRAMS, new DamageType("voidkin.chakrams", DamageScaling.ALWAYS, 13F, DamageEffects.BURNING));
        pContext.register(STINKY, new DamageType("stinky", DamageScaling.ALWAYS, 0.25f, DamageEffects.HURT));
    }

}

/*
    public static DamageSource of(Level world, ResourceKey<DamageType> key) {
        return new DamageSource(world.getRegistryManager().get(Registries.DAMAGE_TYPE).entryOf(key));
    }
*/

