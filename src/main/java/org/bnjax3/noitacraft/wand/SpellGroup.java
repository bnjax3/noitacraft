package org.bnjax3.noitacraft.wand;


import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.bnjax3.noitacraft.other.Debug;
import org.bnjax3.noitacraft.spell.main_classes.*;

import java.util.ArrayList;

@SuppressWarnings("unused")
public class SpellGroup {
    public ArrayList<Shot> shots;
    private SpellProperties spellProperties;
    public static final SpellGroup EMPTY = new SpellGroup(new ArrayList<>(), new SpellProperties());

    public SpellGroup(ArrayList<Shot> spells) {
        shots = spells;
        spellProperties = null;
    }

    public SpellGroup(ArrayList<Shot> spells, Wand wand) {
        shots = spells;
        spellProperties = new SpellProperties(wand);
    }

    public SpellGroup(ArrayList<Shot> spells, SpellProperties spellProperties) {
        shots = spells;
        this.spellProperties = spellProperties;
        for (Shot shot : shots){
            shot.spell.Modify(this);
        }
    }

    public void Cast(Entity entity, Level world, Vec3 position, Vec3 dir, boolean castByHand){
        // listen and learn; a schizofrenic is talking
        for (Shot shot : shots){
            shot.spell.Modify(this);
        }
        for (Shot shot : shots){
            Debug.print("Clases en spellgroup : " + shot.spell.getClass().getName() + " from " + shot.spell.name + " payload " + shot.hasPayload());
            if (shot.spell instanceof ProjectileSpell && castByHand) {
                position = position.add(dir.scale(((ProjectileSpell) shot.spell).getDistPlayerFactor()));
            }
            if (shot.spell.grabsPayload()) {
                ((ProjectileSpell) shot.spell).Cast(this, entity, world, position, dir, shot.getPayload());
            } else {
                shot.spell.Cast(this, entity, world, position, dir);
            }
        }
    }

    public void Cast(Entity entity, Level world, Vec3 position, Vec3 viewVector){
        this.Cast(entity, world, position, viewVector, false);
    }

    public int AmountOfSpells(){
            int count = 0;
            for (Shot shot : this.shots){
                if (shot.spell != Spell.EMPTY){
                    count++;
                    if (shot.hasPayload()) count += shot.getPayload().AmountOfSpells();
                }
            }
            return count;
        }

    @Override
    public String toString() {
        return shots.toString();
    }

    public boolean isEmpty() {
        // if (this == EMPTY) return true;
        for (Shot shot : shots){
            if (shot.spell != Spell.EMPTY){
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
