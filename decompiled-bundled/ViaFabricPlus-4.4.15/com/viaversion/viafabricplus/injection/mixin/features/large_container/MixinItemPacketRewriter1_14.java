package com.viaversion.viafabricplus.injection.mixin.features.large_container;

import com.llamalad7.mixinextras.sugar.Local;
import com.viaversion.viafabricplus.base.sync_tasks.SyncTasks;
import com.viaversion.viafabricplus.protocoltranslator.translator.TextComponentTranslator;
import com.viaversion.viaversion.api.minecraft.item.Item;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.libs.gson.JsonElement;
import com.viaversion.viaversion.protocols.v1_12_2to1_13.packet.ClientboundPackets1_13;
import com.viaversion.viaversion.protocols.v1_12_2to1_13.packet.ServerboundPackets1_13;
import com.viaversion.viaversion.protocols.v1_13_2to1_14.Protocol1_13_2To1_14;
import com.viaversion.viaversion.protocols.v1_13_2to1_14.packet.ClientboundPackets1_14;
import com.viaversion.viaversion.protocols.v1_13_2to1_14.packet.ServerboundPackets1_14;
import com.viaversion.viaversion.protocols.v1_13_2to1_14.rewriter.ItemPacketRewriter1_14;
import com.viaversion.viaversion.rewriter.ItemRewriter;
import net.minecraft.class_1277;
import net.minecraft.class_1707;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_476;
import net.minecraft.class_8824;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = ItemPacketRewriter1_14.class, remap = false)
public abstract class MixinItemPacketRewriter1_14 extends ItemRewriter<ClientboundPackets1_13, ServerboundPackets1_14, Protocol1_13_2To1_14> {
   public MixinItemPacketRewriter1_14(Protocol1_13_2To1_14 protocol, Type<Item> itemType, Type<Item[]> itemArrayType) {
      super(protocol, itemType, itemArrayType);
   }

   @Inject(method = "registerPackets", at = @At("RETURN"))
   private void dontResyncInventory(CallbackInfo ci) {
      ((Protocol1_13_2To1_14)this.protocol).registerServerbound(ServerboundPackets1_14.SELECT_TRADE, ServerboundPackets1_13.SELECT_TRADE, null, true);
   }

   @Inject(
      method = "lambda$registerPackets$0",
      at = @At(value = "INVOKE", target = "Lcom/viaversion/viaversion/util/ProtocolLogger;warning(Ljava/lang/String;)V", remap = false),
      cancellable = true
   )
   private void supportLargeContainers(
      PacketWrapper wrapper, CallbackInfo ci, @Local(ordinal = 0) Short windowId, @Local String type, @Local JsonElement title, @Local(ordinal = 1) Short slots
   ) {
      if ((type.equals("minecraft:container") || type.equals("minecraft:chest")) && (slots > 54 || slots <= 0)) {
         ci.cancel();
         String uuid = SyncTasks.executeSyncTask(
            data -> {
               class_310 mc = class_310.method_1551();

               try {
                  int syncId = data.readUnsignedByte();
                  int size = data.readUnsignedByte();
                  class_2561 mcTitle = (class_2561)class_8824.field_49666.decode(data);
                  class_1707 screenHandler = new class_1707(
                     null, syncId, mc.field_1724.method_31548(), new class_1277(size), class_3532.method_15386(size / 9.0F)
                  );
                  mc.field_1724.field_7512 = screenHandler;
                  mc.method_1507(new class_476(screenHandler, mc.field_1724.method_31548(), mcTitle));
               } catch (Throwable t) {
                  throw new RuntimeException("Failed to handle OpenWindow packet data", t);
               }
            }
         );
         wrapper.clearPacket();
         wrapper.setPacketType(ClientboundPackets1_14.CUSTOM_PAYLOAD);
         wrapper.write(Types.STRING, SyncTasks.PACKET_SYNC_IDENTIFIER);
         wrapper.write(Types.STRING, uuid);
         wrapper.write(Types.UNSIGNED_BYTE, windowId);
         wrapper.write(Types.UNSIGNED_BYTE, slots);
         wrapper.write(Types.TAG, TextComponentTranslator.via1_14toViaLatest(title));
      }
   }
}
