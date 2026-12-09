package net.voidkin.voidkin.entity.client.render;

import net.voidkin.voidkin.Voidkin;
import net.voidkin.voidkin.entity.ModModelLayers;
import net.voidkin.voidkin.entity.client.renderstate.SkullRenderState;
import net.voidkin.voidkin.entity.custom.Mini_Skull_Entity;
import net.voidkin.voidkin.entity.client.model.Mini_Skull_Entity_Model;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.Identifier;

public class Mini_Skull_Renderer extends MobRenderer<Mini_Skull_Entity, SkullRenderState, Mini_Skull_Entity_Model> {
    public Mini_Skull_Renderer(EntityRendererProvider.Context context){
        super(context, new Mini_Skull_Entity_Model(context.bakeLayer(ModModelLayers.SKULL_LAYER)),0.4F);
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
    public void extractRenderState(Mini_Skull_Entity entity, SkullRenderState state, float partialTicks) {
        super.extractRenderState(entity, state, partialTicks);

        state.idleAnimationState.copyFrom(entity.idleAnimationState);
    }
}
