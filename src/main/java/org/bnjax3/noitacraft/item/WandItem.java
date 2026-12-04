package org.bnjax3.noitacraft.item;


import net.minecraft.client.gui.screens.Screen;
import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.level.Level;
import org.bnjax3.noitacraft.other.Utils;
import org.bnjax3.noitacraft.spell.main_classes.Spell;
import org.bnjax3.noitacraft.wand.SpellGroup;
import org.bnjax3.noitacraft.wand.Wand;
import org.jetbrains.annotations.NotNull;
import javax.annotation.ParametersAreNonnullByDefault;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

public class WandItem extends Item {

    public final Wand wand;
    // public SpellItem[] spellItems;
    private int groupIndex = 0;
    private int invTickCount= 0;

    public WandItem(Wand wand) {
        super(new Item.Properties().stacksTo(1));
        this.wand = wand;
    }

    public SpellItem[] getSpellItems(ItemStack stack) {

        CompoundTag tag = stack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag();
        if (!tag.contains("SpellItems")) {
            // creo uno nuevo si no existe
            SpellItem[] spellItems = new SpellItem[wand.Capacity];
            tag.put("SpellItems", Utils.toWandNBT(spellItems));
            return spellItems;
        }
        // leer desde NBT existente
        return Utils.fromWandNBT(tag.getCompound("SpellItems"));
    }

    /** Guarda datos en el stack */
    public void setSpellItems(ItemStack stack, SpellItem[] spellItems) {
        CustomData.update(DataComponents.CUSTOM_DATA, stack, tag -> tag.put("SpellItems", Utils.toWandNBT(spellItems)));
    }

    public static int getMana(ItemStack stack) {
        return stack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getInt("mana");
    }

    public static void setMana(ItemStack stack, int value) {
        CustomData.update(DataComponents.CUSTOM_DATA, stack, tag -> tag.putInt("mana", value));
    }

    @Override
    public void appendHoverText(@NotNull ItemStack stack, @NotNull TooltipContext context, @NotNull List<Component> tooltipComponents, @NotNull TooltipFlag tooltipFlag) {
        if (Screen.hasShiftDown()) {
            tooltipComponents.add(Utils.FormatTooltipData("tooltip.noitacraft.shuffle", wand.Shuffle));
            tooltipComponents.add(Utils.FormatTooltipData("tooltip.noitacraft.spellsCast", wand.SpellsCast));
            tooltipComponents.add(Utils.FormatTooltipData("tooltip.noitacraft.castDelay", wand.CastDelay));
            tooltipComponents.add(Utils.FormatTooltipData("tooltip.noitacraft.rechargeTime", wand.RechargeTime));
            tooltipComponents.add(Utils.FormatTooltipData("tooltip.noitacraft.manaMax", wand.ManaMax));
            tooltipComponents.add(Utils.FormatTooltipData("tooltip.noitacraft.manaChargeSpeed", wand.ManaChargeSpeed));
            tooltipComponents.add(Utils.FormatTooltipData("tooltip.noitacraft.capacity", wand.Capacity));
            tooltipComponents.add(Utils.FormatTooltipData("tooltip.noitacraft.spread", wand.Spread));
            tooltipComponents.add(Utils.FormatTooltipData("tooltip.noitacraft.speedMult", wand.SpeedMult));
            tooltipComponents.add(Utils.FormatTooltipData("tooltip.noitacraft.spellsInWand", Arrays.toString(getSpellItems(stack))));
        } else {
            tooltipComponents.add(Component.translatable("tooltip.noitacraft.shiftForDetail"));
        }

        super.appendHoverText(stack, context, tooltipComponents, tooltipFlag);
    }

    @Override
    @ParametersAreNonnullByDefault
    public @NotNull InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        if (level.isClientSide){
            return super.use(level, player, hand);
        }
        SpellItem[] spellItems = getSpellItems(player.getItemInHand(hand));
        // System.out.println(Arrays.toString(spellItems));
        ArrayList<Spell> spells = new ArrayList<>();
        // initializes spells with the spellItem array
        // Removes all spells that are too expensive or null
        int budget = getMana(player.getItemInHand(hand));
        for (SpellItem spellItem : spellItems) {
            if (spellItem != null){
                if (spellItem.spell.getManaDrain() <= budget) {
                    budget -= spellItem.spell.getManaDrain();
                    spells.add(spellItem.spell);
                } else {
                    spells.add(null);
                }
            } else {
                spells.add(null);
            }
        }
        // Shuffle
        if (this.wand.Shuffle){
            Random random = new Random();
            for (int i = 0; i < spells.size(); i++){
                // swap the place of i with some random index
                int r = random.nextInt(spells.size());
                Spell temp = spells.get(r);
                spells.set(r, spells.get(i));
                spells.set(i, temp);
            }
        }
        SpellGroup[] spellGroups = wand.GroupSpellsInWand(spells.toArray(new Spell[0]));
        // System.out.println(Arrays.toString(spellGroups));
        if (spellGroups.length == 0){
            // System.out.println("no spellgroups, skipping");
            return super.use(level, player, hand);
        }
        // System.out.println("Outside the groupSpells function");
        if (groupIndex >= spellGroups.length) {
            // System.out.println("Recharging spells....");
            double rechargeTime = wand.getFinalRechargeTime(spellItems);
            if (rechargeTime > 0){
                player.getCooldowns().addCooldown(this, Utils.secsToTicks(rechargeTime));
            }
            // System.out.println(Utils.secsToTicks(Wand1.getFinalRechargeTime(spellItems)));
            groupIndex = 0;
        }

        wand.Cast(level, player, spellGroups, groupIndex);
        setMana(player.getItemInHand(hand), budget);
        // System.out.println("Applying Cast Delay...");
        double CD = spellGroups[groupIndex].getSpellProperties().getCastDelay();
        if (CD > 0) {
            player.getCooldowns().addCooldown(this, Utils.secsToTicks(CD));
        }
        // System.out.println(Utils.secsToTicks(spellGroups[groupIndex].getSpellProperties().getCastDelay()));
        groupIndex++;
        return super.use(level, player, hand);
    }

    @Override
    public void inventoryTick(@NotNull ItemStack itemStack, Level level, @NotNull Entity entity, int i, boolean b) {
        if (level.isClientSide) {return;}
        int mana = getMana(itemStack);
        if (mana == wand.ManaMax) { return;}
        if (invTickCount <= wand.ManaChargeSpeed % 20) {
            setMana(itemStack, mana + (wand.ManaChargeSpeed / 20) + 1);
        } else {
            setMana(itemStack, mana + (wand.ManaChargeSpeed / 20));
        }
        if (invTickCount == 20) {
            invTickCount = 0;
        }
        if (getMana(itemStack) > wand.ManaMax) { setMana(itemStack, wand.ManaMax);}
        invTickCount++;
    }
    @Override
    public boolean isBarVisible(@NotNull ItemStack stack) {
        // man do i love microoptimizations
        CompoundTag tag = stack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag();
        return tag.getInt("mana") < wand.ManaMax && tag.contains("mana");
    }

    @Override
    public int getBarWidth(@NotNull ItemStack stack) {
        return (int) (13.0 * getMana(stack) / wand.ManaMax);
    }

    @Override
    public int getBarColor(@NotNull ItemStack stack) {
        return 0x6688FF;
    }

    public void setGroupIndex(int groupIndex) {
        this.groupIndex = groupIndex;
    }
}
