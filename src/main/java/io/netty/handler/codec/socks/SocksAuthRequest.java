package io.netty.handler.codec.socks;

import io.netty.buffer.ByteBuf;
import io.netty.util.CharsetUtil;
import io.netty.util.internal.ObjectUtil;
import java.nio.charset.CharsetEncoder;

public final class SocksAuthRequest extends SocksRequest {
   private static final SocksSubnegotiationVersion SUBNEGOTIATION_VERSION = SocksSubnegotiationVersion.AUTH_PASSWORD;
   private final String username;
   private final String password;

   public SocksAuthRequest(String var1, String var2) {
      super(SocksRequestType.AUTH);
      ObjectUtil.checkNotNull(var1, "username");
      ObjectUtil.checkNotNull(var2, "password");
      CharsetEncoder var3 = CharsetUtil.encoder(CharsetUtil.US_ASCII);
      if (var3.canEncode(var1) && var3.canEncode(var2)) {
         if (var1.length() > 255) {
            throw new IllegalArgumentException("username: " + var1 + " exceeds 255 char limit");
         }

         if (var2.length() > 255) {
            throw new IllegalArgumentException("password: **** exceeds 255 char limit");
         }

         this.username = var1;
         this.password = var2;
      } else {
         throw new IllegalArgumentException("username: " + var1 + " or password: **** values should be in pure ascii");
      }
   }

   public String username() {
      return this.username;
   }

   public String password() {
      return this.password;
   }

   @Override
   public void encodeAsByteBuf(ByteBuf var1) {
      var1.writeByte(SUBNEGOTIATION_VERSION.byteValue());
      var1.writeByte(this.username.length());
      var1.writeCharSequence(this.username, CharsetUtil.US_ASCII);
      var1.writeByte(this.password.length());
      var1.writeCharSequence(this.password, CharsetUtil.US_ASCII);
   }
}
