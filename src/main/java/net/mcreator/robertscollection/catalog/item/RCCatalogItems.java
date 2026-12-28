package net.mcreator.robertscollection.catalog.item;

import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.mcreator.robertscollection.init.RobertsCollectionModBlocks;
import net.mcreator.robertscollection.init.RobertsCollectionModTabs;

/** Items written by hand, kept apart from the ones MCreator generates. */
@Mod.EventBusSubscriber(modid = "roberts_collection", bus = Mod.EventBusSubscriber.Bus.MOD)
public final class RCCatalogItems {
    public static final DeferredRegister<Item> REGISTRY = DeferredRegister.create(ForgeRegistries.ITEMS, "roberts_collection");
    public static final RegistryObject<Item> COLLECTION_ALBUM = REGISTRY.register("collection_album", CollectionAlbumItem::new);

    private RCCatalogItems() {}

    @SubscribeEvent
    public static void addToTab(BuildCreativeModeTabContentsEvent event) {
        if (!event.getTabKey().equals(RobertsCollectionModTabs.ROBERTS_COLLECTION_TAB.getKey())) return;
        // First in the tab, right before the box of set 1.
        event.getEntries().putBefore(new ItemStack(RobertsCollectionModBlocks.COLLECTION_BOX_1.get()), new ItemStack(COLLECTION_ALBUM.get()), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
    }
}
