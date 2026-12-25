package org.bnjax3.noitacraft.spell.spells.projectiles;


import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.registries.DeferredHolder;
import org.bnjax3.noitacraft.entity.projectiles.EggProjectile;
import org.bnjax3.noitacraft.spell.main_classes.ProjectileProperties;
import org.bnjax3.noitacraft.spell.main_classes.ProjectileSpell;
import org.bnjax3.noitacraft.spell.projectile.MagicProjectile;
import org.bnjax3.noitacraft.wand.SpellGroup;

import static org.bnjax3.noitacraft.other.Mather.ApplySpread;

@SuppressWarnings("unchecked")
public class HollowEgg extends ProjectileSpell {
    public HollowEgg(String name, DeferredHolder<EntityType<?>, ? extends EntityType<? extends MagicProjectile>> projectileRegistryObject, ProjectileProperties projectileProperties) {
        super(name, projectileRegistryObject, projectileProperties);
    }

    @Override
    public void Shoot(SpellGroup spellGroup, Entity owner, Level world, Vec3 position, Vec3 DirVector) {
        EggProjectile projectile = new EggProjectile((EntityType<EggProjectile>) this.projectileRegistryObject.get(), position, world, this);
        projectile.setSpellGroup(spellGroup);
        projectile.setOwner(owner);

        Vec3 spreadedRot = ApplySpread(DirVector, spellGroup.getSpellProperties().getSpread() + this.getSpread());
        projectile.shoot(spreadedRot.x, spreadedRot.y, spreadedRot.z, this.getSpeed() * spellGroup.getSpellProperties().getSpeedMult(), 0);
        world.addFreshEntity(projectile);
    }
}
