package net.voidkin.voidkin.entity.client;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.geom.EntityModelSet;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.voidkin.voidkin.Voidkin;
import net.voidkin.voidkin.entity.ModModelLayers;
import net.voidkin.voidkin.entity.client.model.WarTurtleModel;
import net.voidkin.voidkin.entity.client.renderstate.WarTurtleRenderState;
import net.voidkin.voidkin.item.ModItems;

import java.util.Map;

public class WarTurtleArmorRenderLayer extends RenderLayer<WarTurtleRenderState, WarTurtleModel> {
    private final WarTurtleModel model;
    private final Map<Item, Identifier> ARMOR_MAP = Map.of(
            ModItems.IRON_WARTURTLE_ARMOR.get(), Identifier.fromNamespaceAndPath(Voidkin.MOD_ID, "textures/entity/warturtle/armor/iron_warturtle.png"),
            ModItems.GOLD_WARTURTLE_ARMOR.get(), Identifier.fromNamespaceAndPath(Voidkin.MOD_ID, "textures/entity/warturtle/armor/gold_warturtle.png"),
            ModItems.DIAMOND_WARTURTLE_ARMOR.get(), Identifier.fromNamespaceAndPath(Voidkin.MOD_ID, "textures/entity/warturtle/armor/diamond_warturtle.png"),
            ModItems.NETHERITE_WARTURTLE_ARMOR.get(), Identifier.fromNamespaceAndPath(Voidkin.MOD_ID, "textures/entity/warturtle/armor/netherite_warturtle.png"),
            ModItems.DARK_WARTURTLE_ARMOR.get(), Identifier.fromNamespaceAndPath(Voidkin.MOD_ID, "textures/entity/warturtle/armor/zircon_warturtle.png")
    );

    public WarTurtleArmorRenderLayer(RenderLayerParent<WarTurtleRenderState, WarTurtleModel> renderer, EntityModelSet modelSet) {
        super(renderer);
        model = new WarTurtleModel(modelSet.bakeLayer(ModModelLayers.WAR_TURTLE_ARMOR));
    }

    @Override
    public void submit(PoseStack poseStack, SubmitNodeCollector submitNodeCollector, int lightCoords, WarTurtleRenderState state, float yRot, float xRot) {
        if(state.bodyArmorItem != ItemStack.EMPTY) {
            ItemStack itemStack = state.bodyArmorItem;

            this.model.setupAnim(state);
            submitNodeCollector.order(1).submitModel(this.model, state, poseStack, RenderTypes.entityCutout(ARMOR_MAP.get(itemStack.getItem())),
                    lightCoords, OverlayTexture.NO_OVERLAY, -1, null, state.outlineColor, null);
        }
    }


}
