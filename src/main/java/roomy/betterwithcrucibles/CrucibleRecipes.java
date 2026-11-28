package roomy.betterwithcrucibles;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import net.minecraft.core.Global;
import net.minecraft.core.data.registry.Registries;
import net.minecraft.core.item.Item;
import net.minecraft.core.item.ItemStack;
import net.minecraft.core.item.Items;
import net.minecraft.core.block.Blocks;
import net.minecraft.core.item.IItemConvertible;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.lang.reflect.Type;
import java.util.*;

public class CrucibleRecipes {
	public static class OutputEntry {
		public String item;
		public int count;

		public OutputEntry() {}

		public OutputEntry(String item, int count) {
			this.item = item;
			this.count = count;
		}
	}

    public static int cookTimeTicks = 300;

	public static class ConfigData {
		public int cookTimeTicks = 300;
		public Map<String, List<OutputEntry>> recipes = new LinkedHashMap<>();
	}

	private static final Map<String, List<OutputEntry>> RECIPES = new LinkedHashMap<>();
	private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();

	public static void loadOrCreateConfig() {
		RECIPES.clear();
		File configDir = new File(Global.accessor.getMinecraftDir(), "config");
		if (!configDir.exists()) configDir.mkdirs();
		File file = new File(configDir, "betterwithcrucibles_recipes.json");

		if (!file.exists()) {
			populateDefaults();
			ConfigData data = new ConfigData();
			data.cookTimeTicks = cookTimeTicks;
			data.recipes.putAll(RECIPES);
			try (FileWriter writer = new FileWriter(file)) {
				GSON.toJson(data, writer);
			} catch (Exception e) {
				BetterWithCrucibles.LOGGER.error("Failed to write crucible recipes config", e);
			}
		} else {
			try (FileReader reader = new FileReader(file)) {
				ConfigData data = GSON.fromJson(reader, ConfigData.class);
				if (data != null) {
					cookTimeTicks = data.cookTimeTicks > 0 ? data.cookTimeTicks : 300;
					if (data.recipes != null) RECIPES.putAll(data.recipes);
				}
			} catch (Exception e) {
				BetterWithCrucibles.LOGGER.error("Failed to read crucible recipes config", e);
				populateDefaults();
			}
		}
	}

