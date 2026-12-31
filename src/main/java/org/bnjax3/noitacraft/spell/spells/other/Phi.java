package org.bnjax3.noitacraft.spell.spells.other;

import org.bnjax3.noitacraft.other.RefInt;
import org.bnjax3.noitacraft.spell.main_classes.*;
import org.bnjax3.noitacraft.wand.CastingData;
import org.bnjax3.noitacraft.wand.SpellParser;

import java.util.ArrayList;

public class Phi extends Spell {
    public Phi(String name, SpellProperties projectileProperties) {
        super(name, projectileProperties);
    }

    @Override
    public void doWandShenanigans(SpellParser parser, ArrayList<Shot> shots, CastingData data, RefInt draws, RefInt recursion) {
        for (Spell spell : data.spells){
            if (spell instanceof ProjectileSpell){
                shots.add(new Shot(spell));
            }
        }
    }

    @Override
    public boolean CostsDraw() {
        return true;
    }
}