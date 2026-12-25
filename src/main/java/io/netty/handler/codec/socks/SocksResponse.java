package io.netty.handler.codec.socks;

import io.netty.util.internal.ObjectUtil;

public abstract class SocksResponse extends SocksMessage {
   private final SocksResponseType responseType;

   protected SocksResponse(SocksResponseType var1) {
      super(SocksMessageType.RESPONSE);
      this.responseType = (SocksResponseType)ObjectUtil.checkNotNull(var1, "responseType");
   }

   public SocksResponseType responseType() {
      return this.responseType;
   }
}
