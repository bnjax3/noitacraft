package org.bnjax3.noitacraft.spell.main_classes;

import net.minecraft.util.Mth;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.registries.DeferredHolder;
import org.bnjax3.noitacraft.damageSources.DamageSources;
import org.bnjax3.noitacraft.other.Mather;
import org.bnjax3.noitacraft.spell.projectile.MagicProjectile;
import org.bnjax3.noitacraft.wand.SpellGroup;

import java.util.Random;
import javax.annotation.Nullable;

@SuppressWarnings("unused")
public abstract class ProjectileSpell extends Spell {

    private float distPlayerFactor = 0.5f;
    public final DeferredHolder<EntityType<?>, ? extends EntityType<? extends MagicProjectile>> projectileRegistryObject;
    public final ProjectileProperties projectileProperties;
    public ProjectileSpell(String name, DeferredHolder<EntityType<?>, ? extends EntityType<? extends MagicProjectile>>  projectileRegistryObject, ProjectileProperties projectileProperties) {
        super(name);
        this.projectileRegistryObject = projectileRegistryObject;
        this.projectileProperties = projectileProperties;
    }
    public ProjectileSpell(String name, int manaDrain, DeferredHolder<EntityType<?>, ? extends EntityType<? extends MagicProjectile>>  projectileRegistryObject, ProjectileProperties projectileProperties) {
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

    public void Shoot(SpellGroup spellGroup, Entity owner, Level world, Vec3 position, Vec3 DirVector){
        if (!world.isClientSide) {
            position.add(DirVector.scale(this.distPlayerFactor));
            MagicProjectile projectile = new MagicProjectile(projectileRegistryObject.get(), position, world, this);
            projectile.setSpellGroup(spellGroup);
            projectile.setOwner(owner);

            Vec3 spreadedRot = applySpread(DirVector, spellGroup.getSpellProperties().getSpread() + this.getSpread());
            projectile.shoot(spreadedRot.x, spreadedRot.y, spreadedRot.z, this.getSpeed() * spellGroup.getSpellProperties().getSpeedMult(), 0);
            world.addFreshEntity(projectile);
        }
    }

    public Vec3 applySpread(Vec3 dir, float spread){
        // dir vector is guaranteed to be unit i think
        float radSpread = (float) (Math.max(spread, 0) * Mather.DegToRad);
        // la idea es pensar un circulo aleatorio donde radSpread es el radio que va a ser multiplicado por un numero de 0 a 1
        // y el angulo va a ir de 0 a 2pi
        return coneSpread(dir, spread);
    }

    private Vec3 coneSpread(Vec3 dir, float spread){
        float a = Mather.RANDOM.nextFloat() * Mth.TWO_PI;
        // maldita trigonometria no entiendo ni mrd
        // la idea es hacer un cono de diametro spread
        float cosTheta = 1.0F - Mather.RANDOM.nextFloat() * (1.0F - Mth.cos(spread / 2f * Mth.DEG_TO_RAD));
        float sinTheta = Mth.sqrt(1.0F - cosTheta * cosTheta);

        // el ternario es por el caso muuuuy improbable de que sean paralelos los cross product y de 0
        // y se cague encima el juego (hairy ball teorem strikes again?)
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

    /*
        me costo tanto pensar y escribir esto que no lo quiero borrar
        // construct a vector of angles with a vector of dimensions
        Vector3d rotVector = new Vector3d(Mather.atan2(dirVector.y, dirVector.z), Mather.atan2(dirVector.x, dirVector.z), Mather.atan2(dirVector.y, dirVector.x));
        // apply the spread to the rotation vector  (so that it doesnt affect speed too)
        double nrx = rotVector.x + (2 * random.nextDouble() - 1) * radSpread;
        double nry = rotVector.y + (2 * random.nextDouble() - 1) * radSpread;
        double nrz = rotVector.z + (2 * random.nextDouble() - 1) * radSpread;
        // calculate new unit vector from the rotations
        double vx = Math.sin(nry) * Math.cos(nrz);
        double vy = Math.sin(nrx) * Math.sin(nrz);
        double vz = Math.cos(nry) * Math.cos(nrx);
        */



    public void ExecuteOnHit(MagicProjectile magicProjectile, HitResult rayTraceResult){
        if (rayTraceResult instanceof BlockHitResult){
            magicProjectile.remove(Entity.RemovalReason.KILLED);
        }
    }

    public void ExecuteOnProjectileTickUnshared(MagicProjectile projectile) {
        // same as executeOnProjectileTick but only applied to the projectile of the spell, not the spell group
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

    /**
     * Sets the flag for if the projectile should bounce if it hits an entity
     * */
    public boolean bounceOnEntity(MagicProjectile projectile, HitResult hitResult){
        return true;
    }

    public DamageSource getDamageSource(MagicProjectile projectile, @Nullable Entity owner){
        // this can be overriden to change damage source of projectile
        return DamageSources.genericSpell(projectile, owner);
    }
}

