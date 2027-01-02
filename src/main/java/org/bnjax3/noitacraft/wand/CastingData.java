package org.bnjax3.noitacraft.wand;

import net.minecraft.world.entity.LivingEntity;
import org.bnjax3.noitacraft.spell.main_classes.Spell;
import org.bnjax3.noitacraft.spell.main_classes.SpellProperties;

// la idea es que casting data sea mutable pero siempre el mismo para un solo agrupado de spells
public class CastingData {
    public int mana;
    // the full list of spells in the wand
    public final Spell[] spells;
    public final SpellProperties baseWandProperties;
    public LivingEntity livingEntity;
    public int draws;
    public int recursionLevel = 1;

    public CastingData(Spell[] spells, SpellProperties baseWandProperties, LivingEntity livingEntity, int mana, int draws){
        this.spells = spells;
        this.mana = mana;
        this.baseWandProperties = baseWandProperties;
        this.livingEntity = livingEntity;
        this.draws = draws;
    }

    public CastingData(Spell[] spells, SpellProperties baseWandProperties, LivingEntity livingEntity, int mana, int draws, int recursionLevel){
        this.spells = spells;
        this.mana = mana;
        this.baseWandProperties = baseWandProperties;
        this.livingEntity = livingEntity;
        this.draws = draws;
        this.recursionLevel = recursionLevel;
    }

    public CastingData copyOf(){
        return new CastingData(spells, baseWandProperties, livingEntity, mana, draws, recursionLevel);
    }

    public CastingData setMana(int mana) {
        this.mana = mana;
        return this;
    }

    public CastingData setLivingEntity(LivingEntity livingEntity) {
        this.livingEntity = livingEntity;
        return this;
    }

    public CastingData setDraws(int draws) {
        this.draws = draws;
        return this;
    }

    public CastingData setRecursionLevel(int recursionLevel) {
        this.recursionLevel = recursionLevel;
        return this;
    }
}
