package net.mcreator.robertscollection.network;

import net.minecraftforge.network.PacketDistributor;
import net.minecraftforge.network.NetworkEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;

import net.minecraft.world.level.saveddata.SavedData;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.nbt.CompoundTag;

import net.mcreator.robertscollection.RobertsCollectionMod;

import java.util.function.Supplier;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD)
public class RobertsCollectionModVariables {
	@SubscribeEvent
	public static void init(FMLCommonSetupEvent event) {
		RobertsCollectionMod.addNetworkMessage(SavedDataSyncMessage.class, SavedDataSyncMessage::buffer, SavedDataSyncMessage::new, SavedDataSyncMessage::handler);
	}

	@Mod.EventBusSubscriber
	public static class EventBusVariableHandlers {
		@SubscribeEvent
		public static void onPlayerLoggedIn(PlayerEvent.PlayerLoggedInEvent event) {
			if (!event.getEntity().level().isClientSide()) {
				SavedData mapdata = MapVariables.get(event.getEntity().level());
				SavedData worlddata = WorldVariables.get(event.getEntity().level());
				if (mapdata != null)
					RobertsCollectionMod.PACKET_HANDLER.send(PacketDistributor.PLAYER.with(() -> (ServerPlayer) event.getEntity()), new SavedDataSyncMessage(0, mapdata));
				if (worlddata != null)
					RobertsCollectionMod.PACKET_HANDLER.send(PacketDistributor.PLAYER.with(() -> (ServerPlayer) event.getEntity()), new SavedDataSyncMessage(1, worlddata));
			}
		}

		@SubscribeEvent
		public static void onPlayerChangedDimension(PlayerEvent.PlayerChangedDimensionEvent event) {
			if (!event.getEntity().level().isClientSide()) {
				SavedData worlddata = WorldVariables.get(event.getEntity().level());
				if (worlddata != null)
					RobertsCollectionMod.PACKET_HANDLER.send(PacketDistributor.PLAYER.with(() -> (ServerPlayer) event.getEntity()), new SavedDataSyncMessage(1, worlddata));
			}
		}
	}

	public static class WorldVariables extends SavedData {
		public static final String DATA_NAME = "roberts_collection_worldvars";

		public static WorldVariables load(CompoundTag tag) {
			WorldVariables data = new WorldVariables();
			data.read(tag);
			return data;
		}

		public void read(CompoundTag nbt) {
		}

		@Override
		public CompoundTag save(CompoundTag nbt) {
			return nbt;
		}

		public void syncData(LevelAccessor world) {
			this.setDirty();
			if (world instanceof Level level && !level.isClientSide())
				RobertsCollectionMod.PACKET_HANDLER.send(PacketDistributor.DIMENSION.with(level::dimension), new SavedDataSyncMessage(1, this));
		}

		static WorldVariables clientSide = new WorldVariables();

		public static WorldVariables get(LevelAccessor world) {
			if (world instanceof ServerLevel level) {
				return level.getDataStorage().computeIfAbsent(e -> WorldVariables.load(e), WorldVariables::new, DATA_NAME);
			} else {
				return clientSide;
			}
		}
	}

	public static class MapVariables extends SavedData {
		public static final String DATA_NAME = "roberts_collection_mapvars";
		public double one = 0;
		public double two = 0;
		public double three = 0;
		public double four = 0;
		public double five = 0;
		public double six = 0;
		public double seven = 0;
		public double eight = 0;
		public double nine = 0;
		public double ten = 0;
		public double eleven = 0;
		public double twelve = 0;
		public double thirteen = 0;
		public double fourteen = 0;
		public double fifteen = 0;
		public double sixteen = 0;
		public double seventeen = 0;
		public double eighteen = 0;
		public double nineteen = 0;
		public double twenty = 0;

		public static MapVariables load(CompoundTag tag) {
			MapVariables data = new MapVariables();
			data.read(tag);
			return data;
		}

