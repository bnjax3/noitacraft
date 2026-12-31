package org.bnjax3.noitacraft.spell.spells.other;

import org.bnjax3.noitacraft.spell.main_classes.Spell;
import org.bnjax3.noitacraft.spell.main_classes.SpellProperties;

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
