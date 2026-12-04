package org.bnjax3.noitacraft.damageSources;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import org.bnjax3.noitacraft.registry.DamageTypes;

import javax.annotation.Nullable;

public class GenericSpell extends NoHurtTime {
    public GenericSpell(Level level, Entity projectile, @Nullable Entity owner) {
        super(level.registryAccess().registryOrThrow(Registries.DAMAGE_TYPE).getHolderOrThrow(DamageTypes.GENERIC_SPELL), projectile, owner);
    }
}
