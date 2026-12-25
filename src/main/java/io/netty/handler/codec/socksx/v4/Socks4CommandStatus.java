package io.netty.handler.codec.socksx.v4;

import io.netty.util.internal.ObjectUtil;

public class Socks4CommandStatus implements Comparable<Socks4CommandStatus> {
   public static final Socks4CommandStatus SUCCESS = new Socks4CommandStatus(90, "SUCCESS");
   public static final Socks4CommandStatus REJECTED_OR_FAILED = new Socks4CommandStatus(91, "REJECTED_OR_FAILED");
   public static final Socks4CommandStatus IDENTD_UNREACHABLE = new Socks4CommandStatus(92, "IDENTD_UNREACHABLE");
   public static final Socks4CommandStatus IDENTD_AUTH_FAILURE = new Socks4CommandStatus(93, "IDENTD_AUTH_FAILURE");
   private final byte byteValue;
   private final String name;
   private String text;

   public static Socks4CommandStatus valueOf(byte var0) {
      switch (var0) {
         case 90:
            return SUCCESS;
         case 91:
            return REJECTED_OR_FAILED;
         case 92:
            return IDENTD_UNREACHABLE;
         case 93:
            return IDENTD_AUTH_FAILURE;
         default:
            return new Socks4CommandStatus(var0);
      }
   }

   public Socks4CommandStatus(int var1) {
      this(var1, "UNKNOWN");
   }

   public Socks4CommandStatus(int var1, String var2) {
      this.name = (String)ObjectUtil.checkNotNull(var2, "name");
      this.byteValue = (byte)var1;
   }

   public byte byteValue() {
      return this.byteValue;
   }

   public boolean isSuccess() {
      return this.byteValue == 90;
   }

   @Override
   public int hashCode() {
      return this.byteValue;
   }

   @Override
   public boolean equals(Object var1) {
      return !(var1 instanceof Socks4CommandStatus) ? false : this.byteValue == ((Socks4CommandStatus)var1).byteValue;
   }

   public int compareTo(Socks4CommandStatus var1) {
      return this.byteValue - var1.byteValue;
   }

   @Override
   public String toString() {
      String var1 = this.text;
      if (var1 == null) {
         this.text = var1 = this.name + '(' + (this.byteValue & 0xFF) + ')';
      }

      return var1;
   }
}
