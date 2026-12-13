package org.bnjax3.noitacraft.client.screen.screens;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.ItemStack;
import org.bnjax3.noitacraft.Noitacraft;
import org.bnjax3.noitacraft.menu.menus.WandAltarMenu;
import org.bnjax3.noitacraft.item.WandItem;
import org.jetbrains.annotations.NotNull;

public class WandAltarScreen extends AbstractContainerScreen<WandAltarMenu> {
    WandAltarMenu menu;
    private static final ResourceLocation GUI = ResourceLocation.fromNamespaceAndPath(
            Noitacraft.MOD_ID,
            "textures/gui/wand_altar_gui.png"
    );

    private static final ResourceLocation SLOT = ResourceLocation.fromNamespaceAndPath(
            Noitacraft.MOD_ID,
            "textures/gui/wand_altar_slot.png"
    );

    public WandAltarScreen(WandAltarMenu menu, Inventory inventory, Component title) {
        super(menu, inventory, title);
        this.imageHeight = 200;
        this.inventoryLabelY = 108;
        this.menu = menu;
    }

    @Override
    public void render(@NotNull GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
        this.renderBackground(guiGraphics, mouseX, mouseY, partialTick);
        super.render(guiGraphics, mouseX, mouseY, partialTick);
        this.renderTooltip(guiGraphics, mouseX, mouseY);
    }

    @Override
    protected void renderBg(GuiGraphics guiGraphics, float partialTick, int mouseX, int mouseY) {
        int left = this.leftPos;
        int top = this.topPos;
        int counter = 0;

        guiGraphics.blit(GUI, left, top, 0, 0, this.imageWidth, this.imageHeight);
        // esto tendria que graficar todos los slots supuestamente
        ItemStack wandItemStack = this.menu.getItems().get(36);
        if ((wandItemStack.getItem() instanceof WandItem) && !wandItemStack.isEmpty()){
            counter = ((WandItem) wandItemStack.getItem()).wand.Capacity;
        }
        for (int i = 0; i <= 2; i++){
            int posy = i*18 + 50 + topPos;
            for (int j = 0; j <= 8; j++){
                int posx = j*18 + 7 + leftPos;
                if (counter == 0) return;
                guiGraphics.blit(SLOT, posx, posy, 0, 0, 18, 18, 18, 18);
                counter--;
            }
        }
    }
}
