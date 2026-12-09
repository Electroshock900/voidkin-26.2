package net.voidkin.voidkin.entity.client.renderstate;

import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.world.entity.AnimationState;
import net.voidkin.voidkin.entity.variants.HornedOwlVariant;

public class HornedOwlRenderState extends LivingEntityRenderState {
    public final AnimationState idleAnimationState = new AnimationState();
    public HornedOwlVariant variant;

}
