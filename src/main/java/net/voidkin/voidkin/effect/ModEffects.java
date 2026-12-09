package net.voidkin.voidkin.effect;


import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.voidkin.voidkin.Voidkin;
import net.voidkin.voidkin.particles.ModParticles;


public class ModEffects {
    public static final DeferredRegister<MobEffect> MOB_EFFECTS =
            DeferredRegister.create(BuiltInRegistries.MOB_EFFECT, Voidkin.MODID);

    public static final Holder<MobEffect> SPIDER_EFFECT = MOB_EFFECTS.register("spider",
            () -> new SpiderEffect(MobEffectCategory.BENEFICIAL, 0x36ebab)
                    .addAttributeModifier(Attributes.MOVEMENT_SPEED, Identifier.fromNamespaceAndPath(Voidkin.MODID,"effect.speed"),
                            1.2f, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL));

    public static final Holder<MobEffect> HEADLESS = MOB_EFFECTS.register("headless",
            () -> new HeadlessEffect(MobEffectCategory.HARMFUL, 0xeb36ab)
                    .addAttributeModifier(Attributes.MOVEMENT_SPEED, Identifier.fromNamespaceAndPath(Voidkin.MODID, "effect.speed"), 1.2f, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL)
                    //.addAttributeModifier(Attributes.SWEEPING_DAMAGE_RATIO, Identifier.fromNamespaceAndPath(Voidkin.MODID,"headless_sweep"), 7.2f, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL)
    );

    public static final Holder<MobEffect> STINKY = MOB_EFFECTS.register("stinky",
            () -> new StinkyEffect(MobEffectCategory.NEUTRAL, 0x6bebab, ModParticles.DRIPPING_BLOOD.get()));

    public static void register(IEventBus eventBus){
        MOB_EFFECTS.register(eventBus);
    }
}
