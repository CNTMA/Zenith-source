package com.viaversion.viafabricplus.base;

import com.viaversion.viafabricplus.ViaFabricPlusImpl;
import com.viaversion.viafabricplus.injection.access.base.bedrock.IChunkTracker;
import com.viaversion.viafabricplus.injection.access.base.bedrock.IRakSessionCodec;
import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viafabricplus.util.ChatUtil;
import com.viaversion.viaversion.api.connection.ProtocolInfo;
import com.viaversion.viaversion.api.connection.UserConnection;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_11630;
import net.minecraft.class_11632;
import net.minecraft.class_124;
import net.minecraft.class_1937;
import net.minecraft.class_2818;
import net.minecraft.class_2960;
import net.raphimc.viabedrock.protocol.storage.ChunkTracker;
import net.raphimc.vialegacy.api.LegacyProtocolVersion;
import net.raphimc.vialegacy.protocol.classic.c0_30cpetoc0_28_30.storage.ExtensionProtocolMetadataStorage;
import net.raphimc.vialegacy.protocol.release.r1_1tor1_2_1_3.storage.SeedStorage;
import net.raphimc.vialegacy.protocol.release.r1_7_6_10tor1_8.storage.EntityTracker;
import org.cloudburstmc.netty.channel.raknet.RakClientChannel;
import org.cloudburstmc.netty.handler.codec.raknet.common.RakSessionCodec;
import org.jetbrains.annotations.Nullable;

public final class VFPDebugHudEntry implements class_11632 {
   public static final class_2960 ID = class_2960.method_60655("viafabricplus", "viafabricplus");

   public void method_72751(class_11630 lines, @Nullable class_1937 world, @Nullable class_2818 clientChunk, @Nullable class_2818 chunk) {
      List<String> information = new ArrayList<>();
      information.add(ChatUtil.PREFIX + class_124.field_1070 + " " + ViaFabricPlusImpl.INSTANCE.getVersion());
      UserConnection connection = ProtocolTranslator.getPlayNetworkUserConnection();
      if (connection == null) {
         lines.method_72747(information.getFirst());
      } else {
         ProtocolInfo info = connection.getProtocolInfo();
         information.add("P: " + info.getPipeline().pipes().size() + " C: " + info.protocolVersion() + " S: " + info.serverProtocolVersion());
         EntityTracker entityTracker1_7_10 = (EntityTracker)connection.get(EntityTracker.class);
         if (entityTracker1_7_10 != null) {
            information.add(
               "1.7 Entities: " + entityTracker1_7_10.getTrackedEntities().size() + ", Virtual holograms: " + entityTracker1_7_10.getVirtualHolograms().size()
            );
         }

         SeedStorage seedStorage = (SeedStorage)connection.get(SeedStorage.class);
         if (seedStorage != null && connection.getProtocolInfo().serverProtocolVersion().newerThanOrEqualTo(LegacyProtocolVersion.a1_2_0toa1_2_1_1)) {
            information.add("World Seed: " + seedStorage.getSeed());
         }

         ExtensionProtocolMetadataStorage extensionProtocolMetadataStorage = (ExtensionProtocolMetadataStorage)connection.get(
            ExtensionProtocolMetadataStorage.class
         );
         if (extensionProtocolMetadataStorage != null) {
            information.add("CPE extensions: " + extensionProtocolMetadataStorage.getExtensionCount());
         }

         ChunkTracker chunkTracker = (ChunkTracker)connection.get(ChunkTracker.class);
         if (chunkTracker != null) {
            IChunkTracker mixinChunkTracker = (IChunkTracker)chunkTracker;
            int subChunkRequests = mixinChunkTracker.viaFabricPlus$getSubChunkRequests();
            int pendingSubChunks = mixinChunkTracker.viaFabricPlus$getPendingSubChunks();
            int chunks = mixinChunkTracker.viaFabricPlus$getChunks();
            information.add("Chunk Tracker: R: " + subChunkRequests + ", P: " + pendingSubChunks + ", C: " + chunks);
         }

         if (connection.getChannel() instanceof RakClientChannel rakClientChannel) {
            RakSessionCodec rakSessionCodec = (RakSessionCodec)rakClientChannel.parent().pipeline().get(RakSessionCodec.class);
            if (rakSessionCodec != null) {
               IRakSessionCodec mixinRakSessionCodec = (IRakSessionCodec)rakSessionCodec;
               int transmitQueue = mixinRakSessionCodec.viaFabricPlus$getOutgoingPackets();
               int retransmitQueue = mixinRakSessionCodec.viaFabricPlus$SentDatagrams();
               information.add(
                  "RTT: "
                     + Math.round(rakSessionCodec.getRTT())
                     + " ms, P: "
                     + rakSessionCodec.getPing()
                     + " ms, TQ: "
                     + transmitQueue
                     + ", RTQ: "
                     + retransmitQueue
               );
            }
         }

         lines.method_72744(ID, information);
      }
   }

   public boolean method_72753(boolean reducedDebugInfo) {
      return true;
   }
}
