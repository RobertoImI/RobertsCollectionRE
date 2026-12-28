package net.mcreator.robertscollection.client.gui;

import net.minecraft.world.level.Level;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.network.chat.Component;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.GuiGraphics;

import net.mcreator.robertscollection.world.inventory.GUICollection5Menu;
import net.mcreator.robertscollection.network.GUICollection5ButtonMessage;
import net.mcreator.robertscollection.init.RobertsCollectionModScreens;
import net.mcreator.robertscollection.RobertsCollectionMod;

import com.mojang.blaze3d.systems.RenderSystem;

public class GUICollection5Screen extends AbstractContainerScreen<GUICollection5Menu> implements RobertsCollectionModScreens.ScreenAccessor {
	private final Level world;
	private final int x, y, z;
	private final Player entity;
	private boolean menuStateUpdateActive = false;
	Button button_open_box;

	public GUICollection5Screen(GUICollection5Menu container, Inventory inventory, Component text) {
		super(container, inventory, text);
		this.world = container.world;
		this.x = container.x;
		this.y = container.y;
		this.z = container.z;
		this.entity = container.entity;
		this.imageWidth = 173;
		this.imageHeight = 55;
	}

	@Override
	public void updateMenuState(int elementType, String name, Object elementState) {
		menuStateUpdateActive = true;
		menuStateUpdateActive = false;
	}

	private static final ResourceLocation texture = ResourceLocation.parse("roberts_collection:textures/screens/gui_collection_5.png");

	@Override
	public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTicks) {
		this.renderBackground(guiGraphics);
		super.render(guiGraphics, mouseX, mouseY, partialTicks);
		this.renderTooltip(guiGraphics, mouseX, mouseY);
	}

	@Override
	protected void renderBg(GuiGraphics guiGraphics, float partialTicks, int mouseX, int mouseY) {
		RenderSystem.setShaderColor(1, 1, 1, 1);
		RenderSystem.enableBlend();
		RenderSystem.defaultBlendFunc();
		guiGraphics.blit(texture, this.leftPos, this.topPos, 0, 0, this.imageWidth, this.imageHeight, this.imageWidth, this.imageHeight);
		RenderSystem.disableBlend();
	}

	@Override
	public boolean keyPressed(int key, int b, int c) {
		if (key == 256) {
			this.minecraft.player.closeContainer();
			return true;
		}
		return super.keyPressed(key, b, c);
	}

	@Override
	protected void renderLabels(GuiGraphics guiGraphics, int mouseX, int mouseY) {
		guiGraphics.drawString(this.font, Component.translatable("gui.roberts_collection.gui_collection_5.label_roberts_collection_box_1"), 20, 11, -12829636, false);
	}

	@Override
	public void init() {
		super.init();
		button_open_box = Button.builder(Component.translatable("gui.roberts_collection.gui_collection_5.button_open_box"), e -> {
			int x = GUICollection5Screen.this.x;
			int y = GUICollection5Screen.this.y;
			if (true) {
				RobertsCollectionMod.PACKET_HANDLER.sendToServer(new GUICollection5ButtonMessage(0, x, y, z));
				GUICollection5ButtonMessage.handleButtonAction(entity, 0, x, y, z);
			}
		}).bounds(this.leftPos + 54, this.topPos + 25, 66, 20).build();
		this.addRenderableWidget(button_open_box);
	}
}