package org.zenith;

import java.util.Arrays;
import java.util.List;
import net.minecraft.util.Identifier;

public final class lI11l1IIl1II11l11lI11 {
   private static final long afh = 488613995701L;
   private static final int afi = 48;
   private static final float afj = 0.55F;
   private static final double afk = 0.01;
   private static final double afl = 0.004;
   private static final double afm = 0.006;
   private static final double afn = 0.05;
   private static final float afo = 0.015F;
   private static final float afp = 0.167F;
   private static final float afq = 0.147F;
   private static final float afr = 0.054F;
   private static final float afs = 0.585F;
   private static final float aft = 5.5F;
   private static final float afu = 0.24F;
   private static final float afv = 0.58F;
   private static final float afw = 0.38F;
   private static final float afx = 2.0F;
   private static final float afy = 0.42F;
   private static final float afz = 14.0F;
   private static final float afA = 0.16F;
   private static final float[] afB = new float[]{0.78F, 0.84F, 0.96F};
   private static final float afC = 1.6F;
   private static final float afD = 0.1F;
   private static final float afE = 90.0F;
   private static final float afF = 0.95F;
   private static final int afG = 127;
   private static final float afH = 0.35F;
   private static final long afI = 400L;
   private static final float[] afJ = new float[]{0.95F, 0.97F, 1.0F};
   private static final float[] afK = new float[]{0.74F, 0.81F, 0.96F};
   private static final lI11l1IIl1II11l11lI11.II1Il11l111II11IIl afL = new lI11l1IIl1II11l11lI11.II1Il11l111II11IIl();
   private static final Identifier afM = org.zenith.II1Il11l111II11IIl.II1Il11l111II11IIl("visuals/weather/flake.png");
   private static final float afN = 15.0F;
   private static final int afO = 18;
   private static double[] afP = new double[0];
   private static int afQ;
   private static final int __avt = __aetherealVaultGate();

   private static void II1Il11l111II11IIl(
      lI11l1IIl1II11l11lI11.II1Il11l111II11IIl var0,
      JumpCircleRenderer var1,
      II1IIll1IlI1llII1lIlI1I1 var2,
      l1111IIIII1l var3,
      float var4,
      I11llII1IlIll1lllllII1IlI var5,
      long var6,
      double var8,
      double var10,
      double var12,
      int var14,
      float var15
   ) {
      boolean var16 = var0 == afL;
      if (!var3.ajz) {
         var0.agd = false;
         if (var16) {
            lll1lI1I1l1l.ll1lI1l111lllllI1();
            Il1I1llI1I11I11lIIIIII();
         }
      } else {
         float var17 = var3.ajt * Math.clamp(var4, 0.0F, 1.0F);
         if (var17 <= 0.02F) {
            var0.agd = false;
            if (var16) {
               Il1I1llI1I11I11lIIIIII();
            }
         } else {
            var1.llllII1lIII1I1ll1lIIIl(0.0F);
            int var18 = (int)Math.floor(var8);
            int var19 = (int)Math.floor(var12);
            int var20 = Math.min(var14, var2.llI1lIllIl1Il1l1I1lIIl1Il());
            if (var16) {
               lll1lI1I1l1l.IIl1111llIIIl1lII1lIlI(var6);
            }

            l1I1IlllIlI(var1, var3, var4, var6, var8, var10, var12);
            boolean var21 = var16 && IlI1IlI1lIIlll1.I1l1I111Il1l1111IIl1Il();
            boolean var22 = II1Il11l111II11IIl(var0, var2, var3, var18, var19, var20, var17 * var15, var8, var10, var12, var6, var21);
            long var23 = var16 ? II1Il11l111II11IIl(var2) : 0L;
            if (var22 || var23 != var0.agc) {
               System.arraycopy(var0.afT, 0, var0.afU, 0, var0.afX * var0.afX);
               System.arraycopy(var0.afV, 0, var0.afW, 0, var0.afX * var0.afX);
               if (var16) {
                  II1Il11l111II11IIl(var0, var2);
               }

               var0.agc = var23;
            }

            float[] var25 = var0.afU;
            int[] var26 = var0.uh;
            if (var21) {
               long var27 = (II1Il11l111II11IIl(var0, var18, var19, var20, var2) * 31L + lll1lI1I1l1l.llI11Il1II1ll1I1IIIII11(var6)) * 31L + var0.agc;
               boolean var29 = Double.isNaN(var0.afS) || Math.abs(var10 - var0.afS) > 16.0;
               if (var27 == var0.afR && !var29 && IlI1IlI1lIIlll1.lIII11IlllIl()) {
                  return;
               }

               var0.afR = var27;
               var0.afS = var10;
               IlI1IlI1lIIlll1.III11l1Il();
               WProf.III1II11I111(1);
            }

            long var55 = var16 ? WProf.lll1ll11III1() : 0L;
            int var56 = var20 * var20;

            for (int var30 = -var20; var30 <= var20; var30++) {
               for (int var31 = -var20; var31 <= var20; var31++) {
                  if (var30 * var30 + var31 * var31 <= var56) {
                     int var32 = var18 + var30;
                     int var33 = var19 + var31;
                     int var34 = var32 - var2.l1I1I1I1l11();
                     int var35 = var33 - var2.I1l1l1l1llI();
                     double var36 = var2.lI1II1ll1IIlI1l1lIl1(var34, var35);
                     if (var36 != Double.NEGATIVE_INFINITY && var2.lIllllII11IIIll11I(var34, var35) && !(Math.abs(var36 - var10) > 64.0)) {
                        int var38 = var0.CancellableEvent(var32, var33);
                        int var39 = var0.CancellableEvent(var32 + 1, var33);
                        int var40 = var0.CancellableEvent(var32 + 1, var33 + 1);
                        int var41 = var0.CancellableEvent(var32, var33 + 1);
                        if (var38 >= 0 && var39 >= 0 && var40 >= 0 && var41 >= 0) {
                           float var42 = lll1lI1I1l1l.II1Il11l111II11IIl(var32, var33, var36, var6);
                           if (!(var42 <= 0.001F)) {
                              float var43 = var2.I1IlII1l1l1lll(var34, var35) ? 0.55F : 1.0F;
                              float var44 = II1Il11l111II11IIl(var0, var38, var36) * II1Il11l111II11IIl(var42, var32, var33) * var43;
                              float var45 = II1Il11l111II11IIl(var0, var39, var36) * II1Il11l111II11IIl(var42, var32 + 1, var33) * var43;
                              float var46 = II1Il11l111II11IIl(var0, var40, var36) * II1Il11l111II11IIl(var42, var32 + 1, var33 + 1) * var43;
                              float var47 = II1Il11l111II11IIl(var0, var41, var36) * II1Il11l111II11IIl(var42, var32, var33 + 1) * var43;
                              if (!(var44 + var45 + var46 + var47 <= 0.008F)) {
                                 double var48 = var36 + 0.006;
                                 int var50 = var26[var38];
                                 int var51 = var26[var39];
                                 int var52 = var26[var40];
                                 int var53 = var26[var41];
                                 II1Il11l111II11IIl(
                                    var1,
                                    var21,
                                    var32,
                                    var48 + var44,
                                    var33,
                                    var32,
                                    var48 + var47,
                                    var33 + 1,
                                    var32 + 1,
                                    var48 + var46,
                                    var33 + 1,
                                    var32 + 1,
                                    var48 + var45,
                                    var33,
                                    var50,
                                    var53,
                                    var52,
                                    var51
                                 );
                                 float var54 = var42 * var43;
                                 II1Il11l111II11IIl(var1, var21, var2, var32, var33, var36, var48, 0, -1, var50, var51, var44, var45, var54, var6);
                                 II1Il11l111II11IIl(var1, var21, var2, var32, var33, var36, var48, 1, 0, var51, var52, var45, var46, var54, var6);
                                 II1Il11l111II11IIl(var1, var21, var2, var32, var33, var36, var48, 0, 1, var52, var53, var46, var47, var54, var6);
                                 II1Il11l111II11IIl(var1, var21, var2, var32, var33, var36, var48, -1, 0, var53, var50, var47, var44, var54, var6);
                              }
                           }
                        }
                     }
                  }
               }
            }

            WProf.Animation(22, var55);
         }
      }
   }

