package io.netty.handler.codec.socks;

public enum SocksAuthStatus {
   SUCCESS((byte)0),
   FAILURE((byte)-1);

   private final byte b;

   SocksAuthStatus(byte var3) {
      this.b = var3;
   }

   @Deprecated
   public static SocksAuthStatus fromByte(byte var0) {
      return valueOf(var0);
   }

   public static SocksAuthStatus valueOf(byte var0) {
      for (SocksAuthStatus var4 : values()) {
         if (var4.b == var0) {
            return var4;
         }
      }

      return FAILURE;
   }

   public byte byteValue() {
      return this.b;
   }
}
