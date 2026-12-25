package com.viaversion.vialoader.netty;

import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.exception.CancelCodecException;
import com.viaversion.viaversion.exception.CancelDecoderException;
import com.viaversion.viaversion.exception.CancelEncoderException;
import com.viaversion.viaversion.util.PipelineUtil;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelPromise;
import io.netty.handler.codec.ByteToMessageCodec;
import java.util.List;

public class ViaCodec extends ByteToMessageCodec<ByteBuf> {
   protected final UserConnection connection;

   public ViaCodec(UserConnection var1) {
      this.connection = var1;
   }

   protected void encode(ChannelHandlerContext var1, ByteBuf var2, ByteBuf var3) {
      if (!this.connection.checkOutgoingPacket()) {
         throw CancelEncoderException.generate(null);
      }

      var3.writeBytes(var2);
      if (this.connection.shouldTransformPacket()) {
         this.connection.transformOutgoing(var3, CancelEncoderException::generate);
      }
   }

   protected void decode(ChannelHandlerContext var1, ByteBuf var2, List<Object> var3) throws Exception {
      if (!this.connection.checkIncomingPacket(var2.readableBytes())) {
         throw CancelDecoderException.generate(null);
      }

      ByteBuf var4 = var1.alloc().buffer().writeBytes(var2);

      try {
         if (this.connection.shouldTransformPacket()) {
            this.connection.transformIncoming(var4, CancelDecoderException::generate);
         }

         var3.add(var4.retain());
      } finally {
         var4.release();
      }
   }

   public void write(ChannelHandlerContext var1, Object var2, ChannelPromise var3) throws Exception {
      try {
         super.write(var1, var2, var3);
      } catch (Throwable var5) {
         if (!PipelineUtil.containsCause(var5, CancelCodecException.class)) {
            throw var5;
         }

         var3.setSuccess();
      }
   }

   public void channelRead(ChannelHandlerContext var1, Object var2) throws Exception {
      try {
         super.channelRead(var1, var2);
      } catch (Throwable var4) {
         if (!PipelineUtil.containsCause(var4, CancelCodecException.class)) {
            throw var4;
         }
      }
   }

   public boolean isSharable() {
      return this.connection != null;
   }
}
