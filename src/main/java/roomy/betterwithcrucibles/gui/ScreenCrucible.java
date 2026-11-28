package roomy.betterwithcrucibles.gui;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.container.ScreenContainerAbstract;
import net.minecraft.client.render.renderer.GLRenderer;
import net.minecraft.core.player.inventory.container.ContainerInventory;
import roomy.betterwithcrucibles.block.TileEntityCrucible;
import roomy.betterwithcrucibles.inventory.MenuCrucible;

@Environment(EnvType.CLIENT)
public class ScreenCrucible extends ScreenContainerAbstract {
	private final TileEntityCrucible crucible;

	public ScreenCrucible(ContainerInventory playerInv, TileEntityCrucible crucible) {
		super(new MenuCrucible(playerInv, crucible));
		this.crucible = crucible;
		this.xSize = 200;
		this.ySize = 184;
	}

	@Override
	protected void drawGuiContainerForegroundLayer() {}

	@Override
	protected void drawGuiContainerBackgroundLayer(float partialTick) {
		this.mc.textureManager.loadTexture("/assets/betterwithcrucibles/textures/gui/crucible.png").bind();
		GLRenderer.setColor4f(1.0F, 1.0F, 1.0F, 1.0F);
		int x = (this.width - this.xSize) / 2;
		int y = (this.height - this.ySize) / 2;
		this.drawTexturedModalRect(x, y, 0, 0, this.xSize, this.ySize);

		if (this.crucible.currentCookTime > 0) {
			int remaining = 15 - this.crucible.getCookProgressScaled(15);
			if (remaining > 0) {
				this.drawTexturedModalRect(x + 177, y + 35 + (15 - remaining), 200, 15 - remaining, 15, remaining);
			}
		}
	}
}