package org.bnjax3.noitacraft.spell.spells.projectiles;


import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.bnjax3.noitacraft.entity.projectiles.EggProjectile;
import org.bnjax3.noitacraft.spell.main_classes.ProjectileSpell;
import org.bnjax3.noitacraft.spell.main_classes.TriggerSpell;
import org.bnjax3.noitacraft.wand.SpellGroup;

@SuppressWarnings("unchecked")
public class HollowEgg extends TriggerSpell {

    public HollowEgg(ProjectileSpell projectileSpell, int count) {
        super(projectileSpell.name, projectileSpell.projectileRegistryObject, projectileSpell.projectileProperties, count);
    }
    @Override
    public void Shoot(SpellGroup spellGroup, Entity owner, Level world, Vec3 position, Vec3 DirVector) {
        EggProjectile projectile = new EggProjectile((EntityType<EggProjectile>) this.projectile.projectileRegistryObject.get(), position, world, this.projectile);
        projectile.setSpellGroup(spellGroup);
        projectile.setOwner(owner);

        Vec3 spreadedRot = applySpread(DirVector, spellGroup.getSpellProperties().getSpread() + this.getSpread());
        projectile.shoot(spreadedRot.x, spreadedRot.y, spreadedRot.z, this.getSpeed() * spellGroup.getSpellProperties().getSpeedMult(), 0);
        world.addFreshEntity(projectile);
    }
}
