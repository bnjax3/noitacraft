package org.bnjax3.noitacraft.spell.spells.projectiles;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.bnjax3.noitacraft.entity.projectiles.LongDistanceCastProjectile;
import org.bnjax3.noitacraft.other.Debug;
import org.bnjax3.noitacraft.spell.main_classes.ProjectileSpell;
import org.bnjax3.noitacraft.spell.main_classes.TimerSpell;
import org.bnjax3.noitacraft.wand.SpellGroup;

@SuppressWarnings("unchecked")
public class LongDistCast extends TimerSpell {
    public LongDistCast(ProjectileSpell projectile, int count, int timerLifetime) {
        super(projectile.name, projectile.projectileRegistryObject, projectile.projectileProperties, count, timerLifetime);
    }

    @Override
    public void Shoot(SpellGroup spellGroup, Entity owner, Level world, Vec3 position, Vec3 DirVector) {
        if (world.isClientSide){
            return;
        }
        LongDistanceCastProjectile projectile = new LongDistanceCastProjectile((EntityType<LongDistanceCastProjectile>) this.projectile.projectileRegistryObject.get(), world, this);
        projectile.setPos(position);
        projectile.setSpellGroup(spellGroup);
        projectile.setOwner(owner);
        Vec3 spreadedRot = this.projectile.ApplySpread(DirVector, spellGroup.getSpellProperties().getSpread() + this.getSpread());
        projectile.shoot(spreadedRot.x, spreadedRot.y, spreadedRot.z, getSpeed() * spellGroup.getSpellProperties().getSpeedMult(), 0);
        Debug.print("Spawning: " + projectile.getClass().getName());
        Debug.print("Entity type: " + projectile.getType());
        world.addFreshEntity(projectile);
    }
}
