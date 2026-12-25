package com.viaversion.viafabricplus.base.sync_tasks;

import io.netty.buffer.Unpooled;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.minecraft.class_2540;
import net.minecraft.class_2960;
import net.minecraft.class_8710;
import net.minecraft.class_8710.class_9154;

public record DataCustomPayload(class_2540 buf) implements class_8710 {
   public static final class_9154<DataCustomPayload> ID = new class_9154(class_2960.method_60654(SyncTasks.PACKET_SYNC_IDENTIFIER));

   public static void init() {
      PayloadTypeRegistry.playS2C().register(ID, class_8710.method_56484((value, buf) -> {
         throw new UnsupportedOperationException("DataCustomPayload is a read-only packet");
      }, buf -> new DataCustomPayload(new class_2540(Unpooled.copiedBuffer(buf.readSlice(buf.readableBytes()))))));
   }

   public class_9154<? extends class_8710> method_56479() {
      return ID;
   }
}
