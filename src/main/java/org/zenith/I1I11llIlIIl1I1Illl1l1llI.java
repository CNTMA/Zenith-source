package org.zenith;

import java.util.Map;
import java.util.Map.Entry;

public final class I1I11llIlIIl1I1Illl1l1llI {
   public static final int lI1IIl1Il11111l1Il = 0;
   public static final int l1IllI1l111I = 1;
   public static final int IIIl1lIl11llI1l1IIl1 = 2;
   private final String l1Il1111IIl1III111llll1lIl1l;
   private final float Il1I111111Il1l1l1l111lll;
   private final boolean llIlll1lIlllll1IIl11l;
   private final I1I11llIlIIl1I1Illl1l1llI.II1Il11l111II11IIl[][] llllI1IlIIl1II1I1I1;
   private static final int __avt = 23070;

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public String name() {
      if (__avt == 23070) {
         return this.l1Il1111IIl1III111llll1lIl1l;
      } else {
         throw new IllegalStateException();
      }
   }

   public float lll1lI1llll1IIllIIIII1lll() {
      if (__avt == 23070) {
         return this.Il1I111111Il1l1l1l111lll;
      } else {
         throw new IllegalStateException();
      }
   }

   public boolean Ill1l1IlIll() {
      return this.llIlll1lIlllll1IIl11l;
   }

   public void II1Il11l111II11IIl(int var1, float var2, float[] var3) {
      var3[0] = var3[1] = var3[2] = 0.0F;
      var3[3] = var3[4] = var3[5] = 0.0F;
      var3[6] = var3[7] = var3[8] = 1.0F;
      if (this.IIIl1llll1lIIlI1lIlII1l1lI1III(var1)) {
         I1I11llIlIIl1I1Illl1l1llI.II1Il11l111II11IIl[] var4 = this.llllI1IlIIl1II1I1I1[var1];
         if (var4[0] != null) {
            var4[0].II1Il11l111II11IIl(var2, var3, 0, this.llIlll1lIlllll1IIl11l);
         }

         if (var4[1] != null) {
            var4[1].II1Il11l111II11IIl(var2, var3, 3, this.llIlll1lIlllll1IIl11l);
         }

         if (var4[2] != null) {
            var4[2].II1Il11l111II11IIl(var2, var3, 6, this.llIlll1lIlllll1IIl11l);
         }
      }
   }

   public float wrap(float var1) {
      if (this.Il1I111111Il1l1l1l111lll <= 0.0F) {
         return 0.0F;
      }

      if (!this.llIlll1lIlllll1IIl11l) {
         return Math.min(Math.max(var1, 0.0F), this.Il1I111111Il1l1l1l111lll);
      }

      float var2 = var1 % this.Il1I111111Il1l1l1l111lll;
      return var2 < 0.0F ? var2 + this.Il1I111111Il1l1l1l111lll : var2;
   }

   public I1I11llIlIIl1I1Illl1l1llI(String var1, float var2, boolean var3, Map<Integer, I1I11llIlIIl1I1Illl1l1llI.II1Il11l111II11IIl[]> var4, int var5) {
      this.l1Il1111IIl1III111llll1lIl1l = var1;
      this.Il1I111111Il1l1l1l111lll = var2;
      this.llIlll1lIlllll1IIl11l = var3;
      this.llllI1IlIIl1II1I1I1 = new I1I11llIlIIl1I1Illl1l1llI.II1Il11l111II11IIl[var5][];

      for (Entry var7 : var4.entrySet()) {
         if ((Integer)var7.getKey() >= 0 && (Integer)var7.getKey() < var5) {
            this.llllI1IlIIl1II1I1I1[var7.getKey()] = (I1I11llIlIIl1I1Illl1l1llI.II1Il11l111II11IIl[])var7.getValue();
         }
      }
   }

