package org.bnjax3.noitacraft.wand;

import com.ibm.icu.impl.Pair;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import org.bnjax3.noitacraft.item.SpellItem;
import org.bnjax3.noitacraft.other.Debug;
import org.bnjax3.noitacraft.spell.main_classes.*;

import javax.annotation.Nonnull;
import java.util.*;

@SuppressWarnings("ClassCanBeRecord")
public class Wand {
    // immutable
    public final boolean Shuffle;
    public final int SpellsCast;
    public final int ManaMax;
    public final int Capacity;
    public final int ManaChargeSpeed;
    // group dependant:
    public final float CastDelay; // in seconds
    public final float Spread; // degrees
    public final float SpeedMult;
    // global through wand :
    public final float RechargeTime; // in seconds

    public Wand(boolean shuffle, int spellsCast, float castDelay, float rechargeTime, int manaMax, int manaChargeSpeed, int capacity, float spread, float speedMult) {
        Shuffle = shuffle;
        SpellsCast = spellsCast;
        CastDelay = castDelay;
        RechargeTime = rechargeTime;
        ManaMax = manaMax;
        ManaChargeSpeed = manaChargeSpeed;
        Capacity = capacity;
        Spread = spread;
        SpeedMult = speedMult;
    }

    public void Cast(Level level, Player player, SpellGroup[] spellGroups, int groupIndex){
        spellGroups[groupIndex].Cast(player, level, player.getEyePosition(0), player.getViewVector(0), true);
    }

    // will see if a certain spell is already on the group by comparing the index (slot of the wand) its in
    // (two spells should not be able to have the same index)
    // ok this is a really shit way of doing it i think, really large spells could take ages to compile

    public double getFinalRechargeTime(@Nonnull SpellItem[] spellItems){
        double toReturn = RechargeTime;
        // System.out.println(Arrays.toString(spellItems));
        for (SpellItem spellItem : spellItems){
            toReturn += spellItem.spell.getRechargeTime();
        }
        // System.out.println(toReturn);
        return toReturn;
    }



    @Override
    public String toString() {
        return "Wand{" +
                "Shuffle=" + Shuffle +
                ", SpellsCast=" + SpellsCast +
                ", CastDelay=" + CastDelay +
                ", RechargeTime=" + RechargeTime +
                ", ManaMax=" + ManaMax +
                ", ManaChargeSpeed=" + ManaChargeSpeed +
                ", Capacity=" + Capacity +
                ", Spread=" + Spread +
                ", SpeedMult=" + SpeedMult +
                '}';
    }
}
