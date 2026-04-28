package net.createsabers.network;

import net.createsabers.CreateSabersMod;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.saveddata.SavedData;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.network.NetworkEvent;
import net.minecraftforge.network.PacketDistributor;

import java.util.function.Supplier;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD)
public class CreateSabersModVariables {

    @SubscribeEvent
    public static void init(FMLCommonSetupEvent event) {
        CreateSabersMod.addNetworkMessage(
                SavedDataSyncMessage.class,
                SavedDataSyncMessage::encode,
                SavedDataSyncMessage::decode,
                SavedDataSyncMessage::handle
        );
    }

    @Mod.EventBusSubscriber
    public static class EventBusVariableHandlers {
        @SubscribeEvent
        public static void onPlayerLogin(PlayerEvent.PlayerLoggedInEvent event) {
            if (!event.getEntity().level().isClientSide()) {
                ServerPlayer player = (ServerPlayer) event.getEntity();
                MapVariables map = MapVariables.get(player.level());
                WorldVariables world = WorldVariables.get(player.level());
                if (map != null) CreateSabersMod.PACKET_HANDLER.send(PacketDistributor.PLAYER.with(() -> player), new SavedDataSyncMessage(0, map));
                if (world != null) CreateSabersMod.PACKET_HANDLER.send(PacketDistributor.PLAYER.with(() -> player), new SavedDataSyncMessage(1, world));
            }
        }

        @SubscribeEvent
        public static void onDimensionChange(PlayerEvent.PlayerChangedDimensionEvent event) {
            if (!event.getEntity().level().isClientSide()) {
                ServerPlayer player = (ServerPlayer) event.getEntity();
                WorldVariables world = WorldVariables.get(player.level());
                if (world != null) CreateSabersMod.PACKET_HANDLER.send(PacketDistributor.PLAYER.with(() -> player), new SavedDataSyncMessage(1, world));
            }
        }
    }

    public static class WorldVariables extends SavedData {
        public static final String DATA_NAME = "create_sabers_worldvars";

        public static WorldVariables load(CompoundTag tag) {
            WorldVariables data = new WorldVariables();
            data.readFromNbt(tag);
            return data;
        }

        public void readFromNbt(CompoundTag tag) {}

        @Override
        public CompoundTag save(CompoundTag tag) { return tag; }

        public void syncData(LevelAccessor level) {
            this.setDirty();
            if (level instanceof Level l && !l.isClientSide())
                CreateSabersMod.PACKET_HANDLER.send(PacketDistributor.DIMENSION.with(l::dimension), new SavedDataSyncMessage(1, this));
        }

        static WorldVariables CLIENT = new WorldVariables();

        public static WorldVariables get(LevelAccessor level) {
            if (level instanceof ServerLevel serverLevel) {
                return serverLevel.getDataStorage().computeIfAbsent(WorldVariables::load, WorldVariables::new, DATA_NAME);
            }
            return CLIENT;
        }
    }

    public static class MapVariables extends SavedData {
        public static final String DATA_NAME = "create_sabers_mapvars";
        public boolean sabersound = true;

        public static MapVariables load(CompoundTag tag) {
            MapVariables data = new MapVariables();
            data.readFromNbt(tag);
            return data;
        }

        public void readFromNbt(CompoundTag tag) {
            this.sabersound = tag.getBoolean("sabersound");
        }

        @Override
        public CompoundTag save(CompoundTag tag) {
            tag.putBoolean("sabersound", this.sabersound);
            return tag;
        }

        public void syncData(LevelAccessor level) {
            this.setDirty();
            if (level instanceof Level l && !l.isClientSide())
                CreateSabersMod.PACKET_HANDLER.send(PacketDistributor.ALL.noArg(), new SavedDataSyncMessage(0, this));
        }

        static MapVariables CLIENT = new MapVariables();

        public static MapVariables get(LevelAccessor level) {
            if (level instanceof ServerLevel serverLevel) {
                return serverLevel.getServer().overworld().getDataStorage().computeIfAbsent(MapVariables::load, MapVariables::new, DATA_NAME);
            }
            return CLIENT;
        }
    }

    public static class SavedDataSyncMessage {
        public int type;
        public SavedData data;

        public SavedDataSyncMessage(int type, SavedData data) {
            this.type = type;
            this.data = data;
        }

        public static void encode(SavedDataSyncMessage msg, FriendlyByteBuf buf) {
            buf.writeInt(msg.type);
            buf.writeNbt(msg.data.save(new CompoundTag()));
        }

        public static SavedDataSyncMessage decode(FriendlyByteBuf buf) {
            int type = buf.readInt();
            CompoundTag tag = buf.readNbt();
            if (type == 0) return new SavedDataSyncMessage(type, MapVariables.load(tag));
            return new SavedDataSyncMessage(type, WorldVariables.load(tag));
        }

        public static void handle(SavedDataSyncMessage msg, Supplier<NetworkEvent.Context> ctx) {
            NetworkEvent.Context context = ctx.get();
            context.enqueueWork(() -> {
                if (!context.getDirection().getReceptionSide().isServer()) {
                    if (msg.type == 0) MapVariables.CLIENT = (MapVariables) msg.data;
                    else WorldVariables.CLIENT = (WorldVariables) msg.data;
                }
            });
            context.setPacketHandled(true);
        }
    }
}