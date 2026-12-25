package io.netty.handler.codec.socks;

import io.netty.util.internal.ObjectUtil;

public abstract class SocksRequest extends SocksMessage {
   private final SocksRequestType requestType;

   protected SocksRequest(SocksRequestType var1) {
      super(SocksMessageType.REQUEST);
      this.requestType = (SocksRequestType)ObjectUtil.checkNotNull(var1, "requestType");
   }

   public SocksRequestType requestType() {
      return this.requestType;
   }
}
