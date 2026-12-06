package org.bnjax3.noitacraft.spell.projectile;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Vec3i;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.*;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.bnjax3.noitacraft.other.Mather;
import org.bnjax3.noitacraft.registry.Blocks;
import org.bnjax3.noitacraft.spell.main_classes.ProjectileSpell;
import org.bnjax3.noitacraft.spell.main_classes.Spell;
import org.bnjax3.noitacraft.registry.Spells;
import org.bnjax3.noitacraft.wand.SpellGroup;
import org.jetbrains.annotations.NotNull;

import javax.annotation.Nullable;
import java.util.List;
import java.util.Random;
import java.util.UUID;

@SuppressWarnings("SuspiciousNameCombination")
public class MagicProjectile extends Projectile {
    public ProjectileSpell Spell;
    private int bouncesLeft;
    private int lifetimeLeft;
    private float gravity;
    private float waterInertia;
    private float knockback;
    private SoundEvent soundEvent;
    @Nullable
    private List<UUID> piercingIgnore;
    public SpellGroup spellGroup;

    public MagicProjectile(EntityType<? extends MagicProjectile> entityType, Level world){
        super(entityType, world);
        Spell = Spells.DEFAULT_SPELL;
        // para que no se use el metodo de la super que es una cagada
        this.setNoGravity(true);
    }
    public MagicProjectile(EntityType<? extends MagicProjectile> entityType, Level world, ProjectileSpell spell) {
        this(entityType, world);
        Spell = spell;
    }

    public MagicProjectile(EntityType<? extends MagicProjectile> entityType, double x, double y, double z, Level world, ProjectileSpell spell) {
        this(entityType, world, spell);
        this.setPos(x,y,z);
    }
    public MagicProjectile(EntityType<? extends MagicProjectile> entityType, Vec3 vector3d, Level world, ProjectileSpell spell) {
        this(entityType, world, spell);
        this.setPos(vector3d.x, vector3d.y, vector3d.z);
    }

    public MagicProjectile(EntityType<? extends MagicProjectile> entityType, LivingEntity shooter, Level world, ProjectileSpell spell) {
        this(entityType,shooter.getX(), shooter.getEyeY() - (double)0.1F, shooter.getZ(), world, spell);
        this.setOwner(shooter);
    }

