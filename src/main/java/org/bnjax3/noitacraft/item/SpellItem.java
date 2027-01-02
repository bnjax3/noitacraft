package org.bnjax3.noitacraft.item;


import net.minecraft.client.gui.screens.Screen;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.CustomData;
import org.bnjax3.noitacraft.other.Utils;
import org.bnjax3.noitacraft.spell.main_classes.MulticastSpell;
import org.bnjax3.noitacraft.spell.main_classes.ProjectileSpell;
import org.bnjax3.noitacraft.spell.main_classes.Spell;
import org.bnjax3.noitacraft.spell.main_classes.Type;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public class SpellItem extends Item {
    public Spell spell;

    public SpellItem(Item.Properties properties, Spell spell) {
        super(properties);
        this.spell = spell;
    }

    @Override
    public void appendHoverText(@NotNull ItemStack stack, @NotNull TooltipContext context, @NotNull List<Component> tooltipComponents, @NotNull TooltipFlag tooltipFlag) {
        if (Screen.hasShiftDown()){
            // es un chingo de texto
            tooltipComponents.add(Utils.FormatSpellDescription(this));
            tooltipComponents.add(Utils.FormatTooltipData("tooltip.noitacraft.manaDrain", this.spell.getManaDrain()));
            if (spell.getUses() != -1){
                tooltipComponents.add(Utils.FormatTooltipData("tooltip.noitacraft.uses", "no quiero implementar esto" + "/" + this.spell.getUses()));
            }
            if (spell.getCastDelay() != 0){
                tooltipComponents.add(Utils.FormatTooltipData("tooltip.noitacraft.spellCastDelay", this.spell.getCastDelay(), "s"));
            }
            if (spell.getRechargeTime() != 0){
                tooltipComponents.add(Utils.FormatTooltipData("tooltip.noitacraft.spellRechargeTime", this.spell.getRechargeTime(), "s"));
            }
            if (spell.getSpread() != 0){
                tooltipComponents.add(Utils.FormatTooltipData("tooltip.noitacraft.spellSpread", this.spell.getSpread(), "°"));
            }
            if (spell instanceof MulticastSpell){
                tooltipComponents.add(Utils.FormatTooltipData("tooltip.noitacraft.draws", ((MulticastSpell) spell).getDraws()));
            }
            if (spell instanceof ProjectileSpell){
                if (((ProjectileSpell) spell).getCritChance() != 0){
                    tooltipComponents.add(Utils.FormatTooltipData("tooltip.noitacraft.critChanceBonus", "+" + ((ProjectileSpell) spell).getCritChance() + "%"));
                }
                if (((ProjectileSpell) spell).getDamage() != 0){
                    tooltipComponents.add(Utils.FormatTooltipData("tooltip.noitacraft.damage", ((ProjectileSpell) spell).getDamage()));
                }
                if (((ProjectileSpell) spell).getProjectileBounces() != 0){
                    tooltipComponents.add(Utils.FormatTooltipData("tooltip.noitacraft.bounces", ((ProjectileSpell) spell).getProjectileBounces()));
                }
            }
            if (spell.type == Type.MODIFIER){
                if (spell.getCritChanceBonus() != 0){
                    tooltipComponents.add(Utils.FormatTooltipData("tooltip.noitacraft.critChanceBonus", "+" + spell.getCritChanceBonus() + "%"));
                }
                if (spell.getDamageBonus() != 0){
                    tooltipComponents.add(Utils.FormatTooltipData("tooltip.noitacraft.damage", spell.getDamageBonus()));
                }
                if (spell.getBounces() != 0){
                    tooltipComponents.add(Utils.FormatTooltipData("tooltip.noitacraft.bounces", spell.getBounces()));
                }
                if (spell.getSpeedMult() != 1){
                    tooltipComponents.add(Utils.FormatTooltipData("tooltip.noitacraft.speedMult", spell.getSpeedMult()));
                }
            }
        } else {
            tooltipComponents.add(Component.translatable("tooltip.noitacraft.shiftForDetail"));
        }
        super.appendHoverText(stack, context, tooltipComponents, tooltipFlag);
    }

    // todo : usos
    public static int getUses(ItemStack stack) {
        return stack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getInt("uses");
    }

    public void setUses(ItemStack stack, int value) {
        CustomData.update(DataComponents.CUSTOM_DATA, stack, tag -> tag.putInt("uses", value));
    }

}
