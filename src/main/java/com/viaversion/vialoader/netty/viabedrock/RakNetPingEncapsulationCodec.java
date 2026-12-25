package com.viaversion.vialoader.netty.viabedrock;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.MessageToMessageCodec;
import java.net.InetSocketAddress;
import java.util.List;
import org.cloudburstmc.netty.channel.raknet.RakConstants;
import org.cloudburstmc.netty.channel.raknet.RakPing;
import org.cloudburstmc.netty.channel.raknet.RakPong;

@Deprecated
public class RakNetPingEncapsulationCodec extends MessageToMessageCodec<RakPong, ByteBuf> {
   private final InetSocketAddress remoteAddress;

   public RakNetPingEncapsulationCodec(InetSocketAddress var1) {
      this.remoteAddress = var1;
   }

   protected void encode(ChannelHandlerContext var1, ByteBuf var2, List<Object> var3) {
      short var4 = var2.readUnsignedByte();
      if (var4 == 1) {
         var3.add(new RakPing(var2.readLong(), this.remoteAddress));
      } else {
         var1.close();
         throw new IllegalStateException("Unexpected packet ID: " + var4);
      }
   }

   protected void decode(ChannelHandlerContext var1, RakPong var2, List<Object> var3) {
      if (!this.remoteAddress.equals(var2.getSender())) {
         var1.close();
         throw new IllegalStateException("Received pong from unexpected address: " + var2.getSender());
      }

      ByteBuf var4 = var1.alloc().buffer();
      var4.writeByte(28);
      var4.writeLong(var2.getPingTime());
      var4.writeLong(var2.getGuid());
      var4.writeBytes(RakConstants.DEFAULT_UNCONNECTED_MAGIC);
      var4.writeShort(var2.getPongData().readableBytes());
      var4.writeBytes(var2.getPongData());
      var3.add(var4);
   }
}
