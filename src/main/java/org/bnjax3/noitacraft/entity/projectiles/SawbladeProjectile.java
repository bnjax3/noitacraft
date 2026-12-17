package org.bnjax3.noitacraft.entity.projectiles;


import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.bnjax3.noitacraft.spell.main_classes.ProjectileSpell;
import org.bnjax3.noitacraft.spell.projectile.MagicProjectile;

public class SawbladeProjectile extends MagicProjectile {
    private Vec3 initialMovement;

    public SawbladeProjectile(EntityType<SawbladeProjectile> entityType, Level world) {
        super(entityType,world);
    }
    public SawbladeProjectile(EntityType<SawbladeProjectile> entityType, Level world, ProjectileSpell spell) {
        this(entityType, world);
        this.spell = spell;
        // para que no se use el metodo de la super que es una cagada
    }

    public SawbladeProjectile(EntityType<SawbladeProjectile> entityType, double x, double y, double z, Level world, ProjectileSpell spell) {
        this(entityType, world, spell);
        this.setPos(x,y,z);
    }
    public SawbladeProjectile(EntityType<SawbladeProjectile> entityType, Vec3 vector3d, Level world, ProjectileSpell spell) {
        this(entityType, world, spell);
        this.setPos(vector3d.x, vector3d.y, vector3d.z);
    }

    public SawbladeProjectile(EntityType<SawbladeProjectile> entityType, LivingEntity shooter, Level world, ProjectileSpell spell) {
        this(entityType,shooter.getX(), shooter.getEyeY() - (double)0.1F, shooter.getZ(), world, spell);
        this.setOwner(shooter);
    }

    @Override
    public void shoot(double x, double y, double z, float velocity, float inaccuracy) {
        initialMovement = new Vec3(x,y,z).scale(velocity);
        super.shoot(x, y, z, velocity, inaccuracy);
    }

    public Vec3 getInitialMovement() {
        return initialMovement;
    }

    public void setInitialMovement(Vec3 initialMovement) {
        this.initialMovement = initialMovement;
    }
}

