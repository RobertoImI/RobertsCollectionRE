package net.mcreator.robertscollection.network;

import net.minecraftforge.network.NetworkEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;

import net.minecraft.world.entity.player.Player;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.core.BlockPos;

import net.mcreator.robertscollection.catalog.RCCatalogRewards;
import net.mcreator.robertscollection.RobertsCollectionMod;

import java.util.function.Supplier;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD)
public class GUICollection1ButtonMessage {
	private final int buttonID, x, y, z;

	public GUICollection1ButtonMessage(FriendlyByteBuf buffer) {
		this.buttonID = buffer.readInt();
		this.x = buffer.readInt();
		this.y = buffer.readInt();
		this.z = buffer.readInt();
	}

	public GUICollection1ButtonMessage(int buttonID, int x, int y, int z) {
		this.buttonID = buttonID;
		this.x = x;
		this.y = y;
		this.z = z;
	}

	public static void buffer(GUICollection1ButtonMessage message, FriendlyByteBuf buffer) {
		buffer.writeInt(message.buttonID);
		buffer.writeInt(message.x);
		buffer.writeInt(message.y);
		buffer.writeInt(message.z);
	}

	public static void handler(GUICollection1ButtonMessage message, Supplier<NetworkEvent.Context> contextSupplier) {
		NetworkEvent.Context context = contextSupplier.get();
		context.enqueueWork(() -> {
			Player entity = context.getSender();
			int buttonID = message.buttonID;
			int x = message.x;
			int y = message.y;
			int z = message.z;
			handleButtonAction(entity, buttonID, x, y, z);
		});
		context.setPacketHandled(true);
	}

	public static void handleButtonAction(Player entity, int buttonID, int x, int y, int z) {
		if (buttonID == 0 && entity instanceof net.minecraft.server.level.ServerPlayer serverPlayer)
			RCCatalogRewards.openBox(serverPlayer, 1, new BlockPos(x, y, z));
	}

	@SubscribeEvent
	public static void registerMessage(FMLCommonSetupEvent event) {
		RobertsCollectionMod.addNetworkMessage(GUICollection1ButtonMessage.class, GUICollection1ButtonMessage::buffer, GUICollection1ButtonMessage::new, GUICollection1ButtonMessage::handler);
	}
}