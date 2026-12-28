package net.mcreator.robertscollection.init;

import net.neoforged.neoforge.common.extensions.IMenuTypeExtension;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.inventory.MenuType;

import net.mcreator.robertscollection.world.inventory.GUICollection1Menu;
import net.mcreator.robertscollection.world.inventory.GUICollection2Menu;
import net.mcreator.robertscollection.world.inventory.GUICollection3Menu;
import net.mcreator.robertscollection.world.inventory.GUICollection4Menu;
import net.mcreator.robertscollection.world.inventory.GUICollection5Menu;
import net.mcreator.robertscollection.RobertsCollectionMod;

public class RobertsCollectionModMenus {
	public static final DeferredRegister<MenuType<?>> REGISTRY = DeferredRegister.create(Registries.MENU, RobertsCollectionMod.MODID);
	public static final DeferredHolder<MenuType<?>, MenuType<GUICollection1Menu>> GUI_COLLECTION_1 = REGISTRY.register("gui_collection_1", () -> IMenuTypeExtension.create(GUICollection1Menu::new));
	public static final DeferredHolder<MenuType<?>, MenuType<GUICollection2Menu>> GUI_COLLECTION_2 = REGISTRY.register("gui_collection_2", () -> IMenuTypeExtension.create(GUICollection2Menu::new));
	public static final DeferredHolder<MenuType<?>, MenuType<GUICollection3Menu>> GUI_COLLECTION_3 = REGISTRY.register("gui_collection_3", () -> IMenuTypeExtension.create(GUICollection3Menu::new));
	public static final DeferredHolder<MenuType<?>, MenuType<GUICollection4Menu>> GUI_COLLECTION_4 = REGISTRY.register("gui_collection_4", () -> IMenuTypeExtension.create(GUICollection4Menu::new));
	public static final DeferredHolder<MenuType<?>, MenuType<GUICollection5Menu>> GUI_COLLECTION_5 = REGISTRY.register("gui_collection_5", () -> IMenuTypeExtension.create(GUICollection5Menu::new));
}
