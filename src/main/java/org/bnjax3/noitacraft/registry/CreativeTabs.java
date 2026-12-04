package org.bnjax3.noitacraft.registry;


import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.bnjax3.noitacraft.Noitacraft;

public class CreativeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_TABS =
        DeferredRegister.create(Registries.CREATIVE_MODE_TAB, Noitacraft.MOD_ID);

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> NOITACRAFT_GROUP = CREATIVE_TABS.register("noitacraft", () -> CreativeModeTab.builder()
        .title(Component.literal("Noitacraft"))
        .icon(() -> new ItemStack(Blocks.WAND_ALTAR.get()))
        .build());

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> WANDS_GROUP = CREATIVE_TABS.register("wands", () -> CreativeModeTab.builder()
        .title(Component.translatable("tab.noitacraft.wands"))
        .icon(() -> new ItemStack(Items.STARTER_WAND.get()))
        .build());

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> SPELLS_GROUP = CREATIVE_TABS.register("spells", () -> CreativeModeTab.builder()
        .title(Component.translatable("tab.noitacraft.spells"))
        .icon(() -> new ItemStack(Items.SPARK_BOLT_ITEM.get()))
        .build());

    public static void register(IEventBus eventBus){
        CREATIVE_TABS.register(eventBus);
    }
}