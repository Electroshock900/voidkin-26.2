package net.voidkin.voidkin.entity.client.render;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.Identifier;
import net.voidkin.voidkin.Voidkin;
import net.voidkin.voidkin.entity.ModModelLayers;
import net.voidkin.voidkin.entity.client.renderstate.CelestialTurtleRenderState;
import net.voidkin.voidkin.entity.custom.CelestialTurtle;
import net.voidkin.voidkin.entity.client.model.CelestialTurtleModel;

public class CelestialTurtleRenderer extends MobRenderer<CelestialTurtle, CelestialTurtleRenderState, CelestialTurtleModel> {
    public CelestialTurtleRenderer(EntityRendererProvider.Context context) {
        super(context, new CelestialTurtleModel(context.bakeLayer(ModModelLayers.CELESTIAL_TURTLE_LAYER)),0.4F);
    }

    @Override
    public CelestialTurtleRenderState createRenderState() {
        return new CelestialTurtleRenderState();
    }


    @Override
    public Identifier getTextureLocation(CelestialTurtleRenderState state) {
        return Identifier.fromNamespaceAndPath(Voidkin.MODID,"textures/entity/custom/celestial_turtle.png");
    }

}
