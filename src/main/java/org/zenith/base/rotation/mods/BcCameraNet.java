package org.zenith.base.rotation.mods;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.Base64;
import java.util.Random;

public final class BcCameraNet {
   public static final String l1IIIll1IlI = "neurotest-bc-camera-v1";
   static final double lI11lIIII11I = 1.0E-4;
   static final double Ill1ll111IllIlI11ll1 = 0.002;
   int lI1l1IlllIl;
   int III11I1I1l1IIlll1IIIlII;
   int layers;
   int ll1lllIllIlllI1lI1I1I1Ill1l1;
   int lIlI11l11Il111IlIIll11;
   int l11l1IllI111IIIII;
   int clip;
   int llllll111I1ll1II1II1IIlIl;
   public boolean l1I1II1l111l1llI11l1I1llII;
   public boolean IlIl1llIlI1I1I1I1;
   public int[] l1llI1I111IIIIlIIllllllI1I = new int[0];
   double II11IIlI1lIIl;
   public volatile double I11I111ll = -1.0;
   double[] I1IllI1l111I1l1lI11l;
   double[] IIl11IlIlI1IIlIlIllI1;
   public double l11lllI1l1lllI1;
   public double I111I1Il1I11 = 45.0;
   public boolean Il1llI11II1l;
   double[][] Ill1llII11111;
   public BcCameraNet.l1I1IlllIlI IIllI11llIl1l1l1l1Il1lIlll1lI;
   public double ll11III11I11l1Il1l1IIllI = 1.0;
   double[] Ill1l1I1llllII11ll11III;
   static final double Il1IlllIIl111 = 1.62;
   static final double lIIII11lI111ll11ll11111l = 1.27;
   static final double lIIl111IIl11l11Il1111IlIlIlI = 0.6;
   static final double l1II1l1lII11I1ll1l = 1.8;
   static final double lI1Ill1I1I1 = 1.5;
   static final double II1IIIlIl1II11I1l1Il1 = 10.0;
   double[][] Illll11Il1lll1II1IIII;
   double[] IIlI1IIII1IIl1ll1lIl;
   double[] Il1III1Il111IIl11IlIl111lI1l;
   double[][][] lll1ll11lI11lIIIl11lI;
   double[][][] IIl1l1IlIl;
   double[][] IIIllllllll11lIllll1III1lIIl;
   double[][] I1l1111IlllI;
   double[][] IIIIlIlIl1I1l1IllI1l1lI1l;
   double[][] llI1III11;
   double[][] l1I1Il111l1l1;
   double[][] ll1I111Il1llIlI1l11IlI1I;
   double[][] l1lII1Ill;
   double[] ll111lIII1l11I1111lllIlII;
   double[] ll11llI11IIlIll1;
   double[] IIIllllIll111IlIII1lII1;
   double[] IlI1lllII1IllIl11I1lIIIl;
   public String lIlIIII11llIllI1lIlIl = "";
   public String source = "?";
   BcCameraNet.II1Il11l111II11IIl[] I1IIIIII1I11lI1lIIIlIlllIllI = new BcCameraNet.II1Il11l111II11IIl[0];
   public int lIIIII111Ill1l11l;
   public double ll1Ill111I1lI;
   private static final int __avt = 23070;

   public double[] l1IIl11lI(double[] var1) {
      double[] var2 = II1Il11l111II11IIl(this.IIIIlIlIl1I1l1IllI1l1lI1l, this.ll111lIII1l11I1111lllIlII, var1);

      for (int var3 = 0; var3 < var2.length; var3++) {
         var2[var3] = l1I1IIl111Il1l1l(var2[var3]);
      }

      return II1Il11l111II11IIl(this.llI1III11, this.ll11llI11IIlIll1, var2);
   }

   static double l1I1IIl111Il1l1l(double var0) {
      return 0.5 * var0 * (1.0 + I1I1lI111lII1(var0 / Math.sqrt(2.0)));
   }

   public double[] l1I1IlllIlI(double[] var1, int var2) {
      double[] var3 = new double[var1.length + this.l1lII1Ill[var2].length];
      System.arraycopy(var1, 0, var3, 0, var1.length);
      System.arraycopy(this.l1lII1Ill[var2], 0, var3, var1.length, this.l1lII1Ill[var2].length);
      double[] var4 = II1Il11l111II11IIl(this.l1I1Il111l1l1, this.IIIllllIll111IlIII1lII1, var3);

      for (int var5 = 0; var5 < var4.length; var5++) {
         var4[var5] = l1I1IIl111Il1l1l(var4[var5]);
      }

      return II1Il11l111II11IIl(this.ll1I111Il1llIlI1l11IlI1I, this.IlI1lllII1IllIl11I1lIIIl, var4);
   }

   public double[] II1Il11l111II11IIl(BcCameraNet.IllI1l1l1 var1, double[] var2, double[] var3, double var4, Random var6) {
      double[] var7 = this.l1lll11l1l(var2);
      double[] var8 = this.II1Il11l111II11IIl(var1, var3);
      int var9 = this.II1Il11l111II11IIl(this.II1Il11l111II11IIl(this.l1IIl11lI(var8), var7[0], var7[1]), var6.nextDouble());
      int var10 = this.II1Il11l111II11IIl(this.II1Il11l111II11IIl(this.l1I1IlllIlI(var8, var9), var7[2], var7[3]), var6.nextDouble());
      double var11 = Math.max(var7[0], Math.min(var7[1], this.II1Il11l111II11IIl(var9, var4, var6)));
      double var13 = Math.max(var7[2], Math.min(var7[3], this.II1Il11l111II11IIl(var10, var4, var6)));
      return new double[]{var11, var13};
   }

   public double[] l1I1IlllIlI(BcCameraNet.IllI1l1l1 var1, double[] var2, double[] var3, double var4, Random var6) {
      BcCameraNet.l1I1IlllIlI var7 = this.IIllI11llIl1l1l1l1Il1lIlll1lI;
      if (var1.ll11l1111lIll == null) {
         var1.ll11l1111lIll = var7.III11l1l1lIl1[var6.nextInt(var7.III11l1l1lIl1.length)];
         var1.lIl1l1IllII1Il1lIlIIl1l = new double[var7.ll1lIlllII1l1lI1];
         var1.l1I1llIlllIlIII1IIll1l1I111I1 = new double[var7.ll1lIlllII1l1lI1];
         var1.llI1ll11II1l1 = new boolean[var7.ll1lIlllII1l1lI1];
      }

      if (var1.IIllllI111I1IIIIll1 == var7.ll1lIlllII1l1lI1) {
         System.arraycopy(var1.lIl1l1IllII1Il1lIlIIl1l, 1, var1.lIl1l1IllII1Il1lIlIIl1l, 0, var7.ll1lIlllII1l1lI1 - 1);
         System.arraycopy(var1.l1I1llIlllIlIII1IIll1l1I111I1, 1, var1.l1I1llIlllIlIII1IIll1l1I111I1, 0, var7.ll1lIlllII1l1lI1 - 1);
         System.arraycopy(var1.llI1ll11II1l1, 1, var1.llI1ll11II1l1, 0, var7.ll1lIlllII1l1lI1 - 1);
         var1.IIllllI111I1IIIIll1--;
      }

      var1.lIl1l1IllII1Il1lIlIIl1l[var1.IIllllI111I1IIIIll1] = Math.sinh(var2[1] * 4.0) * 0.5;
      var1.l1I1llIlllIlIII1IIll1l1I111I1[var1.IIllllI111I1IIIIll1] = Math.sinh(var2[3] * 4.0) * 0.5;
      var1.llI1ll11II1l1[var1.IIllllI111I1IIIIll1] = var2[4] > 0.5;
      var1.IIllllI111I1IIIIll1++;
      double[] var8 = var7.II1Il11l111II11IIl(
         var1.lIl1l1IllII1Il1lIlIIl1l,
         var1.l1I1llIlllIlIII1IIll1l1I111I1,
         var1.llI1ll11II1l1,
         var1.IIllllI111I1IIIIll1,
         var1.ll11l1111lIll,
         var6.nextDouble(),
         var6.nextDouble()
      );
      double[] var9 = this.II1Il11l111II11IIl(var1, var3);
      int var10 = this.II1Il11l111II11IIl(this.l1I1IlllIlI(this.l1IIl11lI(var9), var8[0], var8[1]), var6.nextDouble());
      int var11 = this.II1Il11l111II11IIl(this.l1I1IlllIlI(this.l1I1IlllIlI(var9, var10), var8[2], var8[3]), var6.nextDouble());
      double var12 = this.II1Il11l111II11IIl(var10, var4, var6);
      double var14 = this.II1Il11l111II11IIl(var11, var4, var6);
      double var16 = Math.max(var8[0], Math.min(var8[1], var12));
      double var18 = Math.max(var8[2], Math.min(var8[3], var14));
      var7.VoiceManager++;
      if (Math.abs(var16 - var12) > 1.0E-9 || Math.abs(var18 - var14) > 1.0E-9) {
         var7.IlIl1I1lIIII1II1I1II1lI1IllIl++;
      }

      return new double[]{var16, var18};
   }

