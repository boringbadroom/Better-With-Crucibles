package roomy.betterwithcrucibles.block;

import com.mojang.nbt.tags.CompoundTag;
import com.mojang.nbt.tags.ListTag;
import net.minecraft.core.block.Blocks;
import net.minecraft.core.block.entity.TileEntity;
import net.minecraft.core.entity.EntityItem;
import net.minecraft.core.entity.player.Player;
import net.minecraft.core.item.ItemStack;
import net.minecraft.core.item.Items;
import net.minecraft.core.net.packet.Packet;
import net.minecraft.core.net.packet.PacketTileEntityData;
import net.minecraft.core.player.inventory.container.Container;
import net.minecraft.core.world.World;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import roomy.betterwithcrucibles.CrucibleRecipes;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class TileEntityCrucible extends TileEntity implements Container {
	public static final int GRID_SIZE = 45;
	public static final int SLOT_FUEL = 45;
	public static final int TOTAL_SLOTS = 46;

	private final Random random = new Random();
	private ItemStack[] items = new ItemStack[TOTAL_SLOTS];

	public int currentCookTime = 0;
	public int maxCookTime = CrucibleRecipes.cookTimeTicks;

	@Override
	public int getContainerSize() {
		return TOTAL_SLOTS;
	}

	@Override
	public @Nullable ItemStack getItem(int slot) {
		return items[slot];
	}

	@Override
	public @Nullable ItemStack removeItem(int slot, int takeAmount) {
		if (items[slot] == null) return null;
		if (items[slot].stackSize <= takeAmount) {
			ItemStack stack = items[slot];
			items[slot] = null;
			setChanged();
			return stack;
		}
		ItemStack split = items[slot].splitStack(takeAmount);
		if (items[slot].stackSize <= 0) items[slot] = null;
		setChanged();
		return split;
	}

	@Override
	public void setItem(int slot, @Nullable ItemStack stack) {
		items[slot] = stack;
		if (stack != null && stack.stackSize > getMaxStackSize()) {
			stack.stackSize = getMaxStackSize();
		}
		setChanged();
	}

	@Override
	public @NotNull String getNameTranslationKey() {
		return "container.betterwithcrucibles.crucible.name";
	}

	@Override
	public int getMaxStackSize() {
		return 64;
	}

	public boolean isHeated() {
		if (worldObj == null) return false;
		int below1 = worldObj.getBlockId(tilePos.x, tilePos.y - 1, tilePos.z);
		int below2 = worldObj.getBlockId(tilePos.x, tilePos.y - 2, tilePos.z);
		return below1 == Blocks.FIRE.id() && (below2 == Blocks.NETHERRACK.id() || below2 == Blocks.COBBLE_NETHERRACK.id()) || below1 == Blocks.BRAZIER_ACTIVE.id();
	}

	public boolean hasFuel() {
		return items[SLOT_FUEL] != null && items[SLOT_FUEL].itemID == Items.NETHERCOAL.id && items[SLOT_FUEL].stackSize > 0;
	}

	public boolean hasCookableItems() {
		for (int i = 0; i < GRID_SIZE; i++) {
			if (items[i] != null && CrucibleRecipes.getOutputs(items[i]) != null) {
				return true;
			}
		}
		return false;
	}

	public int getCookProgressScaled(int scale) {
		return maxCookTime == 0 ? 0 : currentCookTime * scale / maxCookTime;
	}

	@Override
	public void tick() {
		if (worldObj != null && worldObj.isClientSide) return;

		if (isHeated() && hasFuel() && hasCookableItems()) {
			currentCookTime++;
			if (currentCookTime >= maxCookTime) {
				currentCookTime = 0;
				cookBatch();
				setChanged();
			}
		} else if (currentCookTime != 0) {
			currentCookTime = 0;
		}
	}

	private void cookBatch() {
		// Consume 1 Nether Coal
		items[SLOT_FUEL].stackSize--;
		if (items[SLOT_FUEL].stackSize <= 0) {
			items[SLOT_FUEL] = null;
		}

		List<ItemStack> pendingOutputs = new ArrayList<>();

		for (int i = 0; i < GRID_SIZE; i++) {
			ItemStack stack = items[i];
			if (stack == null) continue;
			List<ItemStack> outputs = CrucibleRecipes.getOutputs(stack);
			if (outputs == null) continue;

			for (int count = 0; count < stack.stackSize; count++) {
				for (ItemStack out : outputs) {
					pendingOutputs.add(out.copy());
				}
			}
			items[i] = null;
		}

		for (ItemStack out : pendingOutputs) {
			insertIntoGrid(out);
		}
	}

	private void insertIntoGrid(ItemStack stack) {
		for (int i = 0; i < GRID_SIZE && stack.stackSize > 0; i++) {
			ItemStack existing = items[i];
			if (existing != null && existing.isItemEqual(stack) && existing.stackSize < existing.getMaxStackSize()) {
				int space = existing.getMaxStackSize() - existing.stackSize;
				int move = Math.min(space, stack.stackSize);
				existing.stackSize += move;
				stack.stackSize -= move;
			}
		}
		for (int i = 0; i < GRID_SIZE && stack.stackSize > 0; i++) {
			if (items[i] == null) {
				int move = Math.min(stack.getMaxStackSize(), stack.stackSize);
				items[i] = new ItemStack(stack.itemID, move, stack.getMetadata());
				stack.stackSize -= move;
			}
		}
		if (stack.stackSize > 0 && worldObj != null) {
			EntityItem drop = new EntityItem(worldObj, tilePos.x + 0.5, tilePos.y + 1.1, tilePos.z + 0.5, stack.copy());
			worldObj.entityJoinedWorld(drop);
		}
	}

	@Override
	public void readAdditionalData(@NotNull CompoundTag tag) {
		ListTag list = tag.getList("Items");
		items = new ItemStack[TOTAL_SLOTS];
		for (int i = 0; i < list.tagCount(); i++) {
			CompoundTag itemTag = (CompoundTag) list.tagAt(i);
			int slot = itemTag.getByte("Slot") & 255;
			if (slot < TOTAL_SLOTS) {
				items[slot] = ItemStack.readItemStackFromNbt(itemTag);
			}
		}
		currentCookTime = tag.getShort("CookTime");
	}

	@Override
	public void writeAdditionalData(@NotNull CompoundTag tag) {
		tag.putShort("CookTime", (short) currentCookTime);
		ListTag list = new ListTag();
		for (int i = 0; i < TOTAL_SLOTS; i++) {
			if (items[i] != null) {
				CompoundTag itemTag = new CompoundTag();
				itemTag.putByte("Slot", (byte) i);
				items[i].writeToNBT(itemTag);
				list.addTag(itemTag);
			}
		}
		tag.put("Items", list);
	}

	@Override
	public boolean stillValid(@NotNull Player player) {
		if (worldObj == null || worldObj.getTileEntity(tilePos.x, tilePos.y, tilePos.z) != this) return false;
		return player.distanceToSqr(tilePos.x + 0.5, tilePos.y + 0.5, tilePos.z + 0.5) <= 64.0;
	}

	@Override
	public void dropContents(World world, int x, int y, int z) {
		super.dropContents(world, x, y, z);
		for (int i = 0; i < TOTAL_SLOTS; i++) {
			ItemStack stack = items[i];
			if (stack != null) {
				float fx = random.nextFloat() * 0.8F + 0.1F;
				float fy = random.nextFloat() * 0.8F + 0.1F;
				float fz = random.nextFloat() * 0.8F + 0.1F;
				EntityItem entityItem = new EntityItem(world, x + fx, y + fy, z + fz, stack.copy());
				world.entityJoinedWorld(entityItem);
				items[i] = null;
			}
		}
	}

	@Override
	public Packet getDescriptionPacket() {
		return new PacketTileEntityData(this);
	}

	@Override
	public void sort() {}
}