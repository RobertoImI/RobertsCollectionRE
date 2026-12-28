/*
 *	MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.robertscollection.init;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.network.PacketDistributor;
import net.minecraftforge.common.extensions.IForgeMenuType;

import net.minecraft.world.inventory.Slot;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.client.Minecraft;

import net.mcreator.robertscollection.world.inventory.GUICollection5Menu;
import net.mcreator.robertscollection.world.inventory.GUICollection4Menu;
import net.mcreator.robertscollection.world.inventory.GUICollection3Menu;
import net.mcreator.robertscollection.world.inventory.GUICollection2Menu;
import net.mcreator.robertscollection.world.inventory.GUICollection1Menu;
import net.mcreator.robertscollection.network.MenuStateUpdateMessage;
import net.mcreator.robertscollection.RobertsCollectionMod;

import java.util.Map;

public class RobertsCollectionModMenus {
	public static final DeferredRegister<MenuType<?>> REGISTRY = DeferredRegister.create(ForgeRegistries.MENU_TYPES, RobertsCollectionMod.MODID);
	public static final RegistryObject<MenuType<GUICollection1Menu>> GUI_COLLECTION_1 = REGISTRY.register("gui_collection_1", () -> IForgeMenuType.create(GUICollection1Menu::new));
	public static final RegistryObject<MenuType<GUICollection2Menu>> GUI_COLLECTION_2 = REGISTRY.register("gui_collection_2", () -> IForgeMenuType.create(GUICollection2Menu::new));
	public static final RegistryObject<MenuType<GUICollection3Menu>> GUI_COLLECTION_3 = REGISTRY.register("gui_collection_3", () -> IForgeMenuType.create(GUICollection3Menu::new));
	public static final RegistryObject<MenuType<GUICollection4Menu>> GUI_COLLECTION_4 = REGISTRY.register("gui_collection_4", () -> IForgeMenuType.create(GUICollection4Menu::new));
	public static final RegistryObject<MenuType<GUICollection5Menu>> GUI_COLLECTION_5 = REGISTRY.register("gui_collection_5", () -> IForgeMenuType.create(GUICollection5Menu::new));

	public interface MenuAccessor {
		Map<String, Object> getMenuState();

		Map<Integer, Slot> getSlots();

		default void sendMenuStateUpdate(Player player, int elementType, String name, Object elementState, boolean needClientUpdate) {
			getMenuState().put(elementType + ":" + name, elementState);
			if (player instanceof ServerPlayer serverPlayer) {
				RobertsCollectionMod.PACKET_HANDLER.send(PacketDistributor.PLAYER.with(() -> serverPlayer), new MenuStateUpdateMessage(elementType, name, elementState));
			} else if (player.level().isClientSide) {
				if (Minecraft.getInstance().screen instanceof RobertsCollectionModScreens.ScreenAccessor accessor && needClientUpdate)
					accessor.updateMenuState(elementType, name, elementState);
				RobertsCollectionMod.PACKET_HANDLER.sendToServer(new MenuStateUpdateMessage(elementType, name, elementState));
			}
		}

		default <T> T getMenuState(int elementType, String name, T defaultValue) {
			try {
				return (T) getMenuState().getOrDefault(elementType + ":" + name, defaultValue);
			} catch (ClassCastException e) {
				return defaultValue;
			}
		}
	}
}