/*
 *	MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.robertscollection.init;

import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.api.distmarker.Dist;

import net.minecraft.client.gui.screens.MenuScreens;

import net.mcreator.robertscollection.client.gui.GUICollection5Screen;
import net.mcreator.robertscollection.client.gui.GUICollection4Screen;
import net.mcreator.robertscollection.client.gui.GUICollection3Screen;
import net.mcreator.robertscollection.client.gui.GUICollection2Screen;
import net.mcreator.robertscollection.client.gui.GUICollection1Screen;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class RobertsCollectionModScreens {
	@SubscribeEvent
	public static void clientLoad(FMLClientSetupEvent event) {
		event.enqueueWork(() -> {
			MenuScreens.register(RobertsCollectionModMenus.GUI_COLLECTION_1.get(), GUICollection1Screen::new);
			MenuScreens.register(RobertsCollectionModMenus.GUI_COLLECTION_2.get(), GUICollection2Screen::new);
			MenuScreens.register(RobertsCollectionModMenus.GUI_COLLECTION_3.get(), GUICollection3Screen::new);
			MenuScreens.register(RobertsCollectionModMenus.GUI_COLLECTION_4.get(), GUICollection4Screen::new);
			MenuScreens.register(RobertsCollectionModMenus.GUI_COLLECTION_5.get(), GUICollection5Screen::new);
		});
	}

	public interface ScreenAccessor {
		void updateMenuState(int elementType, String name, Object elementState);
	}
}