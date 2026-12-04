package org.bnjax3.noitacraft.spell.spells.projectiles;


import net.minecraft.world.entity.EntityType;
import net.neoforged.neoforge.registries.DeferredHolder;
import org.bnjax3.noitacraft.entity.projectiles.EggProjectile;
import org.bnjax3.noitacraft.spell.main_classes.ProjectileProperties;
import org.bnjax3.noitacraft.spell.main_classes.ProjectileSpell;
import org.bnjax3.noitacraft.spell.main_classes.TriggerSpell;

public class HollowEgg extends TriggerSpell {

    public HollowEgg(String name, DeferredHolder<EntityType<?>, EntityType<EggProjectile>> projectileRegistryObject, ProjectileProperties projectileProperties) {
        super(name, projectileRegistryObject, projectileProperties);
    }

    public HollowEgg(String name, ProjectileSpell spell, int count) {
        super(name, spell, count);
    }

    public HollowEgg(ProjectileSpell spell) {
        super(spell);
    }


}
