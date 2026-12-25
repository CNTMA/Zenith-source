package io.netty.handler.codec.socksx.v5;

import io.netty.handler.codec.DecoderResult;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.StringUtil;

public final class DefaultSocks5PrivateAuthRequest extends AbstractSocks5Message implements Socks5PrivateAuthRequest {
   private final byte[] privateToken;

   public DefaultSocks5PrivateAuthRequest(byte[] var1) {
      this.privateToken = (byte[])((byte[])ObjectUtil.checkNotNull(var1, "privateToken")).clone();
   }

   @Override
   public byte[] privateToken() {
      return (byte[])this.privateToken.clone();
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder(StringUtil.simpleClassName(this));
      DecoderResult var2 = this.decoderResult();
      if (!var2.isSuccess()) {
         var1.append("(decoderResult: ");
         var1.append(var2);
         var1.append(", privateToken: ****)");
      } else {
         var1.append("(privateToken: ****)");
      }

      return var1.toString();
   }
}
