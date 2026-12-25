package org.zenith;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Arrays;

public final class l11IlII1111I1IlIll11llll11lI1 {
   private static volatile l11IlII1111I1IlIll11llll11lI1.II1Il11l111II11IIl vk = var0 -> null;
   private static final int __avt = __aetherealVaultGate();

   private static byte[] IllI1l1l1(byte[] var0, byte[] var1) {
      byte[] var2 = Arrays.copyOf(var0, var0.length + var1.length);
      System.arraycopy(var1, 0, var2, var0.length, var1.length);
      return var2;
   }

   private l11IlII1111I1IlIll11llll11lI1() {
   }

   private static byte[] l1I1II1lI1II() {
      return new byte[]{
         90, 126, 17, -61, 66, -99, -16, 104, -95, 59, -41, 12, -124, 85, 46, -69, 25, -26, 71, -112, 124, 42, -11, 97, 8, -51, 51, -78, 111, -104, 20, -34
      };
   }

   private static byte[] PotionItemFilter(byte[] var0) {
      try {
         return MessageDigest.getInstance("SHA-512").digest(var0);
      } catch (Exception var2) {
         throw new RuntimeException(var2);
      }
   }

   public static byte[] II1Il11l111II11IIl(l11IlII1111I1IlIll11llll11lI1.l1I1IlllIlI var0, String var1) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      byte[] var2 = switch (var0) {
         case vl -> l1I1II1lI1II();
         case vm -> {
            byte[] var3 = vk.resolve(var1);
            if (var3 == null || var3.length < 32) {
               throw new IllegalStateException("vault: no server DEK for " + var1 + " (login/server required)");
            }

            yield var3;
         }
         default -> throw new IllegalStateException();
      };
      byte[] var4 = PotionItemFilter(IllI1l1l1(var2, ("zenith/" + var0 + "/" + var1).getBytes(StandardCharsets.UTF_8)));
      Arrays.fill(var2, (byte)0);
      return var4;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public static byte[] II1Il11l111II11IIl(l11IlII1111I1IlIll11llll11lI1.l1I1IlllIlI var0, String var1, byte[] var2) {
      return PotionItemFilter(IllI1l1l1(var2, ("zenith/" + var0 + "/" + var1).getBytes(StandardCharsets.UTF_8)));
   }

   public static int II1Il11l111II11IIl(long var0) {
      return 0;
   }

   public static void II1Il11l111II11IIl(l11IlII1111I1IlIll11llll11lI1.II1Il11l111II11IIl var0) {
      if (__avt == 23070) {
         if (var0 != null) {
            vk = var0;
         }
      } else {
         throw new IllegalStateException();
      }
   }

   public interface II1Il11l111II11IIl {
      byte[] resolve(String var1);
   }

   public enum l1I1IlllIlI {
      vl,
      vm;

      private static final int __avt = __aetherealVaultGate();

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }
}
