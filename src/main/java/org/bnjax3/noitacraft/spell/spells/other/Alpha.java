package org.bnjax3.noitacraft.spell.spells.other;

import org.bnjax3.noitacraft.other.RefInt;
import org.bnjax3.noitacraft.spell.main_classes.Shot;
import org.bnjax3.noitacraft.spell.main_classes.SpellProperties;
import org.bnjax3.noitacraft.wand.CastingData;
import org.bnjax3.noitacraft.wand.SpellParser;

import java.util.ArrayList;

public class Alpha extends CopySpell {
    public Alpha(String name, SpellProperties projectileProperties) {
        super(name, projectileProperties);
    }

    @Override
    public void doWandShenanigans(SpellParser parser, ArrayList<Shot> shots, CastingData data, RefInt draws, RefInt recursion) {
        Shot shot = new Shot(data.spells[0]);
        if (!parser.discard.isEmpty()){
            shot = new Shot(data.spells[parser.discard.getFirst()]);
        }
        if (shot.spell.isRecursive()) recursion.pp();
        shot.spell.doWandShenanigans(parser, shots, data, draws, recursion);
        shots.add(shot);
    }
}
