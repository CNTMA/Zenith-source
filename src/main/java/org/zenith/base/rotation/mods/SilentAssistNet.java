package org.zenith.base.rotation.mods;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public final class SilentAssistNet {
   public static final String l1lllI1lI1lllIll1Ill11IlI = "neurotest-assist-silent-v1";
   static final double lIllll1Ill1l11IIllll1l11II = 0.001;
   static final double I1lIl11l1I1IIIl11lIlI = 0.002;
   static final double I1111I1lllIllI11lI11Il1I = 0.002;
   static final double llI1lIl1lIll = 1.62;
   static final double lI11Il1I1lIII1lIlI11 = 1.27;
   static final double I111I1I11I11Il1lll1Illll11l = 0.6;
   static final double I11I11lIlIll1I1 = 1.8;
   static final double Il1II1I1l1IIlllllll = 1.5;
   int III11I1I1l1IIlll1IIIlII;
   int IIlI1lIIII1l1Ill;
   int layers;
   int lI1l1IlllIl;
   int l1l1llIIIlII11ll;
   double IIIl1ll1l1Il1II11Ill1Il1l1I;
   double ll11lI11IIIl1I1lllllIl11I1lI;
   double IlIIIIlIlI;
   double Il1II11lIII11l11Ill11I1I1I;
   boolean Il11l1llIll1Ill1lI1I11l1lIlIl;
   boolean I11IIlIlII;
   int[] llIll11ll1Il11lII1I11;
   BcCameraNet lII11ll111lll1llII1l1I1IlIl1l1;
   double[][] Illll11Il1lll1II1IIII;
   double[][] ll11I11l11I1IlllI1I1;
   double[] IIlI1IIII1IIl1ll1lIl;
   double[] l11l1111I1I11I1Il;
   double[][][] lll1ll11lI11lIIIl11lI;
   double[][][] IIl1l1IlIl;
   double[][] IIIllllllll11lIllll1III1lIIl;
   double[][] I1l1111IlllI;
   public String lIlIIII11llIllI1lIlIl = "";
   public String source = "?";
   private static final int __avt = 23070;

   static double[] II1Il11l111II11IIl(BcCameraNet.l1lll11l1l var0, double var1, double var3) {
      boolean var5 = var0.ll11lIllIll1I >= 0
         && BcCameraNet.Animation(var0.I11II1III11I1lll1l11, var0.lI1llIIIlllllI, var0.llIIll11l1l11IIIll)
         && BcCameraNet.Animation(var0.I1IIl1l1I, var0.I11IlIIlI11l111lIIlIl1lIl, var0.lIlIlI1l11lI1ll1lIll1I);
      if (!var5) {
         return new double[4];
      }

      boolean var6 = (var0.Il1IllI1lll1lI11lll1Il >> 5 & 1) != 0;
      double var7 = var0.I11IlIIlI11l111lIIlIl1lIl + (var6 ? 1.27 : 1.62);
      double var9 = var0.II1IllII1l1I ? 1.5 : 1.8;
      double var11 = var0.I11II1III11I1lll1l11 - var0.I1IIl1l1I;
      double var13 = var0.llIIll11l1l11IIIll - var0.lIlIlI1l11lI1ll1lIll1I;
      double var15 = Math.max(Math.hypot(var11, var13), 0.001);
      double var17 = Math.toDegrees(Math.atan2(-var11, var13));
      double var19 = Double.POSITIVE_INFINITY;
      double var21 = Double.NEGATIVE_INFINITY;

      for (byte var23 = -1; var23 <= 1; var23 += 2) {
         for (byte var24 = -1; var24 <= 1; var24 += 2) {
            double var25 = BcCameraNet.II1Il11l111II11IIl(Math.toDegrees(Math.atan2(-(var11 + var23 * 0.6 / 2.0), var13 + var24 * 0.6 / 2.0)) - var17);
            var19 = Math.min(var19, var25);
            var21 = Math.max(var21, var25);
         }
      }

      boolean var69 = Math.abs(var11) < 0.3 && Math.abs(var13) < 0.3;
      double var70 = var19 + var17;
      double var26 = var21 + var17;
      double var28 = var11 / var15;
      double var30 = var13 / var15;
      double var32 = 0.3 / Math.max(Math.max(Math.abs(var28), Math.abs(var30)), 1.0E-6);
      double var34 = var15 - var32;
      double var36 = var15 + var32;
      double var38 = Math.toRadians(var1);
      double var40 = -Math.sin(var38);
      double var42 = Math.cos(var38);
      double var44 = (var11 - 0.3) / var40;
      double var46 = (var11 + 0.3) / var40;
      double var48 = (var13 - 0.3) / var42;
      double var50 = (var13 + 0.3) / var42;
      double var52 = MojangApi(Math.min(var44, var46), Math.min(var48, var50));
      double var54 = Animation(Math.max(var44, var46), Math.max(var48, var50));
      boolean var56 = Double.isFinite(var52) && Double.isFinite(var54) && var54 >= Math.max(var52, 0.0);
      double var57 = Math.max(var56 ? var52 : var34, 0.001);
      double var59 = Math.max(var56 ? var54 : var36, 0.001);
      double var61 = var7 - (var0.lI1llIIIlllllI + var9);
      double var63 = var7 - var0.lI1llIIIlllllI;
      double var65 = Math.toDegrees(Math.atan(var61 / (var61 < 0.0 ? var57 : var59)));
      double var67 = Math.toDegrees(Math.atan(var63 / (var63 > 0.0 ? var57 : var59)));
      return var57 / Math.max(Math.cos(Math.toRadians(Math.abs(var3))), 0.001) >= 6.0
         ? new double[]{1000.0, -1000.0, 1000.0, -1000.0}
         : new double[]{
            var69 ? -1000.0 : BcCameraNet.II1Il11l111II11IIl(var70 - var1),
            var69 ? 1000.0 : BcCameraNet.II1Il11l111II11IIl(var26 - var1),
            var65 - var3,
            var67 - var3
         };
   }

   public static void main(String[] var0) throws Exception {
      try (InputStream var1 = Files.newInputStream(Path.of(var0[0]))) {
         SilentAssistNet var2 = I1l11IIlIIIll1l1lI1II(var1);
         System.out.println("OK: " + var2.lIlIIII11llIllI1lIlIl);
         SilentAssistNet.II1Il11l111II11IIl var3 = var2.ll11lIl1l1IlI11llI1I1I1llI1I1();
         BcCameraNet.l1lll11l1l var4 = new BcCameraNet.l1lll11l1l();
         long var5 = System.nanoTime();

         for (int var7 = 0; var7 < 2000; var7++) {
            var2.II1Il11l111II11IIl(var3, var4);
            var2.II1Il11l111II11IIl(var3, var4, 0.3, 0.0, true, 0.15, 0.0, 0.0, null);
         }

         System.out.printf("шаг: %.3f мс%n", (System.nanoTime() - var5) / 2000L / 1000000.0);
      }
   }

   public SilentAssistNet.II1Il11l111II11IIl ll11lIl1l1IlI11llI1I1I1llI1I1() {
      if (__avt == 23070) {
         return new SilentAssistNet.II1Il11l111II11IIl();
      } else {
         throw new IllegalStateException();
      }
   }

   public double[] II1Il11l111II11IIl(
      SilentAssistNet.II1Il11l111II11IIl var1,
      BcCameraNet.l1lll11l1l var2,
      double var3,
      double var5,
      boolean var7,
      double var8,
      double var10,
      double var12,
      double[] var14
   ) {
      double[] var15 = this.lII11ll111lll1llII1l1I1IlIl1l1.II1Il11l111II11IIl(var1.ll1IllI11IlIlIl111I1lIl, var8);
      double[] var16 = this.lII11ll111lll1llII1l1I1IlIl1l1.II1Il11l111II11IIl(var1.ll11llI1l1111llIl1I11, var8);
      double[] var17 = II1Il11l111II11IIl(var2, var2.I1Il1IlIl1llIlIl1Il1l1IlllI, var2.IIll111111I1lIIIl1III11l);
      double var18 = lIIl11l111lIIl1ll(var17, 0.0, 0.0);
      double var20 = lIIl11l111lIIl1ll(var17, var1.IllII1IllI1I11I, var1.l1IIIlI11lIllIII);
      double var22 = var15[21];
      double[] var24 = new double[this.IIlI1lIIII1l1Ill];
      System.arraycopy(var15, 0, var24, 0, this.lI1l1IlllIl);
      int var25 = this.lI1l1IlllIl;

      for (int var26 = 0; var26 < this.llIll11ll1Il11lII1I11.length; var26++) {
         var24[var25++] = var16[this.llIll11ll1Il11lII1I11[var26]];
      }

      var24[var25 - 1] = var22 * BcCameraNet.IIIlll111l111(var20 / this.Il1II11lIII11l11Ill11I1I1I);
      var24[var25++] = BcCameraNet.MojangApi(var3 / 10.0, -6.0, 6.0);
      var24[var25++] = BcCameraNet.MojangApi(var5 / 10.0, -6.0, 6.0);
      var24[var25++] = BcCameraNet.asinh(var3 / 0.5) / 4.0;
      var24[var25++] = BcCameraNet.asinh(var5 / 0.5) / 4.0;
      var24[var25++] = var7 ? 1.0 : 0.0;
      var24[var25++] = BcCameraNet.asinh(var1.IllII1IllI1I11I) / 2.0;
      var24[var25++] = BcCameraNet.asinh(var1.l1IIIlI11lIllIII) / 2.0;
      var24[var25++] = var1.IllII1IllI1I11I / 8.0;
      var24[var25++] = var1.l1IIIlI11lIllIII / 8.0;
      var24[var25++] = var22 * BcCameraNet.asinh(var18) / 3.0;
      var24[var25++] = var22 * BcCameraNet.asinh(var20) / 3.0;
      if (var14 != null) {
         System.arraycopy(var24, 0, var14, 0, this.IIlI1lIIII1l1Ill);
      }

      double[] var66 = this.II1Il11l111II11IIl(var1, var24);
      double var27;
      double var29;
      if (this.Il11l1llIll1Ill1lI1I11l1lIlIl) {
         var27 = Math.expm1(this.IIIl1ll1l1Il1II11Ill1Il1l1I * Math.tanh(var66[0]));
         var29 = Math.expm1(this.IIIl1ll1l1Il1II11Ill1Il1l1I * Math.tanh(var66[1]));
      } else {
         var27 = this.IIIl1ll1l1Il1II11Ill1Il1l1I * Math.tanh(var66[0]);
         var29 = this.IIIl1ll1l1Il1II11Ill1Il1l1I * Math.tanh(var66[1]);
      }

      double var31 = var27 * var3 + this.ll11lI11IIIl1I1lllllIl11I1lI * Math.tanh(var66[2]);
      double var33 = var29 * var5 + this.ll11lI11IIIl1I1lllllIl11I1lI * Math.tanh(var66[3]);
      double var35 = var31;
      double var37 = var33;
      var1.I111Il1I1IIlllIIlII1lI1 = var27;
      var1.l11l111ll1IIIIl11Ill111IlI = var20;
      var1.ll111I11II1I1Il1IIIIIlIII1++;
      if (var1.ll111I11II1I1Il1IIIIIlIII1 <= this.l1l1llIIIlII11ll) {
         var1.llll1111IllllI = 0.0;
         var1.l1I1llIlIlll1Il1IIlI = 0.0;
         return new double[]{var10, var12, var35, var37};
      }

      if (!var1.l1Illl1IIl11) {
         var1.l1Illl1IIl11 = true;
         var1.ll1l1IlIII11l11IIIIIlII111ll = var2.I1Il1IlIl1llIlIl1Il1l1IlllI;
         var1.Il1l11ll1llll11I11IIl1lI1Il = var2.IIll111111I1lIIIl1III11l;
         var1.IllII1IllI1I11I = 0.0;
         var1.l1IIIlI11lIllIII = 0.0;
         var1.lI1IIIl11IlI11I = 0.0;
         var1.IIlIl11lllll111l1ll11llIllI1 = 0.0;
      }

      if (!var7) {
         var31 = 0.0;
         var33 = 0.0;
      }

      var31 = BcCameraNet.MojangApi(var1.IllII1IllI1I11I + var31, -this.IlIIIIlIlI, this.IlIIIIlIlI) - var1.IllII1IllI1I11I;
      var33 = BcCameraNet.MojangApi(var1.l1IIIlI11lIllIII + var33, -this.IlIIIIlIlI, this.IlIIIIlIlI) - var1.l1IIIlI11lIllIII;
      double var39 = var1.lI1IIIl11IlI11I + var3 + var31;
      double var41 = var1.IIlIl11lllll111l1ll11llIllI1 + var5 + var33;
      var1.IIII1l111III111llI1 = var39;
      var1.I1II1lII1111IIlII1lIIIl11 = var41;
      double var43 = Math.rint(var39 / var8) * var8;
      double var45 = Math.rint(var41 / var8) * var8;
      if (this.I11IIlIlII) {
         var43 = lIll1Il1lll111l11l1I1llllI(var43, var3, var8);
         var45 = lIll1Il1lll111l11l1I1llllI(var45, var5, var8);
      }

      double var47;
      double var49;
      if (var7) {
         var1.lI1IIIl11IlI11I = var39 - var43;
         var1.IIlIl11lllll111l1ll11llIllI1 = var41 - var45;
         var47 = var43;
         var49 = var45;
      } else {
         var47 = BcCameraNet.II1Il11l111II11IIl(var10 - var2.I1Il1IlIl1llIlIl1Il1l1IlllI);
         var49 = var12 - var2.IIll111111I1lIIIl1III11l;
      }

      double var51 = var1.ll1l1IlIII11l11IIIIIlII111ll + var47;
      double var53 = BcCameraNet.MojangApi(var1.Il1l11ll1llll11I11IIl1lI1Il + var49, -90.0, 90.0);
      var1.IIllIlIIIIIl11IllIl1111I1 = var51 - var1.ll1l1IlIII11l11IIIIIlII111ll;
      var1.lII1I1Il1IIIlIll11Il111I1l = var53 - var1.Il1l11ll1llll11I11IIl1lI1Il;
      var1.I1lIIlII1111lI1IlI1ll1l1II1 = var7;
      var1.ll1l1IlIII11l11IIIIIlII111ll = var51;
      var1.Il1l11ll1llll11I11IIl1lI1Il = var53;
      var1.IllII1IllI1I11I = BcCameraNet.II1Il11l111II11IIl(var51 - var10);
      var1.l1IIIlI11lIllIII = var53 - var12;
      var1.llll1111IllllI = var31;
      var1.l1I1llIlIlll1Il1IIlI = var33;
      return new double[]{var51, var53, var35, var37};
   }

   String lIll1Il1lll111l11l1I1llllI(JsonArray var1) throws IOException {
      double var2 = 0.0;
      double var4 = 0.0;
      double var6 = 0.0;
      double var8 = 0.0;
      int var10 = 0;
      int var11 = -1;
      int var12 = 0;
      String var13 = "";

      for (JsonElement var15 : var1) {
         var11++;
         JsonObject var16 = var15.getAsJsonObject();
         double var17 = var16.get("grid").getAsDouble();
         double[] var19 = BcCameraNet.I1I1lI111lII1(var16.getAsJsonArray("yaw"));
         double[] var20 = BcCameraNet.I1I1lI111lII1(var16.getAsJsonArray("pitch"));
         double[] var21 = BcCameraNet.I1I1lI111lII1(var16.getAsJsonArray("my"));
         double[] var22 = BcCameraNet.I1I1lI111lII1(var16.getAsJsonArray("mode"));
         double[] var23 = BcCameraNet.I1I1lI111lII1(var16.getAsJsonArray("ok"));
         double[] var24 = BcCameraNet.I1I1lI111lII1(var16.getAsJsonArray("s_yaw"));
         double[] var25 = BcCameraNet.I1I1lI111lII1(var16.getAsJsonArray("s_pitch"));
         JsonObject var26 = var16.getAsJsonObject("rec");
         JsonArray var27 = var26.getAsJsonArray("pos");
         JsonArray var28 = var26.getAsJsonArray("tgt");
         double[] var29 = BcCameraNet.I1I1lI111lII1(var26.getAsJsonArray("keys"));
         double[] var30 = BcCameraNet.I1I1lI111lII1(var26.getAsJsonArray("attack"));
         double[] var31 = BcCameraNet.I1I1lI111lII1(var26.getAsJsonArray("tgt_id"));
         double[] var32 = BcCameraNet.I1I1lI111lII1(var26.getAsJsonArray("n_cand"));
         double[] var33 = BcCameraNet.I1I1lI111lII1(var26.getAsJsonArray("tgt_sneak"));
         double[] var34 = BcCameraNet.I1I1lI111lII1(var26.getAsJsonArray("on_ground"));
         double[] var35 = BcCameraNet.I1I1lI111lII1(var26.getAsJsonArray("hcoll"));
         JsonArray var36 = var16.getAsJsonArray("x");
         JsonArray var37 = var16.getAsJsonArray("range");
         int var38 = var16.get("start").getAsInt();
         SilentAssistNet.II1Il11l111II11IIl var39 = this.ll11lIl1l1IlI11llI1I1I1llI1I1();
         double[] var40 = new double[this.IIlI1lIIII1l1Ill];

         for (int var41 = 1; var41 < var19.length; var41++) {
            int var42 = var41 - 1;
            BcCameraNet.l1lll11l1l var43 = new BcCameraNet.l1lll11l1l();
            JsonArray var44 = var27.get(var42).getAsJsonArray();
            JsonArray var45 = var28.get(var42).getAsJsonArray();
            var43.I1IIl1l1I = BcCameraNet.lI1IlIl1I11II111l11l(var44.get(0).getAsDouble());
            var43.I11IlIIlI11l111lIIlIl1lIl = BcCameraNet.lI1IlIl1I11II111l11l(var44.get(1).getAsDouble());
            var43.lIlIlI1l11lI1ll1lIll1I = BcCameraNet.lI1IlIl1I11II111l11l(var44.get(2).getAsDouble());
            var43.I11II1III11I1lll1l11 = BcCameraNet.lI1IlIl1I11II111l11l(var45.get(0).getAsDouble());
            var43.lI1llIIIlllllI = BcCameraNet.lI1IlIl1I11II111l11l(var45.get(1).getAsDouble());
            var43.llIIll11l1l11IIIll = BcCameraNet.lI1IlIl1I11II111l11l(var45.get(2).getAsDouble());
            var43.Il1IllI1lll1lI11lll1Il = (int)var29[var42];
            var43.l11IIl1Il1l1llIIlIIl11I = var30[var42] > 0.0;
            var43.ll11lIllIll1I = (int)var31[var42];
            var43.lIIllllllI11Ill = (int)var32[var42];
            var43.II1IllII1l1I = var33[var42] > 0.0;
            var43.IIIlIIllI1I1lI111I11lIl1lIIl = var34[var42] > 0.0;
            var43.l1ll1IIlll1ll = var35[var42] > 0.0;
            var43.I1Il1IlIl1llIlIl1Il1l1IlllI = var19[var42];
            var43.IIll111111I1lIIIl1III11l = var20[var42];
            var43.l1IlllIlI1IIIlll1llI11I1IIII = var21[var42];
            var43.IIIIl1lI1l1Il1IIllI1I1lllII = var22[var42];
            var43.l11lI1ll1IIl = var23[var42] > 0.0;
            this.II1Il11l111II11IIl(var39, var43);
            if (var41 >= var38) {
               double[] var46 = this.II1Il11l111II11IIl(var39, var43, var21[var41], var22[var41], var23[var41] > 0.0, var17, var19[var41], var20[var41], var40);
               double[] var47 = BcCameraNet.I1I1lI111lII1(var36.get(var41 - var38).getAsJsonArray());

               for (int var48 = 0; var48 < this.IIlI1lIIII1l1Ill; var48++) {
                  var2 = Math.max(var2, Math.abs(var40[var48] - var47[var48]));
               }

               double[] var56 = BcCameraNet.I1I1lI111lII1(var37.get(var41 - var38).getAsJsonArray());
               var4 = Math.max(var4, Math.max(Math.abs(var46[2] - var56[0]), Math.abs(var46[3] - var56[1])));
               double var49 = BcCameraNet.II1Il11l111II11IIl(var46[0] - var24[var41]);
               double var51 = var46[1] - var25[var41];
               double var53 = Math.max(Math.abs(var49), Math.abs(var51));
               if (var53 > 1.0E-6 && I1I1lI111lII1(var49, var39.IIII1l111III111llI1, var17) && I1I1lI111lII1(var51, var39.I1II1lII1111IIlII1lIIIl11, var17)) {
                  var12++;
                  var39.lI1IIIl11IlI11I += var49;
                  var39.IIlIl11lllll111l1ll11llIllI1 += var51;
                  var39.ll1l1IlIII11l11IIIIIlII111ll -= var49;
                  var39.Il1l11ll1llll11I11IIl1lI1Il -= var51;
                  var39.IIllIlIIIIIl11IllIl1111I1 -= var49;
                  var39.lII1I1Il1IIIlIll11Il111I1l -= var51;
                  var39.IllII1IllI1I11I = BcCameraNet.II1Il11l111II11IIl(var39.ll1l1IlIII11l11IIIIIlII111ll - var19[var41]);
                  var39.l1IIIlI11lIllIII = var39.Il1l11ll1llll11I11IIl1lI1Il - var20[var41];
                  var53 = 0.0;
               }

               if (var53 > 1.0E-6 && var13.isEmpty()) {
                  var13 = String.format(
                     "; первое расхождение камеры: кусок %range, тик %range (ход человека %.4f %.4f, решётка %.4f, выход %.5f %.5f / эталон %.5f %.5f)",
                     var11,
                     var41,
                     var21[var41],
                     var22[var41],
                     var17,
                     var46[2],
                     var46[3],
                     var56[0],
                     var56[1]
                  );
               }

               var6 = Math.max(var6, var53);
               var8 = Math.max(var8, Math.max(Math.abs(var39.IllII1IllI1I11I), Math.abs(var39.l1IIIlI11lIllIII)));
               var10++;
            }
         }
      }

      String var55 = String.format(
            "эталон: %range тиков, вход макс. расхождение %.2e, выход %.2e, отправленная камера %.2e°, перескоков у границы округления %range, |o| макс %.2f°",
            var10,
            var2,
            var4,
            var6,
            var12,
            var8
         )
         + var13;
      if (var2 <= 0.001 && var4 <= 0.002 && var6 <= 0.002 && var12 <= Math.max(3, var10 / 100)) {
         return var55;
      } else {
         throw new IOException("ЭТАЛОН НЕ СОШЁЛСЯ — " + var55);
      }
   }

   static BcCameraNet.l1lll11l1l IllI1l1l1(BcCameraNet.l1lll11l1l var0) {
      BcCameraNet.l1lll11l1l var1 = new BcCameraNet.l1lll11l1l();
      var1.I1IIl1l1I = var0.I1IIl1l1I;
      var1.I11IlIIlI11l111lIIlIl1lIl = var0.I11IlIIlI11l111lIIlIl1lIl;
      var1.lIlIlI1l11lI1ll1lIll1I = var0.lIlIlI1l11lI1ll1lIll1I;
      var1.Il1IllI1lll1lI11lll1Il = var0.Il1IllI1lll1lI11lll1Il;
      var1.IIIlIIllI1I1lI111I11lIl1lIIl = var0.IIIlIIllI1I1lI111I11lIl1lIIl;
      var1.l1ll1IIlll1ll = var0.l1ll1IIlll1ll;
      var1.l11IIl1Il1l1llIIlIIl11I = var0.l11IIl1Il1l1llIIlIIl11I;
      var1.I11II1III11I1lll1l11 = var0.I11II1III11I1lll1l11;
      var1.lI1llIIIlllllI = var0.lI1llIIIlllllI;
      var1.llIIll11l1l11IIIll = var0.llIIll11l1l11IIIll;
      var1.ll11lIllIll1I = var0.ll11lIllIll1I;
      var1.lIIllllllI11Ill = var0.lIIllllllI11Ill;
      var1.II1IllII1l1I = var0.II1IllII1l1I;
      var1.I1Il1IlIl1llIlIl1Il1l1IlllI = var0.I1Il1IlIl1llIlIl1Il1l1IlllI;
      var1.IIll111111I1lIIIl1III11l = var0.IIll111111I1lIIIl1III11l;
      var1.l1IlllIlI1IIIlll1llI11I1IIII = var0.l1IlllIlI1IIIlll1llI11I1IIII;
      var1.IIIIl1lI1l1Il1IIllI1I1lllII = var0.IIIIl1lI1l1Il1IIllI1I1lllII;
      var1.l11lI1ll1IIl = var0.l11lI1ll1IIl;
      return var1;
   }

   static double Animation(double var0, double var2) {
      return Double.isNaN(var0) ? var2 : (Double.isNaN(var2) ? var0 : Math.min(var0, var2));
   }

   static double lIll1Il1lll111l11l1I1llllI(double var0, double var2, double var4) {
      if (var2 == 0.0) {
         return 0.0;
      } else {
         return var0 != 0.0 && Math.signum(var0) == Math.signum(var2) ? var0 : Math.signum(var2) * var4;
      }
   }

   public void II1Il11l111II11IIl(SilentAssistNet.II1Il11l111II11IIl var1, BcCameraNet.l1lll11l1l var2) {
      var1.ll1IllI11IlIlIl111I1lIl.l1I1IlllIlI(var2);
      BcCameraNet.l1lll11l1l var3 = IllI1l1l1(var2);
      if (var1.l1Illl1IIl11) {
         var3.I1Il1IlIl1llIlIl1Il1l1IlllI = var1.ll1l1IlIII11l11IIIIIlII111ll;
         var3.IIll111111I1lIIIl1III11l = var1.Il1l11ll1llll11I11IIl1lI1Il;
         var3.l1IlllIlI1IIIlll1llI11I1IIII = var1.IIllIlIIIIIl11IllIl1111I1;
         var3.IIIIl1lI1l1Il1IIllI1I1lllII = var1.lII1I1Il1IIIlIll11Il111I1l;
         var3.l11lI1ll1IIl = var1.I1lIIlII1111lI1IlI1ll1l1II1;
      }

      var1.ll11llI1l1111llIl1I11.l1I1IlllIlI(var3);
   }

   static double lIIl11l111lIIl1ll(double[] var0, double var1, double var3) {
      return Math.min(Math.min(var1 - var0[0], var0[1] - var1), Math.min(var3 - var0[2], var0[3] - var3));
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   double[] II1Il11l111II11IIl(SilentAssistNet.II1Il11l111II11IIl var1, double[] var2) {
      double[] var3 = BcCameraNet.II1Il11l111II11IIl(this.Illll11Il1lll1II1IIII, this.IIlI1IIII1IIl1ll1lIl, var2);

      for (int var4 = 0; var4 < var3.length; var4++) {
         var3[var4] = BcCameraNet.l1I1IIl111Il1l1l(var3[var4]);
      }

      for (int var16 = 0; var16 < this.layers; var16++) {
         double[] var5 = var1.l1lll1lIII1l11[var16];
         double[] var6 = BcCameraNet.II1Il11l111II11IIl(this.lll1ll11lI11lIIIl11lI[var16], this.IIIllllllll11lIllll1III1lIIl[var16], var3);
         double[] var7 = BcCameraNet.II1Il11l111II11IIl(this.IIl1l1IlIl[var16], this.I1l1111IlllI[var16], var5);
         double[] var8 = new double[this.III11I1I1l1IIlll1IIIlII];

         for (int var9 = 0; var9 < this.III11I1I1l1IIlll1IIIlII; var9++) {
            double var10 = BcCameraNet.IIIlll111l111(var6[var9] + var7[var9]);
            double var12 = BcCameraNet.IIIlll111l111(var6[this.III11I1I1l1IIlll1IIIlII + var9] + var7[this.III11I1I1l1IIlll1IIIlII + var9]);
            double var14 = Math.tanh(var6[2 * this.III11I1I1l1IIlll1IIIlII + var9] + var10 * var7[2 * this.III11I1I1l1IIlll1IIIlII + var9]);
            var8[var9] = (1.0 - var12) * var14 + var12 * var5[var9];
         }

         var1.l1lll1lIII1l11[var16] = var8;
         var3 = var8;
      }

      return BcCameraNet.II1Il11l111II11IIl(this.ll11I11l11I1IlllI1I1, this.l11l1111I1I11I1Il, var3);
   }

   public static SilentAssistNet I1l11IIlIIIll1l1lI1II(InputStream var0) throws IOException {
      InputStreamReader var2 = new InputStreamReader(var0, StandardCharsets.UTF_8);

      JsonObject var1;
      try {
         var1 = JsonParser.parseReader(var2).getAsJsonObject();
      } catch (Throwable var7) {
         try {
            var2.close();
         } catch (Throwable var6) {
            var7.addSuppressed(var6);
         }

         throw var7;
      }

      var2.close();
      if (!"neurotest-assist-silent-v1".equals(var1.get("format").getAsString())) {
         throw new IOException("формат " + var1.get("format").getAsString() + ", ожидался neurotest-assist-silent-v1");
      }

      SilentAssistNet var8 = new SilentAssistNet();
      var8.III11I1I1l1IIlll1IIIlII = var1.get("h").getAsInt();
      var8.IIlI1lIIII1l1Ill = var1.get("nin").getAsInt();
      var8.layers = var1.get("layers").getAsInt();
      var8.lI1l1IlllIl = var1.get("nf").getAsInt();
      var8.l1l1llIIIlII11ll = var1.get("warm").getAsInt();
      var8.IIIl1ll1l1Il1II11Ill1Il1l1I = var1.get("alpha").getAsDouble();
      var8.ll11lI11IIIl1I1lllllIl11I1lI = var1.get("beta").getAsDouble();
      var8.IlIIIIlIlI = var1.get("omax").getAsDouble();
      var8.Il1II11lIII11l11Ill11I1I1I = var1.get("tau_in").getAsDouble();
      var8.Il11l1llIll1Ill1lI1I11l1lIlIl = "log".equals(var1.get("mode").getAsString());
      var8.I11IIlIlII = var1.get("keep").getAsBoolean();
      double[] var3 = BcCameraNet.I1I1lI111lII1(var1.getAsJsonArray("sent_idx"));
      var8.llIll11ll1Il11lII1I11 = new int[var3.length];

      for (int var4 = 0; var4 < var3.length; var4++) {
         var8.llIll11ll1Il11lII1I11[var4] = (int)var3[var4];
      }

      if (var8.IIlI1lIIII1l1Ill != var8.lI1l1IlllIl + var8.llIll11ll1Il11lII1I11.length + 11) {
         throw new IOException("вход сети " + var8.IIlI1lIIII1l1Ill + " не совпадает с раскладкой");
      }

      var8.lII11ll111lll1llII1l1I1IlIl1l1 = BcCameraNet.l1I1IlllIlI(var8.lI1l1IlllIl, var1.get("clip").getAsInt(), var1.get("window").getAsInt());
      JsonObject var9 = var1.getAsJsonObject("weights");
      var8.Illll11Il1lll1II1IIII = BcCameraNet.PotionItemFilter(var9, "inp.weight");
      var8.IIlI1IIII1IIl1ll1lIl = BcCameraNet.NbtItemFilter(var9, "inp.bias");
      var8.lll1ll11lI11lIIIl11lI = new double[var8.layers][][];
      var8.IIl1l1IlIl = new double[var8.layers][][];
      var8.IIIllllllll11lIllll1III1lIIl = new double[var8.layers][];
      var8.I1l1111IlllI = new double[var8.layers][];

      for (int var5 = 0; var5 < var8.layers; var5++) {
         var8.lll1ll11lI11lIIIl11lI[var5] = BcCameraNet.PotionItemFilter(var9, "rnn.weight_ih_l" + var5);
         var8.IIl1l1IlIl[var5] = BcCameraNet.PotionItemFilter(var9, "rnn.weight_hh_l" + var5);
         var8.IIIllllllll11lIllll1III1lIIl[var5] = BcCameraNet.NbtItemFilter(var9, "rnn.bias_ih_l" + var5);
         var8.I1l1111IlllI[var5] = BcCameraNet.NbtItemFilter(var9, "rnn.bias_hh_l" + var5);
      }

      var8.ll11I11l11I1IlllI1I1 = BcCameraNet.PotionItemFilter(var9, "head.weight");
      var8.l11l1111I1I11I1Il = BcCameraNet.NbtItemFilter(var9, "head.bias");
      var8.source = var1.get("source").getAsString().replace(',', ';');
      var8.lIlIIII11llIllI1lIlIl = var8.lIll1Il1lll111l11l1I1llllI(var1.getAsJsonArray("ref")) + "; модель " + var1.get("source").getAsString();
      return var8;
   }

   static double MojangApi(double var0, double var2) {
      if (__avt == 23070) {
         return Double.isNaN(var0) ? var2 : (Double.isNaN(var2) ? var0 : Math.max(var0, var2));
      } else {
         throw new IllegalStateException();
      }
   }

   static boolean I1I1lI111lII1(double var0, double var2, double var4) {
      if (Math.abs(var0) <= 1.0E-6) {
         return true;
      }

      double var6 = var2 / var4 - Math.floor(var2 / var4);
      return Math.abs(Math.abs(var0) - var4) <= 1.0E-6 && Math.abs(var6 - 0.5) < 0.001;
   }

   public final class II1Il11l111II11IIl {
      final BcCameraNet.IllI1l1l1 ll1IllI11IlIlIl111I1lIl = SilentAssistNet.this.lII11ll111lll1llII1l1I1IlIl1l1.ll1I111lllIIlIl1I1l1Il1l1();
      final BcCameraNet.IllI1l1l1 ll11llI1l1111llIl1I11 = SilentAssistNet.this.lII11ll111lll1llII1l1I1IlIl1l1.ll1I111lllIIlIl1I1l1Il1l1();
      double[][] l1lll1lIII1l11 = new double[SilentAssistNet.this.layers][SilentAssistNet.this.III11I1I1l1IIlll1IIIlII];
      int ll111I11II1I1Il1IIIIIlIII1;
      boolean l1Illl1IIl11;
      double ll1l1IlIII11l11IIIIIlII111ll;
      double Il1l11ll1llll11I11IIl1lI1Il;
      double IllII1IllI1I11I;
      double l1IIIlI11lIllIII;
      double lI1IIIl11IlI11I;
      double IIlIl11lllll111l1ll11llIllI1;
      double IIllIlIIIIIl11IllIl1111I1;
      double lII1I1Il1IIIlIll11Il111I1l;
      boolean I1lIIlII1111lI1IlI1ll1l1II1;
      public double I111Il1I1IIlllIIlII1lI1;
      public double llll1111IllllI;
      public double l1I1llIlIlll1Il1IIlI;
      public double l11l111ll1IIIIl11Ill111IlI = Double.NaN;
      double IIII1l111III111llI1;
      double I1II1lII1111IIlII1lIIIl11;
      private static final int __avt = 23070;

      public void In111I(SilentAssistNet var1) {
      }

      public double lIIII1l11III11ll() {
         if (__avt == 23070) {
            return this.IllII1IllI1I11I;
         } else {
            throw new IllegalStateException();
         }
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public double Ill1IlII1111l1l1lIIllI1lI() {
         if (__avt == 23070) {
            return this.l1IIIlI11lIllIII;
         } else {
            throw new IllegalStateException();
         }
      }

      public boolean I1IlIllllI1Il1II1I1ll() {
         return this.l1Illl1IIl11;
      }
   }
}
