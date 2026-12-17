package org.bnjax3.noitacraft.item;


import net.minecraft.client.gui.screens.Screen;
import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.UseAnim;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.level.Level;
import org.bnjax3.noitacraft.other.Mather;
import org.bnjax3.noitacraft.other.Utils;
import org.bnjax3.noitacraft.registry.Items;
import org.bnjax3.noitacraft.registry.MobEffects;
import org.bnjax3.noitacraft.spell.main_classes.Spell;
import org.bnjax3.noitacraft.wand.SpellGroup;
import org.bnjax3.noitacraft.wand.Wand;
import org.checkerframework.checker.units.qual.A;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class WandItem extends Item {

    public final Wand wand;
    // public SpellItem[] spellItems;

    public WandItem(Wand wand) {
        super(new Item.Properties().stacksTo(1));
        this.wand = wand;
    }

    public SpellItem[] getSpellItems(ItemStack stack) {
        CompoundTag tag = stack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag();
        if (!tag.contains("SpellItems")) {
            // creo uno nuevo si no existe
            SpellItem[] spellItems = new SpellItem[wand.Capacity];
            Arrays.fill(spellItems, Items.EMPTY.get());
            tag.put("SpellItems", Utils.toWandNBT(spellItems));
            return spellItems;
        }
        // leer desde NBT existente
        return Utils.fromWandNBT(tag.getCompound("SpellItems"));
    }

    @Override
    public int getUseDuration(@NotNull ItemStack stack, @NotNull LivingEntity entity) {
        return Integer.MAX_VALUE;
    }

    @Override
    public @NotNull UseAnim getUseAnimation(@NotNull ItemStack stack) {
        return UseAnim.NONE;
    }

    @Override
    public @NotNull InteractionResultHolder<ItemStack> use(@NotNull Level level, @NotNull Player player, @NotNull InteractionHand usedHand) {
        player.startUsingItem(usedHand);
        return InteractionResultHolder.consume(player.getItemInHand(usedHand));
    }

    @Override
    public void onUseTick(@NotNull Level level, @NotNull LivingEntity livingEntity, @NotNull ItemStack stack, int remainingUseDuration) {
        if (level.isClientSide || getCastDelay(stack) > 0 || getRechargeTime(stack) > 0) return;
        SpellItem[] spellItems = getSpellItems(stack);
        ArrayList<Spell> spells = new ArrayList<>();
        // initializes spells with the spellItem array (also needs to charge mana for the tick of use bc on inv tick doesnt execute for some reason, now i should add some check to
        // see if both inv tick and use tick are executing aghhhhhhhh)
        // Removes all spells that are too expensive or null
        // if you cant afford anything skip casting (odio a los pobres)
        boolean empty = true;
        float budget = getMana(stack) + chargeMana(livingEntity);
        int groupIndex = getGroupIndex(stack);
        for (SpellItem spellItem : spellItems) {
            if (spellItem.spell.getManaDrain() <= budget) {
                budget -= spellItem.spell.getManaDrain();
                spells.add(spellItem.spell);
                empty = false;
            } else {
                spells.add(Spell.EMPTY);
            }
        }
        if (empty) {
            return;
        }
        // Shuffle
        if (this.wand.Shuffle && groupIndex == 0) {
            for (int i = spells.size() - 1; i > 0; i--) {
                // swap the place of i with some random index
                int r = Mather.RANDOM.nextInt(i + 1);
                Spell temp = spells.get(r);
                spells.set(r, spells.get(i));
                spells.set(i, temp);
            }
        }
        SpellGroup[] spellGroups = wand.GroupSpellsInWand(spells.toArray(new Spell[0]));
        if (spellGroups.length == 0) {
            return;
        }
        wand.Cast(level, (Player) livingEntity, spellGroups, groupIndex);
        setMana(stack, Math.min(budget, this.wand.ManaMax));
        double castDelay = spellGroups[groupIndex].getSpellProperties().getCastDelay();
        if (castDelay > 0) {
            setCastDelay(stack, Utils.secsToTicks(castDelay));
        }
        if (groupIndex + 1 >= spellGroups.length) {
            int ticksRT = Utils.secsToTicks(wand.getFinalRechargeTime(spellItems));
            if (ticksRT > 0) {
                setMaxRT(stack, ticksRT);
                setRechargeTime(stack, ticksRT);
            }
            setGroupIndex(stack, 0);
        } else {
            setGroupIndex(stack, groupIndex + 1);
        }
    }

    @Override
    public void inventoryTick(@NotNull ItemStack stack, Level level, @NotNull Entity entity, int slotId, boolean isSelected) {
        if (level.isClientSide) {return;}
        float mana = getMana(stack);
        float addedMana = mana;
        if (mana < wand.ManaMax) {
            addedMana += chargeMana(entity);
            setMana(stack, addedMana);
        }
        // if adding the mana to the wand this tick goes over the limit, set it to the limit
        // god i hate micro optimizations but i gotta keep doing them
        if (addedMana > wand.ManaMax) setMana(stack, wand.ManaMax);
        // cd and rt
        if (getRechargeTime(stack) > 0) {
            setRechargeTime(stack, getRechargeTime(stack) - 1);
        }
        if (getCastDelay(stack) > 0) {
            setCastDelay(stack, getCastDelay(stack) - 1);
        }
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

    /** Calculates 1 tick of mana charging
     */
    private float chargeMana(Entity entity){
        if (entity instanceof LivingEntity && ((LivingEntity)entity).hasEffect(MobEffects.MANA_REGEN)) {
            return wand.ManaChargeSpeed / 5f;
        } else {
            return wand.ManaChargeSpeed / 20f;
        }
    }

    public static int getGroupIndex(ItemStack stack) {
        return stack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getInt("groupIndex");
    }

    public void setGroupIndex(ItemStack stack, int value) {
        CustomData.update(DataComponents.CUSTOM_DATA, stack, tag -> tag.putInt("groupIndex", value));
    }

    /** Guarda datos en el stack */
    public void setSpellItems(ItemStack stack, SpellItem[] spellItems) {
        CustomData.update(DataComponents.CUSTOM_DATA, stack, tag -> tag.put("SpellItems", Utils.toWandNBT(spellItems)));
    }

    public static float getMana(ItemStack stack) {
        return stack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getFloat("mana");
    }

    public static void setMana(ItemStack stack, float value) {
        CustomData.update(DataComponents.CUSTOM_DATA, stack, tag -> tag.putFloat("mana", value));
    }

    public static int getCastDelay(ItemStack stack) {
        return stack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getInt("cast_delay");
    }

    public static void setCastDelay(ItemStack stack, int value) {
        CustomData.update(DataComponents.CUSTOM_DATA, stack, tag -> tag.putInt("cast_delay", value));
    }

    public static int getRechargeTime(ItemStack stack) {
        return stack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getInt("recharge_time");
    }

    public static void setRechargeTime(ItemStack stack, int value) {
        CustomData.update(DataComponents.CUSTOM_DATA, stack, tag -> tag.putInt("recharge_time", value));
    }

    public static int getMaxRT(ItemStack stack) {
        return stack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getInt("max_rt");
    }

    public static void setMaxRT(ItemStack stack, int value) {
        CustomData.update(DataComponents.CUSTOM_DATA, stack, tag -> tag.putInt("max_rt", value));
    }

    /*
    The 'just in case' comment merchant

    > I may or may not may or may not need it sometime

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
            for (int i = 0; i < spells.size(); i++){
                // swap the place of i with some random index
                int r = Mather.RANDOM.nextInt(spells.size());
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
     */
}