   public boolean IIIl1llll1lIIlI1lIlII1l1lI1III(int var1) {
      return var1 >= 0 && var1 < this.llllI1IlIIl1II1I1I1.length && this.llllI1IlIIl1II1I1I1[var1] != null;
   }

   public static final class II1Il11l111II11IIl {
      final float[] IlIlll1IlIIllIlIIII11l;
      final float[] I1111Il11II11l1;
      final boolean I1I11l11l1Il11;
      private static final int __avt = 23070;

      public II1Il11l111II11IIl(float[] var1, float[] var2, boolean var3) {
         this.IlIlll1IlIIllIlIIII11l = var1;
         this.I1111Il11II11l1 = var2;
         this.I1I11l11l1Il11 = var3;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      private void II1Il11l111II11IIl(int var1, float[] var2, int var3) {
         if (__avt == 23070) {
            var2[var3] = this.I1111Il11II11l1[var1 * 3];
            var2[var3 + 1] = this.I1111Il11II11l1[var1 * 3 + 1];
            var2[var3 + 2] = this.I1111Il11II11l1[var1 * 3 + 2];
         } else {
            throw new IllegalStateException();
         }
      }

      private static float II1Il11l111II11IIl(float var0, float var1, float var2, float var3, float var4) {
         float var5 = var4 * var4;
         float var6 = var5 * var4;
         return 0.5F
            * (2.0F * var1 + (var2 - var0) * var4 + (2.0F * var0 - 5.0F * var1 + 4.0F * var2 - var3) * var5 + (3.0F * var1 - var0 - 3.0F * var2 + var3) * var6);
      }

      void II1Il11l111II11IIl(float var1, float[] var2, int var3, boolean var4) {
         if (__avt == 23070) {
            int var5 = this.IlIlll1IlIIllIlIIII11l.length - 1;
            if (var5 >= 0) {
               if (var1 <= this.IlIlll1IlIIllIlIIII11l[0] || var5 == 0) {
                  this.II1Il11l111II11IIl(0, var2, var3);
               } else if (var1 >= this.IlIlll1IlIIllIlIIII11l[var5]) {
                  this.II1Il11l111II11IIl(var5, var2, var3);
               } else {
                  int var6 = 0;

                  while (var6 < var5 && this.IlIlll1IlIIllIlIIII11l[var6 + 1] < var1) {
                     var6++;
                  }

                  float var7 = this.IlIlll1IlIIllIlIIII11l[var6];
                  float var8 = this.IlIlll1IlIIllIlIIII11l[var6 + 1];
                  float var9 = var8 - var7 <= 1.0E-6F ? 0.0F : (var1 - var7) / (var8 - var7);
                  if (this.I1I11l11l1Il11) {
                     int var13 = var6 - 1 >= 0 ? var6 - 1 : (var4 && var5 >= 2 ? var5 - 1 : 0);
                     int var14 = var6 + 2 <= var5 ? var6 + 2 : (var4 && var5 >= 2 ? Math.min(var6 + 2 - var5, var5) : var5);

                     for (int var12 = 0; var12 < 3; var12++) {
                        var2[var3 + var12] = II1Il11l111II11IIl(
                           this.I1111Il11II11l1[var13 * 3 + var12],
                           this.I1111Il11II11l1[var6 * 3 + var12],
                           this.I1111Il11II11l1[(var6 + 1) * 3 + var12],
                           this.I1111Il11II11l1[var14 * 3 + var12],
                           var9
                        );
                     }
                  } else {
                     for (int var10 = 0; var10 < 3; var10++) {
                        float var11 = this.I1111Il11II11l1[var6 * 3 + var10];
                        var2[var3 + var10] = var11 + (this.I1111Il11II11l1[(var6 + 1) * 3 + var10] - var11) * var9;
                     }
                  }
               }
            }
         } else {
            throw new IllegalStateException();
         }
      }

      public void II1Il11l111II11IIl(String var1, long var2, boolean var4) {
      }
   }
}
