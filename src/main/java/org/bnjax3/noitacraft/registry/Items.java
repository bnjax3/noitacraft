package org.bnjax3.noitacraft.registry;

import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.bnjax3.noitacraft.Noitacraft;
import org.bnjax3.noitacraft.item.SpellItem;
import org.bnjax3.noitacraft.spell.main_classes.Spell;
import org.bnjax3.noitacraft.wand.Wand;
import org.bnjax3.noitacraft.item.WandItem;

import java.util.List;
import java.util.ArrayList;
import java.util.Optional;

@SuppressWarnings("unused")
public class Items {
    public static final DeferredRegister.Items ITEMS = net.neoforged.neoforge.registries.DeferredRegister.createItems(Noitacraft.MOD_ID);
    public static final List<DeferredItem<WandItem>> WANDS = new ArrayList<>();
    public static final List<DeferredItem<SpellItem>> SPELLS = new ArrayList<>();
    public static final List<DeferredItem<Item>> ANYTHING_ELSE = new ArrayList<>();

    // -----------------------------------------  REGULAR ITEMS  ------------------------------------------------------

    public static final DeferredItem<Item> TEST_ITEM = registerItem("test_item", new Item.Properties().food(new FoodProperties(0, 2,
        true, 2.0f, Optional.of(ItemStack.EMPTY), List.of(new FoodProperties.PossibleEffect(() -> (net.minecraft.world.effect.MobEffectInstance)
            MobEffects.CONFUSION, 50)))));

    public static final DeferredItem<SpellItem> EMPTY = ITEMS.register("empty", () -> new SpellItem(new Item.Properties(), Spell.EMPTY));

    // -----------------------------------------  WANDITEMS  ----------------------------------------------------------

    public static final DeferredItem<WandItem> STARTER_WAND = registerWand("starter_wand", new Wand(false, 1,0.2f, 0.45f, 100, 30, 3, 0, 1 ));
    public static final DeferredItem<WandItem> BOMB_WAND = registerWand("bomb_wand", new Wand(true, 1,0.1f, 0.1f, 100, 10, 1, 0, 1 ));
    public static final DeferredItem<WandItem> WAND_01 = registerWand("wand_01", new Wand(true, 1, 0.03f, 0.45f, 220, 45, 7, 8, 1.03f));
    public static final DeferredItem<WandItem> WAND_02 = registerWand("wand_02", new Wand(true, 1, 0.03f, 0.42f, 250, 53, 5, 2, 0.98f));
    public static final DeferredItem<WandItem> WAND_03 = registerWand("wand_03", new Wand(true, 1, 0.03f, 1.5f, 180, 54, 6, -3, 0.99f));
    public static final DeferredItem<WandItem> WAND_04 = registerWand("wand_04", new Wand(false, 1, 0.38f, 0.27f, 190, 51, 3, -1, 0.93f));
    public static final DeferredItem<WandItem> WAND_05 = registerWand("wand_05", new Wand(true, 1, 0.10f, 0.7f, 210, 52, 5, 6, 0.82f));
    public static final DeferredItem<WandItem> WAND_06 = registerWand("wand_06", new Wand(false, 1, 0.22f, 0.38f, 250, 49, 6, 3, 0.99f));
    public static final DeferredItem<WandItem> WAND_07 = registerWand("wand_07", new Wand(false, 1, 0.43f, 0.67f, 170, 55, 3, 1, 0.96f));
    public static final DeferredItem<WandItem> WAND_08 = registerWand("wand_08", new Wand(true, 1, 0.17f, 0.43f, 160, 52, 7, 2, 0.99f));
    public static final DeferredItem<WandItem> WAND_09 = registerWand("wand_09", new Wand(true, 1, 0.05f, 0.82f, 160, 46, 6, 3, 0.85f));
    public static final DeferredItem<WandItem> WAND_10 = registerWand("wand_10", new Wand(false, 1, 0.05f, 0.43f, 210, 46, 3, -1, 1.06f));
    public static final DeferredItem<WandItem> WAND_11 = registerWand("wand_11", new Wand(false, 1, 0.33f, 0.43f, 250, 50, 2, -2, 1.02f));
    public static final DeferredItem<WandItem> WAND_12 = registerWand("wand_12", new Wand(false, 1, 0.23f, 0.83f, 250, 49, 6, -2, 1.00f));
    public static final DeferredItem<WandItem> WAND_13 = registerWand("wand_13", new Wand(false, 1, 0.07f, 0.75f, 220, 51, 5, 1, 0.97f));
    public static final DeferredItem<WandItem> WAND_14 = registerWand("wand_14", new Wand(false, 1, 0.10f, 0.20f, 210, 50, 2, 1, 0.99f));
    public static final DeferredItem<WandItem> WAND_15 = registerWand("wand_15", new Wand(true, 1, 0.40f, 0.88f, 170, 49, 11, 1, 0.90f));
    public static final DeferredItem<WandItem> WAND_16 = registerWand("wand_16", new Wand(true, 1, 0.43f, 0.30f, 750, 10, 9, -3, 1.08f));
    public static final DeferredItem<WandItem> WAND_17 = registerWand("wand_17", new Wand(true, 1, 0.03f, 0.23f, 190, 52, 6, 5, 0.99f));




