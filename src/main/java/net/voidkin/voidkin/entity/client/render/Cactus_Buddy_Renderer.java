package net.voidkin.voidkin.entity.client.render;

import com.google.common.collect.Maps;
import net.minecraft.util.Util;
import net.voidkin.voidkin.Voidkin;
import net.voidkin.voidkin.entity.client.renderstate.CactusBuddyRenderState;
import net.voidkin.voidkin.entity.custom.Cactus_Buddy;
import net.voidkin.voidkin.entity.client.model.Cactus_Buddy_Model;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.Identifier;
import net.voidkin.voidkin.entity.variants.CactusBuddyVariant;

import java.util.Map;

public class Cactus_Buddy_Renderer extends MobRenderer<Cactus_Buddy, CactusBuddyRenderState,Cactus_Buddy_Model> {
    public Cactus_Buddy_Renderer(EntityRendererProvider.Context context){
        super(context, new Cactus_Buddy_Model(context.bakeLayer(Cactus_Buddy_Model.LAYER_LOCATION)),0.4F);
    }

    @Override
    public CactusBuddyRenderState createRenderState() {
        return new CactusBuddyRenderState();
    }

    private static final Map<CactusBuddyVariant, Identifier> LOCATION_BY_VARIANT =
            Util.make(Maps.newEnumMap(CactusBuddyVariant.class), map -> {
                map.put(CactusBuddyVariant.REGULAR,
                        Identifier.fromNamespaceAndPath(Voidkin.MODID, "textures/entity/cactus_buddy/cactus_buddy.png"));
                map.put(CactusBuddyVariant.BLOOD,
                        Identifier.fromNamespaceAndPath(Voidkin.MODID, "textures/entity/cactus_buddy/cactus_buddy_nether.png"));
                map.put(CactusBuddyVariant.DRY,
                        Identifier.fromNamespaceAndPath(Voidkin.MODID, "textures/entity/cactus_buddy/cactus_buddy_ender.png"));

            });

    @Override
    public Identifier getTextureLocation(CactusBuddyRenderState cb) {
        //return Identifier.fromNamespaceAndPath(Voidkin.MODID, "textures/entity/cactus_buddy/cactus_buddy.png");
        return LOCATION_BY_VARIANT.get(cb.variant);
    }

    @Override
    public void extractRenderState(Cactus_Buddy entity, CactusBuddyRenderState state, float partialTicks) {
        super.extractRenderState(entity, state, partialTicks);

        state.idleAnimationState.copyFrom(entity.idleAnimationState);
    }
}
