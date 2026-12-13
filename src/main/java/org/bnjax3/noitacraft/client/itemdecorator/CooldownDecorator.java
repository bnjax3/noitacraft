package org.bnjax3.noitacraft.client.itemdecorator;

import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.client.IItemDecorator;
import org.bnjax3.noitacraft.item.WandItem;
import org.jetbrains.annotations.NotNull;

public class CooldownDecorator implements IItemDecorator {
    @Override
    public boolean render(@NotNull GuiGraphics guiGraphics, @NotNull Font font, @NotNull ItemStack stack, int xOffset, int yOffset) {
        float cooldown = WandItem.getRechargeTime(stack);
        if (cooldown > 0) {
            guiGraphics.fill(xOffset, yOffset + (int) (16 * (1 - (cooldown / WandItem.getMaxRT(stack)))), xOffset + 16, yOffset + 16, 0x80E0E0E0);
            return true;
        }
        return false;
    }
}