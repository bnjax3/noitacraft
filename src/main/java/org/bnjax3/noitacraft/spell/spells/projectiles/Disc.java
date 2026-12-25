package org.bnjax3.noitacraft.spell.spells.projectiles;


import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.registries.DeferredHolder;
import org.bnjax3.noitacraft.entity.projectiles.DiscProjectile;
import org.bnjax3.noitacraft.spell.main_classes.ProjectileProperties;
import org.bnjax3.noitacraft.spell.main_classes.ProjectileSpell;
import org.bnjax3.noitacraft.spell.projectile.MagicProjectile;
import org.bnjax3.noitacraft.wand.SpellGroup;

import static org.bnjax3.noitacraft.other.Mather.ApplySpread;

public class Disc extends ProjectileSpell {
    public Disc(String name, int manaDrain, DeferredHolder<net.minecraft.world.entity.EntityType<?>, net.minecraft.world.entity.EntityType<DiscProjectile>> projectileRegistryObject, ProjectileProperties projectileProperties) {
        super(name, manaDrain, projectileRegistryObject, projectileProperties);
    }

    @Override
    public void Shoot(SpellGroup spellGroup, Entity owner, Level world, Vec3 position, Vec3 DirVector){
        DiscProjectile projectile = new DiscProjectile((EntityType<DiscProjectile>) projectileRegistryObject.get(), position, world, this);
        projectile.setWaterInertia(0.85f);
        projectile.setSpellGroup(spellGroup);
        projectile.setOwner(owner);

        Vec3 spreadedRot = ApplySpread(DirVector, spellGroup.getSpellProperties().getSpread() + this.getSpread());
        projectile.shoot(spreadedRot.x, spreadedRot.y, spreadedRot.z, this.getSpeed() * spellGroup.getSpellProperties().getSpeedMult(), 0);
        world.addFreshEntity(projectile);
    }

    @Override
    public void ExecuteOnDeath(Player owner, Level level, MagicProjectile magicProjectile) {
        double x = magicProjectile.getX();
        double y = magicProjectile.getY();
        double z = magicProjectile.getZ();
        for(int i = 0; i < 4; ++i) {
            level.addParticle(ParticleTypes.CRIT, x, y, z, -x, -y + 0.2D, -z);
        }
        super.ExecuteOnDeath(owner, level, magicProjectile);
    }

    @Override
    public boolean bounceOnEntity(MagicProjectile projectile, HitResult hitResult) {
        return false;
    }
}
