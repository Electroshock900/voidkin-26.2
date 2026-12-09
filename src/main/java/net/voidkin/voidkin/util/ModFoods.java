package net.voidkin.voidkin.util;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.component.Consumable;
import net.minecraft.world.item.component.Consumables;
import net.minecraft.world.item.consume_effects.ApplyStatusEffectsConsumeEffect;

public class ModFoods {
    public static final FoodProperties DARK_STAR_FRUIT = new FoodProperties.Builder().nutrition(7).saturationModifier(2.0f).build();
    public static final FoodProperties STRAWBERRY = new FoodProperties.Builder().nutrition(3).saturationModifier(0.25f).build();

    public static final Consumable DARK_STAR_FRUIT_CONSUMABLE = Consumables.defaultFood()
            .consumeSeconds(2.1f).onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.BLINDNESS, 400), 0.10f)).build();

    public static final Consumable STRAWBERRY_CONSUMABLE = Consumables.defaultFood()
            .consumeSeconds(0.25f).build();
}
