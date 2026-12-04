package org.bnjax3.noitacraft.spell.spells.modifiers;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.phys.Vec3;
import org.bnjax3.noitacraft.spell.main_classes.ModifierSpell;
import org.bnjax3.noitacraft.spell.main_classes.SpellProperties;
import org.bnjax3.noitacraft.spell.projectile.MagicProjectile;

public class HeavyShot extends ModifierSpell {
    public HeavyShot(String name, SpellProperties properties) {
        super(name, properties);
    }


    @Override
    public void ExecuteOnProjectileTick(MagicProjectile projectile) {
        Vec3 vector3d = projectile.getDeltaMovement();
        double d3 = vector3d.x;
        double d4 = vector3d.y;
        double d0 = vector3d.z;
        for(int i = 0; i < 4; ++i) {
            projectile.level().addParticle(ParticleTypes.DAMAGE_INDICATOR,
                    projectile.getX() + d3 * (double)i / 4.0D,
                    projectile.getY() + d4 * (double)i / 4.0D,
                    projectile.getZ() + d0 * (double)i / 4.0D,
                    -d3, -d4 + 0.2D, -d0);

        }
    }
}
