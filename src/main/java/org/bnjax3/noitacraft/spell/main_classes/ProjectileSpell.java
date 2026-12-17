package org.bnjax3.noitacraft.spell.main_classes;

import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.registries.DeferredHolder;
import org.bnjax3.noitacraft.other.Mather;
import org.bnjax3.noitacraft.spell.projectile.MagicProjectile;
import org.bnjax3.noitacraft.wand.SpellGroup;
import java.util.Random;

@SuppressWarnings("unused")
public class ProjectileSpell extends Spell {
    private float distPlayerFactor = 0.5f;
    public final DeferredHolder<EntityType<?>, ? extends EntityType<? extends MagicProjectile<?>>> projectileRegistryObject;
    public final ProjectileProperties projectileProperties;
    public ProjectileSpell(String name, DeferredHolder<EntityType<?>, ? extends EntityType<? extends MagicProjectile<?>>>  projectileRegistryObject, ProjectileProperties projectileProperties) {
        super(name);
        this.projectileRegistryObject = projectileRegistryObject;
        this.projectileProperties = projectileProperties;
    }
    public ProjectileSpell(String name, int manaDrain, DeferredHolder<EntityType<?>, ? extends EntityType<? extends MagicProjectile<?>>>  projectileRegistryObject, ProjectileProperties projectileProperties) {
        super(name, manaDrain);
        this.projectileRegistryObject = projectileRegistryObject;
        this.projectileProperties = projectileProperties;
    }

    @Override
    public boolean CountsToCast() {
        return true;
    }

    @Override
    public void ExecuteOnCast(SpellGroup spellGroup, Entity entity, Level world, Vec3 position, Vec3 rotation) {
        Shoot(spellGroup, entity, world, position, rotation);
    }

    /**
     * This must be implemented by ALL projectile spells with their own unique EntityType that is a child of MagicProjectile
     */
    public void Shoot(SpellGroup spellGroup, Entity owner, Level world, Vec3 position, Vec3 DirVector){
        /*
        if (world.isClientSide) {
            return;
        }
        MagicProjectile projectile = new MagicProjectile(projectileRegistryObject.get(), position, world, this);
        projectile.setSpellGroup(spellGroup);
        projectile.setOwner(owner);
        Vec3 spreadedRot = applySpread(DirVector, spellGroup.getSpellProperties().getSpread() + this.getSpread());
        projectile.shoot(spreadedRot.x, spreadedRot.y, spreadedRot.z, this.getSpeed() * spellGroup.getSpellProperties().getSpeedMult(), 0);
        world.addFreshEntity(projectile);
         */
    }

    public static Vec3 ApplySpread(Vec3 dir, float spread){
        // dir vector is guaranteed to be unit i think
        if (spread <= 0) {
            return dir;
        }
        float radSpread = (float) (Math.max(spread, 0) * Mather.DegToRad);
        // la idea es pensar un circulo aleatorio donde radSpread es el radio que va a ser multiplicado por un numero de 0 a 1
        // y el angulo va a ir de 0 a 2pi
        float a = Mather.RANDOM.nextFloat() * Mth.TWO_PI;
        // maldita trigonometria no entiendo ni mrd
        // la idea es hacer un cono de diametro spread
        float cosTheta = 1.0F - Mather.RANDOM.nextFloat() * (1.0F - Mth.cos(spread / 2f * Mth.DEG_TO_RAD));
        float sinTheta = Mth.sqrt(1.0F - cosTheta * cosTheta);

        // el ternario es por el caso muuuuy improbable de que sean paralelos los cross product y de 0
        // y se cague encima el juego (hairy ball teorem strikes again?) : no
        Vec3 right = dir.cross(Math.abs(dir.y) > 0.99f ? new Vec3(0, 0, 1) : new Vec3(0, 1, 0)).normalize();
        Vec3 up = right.cross(dir).normalize();

        return dir.scale(cosTheta)
            .add(right.scale(sinTheta * Mth.cos(a)))
            .add(up.scale(sinTheta * Mth.sin(a))).normalize();
    }

    private Vec3 gaussianSpread(Vec3 dir, float spread){
        float radSpread = (float) (Math.max(spread, 0) * Mather.DegToRad);
        Random random = new Random();
        double theta = Mather.atan2(dir.y, dir.x) + Math.clamp(random.nextGaussian() * 0.4D, -1, 1) * radSpread;
        double phi = Math.acos(dir.z) + Math.clamp(random.nextGaussian() * 0.4D, -1, 1) * radSpread;
        phi = Math.min(Math.PI, phi);
        return new Vec3(Math.sin(phi) * Math.cos(theta), Math.sin(phi) * Math.sin(theta), Math.cos(phi));
    }



    public float getSpeed() {
        return this.projectileProperties.getSpeed();
    }

    public Spell setSpeed(float speed) {
        this.projectileProperties.setSpeed(speed);
        return this;
    }

    public float getCritChance() {
        return this.projectileProperties.getCritChance();
    }

    public Spell setCritChance(float critChance) {
        this.projectileProperties.setCritChance(critChance);
        return this;
    }

    public float getDamage() {
        return this.projectileProperties.getDamage();
    }

    public Spell setDamage(float damage) {
        this.projectileProperties.setDamage(damage);
        return this;
    }

    public int getProjectileLifetime() {
        return this.projectileProperties.getLifetime();
    }

    public Spell setProjectileLifetime(int lifetime) {
        this.projectileProperties.setLifetime(lifetime);
        return this;
    }

    public boolean isFriendlyFire() {
        return this.projectileProperties.isFriendlyFire();
    }

    public Spell setFriendlyFire(boolean friendlyFire) {
        this.projectileProperties.setFriendlyFire(friendlyFire);
        return this;
    }

    public int getProjectileBounces() {
        return this.projectileProperties.getBounces();
    }

    public Spell setProjectileBounces(int bounces) {
        this.projectileProperties.setBounces(bounces);
        return this;
    }

    public float getGravity() {
        return this.projectileProperties.getGravity();
    }

    public Spell setGravity(float gravity) {
        this.projectileProperties.setGravity(gravity);
        return this;
    }

    public float getDistPlayerFactor() {
        return distPlayerFactor;
    }

    public ProjectileSpell setDistPlayerFactor(float distPlayerFactor) {
        this.distPlayerFactor = distPlayerFactor;
        return this;
    }

}

