package org.bnjax3.noitacraft.spell.spells.projectiles;

import net.minecraft.core.particles.ParticleTypes;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.registries.DeferredHolder;
import org.bnjax3.noitacraft.entity.projectiles.BouncyBallProjectile;
import org.bnjax3.noitacraft.spell.main_classes.ProjectileProperties;
import org.bnjax3.noitacraft.spell.main_classes.ProjectileSpell;
import org.bnjax3.noitacraft.spell.projectile.MagicProjectile;
import org.bnjax3.noitacraft.wand.SpellGroup;

public class BouncyBall extends ProjectileSpell {

    public BouncyBall(String name, int manaDrain, DeferredHolder<EntityType<?>, ? extends EntityType<? extends MagicProjectile>> projectileRegistryObject, ProjectileProperties projectileProperties) {
        super(name, manaDrain, projectileRegistryObject, projectileProperties);
    }

    public BouncyBall setDeathParticle(){
        return this;
    }

    @Override
    public void Shoot(SpellGroup spellGroup, Entity owner, Level world, Vec3 position, Vec3 DirVector){
        BouncyBallProjectile projectile = new BouncyBallProjectile((EntityType<BouncyBallProjectile>) projectileRegistryObject.get(), position, world, this);
        projectile.setSpellGroup(spellGroup);
        projectile.setOwner(owner);

        Vec3 spreadedRot = applySpread(DirVector, spellGroup.getSpellProperties().getSpread() + this.getSpread());
        projectile.shoot(spreadedRot.x, spreadedRot.y, spreadedRot.z, this.getSpeed() * spellGroup.getSpellProperties().getSpeedMult(), 0);
        System.out.println("Pre-Shoot Rotation");
        System.out.println(spreadedRot);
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
}