    @Override
    public void tick() {
        super.tick();
        Vec3 dMov = this.getDeltaMovement();
        // FROM ABSTRACTARROW ============================
        if (this.xRotO == 0.0F && this.yRotO == 0.0F) {
            double d0 = dMov.horizontalDistance();
            this.setYRot((float)(Mth.atan2(dMov.x, dMov.z) * Mather.RadToDeg));
            this.setXRot((float)(Mth.atan2(dMov.y, d0) * Mather.RadToDeg));
            this.yRotO = this.getYRot();
            this.xRotO = this.getXRot();
        }

        BlockPos blockpos = this.blockPosition();
        BlockState blockstate = this.level().getBlockState(blockpos);
        if (!blockstate.isAir()) {
            VoxelShape voxelshape = blockstate.getCollisionShape(this.level(), blockpos);
            if (!voxelshape.isEmpty()) {
                Vec3 vec31 = this.position();

                for(AABB aabb : voxelshape.toAabbs()) {
                    if (aabb.move(blockpos).contains(vec31)) {
                        break;
                    }
                }
            }
        }
        // COLLISION DETECTION
        // how much i must move (preserved in loop)
        Vec3 diff = this.getDeltaMovement();
        while (!this.isRemoved()) {
            Vec3 pos = this.position();
            Vec3 nextTickPos = pos.add(diff);
            BlockHitResult blockHitResult = this.level().clip(new ClipContext(pos, nextTickPos, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, this));
            EntityHitResult entityHitResult = this.findHitEntity(pos, nextTickPos);
            if (blockHitResult.getType() == HitResult.Type.MISS && (entityHitResult == null || entityHitResult.getType() == HitResult.Type.MISS)){
                // if both miss break the loop and proceed with the movement
                moveWithDelta(pos, diff);
                break;
            } else if (entityHitResult == null || blockHitResult.getLocation().distanceTo(pos) < entityHitResult.getLocation().distanceTo(pos)) {
                // block case
                Vec3 hitLoc = blockHitResult.getLocation();
                this.setPos(hitLoc);
                // bounce processing
                if (bouncesLeft < 1){
                    onHitBlock(blockHitResult);
                    break;
                }
                onBounceBlock(blockHitResult);
                bouncePoint((blockHitResult).getDirection().getNormal());
                diff = hitLoc.subtract(diff);
                bouncesLeft--;
            } else {
                // entity case
                Vec3 hitLoc = entityHitResult.getLocation();
                this.setPos(hitLoc);
                if (!Spell.bounceOnEntity(this, entityHitResult) || bouncesLeft < 1){
                    this.onHitEntity(entityHitResult);
                    break;
                }
                // bounce processing
                onBounceEntity(entityHitResult);
                // find closest face of collsion box
                AABB box = entityHitResult.getEntity().getBoundingBox();
                double dx = Mather.minAbsDiff(hitLoc.x, box.minX, box.maxX);
                double dy = Mather.minAbsDiff(hitLoc.y, box.minY, box.maxY);
                double dz = Mather.minAbsDiff(hitLoc.z, box.minZ, box.maxZ);
                Vec3i dir;
                if (dx < dy) {
                    dir = dx < dz ? new Vec3i(1,0,0) : new Vec3i(0,0,1);
                } else {
                    dir = dy < dz ? new Vec3i(0,1,0) : new Vec3i(0,0,1);
                }
                bouncePoint(dir);
                diff = hitLoc.subtract(diff);
                bouncesLeft--;
            }
            // creo que SIEMPRE que se quede sin movimiento para el tick y haya chocado es cero
            // creo que no hace falta y es RIGGERLICIOUS (por el if del doble miss)
            if (diff.x == 0 && diff.y == 0 && diff.z == 0){
                break;
            }
        }
        // do gravity
        this.setDeltaMovement(dMov.x, dMov.y - (double)this.gravity, dMov.z);

        this.checkInsideBlocks();
        Spell.ExecuteOnProjectileTickUnshared(this);
        doTickFunctionalities();
        // REMOVE IF LIFETIME IS OVER
        if (lifetimeLeft <= 0){
            Player playerEntity = (Player) getOwner();
            Spell.ExecuteOnDespawn(playerEntity, level(), this);
            System.out.println("oh me estan despawneando");
            this.discard();
            return;
        }
        lifetimeLeft--;
    }

    private void doTickFunctionalities() {
        if (spellGroup != null) {
            for (Spell spell : spellGroup.Spells) {
                // System.out.println(spell);
                if (spell != null) {
                    spell.ExecuteOnProjectileTick(this);
                }
            }
        }
    }

