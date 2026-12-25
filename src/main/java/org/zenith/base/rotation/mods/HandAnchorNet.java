package org.zenith.base.rotation.mods;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Random;

public final class HandAnchorNet {
   public static final String IlIlIllII11Il1IIIl1 = "neurotest-hand-anchor-v1";
   static final double I1lII1lII11lIll1lIlI = 0.002;
   int I11Il1lIIllI11lII1l;
   int IIl11IIll1II11lI1lI1Il;
   int I1Il1IIIlIllIlI;
   int IIlI1lIIII1l1Ill;
   int III11I1I1l1IIlll1IIIlII;
   int lIlI11l11Il111IlIIll11;
   int IlIl1IIl11llI;
   int l11l1IllI111IIIII;
   double[] Ill1l1I1llllII11ll11III;
   double llI1Il111l11l1IlI;
   boolean I1IIl11I1IlI11lI11;
   double llI1l1I1l1IllIlI1II1III1;
   double l111l1l1ll1l1lII11lIIllIl1lll;
   double IIl1l1lI1I1I;
   double l11lIIl11IIllll1Il;
   public String source = "?";
   public String lIlIIII11llIllI1lIlIl = "";
   double[][] Illll11Il1lll1II1IIII;
   double[][] II1llI1IIlIIllIIll;
   double[][] I111I1l1lIl1IIl11;
   double[][] lII11I1III1IllI11I1l1IllI;
   double[][] IIllI1I1;
   double[][] l1lII1Ill;
   double[][] I1III1llI1ll1ll1lll11;
   double[][] I1IlllIlI11IIIIII;
   double[][] Il111ll11lI1IlIlII1l1I1I1111I;
   double[][] lIIlIlIl1IIIlI1I11I1lIIll1lI;
   double[][] IlIlIl1I1l1Il;
   double[][] IlIIII1I11;
   double[][] llll1l1IIlIIII11Ill11;
   double[][] l111lllI1Il11Il1llI11lII11;
   double[] IIlI1IIII1IIl1ll1lIl;
   double[] ll11III1llI;
   double[] IlIlll111lll;
   double[] llIlIIlll1llI11Ill1llIll;
   double[] lll11lIll;
   double[] llIIIl1Ill;
   double[] lI11lIl1Ill1I1Ill1Ill1I;
   double[] I1l11I1Illl1II1ll1l1I;
   double[] IllIlll1l1llll1I11lI;
   double[] l1Il11l11llI1I1;
   double[] llI11I1ll1lI11IIII1lIl;
   boolean l1IIlIllIIllI1ll1Ill11I11IlIl;
   double l1IlIIl1I11111l1lII;
   double l11IlIlllIll11Il;
   double II11III1I1I1Il11lIII1llIIII;
   double lIll1l1lI1l1IIllIlllllII111;
   double ll11lI1II111I1l;
   double I1l11l1llI;
   double llll1111IlIlII11l1lII11ll;
   double IIlIIlI1lI1l1I1I1II11I1II11I;
   boolean llllII1l1I11IlII1I1l11;
   double lII1IIIl11;
   double l111IIll1IlIll1IlIl;
   private static final int __avt = 23070;

