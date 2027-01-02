package org.bnjax3.noitacraft.spell.main_classes;

import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.registries.DeferredHolder;
import org.bnjax3.noitacraft.damageSources.DamageSources;
import org.bnjax3.noitacraft.spell.projectile.MagicProjectile;
import org.bnjax3.noitacraft.wand.SpellGroup;

import javax.annotation.Nullable;

import static org.bnjax3.noitacraft.other.Mather.ApplySpread;

@SuppressWarnings("unused")
public class ProjectileSpell extends Spell {
    public final DeferredHolder<EntityType<?>, ? extends EntityType<? extends MagicProjectile>> projectileRegistryObject;
    public final ProjectileProperties baseStats;
    public TriggerType triggerType = TriggerType.NONE;
    public int payloadDraws = 0;
    public int timerLifetime = 0;
    public boolean isStatic = false;

    public ProjectileSpell(String name, DeferredHolder<EntityType<?>, ? extends EntityType<? extends MagicProjectile>>  projectileRegistryObject, ProjectileProperties projectileProperties) {
        super(name);
        type = Type.PROJECTILE;
        this.projectileRegistryObject = projectileRegistryObject;
        this.baseStats = projectileProperties;
    }

    public ProjectileSpell(String name, ProjectileSpell projectileSpell){
        super(name, projectileSpell.properties);
        type = Type.PROJECTILE;
        this.projectileRegistryObject = projectileSpell.projectileRegistryObject;
        this.baseStats = projectileSpell.baseStats;
    }

    public ProjectileSpell(String name, int manaDrain, DeferredHolder<EntityType<?>, ? extends EntityType<? extends MagicProjectile>> projectileRegistryObject, ProjectileProperties projectileProperties) {
        super(name, manaDrain);
        type = Type.PROJECTILE;
        this.projectileRegistryObject = projectileRegistryObject;
        this.baseStats = projectileProperties;
    }

    public ProjectileSpell(String name, DeferredHolder<EntityType<?>, ? extends EntityType<? extends MagicProjectile>> projectileRegistryObject,
                           ProjectileProperties projectileProperties, Type spellType) {
        super(name);
        this.projectileRegistryObject = projectileRegistryObject;
        this.baseStats = projectileProperties;
        type = spellType;
    }

    public ProjectileSpell copyOf(ProjectileSpell spell) {
        return new ProjectileSpell(spell.name, spell.projectileRegistryObject, spell.baseStats, spell.type);
    }

    public ProjectileSpell setTrigger(int payloadDraws){
        this.payloadDraws = payloadDraws;
        this.triggerType = TriggerType.TRIGGER;
        return this;
    }

    public ProjectileSpell setTimer(int payloadDraws, int timerLifetime){
        this.payloadDraws = payloadDraws;
        this.triggerType = TriggerType.TIMER;
        return this;
    }

    public ProjectileSpell setExpiration(int payloadDraws){
        this.payloadDraws = payloadDraws;
        this.triggerType = TriggerType.EXPIRATION;
        return this;
    }

    public ProjectileSpell setStatic(){
        this.type = Type.STATIC;
        this.isStatic = true;
        return this;
    }

    public void Cast(SpellGroup spellGroup, Entity entity, Level world, Vec3 position, Vec3 rotation, SpellGroup payload){
        Shoot(spellGroup, entity, world, position, rotation, payload);
    }

    @Override
    public void Cast(SpellGroup spellGroup, Entity entity, Level world, Vec3 position, Vec3 rotation) {
        this.Cast(spellGroup, entity, world, position, rotation, SpellGroup.EMPTY);
    }

    public void Shoot(SpellGroup group, Entity owner, Level world, Vec3 position, Vec3 dir) {
        this.Shoot(group, owner, world, position, dir, SpellGroup.EMPTY);
    }

    public void Shoot(SpellGroup group, Entity owner, Level level, Vec3 position, Vec3 dir, SpellGroup payload) {
        MagicProjectile projectile = projectileRegistryObject.get().create(level);
        if (projectile == null) return;
        projectile.spell = this;
        projectile.setPos(position);
        projectile.setSpellGroup(group);
        projectile.setOwner(owner);
        if (payload != SpellGroup.EMPTY) projectile.setPayload(payload);
        Vec3 spread = ApplySpread(dir, group.getSpellProperties().getSpread() + getSpread());
        projectile.shoot(spread.x, spread.y, spread.z, getSpeed() * group.getSpellProperties().getSpeedMult(), 0);
        level.addFreshEntity(projectile);
    }

    public void ExecuteOnHit(MagicProjectile magicProjectile, HitResult rayTraceResult){
        if (rayTraceResult instanceof BlockHitResult){
            magicProjectile.discard();
        }
    }

    /**
     * this function is executed by only this projectile every tick
     */
    public void OnProjectileTickUnshared(MagicProjectile projectile) {
        if (isStatic){
            projectile.setDeltaMovement(Vec3.ZERO);
        }
    }

    // "me costo tanto pensar y escribir esto que no lo quiero borrar"
    // amar es dejar ir


    @Override
    public boolean grabsPayload() {
        return this.triggerType != TriggerType.NONE;
    }

    public float getSpeed() {
        return this.baseStats.getSpeed();
    }

    public Spell setSpeed(float speed) {
        this.baseStats.setSpeed(speed);
        return this;
    }

    public float getCritChance() {
        return this.baseStats.getCritChance();
    }

    public Spell setCritChance(float critChance) {
        this.baseStats.setCritChance(critChance);
        return this;
    }

    public float getDamage() {
        return this.baseStats.getDamage();
    }

    public Spell setDamage(float damage) {
        this.baseStats.setDamage(damage);
        return this;
    }

    public int getProjectileLifetime() {
        return this.baseStats.getLifetime();
    }

    public Spell setProjectileLifetime(int lifetime) {
        this.baseStats.setLifetime(lifetime);
        return this;
    }

    public boolean isFriendlyFire() {
        return this.baseStats.isFriendlyFire();
    }

    public Spell setFriendlyFire(boolean friendlyFire) {
        this.baseStats.setFriendlyFire(friendlyFire);
        return this;
    }

    public int getProjectileBounces() {
        return this.baseStats.getBounces();
    }

    public Spell setProjectileBounces(int bounces) {
        this.baseStats.setBounces(bounces);
        return this;
    }

    public float getGravity() {
        return this.baseStats.getGravity();
    }

    public Spell setGravity(float gravity) {
        this.baseStats.setGravity(gravity);
        return this;
    }

    public float getDistPlayerFactor() {
        return baseStats.getDistPlayerFactor();
    }

    public ProjectileSpell setDistPlayerFactor(float distPlayerFactor) {
        baseStats.setDistPlayerFactor(distPlayerFactor);
        return this;
    }

    @Override
    public boolean CostsDraw() {
        return true;
    }

    /**
     * Sets the flag for if the projectile should bounce if it hits an entity
     * */
    public boolean bounceOnEntity(MagicProjectile projectile, HitResult hitResult){
        return true;
    }

    public DamageSource getDamageSource(MagicProjectile projectile, @Nullable Entity owner){
        return DamageSources.genericSpell(projectile, owner);
    }
}

