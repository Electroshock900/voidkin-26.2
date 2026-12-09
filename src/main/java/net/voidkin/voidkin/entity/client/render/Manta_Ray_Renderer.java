package net.voidkin.voidkin.entity.client.render;

import net.voidkin.voidkin.Voidkin;
import net.voidkin.voidkin.entity.client.renderstate.CactusBuddyRenderState;
import net.voidkin.voidkin.entity.client.renderstate.MantaRayRenderState;
import net.voidkin.voidkin.entity.custom.Cactus_Buddy;
import net.voidkin.voidkin.entity.custom.MantaRayEntity;
import net.voidkin.voidkin.entity.client.model.Manta_Ray_Model;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.Identifier;

public class Manta_Ray_Renderer extends MobRenderer<MantaRayEntity, MantaRayRenderState, Manta_Ray_Model> {
    public Manta_Ray_Renderer(EntityRendererProvider.Context context){
        super(context, new Manta_Ray_Model(context.bakeLayer(Manta_Ray_Model.LAYER_LOCATION)),0.4F);
    }

    @Override
    public MantaRayRenderState createRenderState() {
        return new MantaRayRenderState();
    }

    @Override
    public Identifier getTextureLocation(MantaRayRenderState cb) {
        return Identifier.fromNamespaceAndPath(Voidkin.MODID,"textures/entity/custom/manta_ray.png");
    }

    @Override
    public void extractRenderState(MantaRayEntity entity, MantaRayRenderState state, float partialTicks) {
        super.extractRenderState(entity, state, partialTicks);

        state.idleAnimationState.copyFrom(entity.idleAnimationState);
    }
}

