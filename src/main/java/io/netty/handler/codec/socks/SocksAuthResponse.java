package io.netty.handler.codec.socks;

import io.netty.buffer.ByteBuf;
import io.netty.util.internal.ObjectUtil;

public final class SocksAuthResponse extends SocksResponse {
   private static final SocksSubnegotiationVersion SUBNEGOTIATION_VERSION = SocksSubnegotiationVersion.AUTH_PASSWORD;
   private final SocksAuthStatus authStatus;

   public SocksAuthResponse(SocksAuthStatus var1) {
      super(SocksResponseType.AUTH);
      this.authStatus = (SocksAuthStatus)ObjectUtil.checkNotNull(var1, "authStatus");
   }

   public SocksAuthStatus authStatus() {
      return this.authStatus;
   }

   @Override
   public void encodeAsByteBuf(ByteBuf var1) {
      var1.writeByte(SUBNEGOTIATION_VERSION.byteValue());
      var1.writeByte(this.authStatus.byteValue());
   }
}
