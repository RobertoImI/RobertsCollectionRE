package net.mcreator.robertscollection.catalog.network;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.network.NetworkEvent;
import net.mcreator.robertscollection.RobertsCollectionMod;
import net.mcreator.robertscollection.catalog.RCCatalogProgress;

import java.util.function.Supplier;

@Mod.EventBusSubscriber(modid = "roberts_collection", bus = Mod.EventBusSubscriber.Bus.MOD)
public record RCCatalogToggleMessage(String figureId, boolean marked) {
    public RCCatalogToggleMessage(FriendlyByteBuf buffer) {
        this(buffer.readUtf(), buffer.readBoolean());
    }

    public static void buffer(RCCatalogToggleMessage message, FriendlyByteBuf buffer) {
        buffer.writeUtf(message.figureId);
        buffer.writeBoolean(message.marked);
    }

    public static void handler(RCCatalogToggleMessage message, Supplier<NetworkEvent.Context> supplier) {
        NetworkEvent.Context context = supplier.get();
        context.enqueueWork(() -> {
            ServerPlayer player = context.getSender();
            if (player != null) RCCatalogProgress.setMarked(player.server, player.getUUID(), message.figureId, message.marked);
        });
        context.setPacketHandled(true);
    }

    @SubscribeEvent
    public static void registerMessage(FMLCommonSetupEvent event) {
        RobertsCollectionMod.addNetworkMessage(RCCatalogToggleMessage.class, RCCatalogToggleMessage::buffer, RCCatalogToggleMessage::new, RCCatalogToggleMessage::handler);
    }
}
