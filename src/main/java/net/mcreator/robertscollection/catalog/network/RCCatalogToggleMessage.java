package net.mcreator.robertscollection.catalog.network;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.neoforge.network.handling.IPayloadContext;
import net.mcreator.robertscollection.RobertsCollectionMod;
import net.mcreator.robertscollection.catalog.RCCatalogProgress;

/** Client to server: the player marks or unmarks a figure in the catalog. */
public record RCCatalogToggleMessage(String figureId, boolean marked) implements CustomPacketPayload {
    public static final Type<RCCatalogToggleMessage> TYPE = new Type<>(ResourceLocation.fromNamespaceAndPath(RobertsCollectionMod.MODID, "catalog_toggle"));
    public static final StreamCodec<RegistryFriendlyByteBuf, RCCatalogToggleMessage> STREAM_CODEC = StreamCodec.of((RegistryFriendlyByteBuf buffer, RCCatalogToggleMessage message) -> {
        buffer.writeUtf(message.figureId);
        buffer.writeBoolean(message.marked);
    }, (RegistryFriendlyByteBuf buffer) -> new RCCatalogToggleMessage(buffer.readUtf(), buffer.readBoolean()));

    @Override
    public Type<RCCatalogToggleMessage> type() { return TYPE; }

    public static void handleData(final RCCatalogToggleMessage message, final IPayloadContext context) {
        context.enqueueWork(() -> {
            if (context.player() instanceof ServerPlayer player) RCCatalogProgress.setMarked(player.server, player.getUUID(), message.figureId, message.marked);
        });
    }
}
