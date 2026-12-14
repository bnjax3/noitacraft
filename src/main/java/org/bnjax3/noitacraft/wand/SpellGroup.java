package org.bnjax3.noitacraft.wand;


import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.bnjax3.noitacraft.spell.main_classes.*;

import java.util.ArrayList;

public class SpellGroup {
    public ArrayList<Spell> Spells;
    private SpellProperties spellProperties;
    public static final SpellGroup EMPTY = new SpellGroup(new ArrayList<>(), new SpellProperties());

    public SpellGroup(ArrayList<Spell> spells, Wand wand) {
        Spells = spells;
        spellProperties = new SpellProperties(wand);
        for (Spell spell : Spells){
            spell.Modify(this);
        }
    }

    public SpellGroup(ArrayList<Spell> spells, SpellProperties spellProperties) {
        Spells = spells;
        this.spellProperties = spellProperties;
        for (Spell spell : Spells){
            spell.Modify(this);
        }
    }

    public void Cast(Entity entity, Level world, Vec3 position, Vec3 viewVector, boolean castByHand){
        for (Spell spell : Spells){
            spell.Modify(this);
        }
        for (Spell spell : Spells){
            if (spell instanceof ProjectileSpell && castByHand) {
                spell.Cast(this, entity, world,
                    // i think viewvector is always unit so it works this way
                    position.add(viewVector.scale(((ProjectileSpell) spell).getDistPlayerFactor())), viewVector);
            } else {
                spell.Cast(this, entity, world, position, viewVector);
            }
        }
    }

    public void Cast(Entity entity, Level world, Vec3 position, Vec3 viewVector){
        this.Cast(entity, world, position, viewVector, false);
    }

    public int AmountOfSpells(){
            int count = 0;
            for (Spell spell : this.Spells){
                if (spell != null){
                    count++;
                    if (spell.hasPayload()){
                        if (spell instanceof LoadedTimerSpell){
                            count += ((LoadedTimerSpell) spell).payload.AmountOfSpells();
                        } else if (spell instanceof LoadedTriggerSpell) {
                            count += ((LoadedTriggerSpell) spell).payload.AmountOfSpells();
                        }
                    }
                }
            }
            return count;
        }

    @Override
    public String toString() {
        return "SpellGroup{ " +
                "Spells =" + Spells +
                " }";
    }

    public void append(Spell spell){
        Spells.add(spell);
    }

    public boolean isEmpty() {
        for (Spell spell : Spells){
            if (spell != null){
                return false;
            }
        }
        return true;
    }

    public SpellProperties getSpellProperties() {
        return spellProperties;
    }

    public void setSpellProperties(SpellProperties spellProperties) {
        this.spellProperties = spellProperties;
    }
    
}
