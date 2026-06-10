package net.mcreator.robertscollection.catalog;

import net.minecraftforge.event.server.ServerStoppingEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "roberts_collection")
public final class RCCatalogEvents {
    private RCCatalogEvents() {}

    @SubscribeEvent
    public static void onServerStopping(ServerStoppingEvent event) {
        RCCatalogProgress.unload(event.getServer());
    }
}
