package org.bnjax3.noitacraft.spell.projectile;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Vec3i;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.util.Mth;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.*;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.neoforged.neoforge.entity.IEntityWithComplexSpawn;
import org.bnjax3.noitacraft.other.Debug;
import org.bnjax3.noitacraft.other.Mather;
import org.bnjax3.noitacraft.spell.main_classes.ProjectileSpell;
import org.bnjax3.noitacraft.spell.main_classes.Shot;
import org.bnjax3.noitacraft.registry.Spells;
import org.bnjax3.noitacraft.spell.main_classes.TriggerType;
import org.bnjax3.noitacraft.wand.SpellGroup;
import org.jetbrains.annotations.NotNull;

import javax.annotation.Nullable;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@SuppressWarnings({"SuspiciousNameCombination", "unused"})
public class MagicProjectile extends Projectile implements IEntityWithComplexSpawn {
    public ProjectileSpell spell;
    protected static final EntityDataAccessor<Integer> BOUNCES = SynchedEntityData.defineId(MagicProjectile.class, EntityDataSerializers.INT);
    private int timerLifetime = 0;
    private int lifetimeLeft;
    private float gravity;
    private float waterInertia;
    private float knockback;
    private SoundEvent soundEvent;
    public final float aabbInflateFactor = 0.3f;

    private SpellGroup payload = SpellGroup.EMPTY;
    @Nullable private List<UUID> piercingIgnore;
    public @NotNull SpellGroup spellGroup;

    public MagicProjectile(EntityType<? extends MagicProjectile> entityType, Level world){
        super(entityType, world);
        this.setNoGravity(true);
        spell = Spells.DEFAULT_SPELL;
        spellGroup = SpellGroup.EMPTY;
    }
    public MagicProjectile(EntityType<? extends MagicProjectile> entityType, Level world, @NotNull ProjectileSpell spell) {
        this(entityType, world);
        if (spell.triggerType == TriggerType.TIMER) this.timerLifetime = spell.timerLifetime;
        this.spell = spell;
    }

    public MagicProjectile(EntityType<? extends MagicProjectile> entityType, double x, double y, double z, Level world, @NotNull ProjectileSpell spell) {
        this(entityType, world, spell);
        this.setPos(x,y,z);
    }
    public MagicProjectile(EntityType<? extends MagicProjectile> entityType, Vec3 vector3d, Level world, @NotNull ProjectileSpell spell) {
        this(entityType, world, spell);
        this.setPos(vector3d.x, vector3d.y, vector3d.z);
    }

    public MagicProjectile(EntityType<? extends MagicProjectile> entityType, LivingEntity shooter, Level world, @NotNull ProjectileSpell spell) {
        this(entityType,shooter.getX(), shooter.getEyeY() - (double)0.1F, shooter.getZ(), world, spell);
        this.setOwner(shooter);
    }


    // TODO BIEN SERIO PQ SINO ME OLVIDO  ya es hora de ponernos muy serios
    // 1- COLISIONES CON ENTIDADES NO FUNCIONAN CON PROYECTILES LENTOS O TRIGGERS POR ALGUNA RAZON (SE ME OCURE DMOV Y CLIP COMO CAUSANTE) -- cfeo que soluvcionado
    // 2- COLISIONES CON EL OWNER (PROJECTILE CHEQUEA LEFTOWNER, NO SE COMO SACARLO)
    // 3- Movimiento del jugador se tiene que sumar al movimiento del proyectil
    @Override
    public void tick() {
        super.tick();
        Vec3 dMov = this.getDeltaMovement();
        // ====================== FROM ABSTRACTARROW ============================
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
            boolean hitBlockFlag = blockHitResult.getType() != HitResult.Type.MISS && blockCollision();
            boolean hitEntityFlag = entityHitResult != null && entityCollision();
            Debug.print(Debug.dist(this.level()));
            Debug.print("Hit Results : ", hitBlockFlag, hitEntityFlag);
            Debug.print("Spell : " + this.spell.getClass().getName() + " from " + this.spell.name);
            if (!hitBlockFlag && !hitEntityFlag){
                // if both miss break the loop and proceed with the movement
                moveWithDelta(pos, diff);
                break;
            } else if (hitBlockFlag && ((!hitEntityFlag) || blockHitResult.getLocation().distanceToSqr(pos) < entityHitResult.getLocation().distanceToSqr(pos))) {
                Vec3 hitLoc = blockHitResult.getLocation();
                this.setPos(hitLoc);
                // bounce processing
                if (getBouncesLeft() < 1){
                    onHitBlock(blockHitResult);
                    break;
                }
                onBounceBlock(blockHitResult);
                diff = nextTickPos.subtract(hitLoc);
                diff = bounceDir(blockHitResult.getDirection().getNormal(), diff);
                bounceAndPoint(blockHitResult.getDirection().getNormal());
                setBouncesLeft(getBouncesLeft() - 1);
            } else {
                // entity case
                Vec3 hitLoc = entityHitResult.getLocation();
                this.setPos(hitLoc);
                if (!spell.bounceOnEntity(this, entityHitResult) || getBouncesLeft() < 1){
                    this.onHitEntity(entityHitResult);
                    break;
                }
                // bounce processing
                onBounceEntity(entityHitResult);
                this.setDeltaMovement(this.getDeltaMovement().scale(-1));
                // so that the projectile doesnt get stuck inside the entity and collides multiple times ig
                this.setPos(hitLoc.add(this.getDeltaMovement().normalize().scale(0.1f)));
                this.setYRot(getYRot() + 180.0F);
                this.yRotO += 180.0F;
                setBouncesLeft(getBouncesLeft() - 1);
            }
        }
        // do gravity
        dMov = getDeltaMovement();
        this.setDeltaMovement(dMov.x, dMov.y - (double)this.gravity, dMov.z);

