package net.mcreator.robertscollection.catalog.item;

import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.mcreator.robertscollection.init.RobertsCollectionModBlocks;
import net.mcreator.robertscollection.init.RobertsCollectionModTabs;

/** Items written by hand, kept apart from the ones MCreator generates. */
@EventBusSubscriber(modid = "roberts_collection", bus = EventBusSubscriber.Bus.MOD)
public final class RCCatalogItems {
    public static final DeferredRegister.Items REGISTRY = DeferredRegister.createItems("roberts_collection");
    public static final DeferredItem<Item> COLLECTION_ALBUM = REGISTRY.register("collection_album", CollectionAlbumItem::new);

    private RCCatalogItems() {}

    @SubscribeEvent
    public static void addToTab(BuildCreativeModeTabContentsEvent event) {
        if (!event.getTabKey().equals(RobertsCollectionModTabs.ROBERTS_COLLECTION_TAB.getKey())) return;
        // First in the tab, right before the box of set 1.
        event.insertBefore(new ItemStack(RobertsCollectionModBlocks.COLLECTION_BOX_1.get()), new ItemStack(COLLECTION_ALBUM.get()), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
    }
}
