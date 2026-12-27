package org.bnjax3.noitacraft.spell.spells.other;

import org.bnjax3.noitacraft.item.WandItem;
import org.bnjax3.noitacraft.spell.main_classes.Shot;
import org.bnjax3.noitacraft.spell.main_classes.Spell;
import org.bnjax3.noitacraft.spell.main_classes.SpellProperties;
import org.bnjax3.noitacraft.wand.SpellParser;

import java.util.ArrayList;

public class RechargeWandSpell extends Spell {
    public RechargeWandSpell(String name, SpellProperties projectileProperties) {
        super(name, projectileProperties);
    }

    // todo: no anda (?)
    @Override
    public void DoWandShenanigans(SpellParser parser, Spell[] spells, ArrayList<Shot> shots, WandItem wandItem) {
        // MEGA MARRON (esto deberia decirle al parser que ya tiene todos los spells de la varita y deje de hacer draws)
        for (int i = 0; i < spells.length; i++){
            parser.hand.add(i);
        }
    }

    @Override
    public boolean CostsDraw() {
        return true;
    }
}
