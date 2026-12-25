package io.netty.handler.codec.socksx.v5;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.ByteToMessageDecoder;
import io.netty.handler.codec.DecoderException;
import io.netty.handler.codec.DecoderResult;
import io.netty.util.internal.EmptyArrays;
import java.util.List;

public final class Socks5PrivateAuthRequestDecoder extends ByteToMessageDecoder {
   private boolean decoded;

   protected void decode(ChannelHandlerContext var1, ByteBuf var2, List<Object> var3) throws Exception {
      try {
         if (this.decoded) {
            int var9 = var2.readableBytes();
            if (var9 > 0) {
               var3.add(var2.readRetainedSlice(var9));
            }

            return;
         }

         if (var2.readableBytes() < 2) {
            return;
         }

         int var4 = var2.readerIndex();
         byte var5 = var2.getByte(var4);
         if (var5 != 1) {
            throw new DecoderException("unsupported subnegotiation version: " + var5 + " (expected: 1)");
         }

         short var6 = var2.getUnsignedByte(var4 + 1);
         if (var2.readableBytes() < 2 + var6) {
            return;
         }

         var2.skipBytes(2);
         byte[] var7 = new byte[var6];
         var2.readBytes(var7);
         var3.add(new DefaultSocks5PrivateAuthRequest(var7));
         this.decoded = true;
      } catch (Exception var8) {
         this.fail(var3, var8);
      }
   }

   private void fail(List<Object> var1, Exception var2) {
      if (!(var2 instanceof DecoderException)) {
         var2 = new DecoderException((Throwable)var2);
      }

      this.decoded = true;
      DefaultSocks5PrivateAuthRequest var3 = new DefaultSocks5PrivateAuthRequest(EmptyArrays.EMPTY_BYTES);
      var3.setDecoderResult(DecoderResult.failure((Throwable)var2));
      var1.add(var3);
   }
}
