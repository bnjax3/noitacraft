package org.bnjax3.noitacraft.wand;

import org.bnjax3.noitacraft.spell.main_classes.Spell;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

public class SpellParser {
    public int index;
    public boolean reachedEnd = false;
    private boolean forceStopped = false;
    public final Set<Integer> hand = new HashSet<>();
    public final ArrayList<Integer> discard = new ArrayList<>();

    public SpellParser(int i){
        index = i;
    }

    public Spell nextSpell(Spell[] spells) {
        if (index >= spells.length) {
            index = 0;
            reachedEnd = true;
            discard.clear();
        }
        if ((!hand.add(index) && reachedEnd) || forceStopped) return null;

        return spells[index++];
    }

    public boolean isForceStopped() {
        return forceStopped;
    }

    public void forceStop() {
        this.forceStopped = true;
    }
}
