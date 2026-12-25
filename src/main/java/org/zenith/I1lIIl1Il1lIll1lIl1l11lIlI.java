package org.zenith;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public final class I1lIIl1Il1lIll1lIl1l11lIlI {
   public static final double Illl1l1III11l1lI1Il11 = 0.05;
   public static final double IllI1lllllll1I1 = 0.4608;
   public static final double IlIlIl1ll1l = 0.2592;
   public static final double II1lII1lI11I = 0.257;
   private static final int I1ll1lII11 = 2;
   private static final double l1II1IllllIl1lI1lII = 0.2;
   private static final double I1I1I11lllIl1l = 0.02;
   private final I1lIII1I1l1I llll1lIl1I1lI1ll;
   private final Random l1IIl111lll;
   private final I1lIIl1Il1lIll1lIl1l11lIlI.IllI1l1l1 lIIII11II;
   private static final int __avt = 23070;

   private double[] lIIIlI1III1(double var1, double var3) {
      double var5 = Math.hypot(var1, var3);
      if (var5 <= 0.0) {
         var5 = Double.MIN_NORMAL;
      }

      double var7 = 2.0 * Math.toDegrees(Math.atan(var5 / 1.26));
      double var9 = Math.log(1.0 + var7 / 0.3);
      double var11 = Math.exp(var9 + 0.15 * this.l1IIl111lll.nextGaussian());
      double var13 = Math.max((var11 - 1.0) * 0.3, 0.0);
      double var15 = 1.26 * Math.tan(Math.toRadians(var13) / 2.0);
      return new double[]{var15 * var1 / var5, var15 * var3 / var5};
   }

   private static double[] lIIl11l111lIIl1ll(double[] var0, double[] var1) {
      double[] var2 = new double[var0.length];

      for (int var3 = 0; var3 < var2.length; var3++) {
         var2[var3] = var0[var3] * var1[var3];
      }

      return var2;
   }

   private static double sum(double[] var0) {
      double var1 = 0.0;

      for (double var6 : var0) {
         var1 += var6;
      }

      return var1;
   }

   private I1lIIl1Il1lIll1lIl1l11lIlI(I1lIII1I1l1I var1, long var2, I1lIIl1Il1lIll1lIl1l11lIlI.IllI1l1l1 var4) {
      this.llll1lIl1I1lI1ll = var1;
      this.l1IIl111lll = new Random(var2);
      this.lIIII11II = var4;
   }

   private static I1lIIl1Il1lIll1lIl1l11lIlI.l1IIl11lI lIIIlI1III1(I1lIIl1Il1lIll1lIl1l11lIlI.l1I1IlllIlI var0, int var1, double[][] var2, double[][] var3) {
      return null;
   }

   private static double[] MojangApi(double[] var0, double[] var1) {
      return new double[]{var0[0] - var1[0], var0[1] - var1[1]};
   }

   private static void II1Il11l111II11IIl(double[][] var0, double var1) {
      for (int var3 = 0; var3 < var0[0].length; var3++) {
         if (var0[0][var3] <= 0.0) {
            var0[0][var3] = Double.MIN_NORMAL;
            var0[1][var3] = 0.0;
         } else if (var0[0][var3] >= var1) {
            var0[0][var3] = var1;
            var0[1][var3] = 0.0;
         }
      }
   }

   private static double[] II1Il11l111II11IIl(double[][] var0, double[] var1) {
      return new double[]{var0[0][0] * var1[0] + var0[0][1] * var1[1], var0[1][0] * var1[0] + var0[1][1] * var1[1]};
   }

   public static I1lIIl1Il1lIll1lIl1l11lIlI II1Il11l111II11IIl(I1lIII1I1l1I var0, long var1) {
      if (__avt == 23070) {
         return var0 == null ? null : l1I1IlllIlI(var0, var1);
      } else {
         throw new IllegalStateException();
      }
   }

   public I1lIIl1Il1lIll1lIl1l11lIlI.l1IIl11lI II1Il11l111II11IIl(I1lIIl1Il1lIll1lIl1l11lIlI.l1I1IlllIlI var1) {
      float[] var2 = new float[]{
         (float)var1.II11I1l1IlIIlllI1lllll1ll,
         (float)var1.lIllII11ll111I1lII1III11IIIlIl,
         (float)var1.IIIIIIlI1lI,
         (float)var1.llIll1I1l1lllI1llI1Il1Ill1111,
         (float)var1.lll11ll1IlI11lllIII1II,
         (float)var1.I1l1ll1II11llIlI1ll1lIl,
         (float)var1.lI1lIIll11IlI11lI1I,
         (float)var1.l1lIlI1Il1lII1IlI,
         (float)var1.I1l1IIllI111IIllI1llIIll1,
         (float)var1.l1lI1I1lll1lI1l1I1III1l11111,
         (float)var1.IIlIIllI111I11IIII11lIl
      };
      int var3 = this.llll1lIl1I1lI1ll.SkullItemFilter(var2);
      boolean var4 = var3 / 25 != 0;
      int var5 = 2 + var3 % 25 * 2;
      int var6 = var4 ? var5 : 2;
      I1lIIl1Il1lIll1lIl1l11lIlI.II1Il11l111II11IIl var7 = II1Il11l111II11IIl(
         2, var1.IIIIIIIIIl1IIlIIllllI1l1II11I, -var1.llIIII11I1, 0.4608, var1.I1l1IIllI111IIllI1llIIll1
      );
      I1lIIl1Il1lIll1lIl1l11lIlI.II1Il11l111II11IIl var8 = II1Il11l111II11IIl(
         2, var1.l1IlII1lI11II1IIIIllI1I1l111, -var1.l1111111lIIIIII1llIlIll, 0.2592, var1.I1l1IIllI111IIllI1llIIll1
      );
      var7.l1llI11llIIlIlll1IlIl1 *= -1.0;
      var8.l1llI11llIIlIlll1IlIl1 *= -1.0;
      double[] var9 = this.lIIIlI1III1(var7.l1llI11llIIlIlll1IlIl1, var8.l1llI11llIIlIlll1IlIl1);
      var7.l1llI11llIIlIlll1IlIl1 = var9[0];
      var8.l1llI11llIIlIlll1IlIl1 = var9[1];
      var7 = II1Il11l111II11IIl(2, var7.IIllIll111l1l1, var7.l1llI11llIIlIlll1IlIl1, 0.4608, var1.I1l1IIllI111IIllI1llIIll1);
      var8 = II1Il11l111II11IIl(2, var8.IIllIll111l1l1, var8.l1llI11llIIlIlll1IlIl1, 0.2592, var1.I1l1IIllI111IIllI1llIIll1);
      double var10 = var7.IIllIll111l1l1;
      double var12 = var8.IIllIll111l1l1;
      double var14 = var7.l1llI11llIIlIlll1IlIl1;
      double var16 = var8.l1llI11llIIlIlll1IlIl1;
      I1lIIl1Il1lIll1lIl1l11lIlI.II1Il11l111II11IIl var18 = II1Il11l111II11IIl(
         var5, var7.IIllIll111l1l1, var7.l1llI11llIIlIlll1IlIl1, 0.4608, var1.I1l1IIllI111IIllI1llIIll1
      );
      I1lIIl1Il1lIll1lIl1l11lIlI.II1Il11l111II11IIl var19 = II1Il11l111II11IIl(
         var5, var8.IIllIll111l1l1, var8.l1llI11llIIlIlll1IlIl1, 0.2592, var1.I1l1IIllI111IIllI1llIIll1
      );
      double[][] var20 = II1Il11l111II11IIl(var1.II11I1l1IlIIlllI1lllll1ll, var1.IIIIIIlI1lI, var18.IIllIll111l1l1, var18.l1llI11llIIlIlll1IlIl1, var5, var6);
      double[][] var21 = II1Il11l111II11IIl(
         var1.lIllII11ll111I1lII1III11IIIlIl, var1.llIll1I1l1lllI1llI1Il1Ill1111, var19.IIllIll111l1l1, var19.l1llI11llIIlIlll1IlIl1, var5, var6
      );
      II1Il11l111II11IIl(var20, 0.4608);
      II1Il11l111II11IIl(var21, 0.2592);
      double[] var22 = (double[])var20[1].clone();
      double[] var23 = (double[])var21[1].clone();
      double[] var24 = new double[var6 + 1];

      for (int var25 = 0; var25 <= var6; var25++) {
         var24[var25] = this.lIIII11II.CloudPresence(Math.hypot(var22[var25], var23[var25]));
         if (var24[var25] == 0.0) {
            var24[var25] = Double.MIN_NORMAL;
         }
      }

      double var47 = 0.0;

      for (int var27 = 0; var27 < var6; var27++) {
         double var28 = (var22[var27 + 1] / var24[var27 + 1] - var22[var27] / var24[var27]) / 0.05;
         double var30 = (var23[var27 + 1] / var24[var27 + 1] - var23[var27] / var24[var27]) / 0.05;
         var47 += Math.hypot(var28, var30);
      }

      double[] var48 = I1lIIII1III1lIlIl1l(var22, var24);
      double[] var49 = I1lIIII1III1lIlIl1l(var23, var24);
      I1lIIl1Il1lIll1lIl1l11lIlI.l1lll11l1l var29 = this.lIIII11II.II1Il11l111II11IIl(var48, var49, var1.l1I1IIl1IlIl, var1.Il11lIIl11Ill, var24);
      double var50 = var29.ll111l1III1 - var1.l1I1IIl1IlIl;
      double var32 = var29.I1llI1I1lI1I111l11lI1l - var1.Il11lIIl11Ill;
      I1lIIl1Il1lIll1lIl1l11lIlI.lIIl11l111lIIl1ll var34 = this.II1Il11l111II11IIl(var48, var49, var6, 0.0, 0.0, 0.2, 0.02);
      I1lIIl1Il1lIll1lIl1l11lIlI.l1lll11l1l var35 = this.lIIII11II
         .II1Il11l111II11IIl(
            (double[])var34.IlllIlII1l1III1lIIlII1I1l.clone(), (double[])var34.lIIllII111II.clone(), var1.l1I1IIl1IlIl, var1.Il11lIIl11Ill, var24
         );
      double[] var36 = l11IllI1I11(lIIl11l111lIIl1ll(var34.IlllIlII1l1III1lIIlII1I1l, var24));
      double[] var37 = l11IllI1I11(lIIl11l111lIIl1ll(var34.lIIllII111II, var24));
      double var38 = (sum(var35.IllII1IllIllIlIlI1) - sum(var36)) / (var6 * 0.05);
      double var40 = (sum(var35.l1I1lIlIlIl1lI) - sum(var37)) / (var6 * 0.05);
      I1lIIl1Il1lIll1lIl1l11lIlI.lIIl11l111lIIl1ll var42 = this.II1Il11l111II11IIl(
         lIIl11l111lIIl1ll(var34.IlllIlII1l1III1lIIlII1I1l, var24), lIIl11l111lIIl1ll(var34.lIIllII111II, var24), var6, var38, var40, 0.0, 0.0
      );
      II1Il11l111II11IIl(var42.l1llIl1I11ll11l, var42.IlllIlII1l1III1lIIlII1I1l, var1.lI1IIl11l11l11, 0.4608);
      II1Il11l111II11IIl(var42.I1I11I1lIIIlII1II1III1l1I1Il11, var42.lIIllII111II, var1.lIIll1III1Il11IIIIlIl, 0.2592);
      I1lIIl1Il1lIll1lIl1l11lIlI.II1Il11l111II11IIl var43 = II1Il11l111II11IIl(var6, var10, var14, 0.4608, var1.I1l1IIllI111IIllI1llIIll1);
      I1lIIl1Il1lIll1lIl1l11lIlI.II1Il11l111II11IIl var44 = II1Il11l111II11IIl(var6, var12, var16, 0.2592, var1.I1l1IIllI111IIllI1llIIll1);
      return new I1lIIl1Il1lIll1lIl1l11lIlI.l1IIl11lI(
         var3,
         var6,
         var42.l1llIl1I11ll11l,
         var42.I1I11I1lIIIlII1II1III1l1I1Il11,
         var1.lI1IIl11l11l11 + var20[0][var6] - var20[0][0],
         var1.lIIll1III1Il11IIIIlIl + var21[0][var6] - var21[0][0],
         var20[1][var6],
         var21[1][var6],
         var43.IIllIll111l1l1,
         var44.IIllIll111l1l1,
         var43.l1llI11llIIlIlll1IlIl1,
         var44.l1llI11llIIlIlll1IlIl1,
         var35.ll111l1III1,
         var35.I1llI1I1lI1I111l11lI1l,
         var1.l1I1IIl1IlIl + var50,
         var1.Il11lIIl11Ill + var32,
         var47
      );
   }

   private static double[] I1lIIII1III1lIlIl1l(double[] var0, double[] var1) {
      double[] var2 = new double[var0.length];

      for (int var3 = 0; var3 < var2.length; var3++) {
         var2[var3] = var0[var3] / var1[var3];
      }

      return var2;
   }

   public I1lIIl1Il1lIll1lIl1l11lIlI.l1IIl11lI II1Il11l111II11IIl(
      I1lIIl1Il1lIll1lIl1l11lIlI.l1I1IlllIlI var1, int var2, double var3, double var5, double var7, double var9
   ) {
      if (var2 >= 2 && var2 <= 50) {
         double[][] var11 = II1Il11l111II11IIl(var1.II11I1l1IlIIlllI1lllll1ll, var1.IIIIIIlI1lI, var3, var7, var2, var2);
         double[][] var12 = II1Il11l111II11IIl(var1.lIllII11ll111I1lII1III11IIIlIl, var1.llIll1I1l1lllI1llI1Il1Ill1111, var5, var9, var2, var2);
         return this.II1Il11l111II11IIl(var1, var2, var11, var12);
      } else {
         throw new IllegalArgumentException("BUMP horizon must be in [2, 50]");
      }
   }

   private static double[][] l1lll11l1l(double[][] var0) {
      double var1 = var0[0][0] * var0[1][1] - var0[0][1] * var0[1][0];
      if (Math.abs(var1) < 1.0E-18) {
         throw new IllegalStateException("singular BUMP grammian");
      } else {
         return new double[][]{{var0[1][1] / var1, -var0[0][1] / var1}, {-var0[1][0] / var1, var0[0][0] / var1}};
      }
   }

   private static double[][] II1Il11l111II11IIl(int var0, int var1, double[][] var2, double[] var3) {
      double[][] var4 = new double[2][2];
      double[][] var5 = new double[][]{{var3[0] * var3[0], var3[0] * var3[1]}, {var3[1] * var3[0], var3[1] * var3[1]}};
      double[][] var6 = lIIl11l111lIIl1ll(var2);

      for (int var7 = 0; var7 < var0; var7++) {
         var4 = II1Il11l111II11IIl(var4, l1I1IlllIlI(l1I1IlllIlI(II1Il11l111II11IIl(var2, var7), var5), II1Il11l111II11IIl(var6, var1 - var0 + var7)));
      }

      return var4;
   }

   private I1lIIl1Il1lIll1lIl1l11lIlI.l1IIl11lI II1Il11l111II11IIl(I1lIIl1Il1lIll1lIl1l11lIlI.l1I1IlllIlI var1, int var2, double[][] var3, double[][] var4) {
      double[] var5 = (double[])var3[1].clone();
      double[] var6 = (double[])var4[1].clone();
      double[] var7 = new double[var2 + 1];

      for (int var8 = 0; var8 <= var2; var8++) {
         var7[var8] = this.lIIII11II.CloudPresence(Math.hypot(var5[var8], var6[var8]));
         if (var7[var8] == 0.0) {
            var7[var8] = Double.MIN_NORMAL;
         }
      }

      double var26 = 0.0;

      for (int var10 = 0; var10 < var2; var10++) {
         double var11 = (var5[var10 + 1] / var7[var10 + 1] - var5[var10] / var7[var10]) / 0.05;
         double var13 = (var6[var10 + 1] / var7[var10 + 1] - var6[var10] / var7[var10]) / 0.05;
         var26 += Math.hypot(var11, var13);
      }

      double[] var27 = I1lIIII1III1lIlIl1l(var5, var7);
      double[] var28 = I1lIIII1III1lIlIl1l(var6, var7);
      I1lIIl1Il1lIll1lIl1l11lIlI.l1lll11l1l var12 = this.lIIII11II.II1Il11l111II11IIl(var27, var28, var1.l1I1IIl1IlIl, var1.Il11lIIl11Ill, var7);
      double var29 = var12.ll111l1III1 - var1.l1I1IIl1IlIl;
      double var15 = var12.I1llI1I1lI1I111l11lI1l - var1.Il11lIIl11Ill;
      I1lIIl1Il1lIll1lIl1l11lIlI.lIIl11l111lIIl1ll var17 = this.II1Il11l111II11IIl(var27, var28, var2, 0.0, 0.0, 0.2, 0.02);
      I1lIIl1Il1lIll1lIl1l11lIlI.l1lll11l1l var18 = this.lIIII11II
         .II1Il11l111II11IIl(
            (double[])var17.IlllIlII1l1III1lIIlII1I1l.clone(), (double[])var17.lIIllII111II.clone(), var1.l1I1IIl1IlIl, var1.Il11lIIl11Ill, var7
         );
      double[] var19 = l11IllI1I11(lIIl11l111lIIl1ll(var17.IlllIlII1l1III1lIIlII1I1l, var7));
      double[] var20 = l11IllI1I11(lIIl11l111lIIl1ll(var17.lIIllII111II, var7));
      double var21 = (sum(var18.IllII1IllIllIlIlI1) - sum(var19)) / (var2 * 0.05);
      double var23 = (sum(var18.l1I1lIlIlIl1lI) - sum(var20)) / (var2 * 0.05);
      I1lIIl1Il1lIll1lIl1l11lIlI.lIIl11l111lIIl1ll var25 = this.II1Il11l111II11IIl(
         lIIl11l111lIIl1ll(var17.IlllIlII1l1III1lIIlII1I1l, var7), lIIl11l111lIIl1ll(var17.lIIllII111II, var7), var2, var21, var23, 0.0, 0.0
      );
      return new I1lIIl1Il1lIll1lIl1l11lIlI.l1IIl11lI(
         -1,
         var2,
         var25.l1llIl1I11ll11l,
         var25.I1I11I1lIIIlII1II1III1l1I1Il11,
         var1.lI1IIl11l11l11 + var3[0][var2] - var3[0][0],
         var1.lIIll1III1Il11IIIIlIl + var4[0][var2] - var4[0][0],
         var3[1][var2],
         var4[1][var2],
         var1.lll11ll1IlI11lllIII1II,
         var1.I1l1ll1II11llIlI1ll1lIl,
         var1.lI1lIIll11IlI11lI1I,
         var1.l1lIlI1Il1lII1IlI,
         var18.ll111l1III1,
         var18.I1llI1I1lI1I111l11lI1l,
         var1.l1I1IIl1IlIl + var29,
         var1.Il11lIIl11Ill + var15,
         var26
      );
   }

   private static double[][] II1Il11l111II11IIl(double var0, double var2, double var4, double var6, int var8, int var9) {
      double[][] var10 = new double[][]{{1.0, 0.05}, {0.0, 1.0}};
      double[] var11 = new double[]{0.0012500000000000002, 0.05};
      double[][] var12 = II1Il11l111II11IIl(var10, var8);
      double[][] var13 = l1lll11l1l(II1Il11l111II11IIl(var8, var8, var10, var11));
      double[] var14 = new double[]{var0, var2};
      double[] var15 = MojangApi(new double[]{var4, var6}, II1Il11l111II11IIl(var12, var14));
      double[] var16 = II1Il11l111II11IIl(var13, var15);
      double[][] var17 = new double[2][var9 + 1];

      for (int var18 = 0; var18 <= var9; var18++) {
         double[] var19 = II1Il11l111II11IIl(II1Il11l111II11IIl(var10, var18), var14);
         double[] var20 = II1Il11l111II11IIl(II1Il11l111II11IIl(var18, var8, var10, var11), var16);
         var17[0][var18] = var19[0] + var20[0];
         var17[1][var18] = var19[1] + var20[1];
      }

      return var17;
   }

   private static double[][] lIIl11l111lIIl1ll(double[][] var0) {
      return new double[][]{{var0[0][0], var0[1][0]}, {var0[0][1], var0[1][1]}};
   }

   private static double[][] II1Il11l111II11IIl(double[][] var0, double[][] var1) {
      return new double[][]{{var0[0][0] + var1[0][0], var0[0][1] + var1[0][1]}, {var0[1][0] + var1[1][0], var0[1][1] + var1[1][1]}};
   }

   private static double[][] II1Il11l111II11IIl(double[][] var0, int var1) {
      double[][] var2 = new double[][]{{1.0, 0.0}, {0.0, 1.0}};
      double[][] var3 = var0;

      for (int var4 = var1; var4 > 0; var4 >>= 1) {
         if ((var4 & 1) != 0) {
            var2 = l1I1IlllIlI(var2, var3);
         }

         var3 = l1I1IlllIlI(var3, var3);
      }

      return var2;
   }

   private I1lIIl1Il1lIll1lIl1l11lIlI.lIIl11l111lIIl1ll II1Il11l111II11IIl(
      double[] var1, double[] var2, int var3, double var4, double var6, double var8, double var10
   ) {
      double[] var12 = (double[])var1.clone();
      double[] var13 = (double[])var2.clone();

      for (int var14 = 1; var14 <= var3; var14++) {
         double var15 = var12[var14];
         double var17 = var13[var14];
         double var19 = Math.hypot(var15, var17);
         double var21 = var19 == 0.0 ? 0.0 : var15 / var19;
         double var23 = var19 == 0.0 ? 0.0 : var17 / var19;
         double var25 = -var23;
         double var27 = var21;
         double var29 = var8 * var19 * this.l1IIl111lll.nextGaussian();
         double var31 = var10 * var19 * this.l1IIl111lll.nextGaussian();
         var12[var14] = var15 + var29 * var21 + var31 * var25 + var4;
         var13[var14] = var17 + var29 * var23 + var31 * var27 + var6;
      }

      return new I1lIIl1Il1lIll1lIl1l11lIlI.lIIl11l111lIIl1ll(l11IllI1I11(var12), l11IllI1I11(var13), var12, var13);
   }

   private static double[] l11IllI1I11(double[] var0) {
      double[] var1 = new double[var0.length - 1];

      for (int var2 = 0; var2 < var1.length; var2++) {
         var1[var2] = (var0[var2 + 1] + var0[var2]) * 0.5 * 0.05;
      }

      return var1;
   }

   public static I1lIIl1Il1lIll1lIl1l11lIlI lIl11I1111lIll1lIll(long var0) {
      if (__avt == 23070) {
         return l1I1IlllIlI(null, var0);
      } else {
         throw new IllegalStateException();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private static void II1Il11l111II11IIl(double[] var0, double[] var1, double var2, double var4) {
      double var6 = 0.0;

      for (int var8 = 0; var8 < var0.length; var8++) {
         double var9 = var2 + var6 + var0[var8];
         if (var9 <= 0.0) {
            var0[var8] = -(var2 + var6);
            var1[var8 + 1] = 0.0;
         } else if (var9 >= var4) {
            var0[var8] = var4 - (var2 + var6);
            var1[var8 + 1] = 0.0;
         }

         var6 += var0[var8];
      }
   }

   private static I1lIIl1Il1lIll1lIl1l11lIlI.II1Il11l111II11IIl II1Il11l111II11IIl(int var0, double var1, double var3, double var5, double var7) {
      double var9 = var5 - var7;
      double var11 = var7;

      for (int var13 = 0; var13 < var0; var13++) {
         double var14 = var1 + 0.05 * var3;
         if (var14 >= var11 && var14 <= var9) {
            var1 = var14;
         } else if (var14 > var9) {
            var1 = 2.0 * var9 - var14;
            var3 *= -1.0;
         } else {
            var1 = 2.0 * var11 - var14;
            var3 *= -1.0;
         }
      }

      return new I1lIIl1Il1lIll1lIl1l11lIlI.II1Il11l111II11IIl(var1, var3);
   }

   private static double[][] l1I1IlllIlI(double[][] var0, double[][] var1) {
      return new double[][]{
         {var0[0][0] * var1[0][0] + var0[0][1] * var1[1][0], var0[0][0] * var1[0][1] + var0[0][1] * var1[1][1]},
         {var0[1][0] * var1[0][0] + var0[1][1] * var1[1][0], var0[1][0] * var1[0][1] + var0[1][1] * var1[1][1]}
      };
   }

   private static I1lIIl1Il1lIll1lIl1l11lIlI l1I1IlllIlI(I1lIII1I1l1I var0, long var1) {
      try {
         return new I1lIIl1Il1lIll1lIl1l11lIlI(var0, var1, I1lIIl1Il1lIll1lIl1l11lIlI.IllI1l1l1.I11llllI1I1lIl1Ill1ll1IIII1());
      } catch (Throwable var4) {
         System.err.println("[PointClick] failed to load mouse calibration: " + var4);
         return null;
      }
   }

   public static final class II1Il11l111II11IIl {
      double IIllIll111l1l1;
      double l1llI11llIIlIlll1IlIl1;
      private static final int __avt = 0;

      private static int __aetherealVaultGate() {
         return 0;
      }

      II1Il11l111II11IIl(double var1, double var3) {
         this.IIllIll111l1l1 = var1;
         this.l1llI11llIIlIlll1IlIl1 = var3;
      }
   }

   public static final class IllI1l1l1 {
      private static final String I1ll1IIl1I11lIlIll1I = "/assets/zenith/pointclick/mouse_gain.txt";
      private static final String l1II1lllII1I11Ill1I1 = "/assets/zenith/pointclick/rotation_map_rad.csv";
      private final double[] I11lllIlI;
      private final double[] IlI11lIlIII1I1II;
      private final double[][] I1l1IIIlllII;
      private static final int __avt = 23070;

      private static BufferedReader I1llI1lI1II1l1lI1IlIl(String var0) {
         InputStream var1 = I1lIIl1Il1lIll1lIl1l11lIlI.class.getResourceAsStream(var0);
         if (var1 == null) {
            throw new IllegalStateException("missing resource " + var0);
         } else {
            return new BufferedReader(new InputStreamReader(var1, StandardCharsets.UTF_8));
         }
      }

      private double[] II1Il11l111II11IIl(double var1, double var3, double var5, double var7, double var9) {
         double var11 = this.IIl1IlII1III1IIl1IIl(var5, var7);
         double var13 = this.IIl1IlII1III1IIl1IIl(var1, var3);
         double var15 = Math.hypot(var5 - var1, var7 - var3);
         double var17 = var11 - var13;
         if (var17 == 0.0) {
            var17 = Double.MIN_NORMAL;
         }

         double var19 = var9 * var15 * 2.0 * Math.sin(var17 / 2.0) / var17;
         double var21 = var15 == 0.0 ? Double.MIN_NORMAL : var15;
         double var23 = (var5 - var1) / var21;
         double var25 = (var7 - var3) / var21;
         double var27 = var17 / 2.0 + var13;
         return new double[]{(var23 * Math.cos(var27) - var25 * Math.sin(var27)) * var19, (var23 * Math.sin(var27) + var25 * Math.cos(var27)) * var19};
      }

      private static int IllI1l1l1(int var0, int var1, int var2) {
         return Math.max(var1, Math.min(var0, var2));
      }

      static I1lIIl1Il1lIll1lIl1l11lIlI.IllI1l1l1 I11llllI1I1lIl1Ill1ll1IIII1() throws Exception {
         if (__avt != 23070) {
            throw new IllegalStateException();
         }

         ArrayList var0 = new ArrayList();
         ArrayList var1 = new ArrayList();

         String var3;
         try (BufferedReader var2 = I1llI1lI1II1l1lI1IlIl("/assets/zenith/pointclick/mouse_gain.txt")) {
            while ((var3 = var2.readLine()) != null) {
               String[] var4 = var3.trim().split(":\\s*");
               if (var4.length == 2) {
                  double var5 = Double.parseDouble(var4[0]);
                  double var7 = Double.parseDouble(var4[1]);
                  double var9 = 0.0254 * (var5 / 400.0) * 125.0;
                  double var11 = 0.0254 * (var7 / 110.0) * 125.0;
                  var0.add(var11);
                  var1.add(var9 == 0.0 ? 0.0 : var11 / var9);
               }
            }
         }

         double[][] var17 = new double[31][31];

         try (BufferedReader var18 = I1llI1lI1II1l1lI1IlIl("/assets/zenith/pointclick/rotation_map_rad.csv")) {
            for (int var19 = 0; var19 < var17.length; var19++) {
               String var20 = var18.readLine();
               if (var20 == null) {
                  throw new IllegalStateException("rotation map has fewer than 31 rows");
               }

               String[] var6 = var20.split(",");
               if (var6.length != 31) {
                  throw new IllegalStateException("rotation map row has " + var6.length + " columns");
               }

               for (int var21 = 0; var21 < var6.length; var21++) {
                  var17[var19][var21] = Double.parseDouble(var6[var21]);
               }
            }
         }

         return new I1lIIl1Il1lIll1lIl1l11lIlI.IllI1l1l1(PotionItemFilter(var0), PotionItemFilter(var1), var17);
      }

      private static double II1Il11l111II11IIl(double[] var0, double[] var1, double var2) {
         int var4 = 1;

         while (var4 < var0.length && var0[var4] < var2) {
            var4++;
         }

         if (var4 >= var0.length) {
            var4 = var0.length - 1;
         }

         int var5 = Math.max(var4 - 1, 0);
         if (var0[var4] == var0[var5]) {
            return var1[var5];
         }

         double var6 = (var2 - var0[var5]) / (var0[var4] - var0[var5]);
         return var1[var5] + var6 * (var1[var4] - var1[var5]);
      }

      private IllI1l1l1(double[] var1, double[] var2, double[][] var3) {
         this.I11lllIlI = var1;
         this.IlI11lIlIII1I1II = var2;
         this.I1l1IIIlllII = var3;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      private double IIl1IlII1III1IIl1IIl(double var1, double var3) {
         double var5 = var1 / 0.257;
         double var7 = var3 / 0.257;
         double var9 = (var5 + 1.5) / 0.1;
         double var11 = (1.5 - var7) / 0.1;
         return II1Il11l111II11IIl(this.I1l1IIIlllII, var11, var9);
      }

      private static double[] PotionItemFilter(List<Double> var0) {
         double[] var1 = new double[var0.size()];

         for (int var2 = 0; var2 < var1.length; var2++) {
            var1[var2] = (Double)var0.get(var2);
         }

         return var1;
      }

      I1lIIl1Il1lIll1lIl1l11lIlI.l1lll11l1l II1Il11l111II11IIl(double[] var1, double[] var2, double var3, double var5, double[] var7) {
         double[] var8 = I1lIIl1Il1lIll1lIl1l11lIlI.l11IllI1I11(var1);
         double[] var9 = I1lIIl1Il1lIll1lIl1l11lIlI.l11IllI1I11(var2);
         double var10 = this.IIl1IlII1III1IIl1IIl(var3, var5);

         for (int var12 = 0; var12 < var8.length; var12++) {
            if (var8[var12] != 0.0 || var9[var12] != 0.0) {
               double var13 = var3;
               double var15 = var5;
               double var17 = Math.cos(-var10);
               double var19 = Math.sin(-var10);
               double var21 = var17 * var8[var12] - var19 * var9[var12];
               double var23 = var19 * var8[var12] + var17 * var9[var12];
               var3 += var21;
               var5 += var23;
               double[] var25 = this.II1Il11l111II11IIl(var13, var15, var3, var5, var7[var12]);
               var8[var12] = var25[0];
               var9[var12] = var25[1];
            }
         }

         return new I1lIIl1Il1lIll1lIl1l11lIlI.l1lll11l1l(var8, var9, var3, var5);
      }

      private static double II1Il11l111II11IIl(double[][] var0, double var1, double var3) {
         int var5 = (int)Math.floor(var1);
         int var6 = (int)Math.floor(var3);
         double var7 = var1 - var5;
         double var9 = var3 - var6;
         double[] var11 = new double[4];

         for (int var12 = -1; var12 <= 2; var12++) {
            int var13 = IllI1l1l1(var5 + var12, 0, var0.length - 1);
            var11[var12 + 1] = l1I1IlllIlI(
               var0[var13][IllI1l1l1(var6 - 1, 0, var0[var13].length - 1)],
               var0[var13][IllI1l1l1(var6, 0, var0[var13].length - 1)],
               var0[var13][IllI1l1l1(var6 + 1, 0, var0[var13].length - 1)],
               var0[var13][IllI1l1l1(var6 + 2, 0, var0[var13].length - 1)],
               var9
            );
         }

         return l1I1IlllIlI(var11[0], var11[1], var11[2], var11[3], var7);
      }

      double CloudPresence(double var1) {
         if (__avt == 23070) {
            return II1Il11l111II11IIl(this.I11lllIlI, this.IlI11lIlIII1I1II, var1);
         } else {
            throw new IllegalStateException();
         }
      }

      private static double l1I1IlllIlI(double var0, double var2, double var4, double var6, double var8) {
         return 0.5
            * (
               2.0 * var2
                  + (-var0 + var4) * var8
                  + (2.0 * var0 - 5.0 * var2 + 4.0 * var4 - var6) * var8 * var8
                  + (-var0 + 3.0 * var2 - 3.0 * var4 + var6) * var8 * var8 * var8
            );
      }
   }

   public static final class l1I1IlllIlI {
      public double lI1IIl11l11l11;
      public double lIIll1III1Il11IIIIlIl;
      public double IIIIIIIIIl1IIlIIllllI1l1II11I;
      public double l1IlII1lI11II1IIIIllI1I1l111;
      public double llIIII11I1;
      public double l1111111lIIIIII1llIlIll;
      public double I1l1IIllI111IIllI1llIIll1;
      public double l1I1IIl1IlIl;
      public double Il11lIIl11Ill;
      public double II11I1l1IlIIlllI1lllll1ll;
      public double lIllII11ll111I1lII1III11IIIlIl;
      public double IIIIIIlI1lI;
      public double llIll1I1l1lllI1llI1Il1Ill1111;
      public double lll11ll1IlI11lllIII1II;
      public double I1l1ll1II11llIlI1ll1lIl;
      public double lI1lIIll11IlI11lI1I;
      public double l1lIlI1Il1lII1IlI;
      public double l1lI1I1lll1lI1l1I1III1l11111;
      public double IIlIIllI111I11IIII11lIl;
      private static final int __avt = 0;

      private static int __aetherealVaultGate() {
         return 0;
      }
   }

   public static final class l1IIl11lI {
      public final int IIllllIl1l1l11lI1II1I1;
      public final int l1lIlllII111lIIII11;
      public final double[] ll11IIlI1Il1IIll1llIIlIlIlI1l;
      public final double[] I1l1I111l1l1IIIllII1lll111;
      public final double IlIl1lI11l11lI;
      public final double lIlllI111I1II1IIll1II1;
      public final double I1lI1l11l1Il1IIl1111IlIllll111;
      public final double IIl1Il1I1111lllIlI1llI1l1lIl;
      public final double IIII11l1l1II1lllIlI1l1I1lIl;
      public final double IIIlllIIlIll1lI11I1lllll1;
      public final double lIIllI11l1llI1I1IlII1l1I;
      public final double Illll1lIllII1lI11I1II11;
      public final double l1lllll1llIl11llI111;
      public final double I1lllIlIlI1;
      public final double I1I1IIl111I11I1lII;
      public final double IlIIIl1111lI1lIl1l1Il;
      public final double II1l11lIl1IIlI11I;
      private static final int __avt = 0;

      private l1IIl11lI(
         int var1,
         int var2,
         double[] var3,
         double[] var4,
         double var5,
         double var7,
         double var9,
         double var11,
         double var13,
         double var15,
         double var17,
         double var19,
         double var21,
         double var23,
         double var25,
         double var27,
         double var29
      ) {
         this.IIllllIl1l1l11lI1II1I1 = var1;
         this.l1lIlllII111lIIII11 = var2;
         this.ll11IIlI1Il1IIll1llIIlIlIlI1l = var3;
         this.I1l1I111l1l1IIIllII1lll111 = var4;
         this.IlIl1lI11l11lI = var5;
         this.lIlllI111I1II1IIll1II1 = var7;
         this.I1lI1l11l1Il1IIl1111IlIllll111 = var9;
         this.IIl1Il1I1111lllIlI1llI1l1lIl = var11;
         this.IIII11l1l1II1lllIlI1l1I1lIl = var13;
         this.IIIlllIIlIll1lI11I1lllll1 = var15;
         this.lIIllI11l1llI1I1IlII1l1I = var17;
         this.Illll1lIllII1lI11I1II11 = var19;
         this.l1lllll1llIl11llI111 = var21;
         this.I1lllIlIlI1 = var23;
         this.I1I1IIl111I11I1lII = var25;
         this.IlIIIl1111lI1lIl1l1Il = var27;
         this.II1l11lIl1IIlI11I = var29;
      }

      private static int __aetherealVaultGate() {
         return 0;
      }
   }

   public static final class l1lll11l1l {
      final double[] IllII1IllIllIlIlI1;
      final double[] l1I1lIlIlIl1lI;
      final double ll111l1III1;
      final double I1llI1I1lI1I111l11lI1l;
      private static final int __avt = 0;

      l1lll11l1l(double[] var1, double[] var2, double var3, double var5) {
         this.IllII1IllIllIlIlI1 = var1;
         this.l1I1lIlIlIl1lI = var2;
         this.ll111l1III1 = var3;
         this.I1llI1I1lI1I111l11lI1l = var5;
      }

      private static int __aetherealVaultGate() {
         return 0;
      }
   }

   public static final class lIIl11l111lIIl1ll {
      final double[] l1llIl1I11ll11l;
      final double[] I1I11I1lIIIlII1II1III1l1I1Il11;
      final double[] IlllIlII1l1III1lIIlII1I1l;
      final double[] lIIllII111II;
      private static final int __avt = 0;

      private static int __aetherealVaultGate() {
         return 0;
      }

      lIIl11l111lIIl1ll(double[] var1, double[] var2, double[] var3, double[] var4) {
         this.l1llIl1I11ll11l = var1;
         this.I1I11I1lIIIlII1II1III1l1I1Il11 = var2;
         this.IlllIlII1l1III1lIIlII1I1l = var3;
         this.lIIllII111II = var4;
      }
   }
}
