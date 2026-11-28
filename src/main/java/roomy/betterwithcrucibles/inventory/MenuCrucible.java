package roomy.betterwithcrucibles.inventory;

import it.unimi.dsi.fastutil.ints.IntList;
import net.minecraft.core.InventoryAction;
import net.minecraft.core.crafting.ContainerListener;
import net.minecraft.core.entity.player.Player;
import net.minecraft.core.player.inventory.container.ContainerInventory;
import net.minecraft.core.player.inventory.menu.MenuAbstract;
import net.minecraft.core.player.inventory.slot.Slot;
import net.minecraft.core.item.ItemStack;
import net.minecraft.core.item.Items;
import org.jetbrains.annotations.NotNull;
import roomy.betterwithcrucibles.block.TileEntityCrucible;

public class MenuCrucible extends MenuAbstract {
	public final TileEntityCrucible crucible;
	private int lastCookTime = 0;
	private int lastMaxCookTime = 0;

	public MenuCrucible(ContainerInventory playerInv, TileEntityCrucible crucible) {
		this.crucible = crucible;

		for (int row = 0; row < 5; row++) {
			for (int col = 0; col < 9; col++) {
				this.addSlot(new Slot(crucible, col + row * 9, 8 + col * 18, 8 + row * 18));
			}
		}

		this.addSlot(new Slot(crucible, TileEntityCrucible.SLOT_FUEL, 176, 53) {
			@Override
			public boolean mayPlace(ItemStack itemstack) {
				return itemstack != null && itemstack.itemID == Items.NETHERCOAL.id;
			}
		});

		for (int row = 0; row < 3; row++) {
			for (int col = 0; col < 9; col++) {
				this.addSlot(new Slot(playerInv, col + row * 9 + 9, 8 + col * 18, 102 + row * 18));
			}
		}

		for (int col = 0; col < 9; col++) {
			this.addSlot(new Slot(playerInv, col, 8 + col * 18, 160));
		}
	}

	@Override
	public void broadcastChanges() {
		super.broadcastChanges();
		for (ContainerListener listener : this.containerListeners) {
			if (lastCookTime != crucible.currentCookTime) {
				listener.updateCraftingInventoryInfo(this, 0, crucible.currentCookTime);
			}
			if (lastMaxCookTime != crucible.maxCookTime) {
				listener.updateCraftingInventoryInfo(this, 1, crucible.maxCookTime);
			}
		}
		lastCookTime = crucible.currentCookTime;
		lastMaxCookTime = crucible.maxCookTime;
	}

	@Override
	public void setData(int id, int value) {
		if (id == 0) crucible.currentCookTime = value;
		if (id == 1) crucible.maxCookTime = value;
	}

	@Override
	public boolean stillValid(@NotNull Player player) {
		return crucible.stillValid(player);
	}

	@Override
	public IntList getMoveSlots(@NotNull InventoryAction action, @NotNull Slot slot, int target, Player player) {
		if (slot.index >= 0 && slot.index < 45) return this.getSlots(0, 45, false);
		if (slot.index == 45) return this.getSlots(45, 1, false);
		if (slot.index >= 46 && slot.index < 82) return this.getSlots(46, 36, false);
		return null;
	}

	@Override
	public IntList getTargetSlots(@NotNull InventoryAction action, @NotNull Slot slot, int target, Player player) {
		if (slot.index >= 46 && slot.index < 82) {
			if (slot.hasItem() && slot.getItemStack().itemID == Items.NETHERCOAL.id) {
				return this.getSlots(45, 1, false);
			}
			return this.getSlots(0, 45, false);
		}
		if (slot.index >= 0 && slot.index < 46) {
			return this.getSlots(46, 36, true);
		}
		return null;
	}
}