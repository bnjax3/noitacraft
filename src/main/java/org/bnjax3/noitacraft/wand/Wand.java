package org.bnjax3.noitacraft.wand;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import org.bnjax3.noitacraft.spell.main_classes.*;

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

    public void Cast(Level level, Player player, SpellGroup spellGroup){
        spellGroup.Cast(player, level, player.getEyePosition(0), player.getViewVector(0), true);
    }

    // yep that was a shit method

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
