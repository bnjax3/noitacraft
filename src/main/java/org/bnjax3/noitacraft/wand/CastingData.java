package org.bnjax3.noitacraft.wand;

import net.minecraft.world.entity.LivingEntity;
import org.bnjax3.noitacraft.spell.main_classes.Spell;

// la idea es que casting data sea mutable pero siempre el mismo para un solo agrupado de spells
public class CastingData {
    public int mana;
    // the full list of spells in the wand
    public final Spell[] spells;
    public LivingEntity livingEntity;

    public CastingData(Spell[] spells, int mana, LivingEntity livingEntity){
        this.spells = spells;
        this.mana = mana;
        this.livingEntity = livingEntity;
    }

    public CastingData copyOf(){
        return new CastingData(spells, mana, livingEntity);
    }
}
