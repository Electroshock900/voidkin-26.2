package net.voidkin.voidkin.entity.client.render;


import com.google.common.collect.Maps;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Util;
import net.voidkin.voidkin.Voidkin;
import net.voidkin.voidkin.entity.ModModelLayers;
import net.voidkin.voidkin.entity.client.WarTurtleArmorRenderLayer;
import net.voidkin.voidkin.entity.client.model.WarTurtleModel;
import net.voidkin.voidkin.entity.client.renderstate.WarTurtleRenderState;
import net.voidkin.voidkin.entity.custom.WarTurtle;
import net.voidkin.voidkin.entity.variants.WarTurtleVariant;

import java.util.Map;

public class WarTurtleRenderer extends MobRenderer<WarTurtle, WarTurtleRenderState, WarTurtleModel> {
    public WarTurtleRenderer(EntityRendererProvider.Context context) {
        super(context, new WarTurtleModel(context.bakeLayer(ModModelLayers.WAR_TURTLE_LAYER)), 0.8F);
        this.addLayer(new WarTurtleArmorRenderLayer(this, context.getModelSet()));
    }

    @Override
    public WarTurtleRenderState createRenderState() {
        return new WarTurtleRenderState();
    }

    private static final Map<WarTurtleVariant, Identifier> LOCATION_BY_VARIANT =
                Util.make(Maps.newEnumMap(WarTurtleVariant.class), map -> {
                    map.put(WarTurtleVariant.PLAINS,
                            Identifier.fromNamespaceAndPath(Voidkin.MODID, "textures/entity/warturtle/warturtle.png"));
                    map.put(WarTurtleVariant.DESERT,
                            Identifier.fromNamespaceAndPath(Voidkin.MODID, "textures/entity/warturtle/warturtle.png"));
                    map.put(WarTurtleVariant.VOID,
                            Identifier.fromNamespaceAndPath(Voidkin.MODID, "textures/entity/warturtle/warturtle.png"));

                });

    @Override
    public Identifier getTextureLocation(WarTurtleRenderState cb) {
        return Identifier.fromNamespaceAndPath(Voidkin.MODID,"textures/entity/warturtle/warturtle.png");
                //LOCATION_BY_VARIANT.get(cb.getVariant());
        //Identifier.fromNamespaceAndPath(Voidkin.MODID,"textures/entity/custom/cactus_buddy.png");
    }

    public void submit(WarTurtleRenderState state, PoseStack pStack, SubmitNodeCollector submitNodeCollector, CameraRenderState camera) {
        if(state.isBaby) {
            pStack.scale(0.5f, 0.5f, 0.5f);
        }else{
            pStack.scale(1f, 1f, 1f);
            //pStack.scale(2f,2f,2f);

        }
        super.submit(state, pStack, submitNodeCollector, camera);
    }

    @Override
    public void extractRenderState(WarTurtle entity, WarTurtleRenderState state, float partialTicks) {
        super.extractRenderState(entity, state, partialTicks);

        state.idleAnimationState.copyFrom(entity.idleAnimationState);
        state.sittingAnimationState.copyFrom(entity.sittingAnimationState);
        state.hidingAnimationState.copyFrom(entity.sittingTransitionAnimationState);
        state.emergeAnimationState.copyFrom(entity.standingTransitionAnimationState);

        state.hasTier1Chest = entity.hasTier1Chest();
        state.hasTier2Chest = entity.hasTier2Chest();
        state.hasTier3Chest = entity.hasTier3Chest();

        state.bodyArmorItem = entity.getBodyArmorItem();

    }

}
