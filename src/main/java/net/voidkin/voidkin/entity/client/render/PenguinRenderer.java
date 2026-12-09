package net.voidkin.voidkin.entity.client.render;

import net.voidkin.voidkin.Voidkin;
import net.voidkin.voidkin.entity.client.renderstate.OwlRenderState;
import net.voidkin.voidkin.entity.client.renderstate.PenguinRenderState;
import net.voidkin.voidkin.entity.custom.OwlEntity;
import net.voidkin.voidkin.entity.custom.PenguinEntity;
import net.voidkin.voidkin.entity.client.model.Penguin_Model;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.Identifier;

public class PenguinRenderer extends MobRenderer<PenguinEntity, PenguinRenderState,Penguin_Model> {
    public PenguinRenderer(EntityRendererProvider.Context context) {
        super(context, new Penguin_Model(context.bakeLayer(Penguin_Model.LAYER_LOCATION)), 0.4F);
    }

    @Override
    public PenguinRenderState createRenderState() {
        return new PenguinRenderState();
    }

    @Override
    public Identifier getTextureLocation(PenguinRenderState p_114482_) {
        return Identifier.fromNamespaceAndPath(Voidkin.MODID, "textures/entity/custom/penguin.png");
    }
    @Override
    public void extractRenderState(PenguinEntity entity, PenguinRenderState state, float partialTicks) {
        super.extractRenderState(entity, state, partialTicks);

        state.idleAnimationState.copyFrom(entity.idleAnimationState);
    }
}

