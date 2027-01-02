package org.bnjax3.noitacraft.spell.spells.other;

import org.bnjax3.noitacraft.other.RefInt;
import org.bnjax3.noitacraft.spell.main_classes.Shot;
import org.bnjax3.noitacraft.spell.main_classes.Spell;
import org.bnjax3.noitacraft.spell.main_classes.SpellProperties;
import org.bnjax3.noitacraft.wand.CastingData;
import org.bnjax3.noitacraft.wand.SpellParser;

import java.util.ArrayList;

// for spells that steal other spells (like greek letters)
public abstract class CopySpell extends Spell {
    public CopySpell(String name, SpellProperties projectileProperties) {
        super(name, projectileProperties);
    }

    @Override
    public boolean CostsDraw() {
        return true;
    }

    @Override
    public boolean isRecursive() {
        return true;
    }

}