   public static HandAnchorNet l1IIl11lI(InputStream var0) throws IOException {
      InputStreamReader var2 = new InputStreamReader(var0, StandardCharsets.UTF_8);

      JsonObject var1;
      try {
         var1 = JsonParser.parseReader(var2).getAsJsonObject();
      } catch (Throwable var17) {
         try {
            var2.close();
         } catch (Throwable var16) {
            var17.addSuppressed(var16);
         }

         throw var17;
      }

      var2.close();
      if (!"neurotest-hand-anchor-v1".equals(var1.get("format").getAsString())) {
         throw new IOException("формат " + var1.get("format").getAsString() + ", ожидался neurotest-hand-anchor-v1");
      }

      HandAnchorNet var18 = new HandAnchorNet();
      var18.I11Il1lIIllI11lII1l = var1.get("K").getAsInt();
      var18.IIl11IIll1II11lI1lI1Il = var1.get("H").getAsInt();
      var18.I1Il1IIIlIllIlI = var1.get("DZ").getAsInt();
      var18.IIlI1lIIII1l1Ill = var1.get("nin").getAsInt();
      var18.III11I1I1l1IIlll1IIIlII = var1.get("h").getAsInt();
      var18.lIlI11l11Il111IlIIll11 = var1.get("nb").getAsInt();
      var18.IlIl1IIl11llI = var1.get("nsub").getAsInt();
      var18.l11l1IllI111IIIII = var1.get("ncls").getAsInt();
      var18.Ill1l1I1llllII11ll11III = BcCameraNet.I1I1lI111lII1(var1.getAsJsonArray("edges"));
      var18.llI1Il111l11l1IlI = var1.get("ex").getAsDouble();
      var18.I1IIl11I1IlI11lI11 = var1.get("vert").getAsBoolean();
      var18.llI1l1I1l1IllIlI1II1III1 = var1.get("eye").getAsDouble();
      var18.l111l1l1ll1l1lII11lIIllIl1lll = var1.get("eye_sneak").getAsDouble();
      var18.IIl1l1lI1I1I = var1.get("tgt_h").getAsDouble();
      var18.l11lIIl11IIllll1Il = var1.get("tgt_h_sneak").getAsDouble();
      if (4 + var18.I11Il1lIIllI11lII1l + 2 + var18.I1Il1IIIlIllIlI + 4 != var18.IIlI1lIIII1l1Ill) {
         throw new IOException("вход руки " + var18.IIlI1lIIII1l1Ill + " не сходится с K " + var18.I11Il1lIIllI11lII1l + ", DZ " + var18.I1Il1IIIlIllIlI);
      }

      JsonObject var3 = var1.getAsJsonObject("weights");
      var18.Illll11Il1lll1II1IIII = BcCameraNet.PotionItemFilter(var3, "inp.0.weight");
      var18.IIlI1IIII1IIl1ll1lIl = BcCameraNet.NbtItemFilter(var3, "inp.0.bias");
      var18.II1llI1IIlIIllIIll = BcCameraNet.PotionItemFilter(var3, "gru.weight_ih_l0");
      var18.I111I1l1lIl1IIl11 = BcCameraNet.PotionItemFilter(var3, "gru.weight_hh_l0");
      var18.ll11III1llI = BcCameraNet.NbtItemFilter(var3, "gru.bias_ih_l0");
      var18.IlIlll111lll = BcCameraNet.NbtItemFilter(var3, "gru.bias_hh_l0");
      var18.lII11I1III1IllI11I1l1IllI = BcCameraNet.PotionItemFilter(var3, "yaw.0.weight");
      var18.llIlIIlll1llI11Ill1llIll = BcCameraNet.NbtItemFilter(var3, "yaw.0.bias");
      var18.IIllI1I1 = BcCameraNet.PotionItemFilter(var3, "yaw.2.weight");
      var18.lll11lIll = BcCameraNet.NbtItemFilter(var3, "yaw.2.bias");
      var18.l1lII1Ill = BcCameraNet.PotionItemFilter(var3, "yemb.weight");
      var18.I1III1llI1ll1ll1lll11 = BcCameraNet.PotionItemFilter(var3, "ysub.0.weight");
      var18.llIIIl1Ill = BcCameraNet.NbtItemFilter(var3, "ysub.0.bias");
      var18.I1IlllIlI11IIIIII = BcCameraNet.PotionItemFilter(var3, "ysub.2.weight");
      var18.lI11lIl1Ill1I1Ill1Ill1I = BcCameraNet.NbtItemFilter(var3, "ysub.2.bias");
      var18.Il111ll11lI1IlIlII1l1I1I1111I = BcCameraNet.PotionItemFilter(var3, "ysemb.weight");
      var18.lIIlIlIl1IIIlI1I11I1lIIll1lI = BcCameraNet.PotionItemFilter(var3, "pitch.0.weight");
      var18.I1l11I1Illl1II1ll1l1I = BcCameraNet.NbtItemFilter(var3, "pitch.0.bias");
      var18.IlIlIl1I1l1Il = BcCameraNet.PotionItemFilter(var3, "pitch.2.weight");
      var18.IllIlll1l1llll1I11lI = BcCameraNet.NbtItemFilter(var3, "pitch.2.bias");
      var18.IlIIII1I11 = BcCameraNet.PotionItemFilter(var3, "pcemb.weight");
      var18.llll1l1IIlIIII11Ill11 = BcCameraNet.PotionItemFilter(var3, "psub.0.weight");
      var18.l1Il11l11llI1I1 = BcCameraNet.NbtItemFilter(var3, "psub.0.bias");
      var18.l111lllI1Il11Il1llI11lII11 = BcCameraNet.PotionItemFilter(var3, "psub.2.weight");
      var18.llI11I1ll1lI11IIII1lIl = BcCameraNet.NbtItemFilter(var3, "psub.2.bias");
      String var4 = "";
      if (var1.has("governor") && var1.get("governor").isJsonObject()) {
         JsonObject var5 = var1.getAsJsonObject("governor");
         var18.l1IIlIllIIllI1ll1Ill11I11IlIl = true;
         var18.l1IlIIl1I11111l1lII = var5.get("ay").getAsDouble();
         var18.l11IlIlllIll11Il = var5.get("ap").getAsDouble();
         var18.II11III1I1I1Il11lIII1llIIII = var5.get("vy").getAsDouble();
         var18.lIll1l1lI1l1IIllIlllllII111 = var5.get("vp").getAsDouble();
         var18.ll11lI1II111I1l = var5.get("e0").getAsDouble();
         var18.I1l11l1llI = var5.get("e1").getAsDouble();
         var18.llll1111IlIlII11l1lII11ll = var5.get("vmin").getAsDouble();
         var18.IIlIIlI1lI1l1I1I1II11I1II11I = var5.get("tau").getAsDouble();
         JsonObject var6 = var5.getAsJsonObject("ref");
         double[][] var7 = lIIIlI1III1(var6.getAsJsonArray("real"));
         double[][] var8 = lIIIlI1III1(var6.getAsJsonArray("want"));
         double[][] var9 = lIIIlI1III1(var6.getAsJsonArray("out"));
         HandAnchorNet.II1Il11l111II11IIl var10 = var18.IlllIIl1l1();
         double var11 = 0.0;

         for (int var13 = 0; var13 < var7.length; var13++) {
            var18.l1I1IlllIlI(var10, var7[var13]);
            double[] var14 = var18.II1Il11l111II11IIl(var10, var8[var13][0], var8[var13][1]);
            var11 = Math.max(var11, Math.max(Math.abs(var14[0] - var9[var13][0]), Math.abs(var14[1] - var9[var13][1])));
         }

         if (!(var11 < 1.0E-9)) {
            throw new IOException("эталон мышц не сошёлся: " + var11);
         }

         var4 = var4
            + String.format(
               "; мышцы: ускорение %.0f/%.0f°, скорость %.0f/%.0f°, усталость %.0f->%.0f °/тик до %.0f° (эталон %.1e)",
               var18.l1IlIIl1I11111l1lII,
               var18.l11IlIlllIll11Il,
               var18.II11III1I1I1Il11lIII1llIIII,
               var18.lIll1l1lI1l1IIllIlllllII111,
               var18.ll11lI1II111I1l,
               var18.I1l11l1llI,
               var18.llll1111IlIlII11l1lII11ll,
               var11
            );
      }

      if (var1.has("tracker") && var1.get("tracker").isJsonObject()) {
         JsonObject var19 = var1.getAsJsonObject("tracker");
         var18.llllII1l1I11IlII1I1l11 = true;
         var18.lII1IIIl11 = var19.get("alpha").getAsDouble();
         var18.l111IIll1IlIll1IlIl = var18.lII1IIIl11 * var18.lII1IIIl11 / (2.0 - var18.lII1IIIl11);
         JsonObject var20 = var19.getAsJsonObject("ref");
         double[] var21 = BcCameraNet.I1I1lI111lII1(var20.getAsJsonArray("wy"));
         double[] var22 = BcCameraNet.I1I1lI111lII1(var20.getAsJsonArray("wp"));
         double[] var23 = BcCameraNet.I1I1lI111lII1(var20.getAsJsonArray("has"));
         double[][] var24 = lIIIlI1III1(var20.getAsJsonArray("out"));
         HandAnchorNet.II1Il11l111II11IIl var25 = var18.IlllIIl1l1();
         double var12 = 0.0;

         for (int var26 = 0; var26 < var21.length; var26++) {
            double[] var15 = var18.II1Il11l111II11IIl(var25, var21[var26], var22[var26], var23[var26] > 0.0);
            var12 = Math.max(var12, Math.max(Math.abs(var15[0] - var24[var26][0]), Math.abs(var15[1] - var24[var26][1])));
         }

         if (!(var12 < 1.0E-6)) {
            throw new IOException("эталон трекера не сошёлся: " + var12);
         }

         var4 = var4 + String.format("; трекер намерения alpha %.2f (эталон %.1e)", var18.lII1IIIl11, var12);
      }

      var18.source = var1.get("source").getAsString().replace(',', ';');
      var18.lIlIIII11llIllI1lIlIl = var18.II1Il11l111II11IIl(var1.getAsJsonObject("ref_anchor"), var1.getAsJsonObject("ref_net")) + var4;
      return var18;
   }

