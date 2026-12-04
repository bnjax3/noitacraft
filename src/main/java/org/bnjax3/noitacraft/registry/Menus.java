package org.bnjax3.noitacraft.registry;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.inventory.MenuType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.extensions.IMenuTypeExtension;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.bnjax3.noitacraft.Noitacraft;
import org.bnjax3.noitacraft.menu.menus.WandAltarMenu;

public class Menus {
    public static final DeferredRegister<MenuType<?>> MENUS = DeferredRegister.create(Registries.MENU, Noitacraft.MOD_ID);

    public static final DeferredHolder<MenuType<?>, MenuType<WandAltarMenu>> WAND_ALTAR_MENU = MENUS.register("wand_altar_menu", () ->
        IMenuTypeExtension.create((windowId, inv, data) -> new WandAltarMenu(windowId, inv, inv.player.level(), data.readBlockPos())));

    public static void register(IEventBus eventBus) {
        MENUS.register(eventBus);
    }
}