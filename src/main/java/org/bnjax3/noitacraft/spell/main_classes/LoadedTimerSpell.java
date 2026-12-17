package org.bnjax3.noitacraft.spell.main_classes;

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

public class LoadedTimerSpell<T extends TimerSpell> extends ProjectileSpell {
    private final T spell;
    public final SpellGroup payload;
    public boolean shot;
    public int timer;

    public LoadedTimerSpell(@NotNull T spell, @NotNull SpellGroup payload) {
        super(spell.name, spell.projectile.projectileRegistryObject, spell.projectile.projectileProperties);
        this.spell = spell;
        this.payload = payload;
        timer = spell.timerLifetime;
        shot = false;
    }

    @Override
    public void ExecuteOnCast(SpellGroup spellGroup, Entity entity, Level world, Vec3 position, Vec3 rotation) {
        Shoot(spellGroup, entity, world, position, rotation);
    }

    @Override
    public void Shoot(SpellGroup spellGroup, Entity owner, Level world, Vec3 position, Vec3 DirVector) {
        spell.projectile.Shoot(spellGroup, owner, world, position, DirVector);
    }

    @Override
    public void ExecuteOnHit(MagicProjectile magicProjectile, HitResult rayTraceResult) {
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
    public void OnProjectileTickUnshared(MagicProjectile projectile) {
        // if i throw away my shot, is this how they'll remember me?
        Debug.print("Proj Tick : ", timer);
        if (timer < 1 && !shot){
            CastPayload(projectile);
        } else {
            timer--;
        }
        spell.projectile.OnProjectileTickUnshared(projectile);
    }

    @Override
    public boolean hasPayload() {
        // System.out.println(payload);
        return !payload.isEmpty();
    }

    public void CastPayload(MagicProjectile projectile) {
        Debug.print("Cast Payload");
        if (shot){
            return;
        }
        payload.Cast(projectile.getOwner(), projectile.getCommandSenderWorld(), projectile.position(), projectile.getDeltaMovement().normalize());
        shot = true;
    }

    @Override
    public boolean grabsPayload() {
        return true;
    }
}
