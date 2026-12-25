package io.netty.handler.codec.socks;

public enum SocksCmdType {
   CONNECT((byte)1),
   BIND((byte)2),
   UDP((byte)3),
   UNKNOWN((byte)-1);

   private final byte b;

   SocksCmdType(byte var3) {
      this.b = var3;
   }

   @Deprecated
   public static SocksCmdType fromByte(byte var0) {
      return valueOf(var0);
   }

   public static SocksCmdType valueOf(byte var0) {
      for (SocksCmdType var4 : values()) {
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
