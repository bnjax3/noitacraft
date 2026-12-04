package org.bnjax3.noitacraft.damageSources;


import net.minecraft.world.entity.Entity;
import org.bnjax3.noitacraft.spell.projectile.MagicProjectile;

import javax.annotation.Nullable;

public class DamageSources {
    public static GenericSpell genericSpell(MagicProjectile projectile, @Nullable Entity owner) {
        return new GenericSpell(projectile.level(), projectile, owner);
    }
}
