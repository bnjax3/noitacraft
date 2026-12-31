package org.bnjax3.noitacraft.spell.spells.other;

import org.bnjax3.noitacraft.other.RefInt;
import org.bnjax3.noitacraft.spell.main_classes.Shot;
import org.bnjax3.noitacraft.spell.main_classes.Spell;
import org.bnjax3.noitacraft.spell.main_classes.SpellProperties;
import org.bnjax3.noitacraft.wand.CastingData;
import org.bnjax3.noitacraft.wand.SpellParser;

import java.util.ArrayList;

// NO ESTOY ATADO A NINGUN SUEÑO YA
public class RechargeWandSpell extends Spell {
    public RechargeWandSpell(String name, SpellProperties projectileProperties) {
        super(name, projectileProperties);
    }

    // todo: no anda (?)
    @Override
    public void doWandShenanigans(SpellParser parser, ArrayList<Shot> shots, CastingData data, RefInt draws, RefInt recursion) {
        // actually debrowned
        parser.reachedEnd = true;
        draws.value = 0;
    }

    @Override
    public boolean CostsDraw() {
        return true;
    }
}
