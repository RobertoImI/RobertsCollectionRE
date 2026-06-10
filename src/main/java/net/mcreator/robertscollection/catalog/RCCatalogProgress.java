package net.mcreator.robertscollection.catalog;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonParseException;
import com.google.gson.reflect.TypeToken;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.level.storage.LevelResource;
import net.mcreator.robertscollection.RobertsCollectionMod;
import net.mcreator.robertscollection.catalog.network.RCCatalogSyncMessage;

import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.lang.reflect.Type;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

public final class RCCatalogProgress {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Type DATA_TYPE = new TypeToken<Map<UUID, Set<String>>>() {}.getType();
    private static final Map<MinecraftServer, Map<UUID, Set<String>>> CACHE = new HashMap<>();

    private RCCatalogProgress() {}

    public static synchronized boolean markOwned(MinecraftServer server, UUID playerId, String figureId) {
        if (!RCCatalogRegistry.contains(figureId)) return false;
        boolean changed = data(server).computeIfAbsent(playerId, ignored -> new LinkedHashSet<>()).add(figureId);
        if (changed) { save(server); RCCatalogSyncMessage.syncIfOnline(server, playerId, false); }
        return changed;
    }

    public static synchronized boolean revokeOwned(MinecraftServer server, UUID playerId, String figureId) {
        if (!RCCatalogRegistry.contains(figureId)) return false;
        Set<String> owned = data(server).get(playerId);
        boolean changed = owned != null && owned.remove(figureId);
        if (changed) { if (owned.isEmpty()) data(server).remove(playerId); save(server); RCCatalogSyncMessage.syncIfOnline(server, playerId, false); }
        return changed;
    }

    public static synchronized boolean toggleOwned(MinecraftServer server, UUID playerId, String figureId) {
        if (!RCCatalogRegistry.contains(figureId)) return false;
        return isOwned(server, playerId, figureId)
                ? revokeOwned(server, playerId, figureId)
                : markOwned(server, playerId, figureId);
    }

    public static synchronized Set<String> getOwned(MinecraftServer server, UUID playerId) {
        return Set.copyOf(data(server).getOrDefault(playerId, Set.of()));
    }

    public static synchronized boolean isOwned(MinecraftServer server, UUID playerId, String figureId) {
        return data(server).getOrDefault(playerId, Set.of()).contains(figureId);
    }

    public static synchronized void unload(MinecraftServer server) { save(server); CACHE.remove(server); }

    private static Map<UUID, Set<String>> data(MinecraftServer server) { return CACHE.computeIfAbsent(server, RCCatalogProgress::load); }
    private static Path path(MinecraftServer server) { return server.getWorldPath(LevelResource.ROOT).resolve("data/roberts_collection_catalog.json"); }

    private static Map<UUID, Set<String>> load(MinecraftServer server) {
        Path path = path(server);
        if (!Files.exists(path)) return new HashMap<>();
        try (Reader reader = Files.newBufferedReader(path)) {
            Map<UUID, Set<String>> loaded = GSON.fromJson(reader, DATA_TYPE);
            Map<UUID, Set<String>> clean = new HashMap<>();
            if (loaded != null) loaded.forEach((uuid, ids) -> {
                if (uuid != null && ids != null) clean.put(uuid, ids.stream().filter(RCCatalogRegistry::contains).collect(java.util.stream.Collectors.toCollection(LinkedHashSet::new)));
            });
            return clean;
        } catch (IOException | JsonParseException exception) {
            RobertsCollectionMod.LOGGER.error("Could not load catalog progress from {}", path, exception);
            return new HashMap<>();
        }
    }

    private static void save(MinecraftServer server) {
        Map<UUID, Set<String>> data = CACHE.get(server);
        if (data == null) return;
        Path destination = path(server);
        Path temporary = destination.resolveSibling(destination.getFileName() + ".tmp");
        try {
            Files.createDirectories(destination.getParent());
            try (Writer writer = Files.newBufferedWriter(temporary)) { GSON.toJson(data, DATA_TYPE, writer); }
            try { Files.move(temporary, destination, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE); }
            catch (java.nio.file.AtomicMoveNotSupportedException ignored) { Files.move(temporary, destination, StandardCopyOption.REPLACE_EXISTING); }
        } catch (IOException exception) { RobertsCollectionMod.LOGGER.error("Could not save catalog progress to {}", destination, exception); }
    }
}
