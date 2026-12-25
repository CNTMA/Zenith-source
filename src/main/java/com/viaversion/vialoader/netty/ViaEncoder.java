package com.viaversion.vialoader.netty;

import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.exception.CancelCodecException;
import com.viaversion.viaversion.exception.CancelEncoderException;
import com.viaversion.viaversion.util.PipelineUtil;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelPromise;
import io.netty.handler.codec.MessageToMessageEncoder;
import java.util.List;

public class ViaEncoder extends MessageToMessageEncoder<ByteBuf> {
   protected final UserConnection connection;

   public ViaEncoder(UserConnection var1) {
      this.connection = var1;
   }

   protected void encode(ChannelHandlerContext var1, ByteBuf var2, List<Object> var3) {
      if (!this.connection.checkOutgoingPacket()) {
         throw CancelEncoderException.generate(null);
      }

      if (!this.connection.shouldTransformPacket()) {
         var3.add(var2.retain());
      } else {
         ByteBuf var4 = var1.alloc().buffer().writeBytes(var2);

         try {
            this.connection.transformOutgoing(var4, CancelEncoderException::generate);
            var3.add(var4.retain());
         } finally {
            var4.release();
         }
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

   public boolean isSharable() {
      return this.connection != null;
   }
}
