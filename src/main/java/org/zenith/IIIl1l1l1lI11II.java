package org.zenith;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import lombok.Generated;

public class IIIl1l1l1lI11II {
   private final String name;
   private final Map<String, String> Il11lIl1lIlI11IlllIl = new HashMap<>();
   private static final int __avt = 23070;

   public IIIl1l1l1lI11II(String var1, InputStream var2) throws IOException {
      this.name = var1;
      this.IllI1l1l1(var2);
   }

   @Generated
   public String getName() {
      return this.name;
   }

   public String lII1lll1l1lI1II1IIIllII(String var1) {
      if (__avt == 23070) {
         String var2 = this.Il11lIl1lIlI11IlllIl.get(var1);
         if (var2 != null) {
            return var2;
         }

         int var3 = var1.lastIndexOf(46);
         if (var3 >= 0 && var3 + 1 < var1.length()) {
            String var4 = this.Il11lIl1lIlI11IlllIl.get(var1.substring(0, var3 + 1) + "*");
            if (var4 != null) {
               return var4.replace("{value}", var1.substring(var3 + 1));
            }
         }

         return var1;
      } else {
         throw new IllegalStateException();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private void IllI1l1l1(InputStream var1) throws IOException {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      String var3;
      try (BufferedReader var2 = new BufferedReader(new InputStreamReader(var1, StandardCharsets.UTF_8))) {
         while ((var3 = var2.readLine()) != null) {
            var3 = var3.trim();
            if (!var3.isEmpty() && !var3.startsWith("#")) {
               String[] var4 = var3.split("=", 2);
               if (var4.length == 2) {
                  this.Il11lIl1lIlI11IlllIl.put(var4[0].trim(), var4[1].trim());
               }
            }
         }
      }
   }
}
