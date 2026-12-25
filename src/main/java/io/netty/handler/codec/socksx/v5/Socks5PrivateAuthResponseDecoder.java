package io.netty.handler.codec.socksx.v5;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.ByteToMessageDecoder;
import io.netty.handler.codec.DecoderException;
import io.netty.handler.codec.DecoderResult;
import java.util.List;

public final class Socks5PrivateAuthResponseDecoder extends ByteToMessageDecoder {
   private Socks5PrivateAuthResponseDecoder.State state = Socks5PrivateAuthResponseDecoder.State.INIT;

   protected void decode(ChannelHandlerContext var1, ByteBuf var2, List<Object> var3) throws Exception {
      try {
         switch (this.state) {
            case INIT:
               if (var2.readableBytes() < 2) {
                  return;
               }

               byte var4 = var2.readByte();
               if (var4 != 1) {
                  throw new DecoderException("unsupported subnegotiation version: " + var4 + " (expected: 1)");
               }

               var3.add(new DefaultSocks5PrivateAuthResponse(Socks5PrivateAuthStatus.valueOf(var2.readByte())));
               this.state = Socks5PrivateAuthResponseDecoder.State.SUCCESS;
               break;
            case SUCCESS:
               int var5 = var2.readableBytes();
               if (var5 > 0) {
                  var3.add(var2.readRetainedSlice(var5));
               }
               break;
            case FAILURE:
               var2.skipBytes(var2.readableBytes());
               break;
            default:
               throw new Error("Unexpected response decoder state: " + this.state);
         }
      } catch (Exception var6) {
         this.fail(var3, var6);
      }
   }

   private void fail(List<Object> var1, Exception var2) {
      if (!(var2 instanceof DecoderException)) {
         var2 = new DecoderException((Throwable)var2);
      }

      this.state = Socks5PrivateAuthResponseDecoder.State.FAILURE;
      DefaultSocks5PrivateAuthResponse var3 = new DefaultSocks5PrivateAuthResponse(Socks5PrivateAuthStatus.FAILURE);
      var3.setDecoderResult(DecoderResult.failure((Throwable)var2));
      var1.add(var3);
   }

   enum State {
      INIT,
      SUCCESS,
      FAILURE;
   }
}
