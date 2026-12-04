package org.bnjax3.noitacraft.entity.projectiles;


import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.bnjax3.noitacraft.spell.main_classes.ProjectileSpell;
import org.bnjax3.noitacraft.spell.projectile.MagicProjectile;

public class SawbladeProjectile extends MagicProjectile {
    public SawbladeProjectile(EntityType<SawbladeProjectile> entityType, Level world) {
        super(entityType,world);
    }
    public SawbladeProjectile(EntityType<SawbladeProjectile> entityType, Level world, ProjectileSpell spell) {
        this(entityType, world);
        Spell = spell;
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
}

