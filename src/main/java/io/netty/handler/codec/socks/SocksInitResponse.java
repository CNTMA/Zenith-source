package io.netty.handler.codec.socks;

import io.netty.buffer.ByteBuf;
import io.netty.util.internal.ObjectUtil;

public final class SocksInitResponse extends SocksResponse {
   private final SocksAuthScheme authScheme;

   public SocksInitResponse(SocksAuthScheme var1) {
      super(SocksResponseType.INIT);
      this.authScheme = (SocksAuthScheme)ObjectUtil.checkNotNull(var1, "authScheme");
   }

   public SocksAuthScheme authScheme() {
      return this.authScheme;
   }

   @Override
   public void encodeAsByteBuf(ByteBuf var1) {
      var1.writeByte(this.protocolVersion().byteValue());
      var1.writeByte(this.authScheme.byteValue());
   }
}