   public double[] IllI1l1l1(BcCameraNet.IllI1l1l1 var1, double[] var2, double[] var3, double var4, Random var6) {
      for (int var7 = 0; var7 < this.I1IIIIII1I11lI1lIIIlIlllIllI.length; var7++) {
         var1.I1I1lI1I1III1IIlll111Ill1llI[var7] = this.I1IIIIII1I11lI1lIIIlIlllIllI[var7]
            .II1Il11l111II11IIl(var1.I1I1lI1I1III1IIlll111Ill1llI[var7], this.I1IIIIII1I11lI1lIIIlIlllIllI[var7].I1lIIII1III1lIlIl1l(var2));
      }

      double[] var25 = this.II1Il11l111II11IIl(var1, var3);
      double[] var8 = this.l1IIl11lI(var25);
      int var9 = this.lIIIII111Ill1l11l;
      double[][] var10 = new double[var9][];
      double[] var11 = new double[var9];
      double var12 = Double.NEGATIVE_INFINITY;

      for (int var14 = 0; var14 < var9; var14++) {
         int var15 = this.II1Il11l111II11IIl(var8, var6.nextDouble());
         int var16 = this.II1Il11l111II11IIl(this.l1I1IlllIlI(var25, var15), var6.nextDouble());
         double var17 = this.II1Il11l111II11IIl(var15, var4, var6);
         double var19 = this.II1Il11l111II11IIl(var16, var4, var6);
         var10[var14] = new double[]{var17, var19};
         double[] var21 = l1lll11l1l(var2, var17, var19);
         double var22 = 0.0;

         for (int var24 = 0; var24 < this.I1IIIIII1I11lI1lIIIlIlllIllI.length; var24++) {
            var22 += this.I1IIIIII1I11lI1lIIIlIlllIllI[var24]
               .MojangApi(
                  this.I1IIIIII1I11lI1lIIIlIlllIllI[var24]
                     .II1Il11l111II11IIl(var1.I1I1lI1I1III1IIlll111Ill1llI[var24], this.I1IIIIII1I11lI1lIIIlIlllIllI[var24].I1lIIII1III1lIlIl1l(var21))
               );
         }

         var11[var14] = this.ll1Ill111I1lI * var22;
         var12 = Math.max(var12, var11[var14]);
      }

      double var26 = 0.0;

      for (int var27 = 0; var27 < var9; var27++) {
         var11[var27] = Math.exp(var11[var27] - var12);
         var26 += var11[var27];
      }

      double var28 = var6.nextDouble() * var26;
      double var18 = 0.0;

      for (int var20 = 0; var20 < var9; var20++) {
         var18 += var11[var20];
         if (var28 < var18) {
            return var10[var20];
         }
      }

      return var10[var9 - 1];
   }

   public double II1Il11l111II11IIl(int var1, double var2, Random var4) {
      if (var1 == 0) {
         return 0.0;
      }

      boolean var5 = var1 <= this.lIlI11l11Il111IlIIll11;
      int var6 = Math.max(0, Math.min(this.lIlI11l11Il111IlIIll11 - 1, var5 ? var1 - 1 : var1 - 1 - this.lIlI11l11Il111IlIIll11));
      double var7 = Math.log(this.Ill1l1I1llllII11ll11III[var6]);
      double var9 = Math.log(this.Ill1l1I1llllII11ll11III[var6 + 1]);
      if (this.Ill1llII11111 != null) {
         double[] var11 = this.Ill1llII11111[var1];
         double var12 = var4.nextDouble();
         double var14 = 0.0;
         int var16 = var11.length - 1;

         for (int var17 = 0; var17 < var11.length; var17++) {
            var14 += var11[var17];
            if (var12 < var14) {
               var16 = var17;
               break;
            }
         }

         double var22 = (var9 - var7) / var11.length;
         var7 += var22 * var16;
         var9 = var7 + var22;
      }

      double var21 = Math.exp(var7 + (var9 - var7) * var4.nextDouble());
      double var13 = Math.ceil(Math.exp(var7) / var2);
      double var15 = Math.ceil(Math.exp(var9) / var2) - 1.0;
      double var23 = var4.nextDouble();
      double var19 = var15 >= var13 ? (var13 + Math.floor(var23 * (var15 - var13 + 1.0))) * var2 : var21;
      return var5 ? var19 : -var19;
   }

   static double asinh(double var0) {
      double var2 = Math.abs(var0);
      return Math.copySign(Math.log(var2 + Math.sqrt(var2 * var2 + 1.0)), var0);
   }

   double[] l1lll11l1l(double[] var1) {
      if (__avt == 23070) {
         double var2 = 1.0E9;
         if (this.l11lllI1l1lllI1 > 0.0 && !(var1[21] <= 0.5) && Math.abs(lIIIlI1III1(var1[23])) < this.I111I1Il1I11) {
            double var4 = lIIIlI1III1(var1[23]);
            double var6 = lIIIlI1III1(var1[26]);
            double var8 = lIIIlI1III1(var1[27]);
            double var10 = Math.max(Math.abs(var4), Math.exp(var1[28] * 3.0) + this.l11lllI1l1lllI1);
            return new double[]{var4 - var10, var4 + var10, Math.min(var6 - this.l11lllI1l1lllI1, 0.0), Math.max(var8 + this.l11lllI1l1lllI1, 0.0)};
         } else {
            return new double[]{-var2, var2, -var2, var2};
         }
      } else {
         throw new IllegalStateException();
      }
   }

   static double[] l1lll11l1l(double[] var0, double var1, double var3) {
      double[] var5 = (double[])var0.clone();
      var5[0] = MojangApi(var1 / 10.0, -6.0, 6.0);
      var5[1] = asinh(var1 / 0.5) / 4.0;
      var5[2] = MojangApi(var3 / 10.0, -6.0, 6.0);
      var5[3] = asinh(var3 / 0.5) / 4.0;
      var5[4] = 1.0;
      double var6 = MojangApi(var0[5] * 90.0 + var3, -90.0, 90.0);
      var5[5] = var6 / 90.0;
      boolean var8 = var0[21] > 0.5;
      double var9 = Math.sinh(var0[23] * 3.0) * 2.0 - var1;
      double var11 = Math.sinh(var0[25] * 3.0) * 2.0 - var3;
      var5[22] = var8 ? MojangApi(var9 / 30.0, -6.0, 6.0) : 0.0;
      var5[23] = var8 ? asinh(var9 / 2.0) / 3.0 : 0.0;
      var5[24] = var8 ? MojangApi(var11 / 30.0, -6.0, 6.0) : 0.0;
      var5[25] = var8 ? asinh(var11 / 2.0) / 3.0 : 0.0;

      for (int var13 = 26; var13 <= 27; var13++) {
         double var14 = Math.sinh(var0[var13] * 3.0) * 2.0 - var3;
         var5[var13] = var8 ? asinh(var14 / 2.0) / 3.0 : 0.0;
      }

      double var19 = Math.exp(var0[28] * 3.0);
      double var15 = Math.sinh(var5[26] * 3.0) * 2.0;
      double var17 = Math.sinh(var5[27] * 3.0) * 2.0;
      var5[30] = var8 && Math.abs(var9) < var19 && var15 <= 0.0 && var17 >= 0.0 ? 1.0 : 0.0;
      return var5;
   }

   static double lIIIlI1III1(double var0) {
      return Math.sinh(var0 * 3.0) * 2.0;
   }

   static double l11II1IIl1IIlIll1IIl(double var0) {
      return Double.isNaN(var0) ? 0.0 : var0;
   }

   static double I1I1lI111lII1(double var0) {
      double var2 = Math.abs(var0);
      double var4 = 1.0 / (1.0 + 0.5 * var2);
      double var6 = var4
         * Math.exp(
            -var2 * var2
               - 1.26551223
               + var4
                  * (
                     1.00002368
                        + var4
                           * (
                              0.37409196
                                 + var4
                                    * (
                                       0.09678418
                                          + var4
                                             * (
                                                -0.18628806
                                                   + var4
                                                      * (0.27886807 + var4 * (-1.13520398 + var4 * (1.48851587 + var4 * (-0.82215223 + var4 * 0.17087277))))
                                             )
                                    )
                           )
                  )
         );
      return var0 >= 0.0 ? 1.0 - var6 : var6 - 1.0;
   }

   static double[] IllI1l1l1(double var0, double var2) {
      double var4 = Math.toRadians(var0);
      double var6 = Math.toRadians(var2);
      return new double[]{-Math.sin(var4) * Math.cos(var6), -Math.sin(var6), Math.cos(var4) * Math.cos(var6)};
   }

   public double[] II1Il11l111II11IIl(BcCameraNet.IllI1l1l1 var1, double[] var2) {
      return this.II1Il11l111II11IIl(var1, var2, 0);
   }

   static double[] II1Il11l111II11IIl(BcCameraNet.l1lll11l1l var0) {
      boolean var1 = (var0.Il1IllI1lll1lI11lll1Il >> 5 & 1) != 0;
      return new double[]{var0.I1IIl1l1I, var0.I11IlIIlI11l111lIIlIl1lIl + (var1 ? 1.27 : 1.62), var0.lIlIlI1l11lI1ll1lIll1I};
   }

   static BcCameraNet II1Il11l111II11IIl(InputStream var0) {
      return null;
   }

