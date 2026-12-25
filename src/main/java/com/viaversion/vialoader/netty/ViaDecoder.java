package com.viaversion.vialoader.netty;

import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.exception.CancelCodecException;
import com.viaversion.viaversion.exception.CancelDecoderException;
import com.viaversion.viaversion.util.PipelineUtil;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.MessageToMessageDecoder;
import java.util.List;

public class ViaDecoder extends MessageToMessageDecoder<ByteBuf> {
   protected final UserConnection connection;

   public ViaDecoder(UserConnection var1) {
      this.connection = var1;
   }

   protected void decode(ChannelHandlerContext var1, ByteBuf var2, List<Object> var3) {
      if (!this.connection.checkIncomingPacket(var2.readableBytes())) {
         throw CancelDecoderException.generate(null);
      }

      if (!this.connection.shouldTransformPacket()) {
         var3.add(var2.retain());
      } else {
         ByteBuf var4 = var1.alloc().buffer().writeBytes(var2);

         try {
            this.connection.transformIncoming(var4, CancelDecoderException::generate);
            var3.add(var4.retain());
         } finally {
            var4.release();
         }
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
