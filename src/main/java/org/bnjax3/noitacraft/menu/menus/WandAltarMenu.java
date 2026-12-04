package org.bnjax3.noitacraft.menu.menus;


import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.items.IItemHandler;
import net.neoforged.neoforge.items.SlotItemHandler;
import net.neoforged.neoforge.items.wrapper.InvWrapper;
import org.bnjax3.noitacraft.entityblock.entityblocks.WandAltarEntity;
import org.bnjax3.noitacraft.item.SpellItem;
import org.bnjax3.noitacraft.registry.Menus;
import org.bnjax3.noitacraft.item.WandItem;
import org.jetbrains.annotations.NotNull;


public class WandAltarMenu extends AbstractContainerMenu {
    private final IItemHandler playerInventory;
    private final int USPS = 18; // podria poner 18 nomas pero esta mas copado esto (tambien para q utils no parezca tan inutil)
    private final Vec3 v3dPos;                                                                            // que burro pongale 0 (estaba al pedaso la vd)
    private final WandAltarEntity altar;

    public WandAltarMenu(int containerId, Inventory inventory, Level level, BlockPos pos) {
        super(Menus.WAND_ALTAR_MENU.get(), containerId);
        this.playerInventory = new InvWrapper(inventory);
        this.v3dPos = Vec3.atCenterOf(pos);

        if (level.getBlockEntity(pos) instanceof WandAltarEntity altar1) {
            this.altar = altar1;
        } else {
            this.altar = null;
        }

        layoutPlayerInventorySlots(8, 119);

        IItemHandler handler = level.getCapability(Capabilities.ItemHandler.BLOCK, pos, null);
        if (handler != null) {
            addSlot(new SlotItemHandler(handler, 0, 9, 19));
            addRow(handler, 1, 33 + USPS);
            addRow(handler, 10, 33 + USPS * 2);
            addRow(handler, 19, 33 + USPS * 3);
        }
    }
    private void addRow(IItemHandler itemHandler, int index, int dy){
        for (int i = 0; i < 9; i++){
            addSlot(new SlotItemHandler(itemHandler, index + i, 8 + i * USPS, dy) {
                @Override
                public boolean isActive() {
                    return itemHandler.getStackInSlot(0).getItem() instanceof WandItem wand && wand.wand.Capacity >= index;
                }
            });
        }
    }
    // for the inventory i think
    private int addSlotRange(IItemHandler handler, int index, int x, int y, int amount, int dx) {
        for (int i = 0; i < amount; i++) {
            addSlot(new SlotItemHandler(handler, index, x, y));
            x += dx;
            index++;
        }

        return index;
    }

    private void addSlotBox(IItemHandler handler, int index, int x, int y, int horAmount, int dx, int verAmount, int dy) {
        for (int j = 0; j < verAmount; j++) {
            index = addSlotRange(handler, index, x, y, horAmount, dx);
            y += dy;
        }

    }

    private void layoutPlayerInventorySlots(int leftCol, int topRow) {
        // inv
        addSlotBox(playerInventory, 9, leftCol, topRow, 9, 18, 3, 18);
        topRow += 58;
        // hotbar ig
        addSlotRange(playerInventory, 0, leftCol, topRow, 9, 18);
    }

    @Override
    public @NotNull ItemStack quickMoveStack(@NotNull Player player, int i) {
        Slot slot = this.slots.get(i);
        if (!slot.hasItem()) {
            return ItemStack.EMPTY;
        }
        ItemStack stack = slot.getItem();
        ItemStack original = stack.copy();
        if (i < 36) {
            // Player inventory -> altar
            if (stack.getItem() instanceof WandItem) {
                if (!player.level().isClientSide){
                    altar.insertWand(stack);
                }
                if (!moveItemStackTo(stack, 36, 37, false)) {
                    return ItemStack.EMPTY;
                }
            } else if (stack.getItem() instanceof SpellItem) {
                if (!moveItemStackTo(stack, 37, 64, false)) {
                    return ItemStack.EMPTY;
                }
            } else {
                return ItemStack.EMPTY;
            }
        } else {
            // Altar -> player inventory
            if (!player.level().isClientSide && i == 36){
                altar.extractWand();
            }
            if (!moveItemStackTo(stack, 0, 36, false)) {
                return ItemStack.EMPTY;
            }
            if (stack.isEmpty()) {
                slot.set(ItemStack.EMPTY);
            } else {
                slot.setChanged();
            }
            slot.onTake(player, stack);
            return original;
        }
        return stack;
    }

    public boolean stillValid(Player player) {
        return player.distanceToSqr(v3dPos) <= Math.pow(player.getAttributeValue(Attributes.BLOCK_INTERACTION_RANGE), 2);
    }
}
