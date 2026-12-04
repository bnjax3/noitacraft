package org.bnjax3.noitacraft.spell.main_classes;

import net.neoforged.neoforge.registries.DeferredHolder;
import org.bnjax3.noitacraft.spell.projectile.MagicProjectile;

public class TimerSpell extends PayloadSpell {
    public final int timerLifetime;

    public TimerSpell(String name, DeferredHolder<net.minecraft.world.entity.EntityType<?>, ? extends net.minecraft.world.entity.EntityType<? extends MagicProjectile>> projectileRegistryObject, ProjectileProperties projectileProperties, int count, int timerLifetime){
        super(name, projectileRegistryObject, projectileProperties, count);
        this.timerLifetime = timerLifetime;

    }
    public TimerSpell(String name, DeferredHolder<net.minecraft.world.entity.EntityType<?>, ? extends net.minecraft.world.entity.EntityType<? extends MagicProjectile>>  projectileRegistryObject, ProjectileProperties projectileProperties, int timerLifetime) {
        this(name, projectileRegistryObject, projectileProperties, 1, timerLifetime);
    }
    public TimerSpell(String name, DeferredHolder<net.minecraft.world.entity.EntityType<?>, ? extends net.minecraft.world.entity.EntityType<? extends MagicProjectile>>  projectileRegistryObject, ProjectileProperties projectileProperties) {
        this(name, projectileRegistryObject, projectileProperties, 1, projectileProperties.getLifetime());
    }

    public TimerSpell(ProjectileSpell spell, int timerLifetime){
        this(spell.name + "_timer", spell.projectileRegistryObject, spell.projectileProperties, timerLifetime);
    }

}