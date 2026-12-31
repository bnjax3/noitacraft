package org.bnjax3.noitacraft.spell.main_classes;

import org.bnjax3.noitacraft.wand.SpellGroup;

public class Shot {
    public final Spell spell;
    private SpellGroup payload; // empty si no hay
    public static final Shot EMPTY = new Shot(Spell.EMPTY);

    public Shot(Spell spell) {
        this.spell = spell;
        this.payload = SpellGroup.EMPTY;
    }

    public void setPayload(SpellGroup payload) {
        this.payload = payload;
    }

    public SpellGroup getPayload(){
        return this.payload;
    }

    public boolean hasPayload() {
        return !(payload.isEmpty() || payload == null );
    }

    @Override
    public String toString() {
        return "{" + spell.name + ", " + payload + "}";
    }
}