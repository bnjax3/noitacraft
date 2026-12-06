package org.bnjax3.noitacraft.spell.main_classes;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import org.bnjax3.noitacraft.spell.projectile.MagicProjectile;
import org.bnjax3.noitacraft.wand.SpellGroup;

public class LoadedTriggerSpell extends TriggerSpell {
    public final SpellGroup payload;

    public LoadedTriggerSpell(TriggerSpell spell, SpellGroup payload) {
        super(spell.name, spell.projectileRegistryObject, spell.projectileProperties, spell.count);
        this.payload = payload;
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
    public boolean hasPayload() {
        // System.out.println(payload);
        return (payload != null  && !payload.isEmpty());
    }

    public void CastPayload(MagicProjectile projectile){
        if (payload == null) {
            System.out.println("Payload is null");
            return;
        }
        payload.Cast(projectile.getOwner(), projectile.level(), projectile.position(), projectile.getDeltaMovement().normalize());
    }

    @Override
    public String toString() {
        return "LoadedTimerSpell: { " +
                "PAYLOAD: "+ this.payload +
                "}";
    }
}