    // -----------------------------------------  SPELLITEMS -----------------------------------------------------------

    public static final DeferredItem<SpellItem> SPARK_BOLT_ITEM = registerSpellItem(Spells.SPARK_BOLT);
    public static final DeferredItem<SpellItem> SPARK_BOLT_TRIGGER_ITEM = registerSpellItem(Spells.SPARK_BOLT_TRIGGER);
    public static final DeferredItem<SpellItem> SPARK_BOLT_TIMER_ITEM = registerSpellItem(Spells.SPARK_BOLT_TIMER);
    public static final DeferredItem<SpellItem> BOUNCING_BURST_ITEM = registerSpellItem(Spells.BOUNCING_BURST);
    public static final DeferredItem<SpellItem> CHAINSAW_ITEM = registerSpellItem(Spells.CHAINSAW);
    public static final DeferredItem<SpellItem> DISC_ITEM = registerSpellItem(Spells.DISC);
    public static final DeferredItem<SpellItem> SAWBLADE_ITEM = registerSpellItem(Spells.SAWBLADE);
    public static final DeferredItem<SpellItem> SPITTER_BOLT_ITEM = registerSpellItem(Spells.SPITTER_BOLT);
    public static final DeferredItem<SpellItem> SPITTER_BOLT_TIMER_ITEM = registerSpellItem(Spells.SPITTER_BOLT_TIMER);
    public static final DeferredItem<SpellItem> BUBBLE_ITEM = registerSpellItem(Spells.BUBBLE);
    public static final DeferredItem<SpellItem> BUBBLE_TRIGGER_ITEM = registerSpellItem(Spells.BUBBLE_TRIGGER);
    public static final DeferredItem<SpellItem> HOLLOW_EGG_ITEM = registerSpellItem(Spells.HOLLOW_EGG);

    public static final DeferredItem<SpellItem> DOUBLE_CAST_ITEM = registerSpellItem(Spells.DOUBLE_CAST);
    public static final DeferredItem<SpellItem> TRIPLE_CAST_ITEM = registerSpellItem(Spells.TRIPLE_CAST);
    public static final DeferredItem<SpellItem> QUAD_CAST_ITEM = registerSpellItem(Spells.QUAD_CAST);

    public static final DeferredItem<SpellItem> DOUBLE_SCATTER_ITEM = registerSpellItem(Spells.DOUBLE_SCATTER);
    public static final DeferredItem<SpellItem> TRIPLE_SCATTER_ITEM = registerSpellItem(Spells.TRIPLE_SCATTER);
    public static final DeferredItem<SpellItem> QUAD_SCATTER_ITEM = registerSpellItem(Spells.QUAD_SCATTER);

