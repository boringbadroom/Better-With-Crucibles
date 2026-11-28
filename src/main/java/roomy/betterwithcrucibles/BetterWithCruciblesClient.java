package roomy.betterwithcrucibles;

import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.render.block.model.BlockModelDispatcher;
import net.minecraft.client.render.block.model.generic.BlockModelGeneric;
import turniplabs.halplibe.event.defs.ClientEvents;
import turniplabs.halplibe.util.dependency.Key;

public class BetterWithCruciblesClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		ClientEvents.BLOCK_MODEL_RELOAD.listen(Key.of(BetterWithCrucibles.MOD_ID), dispatcher -> {
			dispatcher.addDispatch(new BlockModelGeneric<>(
				BetterWithCrucibles.CRUCIBLE,
				BlockModelDispatcher.loadDataModel("betterwithcrucibles:block/crucible")
			));
		});
	}
}