   String lIll1Il1lll111l11l1I1llllI(JsonArray var1) throws IOException {
      double var2 = 0.0;
      double var4 = 0.0;
      int var6 = 0;

      for (JsonElement var8 : var1) {
         JsonObject var9 = var8.getAsJsonObject();
         double var10 = var9.get("grid").getAsDouble();
         double[] var12 = I1I1lI111lII1(var9.getAsJsonArray("yaw"));
         double[] var13 = I1I1lI111lII1(var9.getAsJsonArray("pitch"));
         double[] var14 = I1I1lI111lII1(var9.getAsJsonArray("my"));
         double[] var15 = I1I1lI111lII1(var9.getAsJsonArray("mode"));
         double[] var16 = I1I1lI111lII1(var9.getAsJsonArray("ok"));
         JsonObject var17 = var9.getAsJsonObject("rec");
         JsonArray var18 = var17.getAsJsonArray("pos");
         JsonArray var19 = var17.getAsJsonArray("tgt");
         double[] var20 = I1I1lI111lII1(var17.getAsJsonArray("keys"));
         double[] var21 = I1I1lI111lII1(var17.getAsJsonArray("attack"));
         double[] var22 = I1I1lI111lII1(var17.getAsJsonArray("tgt_id"));
         double[] var23 = I1I1lI111lII1(var17.getAsJsonArray("n_cand"));
         double[] var24 = I1I1lI111lII1(var17.getAsJsonArray("tgt_sneak"));
         double[] var25 = I1I1lI111lII1(var17.getAsJsonArray("on_ground"));
         double[] var26 = I1I1lI111lII1(var17.getAsJsonArray("hcoll"));
         JsonArray var27 = var9.getAsJsonArray("G");
         int var28 = var9.get("start").getAsInt();
         JsonArray var29 = var9.getAsJsonArray("ly");
         JsonArray var30 = var9.getAsJsonArray("lp");
         double[] var31 = I1I1lI111lII1(var9.getAsJsonArray("yc"));
         BcCameraNet.IllI1l1l1 var32 = this.ll1I111lllIIlIl1I1l1Il1l1();

         for (int var33 = 0; var33 < var12.length; var33++) {
            BcCameraNet.l1lll11l1l var34 = new BcCameraNet.l1lll11l1l();
            JsonArray var35 = var18.get(var33).getAsJsonArray();
            JsonArray var36 = var19.get(var33).getAsJsonArray();
            var34.I1IIl1l1I = lI1IlIl1I11II111l11l(var35.get(0).getAsDouble());
            var34.I11IlIIlI11l111lIIlIl1lIl = lI1IlIl1I11II111l11l(var35.get(1).getAsDouble());
            var34.lIlIlI1l11lI1ll1lIll1I = lI1IlIl1I11II111l11l(var35.get(2).getAsDouble());
            var34.I11II1III11I1lll1l11 = lI1IlIl1I11II111l11l(var36.get(0).getAsDouble());
            var34.lI1llIIIlllllI = lI1IlIl1I11II111l11l(var36.get(1).getAsDouble());
            var34.llIIll11l1l11IIIll = lI1IlIl1I11II111l11l(var36.get(2).getAsDouble());
            var34.Il1IllI1lll1lI11lll1Il = (int)var20[var33];
            var34.l11IIl1Il1l1llIIlIIl11I = var21[var33] > 0.0;
            var34.ll11lIllIll1I = (int)var22[var33];
            var34.lIIllllllI11Ill = (int)var23[var33];
            var34.II1IllII1l1I = var24[var33] > 0.0;
            var34.IIIlIIllI1I1lI111I11lIl1lIIl = var25[var33] > 0.0;
            var34.l1ll1IIlll1ll = var26[var33] > 0.0;
            var34.I1Il1IlIl1llIlIl1Il1l1IlllI = var12[var33];
            var34.IIll111111I1lIIIl1III11l = var13[var33];
            var34.l1IlllIlI1IIIlll1llI11I1IIII = var14[var33];
            var34.IIIIl1lI1l1Il1IIllI1I1lllII = var15[var33];
            var34.l11lI1ll1IIl = var16[var33] > 0.0;
            var32.l1I1IlllIlI(var34);
            double[] var37 = this.II1Il11l111II11IIl(var32, var10);
            double[] var38 = I1I1lI111lII1(var27.get(var33).getAsJsonArray());

            for (int var39 = 0; var39 < this.lI1l1IlllIl; var39++) {
               var2 = Math.max(var2, Math.abs(var37[var39] - var38[var39]));
            }

            if (var33 >= var28) {
               double[] var47 = this.IllI1l1l1(
                  var33 == 0 ? new double[this.lI1l1IlllIl] : I1I1lI111lII1(var27.get(var33 - 1).getAsJsonArray()), (int)var20[var33]
               );
               double[] var40 = this.II1Il11l111II11IIl(var32, var47);
               double[] var41 = this.l1IIl11lI(var40);
               double[] var42 = this.l1I1IlllIlI(var40, (int)var31[var33 - var28]);
               double[] var43 = I1I1lI111lII1(var29.get(var33 - var28).getAsJsonArray());
               double[] var44 = I1I1lI111lII1(var30.get(var33 - var28).getAsJsonArray());

               for (int var45 = 0; var45 < this.l11l1IllI111IIIII; var45++) {
                  var4 = Math.max(var4, Math.max(Math.abs(var41[var45] - var43[var45]), Math.abs(var42[var45] - var44[var45])));
               }
            }

            var6++;
         }
      }

      String var46 = String.format("эталон: %range тиков, признаки макс. расхождение %.2e, логиты %.2e", var6, var2, var4);
      if (var2 <= 1.0E-4 && var4 <= 0.002) {
         return var46;
      } else {
         throw new IOException("ЭТАЛОН НЕ СОШЁЛСЯ — " + var46);
      }
   }

   static double[] Ill111IlI11l(double var0, double var2, double var4) {
      return new double[]{Math.toDegrees(Math.atan2(-var0, var4)), -Math.toDegrees(Math.atan2(var2, Math.hypot(var0, var4)))};
   }

   static double[] II1Il11l111II11IIl(BcCameraNet.l1lll11l1l var0, boolean var1) {
      if (!var1) {
         return new double[]{0.0, 0.0, 1.0};
      }

      double var2 = var0.II1IllII1l1I ? 1.5 : 1.8;
      double[] var4 = II1Il11l111II11IIl(var0);
      return new double[]{var0.I11II1III11I1lll1l11 - var4[0], var0.lI1llIIIlllllI + var2 / 2.0 - var4[1], var0.llIIll11l1l11IIIll - var4[2]};
   }

   static boolean Animation(double var0, double var2, double var4) {
      return !Double.isNaN(var0) && !Double.isNaN(var2) && !Double.isNaN(var4);
   }

   double IIl1IlII1III1IIl1IIl(double var1) {
      return Math.log1p(var1) / Math.log1p(this.clip);
   }

   static boolean II1Il11l111II11IIl(double[] var0, double[] var1, double[] var2, double var3) {
      double[] var5 = new double[]{var2[0] - 0.3, var2[1], var2[2] - 0.3};
      double[] var6 = new double[]{var2[0] + 0.3, var2[1] + var3, var2[2] + 0.3};
      double var7 = Double.NEGATIVE_INFINITY;
      double var9 = Double.POSITIVE_INFINITY;
      boolean var11 = false;
      boolean var12 = false;

      for (int var13 = 0; var13 < 3; var13++) {
         double var14 = 1.0 / var1[var13];
         double var16 = (var5[var13] - var0[var13]) * var14;
         double var18 = (var6[var13] - var0[var13]) * var14;
         double var20 = !Double.isNaN(var16) && !Double.isNaN(var18) ? Math.min(var16, var18) : Double.NaN;
         double var22 = !Double.isNaN(var16) && !Double.isNaN(var18) ? Math.max(var16, var18) : Double.NaN;
         if (!Double.isNaN(var20)) {
            var7 = var11 ? Math.max(var7, var20) : var20;
            var11 = true;
         }

         if (!Double.isNaN(var22)) {
            var9 = var12 ? Math.min(var9, var22) : var22;
            var12 = true;
         }
      }

      return var11 && var12 ? var9 >= Math.max(var7, 0.0) && var7 < 6.0 : false;
   }

   double lIIl11l111lIIl1ll(double[] var1) {
      if (this.I11I111ll >= 0.0) {
         return var1[21] > 0.5 ? this.I11I111ll : 0.0;
      }

      if (this.IIl11IlIlI1IIlIlIllI1 == null) {
         return 1.0;
      }

      if (var1[21] <= 0.5) {
         return 0.0;
      }

      double var2 = Math.abs(Math.sinh(var1[23] * 3.0) * 2.0);
      int var4 = 0;

      while (var4 + 1 < this.I1IllI1l111I1l1lI11l.length && this.I1IllI1l111I1l1lI11l[var4 + 1] <= var2) {
         var4++;
      }

      var4 = Math.min(var4, this.IIl11IlIlI1IIlIlIllI1.length - 1);
      return Math.min(1.0, this.II11IIlI1lIIl * this.IIl11IlIlI1IIlIlIllI1[var4]);
   }

   public boolean III1II1Il1() {
      return this.I1IIIIII1I11lI1lIIIlIlllIllI.length > 0 && this.lIIIII111Ill1l11l > 1;
   }

   static double[] NbtItemFilter(JsonObject var0, String var1) {
      JsonObject var2 = var0.getAsJsonObject(var1);
      byte[] var3 = Base64.getDecoder().decode(var2.get("b64").getAsString());
      ByteBuffer var4 = ByteBuffer.wrap(var3).order(ByteOrder.LITTLE_ENDIAN);
      double[] var5 = new double[var3.length / 4];

      for (int var6 = 0; var6 < var5.length; var6++) {
         var5[var6] = var4.getFloat();
      }

      return var5;
   }

   public double[] IllI1l1l1(double[] var1, int var2) {
      double[] var3 = new double[this.lI1l1IlllIl + this.I1IIIlI111IlI11Ill()];
      System.arraycopy(var1, 0, var3, 0, this.lI1l1IlllIl);

      for (int var7 : this.l1llI1I111IIIIlIIllllllI1I) {
         var3[var7] = 0.0;
      }

      int var8 = this.lI1l1IlllIl;
      if (this.l1I1II1l111l1llI11l1I1llII) {
         for (int var9 = 0; var9 < 7; var9++) {
            var3[var8++] = var2 >> var9 & 1;
         }
      }

      if (this.IlIl1llIlI1I1I1I1) {
         var3[var8] = this.lIIl11l111lIIl1ll(var1);
      }

      return var3;
   }

