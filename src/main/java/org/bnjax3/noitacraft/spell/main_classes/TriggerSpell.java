package org.bnjax3.noitacraft.spell.main_classes;

import net.minecraft.world.entity.EntityType;
import net.neoforged.neoforge.registries.DeferredHolder;
import org.bnjax3.noitacraft.spell.projectile.MagicProjectile;

public class TriggerSpell extends PayloadSpell {

    public TriggerSpell(String name, DeferredHolder<EntityType<?>, ? extends EntityType<? extends MagicProjectile>> projectileRegistryObject, ProjectileProperties projectileProperties, int count){
        super(name, projectileRegistryObject, projectileProperties, count);
    }
    public TriggerSpell(String name, DeferredHolder<EntityType<?>, ? extends EntityType<? extends MagicProjectile>>  projectileRegistryObject, ProjectileProperties projectileProperties) {
        this(name, projectileRegistryObject, projectileProperties, 1);
    }
    public TriggerSpell(String name, ProjectileSpell spell, int count){
        this(name, spell.projectileRegistryObject, spell.projectileProperties, count);
    }
    public TriggerSpell(ProjectileSpell spell){
        this(spell.name + "_trigger", spell.projectileRegistryObject, spell.projectileProperties, 1);
    }


}