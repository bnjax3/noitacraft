package org.bnjax3.noitacraft.entity.projectiles;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import org.bnjax3.noitacraft.other.Debug;
import org.bnjax3.noitacraft.spell.projectile.MagicProjectile;

public class LongDistanceCastProjectile extends MagicProjectile {
    public LongDistanceCastProjectile(EntityType<? extends MagicProjectile> entityType, Level world) {
        super(entityType, world);
    }

    @Override
    public boolean blockCollision() {
        Debug.print("Called Block Collision for proj");
        return false;
    }

    @Override
    public boolean entityCollision() {
        Debug.print("Called ENtity Collision for proj");
        return false;
    }
}