    @Override
    public void onHitEntity(EntityHitResult hitEntity) {
        Entity entity = hitEntity.getEntity();
        Entity owner = this.getOwner();
        DamageSource damagesource;
        float damage;
        float critChance;
        Random random1 = new Random();
        float crit = random1.nextFloat();

        if (level().isClientSide){ return;}

        if (spellGroup != null) {
            damage = this.Spell.getDamage() + this.spellGroup.getSpellProperties().getDamageBonus();
            critChance = (this.Spell.getCritChance() + this.spellGroup.getSpellProperties().getCritChanceBonus()) / 100;

        } else {
            damage = this.Spell.getDamage();
            critChance = this.Spell.getCritChance() / 100;
        }
        if (crit <= critChance){
            damage *= 5 * Math.max(1,critChance);

        }

        damagesource = this.Spell.getDamageSource(this, owner);
        if (owner instanceof LivingEntity) {
            ((LivingEntity)owner).setLastHurtMob(entity);
        }

        boolean isOwner = entity == owner && (!this.spellGroup.getSpellProperties().isFriendlyFire() && !this.Spell.isFriendlyFire());
        boolean enderman = entity.getType() == EntityType.ENDERMAN;
        int remainingFireTicks = entity.getRemainingFireTicks();
        if (this.isOnFire() && !enderman) {
            entity.setRemainingFireTicks(100);
        }

        if (!isOwner && entity.hurt(damagesource, damage)) {
            entity.invulnerableTime = 0;
            // eviscerate the enderman
            // not just the endermen, but the enderwomen and the enderchildren too
            if (enderman && getDeltaMovement().length() < 5) {
                return;
            }

            if (entity instanceof LivingEntity livingentity) {
                this.doKnockback(livingentity, damagesource);
                this.doPostHurtEffects(livingentity);
            }

            this.playSound(this.getHitGroundSoundEvent(), 1.0F, 1.2F / (this.random.nextFloat() * 0.2F + 0.9F));
            if (this.spellGroup.getSpellProperties().getPierces() <= 0) {
                this.discard();
            }
        } else {
            entity.setRemainingFireTicks(remainingFireTicks);
            this.setDeltaMovement(this.getDeltaMovement().scale(-0.1D));
            this.setYRot(getYRot() + 180.0F);
            this.yRotO += 180.0F;
        }
        Spell.ExecuteOnHit( this, hitEntity);
        this.discard();
    }


    @Override
    protected void onHitBlock(@NotNull BlockHitResult hitBlock) {
        if (this.level().isClientSide) {
            return;
        }
        BlockState blockstate = level().getBlockState(hitBlock.getBlockPos());
        blockstate.onProjectileHit(level(), blockstate, hitBlock, this);
        this.setSoundEvent(SoundEvents.ARROW_HIT); // despues se reemplaza
        this.discard();
    }
    /**
     * Point in the direction perpendicular to the bounce
     * by opposing the axis that collided
     * */
    public void bouncePoint(Vec3i dir){
        // si no anda probablemente sea un problema de hitBlock.getDirection()
        Vec3 deltaMovement = getDeltaMovement();
        if (dir.get(Direction.Axis.X) != 0){
            setDeltaMovement(deltaMovement.x * -1, deltaMovement.y, deltaMovement.z);
        } else if (dir.get(Direction.Axis.Y) != 0){
            setDeltaMovement(deltaMovement.x, deltaMovement.y * -1, deltaMovement.z);
        } else if (dir.get(Direction.Axis.Z) != 0){
            setDeltaMovement(deltaMovement.x, deltaMovement.y, deltaMovement.z * -1);
        }
        else {
            System.out.println("Guatafak esto no deberia pasar");
        }
        // point towards delta movement
        float f = Mth.sqrt((float) deltaMovement.horizontalDistanceSqr());
        //noinspection SuspiciousNameCombination  your warningslop bores me
        setYRot((float) (Mth.atan2(deltaMovement.x, deltaMovement.z) * Mth.RAD_TO_DEG));
        setXRot((float) (Mth.atan2(deltaMovement.y, f) * Mth.RAD_TO_DEG));
        yRotO = getYRot();
        xRotO = getXRot();
    }

    public void onBounceEntity(EntityHitResult hitResult){

    }
    public  void onBounceBlock(BlockHitResult hitResult){

    }
    /** YOU MUST ALWAYS ASSIGN THIS TO THE PROJECTILE BEFORE SPAWNING ITT!1!!!
     * AND IF YOU DONT, THE GAME KILLS ITSELF
     * */
    public void setSpellGroup(SpellGroup spellGroup) {
        this.spellGroup = spellGroup;
        this.lifetimeLeft = Spell.getProjectileLifetime() + spellGroup.getSpellProperties().getLifetime();
        this.bouncesLeft = Spell.getProjectileBounces() + spellGroup.getSpellProperties().getBounces();
        this.gravity = Spell.getGravity();
        this.setKnockback(Spell.projectileProperties.getKnockback() + spellGroup.getSpellProperties().getKnockbackBonus());

        for (int i = 0; i < spellGroup.Spells.size(); i++){
            Spell spell = spellGroup.Spells.get(i);
            if (spell != null){
                spell.ModifyProjectileOnCast(this);
            }
        }
        System.out.println("Tick: " + this + " lifetime=" + lifetimeLeft);
    }

