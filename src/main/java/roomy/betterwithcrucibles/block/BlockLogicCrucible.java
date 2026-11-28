package roomy.betterwithcrucibles.block;

import net.minecraft.client.Minecraft;
import net.minecraft.core.block.Block;
import net.minecraft.core.block.BlockLogic;
import net.minecraft.core.block.entity.TileEntity;
import net.minecraft.core.block.material.Materials;
import net.minecraft.core.entity.player.Player;
import net.minecraft.core.util.helper.Side;
import net.minecraft.core.world.World;
import net.minecraft.core.world.pos.TilePosc;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import roomy.betterwithcrucibles.gui.ScreenCrucible;

public class BlockLogicCrucible extends BlockLogic {
	public BlockLogicCrucible(Block<?> block) {
		super(block, Materials.STONE);
		block.withEntity(TileEntityCrucible::new);
	}

	@Override
	public boolean isCubeShaped() {
		return false;
	}

	@Override
	public boolean isSolidRender() {
		return false;
	}

	@Override
	public boolean onInteracted(@NotNull World world, @NotNull TilePosc tilePos, @NotNull Player player, @Nullable Side side, double xHit, double yHit) {
		if (!world.isClientSide) {
			TileEntity te = world.getTileEntity(tilePos);
			if (te instanceof TileEntityCrucible) {
				Minecraft.getMinecraft().displayScreen(new ScreenCrucible(player.inventory, (TileEntityCrucible) te));
			}
		}
		return true;
	}
}