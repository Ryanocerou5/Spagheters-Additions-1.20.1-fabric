package github.ryanocerou5.spaghetersadditions.screen;

import github.ryanocerou5.spaghetersadditions.init.ItemInit;
import github.ryanocerou5.spaghetersadditions.init.ScreenHandlerInit;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.inventory.SimpleInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.Slot;

public class ExchangeTableScreenHandler extends ScreenHandler {
    private final SimpleInventory inventory = new SimpleInventory(2);

    public ExchangeTableScreenHandler(int syncId, PlayerInventory playerInventory) {
        super(ScreenHandlerInit.EXCHANGE_TABLE_SCREEN_HANDLER, syncId);
        // Input slot
        this.addSlot(new Slot(inventory, 0, 52, 14) {
            @Override
            public void markDirty() {
                super.markDirty();
                updateOutput();
            }
        });

        // Output slot (read-only)
        this.addSlot(new Slot(inventory, 1, 105, 14) {
           @Override
            public boolean canInsert(ItemStack stack) { return false; }

            @Override
            public ItemStack takeStack(int amount) {
                ItemStack result = super.takeStack(amount);
                consumeInput();
                return result;
            }
        });

        // Player inventory & hotbar
        int startX = 8, startY = 65;
        for (int row = 0; row < 3; row++)
            for (int col = 0; col < 9; col++)
                this.addSlot(new Slot(playerInventory, col + row * 9 + 9, startX + col * 18, startY + row * 18));
        for (int col = 0; col < 9; col++)
            this.addSlot(new Slot(playerInventory, col, startX + col * 18, startY + 58));
    }

    private void updateOutput() {
        ItemStack input = inventory.getStack(0);
        if (input.isEmpty()) {
            inventory.setStack(1, ItemStack.EMPTY);
            return;
        }
        // Example exchange rule: COAL -> DIAMOND
        if (input.getItem() == Items.DIAMOND) inventory.setStack(1, new ItemStack(ItemInit.COIN, 1));
        else inventory.setStack(1, ItemStack.EMPTY);
    }

    private void consumeInput() {
        ItemStack input = inventory.getStack(0);
        if (!input.isEmpty()) {
            input.decrement(1);
            inventory.setStack(0, input);
            updateOutput();
        }
    }

    @Override
    public void onClosed(PlayerEntity player) {
        super.onClosed(player);
        if (player.getWorld().isClient) return;
        for (int i = 0; i < inventory.size(); i++) {
            ItemStack stack = inventory.removeStack(i);
            if (!stack.isEmpty()) {
                if (!player.getInventory().insertStack(stack)) player.dropItem(stack, false);
            }
        }
    }

    @Override
    public ItemStack quickMove(PlayerEntity player, int invSlot) {
        ItemStack newStack = ItemStack.EMPTY;
        Slot slot = this.slots.get(invSlot);
        if (slot != null && slot.hasStack()) {
            ItemStack originalStack = slot.getStack();
            newStack = originalStack.copy();
            if (invSlot == 1) {

                if (!this.insertItem(originalStack, 2, this.slots.size(), true))
                    return ItemStack.EMPTY;

                consumeInput();

                slot.onQuickTransfer(originalStack, newStack);
                if (originalStack.isEmpty()) slot.setStack(ItemStack.EMPTY);
                slot.markDirty();
                return newStack;
            }

            if (invSlot < this.inventory.size()) {
                if (!this.insertItem(originalStack, this.inventory.size(), this.slots.size(), true)) {
                    return ItemStack.EMPTY;
                }
            } else if (!this.insertItem(originalStack, 0, this.inventory.size(), false)) {
                return ItemStack.EMPTY;
            }

            if (originalStack.isEmpty()) {
                slot.setStack(ItemStack.EMPTY);
            } else {
                slot.markDirty();
            }
        }
        return newStack;
    }

    @Override
    public boolean canUse(PlayerEntity player) {
        return true;
    }
}
