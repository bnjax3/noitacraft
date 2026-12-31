package org.bnjax3.noitacraft.spell.spells.other;

import org.bnjax3.noitacraft.other.RefInt;
import org.bnjax3.noitacraft.spell.main_classes.Shot;
import org.bnjax3.noitacraft.spell.main_classes.SpellProperties;
import org.bnjax3.noitacraft.wand.CastingData;
import org.bnjax3.noitacraft.wand.SpellParser;

import java.util.ArrayList;

public class Gamma extends CopySpell{
    public Gamma(String name, SpellProperties projectileProperties) {
        super(name, projectileProperties);
    }

    @Override
    public void doWandShenanigans(SpellParser parser, ArrayList<Shot> shots, CastingData data, RefInt draws, RefInt recursion) {
        if (data.spells[data.spells.length - 1].isRecursive()) recursion.pp();
        Shot shot = new Shot(data.spells[data.spells.length - 1]);
        shot.spell.doWandShenanigans(parser, shots, data, draws, recursion);
        shots.add(shot);
    }
}
