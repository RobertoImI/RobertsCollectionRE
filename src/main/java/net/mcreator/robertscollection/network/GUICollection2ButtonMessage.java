package net.mcreator.robertscollection.network;

import net.neoforged.neoforge.network.handling.IPayloadContext;

import net.minecraft.core.BlockPos;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;

import net.mcreator.robertscollection.RobertsCollectionMod;
import net.mcreator.robertscollection.catalog.RCCatalogRewards;

public record GUICollection2ButtonMessage(int buttonID, int x, int y, int z) implements CustomPacketPayload {
	public static final Type<GUICollection2ButtonMessage> TYPE = new Type<>(ResourceLocation.fromNamespaceAndPath(RobertsCollectionMod.MODID, "gui_collection_2_buttons"));
	public static final StreamCodec<RegistryFriendlyByteBuf, GUICollection2ButtonMessage> STREAM_CODEC = StreamCodec.of((RegistryFriendlyByteBuf buffer, GUICollection2ButtonMessage message) -> {
		buffer.writeInt(message.buttonID);
		buffer.writeInt(message.x);
		buffer.writeInt(message.y);
		buffer.writeInt(message.z);
	}, (RegistryFriendlyByteBuf buffer) -> new GUICollection2ButtonMessage(buffer.readInt(), buffer.readInt(), buffer.readInt(), buffer.readInt()));

	@Override
	public Type<GUICollection2ButtonMessage> type() {
		return TYPE;
	}

	public static void handleData(final GUICollection2ButtonMessage message, final IPayloadContext context) {
		context.enqueueWork(() -> {
			if (message.buttonID == 0 && context.player() instanceof ServerPlayer player)
				RCCatalogRewards.openBox(player, 2, new BlockPos(message.x, message.y, message.z));
		});
	}
}
