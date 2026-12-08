package org.bnjax3.noitacraft.spell.spells.projectiles;


import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.registries.DeferredHolder;
import org.bnjax3.noitacraft.entity.projectiles.SawbladeProjectile;
import org.bnjax3.noitacraft.spell.main_classes.ProjectileProperties;
import org.bnjax3.noitacraft.spell.main_classes.ProjectileSpell;
import org.bnjax3.noitacraft.spell.projectile.MagicProjectile;
import org.bnjax3.noitacraft.wand.SpellGroup;

public class Sawblade extends ProjectileSpell {
    public Sawblade(String name, int manaDrain, DeferredHolder<net.minecraft.world.entity.EntityType<?>, net.minecraft.world.entity.EntityType<SawbladeProjectile>> projectileRegistryObject, ProjectileProperties projectileProperties) {
        super(name, manaDrain, projectileRegistryObject, projectileProperties);
    }

    @Override
    public void Shoot(SpellGroup spellGroup, Entity owner, Level world, Vec3 position, Vec3 DirVector) {

    }

    @Override
    public boolean bounceOnEntity(MagicProjectile projectile, HitResult hitResult) {
        return false;
    }
}
