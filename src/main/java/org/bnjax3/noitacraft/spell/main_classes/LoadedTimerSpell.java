package org.bnjax3.noitacraft.spell.main_classes;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import org.bnjax3.noitacraft.spell.projectile.MagicProjectile;
import org.bnjax3.noitacraft.wand.SpellGroup;

public class LoadedTimerSpell extends TimerSpell {
    public final SpellGroup payload;
    public boolean shot;
    public int timer;

    public LoadedTimerSpell(TimerSpell spell, SpellGroup payload) {
        super(spell.name, spell.projectileRegistryObject, spell.projectileProperties, spell.count, spell.getProjectileLifetime());
        this.payload = payload;
        shot = false;
        timer = spell.timerLifetime;
    }

    @Override
    public void ExecuteOnHit(MagicProjectile magicProjectile, HitResult rayTraceResult) {
        if (rayTraceResult instanceof BlockHitResult){
            // fixed
            magicProjectile.bouncePoint(((BlockHitResult) rayTraceResult).getDirection().getNormal());
            CastPayload(magicProjectile);
            magicProjectile.remove(Entity.RemovalReason.KILLED);
        }
        if (rayTraceResult instanceof EntityHitResult){
            CastPayload(magicProjectile);
            magicProjectile.remove(Entity.RemovalReason.KILLED);
        }
    }

    @Override
    public void ExecuteOnProjectileTickUnshared(MagicProjectile projectile) {
        if (timer == 0){
            CastPayload(projectile);
        } else {
            timer--;
        }
        super.ExecuteOnProjectileTickUnshared(projectile);
    }

    @Override
    public boolean hasPayload() {
        // System.out.println(payload);
        return (payload != null  && !payload.isEmpty());
    }

    public void CastPayload(MagicProjectile projectile) {
        if (payload == null) {
            return;
        }
        if (shot){
            return;
        }
        payload.Cast(projectile.getOwner(), projectile.getCommandSenderWorld(), projectile.position(), projectile.getDeltaMovement().normalize());
        shot = true;
    }

    @Override
    public String toString() {
        return "LoadedTimerSpell: { " +
                "PAYLOAD: "+ this.payload +
                "}";
    }
}