   public double[] II1Il11l111II11IIl(BcCameraNet.IllI1l1l1 var1, double var2) {
      int var4 = var1.size();
      BcCameraNet.l1lll11l1l[] var5 = new BcCameraNet.l1lll11l1l[var4];

      for (int var6 = 0; var6 < var4; var6++) {
         var5[var6] = var1.II1Il11I11lIlII1I1l11lIlIIl1l(var4 - 1 - var6);
      }

      double[] var53 = new double[this.lI1l1IlllIl];
      BcCameraNet.l1lll11l1l var7 = var5[var4 - 1];
      double var8 = var7.l11lI1ll1IIl ? var7.l1IlllIlI1IIIlll1llI11I1IIII : 0.0;
      double var10 = var7.l11lI1ll1IIl ? var7.IIIIl1lI1l1Il1IIllI1I1lllII : 0.0;
      var53[0] = MojangApi(var8 / 10.0, -6.0, 6.0);
      var53[1] = asinh(var8 / 0.5) / 4.0;
      var53[2] = MojangApi(var10 / 10.0, -6.0, 6.0);
      var53[3] = asinh(var10 / 0.5) / 4.0;
      var53[4] = var7.l11lI1ll1IIl ? 1.0 : 0.0;
      var53[5] = var7.IIll111111I1lIIIl1III11l / 90.0;
      var53[6] = Math.log(var2 / 0.15);
      boolean[] var12 = new boolean[var4];
      boolean[] var13 = new boolean[var4];

      for (int var14 = 0; var14 < var4; var14++) {
         double var15 = var5[var14].l11lI1ll1IIl ? var5[var14].l1IlllIlI1IIIlll1llI11I1IIII : 0.0;
         double var17 = var5[var14].l11lI1ll1IIl ? var5[var14].IIIIl1lI1l1Il1IIllI1I1lllII : 0.0;
         var13[var14] = var15 != 0.0 || var17 != 0.0;
         var12[var14] = !var13[var14];
      }

      var53[7] = this.IIl1IlII1III1IIl1IIl(this.II1Il11l111II11IIl(var12));
      var53[8] = this.IIl1IlII1III1IIl1IIl(this.II1Il11l111II11IIl(var13));
      var53[9] = var7.IIIlIIllI1I1lI111I11lIl1lIIl ? 1.0 : 0.0;
      var53[10] = var7.l1ll1IIlll1ll ? 1.0 : 0.0;

      for (int var54 = 0; var54 < 7; var54++) {
         var53[11 + var54] = var7.Il1IllI1lll1lI11lll1Il >> var54 & 1;
      }

      double var55 = Math.toRadians(var7.I1Il1IlIl1llIlIl1Il1l1IlllI);
      double[] var16 = new double[]{-Math.sin(var55), 0.0, Math.cos(var55)};
      double[] var56 = new double[]{-Math.cos(var55), 0.0, -Math.sin(var55)};
      BcCameraNet.l1lll11l1l var18 = var4 > 1 ? var5[var4 - 2] : null;
      double var19 = var18 == null ? 0.0 : l11II1IIl1IIlIll1IIl(var7.I1IIl1l1I - var18.I1IIl1l1I);
      double var21 = var18 == null ? 0.0 : l11II1IIl1IIlIll1IIl(var7.I11IlIIlI11l111lIIlIl1lIl - var18.I11IlIIlI11l111lIIlIl1lIl);
      double var23 = var18 == null ? 0.0 : l11II1IIl1IIlIll1IIl(var7.lIlIlI1l11lI1ll1lIll1I - var18.lIlIlI1l11lI1ll1lIll1I);
      var53[18] = MojangApi((var19 * var16[0] + var23 * var16[2]) / 0.3, -3.0, 3.0);
      var53[19] = MojangApi((var19 * var56[0] + var23 * var56[2]) / 0.3, -3.0, 3.0);
      var53[20] = MojangApi(var21 / 0.3, -3.0, 3.0);
      boolean[] var25 = new boolean[var4];
      double[] var26 = new double[var4];
      double[] var27 = new double[var4];

      for (int var28 = 0; var28 < var4; var28++) {
         BcCameraNet.l1lll11l1l var29 = var5[var28];
         var25[var28] = var29.ll11lIllIll1I >= 0
            && Animation(var29.I11II1III11I1lll1l11, var29.lI1llIIIlllllI, var29.llIIll11l1l11IIIll)
            && Animation(var29.I1IIl1l1I, var29.I11IlIIlI11l111lIIlIl1lIl, var29.lIlIlI1l11lI1ll1lIll1I);
         double[] var30 = II1Il11l111II11IIl(var29, var25[var28]);
         double[] var31 = Ill111IlI11l(var30[0], var30[1], var30[2]);
         var26[var28] = var31[0];
         var27[var28] = var31[1];
      }

      boolean var57 = var25[var4 - 1];
      double[] var58 = II1Il11l111II11IIl(var7, var57);
      double var59 = var7.II1IllII1l1I ? 1.5 : 1.8;
      double var32 = var57 ? II1Il11l111II11IIl(var26[var4 - 1] - var7.I1Il1IlIl1llIlIl1Il1l1IlllI) : 0.0;
      double var34 = var57 ? var27[var4 - 1] - var7.IIll111111I1lIIIl1III11l : 0.0;
      double var36 = Ill111IlI11l(var58[0], var58[1] + var59 / 2.0, var58[2])[1];
      double var38 = Ill111IlI11l(var58[0], var58[1] - var59 / 2.0, var58[2])[1];
      double var40 = Math.max(Math.hypot(var58[0], var58[2]), 0.05);
      double var42 = Math.max(Math.sqrt(var58[0] * var58[0] + var58[1] * var58[1] + var58[2] * var58[2]), 0.05);
      var53[21] = var57 ? 1.0 : 0.0;
      var53[22] = MojangApi(var32 / 30.0, -6.0, 6.0);
      var53[23] = asinh(var32 / 2.0) / 3.0;
      var53[24] = MojangApi(var34 / 30.0, -6.0, 6.0);
      var53[25] = asinh(var34 / 2.0) / 3.0;
      var53[26] = var57 ? asinh((var36 - var7.IIll111111I1lIIIl1III11l) / 2.0) / 3.0 : 0.0;
      var53[27] = var57 ? asinh((var38 - var7.IIll111111I1lIIIl1III11l) / 2.0) / 3.0 : 0.0;
      var53[28] = var57 ? Math.log(Math.toDegrees(Math.atan(0.3 / var40))) / 3.0 : 0.0;
      var53[29] = var57 ? Math.log(var42) / 2.0 : 0.0;
      if (var57) {
         double[] var44 = II1Il11l111II11IIl(var7);
         var53[30] = II1Il11l111II11IIl(
               var44,
               IllI1l1l1(var7.I1Il1IlIl1llIlIl1Il1l1IlllI, var7.IIll111111I1lIIIl1III11l),
               new double[]{var7.I11II1III11I1lll1l11, var7.lI1llIIIlllllI, var7.llIIll11l1l11IIIll},
               var59
            )
            ? 1.0
            : 0.0;
      }

      boolean[] var60 = new boolean[var4];
      boolean[] var45 = new boolean[var4];

      for (int var46 = 0; var46 < var4; var46++) {
         var60[var46] = var25[var46] && var46 > 0 && var25[var46 - 1] && var5[var46].ll11lIllIll1I == var5[var46 - 1].ll11lIllIll1I;
         var45[var46] = var25[var46] && !var60[var46] || !var25[var46];
      }

      boolean var61 = var60[var4 - 1];
      if (var61) {
         var53[31] = asinh(II1Il11l111II11IIl(var26[var4 - 1] - var26[var4 - 2]) / 0.5) / 4.0;
         var53[32] = asinh((var27[var4 - 1] - var27[var4 - 2]) / 0.5) / 4.0;
         double var47 = l11II1IIl1IIlIll1IIl(var7.I11II1III11I1lll1l11 - var18.I11II1III11I1lll1l11);
         double var49 = l11II1IIl1IIlIll1IIl(var7.lI1llIIIlllllI - var18.lI1llIIIlllllI);
         double var51 = l11II1IIl1IIlIll1IIl(var7.llIIll11l1l11IIIll - var18.llIIll11l1l11IIIll);
         var53[33] = MojangApi((var47 * var16[0] + var51 * var16[2]) / 0.3, -3.0, 3.0);
         var53[34] = MojangApi((var47 * var56[0] + var51 * var56[2]) / 0.3, -3.0, 3.0);
         var53[35] = MojangApi(var49 / 0.3, -3.0, 3.0);
      }

      var53[36] = var57 && var7.II1IllII1l1I ? 1.0 : 0.0;
      var53[37] = var57 ? Math.min(var7.lIIllllllI11Ill, 3) / 3.0 : 0.0;
      var53[38] = var57 && !var61 ? 1.0 : 0.0;
      var53[39] = var57 ? this.IIl1IlII1III1IIl1IIl(this.II1Il11l111II11IIl(var45)) : 0.0;
      boolean[] var62 = new boolean[var4];

      for (int var48 = 0; var48 < var4; var48++) {
         var62[var48] = var5[var48].l11IIl1Il1l1llIIlIIl11I;
      }

      var53[40] = var7.l11IIl1Il1l1llIIlIIl11I ? 1.0 : 0.0;
      var53[41] = this.IIl1IlII1III1IIl1IIl(this.II1Il11l111II11IIl(var62));
      if (this.lI1l1IlllIl >= 43) {
         var53[42] = MojangApi(this.II1Il11l111II11IIl(var62) / 10.0, 0.0, 1.0);
      }

      return var53;
   }

