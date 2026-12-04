package org.bnjax3.noitacraft.registry;


import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.bnjax3.noitacraft.Noitacraft;
import org.bnjax3.noitacraft.entityblock.entityblocks.WandAltarEntity;

public class EntityBlocks {
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITY_TYPES = DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, Noitacraft.MOD_ID);

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<WandAltarEntity>> WAND_ALTAR_ENTITY = BLOCK_ENTITY_TYPES.register("wand_altar", () ->
        BlockEntityType.Builder.of(WandAltarEntity::new, Blocks.WAND_ALTAR.get()).build(null));

    public static void register(IEventBus eventBus) {
        BLOCK_ENTITY_TYPES.register(eventBus);
    }
}



























