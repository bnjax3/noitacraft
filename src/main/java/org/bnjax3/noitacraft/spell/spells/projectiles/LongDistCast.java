package org.bnjax3.noitacraft.spell.spells.projectiles;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.registries.DeferredHolder;
import org.bnjax3.noitacraft.entity.projectiles.LongDistanceCastProjectile;
import org.bnjax3.noitacraft.other.Debug;
import org.bnjax3.noitacraft.spell.main_classes.ProjectileProperties;
import org.bnjax3.noitacraft.spell.main_classes.ProjectileSpell;
import org.bnjax3.noitacraft.spell.main_classes.Type;
import org.bnjax3.noitacraft.spell.projectile.MagicProjectile;
import org.bnjax3.noitacraft.wand.SpellGroup;

import static org.bnjax3.noitacraft.other.Mather.ApplySpread;

@SuppressWarnings("unchecked")
public class LongDistCast extends ProjectileSpell {
    public LongDistCast(String name, DeferredHolder<EntityType<?>, ? extends EntityType<? extends MagicProjectile>> projectileRegistryObject, ProjectileProperties projectileProperties) {
        super(name, projectileRegistryObject, projectileProperties, Type.UTILITY);
    }

    @Override
    public void Shoot(SpellGroup spellGroup, Entity owner, Level world, Vec3 position, Vec3 DirVector) {
        if (world.isClientSide){
            return;
        }
        LongDistanceCastProjectile projectile = new LongDistanceCastProjectile((EntityType<LongDistanceCastProjectile>) this.projectileRegistryObject.get(), world, this);
        projectile.setPos(position);
        projectile.setSpellGroup(spellGroup);
        projectile.setOwner(owner);
        Vec3 spreadedRot = ApplySpread(DirVector, spellGroup.getSpellProperties().getSpread() + this.getSpread());
        projectile.shoot(spreadedRot.x, spreadedRot.y, spreadedRot.z, getSpeed() * spellGroup.getSpellProperties().getSpeedMult(), 0);
        Debug.print("Spawning: " + projectile.getClass().getName());
        Debug.print("Entity type: " + projectile.getType());
        world.addFreshEntity(projectile);
    }

    @Override
    public ProjectileSpell copyOf(ProjectileSpell spell) {
        return new LongDistCast(spell.name, spell.projectileRegistryObject, spell.baseStats);
    }
}
