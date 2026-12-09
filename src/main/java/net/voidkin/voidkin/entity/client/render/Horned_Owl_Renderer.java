package net.voidkin.voidkin.entity.client.render;

import com.google.common.collect.Maps;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Util;
import net.voidkin.voidkin.Voidkin;
import net.voidkin.voidkin.entity.client.renderstate.HornedOwlRenderState;
import net.voidkin.voidkin.entity.custom.HornedOwlEntity;
import net.voidkin.voidkin.entity.client.model.HornedOwlModel;
import net.voidkin.voidkin.entity.variants.HornedOwlVariant;

import java.util.Map;


public class Horned_Owl_Renderer extends MobRenderer<HornedOwlEntity, HornedOwlRenderState, HornedOwlModel> {
    public Horned_Owl_Renderer(EntityRendererProvider.Context context){
        super(context, new HornedOwlModel(context.bakeLayer(HornedOwlModel.LAYER_LOCATION)),0.4F);
    }

    @Override
    public HornedOwlRenderState createRenderState() {
        return new HornedOwlRenderState();
    }

    private static final Map<HornedOwlVariant, Identifier> LOCATION_BY_VARIANT =
            Util.make(Maps.newEnumMap(HornedOwlVariant.class), map -> {
                map.put(HornedOwlVariant.MUD,
                        Identifier.fromNamespaceAndPath(Voidkin.MODID, "textures/entity/owl/owl_reg.png"));
                map.put(HornedOwlVariant.MUD_HORNED,
                        Identifier.fromNamespaceAndPath(Voidkin.MODID, "textures/entity/owl/owl_reg_horned.png"));
                map.put(HornedOwlVariant.BONE,
                        Identifier.fromNamespaceAndPath(Voidkin.MODID, "textures/entity/owl/owl_snow.png"));
                map.put(HornedOwlVariant.BONE_HORNED,
                        Identifier.fromNamespaceAndPath(Voidkin.MODID, "textures/entity/owl/owl_snow_horned.png"));

            });

    @Override
    public Identifier getTextureLocation(HornedOwlRenderState cb) {
        return LOCATION_BY_VARIANT.get(cb.variant);
    }

}
