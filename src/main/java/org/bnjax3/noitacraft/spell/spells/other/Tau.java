package org.bnjax3.noitacraft.spell.spells.other;

import org.bnjax3.noitacraft.item.WandItem;
import org.bnjax3.noitacraft.other.RefInt;
import org.bnjax3.noitacraft.spell.main_classes.*;
import org.bnjax3.noitacraft.wand.CastingData;
import org.bnjax3.noitacraft.wand.SpellGroup;
import org.bnjax3.noitacraft.wand.SpellParser;

import java.util.ArrayList;

public class Tau extends CopySpell {
    public Tau(String name, SpellProperties projectileProperties) {
        super(name, projectileProperties);
    }

    @Override
    public void doWandShenanigans(SpellParser parser, ArrayList<Shot> shots, CastingData data, RefInt draws, RefInt recursion) {
        // doesnt wrap YYYIIIIPEEEE
        // larpea de copia 1, evalua, se queda con el spellgroup de 1 draw y hace lo mismo con el otro creo
        Spell[] nextSpells = getNext2Spells(parser.index + 1, data.spells);
        SpellParser copyParser = new SpellParser(parser.index);
        for (int i = 0; i < 2; i++){
            // esto me suena que funcionaria CREO y SUEÑO
            data.spells[parser.index] = nextSpells[i];
            if (nextSpells[i].isRecursive()) recursion.pp();
            SpellGroup spellGroupCopy = WandItem.nextGroup(copyParser, data, new RefInt(1), recursion);
            shots.addAll(spellGroupCopy.shots);
        }
    }

    private Spell[] getNext2Spells(int index, Spell[] spells){
        SpellParser copyParser = new SpellParser(index);
        Spell[] toreturn = new Spell[2];
        while (!copyParser.reachedEnd){
            Spell spell = copyParser.nextSpell(spells);
            if (spell != EMPTY){
                if (toreturn[0] == null){
                    toreturn[0] = spells[copyParser.index];
                } else if (toreturn[1] == null) {
                    toreturn[1] = spells[copyParser.index];
                } else {
                    break;
                }
            }
        }
        return toreturn;
    }
}
