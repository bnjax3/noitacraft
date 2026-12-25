package org.bnjax3.noitacraft.wand;

import org.bnjax3.noitacraft.spell.main_classes.Spell;

import java.util.HashSet;
import java.util.Set;

public class SpellParser {
    public int index = 0;
    public boolean reachedEnd = false;
    public final Set<Integer> hand = new HashSet<>();

    public SpellParser(int i){
        index = i;
    }

    public Spell nextSpell(Spell[] spells) {
        if (spells.length == 0) return null;
        if (index >= spells.length) {
            index = 0;
            reachedEnd = true;
        }
        if (!hand.add(index)) return null;

        return spells[index++];
    }
}