    @SuppressWarnings("Unused")
    protected void doKnockback(@NotNull LivingEntity entity, @NotNull DamageSource damageSource) {
        double d1 = Math.max(0.0, 1.0 - entity.getAttributeValue(Attributes.KNOCKBACK_RESISTANCE));
        Vec3 vec3 = this.getDeltaMovement().normalize().scale(knockback * 0.3f * d1);
        if (vec3.lengthSqr() > 0.0) {
            entity.push(vec3.x, vec3.y, vec3.z);
        }
    }

    public void moveWithDelta(Vec3 pos, Vec3 dMov){
        double x = dMov.x;
        double y = dMov.y;
        double z = dMov.z;
        double dx = this.getX() + x;
        double dy = this.getY() + y;
        double dz = this.getZ() + z;
        double horDist = dMov.horizontalDistance();
        // los que saben
        this.setYRot((float)(Mth.atan2(x, z) * Mather.RadToDeg));
        this.setXRot((float)(Mth.atan2(y, horDist) * (double)180.0F / (double)(float)Math.PI));
        this.setXRot(lerpRotation(this.xRotO, this.getXRot()));
        this.setYRot(lerpRotation(this.yRotO, this.getYRot()));
        if (this.isInWater()) {
            for(int j = 0; j < 4; ++j) {
                this.level().addParticle(ParticleTypes.BUBBLE, dx - x * (double)0.25F, dy - y * (double)0.25F, dz - z * (double)0.25F, x, y, z);
            }
            this.setDeltaMovement(dMov.scale(this.getWaterInertia()));
        }
        this.setPos(pos.add(dMov));
    }

    @Override
    public void addAdditionalSaveData(@NotNull CompoundTag compound) {
        // todo alta paja
        super.addAdditionalSaveData(compound);
        compound.putInt("lifetime", lifetimeLeft);
        compound.putInt("bounces", bouncesLeft);
    }

    @Override
    protected void readAdditionalSaveData(@NotNull CompoundTag compound) {
        // todo un pajoooon
        super.readAdditionalSaveData(compound);
    }

    @Override
    protected double getDefaultGravity() {
        return 0;
    }

    public int getTicksAlive(){
        return Spell.getProjectileLifetime() + spellGroup.getSpellProperties().getLifetime() - lifetimeLeft;
    }

    public float getKnockback(){
        return this.knockback;
    }

    public void setKnockback(float knockback){
        this.knockback = knockback;
    }

    public void setGravity(float gravity) {
        this.gravity = gravity;
    }

    public float getWaterInertia() {
        return waterInertia;
    }

    public void setWaterInertia(float waterInertia) {
        this.waterInertia = waterInertia;
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.@NotNull Builder builder) {

    }

    public void setSoundEvent(SoundEvent soundEvent) {
        this.soundEvent = soundEvent;
    }

    protected final SoundEvent getHitGroundSoundEvent() {
        return this.soundEvent;
    }

    @Nullable
    protected EntityHitResult findHitEntity(Vec3 startVec, Vec3 endVec) {
        return ProjectileUtil.getEntityHitResult( // inconsistent ahh hard wrapping
            this.level(), this, startVec, endVec, this.getBoundingBox().expandTowards(this.getDeltaMovement()).inflate(1.0F), this::canHitEntity);
    }

    protected void doPostHurtEffects(LivingEntity target) {
        // pos no mas
    }

    @Override
    public void lerpTo(double x, double y, double z, float yRot, float xRot, int steps) {
        this.setPos(x, y, z);
        this.setRot(yRot, xRot);
    }
}
