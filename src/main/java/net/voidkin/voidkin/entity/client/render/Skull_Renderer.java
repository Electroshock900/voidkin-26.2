package net.voidkin.voidkin.entity.client.render;

import net.voidkin.voidkin.Voidkin;
import net.voidkin.voidkin.entity.ModModelLayers;
import net.voidkin.voidkin.entity.client.renderstate.SkullRenderState;
import net.voidkin.voidkin.entity.custom.Skull_Entity;
import net.voidkin.voidkin.entity.client.model.Skull_Entity_Model;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.Identifier;

public class Skull_Renderer extends MobRenderer<Skull_Entity, SkullRenderState, Skull_Entity_Model> {
    public Skull_Renderer(EntityRendererProvider.Context context){
        super(context, new Skull_Entity_Model(context.bakeLayer(ModModelLayers.SKULL_LAYER)),0.4F);
    }

    @Override
    public SkullRenderState createRenderState() {
        return new SkullRenderState();
    }


    @Override
    public Identifier getTextureLocation(SkullRenderState cb) {
        return Identifier.fromNamespaceAndPath(Voidkin.MODID,"textures/entity/custom/skull.png");
    }

    @Override
    public void extractRenderState(Skull_Entity entity, SkullRenderState state, float partialTicks) {
        super.extractRenderState(entity, state, partialTicks);

        state.idleAnimationState.copyFrom(entity.idleAnimationState);
    }
}
