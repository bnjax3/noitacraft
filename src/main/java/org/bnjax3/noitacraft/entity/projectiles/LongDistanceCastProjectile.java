package org.bnjax3.noitacraft.entity.projectiles;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import org.bnjax3.noitacraft.spell.projectile.MagicProjectile;
import org.bnjax3.noitacraft.spell.spells.projectiles.LongDistCast;

public class LongDistanceCastProjectile extends MagicProjectile {

    public LongDistanceCastProjectile(EntityType<LongDistanceCastProjectile> entityType, Level world) {
        super(entityType,world);
    }
    public LongDistanceCastProjectile(EntityType<LongDistanceCastProjectile> entityType, Level world, LongDistCast spell) {
        this(entityType, world);
        this.spell = spell;
        // para que no se use el metodo de la super que es una cagada
    }

    @Override
    public boolean blockCollision() {
        return false;
    }

    @Override
    public boolean entityCollision() {
        return false;
    }
}