        this.checkInsideBlocks();
        spell.OnProjectileTickUnshared(this);
        doTickFunctionalities();
        // REMOVE IF LIFETIME IS OVER
        if (!level().isClientSide && lifetimeLeft <= 0){
            Player playerEntity = (Player) getOwner();
            ExecuteOnDespawn(playerEntity, level());
            this.discard();
            return;
        }
        if (spell.triggerType == TriggerType.TIMER && !level().isClientSide && timerLifetime == 0 && !payload.isEmpty()){
            payload.Cast(this.getOwner(), this.level(), this.position(), this.getDeltaMovement().normalize());
        } else {
            timerLifetime--;
        }
        lifetimeLeft--;
    }

    private void ExecuteOnDespawn(Player playerEntity, Level level) {
        spell.ExecuteOnDespawn(playerEntity, level, this);
        if (spell.triggerType == TriggerType.EXPIRATION){
            payload.Cast(this.getOwner(), level, this.position(), this.getDeltaMovement().normalize());
            payload = SpellGroup.EMPTY;
        }
    }

    private void doTickFunctionalities() {
        for (Shot shot : spellGroup.shots) {
            // System.out.println(spell);
            shot.spell.OnProjectileTick(this);
        }
    }

    /**
     * Point in the direction perpendicular to the bounce
     * by opposing the axis that collided
     * */
    public Vec3 bounceDir(Vec3i dir, Vec3 dMov){
        if (dir.get(Direction.Axis.X) != 0){
            dMov = dMov.multiply(-1,1,1);
        } else if (dir.get(Direction.Axis.Y) != 0){
            dMov = dMov.multiply(1,-1,1);
        } else if (dir.get(Direction.Axis.Z) != 0){
            dMov = dMov.multiply(1,1,-1);
        }
        return dMov;
    }
    public Vec3 bounceDir(Vec3i dir){
        return this.bounceDir(dir, getDeltaMovement());
    }

    public void bounceAndPoint(Vec3i dir){
        this.setDeltaMovement(bounceDir(dir));
        this.pointTowards(getDeltaMovement());
    }

    public void pointTowards(Vec3 vec3){
        // point towards
        float f = Mth.sqrt((float) vec3.horizontalDistanceSqr());
        //noinspection SuspiciousNameCombination  your warningslop bores me
        setYRot((float) (Mth.atan2(vec3.x, vec3.z) * Mth.RAD_TO_DEG));
        setXRot((float) (Mth.atan2(vec3.y, f) * Mth.RAD_TO_DEG));
        yRotO = getYRot();
        xRotO = getXRot();
    }

    @Override
    public void onHitEntity(@NotNull EntityHitResult hitEntity) {
        this.damage(hitEntity);
        spell.ExecuteOnHit( this, hitEntity);
        if ((spell.triggerType == TriggerType.TRIGGER || spell.triggerType == TriggerType.TIMER) && payload != SpellGroup.EMPTY){
            Vec3 nDmov = this.getDeltaMovement().normalize();
            payload.Cast(this.getOwner(), this.level(), hitEntity.getLocation().subtract(nDmov.scale(0.2f)), nDmov);
            payload = SpellGroup.EMPTY;
        }
        this.discard();
    }


    @Override
    protected void onHitBlock(@NotNull BlockHitResult hitBlock) {
        if (this.level().isClientSide) {
            return;
        }
        BlockState blockstate = level().getBlockState(hitBlock.getBlockPos());
        blockstate.onProjectileHit(level(), blockstate, hitBlock, this);
        spell.ExecuteOnHit( this, hitBlock);
        if ((spell.triggerType == TriggerType.TRIGGER || spell.triggerType == TriggerType.TIMER) && payload != SpellGroup.EMPTY){
            bounceAndPoint(hitBlock.getDirection().getNormal());
            Vec3 nDmov = this.getDeltaMovement().normalize();
            payload.Cast(this.getOwner(), this.level(), hitBlock.getLocation().add(nDmov.scale(0.2f)), nDmov);
            payload = SpellGroup.EMPTY;
        }
        // this.setSoundEvent(SoundEvents.ARROW_HIT); // despues se reemplaza
        this.discard();
    }

    public void onBounceEntity(EntityHitResult hitResult){
        damage(hitResult);
    }
    public void onBounceBlock(BlockHitResult hitResult){}

    /** YOU MUST ALWAYS ASSIGN THIS TO THE PROJECTILE BEFORE SPAWNING ITT!1!!!
     * AND IF YOU DONT, THE GAME KILLS ITSELF
     * (i actually think i solved it?)
     * */
    public void setSpellGroup(SpellGroup spellGroup) {
        this.spellGroup = spellGroup;
        this.lifetimeLeft = spell.getProjectileLifetime() + spellGroup.getSpellProperties().getLifetime();
        setBouncesLeft(spell.getProjectileBounces() + spellGroup.getSpellProperties().getBounces());
        this.gravity = spell.getGravity();
        this.setKnockback(spell.baseStats.getKnockback() + spellGroup.getSpellProperties().getKnockbackBonus());

        for (Shot shot : spellGroup.shots) {
            spell.ModifyProjectileOnCast(this);
        }
    }

    @SuppressWarnings("Unused")
    protected void doKnockback(@NotNull LivingEntity entity, @NotNull DamageSource damageSource) {
        double d1 = Math.max(0.0, 1.0 - entity.getAttributeValue(Attributes.KNOCKBACK_RESISTANCE));
        Vec3 vec3 = this.getDeltaMovement().normalize().scale(knockback * 0.05f * d1);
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

    public void damage(@NotNull EntityHitResult hitResult){
        if (level().isClientSide){ return;}
        Entity entity = hitResult.getEntity();
        Entity owner = this.getOwner();
        DamageSource damagesource;
        float damage;
        float critChance;
        boolean friendlyFire;
        float crit = Mather.RANDOM.nextFloat();

        // todo: A veces el spellgroup es null?
        // puede ser un problema client side?
        damage = this.spell.getDamage() + this.spellGroup.getSpellProperties().getDamageBonus();
        critChance = (this.spell.getCritChance() + this.spellGroup.getSpellProperties().getCritChanceBonus()) / 100;
        friendlyFire = this.spellGroup.getSpellProperties().isFriendlyFire() || this.spell.isFriendlyFire();

        if (crit <= critChance){
            damage *= 5 * Math.max(1,critChance);
        }

        // todo: hacer que varios tipos de daño se puedan aplicar a un mismo proyectil...
        damagesource = this.spell.getDamageSource(this, owner);
        if (owner instanceof LivingEntity) {
            ((LivingEntity)owner).setLastHurtMob(entity);
        }
        boolean enderman = entity.getType() == EntityType.ENDERMAN;
        /*
        int remainingFireTicks = entity.getRemainingFireTicks();
        if (this.isOnFire() && !enderman) {
            entity.setRemainingFireTicks(100);
        }
        */
        if (!(entity == owner && !friendlyFire) && entity.hurt(damagesource, damage)) {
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
            // todo: poruqe MIERDA CRASHEA PLAYSOUND???
            // this.playSound(this.getHitGroundSoundEvent(), 1.0F, 1.2F / (this.random.nextFloat() * 0.2F + 0.9F));
            // todo: implementar penetracion y piercing
        } else {
            this.setDeltaMovement(this.getDeltaMovement().scale(-1));
            this.setYRot(getYRot() + 180.0F);
            this.yRotO += 180.0F;
        }
    }

    @Override
    public void shoot(double x, double y, double z, float velocity, float inaccuracy) {
        super.shoot(x, y, z, velocity,0);
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.@NotNull Builder builder) {
        builder.define(BOUNCES, 0);
    }

    @Override
    public void addAdditionalSaveData(@NotNull CompoundTag compound) {
        // todo alta paja
        super.addAdditionalSaveData(compound);
        compound.putInt("lifetime", lifetimeLeft);
    }

    @Override
    protected void readAdditionalSaveData(@NotNull CompoundTag compound) {
        // todo un pajoooon
        super.readAdditionalSaveData(compound);
    }

    public int getBouncesLeft() {
        return this.entityData.get(BOUNCES);
    }

    public void setBouncesLeft(int value) {
        this.entityData.set(BOUNCES, value);
    }

    @Override
    protected double getDefaultGravity() {
        return 0;
    }

    public int getTicksAlive(){
        return spell.getProjectileLifetime() + spellGroup.getSpellProperties().getLifetime() - lifetimeLeft;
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


    public void setSoundEvent(SoundEvent soundEvent) {
        this.soundEvent = soundEvent;
    }

    protected final SoundEvent getHitGroundSoundEvent() {
        return this.soundEvent;
    }

    // mojang and ALL employees with NO EXCEPTIONS
    // will be BRUTALLY executed for implementing this like shit in ProjectileUtils
    @Nullable
    protected EntityHitResult findHitEntity(Vec3 startVec, Vec3 endVec) {
        double d0 = Double.MAX_VALUE;
        Entity hitEntity = null;
        Vec3 hitLoc = null;
        AABB boundingBox = getBoundingBox().expandTowards(endVec.subtract(startVec)).inflate(1.0F);
        for (Entity entity : level().getEntities(this, boundingBox, this::canHitEntity)) {
            AABB aabb = entity.getBoundingBox().inflate(aabbInflateFactor);
            Optional<Vec3> optional = aabb.clip(startVec, endVec);
            if (aabb.intersects(this.getBoundingBox())) {
                return new EntityHitResult(entity, startVec);
            }
            if (optional.isPresent()) {
                double d1 = startVec.distanceToSqr(optional.get());
                if (d1 < d0) {
                    hitEntity = entity;
                    d0 = d1;
                    hitLoc = optional.get();
                }
            }
        }
        return hitEntity == null ? null : new EntityHitResult(hitEntity, hitLoc);
    }
    /*
    protected boolean canHitEntity(Entity target) {
        if (!target.canBeHitByProjectile()) {
            return false;
        } else {
            Entity owner = this.getOwner();
            return owner == null || !owner.isPassengerOfSameVehicle(target);
        }
    }
     */

    protected void doPostHurtEffects(LivingEntity target) {
        // pos no mas
    }

    @Override
    public void lerpTo(double x, double y, double z, float yRot, float xRot, int steps) {
        this.setPos(x, y, z);
        this.setRot(yRot, xRot);
    }

    @Override
    public void writeSpawnData(@NotNull RegistryFriendlyByteBuf buf) {
        Vec3 dMov = getDeltaMovement();
        float yaw = (float) -Mth.atan2(dMov.x, dMov.z) * Mather.RadToDegF;
        float pitch = (float) -Mth.atan2(dMov.y, dMov.horizontalDistance()) * Mather.RadToDegF;

        buf.writeShort((int) (yaw / 360.0F * 65536.0F));
        buf.writeShort((int) ((pitch + 90.0F) / 180.0F * 65535.0F));
        buf.writeFloat((float) dMov.length());
    }

    @Override
    public void readSpawnData(@NotNull RegistryFriendlyByteBuf buf) {
        float yaw = (buf.readShort() & 0xFFFF) * (360.0F / 65536.0F);
        float pitch = (buf.readShort() & 0xFFFF) * (180.0F / 65535.0F) - 90.0F;
        double magnitude = buf.readFloat();
        setDeltaMovement(Vec3.directionFromRotation(pitch, yaw).scale(magnitude));
    }

    public boolean blockCollision(){
        return true;
    }

    public boolean entityCollision(){
        return true;
    }

    public SpellGroup getPayload() {
        return payload;
    }

    public void setPayload(SpellGroup payload) {
        this.payload = payload;
    }

    // find closest face of collsion box
    // I think the reversing delta movement approach is actually better
    // but this part was so damn complicated to debug and fix that i dont really want to remove it
                /*
                AABB box = entityHitResult.getEntity().getBoundingBox().inflate(aabbInflateFactor);
                double dx = Mather.minAbsDiff(hitLoc.x, box.minX, box.maxX);
                double dy = Mather.minAbsDiff(hitLoc.y, box.minY, box.maxY);
                double dz = Mather.minAbsDiff(hitLoc.z, box.minZ, box.maxZ);
                Debug.print("Distances to box : ", dx, dy, dz);
                Debug.print("Box coords : ", box.minX, box.maxX, box.minY, box.maxY, box.minZ, box.maxZ);
                Vec3i dir;
                if (dx < dy) {
                    dir = dx < dz ? new Vec3i(1,0,0) : new Vec3i(0,0,1);
                } else {
                    dir = dy < dz ? new Vec3i(0,1,0) : new Vec3i(0,0,1);
                }
                diff = nextTickPos.subtract(hitLoc);
                diff = bounceDir(dir, diff);
                bounceAndPoint(dir);
                */

}
