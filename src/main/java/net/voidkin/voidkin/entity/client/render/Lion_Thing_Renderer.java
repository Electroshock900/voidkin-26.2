package net.voidkin.voidkin.entity.client.render;

import net.voidkin.voidkin.Voidkin;
import net.voidkin.voidkin.entity.ModModelLayers;
import net.voidkin.voidkin.entity.client.renderstate.LionThingRenderState;
import net.voidkin.voidkin.entity.custom.Lion_Thing;
import net.voidkin.voidkin.entity.client.model.Lion_Thing_Model;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.Identifier;

public class Lion_Thing_Renderer extends MobRenderer<Lion_Thing, LionThingRenderState, Lion_Thing_Model> {
    public Lion_Thing_Renderer(EntityRendererProvider.Context context){
        super(context, new Lion_Thing_Model(context.bakeLayer(ModModelLayers.LION_THING_LAYER)),2.0F);
    }

    @Override
    public LionThingRenderState createRenderState() {
        return new LionThingRenderState();
    }

    @Override
    public Identifier getTextureLocation(LionThingRenderState cb) {
        return Identifier.fromNamespaceAndPath(Voidkin.MODID,"textures/entity/custom/lion_thing.png");
    }
    @Override
    public void extractRenderState(Lion_Thing entity, LionThingRenderState state, float partialTicks) {
        super.extractRenderState(entity, state, partialTicks);

        state.idleAnimationState.copyFrom(entity.idleAnimationState);
    }


}
