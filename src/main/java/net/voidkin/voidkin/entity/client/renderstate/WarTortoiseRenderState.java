package net.voidkin.voidkin.entity.client.renderstate;

import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.world.entity.AnimationState;
import net.voidkin.voidkin.entity.custom.WarTortoise;
import net.voidkin.voidkin.entity.variants.WarTortoiseVariant;

public class WarTortoiseRenderState extends LivingEntityRenderState {
    public final AnimationState idleAnimationState = new AnimationState();
    public final AnimationState hiddenAnimationState = new AnimationState();
    public final AnimationState walkAnimationState = new AnimationState();
    public final AnimationState retreatAnimationState = new AnimationState();
    public final AnimationState laydownAnimationState = new AnimationState();
    public WarTortoiseVariant variant;
}
