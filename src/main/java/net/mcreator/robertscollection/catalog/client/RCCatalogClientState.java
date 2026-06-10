package net.mcreator.robertscollection.catalog.client;

import net.minecraft.client.Minecraft;

import java.util.Set;

public final class RCCatalogClientState {
    private static Set<String> owned = Set.of();

    private RCCatalogClientState() {}

    public static void receive(Set<String> ids, boolean openScreen) {
        owned = Set.copyOf(ids);
        if (openScreen) Minecraft.getInstance().setScreen(new RCCatalogScreen());
    }

    public static Set<String> owned() { return owned; }
    public static boolean owns(String id) { return owned.contains(id); }
}