   double[] II1Il11l111II11IIl(double[] var1, int var2, int var3, int var4) {
      return II1Il11l111II11IIl(
         this.llll1l1IIlIIII11Ill11,
         this.l1Il11l11llI1I1,
         this.l111lllI1Il11Il1llI11lII11,
         this.llI11I1ll1lI11IIII1lIl,
         II1Il11l111II11IIl(var1, this.l1lII1Ill[var2], this.Il111ll11lI1IlIlII1l1I1I1111I[var3], this.IlIIII1I11[var4])
      );
   }

   static int II1Il11l111II11IIl(double[] var0, Random var1) {
      double var2 = Double.NEGATIVE_INFINITY;

      for (double var7 : var0) {
         var2 = Math.max(var2, var7);
      }

      double var12 = 0.0;
      double[] var13 = new double[var0.length];

      for (int var14 = 0; var14 < var0.length; var14++) {
         var13[var14] = Math.exp(var0[var14] - var2);
         var12 += var13[var14];
      }

      double var15 = var1.nextDouble() * var12;
      double var9 = 0.0;

      for (int var11 = 0; var11 < var13.length; var11++) {
         var9 += var13[var11];
         if (var15 < var9) {
            return var11;
         }
      }

      return var13.length - 1;
   }

   void l1I1IlllIlI(HandAnchorNet.II1Il11l111II11IIl var1, double[] var2) {
      var1.I11111ll111I1Il11I1lII1IIl[0] = var2[0];
      var1.I11111ll111I1Il11I1lII1IIl[1] = var2[1];
      var1.lllllllIllIlII = var1.lllllllIllIlII + (Math.abs(var2[0]) - var1.lllllllIllIlII) / this.IIlIIlI1lI1l1I1I1II11I1II11I;
   }

