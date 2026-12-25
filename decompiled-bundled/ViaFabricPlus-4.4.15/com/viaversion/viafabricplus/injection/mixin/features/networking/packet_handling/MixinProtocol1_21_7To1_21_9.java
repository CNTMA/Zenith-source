package com.viaversion.viafabricplus.injection.mixin.features.networking.packet_handling;

import com.viaversion.viafabricplus.base.sync_tasks.SyncTasks;
import com.viaversion.viafabricplus.injection.access.networking.packet_handling.IGameTestBlockHighlightRenderer;
import com.viaversion.viaversion.api.protocol.AbstractProtocol;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.protocols.v1_21_5to1_21_6.packet.ClientboundPacket1_21_6;
import com.viaversion.viaversion.protocols.v1_21_5to1_21_6.packet.ClientboundPackets1_21_6;
import com.viaversion.viaversion.protocols.v1_21_5to1_21_6.packet.ServerboundPacket1_21_6;
import com.viaversion.viaversion.protocols.v1_21_7to1_21_9.Protocol1_21_7To1_21_9;
import com.viaversion.viaversion.protocols.v1_21_7to1_21_9.packet.ClientboundPacket1_21_9;
import com.viaversion.viaversion.protocols.v1_21_7to1_21_9.packet.ServerboundPacket1_21_9;
import net.minecraft.class_2338;
import net.minecraft.class_310;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = Protocol1_21_7To1_21_9.class, remap = false)
public abstract class MixinProtocol1_21_7To1_21_9
   extends AbstractProtocol<ClientboundPacket1_21_6, ClientboundPacket1_21_9, ServerboundPacket1_21_6, ServerboundPacket1_21_9> {
   public MixinProtocol1_21_7To1_21_9(
      Class<ClientboundPacket1_21_6> unmappedClientboundPacketType,
      Class<ClientboundPacket1_21_9> mappedClientboundPacketType,
      Class<ServerboundPacket1_21_6> mappedServerboundPacketType,
      Class<ServerboundPacket1_21_9> unmappedServerboundPacketType
   ) {
      super(unmappedClientboundPacketType, mappedClientboundPacketType, mappedServerboundPacketType, unmappedServerboundPacketType);
   }

   @Inject(method = "registerPackets", at = @At("RETURN"))
   private void handleGameTestPayloads(CallbackInfo ci) {
      this.registerClientbound(ClientboundPackets1_21_6.CUSTOM_PAYLOAD, wrapper -> {
         String channel = (String)wrapper.passthrough(Types.STRING);
         if (channel.equals("minecraft:debug/game_test_add_marker")) {
            wrapper.set(Types.STRING, 0, SyncTasks.PACKET_SYNC_IDENTIFIER);
            wrapper.write(Types.STRING, SyncTasks.executeSyncTask(buf -> {
               class_2338 pos = buf.method_10811();
               int color = buf.readInt();
               String name = buf.method_19772();
               int duration = buf.readInt();
               IGameTestBlockHighlightRenderer mixinTestDebugRenderer = (IGameTestBlockHighlightRenderer)class_310.method_1551().field_1769.field_63068;
               mixinTestDebugRenderer.viaFabricPlus$addMarker(pos, color, name, duration);
            }));
         } else if (channel.equals("minecraft:debug/game_test_clear")) {
            wrapper.set(Types.STRING, 0, SyncTasks.PACKET_SYNC_IDENTIFIER);
            wrapper.write(Types.STRING, SyncTasks.executeSyncTask(buf -> class_310.method_1551().field_1769.field_63068.method_20414()));
         }
      });
   }
}
