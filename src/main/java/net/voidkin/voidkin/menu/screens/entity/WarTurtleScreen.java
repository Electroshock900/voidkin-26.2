package net.voidkin.voidkin.menu.screens.entity;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Inventory;
import net.voidkin.voidkin.Voidkin;
import net.voidkin.voidkin.entity.custom.WarTurtle;

public class WarTurtleScreen extends AbstractContainerScreen<WarTurtleMenu> {
    private static final Identifier GUI_TEXTURE_T0 =
            Identifier.fromNamespaceAndPath(Voidkin.MODID,"textures/gui/warturtle_gui_tier0.png");
    private static final Identifier GUI_TEXTURE_T1 =
            Identifier.fromNamespaceAndPath(Voidkin.MODID,"textures/gui/warturtle_gui_tier1.png");
    private static final Identifier GUI_TEXTURE_T2 =
            Identifier.fromNamespaceAndPath(Voidkin.MODID,"textures/gui/warturtle_gui_tier2.png");
    private static final Identifier GUI_TEXTURE_T3 =
            Identifier.fromNamespaceAndPath(Voidkin.MODID,"textures/gui/warturtle_gui_tier3.png");
    private final WarTurtle warturtle;
    private float xMouse;
    private float yMouse;

    public WarTurtleScreen(WarTurtleMenu pMenu, Inventory pPlayerInventory, Component title) {
        super(pMenu, pPlayerInventory, title);
        this.warturtle = pMenu.warturtle;
    }

    @Override
    protected void init() {
        super.init();
        titleLabelX = 72;
        titleLabelY = 12;

        inventoryLabelX = 1000;
    }

    @Override
    public void extractBackground(GuiGraphicsExtractor pGuiGraphics, int pMouseX, int pMouseY, float pPartialTick) {
        int x = (width - imageWidth) / 2;
        int y = (height - imageHeight) / 2;

        if(!warturtle.hasTier1Chest()) {
            //RenderSystem.setShaderTexture(0, GUI_TEXTURE_T0);
            pGuiGraphics.blit(RenderPipelines.GUI_TEXTURED, GUI_TEXTURE_T0, x, y, 0, 0, imageWidth, imageHeight, 256, 256);
        } else if(warturtle.hasTier1Chest()) {
            //RenderSystem.setShaderTexture(0, GUI_TEXTURE_T1);
            pGuiGraphics.blit(RenderPipelines.GUI_TEXTURED, GUI_TEXTURE_T1, x, y, 0, 0, imageWidth, imageHeight, 256, 256);
        }

        if(warturtle.hasTier2Chest()) {
            //RenderSystem.setShaderTexture(0, GUI_TEXTURE_T2);
            pGuiGraphics.blit(RenderPipelines.GUI_TEXTURED, GUI_TEXTURE_T2, x, y, 0, 0, imageWidth, imageHeight, 256, 256);
        }
        if(warturtle.hasTier3Chest()) {
            //RenderSystem.setShaderTexture(0, GUI_TEXTURE_T3);
            pGuiGraphics.blit(RenderPipelines.GUI_TEXTURED, GUI_TEXTURE_T3, x, y, 0, 0, imageWidth, imageHeight, 256, 256);
        }

        InventoryScreen.extractEntityInInventoryFollowsMouse(pGuiGraphics, x + 8, y + 9, x + 60, y + 58, 20, 0.05F,
                this.xMouse, this.yMouse, this.warturtle);
    }

}