	private static void populateDefaults() {
		// iron
		add(Items.ARMOR_HELMET_IRON, out(Items.INGOT_IRON, 5));
		add(Items.ARMOR_CHESTPLATE_IRON, out(Items.INGOT_IRON, 8));
		add(Items.ARMOR_LEGGINGS_IRON, out(Items.INGOT_IRON, 7));
		add(Items.ARMOR_BOOTS_IRON, out(Items.INGOT_IRON, 4));
		add(Items.TOOL_SWORD_IRON, out(Items.INGOT_IRON, 2));
		add(Items.TOOL_PICKAXE_IRON, out(Items.INGOT_IRON, 3));
		add(Items.TOOL_AXE_IRON, out(Items.INGOT_IRON, 3));
		add(Items.TOOL_SHOVEL_IRON, out(Items.INGOT_IRON, 1));
		add(Items.TOOL_HOE_IRON, out(Items.INGOT_IRON, 2));
		add(Items.ARMOR_WOLF_IRON, out(Items.INGOT_IRON, 7));
		add(Items.TOOL_FIRESTRIKER_IRON, out(Items.INGOT_IRON, 1), out(Items.FLINT, 1));
		add(Blocks.TRAPDOOR_IRON, out(Items.INGOT_IRON, 6));
		add(Items.DOOR_IRON, out(Items.INGOT_IRON, 6));
		add(Items.BUCKET_IRON, out(Items.INGOT_IRON, 3));
		add(Blocks.MESH, out(Items.INGOT_IRON, 1));
		add(Blocks.BRICK_IRON, out(Items.INGOT_IRON, 1));
		add(Blocks.STAIRS_BRICK_IRON, out(Items.INGOT_IRON, 1));
		add(Blocks.SPIKES, out(Items.INGOT_IRON, 3), out(Items.DUST_REDSTONE, 1));
		add(Blocks.BRAZIER_INACTIVE, out(Items.INGOT_IRON, 4));
		add(Items.TOOL_SHEARS, out(Items.INGOT_IRON, 2));
		add(Blocks.FENCE_CHAINLINK, out(Items.INGOT_IRON, 4), out(Items.CHAINLINK, 2));
		add(Items.TOOL_COMPASS, out(Items.INGOT_IRON, 4), out(Items.DUST_REDSTONE, 1));
		add(Items.PAINTBRUSH, out(Items.INGOT_IRON, 1));
		add(Blocks.TROMMEL_IDLE, out(Items.INGOT_IRON, 8));
		add(Items.MINECART, out(Items.INGOT_IRON, 5));
		add(Items.MINECART_FURNACE, out(Items.INGOT_IRON, 5), out(Blocks.FURNACE_STONE_IDLE, 1));
		add(Items.MINECART_CHEST, out(Items.INGOT_IRON, 5));

		// gold
		add(Items.ARMOR_HELMET_GOLD, out(Items.INGOT_GOLD, 5));
		add(Items.ARMOR_CHESTPLATE_GOLD, out(Items.INGOT_GOLD, 8));
		add(Items.ARMOR_LEGGINGS_GOLD, out(Items.INGOT_GOLD, 7));
		add(Items.ARMOR_BOOTS_GOLD, out(Items.INGOT_GOLD, 4));
		add(Items.TOOL_SWORD_GOLD, out(Items.INGOT_GOLD, 2));
		add(Items.TOOL_PICKAXE_GOLD, out(Items.INGOT_GOLD, 3));
		add(Items.TOOL_AXE_GOLD, out(Items.INGOT_GOLD, 3));
		add(Items.TOOL_SHOVEL_GOLD, out(Items.INGOT_GOLD, 1));
		add(Items.TOOL_HOE_GOLD, out(Items.INGOT_GOLD, 2));
		add(Items.ARMOR_WOLF_GOLD, out(Items.INGOT_GOLD, 7));
		add(Blocks.MESH_GOLD, out(Items.INGOT_GOLD, 1));
		add(Blocks.BRICK_GOLD, out(Items.INGOT_GOLD, 1));
		add(Blocks.STAIRS_BRICK_GOLD, out(Items.INGOT_GOLD, 1));
		add(Items.TOOL_CLOCK, out(Items.INGOT_GOLD, 4), out(Items.DUST_REDSTONE, 1));

		// diamond
		add(Items.ARMOR_HELMET_DIAMOND, out(Items.DIAMOND, 5));
		add(Items.ARMOR_CHESTPLATE_DIAMOND, out(Items.DIAMOND, 8));
		add(Items.ARMOR_LEGGINGS_DIAMOND, out(Items.DIAMOND, 7));
		add(Items.ARMOR_BOOTS_DIAMOND, out(Items.DIAMOND, 4));
		add(Items.TOOL_SWORD_DIAMOND, out(Items.DIAMOND, 2));
		add(Items.TOOL_PICKAXE_DIAMOND, out(Items.DIAMOND, 3));
		add(Items.TOOL_AXE_DIAMOND, out(Items.DIAMOND, 3));
		add(Items.TOOL_SHOVEL_DIAMOND, out(Items.DIAMOND, 1));
		add(Items.TOOL_HOE_DIAMOND, out(Items.DIAMOND, 2));
		add(Items.ARMOR_WOLF_DIAMOND, out(Items.DIAMOND, 7));
		add(Blocks.JUKEBOX, out(Items.DIAMOND, 1));
		add(Blocks.BRICK_DIAMOND, out(Items.DIAMOND, 1));
		add(Blocks.STAIRS_BRICK_DIAMOND, out(Items.DIAMOND, 1));

		// steel, gets refunded as crude steel
		add(Items.ARMOR_HELMET_STEEL, out(Items.INGOT_STEEL_CRUDE, 15));
		add(Items.ARMOR_CHESTPLATE_STEEL, out(Items.INGOT_STEEL_CRUDE, 24));
		add(Items.ARMOR_LEGGINGS_STEEL, out(Items.INGOT_STEEL_CRUDE, 21));
		add(Items.ARMOR_BOOTS_STEEL, out(Items.INGOT_STEEL_CRUDE, 12));
		add(Items.TOOL_SWORD_STEEL, out(Items.INGOT_STEEL_CRUDE, 6));
		add(Items.TOOL_PICKAXE_STEEL, out(Items.INGOT_STEEL_CRUDE, 9));
		add(Items.TOOL_AXE_STEEL, out(Items.INGOT_STEEL_CRUDE, 9));
		add(Items.TOOL_SHOVEL_STEEL, out(Items.INGOT_STEEL_CRUDE, 3));
		add(Items.TOOL_HOE_STEEL, out(Items.INGOT_STEEL_CRUDE, 6));
		add(Items.ARMOR_WOLF_STEEL, out(Items.INGOT_STEEL_CRUDE, 21));
		add(Items.TOOL_FIRESTRIKER_STEEL, out(Items.INGOT_STEEL_CRUDE, 3), out(Items.FLINT, 1));
		add(Blocks.TRAPDOOR_STEEL, out(Items.INGOT_STEEL_CRUDE, 1));
		add(Items.DOOR_STEEL, out(Items.INGOT_STEEL_CRUDE, 3));
		add(Items.BUCKET_STEEL, out(Items.INGOT_STEEL_CRUDE, 11));
		add(Blocks.BRICK_STEEL, out(Items.INGOT_STEEL_CRUDE, 1));
		add(Blocks.STAIRS_BRICK_STEEL, out(Items.INGOT_STEEL_CRUDE, 1));
		add(Items.HANDCANNON_UNLOADED, out(Items.INGOT_STEEL_CRUDE, 6));
		add(Items.TOOL_SHEARS_STEEL, out(Items.INGOT_STEEL_CRUDE, 6));
		add(Blocks.FENCE_STEEL, out(Items.INGOT_STEEL_CRUDE, 14));

		// redstone
		add(Blocks.PISTON_BASE, out(Items.INGOT_IRON, 1), out(Items.DUST_REDSTONE, 1));
		add(Blocks.PISTON_BASE_STEEL, out(Items.INGOT_STEEL_CRUDE, 6), out(Items.DUST_REDSTONE, 1));
		add(Blocks.PISTON_BASE_STICKY, out(Items.INGOT_IRON, 1), out(Items.DUST_REDSTONE, 1), out(Items.SLIMEBALL, 1));
		add(Blocks.CONDUIT, out(Items.RUBYGLASS, 2), out(Items.DUST_REDSTONE, 3));
		add(Blocks.ACTIVATOR, out(Items.DUST_REDSTONE, 4), out(Items.RUBYGLASS, 2));
		add(Blocks.MATCHER, out(Items.QUARTZ, 2), out(Items.DUST_REDSTONE, 3), out(Items.RUBYGLASS, 2));
		add(Blocks.MOTION_SENSOR_IDLE, out(Items.QUARTZ, 1), out(Items.DUST_REDSTONE, 3), out(Items.RUBYGLASS, 2));
		add(Blocks.DISPENSER_COBBLE_STONE, out(Items.DUST_REDSTONE, 1));

		// gems
		add(Blocks.BRICK_OLIVINE, out(Items.OLIVINE, 1));
		add(Blocks.STAIRS_BRICK_OLIVINE, out(Items.OLIVINE, 1));
		add(Blocks.BRICK_LAPIS, out(Items.DYE, 1));
		add(Blocks.STAIRS_BRICK_LAPIS, out(Items.DYE, 1));
		add(Blocks.BRICK_QUARTZ, out(Items.QUARTZ, 1));
		add(Blocks.STAIRS_BRICK_QUARTZ, out(Items.QUARTZ, 1));
		add(Blocks.BRICK_RUBYGLASS, out(Items.RUBYGLASS, 1));
		add(Blocks.STAIRS_BRICK_RUBYGLASS, out(Items.RUBYGLASS, 1));

        // foodstuffs
		add(Items.FOOD_PORKCHOP_RAW, out(Items.FOOD_PORKCHOP_COOKED, 1));
		add(Items.FOOD_VENISON_RAW, out(Items.FOOD_VENISON_COOKED, 1));
		add(Items.DOUGH, out(Items.FOOD_BREAD, 1));
		add(Items.FOOD_FISH_RAW, out(Items.FOOD_FISH_COOKED, 1));
		add(Items.FOOD_APPLE_GOLD, out(Items.INGOT_GOLD, 8), out(Items.FOOD_APPLE, 1));

		// chainmail
		add(Items.ARMOR_HELMET_CHAINMAIL, out(Items.CHAINLINK, 5));
		add(Items.ARMOR_CHESTPLATE_CHAINMAIL, out(Items.CHAINLINK, 8));
		add(Items.ARMOR_LEGGINGS_CHAINMAIL, out(Items.CHAINLINK, 7));
		add(Items.ARMOR_BOOTS_CHAINMAIL, out(Items.CHAINLINK, 4));
		add(Items.ARMOR_WOLF_CHAINMAIL, out(Items.CHAINLINK, 7));
	}

