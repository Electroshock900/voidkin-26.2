package net.voidkin.voidkin.entity.client.render;

import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.model.object.projectile.ArrowModel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.state.ArrowRenderState;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.voidkin.voidkin.Voidkin;
import net.voidkin.voidkin.entity.projectiles.Anti_Cactus_Spine;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;

public class Anti_Spine_Renderer extends EntityRenderer<Anti_Cactus_Spine, ArrowRenderState> {
    public static final Identifier TEXTURE = Identifier.fromNamespaceAndPath(Voidkin.MODID, "textures/entity/projectiles/spine.png");

        private final ArrowModel model;

    public Anti_Spine_Renderer(EntityRendererProvider.Context context) {
            super(context);
            this.model = new ArrowModel(context.bakeLayer(ModelLayers.ARROW));
        }

        public void submit(ArrowRenderState state, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, CameraRenderState camera) {
            poseStack.pushPose();
            poseStack.mulPose(Axis.YP.rotationDegrees(state.yRot - 90.0F));
            poseStack.mulPose(Axis.ZP.rotationDegrees(state.xRot));
            submitNodeCollector.submitModel(
                    this.model, state, poseStack, this.getTextureLocation(state), state.lightCoords, OverlayTexture.NO_OVERLAY, state.outlineColor, null
            );
            poseStack.popPose();
            super.submit(state, poseStack, submitNodeCollector, camera);
        }

    @Override
    public ArrowRenderState createRenderState() {
        return new ArrowRenderState();
    }

    protected Identifier getTextureLocation(ArrowRenderState state){
        return TEXTURE;
    };

        public void extractRenderState(Anti_Cactus_Spine entity, ArrowRenderState state, float partialTicks) {
            super.extractRenderState(entity, state, partialTicks);
            state.xRot = entity.getXRot(partialTicks);
            state.yRot = entity.getYRot(partialTicks);
            state.shake = entity.shakeTime - partialTicks;
        }


}
