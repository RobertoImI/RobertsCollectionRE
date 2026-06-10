/*
*	MCreator note: This file will be REGENERATED on each build.
*/
package net.mcreator.robertscollection.init;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.event.village.WandererTradesEvent;
import net.minecraftforge.common.BasicItemListing;

import net.minecraft.world.item.Items;
import net.minecraft.world.item.ItemStack;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.FORGE)
public class RobertsCollectionModTrades {
	@SubscribeEvent
	public static void registerWanderingTrades(WandererTradesEvent event) {
		event.getGenericTrades().add(new BasicItemListing(new ItemStack(Items.EMERALD, 3),

				new ItemStack(RobertsCollectionModBlocks.COLLECTION_BOX_1.get()), 5, 0, 0f));
		event.getGenericTrades().add(new BasicItemListing(new ItemStack(Items.EMERALD, 3),

				new ItemStack(RobertsCollectionModBlocks.COLLECTION_BOX_2.get()), 5, 0, 0f));
		event.getGenericTrades().add(new BasicItemListing(new ItemStack(Items.EMERALD, 3),

				new ItemStack(RobertsCollectionModBlocks.COLLECTION_BOX_3.get()), 5, 0, 0f));
		event.getGenericTrades().add(new BasicItemListing(new ItemStack(Items.EMERALD, 8),

				new ItemStack(RobertsCollectionModBlocks.SPECIAL_ALEX.get()), 2, 0, 0f));
		event.getGenericTrades().add(new BasicItemListing(new ItemStack(Items.EMERALD, 8),

				new ItemStack(RobertsCollectionModBlocks.SPECIAL_STEVE.get()), 2, 0, 0f));
		event.getGenericTrades().add(new BasicItemListing(new ItemStack(Items.EMERALD, 8),

				new ItemStack(RobertsCollectionModBlocks.THE_OVERWORLD.get()), 2, 0, 0f));
		event.getGenericTrades().add(new BasicItemListing(new ItemStack(Items.EMERALD, 8),

				new ItemStack(RobertsCollectionModBlocks.WALTER_WHITE.get()), 2, 0, 0f));
		event.getGenericTrades().add(new BasicItemListing(new ItemStack(Items.EMERALD, 12),

				new ItemStack(RobertsCollectionModBlocks.JINX_ARCANE.get()), 1, 0, 0f));
		event.getGenericTrades().add(new BasicItemListing(new ItemStack(Items.EMERALD, 5),

				new ItemStack(RobertsCollectionModBlocks.EKKO.get()), 2, 0, 0f));
		event.getGenericTrades().add(new BasicItemListing(new ItemStack(Items.EMERALD, 5),

				new ItemStack(RobertsCollectionModBlocks.JAYCE.get()), 2, 0, 0f));
		event.getGenericTrades().add(new BasicItemListing(new ItemStack(Items.EMERALD, 5),

				new ItemStack(RobertsCollectionModBlocks.SILCO.get()), 2, 0, 0f));
		event.getGenericTrades().add(new BasicItemListing(new ItemStack(Items.EMERALD, 5),

				new ItemStack(RobertsCollectionModBlocks.VIKTOR.get()), 2, 0, 0f));
		event.getGenericTrades().add(new BasicItemListing(new ItemStack(Items.EMERALD, 5),

				new ItemStack(RobertsCollectionModBlocks.SAN_PRINCESS_MONONOKE.get()), 2, 0, 0f));
		event.getGenericTrades().add(new BasicItemListing(new ItemStack(Items.EMERALD, 3),

				new ItemStack(RobertsCollectionModBlocks.COLLECTION_BOX_4.get()), 5, 0, 0f));
	}
}