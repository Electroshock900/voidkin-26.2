package net.voidkin.voidkin.entity.client.render;


import com.google.common.collect.Maps;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Util;
import net.voidkin.voidkin.Voidkin;
import net.voidkin.voidkin.entity.client.renderstate.WarTortoiseRenderState;
import net.voidkin.voidkin.entity.custom.WarTortoise;
import net.voidkin.voidkin.entity.client.model.War_Tortoise_Model;
import net.voidkin.voidkin.entity.variants.WarTortoiseVariant;

import java.util.Map;

public class War_Tortoise_Renderer extends MobRenderer<WarTortoise, WarTortoiseRenderState, War_Tortoise_Model> {
    public War_Tortoise_Renderer(EntityRendererProvider.Context context) {
        super(context, new War_Tortoise_Model(context.bakeLayer(War_Tortoise_Model.LAYER_LOCATION)), 1.5F);
    }

    @Override
    public WarTortoiseRenderState createRenderState() {
        return new WarTortoiseRenderState();
    }

    private static final Map<WarTortoiseVariant, Identifier> LOCATION_BY_VARIANT =
                Util.make(Maps.newEnumMap(WarTortoiseVariant.class), map -> {
                    map.put(WarTortoiseVariant.SHADOW,
                            Identifier.fromNamespaceAndPath(Voidkin.MODID, "textures/entity/wartortoise/wartortoise.png"));
                    map.put(WarTortoiseVariant.BONE_VOID,
                            Identifier.fromNamespaceAndPath(Voidkin.MODID, "textures/entity/wartortoise/wartortoise.png"));
                    map.put(WarTortoiseVariant.VOID,
                            Identifier.fromNamespaceAndPath(Voidkin.MODID, "textures/entity/wartortoise/wartortoise.png"));

                });

    @Override
    public Identifier getTextureLocation(WarTortoiseRenderState cb) {
        return LOCATION_BY_VARIANT.get(cb.variant); //Identifier.fromNamespaceAndPath(Voidkin.MODID,"textures/entity/custom/cactus_buddy.png");
    }

    @Override
    public void extractRenderState(WarTortoise entity, WarTortoiseRenderState state, float partialTicks) {
        super.extractRenderState(entity, state, partialTicks);
        state.hiddenAnimationState.copyFrom(entity.hiddenAnimationState);
        state.idleAnimationState.copyFrom(entity.idleAnimationState);
        state.laydownAnimationState.copyFrom(entity.sitDownAnimationState);

    }
}
