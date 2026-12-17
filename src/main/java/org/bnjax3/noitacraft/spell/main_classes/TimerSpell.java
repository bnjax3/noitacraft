package org.bnjax3.noitacraft.spell.main_classes;

import net.minecraft.world.entity.EntityType;
import net.neoforged.neoforge.registries.DeferredHolder;
import org.bnjax3.noitacraft.spell.projectile.MagicProjectile;

@SuppressWarnings("unused")
public class TimerSpell extends TriggerSpell {
    public final int timerLifetime;

    public TimerSpell(ProjectileSpell projectile, int timerLifetime) {
        super(projectile.name + "_timer", projectile, 1);
        this.timerLifetime = timerLifetime;
    }

    public TimerSpell(ProjectileSpell projectile, int count, int timerLifetime) {
        super(projectile.name + "_timer", projectile, count);
        this.timerLifetime = timerLifetime;
    }

    public TimerSpell(String string, ProjectileSpell projectile, int count, int timerLifetime) {
        super(string, projectile, count);
        this.timerLifetime = timerLifetime;
    }

    public TimerSpell(String name, DeferredHolder<EntityType<?>, ? extends EntityType<? extends MagicProjectile>> projectileRegistryObject,
                      ProjectileProperties projectileProperties, int count, int timerLifetime) {
        super(name, projectileRegistryObject, projectileProperties, count);
        this.timerLifetime = timerLifetime;
    }
}