package roomy.betterwithcrucibles;

import net.fabricmc.api.ModInitializer;
import net.minecraft.core.block.Block;
import net.minecraft.core.block.Blocks;
import net.minecraft.core.block.tag.BlockTags;
import net.minecraft.core.item.Items;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import roomy.betterwithcrucibles.block.BlockLogicCrucible;
import roomy.betterwithcrucibles.block.TileEntityCrucible;
import turniplabs.halplibe.HalpLibe;
import turniplabs.halplibe.event.defs.CommonEvents;
import turniplabs.halplibe.helper.BlockBuilder;
import turniplabs.halplibe.helper.EntityHelper;
import turniplabs.halplibe.helper.RecipeBuilder;
import turniplabs.halplibe.helper.creativeInventory.CreativeInventoryPlacement;
import turniplabs.halplibe.util.dependency.Key;

public class BetterWithCrucibles implements ModInitializer {
	public static final String MOD_ID = HalpLibe.registerMod("betterwithcrucibles", true);
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	public static Block<?> CRUCIBLE;

	@Override
	public void onInitialize() {
		CommonEvents.BEFORE_GAME_START.listen(Key.of(MOD_ID), this::beforeGameStart);
		CommonEvents.AFTER_GAME_START.listen(Key.of(MOD_ID), this::afterGameStart);
		CommonEvents.RECIPES_NAMESPACE_INIT.listen(Key.of(MOD_ID), () -> RecipeBuilder.initNameSpace(MOD_ID));
		CommonEvents.RECIPES_READY.listen(Key.of(MOD_ID), this::onRecipesReady);
		LOGGER.info("Better With Crucibles initialized.");
	}

	public void beforeGameStart() {
		CRUCIBLE = new BlockBuilder(MOD_ID)
			.setHardness(3.5f)
			.setResistance(10.0f)
			.setLightOpacity(0)
			.setUseInternalLight()
			.setTags(BlockTags.MINEABLE_BY_PICKAXE)
			.setCreativeInventoryPlacement(new CreativeInventoryPlacement.After(() -> Blocks.FURNACE_STONE_IDLE))
			.build("crucible", 2000, BlockLogicCrucible::new);

		EntityHelper.addMapping(TileEntityCrucible.class, CRUCIBLE.namespaceId());
	}

	public void afterGameStart() {
		CrucibleRecipes.loadOrCreateConfig();
	}

	public void onRecipesReady() {
		RecipeBuilder.Shaped(MOD_ID, "DQD", "BSB", "BNB")
			.addInput('D', Items.DIAMOND)
			.addInput('Q', Items.QUARTZ)
			.addInput('B', Blocks.BRICK_CLAY)
			.addInput('S', Items.BUCKET_STEEL)
			.addInput('N', Items.NETHERCOAL)
			.setConsumeContainer(true)
			.create("crucible", CRUCIBLE.getDefaultStack());
	}
}