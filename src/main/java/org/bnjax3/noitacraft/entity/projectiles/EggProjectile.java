package org.bnjax3.noitacraft.entity.projectiles;


import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.bnjax3.noitacraft.spell.main_classes.ProjectileSpell;
import org.bnjax3.noitacraft.spell.projectile.MagicProjectile;
import org.bnjax3.noitacraft.spell.spells.projectiles.HollowEgg;

public class EggProjectile extends MagicProjectile {
    public EggProjectile(EntityType<EggProjectile> entityType, Level world) {
        super(entityType,world);
    }
    public EggProjectile(EntityType<EggProjectile> entityType, Level world, ProjectileSpell spell) {
        this(entityType, world);
        this.spell = spell;
        // para que no se use el metodo de la super que es una cagada
    }

    public EggProjectile(EntityType<EggProjectile> entityType, double x, double y, double z, Level world, ProjectileSpell spell) {
        this(entityType, world, spell);
        this.setPos(x,y,z);
    }
    public EggProjectile(EntityType<EggProjectile> entityType, Vec3 vector3d, Level world, ProjectileSpell spell) {
        this(entityType, world, spell);
        this.setPos(vector3d.x, vector3d.y, vector3d.z);
    }

    public EggProjectile(EntityType<EggProjectile> entityType, LivingEntity shooter, Level world, ProjectileSpell spell) {
        this(entityType,shooter.getX(), shooter.getEyeY() - (double)0.1F, shooter.getZ(), world, spell);
        this.setOwner(shooter);
    }
}
