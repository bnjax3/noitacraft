package org.bnjax3.noitacraft;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.Item;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.RegisterItemDecorationsEvent;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;
import org.bnjax3.noitacraft.client.itemdecorator.CooldownDecorator;
import org.bnjax3.noitacraft.client.model.BouncyBallModel;
import org.bnjax3.noitacraft.client.model.DiscModel;
import org.bnjax3.noitacraft.client.model.SawbladeModel;
import org.bnjax3.noitacraft.client.model.SparkBoltModel;
import org.bnjax3.noitacraft.client.render.*;
import org.bnjax3.noitacraft.client.screen.screens.WandAltarScreen;
import org.bnjax3.noitacraft.item.WandItem;
import org.bnjax3.noitacraft.registry.Entities;
import org.bnjax3.noitacraft.registry.Menus;

// This class will not load on dedicated servers. Accessing client side code from here is safe.
@Mod(value = Noitacraft.MOD_ID, dist = Dist.CLIENT)
// You can use EventBusSubscriber to automatically register all static methods in the class annotated with @SubscribeEvent
@EventBusSubscriber(modid = Noitacraft.MOD_ID, value = Dist.CLIENT)
public class NoitacraftClient {
    public NoitacraftClient(ModContainer container) {
        // Allows NeoForge to create a config screen for this mod's configs.
        // The config screen is accessed by going to the Mods screen > clicking on your mod > clicking on config.
        // Do not forget to add translations for your config options to the en_us.json file.
        container.registerExtensionPoint(IConfigScreenFactory.class, ConfigurationScreen::new);
    }

    // ============ SCREENS ==============
    @SubscribeEvent
    public static void registerScreens(RegisterMenuScreensEvent event) {
        event.register(Menus.WAND_ALTAR_MENU.get(), WandAltarScreen::new);
    }

    // ============ ENTITY RENDERERS ===============
    @SubscribeEvent
    public static void registerLayerDefinitions(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(SparkBoltModel.LAYER_LOCATION, SparkBoltModel::createBodyLayer);
        event.registerLayerDefinition(BouncyBallModel.LAYER_LOCATION, BouncyBallModel::createBodyLayer);
        event.registerLayerDefinition(DiscModel.LAYER_LOCATION, DiscModel::createBodyLayer);
        event.registerLayerDefinition(SawbladeModel.LAYER_LOCATION, SawbladeModel::createBodyLayer);
    }

    @SubscribeEvent
    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(Entities.SPARK_BOLT_PROJECTILE.get(), SparkBoltRenderer::new);
        event.registerEntityRenderer(Entities.BOUNCING_BURST_PROJECTILE.get(), BouncyBallRenderer::new);
        event.registerEntityRenderer(Entities.DISC_PROJECTILE.get(), DiscProjectileRenderer::new);
        event.registerEntityRenderer(Entities.SAWBLADE_PROJECTILE.get(), SawbladeRenderer::new);
        // avoid crashes for now
        event.registerEntityRenderer(Entities.BUBBLE_PROJECTILE.get(), EmptyRenderer::new);
        event.registerEntityRenderer(Entities.SPITTER_PROJECTILE.get(), EmptyRenderer::new);
        event.registerEntityRenderer(Entities.CHAINSAW_PROJECTILE.get(), EmptyRenderer::new);
        event.registerEntityRenderer(Entities.EGG_PROJECTILE.get(), EmptyRenderer::new);
        event.registerEntityRenderer(Entities.LONG_DIST_CAST.get(), EmptyRenderer::new);
    }

    // idk
    @SubscribeEvent
    static void onClientSetup(FMLClientSetupEvent event) {

    }

    @SubscribeEvent
    public static void registerItemDecorations(RegisterItemDecorationsEvent event) {
        for (Item item : BuiltInRegistries.ITEM) {
            if (item instanceof WandItem) {
                event.register(item, new CooldownDecorator());
            }
        }
    }
}
