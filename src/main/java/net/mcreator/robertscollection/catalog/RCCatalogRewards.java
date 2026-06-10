package net.mcreator.robertscollection.catalog;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.block.Block;
import net.mcreator.robertscollection.init.RobertsCollectionModBlocks;
import net.mcreator.robertscollection.procedures.FigureRandom2Procedure;
import net.mcreator.robertscollection.procedures.FigureRandom3Procedure;
import net.mcreator.robertscollection.procedures.FigureRandom4Procedure;
import net.mcreator.robertscollection.procedures.FigureRandomProcedure;
import net.mcreator.robertscollection.world.inventory.GUICollection1Menu;
import net.mcreator.robertscollection.world.inventory.GUICollection2Menu;
import net.mcreator.robertscollection.world.inventory.GUICollection3Menu;
import net.mcreator.robertscollection.world.inventory.GUICollection4Menu;

public final class RCCatalogRewards {
    private RCCatalogRewards() {}

    public static boolean openBox(ServerPlayer player, int set, BlockPos pos) {
        if (!player.level().hasChunkAt(pos) || player.distanceToSqr(pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5) > 64.0 || !matchesMenu(player, set, pos)) return false;
        Block expected = switch (set) {
            case 1 -> RobertsCollectionModBlocks.COLLECTION_BOX_1.get();
            case 2 -> RobertsCollectionModBlocks.COLLECTION_BOX_2.get();
            case 3 -> RobertsCollectionModBlocks.COLLECTION_BOX_3.get();
            case 4 -> RobertsCollectionModBlocks.COLLECTION_BOX_4.get();
            default -> null;
        };
        if (expected == null || player.level().getBlockState(pos).getBlock() != expected) return false;
        switch (set) {
            case 1 -> FigureRandomProcedure.execute(player.level(), pos.getX(), pos.getY(), pos.getZ(), player);
            case 2 -> FigureRandom2Procedure.execute(player.level(), pos.getX(), pos.getY(), pos.getZ(), player);
            case 3 -> FigureRandom3Procedure.execute(player.level(), pos.getX(), pos.getY(), pos.getZ(), player);
            case 4 -> FigureRandom4Procedure.execute(player.level(), pos.getX(), pos.getY(), pos.getZ(), player);
            default -> { return false; }
        }
        RCCatalogRegistry.fromBlock(player.level().getBlockState(pos).getBlock()).ifPresent(figure -> RCCatalogProgress.markOwned(player.server, player.getUUID(), figure.id()));
        player.closeContainer();
        return true;
    }

    private static boolean matchesMenu(ServerPlayer player, int set, BlockPos pos) {
        return switch (set) {
            case 1 -> player.containerMenu instanceof GUICollection1Menu menu && same(menu.x, menu.y, menu.z, pos);
            case 2 -> player.containerMenu instanceof GUICollection2Menu menu && same(menu.x, menu.y, menu.z, pos);
            case 3 -> player.containerMenu instanceof GUICollection3Menu menu && same(menu.x, menu.y, menu.z, pos);
            case 4 -> player.containerMenu instanceof GUICollection4Menu menu && same(menu.x, menu.y, menu.z, pos);
            default -> false;
        };
    }

    private static boolean same(int x, int y, int z, BlockPos pos) { return x == pos.getX() && y == pos.getY() && z == pos.getZ(); }
}