	private static void add(IItemConvertible input, OutputEntry... outputs) {
		RECIPES.put(input.asItem().namespaceID.toString(), Arrays.asList(outputs));
	}

	private static OutputEntry out(IItemConvertible item, int count) {
		return new OutputEntry(item.asItem().namespaceID.toString(), count);
	}

	private static void add(Item input, OutputEntry... outputs) {
		RECIPES.put(input.namespaceID.toString(), Arrays.asList(outputs));
	}

	private static OutputEntry out(Item item, int count) {
		return new OutputEntry(item.namespaceID.toString(), count);
	}

	private static void add(String inputKey, OutputEntry... outputs) {
		RECIPES.put(inputKey, Arrays.asList(outputs));
	}

	private static OutputEntry out(String item, int count) {
		return new OutputEntry(item, count);
	}

	public static List<ItemStack> getOutputs(ItemStack input) {
		if (input == null || input.getItem() == null) return null;
		String key = input.getItem().namespaceID.toString();
		List<OutputEntry> entries = RECIPES.get(key);
		if (entries == null || entries.isEmpty()) return null;

		List<ItemStack> result = new ArrayList<>();
		for (OutputEntry entry : entries) {
			Item outItem = Item.itemsList != null ? findItemByKey(entry.item) : null;
			if (outItem != null && entry.count > 0) {
				result.add(new ItemStack(outItem, entry.count));
			}
		}
		return result.isEmpty() ? null : result;
	}

	private static Item findItemByKey(String key) {
		for (Item item : Item.itemsList) {
			if (item != null && key.equals(item.namespaceID.toString())) {
				return item;
			}
		}
		return null;
	}
}