package org.bnjax3.noitacraft.spell.main_classes;

import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import org.bnjax3.noitacraft.other.Debug;
import org.bnjax3.noitacraft.spell.projectile.MagicProjectile;
import org.bnjax3.noitacraft.wand.SpellGroup;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class LoadedTriggerSpell<T extends TriggerSpell> implements IShootableSpell {
    public final T spell;
    public final SpellGroup payload;

    public LoadedTriggerSpell(@NotNull T spell, @NotNull SpellGroup payload) {
        super(spell.name, spell.projectile.projectileRegistryObject, spell.projectile.projectileProperties);
        this.spell = spell;
        this.payload = payload;
    }

    @Override
    public void Shoot(SpellGroup spellGroup, Entity owner, Level world, Vec3 position, Vec3 DirVector) {
        spell.projectile.Shoot(spellGroup, owner, world, position, DirVector);
    }

    @Override
    public boolean bounceOnEntity(MagicProjectile projectile, HitResult hitResult) {
        return false;
    }

    @Override
    public void ExecuteOnHit(MagicProjectile magicProjectile, HitResult rayTraceResult) {
        Debug.print("Cast Payload");
        if (rayTraceResult instanceof BlockHitResult){
            // fixed ithink
            magicProjectile.bounceAndPoint(((BlockHitResult) rayTraceResult).getDirection().getNormal());
            CastPayload(magicProjectile);
            magicProjectile.discard();
        }
        if (rayTraceResult instanceof EntityHitResult){
            CastPayload(magicProjectile);
            magicProjectile.discard();
        }
    }

    @Override
    public DamageSource getDamageSource(MagicProjectile projectile, @Nullable Entity owner) {
        return null;
    }

    @Override
    public void OnProjectileTickUnshared(MagicProjectile projectile) {

    }

    @Override
    public boolean hasPayload() {
        // System.out.println(payload);
        return !payload.isEmpty();
    }

    public void CastPayload(MagicProjectile projectile){
        payload.Cast(projectile.getOwner(), projectile.level(), projectile.position(), projectile.getDeltaMovement().normalize());
    }

    @Override
    public String toString() {
        return "LoadedTimerSpell: { " +
                "PAYLOAD: "+ this.payload +
                "}";
    }

    @Override
    public boolean grabsPayload() {
        return true;
    }
}
