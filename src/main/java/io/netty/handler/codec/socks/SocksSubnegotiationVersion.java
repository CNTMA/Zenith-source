package io.netty.handler.codec.socks;

public enum SocksSubnegotiationVersion {
   AUTH_PASSWORD((byte)1),
   UNKNOWN((byte)-1);

   private final byte b;

   SocksSubnegotiationVersion(byte var3) {
      this.b = var3;
   }

   @Deprecated
   public static SocksSubnegotiationVersion fromByte(byte var0) {
      return valueOf(var0);
   }

   public static SocksSubnegotiationVersion valueOf(byte var0) {
      for (SocksSubnegotiationVersion var4 : values()) {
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