		public void read(CompoundTag nbt) {
			one = nbt.getDouble("one");
			two = nbt.getDouble("two");
			three = nbt.getDouble("three");
			four = nbt.getDouble("four");
			five = nbt.getDouble("five");
			six = nbt.getDouble("six");
			seven = nbt.getDouble("seven");
			eight = nbt.getDouble("eight");
			nine = nbt.getDouble("nine");
			ten = nbt.getDouble("ten");
			eleven = nbt.getDouble("eleven");
			twelve = nbt.getDouble("twelve");
			thirteen = nbt.getDouble("thirteen");
			fourteen = nbt.getDouble("fourteen");
			fifteen = nbt.getDouble("fifteen");
			sixteen = nbt.getDouble("sixteen");
			seventeen = nbt.getDouble("seventeen");
			eighteen = nbt.getDouble("eighteen");
			nineteen = nbt.getDouble("nineteen");
			twenty = nbt.getDouble("twenty");
		}

		@Override
		public CompoundTag save(CompoundTag nbt) {
			nbt.putDouble("one", one);
			nbt.putDouble("two", two);
			nbt.putDouble("three", three);
			nbt.putDouble("four", four);
			nbt.putDouble("five", five);
			nbt.putDouble("six", six);
			nbt.putDouble("seven", seven);
			nbt.putDouble("eight", eight);
			nbt.putDouble("nine", nine);
			nbt.putDouble("ten", ten);
			nbt.putDouble("eleven", eleven);
			nbt.putDouble("twelve", twelve);
			nbt.putDouble("thirteen", thirteen);
			nbt.putDouble("fourteen", fourteen);
			nbt.putDouble("fifteen", fifteen);
			nbt.putDouble("sixteen", sixteen);
			nbt.putDouble("seventeen", seventeen);
			nbt.putDouble("eighteen", eighteen);
			nbt.putDouble("nineteen", nineteen);
			nbt.putDouble("twenty", twenty);
			return nbt;
		}

		public void syncData(LevelAccessor world) {
			this.setDirty();
			if (world instanceof Level && !world.isClientSide())
				RobertsCollectionMod.PACKET_HANDLER.send(PacketDistributor.ALL.noArg(), new SavedDataSyncMessage(0, this));
		}

		static MapVariables clientSide = new MapVariables();

		public static MapVariables get(LevelAccessor world) {
			if (world instanceof ServerLevelAccessor serverLevelAcc) {
				return serverLevelAcc.getLevel().getServer().getLevel(Level.OVERWORLD).getDataStorage().computeIfAbsent(e -> MapVariables.load(e), MapVariables::new, DATA_NAME);
			} else {
				return clientSide;
			}
		}
	}

	public static class SavedDataSyncMessage {
		private final int type;
		private SavedData data;

		public SavedDataSyncMessage(FriendlyByteBuf buffer) {
			this.type = buffer.readInt();
			CompoundTag nbt = buffer.readNbt();
			if (nbt != null) {
				this.data = this.type == 0 ? new MapVariables() : new WorldVariables();
				if (this.data instanceof MapVariables mapVariables)
					mapVariables.read(nbt);
				else if (this.data instanceof WorldVariables worldVariables)
					worldVariables.read(nbt);
			}
		}

		public SavedDataSyncMessage(int type, SavedData data) {
			this.type = type;
			this.data = data;
		}

		public static void buffer(SavedDataSyncMessage message, FriendlyByteBuf buffer) {
			buffer.writeInt(message.type);
			if (message.data != null)
				buffer.writeNbt(message.data.save(new CompoundTag()));
		}

		public static void handler(SavedDataSyncMessage message, Supplier<NetworkEvent.Context> contextSupplier) {
			NetworkEvent.Context context = contextSupplier.get();
			context.enqueueWork(() -> {
				if (!context.getDirection().getReceptionSide().isServer() && message.data != null) {
					if (message.type == 0)
						MapVariables.clientSide = (MapVariables) message.data;
					else
						WorldVariables.clientSide = (WorldVariables) message.data;
				}
			});
			context.setPacketHandled(true);
		}
	}
}