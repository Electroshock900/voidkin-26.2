package net.voidkin.voidkin.entity.client.render;

import net.voidkin.voidkin.Voidkin;
import net.voidkin.voidkin.entity.ModModelLayers;
import net.voidkin.voidkin.entity.client.renderstate.CactusBuddyRenderState;
import net.voidkin.voidkin.entity.client.renderstate.EyeballMonsterRenderState;
import net.voidkin.voidkin.entity.custom.Cactus_Buddy;
import net.voidkin.voidkin.entity.custom.Eyeball_Monster;
import net.voidkin.voidkin.entity.client.model.Eyeball_Monster_Model;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.Identifier;

public class Eyeball_Monster_Renderer extends MobRenderer<Eyeball_Monster, EyeballMonsterRenderState, Eyeball_Monster_Model> {
    public Eyeball_Monster_Renderer(EntityRendererProvider.Context context){
        super(context, new Eyeball_Monster_Model(context.bakeLayer(ModModelLayers.EYEBALL_LAYER)),2.0F);
    }

    @Override
    public EyeballMonsterRenderState createRenderState() {
        return new EyeballMonsterRenderState();
    }

    @Override
    public void extractRenderState(Eyeball_Monster entity, EyeballMonsterRenderState state, float partialTicks) {
        super.extractRenderState(entity, state, partialTicks);

        state.idleAnimationState.copyFrom(entity.idleAnimationState);
    }

    @Override
    public Identifier getTextureLocation(EyeballMonsterRenderState cb) {
        return Identifier.fromNamespaceAndPath(Voidkin.MODID,"textures/entity/custom/eyeball_monster2.png");
    }

  
}
