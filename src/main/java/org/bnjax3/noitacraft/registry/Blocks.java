package org.bnjax3.noitacraft.registry;



import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.bnjax3.noitacraft.Noitacraft;
import org.bnjax3.noitacraft.block.blocks.WandAltarBlock;

import java.util.function.Supplier;

public class Blocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(Noitacraft.MOD_ID);

    public static final DeferredBlock<Block> TEST_BLOCK = registerBlock("test_block", () ->
        new Block(BlockBehaviour.Properties.of().destroyTime(2.0F).explosionResistance(10.0F).lightLevel(state -> 7)));

    public static final DeferredBlock<Block> WAND_ALTAR = registerBlock("wand_altar", () ->
        new WandAltarBlock(BlockBehaviour.Properties.of().destroyTime(2.0F).explosionResistance(10.0F).strength(2.0F)));

    private static <T extends Block> DeferredBlock<T> registerBlock(String name, Supplier<T> blockSupplier) {
        DeferredBlock<T> block = BLOCKS.register(name, blockSupplier);
        registerBlockItem(name, block);
        return block;
    }

    private static <T extends Block> void registerBlockItem(String name, DeferredBlock<T> block) {
        Items.ANYTHING_ELSE.add(
            Items.ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties())));
    }

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }
}