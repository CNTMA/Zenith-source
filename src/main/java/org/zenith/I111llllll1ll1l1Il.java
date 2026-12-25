package org.zenith;

import java.awt.Color;

public final class I111llllll1ll1l1Il {
   public static final int Nk = -1;
   public static final int Nl = -16777216;
   public static final int Nm = -16087809;
   public static final int Nn = -266593250;
   public static final int No = -1;
   public static final int Np = -1712591883;
   private static final int __avt = 23070;

   public static int ConfigManager(int var0, int var1) {
      return Math.clamp(var1, 0, 255) << 24 | var0 & 16777215;
   }

   public static int IIlI1lIlI1I1l1I11l1lII1IIlI(int var0) {
      if (__avt == 23070) {
         return var0 >> 24 & 0xFF;
      } else {
         throw new IllegalStateException();
      }
   }

   public static int Ill111IlI11l(int var0, int var1, float var2) {
      float var3 = Math.clamp(var2, 0.0F, 1.0F);
      int var4 = Math.round(IIlI1lIlI1I1l1I11l1lII1IIlI(var0) + (IIlI1lIlI1I1l1I11l1lII1IIlI(var1) - IIlI1lIlI1I1l1I11l1lII1IIlI(var0)) * var3);
      int var5 = Math.round((var0 >> 16 & 0xFF) + ((var1 >> 16 & 0xFF) - (var0 >> 16 & 0xFF)) * var3);
      int var6 = Math.round((var0 >> 8 & 0xFF) + ((var1 >> 8 & 0xFF) - (var0 >> 8 & 0xFF)) * var3);
      int var7 = Math.round((var0 & 0xFF) + ((var1 & 0xFF) - (var0 & 0xFF)) * var3);
      return lIIl11l111lIIl1ll(var5, var6, var7, var4);
   }

   public static int I1l11IIlIIIll1l1lI1II(int var0, float var1) {
      return ConfigManager(var0, Math.round(IIlI1lIlI1I1l1I11l1lII1IIlI(var0) * Math.clamp(var1, 0.0F, 1.0F)));
   }

   public static int IllI1l1l1(int var0, float var1, float var2) {
      return II1Il11l111II11IIl(System.currentTimeMillis(), var0, var1, var2);
   }

   public static int II1Il11l111II11IIl(long var0, int var2, float var3, float var4) {
      float var5 = (float)((var0 + var2) % 4000L) / 4000.0F;
      return 0xFF000000 | Color.HSBtoRGB(var5, var3, var4) & 16777215;
   }

   private I111llllll1ll1l1Il() {
   }

   public static int Il1lIl(int var0, int var1, int var2, int var3) {
      return 0;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public static int lIIl11l111lIIl1ll(int var0, int var1, int var2, int var3) {
      if (__avt == 23070) {
         return (var3 & 0xFF) << 24 | (var0 & 0xFF) << 16 | (var1 & 0xFF) << 8 | var2 & 0xFF;
      } else {
         throw new IllegalStateException();
      }
   }
}
