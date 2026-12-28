package net.mcreator.robertscollection.catalog;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.mcreator.robertscollection.catalog.item.RCCatalogItems;
import net.mcreator.robertscollection.init.RobertsCollectionModBlocks;
import net.mcreator.robertscollection.world.inventory.GUICollection1Menu;
import net.mcreator.robertscollection.world.inventory.GUICollection2Menu;
import net.mcreator.robertscollection.world.inventory.GUICollection3Menu;
import net.mcreator.robertscollection.world.inventory.GUICollection4Menu;
import net.mcreator.robertscollection.world.inventory.GUICollection5Menu;

import java.util.List;

public final class RCCatalogRewards {
    private RCCatalogRewards() {}

    public static boolean openBox(ServerPlayer player, int set, BlockPos pos) {
        if (!player.level().hasChunkAt(pos) || player.distanceToSqr(pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5) > 64.0 || !matchesMenu(player, set, pos)) return false;
        Block expected = switch (set) {
            case 1 -> RobertsCollectionModBlocks.COLLECTION_BOX_1.get();
            case 2 -> RobertsCollectionModBlocks.COLLECTION_BOX_2.get();
            case 3 -> RobertsCollectionModBlocks.COLLECTION_BOX_3.get();
            case 4 -> RobertsCollectionModBlocks.COLLECTION_BOX_4.get();
            case 5 -> RobertsCollectionModBlocks.COLLECTION_BOX_5.get();
            default -> null;
        };
        if (expected == null || player.level().getBlockState(pos).getBlock() != expected) return false;
        RCCatalogFigure figure = randomFigure(player, set);
        if (figure == null) return false;
        ServerLevel level = player.serverLevel();
        BlockState box = level.getBlockState(pos);
        BlockState result = BuiltInRegistries.BLOCK.get(ResourceLocation.fromNamespaceAndPath("roberts_collection", figure.id())).defaultBlockState();
        // The figure keeps facing the same way as the box.
        if (box.hasProperty(HorizontalDirectionalBlock.FACING) && result.hasProperty(HorizontalDirectionalBlock.FACING))
            result = result.setValue(HorizontalDirectionalBlock.FACING, box.getValue(HorizontalDirectionalBlock.FACING));
        if (!level.setBlock(pos, result, 3)) return false;
        level.sendParticles(ParticleTypes.FIREWORK, pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5, 6, 0.1, 0.1, 0.1, 0.2);
        RCCatalogTracker.discover(player, figure.id());
        player.closeContainer();
        if (RCCatalogProgress.claimFreeAlbum(player.server, player.getUUID())) {
            ItemStack album = new ItemStack(RCCatalogItems.COLLECTION_ALBUM.get());
            if (!player.getInventory().add(album)) player.drop(album, false);
        }
        return true;
    }

    // Every figure of the set has exactly the same chance, and there is always a result.
    private static RCCatalogFigure randomFigure(ServerPlayer player, int set) {
        RCCatalogCategory category = switch (set) {
            case 1 -> RCCatalogCategory.BOX_SET_1;
            case 2 -> RCCatalogCategory.BOX_SET_2;
            case 3 -> RCCatalogCategory.BOX_SET_3;
            case 4 -> RCCatalogCategory.BOX_SET_4;
            case 5 -> RCCatalogCategory.BOX_SET_5;
            default -> null;
        };
        if (category == null) return null;
        List<RCCatalogFigure> figures = RCCatalogRegistry.inCategory(category);
        return figures.isEmpty() ? null : figures.get(player.getRandom().nextInt(figures.size()));
    }

    private static boolean matchesMenu(ServerPlayer player, int set, BlockPos pos) {
        return switch (set) {
            case 1 -> player.containerMenu instanceof GUICollection1Menu menu && same(menu.x, menu.y, menu.z, pos);
            case 2 -> player.containerMenu instanceof GUICollection2Menu menu && same(menu.x, menu.y, menu.z, pos);
            case 3 -> player.containerMenu instanceof GUICollection3Menu menu && same(menu.x, menu.y, menu.z, pos);
            case 4 -> player.containerMenu instanceof GUICollection4Menu menu && same(menu.x, menu.y, menu.z, pos);
            case 5 -> player.containerMenu instanceof GUICollection5Menu menu && same(menu.x, menu.y, menu.z, pos);
            default -> false;
        };
    }

    private static boolean same(int x, int y, int z, BlockPos pos) { return x == pos.getX() && y == pos.getY() && z == pos.getZ(); }
}
