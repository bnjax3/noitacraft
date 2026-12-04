package org.bnjax3.noitacraft.damageSources;

import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.bnjax3.noitacraft.registry.DamageTypes;

import javax.annotation.Nullable;

public abstract class NoHurtTime extends DamageSource {
    public NoHurtTime(Holder<DamageType> type, @Nullable Entity directEntity, @Nullable Entity causingEntity) {
        super(type, directEntity, causingEntity);
    }
}