package io.netty.handler.codec.socks;

import io.netty.buffer.ByteBuf;
import io.netty.util.internal.ObjectUtil;

public abstract class SocksMessage {
   private final SocksMessageType type;
   private final SocksProtocolVersion protocolVersion = SocksProtocolVersion.SOCKS5;

   protected SocksMessage(SocksMessageType var1) {
      this.type = (SocksMessageType)ObjectUtil.checkNotNull(var1, "type");
   }

   public SocksMessageType type() {
      return this.type;
   }

   public SocksProtocolVersion protocolVersion() {
      return this.protocolVersion;
   }

   @Deprecated
   public abstract void encodeAsByteBuf(ByteBuf var1);
}
