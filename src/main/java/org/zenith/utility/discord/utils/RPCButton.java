package org.zenith.utility.discord.utils;

import java.io.Serializable;
import lombok.Generated;

public class RPCButton implements Serializable {
   private final String url;
   private final String label;
   private static final int __avt = 23070;

   public static RPCButton create(String var0, String var1) {
      if (__avt == 23070) {
         var0 = var0.substring(0, Math.min(var0.length(), 31));
         return new RPCButton(var0, var1);
      } else {
         throw new IllegalStateException();
      }
   }

   @Generated
   public String getUrl() {
      if (__avt == 23070) {
         return this.url;
      } else {
         throw new IllegalStateException();
      }
   }

   protected RPCButton(String var1, String var2) {
      this.label = var1;
      this.url = var2;
   }

   @Generated
   public String getLabel() {
      return this.label;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }
}
