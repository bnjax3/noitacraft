package org.bnjax3.noitacraft.spell.spells.other;

import org.bnjax3.noitacraft.other.RefInt;
import org.bnjax3.noitacraft.spell.main_classes.ProjectileSpell;
import org.bnjax3.noitacraft.spell.main_classes.Shot;
import org.bnjax3.noitacraft.spell.main_classes.Spell;
import org.bnjax3.noitacraft.spell.main_classes.SpellProperties;
import org.bnjax3.noitacraft.wand.CastingData;
import org.bnjax3.noitacraft.wand.SpellParser;

import java.util.ArrayList;

public class Sigma extends Spell {
    public Sigma(String name, SpellProperties projectileProperties) {
        super(name, projectileProperties);
    }

    @Override
    public void doWandShenanigans(SpellParser parser, ArrayList<Shot> shots, CastingData data, RefInt draws, RefInt recursion) {
        draws.pp();
        for (Spell spell : data.spells){
            if (spell instanceof ProjectileSpell && ((ProjectileSpell) spell).isStatic){
                shots.add(new Shot(spell));
            }
        }
    }

    @Override
    public boolean CostsDraw() {
        return true;
    }
}