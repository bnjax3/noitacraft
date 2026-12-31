package org.bnjax3.noitacraft.spell.main_classes;

public class MulticastSpell extends Spell{
    private final int draws;

    public MulticastSpell(String name, int mana, int draws) {
        super(name, mana);
        this.type = Type.MULTICAST;
        this.draws = draws;
    }
    public MulticastSpell(String name, int mana, int draws, float spread) {
        super(name, new SpellProperties().setSpread(spread).setManaDrain(mana));
        this.type = Type.MULTICAST;
        this.draws = draws;
    }

    @Override
    public boolean CostsDraw() {
        return true;
    }

    public int getDraws() {
        return draws;
    }
}
