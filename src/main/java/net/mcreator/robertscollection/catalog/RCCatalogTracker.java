package net.mcreator.robertscollection.catalog;

import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/** Marks figures automatically when they enter a player's inventory, wherever they come from. */
public final class RCCatalogTracker {
    private static final Map<UUID, Map<String, Integer>> LAST_SEEN = new HashMap<>();

    private RCCatalogTracker() {}

    public static void scan(ServerPlayer player) {
        Map<String, Integer> now = count(player);
        Map<String, Integer> before = LAST_SEEN.put(player.getUUID(), now);
        // Figures taken from the creative menu do not count for the player who takes them.
        if (player.isCreative() || player.isSpectator()) return;
        now.forEach((id, amount) -> {
            // First look after joining: only register new figures, so the unmarked ones stay unmarked.
            boolean obtained = before == null
                    ? !RCCatalogProgress.isDiscovered(player.server, player.getUUID(), id)
                    : amount > before.getOrDefault(id, 0);
            if (obtained) discover(player, id);
        });
    }

    public static void discover(ServerPlayer player, String id) {
        if (!RCCatalogProgress.discover(player.server, player.getUUID(), id)) return;
        int discovered = RCCatalogProgress.getDiscovered(player.server, player.getUUID()).size();
        RCCatalogRegistry.get(id).ifPresent(figure -> player.displayClientMessage(Component.translatable("catalog.roberts_collection.discovered",
                Component.translatable(figure.translationKey()), discovered, RCCatalogRegistry.all().size()), true));
    }

    public static void forget(UUID playerId) { LAST_SEEN.remove(playerId); }
    public static void clear() { LAST_SEEN.clear(); }

    private static Map<String, Integer> count(ServerPlayer player) {
        Map<String, Integer> result = new HashMap<>();
        for (int slot = 0; slot < player.getInventory().getContainerSize(); slot++) add(result, player.getInventory().getItem(slot));
        // Also the stack held by the cursor and the 2x2 grid, so moving a figure around is not "obtaining" it.
        add(result, player.containerMenu.getCarried());
        for (int slot = 0; slot < player.inventoryMenu.getCraftSlots().getContainerSize(); slot++) add(result, player.inventoryMenu.getCraftSlots().getItem(slot));
        return result;
    }

    private static void add(Map<String, Integer> result, ItemStack stack) {
        if (!stack.isEmpty() && stack.getItem() instanceof BlockItem item)
            RCCatalogRegistry.fromBlock(item.getBlock()).ifPresent(figure -> result.merge(figure.id(), stack.getCount(), Integer::sum));
    }
}
