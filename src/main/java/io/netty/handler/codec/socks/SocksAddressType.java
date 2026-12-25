package io.netty.handler.codec.socks;

public enum SocksAddressType {
   IPv4((byte)1),
   DOMAIN((byte)3),
   IPv6((byte)4),
   UNKNOWN((byte)-1);

   private final byte b;

   SocksAddressType(byte var3) {
      this.b = var3;
   }

   @Deprecated
   public static SocksAddressType fromByte(byte var0) {
      return valueOf(var0);
   }

   public static SocksAddressType valueOf(byte var0) {
      for (SocksAddressType var4 : values()) {
         if (var4.b == var0) {
            return var4;
         }
      }

      return UNKNOWN;
   }

   public byte byteValue() {
      return this.b;
   }
}
