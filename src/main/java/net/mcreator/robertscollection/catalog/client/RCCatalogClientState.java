package net.mcreator.robertscollection.catalog.client;

import net.minecraft.client.Minecraft;

import java.util.Set;

public final class RCCatalogClientState {
    private static Set<String> owned = Set.of();
    private static Set<String> discovered = Set.of();

    private RCCatalogClientState() {}

    public static void receive(Set<String> ownedIds, Set<String> discoveredIds, boolean openScreen) {
        owned = Set.copyOf(ownedIds);
        discovered = Set.copyOf(discoveredIds);
        if (openScreen) Minecraft.getInstance().setScreen(new RCCatalogScreen());
    }

    public static Set<String> owned() { return owned; }
    public static boolean discovered(String id) { return discovered.contains(id); }
    public static boolean owns(String id) { return owned.contains(id); }
}
