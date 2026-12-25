package io.netty.handler.codec.socksx.v5;

import io.netty.handler.codec.DecoderResult;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.StringUtil;

public final class DefaultSocks5PrivateAuthResponse extends AbstractSocks5Message implements Socks5PrivateAuthResponse {
   private final Socks5PrivateAuthStatus status;

   public DefaultSocks5PrivateAuthResponse(Socks5PrivateAuthStatus var1) {
      this.status = (Socks5PrivateAuthStatus)ObjectUtil.checkNotNull(var1, "authStatus");
   }

   @Override
   public Socks5PrivateAuthStatus status() {
      return this.status;
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder(StringUtil.simpleClassName(this));
      DecoderResult var2 = this.decoderResult();
      if (!var2.isSuccess()) {
         var1.append("(decoderResult: ");
         var1.append(var2);
         var1.append(", status: ");
         var1.append(this.status);
         var1.append(')');
      } else {
         var1.append("(status: ");
         var1.append(this.status);
         var1.append(')');
      }

      return var1.toString();
   }
}
