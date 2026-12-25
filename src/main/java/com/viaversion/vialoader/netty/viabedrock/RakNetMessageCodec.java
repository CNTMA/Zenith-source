package com.viaversion.vialoader.netty.viabedrock;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.CompositeByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.MessageToMessageCodec;
import java.util.List;
import net.raphimc.viabedrock.ViaBedrock;
import org.cloudburstmc.netty.channel.raknet.RakReliability;
import org.cloudburstmc.netty.channel.raknet.packet.RakMessage;

public class RakNetMessageCodec extends MessageToMessageCodec<RakMessage, ByteBuf> {
   private static final int MINECRAFT_MESSAGE_ID = 254;

   protected void encode(ChannelHandlerContext var1, ByteBuf var2, List<Object> var3) {
      CompositeByteBuf var4 = var1.alloc().compositeBuffer(2);

      try {
         var4.addComponent(true, var1.alloc().ioBuffer(1).writeByte(254));
         var4.addComponent(true, var2.retainedSlice());
         var3.add(new RakMessage(var4.retain()));
      } finally {
         var4.release();
      }
   }

   protected void decode(ChannelHandlerContext var1, RakMessage var2, List<Object> var3) {
      if (var2.channel() == 0 || var2.reliability() == RakReliability.RELIABLE_ORDERED) {
         ByteBuf var4 = var2.content();
         if (var4.isReadable()) {
            short var5 = var4.readUnsignedByte();
            if (var5 != 254) {
               ViaBedrock.getPlatform().getLogger().warning("Received invalid RakNet message id: " + var5);
            } else {
               var3.add(var4.readRetainedSlice(var4.readableBytes()));
            }
         }
      }
   }
}
