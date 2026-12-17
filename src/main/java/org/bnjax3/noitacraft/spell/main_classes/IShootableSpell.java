package org.bnjax3.noitacraft.spell.main_classes;

import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import org.bnjax3.noitacraft.spell.projectile.MagicProjectile;
import org.bnjax3.noitacraft.wand.SpellGroup;

import javax.annotation.Nullable;

public interface IShootableSpell {
    void Shoot(SpellGroup spellGroup, Entity owner, Level world, Vec3 position, Vec3 DirVector);
    /**
     * Sets the flag for if the projectile should bounce if it hits an entity
     */
    boolean bounceOnEntity(MagicProjectile projectile, HitResult hitResult);

    void ExecuteOnHit(MagicProjectile magicProjectile, HitResult rayTraceResult);
    // if (rayTraceResult instanceof BlockHitResult){
    //            magicProjectile.discard();
    //        }
    DamageSource getDamageSource(MagicProjectile projectile, @Nullable Entity owner);
    // return DamageSources.genericSpell(projectile, owner);

    /**
     * this function is executed by only this projectile every tick
     */
    void OnProjectileTickUnshared(MagicProjectile projectile);
}
