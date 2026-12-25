package org.bnjax3.noitacraft.spell.spells.projectiles;


import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.registries.DeferredHolder;
import org.bnjax3.noitacraft.entity.projectiles.SawbladeProjectile;
import org.bnjax3.noitacraft.spell.main_classes.ProjectileProperties;
import org.bnjax3.noitacraft.spell.main_classes.ProjectileSpell;
import org.bnjax3.noitacraft.spell.projectile.MagicProjectile;
import org.bnjax3.noitacraft.wand.SpellGroup;

import static org.bnjax3.noitacraft.other.Mather.ApplySpread;

public class Sawblade extends ProjectileSpell {
    public Sawblade(String name, int manaDrain, DeferredHolder<net.minecraft.world.entity.EntityType<?>, net.minecraft.world.entity.EntityType<SawbladeProjectile>> projectileRegistryObject, ProjectileProperties projectileProperties) {
        super(name, manaDrain, projectileRegistryObject, projectileProperties);
    }

    @Override
    public void Shoot(SpellGroup spellGroup, Entity owner, Level world, Vec3 position, Vec3 DirVector) {
        SawbladeProjectile projectile = new SawbladeProjectile((EntityType<SawbladeProjectile>) projectileRegistryObject.get(), position, world, this);
        projectile.setWaterInertia(0.9f);
        projectile.setSpellGroup(spellGroup);
        projectile.setOwner(owner);

        Vec3 spreadedRot = ApplySpread(DirVector, spellGroup.getSpellProperties().getSpread() + this.getSpread());
        projectile.shoot(spreadedRot.x, spreadedRot.y, spreadedRot.z, this.getSpeed() * spellGroup.getSpellProperties().getSpeedMult(), 0);
        world.addFreshEntity(projectile);
    }

    @Override
    public boolean bounceOnEntity(MagicProjectile projectile, HitResult hitResult) {
        return false;
    }

    @Override
    public void OnProjectileTickUnshared(MagicProjectile projectile) {
        Vec3 iMov = ((SawbladeProjectile) projectile).getInitialMovement();
        // hopefully shaving off the sqr makes it not lag
        // not that it lags but im scared regardless
        if (projectile.getDeltaMovement().lengthSqr() < iMov.lengthSqr() * 2 && projectile.getTicksAlive() > 15) {
            projectile.setDeltaMovement(projectile.getDeltaMovement().add(iMov.scale(-0.05f)));
        }
        super.OnProjectileTickUnshared(projectile);
    }
}
