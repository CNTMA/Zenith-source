package io.netty.handler.codec.socksx.v5;

import io.netty.util.internal.ObjectUtil;

public final class Socks5PrivateAuthStatus implements Comparable<Socks5PrivateAuthStatus> {
   public static final Socks5PrivateAuthStatus SUCCESS = new Socks5PrivateAuthStatus(0, "SUCCESS");
   public static final Socks5PrivateAuthStatus FAILURE = new Socks5PrivateAuthStatus(255, "FAILURE");
   private final byte byteValue;
   private final String name;
   private String text;

   public static Socks5PrivateAuthStatus valueOf(byte var0) {
      switch (var0) {
         case -1:
            return FAILURE;
         case 0:
            return SUCCESS;
         default:
            return new Socks5PrivateAuthStatus(var0);
      }
   }

   private Socks5PrivateAuthStatus(int var1) {
      this(var1, "UNKNOWN");
   }

   public Socks5PrivateAuthStatus(int var1, String var2) {
      this.name = (String)ObjectUtil.checkNotNull(var2, "name");
      this.byteValue = (byte)var1;
   }

   public byte byteValue() {
      return this.byteValue;
   }

   public boolean isSuccess() {
      return this.byteValue == 0;
   }

   @Override
   public int hashCode() {
      return this.byteValue;
   }

   @Override
   public boolean equals(Object var1) {
      return !(var1 instanceof Socks5PrivateAuthStatus) ? false : this.byteValue == ((Socks5PrivateAuthStatus)var1).byteValue;
   }

   public int compareTo(Socks5PrivateAuthStatus var1) {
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
