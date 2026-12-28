package net.mcreator.robertscollection.catalog;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.level.storage.LevelResource;
import net.mcreator.robertscollection.RobertsCollectionMod;
import net.mcreator.robertscollection.catalog.network.RCCatalogSyncMessage;

import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

/**
 * Catalog progress of every player.
 * "Discovered" figures were obtained at least once and are never lost by playing.
 * "Owned" figures are the discovered ones the player has not unmarked.
 */
public final class RCCatalogProgress {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Map<MinecraftServer, Map<UUID, Entry>> CACHE = new HashMap<>();

    private static final class Entry {
        final Set<String> discovered = new LinkedHashSet<>();
        final Set<String> unmarked = new LinkedHashSet<>();
        boolean albumGiven;
    }

    private RCCatalogProgress() {}

    /** Registers that the player got a figure. Marks it again if it was unmarked. Returns true only the first time ever. */
    public static synchronized boolean discover(MinecraftServer server, UUID playerId, String figureId) {
        if (!RCCatalogRegistry.contains(figureId)) return false;
        Entry entry = data(server).computeIfAbsent(playerId, ignored -> new Entry());
        boolean first = entry.discovered.add(figureId);
        boolean remarked = entry.unmarked.remove(figureId);
        if (first || remarked) changed(server, playerId);
        return first;
    }

    /** Player choice from the catalog. Figures that were never discovered cannot be marked. */
    public static synchronized boolean setMarked(MinecraftServer server, UUID playerId, String figureId, boolean marked) {
        Entry entry = data(server).get(playerId);
        if (entry == null || !entry.discovered.contains(figureId)) return false;
        boolean changed = marked ? entry.unmarked.remove(figureId) : entry.unmarked.add(figureId);
        if (changed) changed(server, playerId);
        return changed;
    }

    /** Admin only: forgets the figure completely. */
    public static synchronized boolean revoke(MinecraftServer server, UUID playerId, String figureId) {
        Entry entry = data(server).get(playerId);
        if (entry == null || !entry.discovered.remove(figureId)) return false;
        entry.unmarked.remove(figureId);
        changed(server, playerId);
        return true;
    }

    public static synchronized Set<String> getDiscovered(MinecraftServer server, UUID playerId) {
        Entry entry = data(server).get(playerId);
        return entry == null ? Set.of() : Set.copyOf(entry.discovered);
    }

    public static synchronized Set<String> getOwned(MinecraftServer server, UUID playerId) {
        Entry entry = data(server).get(playerId);
        if (entry == null) return Set.of();
        Set<String> owned = new LinkedHashSet<>(entry.discovered);
        owned.removeAll(entry.unmarked);
        return Set.copyOf(owned);
    }

    public static synchronized boolean isDiscovered(MinecraftServer server, UUID playerId, String figureId) {
        Entry entry = data(server).get(playerId);
        return entry != null && entry.discovered.contains(figureId);
    }

    public static synchronized boolean isOwned(MinecraftServer server, UUID playerId, String figureId) {
        Entry entry = data(server).get(playerId);
        return entry != null && entry.discovered.contains(figureId) && !entry.unmarked.contains(figureId);
    }

    /** Returns true only once per player: the first box they open includes the album. */
    public static synchronized boolean claimFreeAlbum(MinecraftServer server, UUID playerId) {
        Entry entry = data(server).computeIfAbsent(playerId, ignored -> new Entry());
        if (entry.albumGiven) return false;
        entry.albumGiven = true;
        save(server);
        return true;
    }

    public static synchronized void unload(MinecraftServer server) { save(server); CACHE.remove(server); }

    private static void changed(MinecraftServer server, UUID playerId) {
        save(server);
        RCCatalogSyncMessage.syncIfOnline(server, playerId, false);
    }

    private static Map<UUID, Entry> data(MinecraftServer server) {
        Map<UUID, Entry> data = CACHE.get(server);
        if (data == null) { data = load(path(server)); CACHE.put(server, data); }
        return data;
    }

    private static Path path(MinecraftServer server) { return server.getWorldPath(LevelResource.ROOT).resolve("data/roberts_collection_catalog.json"); }

    private static Map<UUID, Entry> load(Path path) {
        Map<UUID, Entry> result = new HashMap<>();
        if (!Files.exists(path)) return result;
        try (Reader reader = Files.newBufferedReader(path)) {
            JsonObject root = GSON.fromJson(reader, JsonObject.class);
            if (root == null) return result;
            for (Map.Entry<String, JsonElement> player : root.entrySet()) {
                Entry entry = new Entry();
                JsonElement value = player.getValue();
                if (value.isJsonArray()) {
                    // Format used up to 2.0.0: a plain list of owned figures.
                    readIds(value.getAsJsonArray(), entry.discovered);
                } else {
                    JsonObject object = value.getAsJsonObject();
                    if (object.has("discovered")) readIds(object.getAsJsonArray("discovered"), entry.discovered);
                    if (object.has("unmarked")) readIds(object.getAsJsonArray("unmarked"), entry.unmarked);
                    entry.unmarked.retainAll(entry.discovered);
                    entry.albumGiven = object.has("album_given") && object.get("album_given").getAsBoolean();
                }
                result.put(UUID.fromString(player.getKey()), entry);
            }
            return result;
        } catch (IOException | RuntimeException exception) {
            RobertsCollectionMod.LOGGER.error("Could not load catalog progress from {}", path, exception);
            backup(path);
            return new HashMap<>();
        }
    }

    // Keeps an unreadable file instead of letting the next save overwrite it.
    private static void backup(Path path) {
        try { Files.copy(path, path.resolveSibling(path.getFileName() + ".broken"), StandardCopyOption.REPLACE_EXISTING); }
        catch (IOException exception) { RobertsCollectionMod.LOGGER.error("Could not back up {}", path, exception); }
    }

    private static void readIds(JsonArray array, Set<String> target) {
        for (JsonElement element : array) {
            String id = element.getAsString();
            if (RCCatalogRegistry.contains(id)) target.add(id);
        }
    }

    private static JsonArray writeIds(Set<String> ids) {
        JsonArray array = new JsonArray();
        ids.forEach(array::add);
        return array;
    }

    private static void save(MinecraftServer server) {
        Map<UUID, Entry> data = CACHE.get(server);
        if (data == null) return;
        JsonObject root = new JsonObject();
        data.forEach((playerId, entry) -> {
            JsonObject object = new JsonObject();
            object.add("discovered", writeIds(entry.discovered));
            object.add("unmarked", writeIds(entry.unmarked));
            object.addProperty("album_given", entry.albumGiven);
            root.add(playerId.toString(), object);
        });
        Path destination = path(server);
        Path temporary = destination.resolveSibling(destination.getFileName() + ".tmp");
        try {
            Files.createDirectories(destination.getParent());
            try (Writer writer = Files.newBufferedWriter(temporary)) { GSON.toJson(root, writer); }
            try { Files.move(temporary, destination, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE); }
            catch (java.nio.file.AtomicMoveNotSupportedException ignored) { Files.move(temporary, destination, StandardCopyOption.REPLACE_EXISTING); }
        } catch (IOException exception) { RobertsCollectionMod.LOGGER.error("Could not save catalog progress to {}", destination, exception); }
    }
}
