package org.bnjax3.noitacraft.spell.main_classes;

import net.neoforged.neoforge.registries.DeferredHolder;
import org.bnjax3.noitacraft.spell.projectile.MagicProjectile;

public class PayloadSpell extends ProjectileSpell{
    public final int count;

    public PayloadSpell(String name, DeferredHolder<net.minecraft.world.entity.EntityType<?>, ? extends net.minecraft.world.entity.EntityType<? extends MagicProjectile>> projectileRegistryObject, ProjectileProperties projectileProperties, int count){
        super(name, projectileRegistryObject, projectileProperties);
        this.count = count;
    }
    public PayloadSpell(String name, DeferredHolder<net.minecraft.world.entity.EntityType<?>, ? extends net.minecraft.world.entity.EntityType<? extends MagicProjectile>> projectileRegistryObject, ProjectileProperties projectileProperties) {
        this(name, projectileRegistryObject, projectileProperties, 1);
    }


    @Override
    public String toString() {
        return "PayloadSpell "  + super.toString() + " {" +
                ", count=" + count +
                '}';

    }
}