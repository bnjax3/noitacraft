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
import org.bnjax3.noitacraft.other.Debug;
import org.bnjax3.noitacraft.other.Mather;
import org.bnjax3.noitacraft.other.RefInt;
import org.bnjax3.noitacraft.other.Utils;
import org.bnjax3.noitacraft.registry.Items;
import org.bnjax3.noitacraft.registry.MobEffects;
import org.bnjax3.noitacraft.spell.main_classes.*;
import org.bnjax3.noitacraft.wand.CastingData;
import org.bnjax3.noitacraft.wand.SpellGroup;
import org.bnjax3.noitacraft.wand.SpellParser;
import org.bnjax3.noitacraft.wand.Wand;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class WandItem extends Item {
    public final Wand wand;

    public WandItem(Wand wand) {
        super(new Item.Properties().stacksTo(1));
        this.wand = wand;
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

    // estaba todo bien soy muy idiota nomas
    @Override
    public void onUseTick(@NotNull Level level, @NotNull LivingEntity livingEntity, @NotNull ItemStack stack, int remainingUseDuration) {
        if (level.isClientSide || getCastDelay(stack) > 0 || getRechargeTime(stack) > 0) return;
        // WIPE THE SLATE CLEAN. BURN IT DOWN!
        // AND FROM THE ASHES A NEW CASTING CODE WILL BE BORN
        // EVOLVED BUT UNTAMED
        // THE SLOP WILL BE PURGED AND ONLY THE STRONGEST WILL THRIVE
        SpellItem[] spellItems = getSpellItems(stack);
        ArrayList<Spell> spells = new ArrayList<>();
        boolean empty = true;
        // mana solucionado
        for (SpellItem spellItem : spellItems) {
            if (spellItem.spell != Spell.EMPTY) {
                empty = false;
                spells.add(spellItem.spell);
            }
        }
        if (empty) {
            return;
        }
        int index = getIndex(stack);
        // Shuffle
        if (this.wand.Shuffle && index == 0) {
            for (int i = spells.size() - 1; i > 0; i--) {
                // swap the place of i with some random index
                int r = Mather.RANDOM.nextInt(i + 1);
                Spell temp = spells.get(r);
                spells.set(r, spells.get(i));
                spells.set(i, temp);
            }
        }
        SpellParser parser = new SpellParser(index);
        // this should be the total rt of all spell groups minus the wand default one which must be added for the final result
        float calculationRT = getCalculationRT(stack);
        int mana = (int) (getMana(stack) + chargeMana(livingEntity));
        CastingData data = new CastingData(spells.toArray(new Spell[0]), new SpellProperties(wand), livingEntity, mana, wand.SpellsCast);
        SpellGroup block = makeGroup(parser, data);

        /*
        OYE BART NO LE DIGAS A NADIE ME QUEDA MUY POCO TIEMPO
        QUEDA HACER EL MANA, GUARDAR INDEX, CALCULAR BIEN EL RT, HACER QUE MAKEGROUP LEA DESDE EL INDEX QUE ESTA GUARDADO EN LA VARITA,
         WRAP, DESCARTE COMO LA GENTE EN EL NBT PROBABLEMNTE, TODAVIA QUEDA MUCHO AGHHHHH ME QUEDO SIN BATERIA
         */


        double castDelay = block.getSpellProperties().getCastDelay();
        if (castDelay > 0) {
            setCastDelay(stack, Utils.secsToTicks(castDelay));
        }
        if (parser.reachedEnd) {
            int ticksRT = Utils.secsToTicks(calculationRT + wand.RechargeTime);
            if (ticksRT > 0) {
                setMaxRT(stack, ticksRT);
                setRechargeTime(stack, ticksRT);
            }
            setIndex(stack, 0);
        } else {
            setIndex(stack, parser.index);
        }
    }

    /*
        // ah y me di cuenta de que debe ser terrible para la performance el hacer esto CADA TICK (the micro optimizing merchant)
        int mana = (int) (getMana(stack) + chargeMana(livingEntity));
        CastingData data = new CastingData(spells.toArray(new Spell[0]), mana, new SpellProperties(wand), livingEntity);
        SpellGroup[] groups = GroupSpells(data, new SpellParser(groupIndex));
        // esto parece estar andando bien
        Debug.print("Resultado : " + Arrays.toString(groups));
        if (groups.length == 0) {
            return;
        }
        // for safety (it should never happen though)
        if (groupIndex >= groups.length) {
            Debug.print("FUCK");
            Debug.print("GI y length: ", groupIndex, groups.length);
            setGroupIndex(stack, 0);
            return;
        }
        wand.Cast(level, (Player) livingEntity, groups[groupIndex]);
        Debug.print("Cast Spell Group: " + groups[groupIndex]);
        setMana(stack, Math.min(mana - groups[groupIndex].getManaDrain(), this.wand.ManaMax));
     */

    public static SpellGroup makeGroup(SpellParser parser, CastingData data) {
        ArrayList<Shot> shots = new ArrayList<>();
        if (data.recursionLevel > 3){
            return SpellGroup.EMPTY;
        }
        while (data.draws > 0) {
            Spell spell = parser.nextSpell(data.spells);
            if (spell == null) break;
            if (parser.discard.contains(parser.index)){
                continue;
            }
            if (spell.getManaDrain() > data.mana){
                parser.discard.add(parser.index);
                continue;
            }
            Shot shot = new Shot(spell);
            shots.add(shot);
            data.mana -= spell.getManaDrain();

            if (spell.CostsDraw()) data.draws--;
            if (spell instanceof MulticastSpell multi) {
                data.draws += multi.getDraws();
            } else if (spell.grabsPayload()) {
                shot.setPayload(makeGroup(parser, data.copyOf().setDraws(((ProjectileSpell) spell).payloadDraws)));
            }
            spell.doWandShenanigans(parser, shots, data);
        }
        return new SpellGroup(shots).setSpellProperties(data.baseWandProperties);
    }

    /*
    public SpellGroup[] GroupSpells(CastingData data, SpellParser parser) {
        List<SpellGroup> groups = new ArrayList<>();
        parser.discard.clear();
        while (!parser.reachedEnd && parser.index < data.spells.length) {
            parser.hand.clear();
            SpellGroup result = nextGroup(parser, data, new RefInt(wand.SpellsCast), new RefInt(1));
            if (!result.isEmpty()) groups.add(result);
        }
        Debug.print("HAND, DISCARD");
        Debug.print(String.valueOf(parser.discard));
        Debug.print(String.valueOf(parser.hand));
        return groups.toArray(new SpellGroup[0]);
    }
     */

    public float getFinalRechargeTime(SpellGroup[] spellGroups){
        float v = wand.RechargeTime;
        for (SpellGroup sg : spellGroups){
            for (Shot shot : sg.shots){
                v += shot.spell.getRechargeTime();
            }
        }
        return v;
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
    public boolean shouldCauseReequipAnimation(@NotNull ItemStack oldStack, @NotNull ItemStack newStack, boolean slotChanged) {
        // slotChanged || oldStack.getItem() != newStack.getItem()
        return false;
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

    /** Guarda datos en el stack */
    public void setSpellItems(ItemStack stack, SpellItem[] spellItems) {
        CustomData.update(DataComponents.CUSTOM_DATA, stack, tag -> tag.put("SpellItems", Utils.toWandNBT(spellItems)));
    }

    public static int getIndex(ItemStack stack) {
        return stack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getInt("index");
    }

    public void setIndex(ItemStack stack, int value) {
        CustomData.update(DataComponents.CUSTOM_DATA, stack, tag -> tag.putInt("index", value));
    }

    public static float getCalculationRT(ItemStack stack) {
        return stack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getFloat("rtcalc");
    }

    public static void setFinalRT(ItemStack stack, float value) {
        CustomData.update(DataComponents.CUSTOM_DATA, stack, tag -> tag.putFloat("rtcalc", value));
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
