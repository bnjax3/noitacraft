package org.bnjax3.noitacraft.entity.projectiles;


import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.bnjax3.noitacraft.spell.main_classes.ProjectileSpell;
import org.bnjax3.noitacraft.spell.projectile.MagicProjectile;

public class BouncyBallProjectile extends MagicProjectile{
        public BouncyBallProjectile(EntityType<BouncyBallProjectile> entityType, Level world) {
            super(entityType,world);
        }
        public BouncyBallProjectile(EntityType<BouncyBallProjectile> entityType, Level world, ProjectileSpell spell) {
            this(entityType, world);
            this.spell = spell;
        }

        public BouncyBallProjectile(EntityType<BouncyBallProjectile> entityType, double x, double y, double z, Level world, ProjectileSpell spell) {
            this(entityType, world, spell);
            this.setPos(x,y,z);
        }
        public BouncyBallProjectile(EntityType<BouncyBallProjectile> entityType, Vec3 vector3d, Level world, ProjectileSpell spell) {
            this(entityType, world, spell);
            this.setPos(vector3d.x, vector3d.y, vector3d.z);
        }

        public BouncyBallProjectile(EntityType<BouncyBallProjectile> entityType, LivingEntity shooter, Level world, ProjectileSpell spell) {
            this(entityType,shooter.getX(), shooter.getEyeY() - (double)0.1F, shooter.getZ(), world, spell);
            this.setOwner(shooter);
        }



    @Override
        public void tick() {
            // add some particles later
            super.tick();
        }
    }

