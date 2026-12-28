package net.mcreator.robertscollection.world.inventory;

import net.minecraft.core.BlockPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

import net.mcreator.robertscollection.init.RobertsCollectionModMenus;

public class GUICollection4Menu extends AbstractContainerMenu {
	public final Level world;
	public final Player entity;
	public int x, y, z;

	public GUICollection4Menu(int id, Inventory inv, FriendlyByteBuf extraData) {
		super(RobertsCollectionModMenus.GUI_COLLECTION_4.get(), id);
		this.entity = inv.player;
		this.world = inv.player.level();
		if (extraData != null) {
			BlockPos pos = extraData.readBlockPos();
			this.x = pos.getX();
			this.y = pos.getY();
			this.z = pos.getZ();
		}
	}

	@Override
	public boolean stillValid(Player player) {
		return true;
	}

	@Override
	public ItemStack quickMoveStack(Player playerIn, int index) {
		return ItemStack.EMPTY;
	}
}
