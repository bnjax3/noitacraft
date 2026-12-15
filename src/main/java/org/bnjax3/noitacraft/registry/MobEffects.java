package org.bnjax3.noitacraft.registry;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.effect.MobEffect;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.bnjax3.noitacraft.Noitacraft;
import org.bnjax3.noitacraft.effect.ManaRegen;

public class MobEffects {
    public static final DeferredRegister<MobEffect> MOB_EFFECTS = DeferredRegister.create(BuiltInRegistries.MOB_EFFECT, Noitacraft.MOD_ID);

    public static final DeferredHolder<MobEffect, MobEffect> MANA_REGEN = MOB_EFFECTS.register("mana_regeneration", ManaRegen::new);

    public static void register(IEventBus eventBus){
        MOB_EFFECTS.register(eventBus);
    }
}
