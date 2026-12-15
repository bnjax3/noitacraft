package org.bnjax3.noitacraft.effect;

import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;

public class ManaRegen extends MobEffect {
    public ManaRegen() {
        super(MobEffectCategory.BENEFICIAL, 0x3366FF);
    }

    protected ManaRegen(MobEffectCategory category, int color, ParticleOptions particle) {
        super(category, color, particle);
    }
}
