package org.bnjax3.noitacraft.spell.main_classes;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.registries.DeferredHolder;
import org.bnjax3.noitacraft.spell.projectile.MagicProjectile;
import org.bnjax3.noitacraft.wand.SpellGroup;

public class TriggerSpell extends Spell {
    public final ProjectileSpell projectile;
    public final int count;

    public TriggerSpell(ProjectileSpell projectile) {
        super(projectile.name + "_trigger");
        this.projectile = projectile;
        this.count = 1;
    }

    public TriggerSpell(ProjectileSpell projectile, int count) {
        super(projectile.name + "_trigger");
        this.projectile = projectile;
        this.count = count;
    }

    public TriggerSpell(String name, ProjectileSpell ps, int count) {
        super(name);
        projectile = ps;
        this.count = count;
    }

    public TriggerSpell(String name, DeferredHolder<EntityType<?>, ? extends EntityType<? extends MagicProjectile<?>>> projectileRegistryObject,
                      ProjectileProperties projectileProperties, int count) {
        super(name);
        this.projectile = new ProjectileSpell(name, projectileRegistryObject, projectileProperties);
        this.count = count;
    }

    public Vec3 applySpread(Vec3 dir, float spread){
        return ProjectileSpell.ApplySpread(dir, spread);
    }

    /**
     * Unique triggers/timers (meaning those who do not have a registered projectile that they use the behaviour of
     * for example Egg or LongDistanceCast or counter example Spark Bolt Trigger which uses the projectile behaviour of SparkBolt)
     * must override this method and implement it. See as an example other ProjectileSpell(s) which implement it
     */
    public void Shoot(SpellGroup spellGroup, Entity owner, Level world, Vec3 position, Vec3 DirVector) {
        projectile.Shoot(spellGroup, owner, world, position, DirVector);
    }

    @Override
    public String toString() {
        return "PayloadSpell "  + super.toString() + " {" +
                ", count=" + count +
                '}';

    }

    public float getSpeed() {
        return this.projectile.projectileProperties.getSpeed();
    }

    @Override
    public boolean grabsPayload() {
        return true;
    }

    @Override
    public boolean CountsToCast() {
        return true;
    }
}