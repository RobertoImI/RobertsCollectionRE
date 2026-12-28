package net.mcreator.robertscollection.init;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;

import net.mcreator.robertscollection.client.gui.GUICollection1Screen;
import net.mcreator.robertscollection.client.gui.GUICollection2Screen;
import net.mcreator.robertscollection.client.gui.GUICollection3Screen;
import net.mcreator.robertscollection.client.gui.GUICollection4Screen;
import net.mcreator.robertscollection.client.gui.GUICollection5Screen;

@EventBusSubscriber(modid = "roberts_collection", bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class RobertsCollectionModScreens {
	@SubscribeEvent
	public static void clientLoad(RegisterMenuScreensEvent event) {
		event.register(RobertsCollectionModMenus.GUI_COLLECTION_1.get(), GUICollection1Screen::new);
		event.register(RobertsCollectionModMenus.GUI_COLLECTION_2.get(), GUICollection2Screen::new);
		event.register(RobertsCollectionModMenus.GUI_COLLECTION_3.get(), GUICollection3Screen::new);
		event.register(RobertsCollectionModMenus.GUI_COLLECTION_4.get(), GUICollection4Screen::new);
		event.register(RobertsCollectionModMenus.GUI_COLLECTION_5.get(), GUICollection5Screen::new);
	}
}
