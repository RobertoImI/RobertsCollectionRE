package net.mcreator.robertscollection.catalog.network;

import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.network.NetworkEvent;
import net.minecraftforge.network.PacketDistributor;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.mcreator.robertscollection.RobertsCollectionMod;
import net.mcreator.robertscollection.catalog.RCCatalogProgress;
import net.mcreator.robertscollection.catalog.client.RCCatalogClientState;

import java.util.LinkedHashSet;
import java.util.Set;
import java.util.UUID;
import java.util.function.Supplier;

@Mod.EventBusSubscriber(modid = "roberts_collection", bus = Mod.EventBusSubscriber.Bus.MOD)
public record RCCatalogSyncMessage(Set<String> owned, Set<String> discovered, boolean openScreen) {
    public RCCatalogSyncMessage(FriendlyByteBuf buffer) {
        this(new LinkedHashSet<>(buffer.readList(FriendlyByteBuf::readUtf)), new LinkedHashSet<>(buffer.readList(FriendlyByteBuf::readUtf)), buffer.readBoolean());
    }

    public static void buffer(RCCatalogSyncMessage message, FriendlyByteBuf buffer) {
        buffer.writeCollection(message.owned, FriendlyByteBuf::writeUtf);
        buffer.writeCollection(message.discovered, FriendlyByteBuf::writeUtf);
        buffer.writeBoolean(message.openScreen);
    }

    public static void handler(RCCatalogSyncMessage message, Supplier<NetworkEvent.Context> supplier) {
        NetworkEvent.Context context = supplier.get();
        context.enqueueWork(() -> DistExecutor.unsafeRunWhenOn(Dist.CLIENT, () -> () -> RCCatalogClientState.receive(message.owned, message.discovered, message.openScreen)));
        context.setPacketHandled(true);
    }

    public static void send(ServerPlayer player, boolean openScreen) {
        RobertsCollectionMod.PACKET_HANDLER.send(PacketDistributor.PLAYER.with(() -> player), new RCCatalogSyncMessage(RCCatalogProgress.getOwned(player.server, player.getUUID()), RCCatalogProgress.getDiscovered(player.server, player.getUUID()), openScreen));
    }

    public static void syncIfOnline(MinecraftServer server, UUID playerId, boolean openScreen) {
        ServerPlayer player = server.getPlayerList().getPlayer(playerId);
        if (player != null) send(player, openScreen);
    }

    @SubscribeEvent
    public static void registerMessage(FMLCommonSetupEvent event) {
        RobertsCollectionMod.addNetworkMessage(RCCatalogSyncMessage.class, RCCatalogSyncMessage::buffer, RCCatalogSyncMessage::new, RCCatalogSyncMessage::handler);
    }
}
