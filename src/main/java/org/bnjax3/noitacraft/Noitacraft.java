package org.bnjax3.noitacraft;

import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import org.bnjax3.noitacraft.registry.*;
import com.mojang.logging.LogUtils;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.event.server.ServerStartingEvent;

import java.awt.*;

// The value here should match an entry in the META-INF/neoforge.mods.toml file
@Mod(Noitacraft.MOD_ID)
public class Noitacraft {
    // Define mod id in a common place for everything to reference
    public static final String MOD_ID = "noitacraft";
    // Directly reference a slf4j logger
    public static final org.slf4j.Logger LOGGER = LogUtils.getLogger();

    // The constructor for the mod class is the first code that is run when your mod is loaded.
    // FML will recognize some parameter types like IEventBus or ModContainer and pass them in automatically.
    public Noitacraft(IEventBus eventBus, ModContainer modContainer) {
        /*
        TODO: as of 29/11/26 DAMN THIS PROJECT IS OLD
        --- Short term ---
        Make everything work again
        THEN:
        - Sprites BOOOOOo
        - Make more spells
        - Make more projectiles
        - Make more wands
        THEN:
        - add mana functionality (as a kind of durability) (hellish probably)
        - add uses to spells (have to change like 90% of the casting code probably AAARRGHGHH)
        - Make Utils.formattooltipdata better
        - hacer que la tooltip de la varita muestre los spells que contiene    DOLOR DE CULOOOOOO
        - Register MagicProjectile data on entity nbts  NOOOOOOOOOOOOOOOOOOOOOO GOOOOD PLEASE NOOOOOOOOOO

        --- Medium-Long term ---
        - fix the light spells (currently commented out)
        - different held models for wands (currently look like ass)
        - also fix the textures because theyre ugly as hell when in hand
        - traducciones a español (solo argentina)(vamos carajo)
        - add loot tables and recipes (long term)
        - add sound effects?? (also long term)
        - GREG? (Ultra long term)

        DONE:
        - make at least 1 projectile work correctly then add more shit
        - something ig
        - The WandAltarTile extract function always returns null for no reason -> broke even worse now wtf      FIXED LETS FUCKING GOOOOOO
        - Make more sprites and models
        - Remake the get payload function in wand
        - Register wand item info on nbts (or make it be saved somehow)
        - make the projectile entities in the cast function actually spawn something
        - maybe fix the burning pile of shit that are like half of all the functions on SpellGroup
           (and fix the spell propeties thingy because im not sure if it works with other
            special properties like those in the OnCast method)
         */
        // Register the commonSetup method for modloading
        eventBus.addListener(this::commonSetup);
        /*
        ModBlocks.register(eventBus);
        ModTileEntities.register(eventBus);
        ModEntities.register(eventBus);
        ModItems.register(eventBus);
        ModContainers.register(eventBus);
        // Register the Deferred Register to the mod event bus so blocks get registered
         */
        EntityBlocks.register(eventBus);
        Blocks.register(eventBus);
        Items.register(eventBus);
        CreativeTabs.register(eventBus);
        Menus.register(eventBus);
        Entities.register(eventBus);
        // Register ourselves for server and other game events we are interested in.
        // Note that this is necessary if and only if we want *this* class (Noitacraft) to respond directly to events.
        // Do not add this line if there are no @SubscribeEvent-annotated functions in this class, like onServerStarting() below.
        NeoForge.EVENT_BUS.register(this);

        // Register the item to a creative tab
        eventBus.addListener(this::addCreative);
        eventBus.addListener(this::registerCapabilities);
        // Register our mod's ModConfigSpec so that FML can create and load the config file for us
        modContainer.registerConfig(ModConfig.Type.COMMON, Config.SPEC);
    }

    private void commonSetup(FMLCommonSetupEvent event) {
        // Some common setup code
    }

    // Add the example block item to the building blocks tab
    private void addCreative(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeTabs.NOITACRAFT_GROUP.getKey()) {
            Items.ANYTHING_ELSE.forEach(event::accept);
        }

        if (event.getTabKey() == CreativeTabs.WANDS_GROUP.getKey()) {
            Items.WANDS.forEach(event::accept);
        }

        if (event.getTabKey() == CreativeTabs.SPELLS_GROUP.getKey()) {
            Items.SPELLS.forEach(event::accept);
        }
    }

    // You can use SubscribeEvent and let the Event Bus discover methods to call
    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {
        // Do something when the server starts
    }

    public void registerCapabilities(RegisterCapabilitiesEvent event) {
        event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, EntityBlocks.WAND_ALTAR_ENTITY.get(),
            (blockEntity, side) -> blockEntity.getItemHandler());
    }
}

