package org.bnjax3.noitacraft.spell.main_classes;

import net.minecraft.world.entity.EntityType;
import net.neoforged.neoforge.registries.DeferredHolder;
import org.bnjax3.noitacraft.spell.projectile.MagicProjectile;

public class StaticSpell extends ProjectileSpell {

    public StaticSpell(String name, DeferredHolder<EntityType<?>, ? extends EntityType<? extends MagicProjectile>> projectileRegistryObject, ProjectileProperties projectileProperties) {
        super(name, projectileRegistryObject, projectileProperties.setSpeed(0));
    }

    public StaticSpell(String name, int manaDrain, DeferredHolder<EntityType<?>, ? extends EntityType<? extends MagicProjectile>> projectileRegistryObject, ProjectileProperties projectileProperties) {
        super(name, manaDrain, projectileRegistryObject, projectileProperties.setSpeed(0));
    }

}
