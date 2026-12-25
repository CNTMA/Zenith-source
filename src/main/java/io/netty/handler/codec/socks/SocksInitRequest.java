package io.netty.handler.codec.socks;

import io.netty.buffer.ByteBuf;
import io.netty.util.internal.ObjectUtil;
import java.util.Collections;
import java.util.List;

public final class SocksInitRequest extends SocksRequest {
   private final List<SocksAuthScheme> authSchemes;

   public SocksInitRequest(List<SocksAuthScheme> var1) {
      super(SocksRequestType.INIT);
      this.authSchemes = (List<SocksAuthScheme>)ObjectUtil.checkNotNull(var1, "authSchemes");
   }

   public List<SocksAuthScheme> authSchemes() {
      return Collections.unmodifiableList(this.authSchemes);
   }

   @Override
   public void encodeAsByteBuf(ByteBuf var1) {
      var1.writeByte(this.protocolVersion().byteValue());
      var1.writeByte(this.authSchemes.size());

      for (SocksAuthScheme var3 : this.authSchemes) {
         var1.writeByte(var3.byteValue());
      }
   }
}