    public static final DeferredItem<SpellItem> ADD_MANA_ITEM = registerSpellItem(Spells.ADD_MANA);

    public static final DeferredItem<SpellItem> LIGHT_ITEM = registerSpellItem(Spells.LIGHT);
    public static final DeferredItem<SpellItem> MORE_LIGHT_ITEM = registerSpellItem(Spells.MORE_LIGHT);



    public static final DeferredItem<SpellItem> BOUNCES_PLUS_ITEM = registerSpellItem(Spells.BOUNCES_PLUS);
    public static final DeferredItem<SpellItem> RECHARGE_MINUS_ITEM = registerSpellItem(Spells.RECHARGE_MINUS);
    public static final DeferredItem<SpellItem> SPEED_PLUS_ITEM = registerSpellItem(Spells.SPEED_PLUS);
    public static final DeferredItem<SpellItem> LIFETIME_PLUS = registerSpellItem(Spells.LIFETIME_PLUS);
    public static final DeferredItem<SpellItem> HEAVY_SPREAD_ITEM = registerSpellItem(Spells.HEAVY_SPREAD);


    public static final DeferredItem<SpellItem> DMG_PLUS_ITEM = registerSpellItem(Spells.DMG_PLUS);
    public static final DeferredItem<SpellItem> HEAVY_SHOT_ITEM = registerSpellItem(Spells.HEAVY_SHOT);
    public static final DeferredItem<SpellItem> BLOODLUST_ITEM = registerSpellItem(Spells.BLOODLUST);

    public static final DeferredItem<SpellItem> SPREAD_MINUS_ITEM = registerSpellItem(Spells.SPREAD_MINUS);

    public static final DeferredItem<SpellItem> SPIRAL_ITEM = registerSpellItem(Spells.SPIRAL);

    public static final DeferredItem<SpellItem> LONG_DIST_CAST_ITEM = registerSpellItem(Spells.LONG_DISTANCE_CAST);

    public static final DeferredItem<SpellItem> WAND_RECHARGE_ITEM = registerSpellItem(Spells.RECHARGE_WAND);

    public static final DeferredItem<SpellItem> ALPHA_ITEM = registerSpellItem(Spells.ALPHA);
    public static final DeferredItem<SpellItem> GAMMA_ITEM = registerSpellItem(Spells.GAMMA);
    public static final DeferredItem<SpellItem> MU_ITEM = registerSpellItem(Spells.MU);
    public static final DeferredItem<SpellItem> PHI_ITEM = registerSpellItem(Spells.PHI);
    public static final DeferredItem<SpellItem> SIGMA_ITEM = registerSpellItem(Spells.SIGMA);
    public static final DeferredItem<SpellItem> TAU_ITEM = registerSpellItem(Spells.TAU);
    public static final DeferredItem<SpellItem> ZETA_ITEM = registerSpellItem(Spells.ZETA);
    // ----------------------------------------- FUNCTIONS -----------------------------------------------------------

    @SuppressWarnings("unchecked")
    private static <T extends WandItem>DeferredItem<T> registerWand(String name, Wand wand){
        DeferredItem<WandItem> item = ITEMS.register(name, () -> new WandItem(wand));
        WANDS.add(item);
        return (DeferredItem<T>) item;
    }

    @SuppressWarnings("unchecked")
    private static <T extends SpellItem> DeferredItem<T> registerSpellItem(Spell spell) {
        DeferredItem<SpellItem> item = ITEMS.register(spell.name, () ->
            new SpellItem(new Item.Properties().stacksTo(1), spell));
        SPELLS.add(item);
        return (DeferredItem<T>) item;
    }

    @SuppressWarnings("unchecked")
    public static <T extends Item> DeferredItem<T> registerItem(String name, Item.Properties properties) {
        DeferredItem<Item> item = ITEMS.register(name, () -> new Item(properties));
        ANYTHING_ELSE.add(item);
        return (DeferredItem<T>) item;
    }

    public static void register(IEventBus eventBus){
        ITEMS.register(eventBus);
    }


}