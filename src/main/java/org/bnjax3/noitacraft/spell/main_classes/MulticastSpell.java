package org.bnjax3.noitacraft.spell.main_classes;

public class MulticastSpell extends ModifierSpell{
    private final int draws;
    public MulticastSpell(String name, int draws, SpellProperties spellProperties) {
        super(name, spellProperties);
        this.draws = draws;
    }
    public MulticastSpell(String name, int mana, int draws) {
        super(name, mana);
        this.draws = draws;
    }
    public MulticastSpell(String name, int mana, int draws, float spread) {
        super(name, new SpellProperties().setSpread(spread).setManaDrain(mana));
        this.draws = draws;
    }

    @Override
    public boolean CountsToCast() {
        return true;
    }

    public int getDraws() {
        return draws;
    }
}
