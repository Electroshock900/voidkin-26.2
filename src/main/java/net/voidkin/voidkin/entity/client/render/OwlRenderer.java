package net.voidkin.voidkin.entity.client.render;

import net.voidkin.voidkin.Voidkin;
import net.voidkin.voidkin.entity.client.renderstate.OwlRenderState;
import net.voidkin.voidkin.entity.custom.OwlEntity;
import net.voidkin.voidkin.entity.client.model.Owl_Model;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.Identifier;

public class OwlRenderer extends MobRenderer<OwlEntity, OwlRenderState, Owl_Model> {
    public OwlRenderer(EntityRendererProvider.Context context) {
        super(context, new Owl_Model(context.bakeLayer(Owl_Model.LAYER_LOCATION)),0.4F);
    }

    @Override
    public OwlRenderState createRenderState() {
        return new OwlRenderState();
    }

    @Override
    public Identifier getTextureLocation(OwlRenderState p_114482_) {
        return Identifier.fromNamespaceAndPath(Voidkin.MODID,"textures/entity/custom/owl.png");
    }

    @Override
    public void extractRenderState(OwlEntity entity, OwlRenderState state, float partialTicks) {
        super.extractRenderState(entity, state, partialTicks);

        state.idleAnimationState.copyFrom(entity.idleAnimationState);
    }
}