   static double[] II1Il11l111II11IIl(double[][] var0, double[] var1, double[][] var2, double[] var3, double[] var4) {
      double[] var5 = BcCameraNet.II1Il11l111II11IIl(var0, var1, var4);

      for (int var6 = 0; var6 < var5.length; var6++) {
         var5[var6] = BcCameraNet.l1I1IIl111Il1l1l(var5[var6]);
      }

      return BcCameraNet.II1Il11l111II11IIl(var2, var3, var5);
   }

   double II1Il11l111II11IIl(int var1, int var2, double var3, Random var5) {
      if (var1 == 0) {
         return 0.0;
      }

      boolean var6 = var1 <= this.lIlI11l11Il111IlIIll11;
      int var7 = Math.max(0, Math.min(this.lIlI11l11Il111IlIIll11 - 1, var6 ? var1 - 1 : var1 - 1 - this.lIlI11l11Il111IlIIll11));
      double var8 = Math.log(this.Ill1l1I1llllII11ll11III[var7]);
      double var10 = Math.log(this.Ill1l1I1llllII11ll11III[var7 + 1]);
      double var12 = var8 + (var10 - var8) * var2 / this.IlIl1IIl11llI;
      double var14 = var8 + (var10 - var8) * (var2 + 1) / this.IlIl1IIl11llI;
      double var16 = Math.exp(var12 + (var14 - var12) * var5.nextDouble());
      double var18 = Math.ceil(Math.exp(var12) / var3);
      double var20 = Math.ceil(Math.exp(var14) / var3) - 1.0;
      double var22 = var5.nextDouble();
      double var24 = var20 >= var18 ? (var18 + Math.floor(var22 * (var20 - var18 + 1.0))) * var3 : var16;
      return var6 ? var24 : -var24;
   }

   double[] II1Il11l111II11IIl(HandAnchorNet.II1Il11l111II11IIl var1, double var2, double var4) {
      var2 = BcCameraNet.MojangApi(
         var2, var1.I11111ll111I1Il11I1lII1IIl[0] - this.l1IlIIl1I11111l1lII, var1.I11111ll111I1Il11I1lII1IIl[0] + this.l1IlIIl1I11111l1lII
      );
      var4 = BcCameraNet.MojangApi(
         var4, var1.I11111ll111I1Il11I1lII1IIl[1] - this.l11IlIlllIll11Il, var1.I11111ll111I1Il11I1lII1IIl[1] + this.l11IlIlllIll11Il
      );
      double var6 = BcCameraNet.MojangApi((var1.lllllllIllIlII - this.ll11lI1II111I1l) / (this.I1l11l1llI - this.ll11lI1II111I1l), 0.0, 1.0);
      double var8 = this.II11III1I1I1Il11lIII1llIIII + (this.llll1111IlIlII11l1lII11ll - this.II11III1I1I1Il11lIII1llIIII) * var6;
      return new double[]{
         BcCameraNet.MojangApi(var2, -var8, var8), BcCameraNet.MojangApi(var4, -this.lIll1l1lI1l1IIllIlllllII111, this.lIll1l1lI1l1IIllIlllllII111)
      };
   }

   double[] II1Il11l111II11IIl(HandAnchorNet.II1Il11l111II11IIl var1, double[] var2) {
      double[] var3 = BcCameraNet.II1Il11l111II11IIl(this.Illll11Il1lll1II1IIII, this.IIlI1IIII1IIl1ll1lIl, var2);

      for (int var4 = 0; var4 < var3.length; var4++) {
         var3[var4] = BcCameraNet.l1I1IIl111Il1l1l(var3[var4]);
      }

      double[] var15 = var1.ll1IIIllllIll;
      double[] var5 = BcCameraNet.II1Il11l111II11IIl(this.II1llI1IIlIIllIIll, this.ll11III1llI, var3);
      double[] var6 = BcCameraNet.II1Il11l111II11IIl(this.I111I1l1lIl1IIl11, this.IlIlll111lll, var15);
      double[] var7 = new double[this.III11I1I1l1IIlll1IIIlII];

      for (int var8 = 0; var8 < this.III11I1I1l1IIlll1IIIlII; var8++) {
         double var9 = BcCameraNet.IIIlll111l111(var5[var8] + var6[var8]);
         double var11 = BcCameraNet.IIIlll111l111(var5[this.III11I1I1l1IIlll1IIIlII + var8] + var6[this.III11I1I1l1IIlll1IIIlII + var8]);
         double var13 = Math.tanh(var5[2 * this.III11I1I1l1IIlll1IIIlII + var8] + var9 * var6[2 * this.III11I1I1l1IIlll1IIIlII + var8]);
         var7[var8] = (1.0 - var11) * var13 + var11 * var15[var8];
      }

      var1.ll1IIIllllIll = var7;
      return var7;
   }

