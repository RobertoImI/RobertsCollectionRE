package net.mcreator.robertscollection;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;

import net.mcreator.robertscollection.catalog.item.RCCatalogItems;
import net.mcreator.robertscollection.catalog.network.RCCatalogSyncMessage;
import net.mcreator.robertscollection.catalog.network.RCCatalogToggleMessage;
import net.mcreator.robertscollection.init.RobertsCollectionModBlocks;
import net.mcreator.robertscollection.init.RobertsCollectionModItems;
import net.mcreator.robertscollection.init.RobertsCollectionModMenus;
import net.mcreator.robertscollection.init.RobertsCollectionModTabs;
import net.mcreator.robertscollection.network.GUICollection1ButtonMessage;
import net.mcreator.robertscollection.network.GUICollection2ButtonMessage;
import net.mcreator.robertscollection.network.GUICollection3ButtonMessage;
import net.mcreator.robertscollection.network.GUICollection4ButtonMessage;
import net.mcreator.robertscollection.network.GUICollection5ButtonMessage;

@Mod(RobertsCollectionMod.MODID)
public class RobertsCollectionMod {
	public static final Logger LOGGER = LogManager.getLogger(RobertsCollectionMod.class);
	public static final String MODID = "roberts_collection";
	// Client and server must use the same number. Raise it when a message changes.
	private static final String PROTOCOL_VERSION = "2";

	public RobertsCollectionMod(IEventBus modEventBus) {
		RobertsCollectionModBlocks.REGISTRY.register(modEventBus);
		RobertsCollectionModItems.REGISTRY.register(modEventBus);
		RobertsCollectionModTabs.REGISTRY.register(modEventBus);
		RobertsCollectionModMenus.REGISTRY.register(modEventBus);
		RCCatalogItems.REGISTRY.register(modEventBus);
		modEventBus.addListener(RobertsCollectionMod::registerNetworking);
	}

	private static void registerNetworking(RegisterPayloadHandlersEvent event) {
		PayloadRegistrar registrar = event.registrar(PROTOCOL_VERSION);
		registrar.playToServer(GUICollection1ButtonMessage.TYPE, GUICollection1ButtonMessage.STREAM_CODEC, GUICollection1ButtonMessage::handleData);
		registrar.playToServer(GUICollection2ButtonMessage.TYPE, GUICollection2ButtonMessage.STREAM_CODEC, GUICollection2ButtonMessage::handleData);
		registrar.playToServer(GUICollection3ButtonMessage.TYPE, GUICollection3ButtonMessage.STREAM_CODEC, GUICollection3ButtonMessage::handleData);
		registrar.playToServer(GUICollection4ButtonMessage.TYPE, GUICollection4ButtonMessage.STREAM_CODEC, GUICollection4ButtonMessage::handleData);
		registrar.playToServer(GUICollection5ButtonMessage.TYPE, GUICollection5ButtonMessage.STREAM_CODEC, GUICollection5ButtonMessage::handleData);
		registrar.playToServer(RCCatalogToggleMessage.TYPE, RCCatalogToggleMessage.STREAM_CODEC, RCCatalogToggleMessage::handleData);
		registrar.playToClient(RCCatalogSyncMessage.TYPE, RCCatalogSyncMessage.STREAM_CODEC, RCCatalogSyncMessage::handleData);
	}
}
