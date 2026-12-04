package org.bnjax3.noitacraft.registry;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.damagesource.DamageType;
import org.bnjax3.noitacraft.Noitacraft;

public class DamageTypes {
    public static final ResourceKey<DamageType> GENERIC_SPELL = ResourceKey.create(Registries.DAMAGE_TYPE,
        ResourceLocation.fromNamespaceAndPath(Noitacraft.MOD_ID, "generic_spell"));
}
