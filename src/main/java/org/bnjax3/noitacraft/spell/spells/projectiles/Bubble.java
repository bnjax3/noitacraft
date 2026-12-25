package org.bnjax3.noitacraft.spell.spells.projectiles;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.registries.DeferredHolder;
import org.bnjax3.noitacraft.entity.projectiles.BubbleProjectile;
import org.bnjax3.noitacraft.spell.main_classes.ProjectileProperties;
import org.bnjax3.noitacraft.spell.main_classes.ProjectileSpell;
import org.bnjax3.noitacraft.wand.SpellGroup;

import static org.bnjax3.noitacraft.other.Mather.ApplySpread;

public class Bubble extends ProjectileSpell {
    public Bubble(String name, int manaDrain, DeferredHolder<net.minecraft.world.entity.EntityType<?>, net.minecraft.world.entity.EntityType<BubbleProjectile>> projectileRegistryObject, ProjectileProperties projectileProperties) {
        super(name, manaDrain, projectileRegistryObject, projectileProperties);
    }

    @Override
    public void Shoot(SpellGroup spellGroup, Entity owner, Level world, Vec3 position, Vec3 DirVector) {
        BubbleProjectile projectile = new BubbleProjectile((EntityType<BubbleProjectile>) projectileRegistryObject.get(), position, world, this);
        projectile.setSpellGroup(spellGroup);
        projectile.setOwner(owner);

        Vec3 spreadedRot = ApplySpread(DirVector, spellGroup.getSpellProperties().getSpread() + this.getSpread());
        projectile.shoot(spreadedRot.x, spreadedRot.y, spreadedRot.z, this.getSpeed() * spellGroup.getSpellProperties().getSpeedMult(), 0);
        world.addFreshEntity(projectile);
    }
}
