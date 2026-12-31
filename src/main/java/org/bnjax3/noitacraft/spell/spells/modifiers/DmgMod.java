package org.bnjax3.noitacraft.spell.spells.modifiers;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.phys.Vec3;
import org.bnjax3.noitacraft.spell.main_classes.Spell;
import org.bnjax3.noitacraft.spell.main_classes.SpellProperties;
import org.bnjax3.noitacraft.spell.main_classes.Type;
import org.bnjax3.noitacraft.spell.projectile.MagicProjectile;

public class DmgMod extends Spell {
    public DmgMod(String name, SpellProperties properties) {
        super(name, properties);
        type = Type.MODIFIER;
    }

    @Override
    public void OnProjectileTick(MagicProjectile projectile) {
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