   double[] l1I1IlllIlI(double[] var1, int var2, int var3) {
      return II1Il11l111II11IIl(
         this.lIIlIlIl1IIIlI1I11I1lIIll1lI,
         this.I1l11I1Illl1II1ll1l1I,
         this.IlIlIl1I1l1Il,
         this.IllIlll1l1llll1I11lI,
         II1Il11l111II11IIl(var1, this.l1lII1Ill[var2], this.Il111ll11lI1IlIlII1l1I1I1111I[var3])
      );
   }

   static double[] II1Il11l111II11IIl(double[]... var0) {
      int var1 = 0;

      for (double[] var5 : var0) {
         var1 += var5.length;
      }

      double[] var8 = new double[var1];
      int var9 = 0;

      for (double[] var7 : var0) {
         System.arraycopy(var7, 0, var8, var9, var7.length);
         var9 += var7.length;
      }

      return var8;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public static void main(String[] var0) throws Exception {
      try (InputStream var1 = Files.newInputStream(Path.of(var0[0]))) {
         HandAnchorNet var2 = l1IIl11lI(var1);
         System.out.println("OK: " + var2.lIlIIII11llIllI1lIlIl + "; модель " + var2.source);
         HandAnchorNet.II1Il11l111II11IIl var3 = var2.IlllIIl1l1();
         Random var4 = new Random(0L);
         long var5 = System.nanoTime();

         for (int var7 = 0; var7 < 2000; var7++) {
            var2.II1Il11l111II11IIl(var3, new double[]{0.3, -0.1}, new double[]{12.0, 3.0}, 0.0, 0.0, 0.15, var4);
         }

         System.out.printf("шаг руки: %.3f мс%n", (System.nanoTime() - var5) / 2000L / 1000000.0);

         for (int var19 = 0; var19 < 3; var19++) {
            var3 = var2.IlllIIl1l1();
            double var8 = 0.0;
            double var10 = 0.0;
            double[] var12 = new double[]{0.0, 0.0};
            StringBuilder var13 = new StringBuilder("контур:");

            for (int var14 = 0; var14 < 24; var14++) {
               double[] var15 = var2.II1Il11l111II11IIl(var3, var12, new double[]{30.0 - var8, 10.0 - var10}, var8, var10, 0.15, var4);
               var12 = II1Il11l111II11IIl(var3, var15[0], var15[1], 0.15, var10);
               var8 += var12[0];
               var10 += var12[1];
               var13.append(String.format(" %.1f/%.1f", var8, var10));
            }

            System.out.println(var13);
         }
      }
   }

   public double[] II1Il11l111II11IIl(
      double[] var1, double[] var2, double[] var3, double[] var4, boolean var5, boolean var6, boolean var7, double var8, double var10
   ) {
      double[] var12 = new double[3];
      double[] var13 = new double[3];

      for (int var14 = 0; var14 < 3; var14++) {
         double var15 = var2 == null ? 0.0 : var1[var14] - var2[var14];
         double var17 = var5 && var4 != null ? var3[var14] - var4[var14] : 0.0;
         var12[var14] = Double.isFinite(var15) ? var15 : 0.0;
         var13[var14] = Double.isFinite(var17) ? var17 : 0.0;
      }

      if (!this.I1IIl11I1IlI11lI11) {
         var12[1] = 0.0;
         var13[1] = 0.0;
      }

      double var29 = var1[0] + var12[0] * this.llI1Il111l11l1IlI;
      double var16 = var1[1] + var12[1] * this.llI1Il111l11l1IlI + (var7 ? this.l111l1l1ll1l1lII11lIIllIl1lll : this.llI1l1I1l1IllIlI1II1III1);
      double var18 = var1[2] + var12[2] * this.llI1Il111l11l1IlI;
      double var20 = var6 ? this.l11lIIl11IIllll1Il : this.IIl1l1lI1I1I;
      double var22 = var3[0] + var13[0] * this.llI1Il111l11l1IlI;
      double var24 = var3[1] + var13[1] * this.llI1Il111l11l1IlI + var20 / 2.0;
      double var26 = var3[2] + var13[2] * this.llI1Il111l11l1IlI;
      double[] var28 = BcCameraNet.Ill111IlI11l(var22 - var29, var24 - var16, var26 - var18);
      return new double[]{BcCameraNet.II1Il11l111II11IIl(var28[0] - var8), BcCameraNet.MojangApi(var28[1], -90.0, 90.0) - var10};
   }

   double[] l1lll11l1l(double[] var1, int var2) {
      return II1Il11l111II11IIl(
         this.I1III1llI1ll1ll1lll11, this.llIIIl1Ill, this.I1IlllIlI11IIIIII, this.lI11lIl1Ill1I1Ill1Ill1I, II1Il11l111II11IIl(var1, this.l1lII1Ill[var2])
      );
   }

   double[] II1Il11l111II11IIl(double[] var1, int var2, double[] var3, double[] var4, double[] var5, double var6, double var8) {
      double[] var10 = new double[this.IIlI1lIIII1l1Ill];
      var10[0] = ItemFilter(var1[0]);
      var10[1] = ItemFilter(var1[1]);
      var10[2] = BcCameraNet.MojangApi(var1[0] / 30.0, -6.0, 6.0);
      var10[3] = BcCameraNet.MojangApi(var1[1] / 30.0, -6.0, 6.0);
      var10[4 + Math.max(0, Math.min(this.I11Il1lIIllI11lII1l - 1, var2))] = 1.0;
      int var11 = 4 + this.I11Il1lIIllI11lII1l;
      var10[var11] = ItemFilter(var3[0]);
      var10[var11 + 1] = ItemFilter(var3[1]);

      for (int var12 = 0; var12 < this.I1Il1IIIlIllIlI; var12++) {
         var10[var11 + 2 + var12] = var4[var12] * var8;
      }

      var11 += 2 + this.I1Il1IIIlIllIlI;
      var10[var11] = ItemFilter(var5[0]);
      var10[var11 + 1] = ItemFilter(var5[1]);
      var10[var11 + 2] = Math.log(var6 / 0.15);
      var10[var11 + 3] = var8;
      if (!(var8 > 0.0)) {
         for (int var14 = 0; var14 < 4 + this.I11Il1lIIllI11lII1l + 2; var14++) {
            var10[var14] = 0.0;
         }
      }

      return var10;
   }

   static double ItemFilter(double var0) {
      if (__avt == 23070) {
         return BcCameraNet.asinh(var0 / 0.5) / 4.0;
      } else {
         throw new IllegalStateException();
      }
   }

   String II1Il11l111II11IIl(JsonObject var1, JsonObject var2) throws IOException {
      double[][] var3 = lIIIlI1III1(var1.getAsJsonArray("p1"));
      double[][] var4 = lIIIlI1III1(var1.getAsJsonArray("p2"));
      double[][] var5 = lIIIlI1III1(var1.getAsJsonArray("g1"));
      double[][] var6 = lIIIlI1III1(var1.getAsJsonArray("g2"));
      double[][] var7 = lIIIlI1III1(var1.getAsJsonArray("out"));
      double[] var8 = BcCameraNet.I1I1lI111lII1(var1.getAsJsonArray("same"));
      double[] var9 = BcCameraNet.I1I1lI111lII1(var1.getAsJsonArray("tsneak"));
      double[] var10 = BcCameraNet.I1I1lI111lII1(var1.getAsJsonArray("sneak"));
      double[] var11 = BcCameraNet.I1I1lI111lII1(var1.getAsJsonArray("follow"));
      double[] var12 = BcCameraNet.I1I1lI111lII1(var1.getAsJsonArray("cp"));
      double var13 = 0.0;

      for (int var15 = 0; var15 < var3.length; var15++) {
         double[] var16 = this.II1Il11l111II11IIl(
            var3[var15], var4[var15], var5[var15], var6[var15], var8[var15] > 0.0, var9[var15] > 0.0, var10[var15] > 0.0, var11[var15], var12[var15]
         );
         var13 = Math.max(var13, Math.max(Math.abs(var16[0] - var7[var15][0]), Math.abs(var16[1] - var7[var15][1])));
      }

      double[][] var45 = lIIIlI1III1(var2.getAsJsonArray("r"));
      double[][] var46 = lIIIlI1III1(var2.getAsJsonArray("D"));
      double[][] var17 = lIIIlI1III1(var2.getAsJsonArray("z"));
      double[][] var18 = lIIIlI1III1(var2.getAsJsonArray("prev"));
      double[][] var19 = lIIIlI1III1(var2.getAsJsonArray("f"));
      double[][] var20 = lIIIlI1III1(var2.getAsJsonArray("ly"));
      double[][] var21 = lIIIlI1III1(var2.getAsJsonArray("lys"));
      double[][] var22 = lIIIlI1III1(var2.getAsJsonArray("lp"));
      double[][] var23 = lIIIlI1III1(var2.getAsJsonArray("lps"));
      double[] var24 = BcCameraNet.I1I1lI111lII1(var2.getAsJsonArray("j"));
      double[] var25 = BcCameraNet.I1I1lI111lII1(var2.getAsJsonArray("grid"));
      double[] var26 = BcCameraNet.I1I1lI111lII1(var2.getAsJsonArray("has"));
      double[] var27 = BcCameraNet.I1I1lI111lII1(var2.getAsJsonArray("yc"));
      double[] var28 = BcCameraNet.I1I1lI111lII1(var2.getAsJsonArray("ys"));
      double[] var29 = BcCameraNet.I1I1lI111lII1(var2.getAsJsonArray("pc"));
      HandAnchorNet.II1Il11l111II11IIl var30 = this.IlllIIl1l1();
      double var31 = 0.0;
      double var33 = 0.0;

      for (int var35 = 0; var35 < var45.length; var35++) {
         double[] var36 = this.II1Il11l111II11IIl(var45[var35], (int)var24[var35], var46[var35], var17[var35], var18[var35], var25[var35], var26[var35]);

         for (int var37 = 0; var37 < this.IIlI1lIIII1l1Ill; var37++) {
            var31 = Math.max(var31, Math.abs(var36[var37] - var19[var35][var37]));
         }

         double[] var48 = this.II1Il11l111II11IIl(var30, var36);
         int var38 = (int)var27[var35];
         int var39 = (int)var28[var35];
         int var40 = (int)var29[var35];
         double[][] var41 = new double[][]{
            this.Animation(var48),
            this.l1lll11l1l(var48, var38),
            this.l1I1IlllIlI(var48, var38, var39),
            this.II1Il11l111II11IIl(var48, var38, var39, var40)
         };
         double[][] var42 = new double[][]{var20[var35], var21[var35], var22[var35], var23[var35]};

         for (int var43 = 0; var43 < 4; var43++) {
            for (int var44 = 0; var44 < var41[var43].length; var44++) {
               var33 = Math.max(var33, Math.abs(var41[var43][var44] - var42[var43][var44]));
            }
         }
      }

      String var47 = String.format(
         "эталон: якорь %range (%.1e), признаки %.1e, логиты %range тиков %.1e; K %range H %range, продление %.0f тиков%s",
         var3.length,
         var13,
         var31,
         var45.length,
         var33,
         this.I11Il1lIIllI11lII1l,
         this.IIl11IIll1II11lI1lI1Il,
         this.llI1Il111l11l1IlI,
         this.I1IIl11I1IlI11lI11 ? " с вертикалью" : ""
      );
      if (var13 < 1.0E-6 && var31 < 1.0E-5 && var33 <= 0.002) {
         return var47;
      } else {
         throw new IOException("ЭТАЛОН РУКИ НЕ СОШЁЛСЯ — " + var47);
      }
   }

   double[] Animation(double[] var1) {
      return II1Il11l111II11IIl(this.lII11I1III1IllI11I1l1IllI, this.llIlIIlll1llI11Ill1llIll, this.IIllI1I1, this.lll11lIll, var1);
   }

   static double[][] lIIIlI1III1(JsonArray var0) {
      double[][] var1 = new double[var0.size()][];

      for (int var2 = 0; var2 < var1.length; var2++) {
         var1[var2] = BcCameraNet.I1I1lI111lII1(var0.get(var2).getAsJsonArray());
      }

      return var1;
   }

   double[] II1Il11l111II11IIl(HandAnchorNet.II1Il11l111II11IIl var1, double var2, double var4, boolean var6) {
      double var7 = var1.lI1lI1IlI1llI11l1IIIlllIlI[0] + var1.l1I11l1lllI11l1lIll11Il[0] * this.I11Il1lIIllI11lII1l;
      double var9 = var1.lI1lI1IlI1llI11l1IIIlllIlI[1] + var1.l1I11l1lllI11l1lIll11Il[1] * this.I11Il1lIIllI11lII1l;
      double var11 = BcCameraNet.II1Il11l111II11IIl(var2 - var7);
      double var13 = var4 - var9;
      boolean var15 = !var1.lIIIlIlII1IIIlIIlIIlllll;
      double var16 = var15 ? var2 : var7 + this.lII1IIIl11 * var11;
      double var18 = var15 ? var4 : var9 + this.lII1IIIl11 * var13;
      double var20 = var15 ? 0.0 : var1.l1I11l1lllI11l1lIll11Il[0] + this.l111IIll1IlIll1IlIl * var11 / this.I11Il1lIIllI11lII1l;
      double var22 = var15 ? 0.0 : var1.l1I11l1lllI11l1lIll11Il[1] + this.l111IIll1IlIll1IlIl * var13 / this.I11Il1lIIllI11lII1l;
      var1.lI1lI1IlI1llI11l1IIIlllIlI = new double[]{var16, var18};
      var1.l1I11l1lllI11l1lIll11Il = new double[]{var20, var22};
      var1.lIIIlIlII1IIIlIIlIIlllll = var6;
      return new double[]{var16, var18};
   }

   public static double[] II1Il11l111II11IIl(HandAnchorNet.II1Il11l111II11IIl var0, double var1, double var3, double var5, double var7) {
      var0.lI1IIIl11IlI11I += var1;
      var0.IIlIl11lllll111l1ll11llIllI1 += var3;
      double var9 = Math.rint(var0.lI1IIIl11IlI11I / var5) * var5;
      double var11 = Math.rint(var0.IIlIl11lllll111l1ll11llIllI1 / var5) * var5;
      var0.lI1IIIl11IlI11I -= var9;
      var0.IIlIl11lllll111l1ll11llIllI1 -= var11;
      double var13 = Math.max(-90.0, Math.min(90.0, var7 + var11));
      return new double[]{var9, var13 - var7};
   }

   public HandAnchorNet.II1Il11l111II11IIl IlllIIl1l1() {
      if (__avt == 23070) {
         return new HandAnchorNet.II1Il11l111II11IIl();
      } else {
         throw new IllegalStateException();
      }
   }

   public double[] II1Il11l111II11IIl(HandAnchorNet.II1Il11l111II11IIl var1, double[] var2, double[] var3, double var4, double var6, double var8, Random var10) {
      if (var1.ticks > 0) {
         var1.I11lII1IIl1lIl111IIIIII[0] = var1.I11lII1IIl1lIl111IIIIII[0] + var2[0];
         var1.I11lII1IIl1lIl111IIIIII[1] = var1.I11lII1IIl1lIl111IIIIII[1] + var2[1];
      }

      if (this.l1IIlIllIIllI1ll1Ill11I11IlIl) {
         this.l1I1IlllIlI(var1, var2);
      }

      if (var1.ticks % this.I11Il1lIIllI11lII1l == 0) {
         if (this.llllII1l1I11IlII1I1l11) {
            if (var3 != null) {
               double[] var11 = this.II1Il11l111II11IIl(var1, var4 + var3[0], var6 + var3[1], true);
               var3 = new double[]{BcCameraNet.II1Il11l111II11IIl(var11[0] - var4), var11[1] - var6};
            } else {
               var1.lIIIlIlII1IIIlIIlIIlllll = false;
            }
         }

         var1.I1II1I1III1lllI1I11111I1 = var3 != null ? 1.0 : 0.0;
         var1.lI1lI1lllII1I1lI1l111lIII11 = var3 != null ? new double[]{var3[0], var3[1]} : new double[2];

         for (int var18 = 0; var18 < this.I1Il1IIIlIllIlI; var18++) {
            var1.IIIII11l1I1IlII1llIIIIl1IlI[var18] = var3 != null ? var10.nextGaussian() : 0.0;
         }

         var1.I11lII1IIl1lIl111IIIIII[0] = 0.0;
         var1.I11lII1IIl1lIl111IIIIII[1] = 0.0;
         var1.j = 0;
      }

      double[] var19 = new double[]{
         var1.lI1lI1lllII1I1lI1l111lIII11[0] - var1.I11lII1IIl1lIl111IIIIII[0], var1.lI1lI1lllII1I1lI1l111lIII11[1] - var1.I11lII1IIl1lIl111IIIIII[1]
      };
      double[] var12 = this.II1Il11l111II11IIl(
         var1,
         this.II1Il11l111II11IIl(var19, var1.j, var1.lI1lI1lllII1I1lI1l111lIII11, var1.IIIII11l1I1IlII1llIIIIl1IlI, var2, var8, var1.I1II1I1III1lllI1I11111I1)
      );
      int var13 = II1Il11l111II11IIl(this.Animation(var12), var10);
      int var14 = II1Il11l111II11IIl(this.l1lll11l1l(var12, var13), var10);
      int var15 = II1Il11l111II11IIl(this.l1I1IlllIlI(var12, var13, var14), var10);
      int var16 = II1Il11l111II11IIl(this.II1Il11l111II11IIl(var12, var13, var14, var15), var10);
      var1.j++;
      var1.ticks++;
      double[] var17 = new double[]{this.II1Il11l111II11IIl(var13, var14, var8, var10), this.II1Il11l111II11IIl(var15, var16, var8, var10)};
      return this.l1IIlIllIIllI1ll1Ill11I11IlIl ? this.II1Il11l111II11IIl(var1, var17[0], var17[1]) : var17;
   }

   public final class II1Il11l111II11IIl {
      double[] ll1IIIllllIll = new double[HandAnchorNet.this.III11I1I1l1IIlll1IIIlII];
      double[] lI1lI1lllII1I1lI1l111lIII11 = new double[2];
      double[] I11lII1IIl1lIl111IIIIII = new double[2];
      double[] IIIII11l1I1IlII1llIIIIl1IlI = new double[HandAnchorNet.this.I1Il1IIIlIllIlI];
      double I1II1I1III1lllI1I11111I1;
      int j;
      int ticks;
      double lI1IIIl11IlI11I;
      double IIlIl11lllll111l1ll11llIllI1;
      double lllllllIllIlII;
      double[] I11111ll111I1Il11I1lII1IIl = new double[2];
      double[] lI1lI1IlI1llI11l1IIIlllIlI = new double[2];
      double[] l1I11l1lllI11l1lIll11Il = new double[2];
      boolean lIIIlIlII1IIIlIIlIIlllll;
      private static final int __avt = 23070;

      public void I1ll1lIIIlllI11l() {
         if (__avt == 23070) {
            this.lI1IIIl11IlI11I = 0.0;
            this.IIlIl11lllll111l1ll11llIllI1 = 0.0;
         } else {
            throw new IllegalStateException();
         }
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }
}
