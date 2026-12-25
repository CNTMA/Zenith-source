package io.netty.handler.codec.socks;

public enum SocksCmdStatus {
   SUCCESS((byte)0),
   FAILURE((byte)1),
   FORBIDDEN((byte)2),
   NETWORK_UNREACHABLE((byte)3),
   HOST_UNREACHABLE((byte)4),
   REFUSED((byte)5),
   TTL_EXPIRED((byte)6),
   COMMAND_NOT_SUPPORTED((byte)7),
   ADDRESS_NOT_SUPPORTED((byte)8),
   UNASSIGNED((byte)-1);

   private final byte b;

   SocksCmdStatus(byte var3) {
      this.b = var3;
   }

   @Deprecated
   public static SocksCmdStatus fromByte(byte var0) {
      return valueOf(var0);
   }

   public static SocksCmdStatus valueOf(byte var0) {
      for (SocksCmdStatus var4 : values()) {
         if (var4.b == var0) {
            return var4;
         }
      }

      return UNASSIGNED;
   }

   public byte byteValue() {
      return this.b;
   }
}
