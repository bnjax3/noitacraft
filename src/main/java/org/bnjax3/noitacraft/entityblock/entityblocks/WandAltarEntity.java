package org.bnjax3.noitacraft.entityblock.entityblocks;

import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.items.ItemStackHandler;
import org.bnjax3.noitacraft.item.SpellItem;
import org.bnjax3.noitacraft.registry.EntityBlocks;
import org.bnjax3.noitacraft.item.WandItem;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import javax.annotation.ParametersAreNonnullByDefault;
import java.util.Arrays;

public class WandAltarEntity extends BlockEntity {
    private final ItemStackHandler itemStackHandler = createItemHandler();

    public WandAltarEntity(BlockPos blockPos, BlockState blockState) {
        super(EntityBlocks.WAND_ALTAR_ENTITY.get(), blockPos, blockState);
    }

    private ItemStackHandler createItemHandler() {
        return new ItemStackHandler(28) {

            @Override
            public void setStackInSlot(int slot, @NotNull ItemStack stack) {
                if (slot == 0 && stack.getItem() instanceof WandItem){
                    insertWand(stack);
                }
                super.setStackInSlot(slot, stack);
            }

            @Override
            public @NotNull ItemStack insertItem(int slot, @NotNull ItemStack stack, boolean simulate) {
                ItemStack toReturn = super.insertItem(slot, stack, simulate);
                if (!isItemValid(slot, stack)) {
                    return stack;
                }
                if (!simulate && slot == 0) {
                    insertWand(stack);
                }
                return toReturn;
            }

            @Override
            public @NotNull ItemStack extractItem(int slot, int amount, boolean simulate) {
                if (slot == 0 && getStackInSlot(0).getItem() instanceof WandItem && !simulate) {
                    extractWand();
                }
                return super.extractItem(slot, amount, simulate);
            }

            @Override
            public int getSlotLimit(int slot) {
                return 28;
            }

            @Override
            public boolean isItemValid(int slot, @NotNull ItemStack stack) {
                if (slot == 0) {
                    return stack.getItem() instanceof WandItem;
                }
                if (!itemStackHandler.getStackInSlot(0).isEmpty()) {
                    if (slot <= ((WandItem) itemStackHandler.getStackInSlot(0).getItem()).wand.Capacity) {
                        return stack.getItem() instanceof SpellItem;
                    }
                }
                return false;
            }

        };
    }

    public void insertWand(ItemStack stack) {
        if (itemStackHandler.getStackInSlot(36).isEmpty()){
            fillSpellSlots(((WandItem) stack.getItem()).getSpellItems(stack));
        }
    }

    public void extractWand() {
        ItemStack wandItem = getWandWithSpells();
        ((WandItem) wandItem.getItem()).setGroupIndex(0);
        clearSpellSlots(((WandItem) wandItem.getItem()).getSpellItems(wandItem).length);
    }

    private void clearSpellSlots(int x){
        assert this.level != null;
        for (int i = 1; i <= x; i++){
            itemStackHandler.setStackInSlot(i,ItemStack.EMPTY);
        }
    }

    private void fillSpellSlots(SpellItem[] spellItems){
        for (int i = 0; i < spellItems.length;i++){
            if (spellItems[i] != null){
                itemStackHandler.setStackInSlot(i + 1, new ItemStack(spellItems[i]));
            }
        }
    }

    public ItemStack getWandWithSpells(){
        if (itemStackHandler.getStackInSlot(0).getCount() == 0){
            return ItemStack.EMPTY;
        }

        ItemStack wandStack = itemStackHandler.getStackInSlot(0);
        SpellItem[] oldSpellItems = ((WandItem)wandStack.getItem()).getSpellItems(wandStack);
        SpellItem[] newSpellItems = new SpellItem[oldSpellItems.length];

        for (int i = 1; i <= oldSpellItems.length; i++){
            Item item = itemStackHandler.getStackInSlot(i).getItem();
            if (item instanceof SpellItem){
                newSpellItems[i - 1] = (SpellItem) item;
            } else {
                newSpellItems[i - 1] = null;
            }
        }
        ((WandItem) wandStack.getItem()).setSpellItems(wandStack, newSpellItems);
        return wandStack;
    }
    @ParametersAreNonnullByDefault
    @Override
    public void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        itemStackHandler.deserializeNBT(registries, tag.getCompound("inv"));
    }
    @ParametersAreNonnullByDefault
    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        tag.put("inv", itemStackHandler.serializeNBT(registries));
    }

    public @Nullable ItemStackHandler getItemHandler() {
        return itemStackHandler;
    }
}