   private static long II1Il11l111II11IIl(lI11l1IIl1II11l11lI11.II1Il11l111II11IIl var0, int var1, int var2, int var3, II1IIll1IlI1llII1lIlI1I1 var4) {
      long var5 = 1125899906842597L;
      var5 = var5 * 31L + var1;
      var5 = var5 * 31L + var2;
      var5 = var5 * 31L + var3;
      var5 = var5 * 31L + var4.l1I1I1I1l11();
      var5 = var5 * 31L + var4.I1l1l1l1llI();
      return var5 * 31L + var0.agb;
   }

   private static void II1Il11l111II11IIl(
      lI11l1IIl1II11l11lI11.II1Il11l111II11IIl var0, II1IIll1IlI1llII1lIlI1I1 var1, l1111IIIII1l var2, int var3, int var4, int var5, float var6
   ) {
      var0.afY = var5 + 2;
      var0.afZ = var3;
      var0.aga = var4;
      var0.afX = var0.afY * 2 + 1;
      int var7 = var0.afX * var0.afX;
      if (var0.afT.length < var7) {
         var0.afT = new float[var7];
         var0.afU = new float[var7];
         var0.afV = new float[var7];
         var0.afW = new float[var7];
         var0.uh = new int[var7];
         var0.agD = -1;
      }

      int var8 = var0.afY;
      float[] var9 = var0.afT;
      l1I1IlllIlI(var0, var5);
      float[] var10 = var0.agB;
      float var11 = var2.ajp;
      float var12 = var2.ajq;
      float var13 = (float)Math.sqrt(var11 * var11 + var12 * var12);
      if (var13 < 1.0E-4F) {
         var11 = 0.7071F;
         var12 = 0.7071F;
      } else {
         var11 /= var13;
         var12 /= var13;
      }

      var0.I1lIIII1III1lIlIl1l(var0.afX, var11, var12);
      II1Il11l111II11IIl(var0, var1, var7, var11, var12);
      float[] var14 = var0.agl;
      float[] var15 = var0.agm;
      float[] var16 = var0.ago;
      float[] var17 = var0.afV;

      for (int var18 = -var8; var18 <= var8; var18++) {
         for (int var19 = -var8; var19 <= var8; var19++) {
            int var20 = var0.IIIlI11l111Il1ll1I1l1I1lllll(var18, var19);
            float var21 = var6 * var10[var20] * var15[var20];
            var9[var20] = var14[var20] * var21;
            var17[var20] = var16[var20] * var21;
         }
      }

      II1Il11l111II11IIl(var0);
      l1I1IlllIlI(var0);
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private static void II1Il11l111II11IIl(lI11l1IIl1II11l11lI11.II1Il11l111II11IIl var0, II1IIll1IlI1llII1lIlI1I1 var1) {
      float[] var2 = var0.afU;

      for (int var3 = 0; var3 < afQ; var3++) {
         long var4 = II1Il11l111II11IIl(var1, var3);
         if (var4 != Long.MIN_VALUE) {
            int var6 = (int)(var4 >> 32);
            int var7 = (int)var4;

            for (int var8 = 0; var8 <= 1; var8++) {
               for (int var9 = 0; var9 <= 1; var9++) {
                  int var10 = var0.CancellableEvent(var6 + var8, var7 + var9);
                  if (var10 >= 0) {
                     var2[var10] = Math.min(var2[var10], 0.015F);
                     var0.afW[var10] = 0.0F;
                  }
               }
            }
         }
      }
   }

   private static float I1lIIII1III1lIlIl1l(II1IIll1IlI1llII1lIlI1I1 var0, int var1, int var2) {
      double var3 = l1IIl11lI(var0, var1, var2);
      if (var3 == Double.NEGATIVE_INFINITY) {
         return 1.0F;
      }

      float var5 = 0.0F;

      for (int var6 = -1; var6 <= 1; var6++) {
         for (int var7 = -1; var7 <= 1; var7++) {
            if (var6 != 0 || var7 != 0) {
               double var8 = l1IIl11lI(var0, var1 + var6, var2 + var7);
               if (var8 != Double.NEGATIVE_INFINITY) {
                  float var10 = (float)(var8 - var3);
                  if (var10 >= 0.5F) {
                     var5 += Math.min(1.0F, var10 / 3.0F);
                  }
               }
            }
         }
      }

      return 1.0F - Math.min(0.42F, var5 * 0.14F);
   }

   private static long II1Il11l111II11IIl(l1111IIIII1l var0, float var1, boolean var2) {
      long var3 = Float.floatToIntBits(var1);
      var3 = var3 * 31L + Float.floatToIntBits(var0.ajp);
      var3 = var3 * 31L + Float.floatToIntBits(var0.ajq);
      if (var2) {
         return var3;
      }

      for (int var5 = 0; var5 < 3; var5++) {
         var3 = var3 * 31L + Float.floatToIntBits(var0.aiJ[var5]);
         var3 = var3 * 31L + Float.floatToIntBits(var0.aiK[var5]);
         var3 = var3 * 31L + Float.floatToIntBits(var0.aiG[var5]);
         var3 = var3 * 31L + Float.floatToIntBits(var0.aiH[var5]);
      }

      return var3;
   }

   private static float II1Il11l111II11IIl(float[] var0, float[] var1, int var2, float var3, float var4) {
      return Math.abs(var1[var2] - var3) < 0.05 ? var0[var2] : var4;
   }

   private static void l1I1IlllIlI(lI11l1IIl1II11l11lI11.II1Il11l111II11IIl var0) {
      int var1 = var0.afY - 1;
      float[] var2 = var0.afV;
      float[] var3 = var0.afW;
      float[] var4 = var0.agp;
      int var5 = var0.afX * var0.afX;

      for (int var6 = 0; var6 < 2.0F; var6++) {
         System.arraycopy(var2, 0, var3, 0, var5);

         for (int var7 = -var1; var7 <= var1; var7++) {
            for (int var8 = -var1; var8 <= var1; var8++) {
               int var9 = var0.IIIlI11l111Il1ll1I1l1I1lllll(var7, var8);
               float var10 = var3[var9];
               float var11 = var4[var9];
               float var12 = II1Il11l111II11IIl(var3, var4, var0.IIIlI11l111Il1ll1I1l1I1lllll(var7 - 1, var8), var11, var10)
                  + II1Il11l111II11IIl(var3, var4, var0.IIIlI11l111Il1ll1I1l1I1lllll(var7 + 1, var8), var11, var10)
                  + II1Il11l111II11IIl(var3, var4, var0.IIIlI11l111Il1ll1I1l1I1lllll(var7, var8 - 1), var11, var10)
                  + II1Il11l111II11IIl(var3, var4, var0.IIIlI11l111Il1ll1I1l1I1lllll(var7, var8 + 1), var11, var10);
               var2[var9] = var10 * 0.42F + var12 * 0.25F * 0.58000004F;
            }
         }
      }
   }

   public static void II1Il11l111II11IIl(
      JumpCircleRenderer var0,
      II1IIll1IlI1llII1lIlI1I1 var1,
      l1111IIIII1l var2,
      float var3,
      I11llII1IlIll1lllllII1IlI var4,
      long var5,
      double var7,
      double var9,
      double var11,
      float var13
   ) {
      if (__avt == 23070) {
         II1Il11l111II11IIl(afL, var0, var1, var2, var3, var4, var5, var7, var9, var11, 48, var13);
      } else {
         throw new IllegalStateException();
      }
   }

   private static float smoothstep(float var0, float var1, float var2) {
      float var3 = Math.clamp((var2 - var0) / Math.max(var1 - var0, 1.0E-4F), 0.0F, 1.0F);
      return var3 * var3 * (3.0F - 2.0F * var3);
   }

   private static void l1I1IlllIlI(lI11l1IIl1II11l11lI11.II1Il11l111II11IIl var0, int var1) {
      int var2 = var0.afY;
      int var3 = var0.afX * var0.afX;
      if (var0.agD != var1 || var0.agB.length < var3) {
         if (var0.agB.length < var3) {
            var0.agB = new float[var3];
            var0.agC = new float[var3];
         }

         for (int var4 = -var2; var4 <= var2; var4++) {
            for (int var5 = -var2; var5 <= var2; var5++) {
               float var6 = (float)Math.sqrt(var4 * var4 + var5 * var5);
               int var7 = var0.IIIlI11l111Il1ll1I1l1I1lllll(var4, var5);
               var0.agB[var7] = 1.0F - smoothstep(var2 - 9.0F, var2 - 2.0F, var6);
               var0.agC[var7] = 1.0F - smoothstep(var1 - 8.0F, var1, var6);
            }
         }

         var0.agD = var1;
      }
   }

   private static double l1IIl11lI(II1IIll1IlI1llII1lIlI1I1 var0, int var1, int var2) {
      return var0.lI1II1ll1IIlI1l1lIl1(var1 - var0.l1I1I1I1l11(), var2 - var0.I1l1l1l1llI());
   }

   public static void Animation(double[] var0, int var1) {
      if (var0 != null && var1 > 0) {
         if (afP.length < var1 * 3) {
            afP = new double[var1 * 3];
         }

         System.arraycopy(var0, 0, afP, 0, var1 * 3);
         afQ = var1;
      } else {
         afQ = 0;
      }
   }

   private lI11l1IIl1II11l11lI11() {
   }

   private static int I1l11111lII11I1ll11lIlII(int var0) {
      int var1 = Math.min(var0 >>> 24 & 0xFF, 254);
      return var0 & 16777215 | var1 << 24;
   }

   private static float II1Il11l111II11IIl(lI11l1IIl1II11l11lI11.II1Il11l111II11IIl var0, int var1, double var2) {
      float var4 = var0.afU[var1];
      float var5 = var0.afW[var1];
      if (var5 > 0.0F && var2 - var0.agp[var1] < 0.05) {
         var4 += var5;
      }

      return var4;
   }

   private static long II1Il11l111II11IIl(II1IIll1IlI1llII1lIlI1I1 var0, int var1) {
      double var2 = afP[var1 * 3];
      double var4 = afP[var1 * 3 + 1];
      double var6 = afP[var1 * 3 + 2];
      int var8 = (int)Math.floor(var2);
      int var9 = (int)Math.floor(var6);
      double var10 = var0.lI1II1ll1IIlI1l1lIl1(var8 - var0.l1I1I1I1l11(), var9 - var0.I1l1l1l1llI());
      return var10 != Double.NEGATIVE_INFINITY && !(var4 < var10 - 0.3) && !(var4 > var10 + 1.2) ? (long)var8 << 32 | var9 & 4294967295L : Long.MIN_VALUE;
   }

   private static long II1Il11l111II11IIl(II1IIll1IlI1llII1lIlI1I1 var0) {
      long var1 = 17L;

      for (int var3 = 0; var3 < afQ; var3++) {
         long var4 = II1Il11l111II11IIl(var0, var3);
         if (var4 != Long.MIN_VALUE) {
            var1 = var1 * 31L + var4;
         }
      }

      return var1;
   }

   private static float llII1lI1I1l(int var0, int var1) {
      return JumpCircleRenderer.II1Il11l111II11IIl(488613995701L ^ var0 * -7046029254386353131L, var1, 3);
   }

   private static boolean II1Il11l111II11IIl(II1IIll1IlI1llII1lIlI1I1 var0, int var1, int var2, double var3, float var5, long var6) {
      int var8 = var1 - var0.l1I1I1I1l11();
      int var9 = var2 - var0.I1l1l1l1llI();
      double var10 = var0.lI1II1ll1IIlI1l1lIl1(var8, var9);
      if (var10 != Double.NEGATIVE_INFINITY && !(Math.abs(var10 - var3) > 0.05)) {
         float var12 = lll1lI1I1l1l.II1Il11l111II11IIl(var1, var2, var10, var6);
         if (var0.I1IlII1l1l1lll(var8, var9)) {
            var12 *= 0.55F;
         }

         if (!var0.lIllllII11IIIll11I(var8, var9)) {
            var12 = 0.0F;
         }

         return var12 < var5 - 0.12F;
      } else {
         return false;
      }
   }

   private static float l1lll11l1l(II1IIll1IlI1llII1lIlI1I1 var0, int var1, int var2) {
      int var3 = 0;
      double var4 = Double.NEGATIVE_INFINITY;
      int var6 = 0;
      int var7 = 0;

      for (int var8 = -1; var8 <= 0; var8++) {
         for (int var9 = -1; var9 <= 0; var9++) {
            int var10 = var1 + var8 - var0.l1I1I1I1l11();
            int var11 = var2 + var9 - var0.I1l1l1l1llI();
            double var12 = var0.lI1II1ll1IIlI1l1lIl1(var10, var11);
            if (var12 != Double.NEGATIVE_INFINITY && var0.lIllllII11IIIll11I(var10, var11)) {
               var3++;
               if (var4 == Double.NEGATIVE_INFINITY) {
                  var4 = var12;
                  var6 = 1;
               } else if (Math.abs(var12 - var4) < 0.05) {
                  var6++;
               }

               var7 = Math.max(var7, var6);
            }
         }
      }

      return var3 == 0 ? 0.0F : 0.8F + 0.2F * (var7 / 4.0F);
   }

   private static double II1Il11l111II11IIl(II1IIll1IlI1llII1lIlI1I1 var0, int var1, int var2, int var3, int var4) {
      int var5 = var3 > 0 ? var1 - var3 : (var3 < 0 ? var1 - 1 - var3 : var1 - 1);
      int var6 = var3 == 0 ? var1 : var5;
      int var7 = var4 > 0 ? var2 - var4 : (var4 < 0 ? var2 - 1 - var4 : var2 - 1);
      int var8 = var4 == 0 ? var2 : var7;
      double var9 = l1IIl11lI(var0, var5, var7);
      if (var6 != var5) {
         var9 = Math.max(var9, l1IIl11lI(var0, var6, var7));
      }

      if (var8 != var7) {
         var9 = Math.max(var9, l1IIl11lI(var0, var5, var8));
         if (var6 != var5) {
            var9 = Math.max(var9, l1IIl11lI(var0, var6, var8));
         }
      }

      return var9;
   }

   private static int IlllIlllllllIIlI1lI11I11lIll(float var0, float var1, float var2) {
      float var3 = 0.965F + 0.07F * var2;
      float var4 = afJ[0] * var3 * var1;
      float var5 = afJ[1] * var3 * var1;
      float var6 = afJ[2] * var3 * var1;
      float var7 = Math.clamp(var0 / 0.16F, 0.0F, 1.0F);
      var4 *= afK[0] + (1.0F - afK[0]) * var7;
      var5 *= afK[1] + (1.0F - afK[1]) * var7;
      var6 *= afK[2] + (1.0F - afK[2]) * var7;
      return 0xFF000000 | channel(var4 * 255.0F) << 16 | channel(var5 * 255.0F) << 8 | channel(var6 * 255.0F);
   }

   private static void II1Il11l111II11IIl(
      lI11l1IIl1II11l11lI11.II1Il11l111II11IIl var0,
      II1IIll1IlI1llII1lIlI1I1 var1,
      int var2,
      int var3,
      float var4,
      float var5,
      int var6,
      int var7,
      int var8,
      int var9,
      int var10
   ) {
      int var11 = var0.l1lll1lllI1I11(var2, var3);
      float var12;
      if (var0.agG[var11] == var2 && var0.agH[var11] == var3) {
         var12 = var0.agI[var11];
      } else {
         float var13 = var2 * var4 + var3 * var5;
         float var14 = -var2 * var5 + var3 * var4;
         float var15 = llII1lI1I1l(var13 * 0.24F, var14 * 0.58F) * 0.68F + llII1lI1I1l(var13 * 0.24F * 3.1F + 11.3F, var14 * 0.58F * 2.4F + 4.1F) * 0.32F;
         float var16 = llII1lI1I1l(var13 * 0.9F + 31.1F, var14 * 2.2F + 7.7F);
         var12 = 0.147F * var15 + 0.054F * var16;
         var0.agG[var11] = var2;
         var0.agH[var11] = var3;
         var0.agI[var11] = var12;
      }

      float var17 = I1lIIII1III1lIlIl1l(var1, var2, var3);
      float var18 = 0.35F + 0.65F * var17;
      var0.agq[var10] = 0.167F + var12 * var18;
      double var19 = lIIl11l111lIIl1ll(var1, var2, var3);
      var0.agu[var10] = var19 == Double.NEGATIVE_INFINITY ? Float.NEGATIVE_INFINITY : (float)var19;
      var0.agt[var10] = var19 == Double.NEGATIVE_INFINITY ? 0.0F : 0.585F * II1Il11l111II11IIl(var1, var2, var3, var19, var6, var7, var8, var9);
      var0.agr[var10] = l1lll11l1l(var1, var2, var3) * (1.0F - l1I1IlllIlI(var1, var2, var3));
      var0.ags[var10] = var17;
   }

   private static long II1Il11l111II11IIl(lI11l1IIl1II11l11lI11.II1Il11l111II11IIl var0, int var1) {
      long var2 = 1L;

      for (int var4 = 0; var4 < var1; var4++) {
         var2 = var2 * 31L + Float.floatToRawIntBits(var0.afU[var4]);
         var2 = var2 * 31L + Float.floatToRawIntBits(var0.afW[var4]);
         var2 = var2 * 31L + var0.uh[var4];
      }

      return var2;
   }

   private static float llII1lI1I1l(float var0, float var1) {
      int var2 = (int)Math.floor(var0);
      int var3 = (int)Math.floor(var1);
      float var4 = var0 - var2;
      float var5 = var1 - var3;
      var4 = var4 * var4 * (3.0F - 2.0F * var4);
      var5 = var5 * var5 * (3.0F - 2.0F * var5);
      float var6 = llII1lI1I1l(var2, var3);
      float var7 = llII1lI1I1l(var2 + 1, var3);
      float var8 = llII1lI1I1l(var2, var3 + 1);
      float var9 = llII1lI1I1l(var2 + 1, var3 + 1);
      return (var6 * (1.0F - var4) + var7 * var4) * (1.0F - var5) + (var8 * (1.0F - var4) + var9 * var4) * var5;
   }

   private static void II1Il11l111II11IIl(lI11l1IIl1II11l11lI11.II1Il11l111II11IIl var0) {
      int var1 = var0.afY - 1;
      float[] var2 = var0.afT;
      float[] var3 = var0.afU;

      for (int var4 = 0; var4 < 2.0F; var4++) {
         System.arraycopy(var2, 0, var3, 0, var0.afX * var0.afX);

         for (int var5 = -var1; var5 <= var1; var5++) {
            for (int var6 = -var1; var6 <= var1; var6++) {
               float var7 = var3[var0.IIIlI11l111Il1ll1I1l1I1lllll(var5 - 1, var6)]
                  + var3[var0.IIIlI11l111Il1ll1I1l1I1lllll(var5 + 1, var6)]
                  + var3[var0.IIIlI11l111Il1ll1I1l1I1lllll(var5, var6 - 1)]
                  + var3[var0.IIIlI11l111Il1ll1I1l1I1lllll(var5, var6 + 1)];
               var2[var0.IIIlI11l111Il1ll1I1l1I1lllll(var5, var6)] = var3[var0.IIIlI11l111Il1ll1I1l1I1lllll(var5, var6)] * 0.42F + var7 * 0.25F * 0.58000004F;
            }
         }
      }
   }

   private static void l1I1IlllIlI(JumpCircleRenderer var0, l1111IIIII1l var1, float var2, long var3, double var5, double var7, double var9) {
      List var11 = lll1lI1I1l1l.l11I1l1IIlI1lll111lII1I1IlI1();
      if (!var11.isEmpty()) {
         var0.MojangApi(afM);
         var0.llllII1lIII1I1ll1lIIIl(0.0F);

         for (lll1lI1I1l1l.II1Il11l111II11IIl var13 : var11) {
            float var14 = (float)(var3 - var13.at()) / 900.0F;
            if (!(var14 < 0.0F) && !(var14 >= 1.0F)) {
               double var15 = var13.ll1I1I1Il1l111l1I11Ill11I11l1() + 0.5;
               double var17 = var13.l11I1l1l11l111IIl1() + 0.5;
               double var19 = var15 - var5;
               double var21 = var17 - var9;
               if (!(var19 * var19 + var21 * var21 > 4096.0)) {
                  float var23 = var14 * 0.9F;
                  double var24 = Math.max(0.02, var13.lllIIll11() - var13.II1I1IllIl());
                  float var26 = (float)Math.sqrt(2.0 * var24 / 15.0);
                  long var27 = 488613995701L ^ Double.doubleToLongBits(var13.ll1I1I1Il1l111l1I11Ill11I11l1()) ^ Long.rotateLeft(var13.at(), 19);

                  for (int var29 = 0; var29 < 18; var29++) {
                     float var30 = var23 - JumpCircleRenderer.II1Il11l111II11IIl(var27, var29, 0) * 0.14F;
                     if (!(var30 <= 0.0F)) {
                        double var31 = 7.5 * var30 * var30;
                        double var33 = var13.lllIIll11() - var31;
                        float var35;
                        if (var33 <= var13.II1I1IllIl()) {
                           var33 = var13.II1I1IllIl() + 0.015;
                           var35 = Math.max(0.0F, 1.0F - (var30 - var26) / 0.3F);
                        } else {
                           var35 = 1.0F;
                        }

                        if (!(var35 <= 0.02F)) {
                           double var36 = JumpCircleRenderer.II1Il11l111II11IIl(var27, var29, 1) * Math.PI * 2.0;
                           float var38 = 0.12F + 0.26F * JumpCircleRenderer.II1Il11l111II11IIl(var27, var29, 2);
                           double var39 = 0.35 + var30 * 1.5;
                           double var41 = var15 + Math.cos(var36) * var38 * var39;
                           double var43 = var17 + Math.sin(var36) * var38 * var39;
                           float var45 = 0.028F + 0.04F * JumpCircleRenderer.II1Il11l111II11IIl(var27, var29, 3);
                           int var46 = l1lII1IIl1lllll1II11l11IIl.lIll1Il1lll111l11l1I1llllI(
                              var1.ajr, var35 * (0.55F + 0.35F * JumpCircleRenderer.II1Il11l111II11IIl(var27, var29, 4)) * Math.clamp(var2, 0.0F, 1.0F)
                           );
                           var0.II1Il11l111II11IIl(var41, var33, var43, 0.0, 1.0, 0.0, var45, var45, 0.5F, 0.5F, 1.0F, 1.0F, var46);
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private static int channel(float var0) {
      return Math.clamp((int)(var0 + 0.5F), 0, 255);
   }

   private static float II1Il11l111II11IIl(float var0, int var1, int var2) {
      if (var0 >= 1.0F) {
         return 1.0F;
      }

      float var3 = llII1lI1I1l(var1 + 811, var2 - 277) * 0.18F;
      float var4 = Math.clamp((var0 - var3) / (1.0F - var3), 0.0F, 1.0F);
      return Math.max(var4, var0 * 0.55F);
   }

   private static int IIl1IlII1III1IIl1IIl(int var0, float var1) {
      int var2 = var0 >>> 24 & 0xFF;
      int var3 = (int)((var0 >> 16 & 0xFF) * var1);
      int var4 = (int)((var0 >> 8 & 0xFF) * var1);
      int var5 = (int)((var0 & 0xFF) * var1);
      return var2 << 24 | var3 << 16 | var4 << 8 | var5;
   }

   private static float l1I1IlllIlI(II1IIll1IlI1llII1lIlI1I1 var0, int var1, int var2) {
      float var3 = 0.0F;

      for (int var4 = -1; var4 <= 0; var4++) {
         for (int var5 = -1; var5 <= 0; var5++) {
            var3 = Math.max(var3, var0.I1Il11lI11lIIll1l(var1 + var4 - var0.l1I1I1I1l11(), var2 + var5 - var0.I1l1l1l1llI()));
         }
      }

      return var3;
   }

   private static void II1Il11l111II11IIl(
      lI11l1IIl1II11l11lI11.II1Il11l111II11IIl var0,
      II1IIll1IlI1llII1lIlI1I1 var1,
      l1111IIIII1l var2,
      int var3,
      float var4,
      double var5,
      double var7,
      double var9,
      boolean var11
   ) {
      float[] var12 = var0.afT;
      float[] var13 = var0.afV;
      int var14 = var0.afZ;
      int var15 = var0.aga;
      float var16 = IlllIlllllllIIlI1lI11I11lIll(var2.aiJ);
      float var17 = var2.aiJ[0] / var16;
      float var18 = var2.aiJ[1] / var16;
      float var19 = var2.aiJ[2] / var16;
      float var20 = (var2.aiG[0] + var2.aiH[0]) * 0.5F + 0.16F;
      float var21 = (var2.aiG[1] + var2.aiH[1]) * 0.5F + 0.16F;
      float var22 = (var2.aiG[2] + var2.aiH[2]) * 0.5F + 0.17F;
      float[] var23 = var0.agn;
      float[] var24 = var0.agC;
      int var25 = var0.afY - 1;

      for (int var26 = -var25; var26 <= var25; var26++) {
         for (int var27 = -var25; var27 <= var25; var27++) {
            int var28 = var0.IIIlI11l111Il1ll1I1l1I1lllll(var26, var27);
            float var29 = var12[var0.IIIlI11l111Il1ll1I1l1I1lllll(var26 - 1, var27)] + var13[var0.IIIlI11l111Il1ll1I1l1I1lllll(var26 - 1, var27)];
            float var30 = var12[var0.IIIlI11l111Il1ll1I1l1I1lllll(var26 + 1, var27)] + var13[var0.IIIlI11l111Il1ll1I1l1I1lllll(var26 + 1, var27)];
            float var31 = var12[var0.IIIlI11l111Il1ll1I1l1I1lllll(var26, var27 - 1)] + var13[var0.IIIlI11l111Il1ll1I1l1I1lllll(var26, var27 - 1)];
            float var32 = var12[var0.IIIlI11l111Il1ll1I1l1I1lllll(var26, var27 + 1)] + var13[var0.IIIlI11l111Il1ll1I1l1I1lllll(var26, var27 + 1)];
            float var33 = var12[var28] + var13[var28];
            float var34 = var23[var28];
            float var35 = (var29 + var30 + var32 + var31) * 0.25F - var33;
            var34 *= Math.clamp(1.0F - var35 * 1.6F, 0.8F, 1.12F);
            float var36 = llII1lI1I1l(var14 + var26 - 401, var15 + var27 + 257);
            float var37 = IllI1l1l1(var1, var14 + var26, var15 + var27);
            if (var11) {
               var0.uh[var28] = lIIIlI1III1(IlllIlllllllIIlI1lI11I11lIll(var33, var34, var36), var37);
            } else {
               float var38 = var24[var28];
               float var39 = (var29 - var30) * 0.5F * 5.5F;
               float var40 = (var31 - var32) * 0.5F * 5.5F;
               float var41 = (float)Math.sqrt(var39 * var39 + 1.0F + var40 * var40);
               var39 /= var41;
               float var42 = 1.0F / var41;
               var40 /= var41;
               float var43 = II1Il11l111II11IIl(var1, var14 + var26, var15 + var27, var39, var42, var40, var17, var18, var19, var5, var7, var9);
               var0.uh[var28] = l1IIl11lI(
                  II1Il11l111II11IIl(var39, var42, var40, var33, var34, var4 * var38, var43, var36, var20, var21, var22, var2, var17, var18, var19, false),
                  var37,
                  var2.ajl
               );
            }
         }
      }
   }

   private static int l1IIl11lI(int var0, float var1, float var2) {
      float var3 = var1 * (1.0F - Math.clamp(var2, 0.0F, 1.0F) * 0.85F);
      if (var3 <= 0.002F) {
         return var0;
      }

      int var4 = Math.min(255, (var0 >> 16 & 0xFF) + Math.round(255.0F * var3 * 0.85F));
      int var5 = Math.min(255, (var0 >> 8 & 0xFF) + Math.round(255.0F * var3 * 0.6F));
      int var6 = Math.min(255, (var0 & 0xFF) + Math.round(255.0F * var3 * 0.36F));
      return var0 & 0xFF000000 | var4 << 16 | var5 << 8 | var6;
   }

   public static float CloudSocial(double var0, double var2) {
      lI11l1IIl1II11l11lI11.II1Il11l111II11IIl var4 = afL;
      II1IIll1IlI1llII1lIlI1I1 var5 = var4.agi;
      if (var4.agd && var4.afX != 0 && var4.afU.length != 0 && var5 != null) {
         int var6 = (int)Math.floor(var0);
         int var7 = (int)Math.floor(var2);
         int var8 = var4.CancellableEvent(var6, var7);
         int var9 = var4.CancellableEvent(var6 + 1, var7);
         int var10 = var4.CancellableEvent(var6, var7 + 1);
         int var11 = var4.CancellableEvent(var6 + 1, var7 + 1);
         if (var8 >= 0 && var9 >= 0 && var10 >= 0 && var11 >= 0) {
            int var12 = var6 - var5.l1I1I1I1l11();
            int var13 = var7 - var5.I1l1l1l1llI();
            double var14 = var5.lI1II1ll1IIlI1l1lIl1(var12, var13);
            if (var14 != Double.NEGATIVE_INFINITY && var5.lIllllII11IIIll11I(var12, var13)) {
               float var16 = lll1lI1I1l1l.II1Il11l111II11IIl(var6, var7, var14, System.currentTimeMillis());
               if (var16 <= 0.001F) {
                  return 0.0F;
               }

               float var17 = var5.I1IlII1l1l1lll(var12, var13) ? 0.55F : 1.0F;
               float var18 = II1Il11l111II11IIl(var4, var8, var14);
               float var19 = II1Il11l111II11IIl(var4, var9, var14);
               float var20 = II1Il11l111II11IIl(var4, var10, var14);
               float var21 = II1Il11l111II11IIl(var4, var11, var14);
               float var22 = (float)(var0 - var6);
               float var23 = (float)(var2 - var7);
               float var24 = var18 + (var19 - var18) * var22;
               float var25 = var20 + (var21 - var20) * var22;
               return 0.006F + (var24 + (var25 - var24) * var23) * var17 * var16;
            } else {
               return 0.0F;
            }
         } else {
            return 0.0F;
         }
      } else {
         return 0.0F;
      }
   }

   private static int II1Il11l111II11IIl(
      float var0,
      float var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      float var9,
      float var10,
      l1111IIIII1l var11,
      float var12,
      float var13,
      float var14,
      boolean var15
   ) {
      float var16 = (0.66F + 0.34F * Math.max(0.0F, var1)) * var4;
      float var17 = Math.max(0.0F, (var0 * var12 + var1 * var13 + var2 * var14 + 0.38F) / 1.38F);
      float var18 = 0.965F + 0.07F * var7;
      float var19 = Math.clamp(var17 * var4, 0.0F, 1.0F);
      float var20 = afB[0] + (1.0F - afB[0]) * var19;
      float var21 = afB[1] + (1.0F - afB[1]) * var19;
      float var22 = afB[2] + (1.0F - afB[2]) * var19;
      float var23;
      float var24;
      float var25;
      if (var15) {
         var23 = afJ[0] * var18 * var4;
         var24 = afJ[1] * var18 * var4;
         var25 = afJ[2] * var18 * var4;
      } else {
         var23 = afJ[0] * var18 * var20 * (var8 * var16 + var11.aiK[0] * var17 * 0.46F);
         var24 = afJ[1] * var18 * var21 * (var9 * var16 + var11.aiK[1] * var17 * 0.46F);
         var25 = afJ[2] * var18 * var22 * (var10 * var16 + var11.aiK[2] * var17 * 0.46F);
      }

      if (!var15) {
         float var26 = (float)Math.pow(Math.max(0.0F, var1 * 0.5F + var17 * 0.5F), 14.0) * 0.16F;
         var23 += var11.aiK[0] * var26;
         var24 += var11.aiK[1] * var26;
         var25 += var11.aiK[2] * var26;
      }

      float var30 = Math.clamp(var3 / 0.16F, 0.0F, 1.0F);
      var23 *= afK[0] + (1.0F - afK[0]) * var30;
      var24 *= afK[1] + (1.0F - afK[1]) * var30;
      var25 *= afK[2] + (1.0F - afK[2]) * var30;
      if (var6 > 0.0F && !var15) {
         var23 += var11.aiK[0] * var6;
         var24 += var11.aiK[1] * var6;
         var25 += var11.aiK[2] * var6;
      }

      return 0xFF000000 | channel(var23 * 255.0F) << 16 | channel(var24 * 255.0F) << 8 | channel(var25 * 255.0F);
   }

   private static float II1Il11l111II11IIl(
      II1IIll1IlI1llII1lIlI1I1 var0,
      int var1,
      int var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      double var9,
      double var11,
      double var13
   ) {
      float var15 = llII1lI1I1l(var1 + 977, var2 - 613);
      if (var15 > 0.1F) {
         return 0.0F;
      }

      double var16 = l1IIl11lI(var0, var1, var2);
      if (var16 == Double.NEGATIVE_INFINITY) {
         return 0.0F;
      }

      float var18 = (float)(var9 - var1);
      float var19 = (float)(var11 - var16);
      float var20 = (float)(var13 - var2);
      float var21 = (float)Math.sqrt(var18 * var18 + var19 * var19 + var20 * var20);
      if (var21 < 0.001F) {
         return 0.0F;
      }

      var18 /= var21;
      var19 /= var21;
      var20 /= var21;
      float var22 = var18 + var6;
      float var23 = var19 + var7;
      float var24 = var20 + var8;
      float var25 = (float)Math.sqrt(var22 * var22 + var23 * var23 + var24 * var24);
      if (var25 < 0.001F) {
         return 0.0F;
      }

      float var26 = (var3 * var22 + var4 * var23 + var5 * var24) / var25;
      if (var26 <= 0.0F) {
         return 0.0F;
      }

      float var27 = Math.clamp(var7 * 3.0F, 0.0F, 1.0F);
      return (float)Math.pow(var26, 90.0) * var27 * 0.95F;
   }

   private static long Il1Il1Id(l1111IIIII1l var0, float var1, boolean var2) {
      return 0L;
   }

   private static void II1Il11l111II11IIl(lI11l1IIl1II11l11lI11.II1Il11l111II11IIl var0, II1IIll1IlI1llII1lIlI1I1 var1, int var2, float var3, float var4) {
      int var5 = var0.afY;
      int var6 = var0.afX;
      long var7 = (long)Float.floatToIntBits(var3) << 32 ^ Float.floatToIntBits(var4) & 4294967295L;
      int var9 = var0.afZ - var0.agz;
      int var10 = var0.aga - var0.agA;
      boolean var11 = var0.agv == var1
         && var0.agw == var1.lI11lIlllIIlIIl1IlIll1II1()
         && var0.agx == var7
         && var0.agy == var5
         && var0.agl.length >= var2
         && var0.ago.length >= var2
         && Math.abs(var9) < var6
         && Math.abs(var10) < var6;
      if (!var11 || var9 != 0 || var10 != 0) {
         if (var0.agq.length < var2) {
            var0.agq = new float[var2];
            var0.agr = new float[var2];
            var0.ags = new float[var2];
            var0.agt = new float[var2];
            var0.agu = new float[var2];
         }

         int var12 = Math.round(var3 * 1.0F);
         int var13 = Math.round(var4 * 1.0F);
         int var14 = Math.round(var3 * 2.0F);
         int var15 = Math.round(var4 * 2.0F);

         for (int var16 = -var5; var16 <= var5; var16++) {
            for (int var17 = -var5; var17 <= var5; var17++) {
               int var18 = var0.IIIlI11l111Il1ll1I1l1I1lllll(var16, var17);
               int var19 = var16 + var9;
               int var20 = var17 + var10;
               if (var11 && var19 >= -var5 && var19 <= var5 && var20 >= -var5 && var20 <= var5) {
                  int var21 = var0.IIIlI11l111Il1ll1I1l1I1lllll(var19, var20);
                  var0.agq[var18] = var0.agl[var21];
                  var0.agr[var18] = var0.agm[var21];
                  var0.ags[var18] = var0.agn[var21];
                  var0.agt[var18] = var0.ago[var21];
                  var0.agu[var18] = var0.agp[var21];
               } else {
                  II1Il11l111II11IIl(var0, var1, var0.afZ + var16, var0.aga + var17, var3, var4, var12, var13, var14, var15, var18);
               }
            }
         }

         float[] var22 = var0.agl;
         var0.agl = var0.agq;
         var0.agq = var22;
         var22 = var0.agm;
         var0.agm = var0.agr;
         var0.agr = var22;
         var22 = var0.agn;
         var0.agn = var0.ags;
         var0.ags = var22;
         var22 = var0.ago;
         var0.ago = var0.agt;
         var0.agt = var22;
         var22 = var0.agp;
         var0.agp = var0.agu;
         var0.agu = var22;
         var0.agv = var1;
         var0.agw = var1.lI11lIlllIIlIIl1IlIll1II1();
         var0.agx = var7;
         var0.agy = var5;
         var0.agz = var0.afZ;
         var0.agA = var0.aga;
      }
   }

   private static float IllI1l1l1(II1IIll1IlI1llII1lIlI1I1 var0, int var1, int var2) {
      int var3 = 0;

      for (int var4 = -1; var4 <= 0; var4++) {
         for (int var5 = -1; var5 <= 0; var5++) {
            var3 = Math.max(var3, var0.lIllll1l1II1Il1Il(var1 + var4 - var0.l1I1I1I1l11(), var2 + var5 - var0.I1l1l1l1llI()));
         }
      }

      float var6 = var3 / 15.0F;
      return var6 * var6;
   }

   private static void II1Il11l111II11IIl(
      JumpCircleRenderer var0,
      boolean var1,
      II1IIll1IlI1llII1lIlI1I1 var2,
      int var3,
      int var4,
      double var5,
      double var7,
      int var9,
      int var10,
      int var11,
      int var12,
      float var13,
      float var14,
      float var15,
      long var16
   ) {
      if (!(var13 + var14 <= 0.008F)) {
         int var18 = var3 + var9 - var2.l1I1I1I1l11();
         int var19 = var4 + var10 - var2.I1l1l1l1llI();
         double var20 = var2.lI1II1ll1IIlI1l1lIl1(var18, var19);
         boolean var22 = var20 == Double.NEGATIVE_INFINITY
            || !var2.lIllllII11IIIll11I(var18, var19)
            || var20 < var5 - 0.05
            || II1Il11l111II11IIl(var2, var3 + var9, var4 + var10, var5, var15, var16);
         if (var22) {
            double var23;
            double var25;
            double var27;
            double var29;
            if (var10 == -1) {
               var23 = var3;
               var25 = var4;
               var27 = var3 + 1;
               var29 = var4;
            } else if (var9 == 1) {
               var23 = var3 + 1;
               var25 = var4;
               var27 = var3 + 1;
               var29 = var4 + 1;
            } else if (var10 == 1) {
               var23 = var3 + 1;
               var25 = var4 + 1;
               var27 = var3;
               var29 = var4 + 1;
            } else {
               var23 = var3;
               var25 = var4 + 1;
               var27 = var3;
               var29 = var4;
            }

            float var31 = var1 ? 0.74F : 0.8F;
            int var32 = I1l11111lII11I1ll11lIlII(IIl1IlII1III1IIl1IIl(var11, var31));
            int var33 = I1l11111lII11I1ll11lIlII(IIl1IlII1III1IIl1IIl(var12, var31));
            double var34 = var7 - 0.01;
            double var36 = var9 * 0.004;
            double var38 = var10 * 0.004;
            II1Il11l111II11IIl(
               var0,
               var1,
               var23 + var36,
               var7 + var13,
               var25 + var38,
               var27 + var36,
               var7 + var14,
               var29 + var38,
               var27 + var36,
               var34,
               var29 + var38,
               var23 + var36,
               var34,
               var25 + var38,
               var32,
               var33,
               var33,
               var32
            );
         }
      }
   }

   private static int lIIIlI1III1(int var0, float var1) {
      int var2 = 255 - Math.clamp(Math.round(var1 * 127.0F), 0, 127);
      return var0 & 16777215 | var2 << 24;
   }

   private static void Il1I1llI1I11I11lIIIIII() {
      afL.afR = 0L;
      afL.afS = Double.NaN;
      IlI1IlI1lIIlll1.l11111II11III11IlIlIlIllIll1();
   }

   private static boolean II1Il11l111II11IIl(
      lI11l1IIl1II11l11lI11.II1Il11l111II11IIl var0,
      II1IIll1IlI1llII1lIlI1I1 var1,
      l1111IIIII1l var2,
      int var3,
      int var4,
      int var5,
      float var6,
      double var7,
      double var9,
      double var11,
      long var13,
      boolean var15
   ) {
      long var16 = II1Il11l111II11IIl(var2, var6, var15) * 31L + (var15 ? 1 : 0);
      boolean var18 = var0.agd
         && var0.age == var5
         && var0.afZ == var3
         && var0.aga == var4
         && var0.agf == var1.l1I1I1I1l11()
         && var0.agg == var1.I1l1l1l1llI()
         && var0.agh == var16
         && var0.agi == var1
         && var0.agj == var1.lI11lIlllIIlIIl1IlIll1II1()
         && (var15 || var13 - var0.agk < 400L);
      if (var18) {
         return false;
      }

      long var19 = 0L;
      if (var0 == afL) {
         WProf.III1II11I111(0);
         var19 = WProf.lll1ll11III1();
      }

      II1Il11l111II11IIl(var0, var1, var2, var3, var4, var5, var6);
      II1Il11l111II11IIl(var0, var1, var2, var5, var6, var7, var9, var11, var15);
      int var21 = var0.afX * var0.afX;
      System.arraycopy(var0.afT, 0, var0.afU, 0, var21);
      System.arraycopy(var0.afV, 0, var0.afW, 0, var21);
      var0.agb = II1Il11l111II11IIl(var0, var21);
      var0.agd = true;
      var0.age = var5;
      var0.agf = var1.l1I1I1I1l11();
      var0.agg = var1.I1l1l1l1llI();
      var0.agh = var16;
      var0.agi = var1;
      var0.agj = var1.lI11lIlllIIlIIl1IlIll1II1();
      var0.agk = var13;
      WProf.Animation(21, var19);
      return true;
   }

   private static float IlllIlllllllIIlI1lI11I11lIll(float[] var0) {
      float var1 = (float)Math.sqrt(var0[0] * var0[0] + var0[1] * var0[1] + var0[2] * var0[2]);
      return var1 < 1.0E-5F ? 1.0F : var1;
   }

   public String channel() {
      return null;
   }

   private static void II1Il11l111II11IIl(
      JumpCircleRenderer var0,
      boolean var1,
      double var2,
      double var4,
      double var6,
      double var8,
      double var10,
      double var12,
      double var14,
      double var16,
      double var18,
      double var20,
      double var22,
      double var24,
      int var26,
      int var27,
      int var28,
      int var29
   ) {
      if (var1) {
         IlI1IlI1lIIlll1.l1I1IlllIlI(var2, var4, var6, var8, var10, var12, var14, var16, var18, var20, var22, var24, var26, var27, var28, var29);
      } else {
         var0.II1Il11l111II11IIl(var2, var4, var6, var8, var10, var12, var14, var16, var18, var20, var22, var24, var26, var27, var28, var29);
      }
   }

   private static float II1Il11l111II11IIl(II1IIll1IlI1llII1lIlI1I1 var0, int var1, int var2, double var3, int var5, int var6, int var7, int var8) {
      float var9 = 0.0F;

      for (int var10 = 1; var10 <= 2; var10++) {
         int var11 = var10 == 1 ? var5 : var7;
         int var12 = var10 == 1 ? var6 : var8;
         if (var11 != 0 || var12 != 0) {
            double var13 = II1Il11l111II11IIl(var0, var1, var2, var11, var12);
            if (var13 != Double.NEGATIVE_INFINITY) {
               float var15 = (float)(var13 - var3);
               if (!(var15 < 0.5F)) {
                  var9 = Math.max(var9, Math.min(1.0F, var15 / 2.0F) / var10);
               }
            }
         }
      }

      return var9;
   }

   public static float IIIlIll11Il() {
      if (__avt == 23070) {
         return 48.0F;
      } else {
         throw new IllegalStateException();
      }
   }

   private static double lIIl11l111lIIl1ll(II1IIll1IlI1llII1lIlI1I1 var0, int var1, int var2) {
      double var3 = Double.POSITIVE_INFINITY;

      for (int var5 = -1; var5 <= 0; var5++) {
         for (int var6 = -1; var6 <= 0; var6++) {
            int var7 = var1 + var5 - var0.l1I1I1I1l11();
            int var8 = var2 + var6 - var0.I1l1l1l1llI();
            double var9 = var0.lI1II1ll1IIlI1l1lIl1(var7, var8);
            if (var9 != Double.NEGATIVE_INFINITY && var0.lIllllII11IIIll11I(var7, var8)) {
               var3 = Math.min(var3, var9);
            }
         }
      }

      return var3 == Double.POSITIVE_INFINITY ? Double.NEGATIVE_INFINITY : var3;
   }

   public static final class II1Il11l111II11IIl {
      private long afR;
      private double afS = Double.NaN;
      private float[] afT = new float[0];
      private float[] afU = new float[0];
      private float[] afV = new float[0];
      private float[] afW = new float[0];
      private int[] uh = new int[0];
      private int afX;
      private int afY;
      private int afZ;
      private int aga;
      private long agb;
      private long agc;
      private boolean agd;
      private int age = -1;
      private int agf = Integer.MIN_VALUE;
      private int agg = Integer.MIN_VALUE;
      private long agh;
      private II1IIll1IlI1llII1lIlI1I1 agi;
      private long agj = Long.MIN_VALUE;
      private long agk;
      private float[] agl = new float[0];
      private float[] agm = new float[0];
      private float[] agn = new float[0];
      private float[] ago = new float[0];
      private float[] agp = new float[0];
      private float[] agq = new float[0];
      private float[] agr = new float[0];
      private float[] ags = new float[0];
      private float[] agt = new float[0];
      private float[] agu = new float[0];
      private II1IIll1IlI1llII1lIlI1I1 agv;
      private long agw = Long.MIN_VALUE;
      private long agx;
      private int agy = -1;
      private int agz;
      private int agA;
      private float[] agB = new float[0];
      private float[] agC = new float[0];
      private int agD = -1;
      private int agE;
      private int agF = -1;
      private int[] agG = new int[0];
      private int[] agH = new int[0];
      private float[] agI = new float[0];
      private int agJ;
      private int agK;
      private static final int __avt = 23070;

      private int CancellableEvent(int var1, int var2) {
         if (__avt == 23070) {
            int var3 = var1 - this.afZ;
            int var4 = var2 - this.aga;
            return var3 >= -this.afY && var3 <= this.afY && var4 >= -this.afY && var4 <= this.afY ? this.IIIlI11l111Il1ll1I1l1I1lllll(var3, var4) : -1;
         } else {
            throw new IllegalStateException();
         }
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      private int IIIlI11l111Il1ll1I1l1I1lllll(int var1, int var2) {
         if (__avt == 23070) {
            return (var1 + this.afY) * this.afX + var2 + this.afY;
         } else {
            throw new IllegalStateException();
         }
      }

      private void I1lIIII1III1lIlIl1l(int var1, float var2, float var3) {
         int var4 = Float.floatToRawIntBits(var2);
         int var5 = Float.floatToRawIntBits(var3);
         if (this.agF + 1 < var1) {
            int var6 = 1;

            while (1 << var6 < var1) {
               var6++;
            }

            this.agE = var6;
            this.agF = (1 << var6) - 1;
            int var7 = 1 << var6 * 2;
            this.agG = new int[var7];
            this.agH = new int[var7];
            this.agI = new float[var7];
            Arrays.fill(this.agG, Integer.MIN_VALUE);
         } else if (var4 != this.agJ || var5 != this.agK) {
            Arrays.fill(this.agG, Integer.MIN_VALUE);
         }

         this.agJ = var4;
         this.agK = var5;
      }

      private int l1lll1lllI1I11(int var1, int var2) {
         return (var1 & this.agF) << this.agE | var2 & this.agF;
      }
   }
}