   double I1lll11Il1l1lIllIll(int var1) {
      return var1 == 0
         ? 0.0
         : (var1 <= this.lIlI11l11Il111IlIIll11 ? this.Ill1l1I1llllII11ll11III[var1] : -this.Ill1l1I1llllII11ll11III[var1 - 1 - this.lIlI11l11Il111IlIIll11]);
   }

   static double II1Il11l111II11IIl(double var0) {
      double var2 = (var0 + 180.0) % 360.0;
      if (var2 < 0.0) {
         var2 += 360.0;
      }

      return var2 - 180.0;
   }

   public static void main(String[] var0) throws Exception {
      try (InputStream var1 = Files.newInputStream(Path.of(var0[0]))) {
         BcCameraNet var2 = lIIl11l111lIIl1ll(var1);
         System.out.println("OK: " + var2.lIlIIII11llIllI1lIlIl);
         BcCameraNet.IllI1l1l1 var3 = var2.ll1I111lllIIlIl1I1l1Il1l1();
         Random var4 = new Random(0L);
         double[] var5 = new double[var2.lI1l1IlllIl + var2.I1IIIlI111IlI11Ill()];
         long var6 = System.nanoTime();
         double[] var8 = new double[var2.lI1l1IlllIl];

         for (int var9 = 0; var9 < 2000; var9++) {
            if (var2.III1II1Il1()) {
               var2.IllI1l1l1(var3, var8, var5, 0.15, var4);
            } else if (var2.IIllI11llIl1l1l1l1Il1lIlll1lI != null) {
               var2.l1I1IlllIlI(var3, var8, var5, 0.15, var4);
            } else {
               var2.II1Il11l111II11IIl(var3, var5, 0.15, var4);
            }
         }

         System.out.printf("шаг сети: %.3f мс%n", (System.nanoTime() - var6) / 2000L / 1000000.0);
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   static BcCameraNet l1I1IlllIlI(int var0, int var1, int var2) {
      BcCameraNet var3 = new BcCameraNet();
      var3.lI1l1IlllIl = var0;
      var3.clip = var1;
      var3.llllll111I1ll1II1II1IIlIl = var2;
      return var3;
   }

   double CloudPresence(int var1) {
      if (__avt == 23070) {
         return var1 == 0
            ? 0.0
            : (var1 <= this.lIlI11l11Il111IlIIll11 ? this.Ill1l1I1llllII11ll11III[var1 - 1] : -this.Ill1l1I1llllII11ll11III[var1 - this.lIlI11l11Il111IlIIll11]);
      } else {
         throw new IllegalStateException();
      }
   }

   public static double[] II1Il11l111II11IIl(BcCameraNet.IllI1l1l1 var0, double var1, double var3, double var5, double var7) {
      var0.lI1IIIl11IlI11I += var1;
      var0.IIlIl11lllll111l1ll11llIllI1 += var3;
      double var9 = Math.rint(var0.lI1IIIl11IlI11I / var5);
      double var11 = Math.rint(var0.IIlIl11lllll111l1ll11llIllI1 / var5);
      double var13 = var9 * var5;
      double var15 = var11 * var5;
      var0.lI1IIIl11IlI11I -= var13;
      var0.IIlIl11lllll111l1ll11llIllI1 -= var15;
      double var17 = Math.max(-90.0, Math.min(90.0, var7 + var15));
      return new double[]{var13, var17 - var7};
   }

   static double MojangApi(double var0, double var2, double var4) {
      return Math.max(var2, Math.min(var4, var0));
   }

   public double[] II1Il11l111II11IIl(BcCameraNet.IllI1l1l1 var1, double[] var2, double var3, Random var5) {
      double[] var6 = this.II1Il11l111II11IIl(var1, var2);
      int var7 = this.II1Il11l111II11IIl(this.l1IIl11lI(var6), var5.nextDouble());
      int var8 = this.II1Il11l111II11IIl(this.l1I1IlllIlI(var6, var7), var5.nextDouble());
      return new double[]{this.II1Il11l111II11IIl(var7, var3, var5), this.II1Il11l111II11IIl(var8, var3, var5)};
   }

   double[] II1Il11l111II11IIl(double[] var1, double var2, double var4) {
      double[] var6 = (double[])var1.clone();

      for (int var7 = 0; var7 < var6.length; var7++) {
         if (this.I1lll11Il1l1lIllIll(var7) < var2 || this.CloudPresence(var7) > var4) {
            var6[var7] = -1.0E9;
         }
      }

      return var6;
   }

   static double IIIlll111l111(double var0) {
      return 1.0 / (1.0 + Math.exp(-var0));
   }

   int II1Il11l111II11IIl(double[] var1, double var2) {
      double var4 = Double.NEGATIVE_INFINITY;

      for (double var9 : var1) {
         var4 = Math.max(var4, var9);
      }

      double var16 = 0.0;
      double[] var17 = new double[var1.length];

      for (int var18 = 0; var18 < var17.length; var18++) {
         var17[var18] = Math.exp(var1[var18] - var4);
         var16 += var17[var18];
      }

      if (this.ll11III11I11l1Il1l1IIllI != 1.0) {
         double var19 = var17[0] / var16;
         double var11 = Double.NEGATIVE_INFINITY;

         for (int var13 = 1; var13 < var17.length; var13++) {
            var11 = Math.max(var11, var1[var13] / this.ll11III11I11l1Il1l1IIllI);
         }

         double var22 = 0.0;

         for (int var15 = 1; var15 < var17.length; var15++) {
            var17[var15] = Math.exp(var1[var15] / this.ll11III11I11l1Il1l1IIllI - var11);
            var22 += var17[var15];
         }

         for (int var24 = 1; var24 < var17.length; var24++) {
            var17[var24] = var17[var24] / var22 * (1.0 - var19);
         }

         var17[0] = var19;
         var16 = 1.0;
      }

      double var20 = 0.0;
      double var21 = var2 * var16;

      for (int var23 = 0; var23 < var17.length; var23++) {
         var20 += var17[var23];
         if (var21 < var20) {
            return var23;
         }
      }

      return var17.length - 1;
   }

   static double[] II1Il11l111II11IIl(double[][] var0, double[] var1, double[] var2) {
      double[] var3 = new double[var0.length];

      for (int var4 = 0; var4 < var0.length; var4++) {
         double var5 = var1[var4];
         double[] var7 = var0[var4];

         for (int var8 = 0; var8 < var2.length; var8++) {
            var5 += var7[var8] * var2[var8];
         }

         var3[var4] = var5;
      }

      return var3;
   }

   double[] II1Il11l111II11IIl(BcCameraNet.IllI1l1l1 var1, double[] var2, int var3) {
      int var4 = this.lI1l1IlllIl + this.I1IIIlI111IlI11Ill();
      double[] var5 = new double[var4 + this.ll1lllIllIlllI1lI1I1I1Ill1l1];
      System.arraycopy(var2, 0, var5, 0, var4);
      System.arraycopy(this.Il1III1Il111IIl11IlIl111lI1l, 0, var5, var4, this.ll1lllIllIlllI1lI1I1I1Ill1l1);
      double[] var6 = II1Il11l111II11IIl(this.Illll11Il1lll1II1IIII, this.IIlI1IIII1IIl1ll1lIl, var5);

      for (int var7 = 0; var7 < var6.length; var7++) {
         var6[var7] = l1I1IIl111Il1l1l(var6[var7]);
      }

      for (int var19 = 0; var19 < this.layers; var19++) {
         double[] var8 = var1.l1lll1lIII1l11[var19];
         double[] var9 = II1Il11l111II11IIl(this.lll1ll11lI11lIIIl11lI[var19], this.IIIllllllll11lIllll1III1lIIl[var19], var6);
         double[] var10 = II1Il11l111II11IIl(this.IIl1l1IlIl[var19], this.I1l1111IlllI[var19], var8);
         double[] var11 = new double[this.III11I1I1l1IIlll1IIIlII];

         for (int var12 = 0; var12 < this.III11I1I1l1IIlll1IIIlII; var12++) {
            double var13 = IIIlll111l111(var9[var12] + var10[var12]);
            double var15 = IIIlll111l111(var9[this.III11I1I1l1IIlll1IIIlII + var12] + var10[this.III11I1I1l1IIlll1IIIlII + var12]);
            double var17 = Math.tanh(var9[2 * this.III11I1I1l1IIlll1IIIlII + var12] + var13 * var10[2 * this.III11I1I1l1IIlll1IIIlII + var12]);
            var11[var12] = (1.0 - var15) * var17 + var15 * var8[var12];
         }

         var1.l1lll1lIII1l11[var19] = var11;
         var6 = var11;
      }

      return var6;
   }

   public static BcCameraNet lIIl11l111lIIl1ll(InputStream var0) throws IOException {
      InputStreamReader var2 = new InputStreamReader(var0, StandardCharsets.UTF_8);

      JsonObject var1;
      try {
         var1 = JsonParser.parseReader(var2).getAsJsonObject();
      } catch (Throwable var31) {
         try {
            var2.close();
         } catch (Throwable var30) {
            var31.addSuppressed(var30);
         }

         throw var31;
      }

      var2.close();
      if (!"neurotest-bc-camera-v1".equals(var1.get("format").getAsString())) {
         throw new IOException("формат " + var1.get("format").getAsString() + ", ожидался neurotest-bc-camera-v1");
      }

      BcCameraNet var32 = new BcCameraNet();
      var32.lI1l1IlllIl = var1.get("nf").getAsInt();
      var32.III11I1I1l1IIlll1IIIlII = var1.get("h").getAsInt();
      var32.layers = var1.get("layers").getAsInt();
      var32.ll1lllIllIlllI1lI1I1I1Ill1l1 = var1.get("emb").getAsInt();
      var32.lIlI11l11Il111IlIIll11 = var1.get("nb").getAsInt();
      var32.l11l1IllI111IIIII = var1.get("ncls").getAsInt();
      var32.clip = var1.get("clip").getAsInt();
      var32.llllll111I1ll1II1II1IIlIl = var1.get("window").getAsInt();
      var32.l1I1II1l111l1llI11l1I1llII = var1.has("keys_now") && var1.get("keys_now").getAsBoolean();
      var32.IlIl1llIlI1I1I1I1 = var1.has("intent") && var1.get("intent").getAsBoolean();
      if (var1.has("intent_hold") && var1.get("intent_hold").isJsonObject()) {
         var32.I11I111ll = var1.getAsJsonObject("intent_hold").get("ref").getAsDouble();
      }

      if (var1.has("intent_err") && var1.get("intent_err").isJsonObject()) {
         JsonObject var3 = var1.getAsJsonObject("intent_err");
         var32.II11IIlI1lIIl = var3.get("k").getAsDouble();
         var32.I1IllI1l111I1l1lI11l = I1I1lI111lII1(var3.getAsJsonArray("edges"));
         var32.IIl11IlIlI1IIlIlIllI1 = I1I1lI111lII1(var3.getAsJsonArray("p"));
      }

      String var33 = "";
      if (var1.has("guard") && var1.get("guard").isJsonObject()) {
         JsonObject var4 = var1.getAsJsonObject("guard");
         var32.l11lllI1l1lllI1 = var4.get("m").getAsDouble();
         var32.I111I1Il1I11 = var4.get("front").getAsDouble();
         var32.Il1llI11II1l = var4.has("mode") && "mask".equals(var4.get("mode").getAsString());
         JsonObject var5 = var4.getAsJsonObject("ref");
         JsonArray var6 = var5.getAsJsonArray("x");
         JsonArray var7 = var5.getAsJsonArray("range");
         JsonArray var8 = var5.getAsJsonArray("out");
         double var9 = 0.0;

         for (int var11 = 0; var11 < var6.size(); var11++) {
            double[] var12 = I1I1lI111lII1(var7.get(var11).getAsJsonArray());
            double[] var13 = I1I1lI111lII1(var8.get(var11).getAsJsonArray());
            double[] var14 = var32.IllI1l1l1(I1I1lI111lII1(var6.get(var11).getAsJsonArray()), var12[0], var12[1]);
            var9 = Math.max(var9, Math.max(Math.abs(var14[0] - var13[0]), Math.abs(var14[1] - var13[1])));
         }

         if (!(var9 < 1.0E-6)) {
            throw new IOException("эталон предохранителя не сошёлся: max |Δ| " + var9);
         }

         var33 = String.format(
            "; предохранитель M %.1f° %s (эталон %range, max |Δ| %.1e)", var32.l11lllI1l1lllI1, var32.Il1llI11II1l ? "выбором" : "обрезкой", var6.size(), var9
         );
      }

      if (var1.has("sub_table") && var1.get("sub_table").isJsonObject()) {
         JsonArray var34 = var1.getAsJsonObject("sub_table").getAsJsonArray("p");
         var32.Ill1llII11111 = new double[var34.size()][];

         for (int var37 = 0; var37 < var34.size(); var37++) {
            var32.Ill1llII11111[var37] = I1I1lI111lII1(var34.get(var37).getAsJsonArray());
         }

         var33 = var33 + String.format("; подбин по людям (%range×%range)", var32.Ill1llII11111.length, var32.Ill1llII11111[0].length);
      }

      if (var1.has("drop")) {
         JsonArray var35 = var1.getAsJsonArray("drop");
         var32.l1llI1I111IIIIlIIllllllI1I = new int[var35.size()];

         for (int var38 = 0; var38 < var35.size(); var38++) {
            var32.l1llI1I111IIIIlIIllllllI1I[var38] = var35.get(var38).getAsInt();
         }
      }

      JsonArray var36 = var1.getAsJsonArray("edges");
      var32.Ill1l1I1llllII11ll11III = new double[var36.size()];

      for (int var39 = 0; var39 < var36.size(); var39++) {
         var32.Ill1l1I1llllII11ll11III[var39] = var36.get(var39).getAsDouble();
      }

      if (var1.has("limits") && var1.get("limits").isJsonObject()) {
         JsonObject var40 = var1.getAsJsonObject("limits");
         BcCameraNet.l1I1IlllIlI var42 = new BcCameraNet.l1I1IlllIlI();
         JsonArray var45 = var40.getAsJsonArray("players");
         var42.III11l1l1lIl1 = new double[var45.size()][];

         for (int var47 = 0; var47 < var45.size(); var47++) {
            var42.III11l1l1lIl1[var47] = I1I1lI111lII1(var45.get(var47).getAsJsonArray());
         }

         JsonObject var48 = var40.getAsJsonObject("window");
         double[] var50 = I1I1lI111lII1(var48.getAsJsonArray("huge"));
         double[] var10 = I1I1lI111lII1(var48.getAsJsonArray("flip"));
         var42.ll1l1lIIIIII1Il1lll1 = var50[0];
         var42.II11I1I1II1Ill1ll1l11lI1 = var50[1];
         var42.llIIII1I1I11IIlI1l1ll1lIII11ll = var10[0];
         var42.IIlIllllI1lIlll11l = var10[1];
         var42.IllIIIII11Il111 = var40.get("big").getAsDouble();
         var42.Il1I111II11llIIIIl1l1I1I1 = var40.get("flip").getAsDouble();
         var42.ll1lIlllII1l1lI1 = var40.get("hist").getAsInt();
         JsonArray var53 = var40.getAsJsonArray("ref");
         double var54 = 0.0;
         int var57 = 0;

         for (int var15 = 0; var15 < var53.size(); var15++) {
            JsonObject var16 = var53.get(var15).getAsJsonObject();
            JsonArray var17 = var16.getAsJsonArray("h");
            int var18 = var17.size();
            double[] var19 = new double[var18];
            double[] var20 = new double[var18];
            boolean[] var21 = new boolean[var18];

            for (int var22 = 0; var22 < var18; var22++) {
               double[] var23 = I1I1lI111lII1(var17.get(var22).getAsJsonArray());
               var19[var22] = var23[0];
               var20[var22] = var23[1];
               var21[var22] = var23[2] > 0.5;
            }

            double[] var65 = var42.II1Il11l111II11IIl(
               var19,
               var20,
               var21,
               var18,
               var42.III11l1l1lIl1[var16.get("player").getAsInt()],
               var16.get("u_big").getAsDouble(),
               var16.get("u_flip").getAsDouble()
            );
            double[] var66 = I1I1lI111lII1(var16.getAsJsonArray("out"));

            for (int var24 = 0; var24 < 4; var24++) {
               var54 = Math.max(var54, Math.abs(var65[var24] - var66[var24]));
            }

            double[] var67 = new double[var32.l11l1IllI111IIIII];
            double[] var25 = var32.l1I1IlllIlI(var67, var65[0], var65[1]);
            double[] var26 = var32.l1I1IlllIlI(var67, var65[2], var65[3]);
            double[] var27 = I1I1lI111lII1(var16.getAsJsonArray("allow_yaw"));
            double[] var28 = I1I1lI111lII1(var16.getAsJsonArray("allow_pitch"));

            for (int var29 = 0; var29 < var32.l11l1IllI111IIIII; var29++) {
               if (var25[var29] > -1.0E8 != var27[var29] > 0.5 || var26[var29] > -1.0E8 != var28[var29] > 0.5) {
                  var57++;
               }
            }
         }

         if (!(var54 < 1.0E-6) || var57 > 0) {
            throw new IOException("эталон пределов не сошёлся: max |Δ| " + var54 + ", классов не так " + var57);
         }

         var32.IIllI11llIl1l1l1l1Il1lIlll1lI = var42;
         var33 = var33 + String.format("; пределы людей: %range игроков (эталон %range, max |Δ| %.1e)", var42.III11l1l1lIl1.length, var53.size(), var54);
      }

      JsonObject var41 = var1.getAsJsonObject("weights");
      var32.Illll11Il1lll1II1IIII = PotionItemFilter(var41, "inp.0.weight");
      var32.IIlI1IIII1IIl1ll1lIl = NbtItemFilter(var41, "inp.0.bias");
      var32.Il1III1Il111IIl11IlIl111lI1l = NbtItemFilter(var41, "pemb0");
      var32.lll1ll11lI11lIIIl11lI = new double[var32.layers][][];
      var32.IIl1l1IlIl = new double[var32.layers][][];
      var32.IIIllllllll11lIllll1III1lIIl = new double[var32.layers][];
      var32.I1l1111IlllI = new double[var32.layers][];

      for (int var43 = 0; var43 < var32.layers; var43++) {
         var32.lll1ll11lI11lIIIl11lI[var43] = PotionItemFilter(var41, "rnn.weight_ih_l" + var43);
         var32.IIl1l1IlIl[var43] = PotionItemFilter(var41, "rnn.weight_hh_l" + var43);
         var32.IIIllllllll11lIllll1III1lIIl[var43] = NbtItemFilter(var41, "rnn.bias_ih_l" + var43);
         var32.I1l1111IlllI[var43] = NbtItemFilter(var41, "rnn.bias_hh_l" + var43);
      }

      var32.IIIIlIlIl1I1l1IllI1l1lI1l = PotionItemFilter(var41, "yaw.0.weight");
      var32.ll111lIII1l11I1111lllIlII = NbtItemFilter(var41, "yaw.0.bias");
      var32.llI1III11 = PotionItemFilter(var41, "yaw.2.weight");
      var32.ll11llI11IIlIll1 = NbtItemFilter(var41, "yaw.2.bias");
      var32.l1I1Il111l1l1 = PotionItemFilter(var41, "pitch.0.weight");
      var32.IIIllllIll111IlIII1lII1 = NbtItemFilter(var41, "pitch.0.bias");
      var32.ll1I111Il1llIlI1l11IlI1I = PotionItemFilter(var41, "pitch.2.weight");
      var32.IlI1lllII1IllIl11I1lIIIl = NbtItemFilter(var41, "pitch.2.bias");
      var32.l1lII1Ill = PotionItemFilter(var41, "yemb.weight");
      String var44 = "";
      if (var1.has("guide") && !var1.get("guide").isJsonNull()) {
         JsonObject var46 = var1.getAsJsonObject("guide");
         var32.lIIIII111Ill1l11l = var46.get("n").getAsInt();
         var32.ll1Ill111I1lI = var46.get("lam").getAsDouble();
         JsonArray var49 = var46.getAsJsonArray("discs");
         var32.I1IIIIII1I11lI1lIIIlIlllIllI = new BcCameraNet.II1Il11l111II11IIl[var49.size()];
         JsonArray var51 = var46.getAsJsonArray("ref_rows");
         double var52 = 0.0;

         for (int var55 = 0; var55 < var49.size(); var55++) {
            JsonObject var56 = var49.get(var55).getAsJsonObject();
            JsonObject var58 = var56.getAsJsonObject("weights");
            BcCameraNet.II1Il11l111II11IIl var59 = new BcCameraNet.II1Il11l111II11IIl();
            double[] var60 = I1I1lI111lII1(var56.getAsJsonArray("cols"));
            var59.l1IllIllIIIll = new int[var60.length];

            for (int var61 = 0; var61 < var60.length; var61++) {
               var59.l1IllIllIIIll[var61] = (int)var60[var61];
            }

            var59.III11I1I1l1IIlll1IIIlII = var56.get("h").getAsInt();
            var59.Illll11Il1lll1II1IIII = PotionItemFilter(var58, "inp.0.weight");
            var59.IIlI1IIII1IIl1ll1lIl = NbtItemFilter(var58, "inp.0.bias");
            var59.II1llI1IIlIIllIIll = PotionItemFilter(var58, "rnn.weight_ih_l0");
            var59.I111I1l1lIl1IIl11 = PotionItemFilter(var58, "rnn.weight_hh_l0");
            var59.ll11III1llI = NbtItemFilter(var58, "rnn.bias_ih_l0");
            var59.IlIlll111lll = NbtItemFilter(var58, "rnn.bias_hh_l0");
            var59.l1Ill111Illllll11lIIII1lll1II = PotionItemFilter(var58, "out.weight")[0];
            var59.I1IIllI1l1lIII1ll = NbtItemFilter(var58, "out.bias")[0];
            var32.I1IIIIII1I11lI1lIIIlIlllIllI[var55] = var59;
            double[] var62 = I1I1lI111lII1(var56.getAsJsonArray("ref_scores"));
            double[] var63 = new double[var59.III11I1I1l1IIlll1IIIlII];

            for (int var64 = 0; var64 < var51.size(); var64++) {
               var63 = var59.II1Il11l111II11IIl(var63, var59.I1lIIII1III1lIlIl1l(I1I1lI111lII1(var51.get(var64).getAsJsonArray())));
               var52 = Math.max(var52, Math.abs(var59.MojangApi(var63) - var62[var64]));
            }
         }

         var44 = String.format(
            "; выбор хода: %range дискр., N %range, lam %.1f, эталон оценок %.2e",
            var32.I1IIIIII1I11lI1lIIIlIlllIllI.length,
            var32.lIIIII111Ill1l11l,
            var32.ll1Ill111I1lI,
            var52
         );
         if (!(var52 <= 0.002)) {
            throw new IOException("ЭТАЛОН ДИСКРИМИНАТОРА НЕ СОШЁЛСЯ" + var44);
         }
      }

      var32.source = var1.get("source").getAsString().replace(',', ';') + (var32.III1II1Il1() ? "+guide" + var32.I1IIIIII1I11lI1lIIIlIlllIllI.length : "");
      var32.lIlIIII11llIllI1lIlIl = var32.lIll1Il1lll111l11l1I1llllI(var1.getAsJsonArray("ref"))
         + var44
         + var33
         + "; модель "
         + var1.get("source").getAsString();
      return var32;
   }

   double II1Il11l111II11IIl(boolean[] var1) {
      int var2 = var1.length - 1;

      for (int var3 = var2; var3 >= 0; var3--) {
         if (var1[var3]) {
            return Math.min(var2 - var3, this.clip);
         }
      }

      return this.clip;
   }

   static double[] I1I1lI111lII1(JsonArray var0) {
      double[] var1 = new double[var0.size()];

      for (int var2 = 0; var2 < var1.length; var2++) {
         var1[var2] = var0.get(var2).getAsDouble();
      }

      return var1;
   }

   static double lI1IlIl1I11II111l11l(double var0) {
      return var0 > 1.0E29 ? Double.NaN : var0;
   }

   static double[][] PotionItemFilter(JsonObject var0, String var1) {
      JsonArray var2 = var0.getAsJsonObject(var1).getAsJsonArray("shape");
      int var3 = var2.get(0).getAsInt();
      int var4 = var2.get(1).getAsInt();
      double[] var5 = NbtItemFilter(var0, var1);
      double[][] var6 = new double[var3][var4];

      for (int var7 = 0; var7 < var3; var7++) {
         System.arraycopy(var5, var7 * var4, var6[var7], 0, var4);
      }

      return var6;
   }

   public int I1IIIlI111IlI11Ill() {
      return (this.l1I1II1l111l1llI11l1I1llII ? 7 : 0) + (this.IlIl1llIlI1I1I1I1 ? 1 : 0);
   }

   public BcCameraNet.IllI1l1l1 ll1I111lllIIlIl1I1l1Il1l1() {
      return new BcCameraNet.IllI1l1l1();
   }

   public double[] IllI1l1l1(double[] var1, double var2, double var4) {
      if (this.l11lllI1l1lllI1 > 0.0 && !(var1[21] <= 0.5)) {
         double var6 = lIIIlI1III1(var1[23]);
         double var8 = lIIIlI1III1(var1[26]);
         double var10 = lIIIlI1III1(var1[27]);
         double var12 = Math.exp(var1[28] * 3.0);
         if (!(Math.abs(var6) < this.I111I1Il1I11)) {
            return new double[]{var2, var4};
         }

         double var14 = Math.max(Math.abs(var6), var12 + this.l11lllI1l1lllI1);
         double var16 = var6 - var2;
         if (Math.abs(var16) > var14) {
            var2 = var6 - Math.signum(var16) * var14;
         }

         double var18 = Math.min(var8 - this.l11lllI1l1lllI1, 0.0);
         double var20 = Math.max(var10 + this.l11lllI1l1lllI1, 0.0);
         var4 = Math.max(var18, Math.min(var20, var4));
         return new double[]{var2, var4};
      } else {
         return new double[]{var2, var4};
      }
   }

   double[] l1I1IlllIlI(double[] var1, double var2, double var4) {
      double[] var6 = this.II1Il11l111II11IIl(var1, var2, var4);

      for (double var10 : var6) {
         if (var10 > -1.0E8) {
            return var6;
         }
      }

      return var1;
   }

   public static final class II1Il11l111II11IIl {
      int[] l1IllIllIIIll;
      int III11I1I1l1IIlll1IIIlII;
      double[][] Illll11Il1lll1II1IIII;
      double[][] II1llI1IIlIIllIIll;
      double[][] I111I1l1lIl1IIl11;
      double[] IIlI1IIII1IIl1ll1lIl;
      double[] ll11III1llI;
      double[] IlIlll111lll;
      double[] l1Ill111Illllll11lIIII1lll1II;
      double I1IIllI1l1lIII1ll;
      private static final int __avt = 23070;

      double[] II1Il11l111II11IIl(double[] var1, double[] var2) {
         if (__avt != 23070) {
            throw new IllegalStateException();
         }

         double[] var3 = BcCameraNet.II1Il11l111II11IIl(this.II1llI1IIlIIllIIll, this.ll11III1llI, var2);
         double[] var4 = BcCameraNet.II1Il11l111II11IIl(this.I111I1l1lIl1IIl11, this.IlIlll111lll, var1);
         double[] var5 = new double[this.III11I1I1l1IIlll1IIIlII];

         for (int var6 = 0; var6 < this.III11I1I1l1IIlll1IIIlII; var6++) {
            double var7 = BcCameraNet.IIIlll111l111(var3[var6] + var4[var6]);
            double var9 = BcCameraNet.IIIlll111l111(var3[this.III11I1I1l1IIlll1IIIlII + var6] + var4[this.III11I1I1l1IIlll1IIIlII + var6]);
            double var11 = Math.tanh(var3[2 * this.III11I1I1l1IIlll1IIIlII + var6] + var7 * var4[2 * this.III11I1I1l1IIlll1IIIlII + var6]);
            var5[var6] = (1.0 - var9) * var11 + var9 * var1[var6];
         }

         return var5;
      }

      double MojangApi(double[] var1) {
         double var2 = this.I1IIllI1l1lIII1ll;

         for (int var4 = 0; var4 < this.III11I1I1l1IIlll1IIIlII; var4++) {
            var2 += this.l1Ill111Illllll11lIIII1lll1II[var4] * var1[var4];
         }

         return var2;
      }

      double[] I1lIIII1III1lIlIl1l(double[] var1) {
         if (__avt != 23070) {
            throw new IllegalStateException();
         }

         double[] var2 = new double[this.l1IllIllIIIll.length];

         for (int var3 = 0; var3 < this.l1IllIllIIIll.length; var3++) {
            var2[var3] = var1[this.l1IllIllIIIll[var3]];
         }

         double[] var5 = BcCameraNet.II1Il11l111II11IIl(this.Illll11Il1lll1II1IIII, this.IIlI1IIII1IIl1ll1lIl, var2);

         for (int var4 = 0; var4 < var5.length; var4++) {
            var5[var4] = BcCameraNet.l1I1IIl111Il1l1l(var5[var4]);
         }

         return var5;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }

   public final class IllI1l1l1 {
      final BcCameraNet.l1lll11l1l[] lII1lI1lII1l = new BcCameraNet.l1lll11l1l[BcCameraNet.this.llllll111I1ll1II1II1IIlIl];
      int n;
      double[][] l1lll1lIII1l11 = new double[BcCameraNet.this.layers][BcCameraNet.this.III11I1I1l1IIlll1IIIlII];
      double lI1IIIl11IlI11I;
      double IIlIl11lllll111l1ll11llIllI1;
      final double[][] I1I1lI1I1III1IIlll111Ill1llI = new double[BcCameraNet.this.I1IIIIII1I11lI1lIIIlIlllIllI.length][];
      double[] ll11l1111lIll;
      double[] lIl1l1IllII1Il1lIlIIl1l;
      double[] l1I1llIlllIlIII1IIll1l1I111I1;
      boolean[] llI1ll11II1l1;
      int IIllllI111I1IIIIll1;
      private static final int __avt = 23070;

      public void I1ll1lIIIlllI11l() {
         this.lI1IIIl11IlI11I = 0.0;
         this.IIlIl11lllll111l1ll11llIllI1 = 0.0;
      }

      public void l1I1IlllIlI(BcCameraNet.l1lll11l1l var1) {
         if (__avt == 23070) {
            this.lII1lI1lII1l[this.n % BcCameraNet.this.llllll111I1ll1II1II1IIlIl] = var1;
            this.n++;
         } else {
            throw new IllegalStateException();
         }
      }

      IllI1l1l1() {
         for (int var2 = 0; var2 < BcCameraNet.this.I1IIIIII1I11lI1lIIIlIlllIllI.length; var2++) {
            this.I1I1lI1I1III1IIlll111Ill1llI[var2] = new double[BcCameraNet.this.I1IIIIII1I11lI1lIIIlIlllIllI[var2].III11I1I1l1IIlll1IIIlII];
         }
      }

      public void IlllIl1lIIlIII1IIIIl11I11I1() {
         for (double[] var4 : this.l1lll1lIII1l11) {
            Arrays.fill(var4, 0.0);
         }

         for (double[] var8 : this.I1I1lI1I1III1IIlll111Ill1llI) {
            Arrays.fill(var8, 0.0);
         }

         this.lI1IIIl11IlI11I = 0.0;
         this.IIlIl11lllll111l1ll11llIllI1 = 0.0;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      BcCameraNet.l1lll11l1l II1Il11I11lIlII1I1l11lIlIIl1l(int var1) {
         if (__avt == 23070) {
            return this.lII1lI1lII1l[(this.n - 1 - var1) % BcCameraNet.this.llllll111I1ll1II1II1IIlIl];
         } else {
            throw new IllegalStateException();
         }
      }

      public int size() {
         return Math.min(this.n, BcCameraNet.this.llllll111I1ll1II1II1IIlIl);
      }
   }

   public static final class l1I1IlllIlI {
      double[][] III11l1l1lIl1;
      double ll1l1lIIIIII1Il1lll1;
      double II11I1I1II1Ill1ll1l11lI1;
      double llIIII1I1I11IIlI1l1ll1lIII11ll;
      double IIlIllllI1lIlll11l;
      double IllIIIII11Il111 = 40.0;
      double Il1I111II11llIIIIl1l1I1I1 = 15.0;
      int ll1lIlllII1l1lI1 = 200;
      public long VoiceManager;
      public long IlIl1I1lIIII1II1I1II1lI1IllIl;
      private static final int __avt = 23070;

      double[] II1Il11l111II11IIl(double[] var1, double[] var2, boolean[] var3, int var4, double[] var5, double var6, double var8) {
         if (__avt != 23070) {
            throw new IllegalStateException();
         }

         double[] var10 = new double[var4];
         double[] var11 = new double[var4];

         for (int var12 = 0; var12 < var4; var12++) {
            var10[var12] = var3[var12] ? var1[var12] : 0.0;
            var11[var12] = var3[var12] ? var2[var12] : 0.0;
         }

         double var41 = var4 > 0 ? var10[var4 - 1] : 0.0;
         double var14 = var4 > 0 ? var11[var4 - 1] : 0.0;
         double var16 = Math.max(-var5[0], var41 - var5[1]);
         double var18 = Math.min(var5[0], var41 + var5[1]);
         double var20 = 0.0;
         double var22 = 0.0;

         for (int var24 = Math.max(0, var4 - 3); var24 < var4; var24++) {
            var20 += var10[var24];
         }

         for (int var46 = Math.max(0, var4 - 19); var46 < var4; var46++) {
            var22 += Math.abs(var10[var46]);
         }

         var16 = Math.max(var16, -var5[2] - var20);
         var18 = Math.min(var18, var5[2] - var20);
         double var47 = Math.max(20.0 * var5[3] - var22, 0.0);
         var16 = Math.max(var16, -var47);
         var18 = Math.min(var18, var47);
         int var26 = Math.max(0, var4 - 199);
         int var27 = 0;
         int var28 = 0;

         for (int var29 = var26; var29 < var4; var29++) {
            if (var3[var29] && Math.abs(var10[var29]) > this.IllIIIII11Il111) {
               var27++;
            }

            boolean var30 = false;

            for (int var31 = 1; var31 <= 3 && var29 - var31 >= var26; var31++) {
               int var32 = var29 - var31;
               if (Math.abs(var10[var29]) > this.Il1I111II11llIIIIl1l1I1I1
                  && Math.abs(var10[var32]) > this.Il1I111II11llIIIIl1l1I1I1
                  && Math.signum(var10[var29]) != Math.signum(var10[var32])
                  && var3[var29]
                  && var3[var32]) {
                  var30 = true;
               }
            }

            if (var30) {
               var28++;
            }
         }

         double var48 = Math.max(
            0.0, Math.min(1.0, (this.II11I1I1II1Ill1ll1l11lI1 - var27) / Math.max(this.II11I1I1II1Ill1ll1l11lI1 - this.ll1l1lIIIIII1Il1lll1, 1.0E-9))
         );
         boolean var49 = var6 > (var27 >= this.ll1l1lIIIIII1Il1lll1 ? var48 : 1.0);
         if (var49) {
            var16 = Math.max(var16, -this.IllIIIII11Il111);
            var18 = Math.min(var18, this.IllIIIII11Il111);
         }

         double var50 = Math.max(
            0.0, Math.min(1.0, (this.IIlIllllI1lIlll11l - var28) / Math.max(this.IIlIllllI1lIlll11l - this.llIIII1I1I11IIlI1l1ll1lIII11ll, 1.0E-9))
         );
         boolean var34 = var8 > (var28 >= this.llIIII1I1I11IIlI1l1ll1lIII11ll ? var50 : 1.0);
         double var35 = 0.0;

         for (int var37 = 0; var37 < Math.min(3, var4); var37++) {
            double var38 = var10[var4 - 1 - var37];
            if (var35 == 0.0 && Math.abs(var38) > this.Il1I111II11llIIIIl1l1I1I1) {
               var35 = Math.signum(var38);
            }
         }

         if (var34 && var35 > 0.0) {
            var16 = Math.max(var16, -this.Il1I111II11llIIIIl1l1I1I1);
         }

         if (var34 && var35 < 0.0) {
            var18 = Math.min(var18, this.Il1I111II11llIIIIl1l1I1I1);
         }

         double var51 = Math.max(-var5[4], var14 - var5[5]);
         double var39 = Math.min(var5[4], var14 + var5[5]);
         if (var16 > var18) {
            var16 = var18 = (var16 + var18) / 2.0;
         }

         if (var51 > var39) {
            var51 = var39 = (var51 + var39) / 2.0;
         }

         return new double[]{var16, var18, var51, var39};
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }

   public static final class l1lll11l1l {
      public double I1IIl1l1I = Double.NaN;
      public double I11IlIIlI11l111lIIlIl1lIl = Double.NaN;
      public double lIlIlI1l11lI1ll1lIll1I = Double.NaN;
      public int Il1IllI1lll1lI11lll1Il;
      public boolean IIIlIIllI1I1lI111I11lIl1lIIl;
      public boolean l1ll1IIlll1ll;
      public boolean l11IIl1Il1l1llIIlIIl11I;
      public double I11II1III11I1lll1l11 = Double.NaN;
      public double lI1llIIIlllllI = Double.NaN;
      public double llIIll11l1l11IIIll = Double.NaN;
      public int ll11lIllIll1I = -1;
      public int lIIllllllI11Ill;
      public boolean II1IllII1l1I;
      public double I1Il1IlIl1llIlIl1Il1l1IlllI;
      public double IIll111111I1lIIIl1III11l;
      public double l1IlllIlI1IIIlll1llI11I1IIII;
      public double IIIIl1lI1l1Il1IIllI1I1lllII;
      public boolean l11lI1ll1IIl = true;
      private static final int __avt = 0;

      private static int __aetherealVaultGate() {
         return 0;
      }
   }
}
