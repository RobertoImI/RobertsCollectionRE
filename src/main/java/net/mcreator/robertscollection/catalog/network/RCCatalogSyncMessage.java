package net.mcreator.robertscollection.catalog.network;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.neoforge.network.PacketDistributor;
import net.neoforged.neoforge.network.handling.IPayloadContext;
import net.mcreator.robertscollection.RobertsCollectionMod;
import net.mcreator.robertscollection.catalog.RCCatalogProgress;
import net.mcreator.robertscollection.catalog.client.RCCatalogClientState;

import java.util.LinkedHashSet;
import java.util.Set;
import java.util.UUID;

/** Server to client: progress of the player, and optionally the order to open the catalog. */
public record RCCatalogSyncMessage(Set<String> owned, Set<String> discovered, boolean openScreen) implements CustomPacketPayload {
    public static final Type<RCCatalogSyncMessage> TYPE = new Type<>(ResourceLocation.fromNamespaceAndPath(RobertsCollectionMod.MODID, "catalog_sync"));
    public static final StreamCodec<RegistryFriendlyByteBuf, RCCatalogSyncMessage> STREAM_CODEC = StreamCodec.of((RegistryFriendlyByteBuf buffer, RCCatalogSyncMessage message) -> {
        writeIds(buffer, message.owned);
        writeIds(buffer, message.discovered);
        buffer.writeBoolean(message.openScreen);
    }, (RegistryFriendlyByteBuf buffer) -> new RCCatalogSyncMessage(readIds(buffer), readIds(buffer), buffer.readBoolean()));

    @Override
    public Type<RCCatalogSyncMessage> type() { return TYPE; }

    private static void writeIds(RegistryFriendlyByteBuf buffer, Set<String> ids) {
        buffer.writeVarInt(ids.size());
        for (String id : ids) buffer.writeUtf(id);
    }

    private static Set<String> readIds(RegistryFriendlyByteBuf buffer) {
        Set<String> ids = new LinkedHashSet<>();
        int size = buffer.readVarInt();
        for (int index = 0; index < size; index++) ids.add(buffer.readUtf());
        return ids;
    }

    // Only runs on the client: the message is registered with playToClient.
    public static void handleData(final RCCatalogSyncMessage message, final IPayloadContext context) {
        context.enqueueWork(() -> RCCatalogClientState.receive(message.owned, message.discovered, message.openScreen));
    }

    public static void send(ServerPlayer player, boolean openScreen) {
        PacketDistributor.sendToPlayer(player, new RCCatalogSyncMessage(RCCatalogProgress.getOwned(player.server, player.getUUID()), RCCatalogProgress.getDiscovered(player.server, player.getUUID()), openScreen));
    }

    public static void syncIfOnline(MinecraftServer server, UUID playerId, boolean openScreen) {
        ServerPlayer player = server.getPlayerList().getPlayer(playerId);
        if (player != null) send(player, openScreen);
    }
}
