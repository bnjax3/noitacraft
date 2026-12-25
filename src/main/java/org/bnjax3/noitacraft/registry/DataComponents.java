package org.bnjax3.noitacraft.registry;

import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.codec.ByteBufCodecs;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.bnjax3.noitacraft.Noitacraft;

public class DataComponents {
    public static final DeferredRegister.DataComponents COMPONENTS = DeferredRegister.createDataComponents(Registries.DATA_COMPONENT_TYPE, Noitacraft.MOD_ID);

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<Integer>> WAND_PARSER =
        COMPONENTS.registerComponentType("wand_parser", builder -> builder.networkSynchronized(ByteBufCodecs.VAR_INT));

    public static void register(IEventBus eventBus) {
        COMPONENTS.register(eventBus);
    }
}
