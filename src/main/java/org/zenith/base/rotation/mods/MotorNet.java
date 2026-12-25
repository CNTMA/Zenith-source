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
import java.util.Arrays;

public final class MotorNet {
   public static final String llI1111III1lIllll = "neurotest-motor-v1";
   static final double lIllIIlllI = 1.0E-7;
   int II1llll1l111l11l11Illl1IIlIll;
   int l111I1llII1l;
   int lIIl1IlIl1II;
   int IlI1I1l1III11llIII11l1l1l11;
   int l11llII1I;
   int lIl1I1Il1lII1I11l1IIll1lIIlI;
   int II111l11IlIlII111Il;
   int l1I1IlIII1I1lI11IIII;
   double IIIlllIl1ll1llIl1Ill1I;
   double I1IIl11Il1;
   double ll1IIII11lIllI11l11IIllIIllI;
   double Il1IIl1l1llIl;
   double l1IIlIIIIlllIl;
   double IIIl11I1I11Il11lIl11I11I11;
   double I11l1IlII1lIIl1lI1IlII111;
   double[][] II1lllllII11IIlIlII1l11I1l1I1;
   double[][] ll1111lllIIlIIIIl1I1I1;
   double[][] II1llI1IIlIIllIIll;
   double[][] I111I1l1lIl1IIl11;
   double[][] ll11I11l11I1IlllI1I1;
   double[] lIlIlI1111IllI1lII11Il1l1I1;
   double[] lIll1II1III1I1;
   double[] ll11III1llI;
   double[] IlIlll111lll;
   double[] l11l1111I1I11I1Il;
   double[] IlI11lI1I1lII1;
   double l1l1II1lllll1Il1111I1ll1Ill1l;
   public String lIlIIII11llIllI1lIlIl = "";
   private static final int __avt = 23070;

   static double CaptchaLogger(double var0) {
      return var0 > 0.0 ? var0 : Math.expm1(var0);
   }

   static int l1I1IlllIlI(double[] var0, double var1) {
      double[] var3 = I1I1lI111lII1(var0);
      double var4 = 0.0;

      int var6;
      for (var6 = 0; var6 < var3.length; var6++) {
         var4 += Math.exp(var3[var6]);
         if (var4 > var1) {
            break;
         }
      }

      return Math.min(var6, var3.length - 1);
   }

   static double[][] PotionItemFilter(JsonObject var0, String var1) throws IOException {
      JsonElement var2 = var0.get(var1);
      if (var2 == null) {
         throw new IOException("нет весов " + var1);
      }

      JsonArray var3 = var2.getAsJsonArray();
      double[][] var4 = new double[var3.size()][];

      for (int var5 = 0; var5 < var3.size(); var5++) {
         var4[var5] = IIl1IlII1III1IIl1IIl(var3.get(var5).getAsJsonArray());
      }

      return var4;
   }

   static double lIIll1llIll11I11Il(double var0) {
      return Math.signum(var0) * Math.log1p(Math.abs(var0)) / 5.0;
   }

   static double[] l1I1IlllIlI(double[][] var0, double[] var1, double[] var2) {
      double[] var3 = new double[var0.length];

      for (int var4 = 0; var4 < var0.length; var4++) {
         double var5 = var2[var4];
         double[] var7 = var0[var4];

         for (int var8 = 0; var8 < var7.length; var8++) {
            var5 += var7[var8] * var1[var8];
         }

         var3[var4] = var5;
      }

      return var3;
   }

   double l1I1lI1I11(double var1) {
      return Math.signum(var1) * Math.log1p(Math.abs(var1) / this.l1IIlIIIIlllIl);
   }

   static double[] II1Il11l111II11IIl(double var0, double var2, int var4, Double var5, double var6, double var8) {
      double var10 = Math.sqrt(var0 * var0 + var2 * var2 + 1.0E-9);
      return new double[]{
         lIIll1llIll11I11Il(var0),
         lIIll1llIll11I11Il(var2),
         Math.log1p(var10) / 5.0,
         var5 == null ? 0.0 : lIIll1llIll11I11Il(var5),
         var4 / 2.0,
         0.0,
         Math.signum(var0) * var6,
         Math.signum(var2) * var8
      };
   }

   static double PotionItemFilter(double var0) {
      if (__avt == 23070) {
         return 1.0 / (1.0 + Math.exp(-var0));
      } else {
         throw new IllegalStateException();
      }
   }

   static double I1lIIII1III1lIlIl1l(double var0, double var2) {
      return Math.max(-var2, Math.min(var2, var0));
   }

   public static MotorNet l1I1lI1I11(Path var0) throws IOException {
      try (InputStream var1 = Files.newInputStream(var0)) {
         return Ill111IlI11l(var1);
      }
   }

   static double[] I1I1lI111lII1(double[] var0) {
      double var1 = Double.NEGATIVE_INFINITY;

      for (double var6 : var0) {
         var1 = Math.max(var1, var6);
      }

      double var10 = 0.0;

      for (double var8 : var0) {
         var10 += Math.exp(var8 - var1);
      }

      double var12 = var1 + Math.log(var10);
      double[] var14 = new double[var0.length];

      for (int var15 = 0; var15 < var0.length; var15++) {
         var14[var15] = var0[var15] - var12;
      }

      return var14;
   }

   void llI1lIII(JsonObject var1) throws IOException {
      double var2 = 0.0;

      for (JsonElement var5 : var1.getAsJsonArray("ref_feats")) {
         JsonObject var6 = var5.getAsJsonObject();
         double[] var7 = IIl1IlII1III1IIl1IIl(var6.getAsJsonArray("cam"));
         double[] var8 = II1Il11l111II11IIl(
            var7[0],
            var7[1],
            IIl1IlII1III1IIl1IIl(var6.getAsJsonArray("eye")),
            IIl1IlII1III1IIl1IIl(var6.getAsJsonArray("box")),
            IIl1IlII1III1IIl1IIl(var6.getAsJsonArray("keys")),
            var6.get("ground").getAsDouble(),
            var6.get("sprint").getAsDouble(),
            var6.get("cool").getAsDouble()
         );
         if (var6.has("vel")) {
            var8 = this.II1Il11l111II11IIl(var8, var7[0], IIl1IlII1III1IIl1IIl(var6.getAsJsonArray("vel")));
         }

         double[] var9 = IIl1IlII1III1IIl1IIl(var6.getAsJsonArray("g"));
         l1I1IlllIlI(var8.length == var9.length, "длина геометрии в эталоне");

         for (int var10 = 0; var10 < var9.length; var10++) {
            var2 = Math.max(var2, Math.abs(var8[var10] - var9[var10]));
         }
      }

      double var17 = 0.0;
      int var19 = 0;
      int var20 = 0;

      for (JsonElement var22 : var1.getAsJsonArray("ref_ticks")) {
         JsonObject var23 = var22.getAsJsonObject();
         JsonArray var11 = var23.getAsJsonArray("hist");
         double[][] var12 = new double[var11.size()][];

         for (int var13 = 0; var13 < var11.size(); var13++) {
            var12[var13] = IIl1IlII1III1IIl1IIl(var11.get(var13).getAsJsonArray());
         }

         MotorNet.II1Il11l111II11IIl var24 = this.II1Il11l111II11IIl(
            var12,
            IIl1IlII1III1IIl1IIl(var23.getAsJsonArray("g")),
            IIl1IlII1III1IIl1IIl(var23.getAsJsonArray("v")),
            IIl1IlII1III1IIl1IIl(var23.getAsJsonArray("u"))
         );
         var17 = Math.max(var17, Math.abs(var24.l11lllI1IIl1lI1II1lI1l1I1l1lII - var23.get("rest").getAsDouble()));
         double[] var14 = IIl1IlII1III1IIl1IIl(var23.getAsJsonArray("oy"));
         double[] var15 = IIl1IlII1III1IIl1IIl(var23.getAsJsonArray("op"));

         for (int var16 = 0; var16 < var14.length; var16++) {
            var17 = Math.max(var17, Math.abs(var24.lIllI11ll1[var16] - var14[var16]));
            var17 = Math.max(var17, Math.abs(var24.I1Il1l1IlllII1llI11I1II1[var16] - var15[var16]));
         }

         if (var24.I1ll1IIlIl11111lIlIIIIIIlllI1l != var23.get("dy").getAsDouble() || var24.l1lIIlIl1I11lI11lI1l111I != var23.get("dp").getAsDouble()) {
            var19++;
         }

         var20++;
      }

      this.lIlIIII11llIllI1lIlIl = String.format("мотор: признаки сошлись до %.2e, тики до %.2e, счета совпали в %range из %range", var2, var17, var20 - var19, var20);
      if (var2 > 1.0E-7 || var17 > 1.0E-7 || var19 > 0) {
         throw new IOException("ЭТАЛОН РАЗОШЁЛСЯ — " + this.lIlIIII11llIllI1lIlIl);
      }
   }

   static void l1I1IlllIlI(boolean var0, String var1) throws IOException {
      if (!var0) {
         throw new IOException("не тот размер: " + var1);
      }
   }

   static double[] l1lll11l1l(double[] var0, double[] var1) {
      double[] var2 = new double[var0.length + var1.length];
      System.arraycopy(var0, 0, var2, 0, var0.length);
      System.arraycopy(var1, 0, var2, var0.length, var1.length);
      return var2;
   }

   double II1Il11l111II11IIl(double[] var1, double[] var2, double[] var3, double[] var4, double var5, double var7, double var9) {
      int var11 = l1I1IlllIlI(var1, var5);
      double[] var12 = new double[this.lIl1I1Il1lII1I11l1IIll1lIIlI];
      double[] var13 = new double[this.lIl1I1Il1lII1I11l1IIll1lIIlI];
      double[] var14 = I1I1lI111lII1(var2);

      for (int var15 = 0; var15 < this.lIl1I1Il1lII1I11l1IIll1lIIlI; var15++) {
         var12[var15] = Math.exp(Math.max(-7.0, Math.min(7.0, var4[var15])));
         var13[var15] = var14[var15] - NetRegionManager((0.5 - var3[var15]) / var12[var15]);
      }

      int var24 = l1I1IlllIlI(var13, var7);
      double var16 = PotionItemFilter((0.5 - var3[var24]) / var12[var24]);
      double var18 = var16 + (1.0 - var16) * var9;
      var18 = Math.min(Math.max(var18, 1.0E-6), 0.999999);
      double var20 = var3[var24] + var12[var24] * (Math.log(var18) - Math.log1p(-var18));
      double var22 = Math.min(Math.max(Math.rint(var20), 1.0), this.IIIlllIl1ll1llIl1Ill1I) + this.l11llII1I;
      return var11 < this.l11llII1I ? var11 + 1.0 : var22;
   }

   static double[] NbtItemFilter(JsonObject var0, String var1) throws IOException {
      JsonElement var2 = var0.get(var1);
      if (var2 == null) {
         throw new IOException("нет весов " + var1);
      } else {
         return IIl1IlII1III1IIl1IIl(var2.getAsJsonArray());
      }
   }

   double[] l1I1IlllIlI(double[] var1, double[] var2) {
      double[] var3 = l1I1IlllIlI(this.II1llI1IIlIIllIIll, var1, this.ll11III1llI);
      double[] var4 = l1I1IlllIlI(this.I111I1l1lIl1IIl11, var2, this.IlIlll111lll);
      double[] var5 = new double[this.II111l11IlIlII111Il];

      for (int var6 = 0; var6 < this.II111l11IlIlII111Il; var6++) {
         double var7 = PotionItemFilter(var3[var6] + var4[var6]);
         double var9 = PotionItemFilter(var3[this.II111l11IlIlII111Il + var6] + var4[this.II111l11IlIlII111Il + var6]);
         double var11 = Math.tanh(var3[2 * this.II111l11IlIlII111Il + var6] + var7 * var4[2 * this.II111l11IlIlII111Il + var6]);
         var5[var6] = (1.0 - var9) * var11 + var9 * var2[var6];
      }

      return var5;
   }

   static double l1IIl11lI(double var0, double var2) {
      double var4 = var0 % var2;
      return var4 < 0.0 ? var4 + var2 : var4;
   }

   static double[] IIl1IlII1III1IIl1IIl(JsonArray var0) {
      double[] var1 = new double[var0.size()];

      for (int var2 = 0; var2 < var0.size(); var2++) {
         var1[var2] = var0.get(var2).getAsDouble();
      }

      return var1;
   }

   public static void main(String[] var0) throws Exception {
      MotorNet var1 = l1I1lI1I11(Path.of(var0[0]));
      System.out.println(var1.lIlIIII11llIllI1lIlIl);
      System.out.println("ок: скрытых " + var1.II111l11IlIlII111Il + ", сенса обучения " + var1.IIIl11I1I11Il11lIl11I11I11);
   }

   public MotorNet.II1Il11l111II11IIl II1Il11l111II11IIl(double[][] var1, double[] var2, double[] var3, double[] var4) {
      double[][] var5 = new double[this.II1llll1l111l11l11Illl1IIlIll][2];
      double[] var6 = new double[this.II1llll1l111l11l11Illl1IIlIll * 2];

      for (int var7 = 0; var7 < this.II1llll1l111l11l11Illl1IIlIll; var7++) {
         var5[var7][0] = this.l1I1lI1I11(var1[var7][0]);
         var5[var7][1] = this.l1I1lI1I11(var1[var7][1]);
         var6[2 * var7] = var5[var7][0];
         var6[2 * var7 + 1] = var5[var7][1];
      }

      double[] var23 = l1lll11l1l(l1lll11l1l(var6, this.l1I1IlllIlI(var5)), var2);
      double[] var8 = l1I1IlllIlI(this.II1lllllII11IIlIlII1l11I1l1I1, var23, this.lIlIlI1111IllI1lII11Il1l1I1);

      for (int var9 = 0; var9 < var8.length; var9++) {
         var8[var9] = CaptchaLogger(var8[var9]);
      }

      double[] var24 = l1I1IlllIlI(this.ll1111lllIIlIIIIl1I1I1, var8, this.lIll1II1III1I1);

      for (int var10 = 0; var10 < var24.length; var10++) {
         var24[var10] = Math.tanh(var24[var10]);
      }

      double var25 = var2[0] >= 0.0 ? 1.0 : -1.0;
      double var12 = var2[1] >= 0.0 ? 1.0 : -1.0;
      double var14 = var3[0];
      double var16 = var3[1];
      MotorNet.II1Il11l111II11IIl var18 = new MotorNet.II1Il11l111II11IIl();
      double[] var19 = this.l1I1IlllIlI(l1lll11l1l(II1Il11l111II11IIl(var14, var16, 0, null, var25, var12), var24), var24);
      double var20 = this.l1l1II1lllll1Il1111I1ll1Ill1l;

      for (int var22 = 0; var22 < this.II111l11IlIlII111Il; var22++) {
         var20 += this.IlI11lI1I1lII1[var22] * var19[var22];
      }

      var18.l11lllI1IIl1lI1II1lI1l1I1l1lII = var20;
      boolean var28 = var4[0] < PotionItemFilter(var20);
      var19 = this.l1I1IlllIlI(l1lll11l1l(II1Il11l111II11IIl(var14, var16, 1, null, var25, var12), var24), var19);
      var18.lIllI11ll1 = new double[this.IlI1I1l1III11llIII11l1l1l11];
      var18.I1ll1IIlIl11111lIlIIIIIIlllI1l = this.II1Il11l111II11IIl(var19, var14, var25, var28, var4, 1, var18.lIllI11ll1);
      var19 = this.l1I1IlllIlI(l1lll11l1l(II1Il11l111II11IIl(var14, var16, 2, var18.I1ll1IIlIl11111lIlIIIIIIlllI1l, var25, var12), var24), var19);
      var18.I1Il1l1IlllII1llI11I1II1 = new double[this.IlI1I1l1III11llIII11l1l1l11];
      var18.l1lIIlIl1I11lI11lI1l111I = this.II1Il11l111II11IIl(var19, var16, var12, var28, var4, 6, var18.I1Il1l1IlllII1llI11I1II1);
      return var18;
   }

   public static MotorNet Ill111IlI11l(InputStream var0) throws IOException {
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
      String var8 = var1.get("format").getAsString();
      if (!"neurotest-motor-v1".equals(var8)) {
         throw new IOException("формат " + var8 + ", ожидался neurotest-motor-v1");
      }

      MotorNet var3 = new MotorNet();
      JsonObject var4 = var1.getAsJsonObject("const");
      var3.II1llll1l111l11l11Illl1IIlIll = var4.get("p_ctx").getAsInt();
      var3.l111I1llII1l = var4.get("n_sum").getAsInt();
      var3.lIIl1IlIl1II = var4.get("n_geom").getAsInt();
      var3.IlI1I1l1III11llIII11l1l1l11 = var4.get("n_out").getAsInt();
      var3.l11llII1I = var4.get("m_core").getAsInt();
      var3.lIl1I1Il1lII1I11l1IIll1lIIlI = var4.get("k_mix").getAsInt();
      var3.II111l11IlIlII111Il = var4.get("hid").getAsInt();
      var3.l1I1IlIII1I1lI11IIII = var4.get("n_u").getAsInt();
      var3.IIIlllIl1ll1llIl1Ill1I = var4.get("c_max").getAsDouble();
      var3.I1IIl11Il1 = var4.get("b_max").getAsDouble();
      var3.ll1IIII11lIllI11l11IIllIIllI = var4.get("k_max").getAsDouble();
      var3.Il1IIl1l1llIl = var4.get("s_min").getAsDouble();
      var3.I11l1IlII1lIIl1lI1IlII111 = var4.has("s_rel") ? var4.get("s_rel").getAsDouble() : 0.0;
      var3.l1IIlIIIIlllIl = var4.get("scale").getAsDouble();
      var3.IIIl11I1I11Il11lIl11I11I11 = var4.get("mdpc_train").getAsDouble();
      JsonObject var5 = var1.getAsJsonObject("weights");
      var3.II1lllllII11IIlIlII1l11I1l1I1 = PotionItemFilter(var5, "cond.0.weight");
      var3.lIlIlI1111IllI1lII11Il1l1I1 = NbtItemFilter(var5, "cond.0.bias");
      var3.ll1111lllIIlIIIIl1I1I1 = PotionItemFilter(var5, "cond.2.weight");
      var3.lIll1II1III1I1 = NbtItemFilter(var5, "cond.2.bias");
      var3.II1llI1IIlIIllIIll = PotionItemFilter(var5, "cell.weight_ih");
      var3.I111I1l1lIl1IIl11 = PotionItemFilter(var5, "cell.weight_hh");
      var3.ll11III1llI = NbtItemFilter(var5, "cell.bias_ih");
      var3.IlIlll111lll = NbtItemFilter(var5, "cell.bias_hh");
      var3.ll11I11l11I1IlllI1I1 = PotionItemFilter(var5, "head.weight");
      var3.l11l1111I1I11I1Il = NbtItemFilter(var5, "head.bias");
      var3.IlI11lI1I1lII1 = NbtItemFilter(var5, "rest.weight");
      var3.l1l1II1lllll1Il1111I1ll1Ill1l = NbtItemFilter(var5, "rest.bias")[0];
      l1I1IlllIlI(var3.II1lllllII11IIlIlII1l11I1l1I1[0].length == var3.II1llll1l111l11l11Illl1IIlIll * 2 + var3.l111I1llII1l + var3.lIIl1IlIl1II, "вход cond");
      l1I1IlllIlI(
         var3.II1llI1IIlIIllIIll.length == 3 * var3.II111l11IlIlII111Il && var3.II1llI1IIlIIllIIll[0].length == 8 + var3.II111l11IlIlII111Il, "вход GRU"
      );
      l1I1IlllIlI(var3.ll11I11l11I1IlllI1I1.length == var3.IlI1I1l1III11llIII11l1l1l11, "голова");
      var3.llI1lIII(var1);
      return var3;
   }

   double[] l1I1IlllIlI(double[][] var1) {
      int var2 = var1.length;
      double[] var3 = new double[var2];

      for (int var4 = 0; var4 < var2; var4++) {
         var3[var4] = Math.abs(var1[var4][0]) + Math.abs(var1[var4][1]) == 0.0 ? 1.0 : 0.0;
      }

      double[] var18 = new double[this.l111I1llII1l];
      int var5 = 0;

      for (int var9 : new int[]{3, 10, this.II1llll1l111l11l11Illl1IIlIll}) {
         double var10 = 0.0;
         double var12 = 0.0;
         double var14 = 0.0;

         for (int var16 = var2 - var9; var16 < var2; var16++) {
            var10 += Math.abs(var1[var16][0]);
            var12 += Math.abs(var1[var16][1]);
            var14 += var3[var16];
         }

         var18[var5++] = var10 / var9;
         var18[var5++] = var12 / var9;
         var18[var5++] = var14 / var9;
      }

      double var22 = 0.0;
      double var23 = 0.0;
      int var24 = 0;
      double var11 = 0.0;

      for (int var13 = 0; var13 < var2; var13++) {
         double var25 = 1.0 - var3[var13];
         var11 += var25;
         var22 = Math.max(var22, var25 * var13);
         double var26 = var25 * (var13 + 1.0);
         if (var26 > var23) {
            var23 = var26;
            var24 = var13;
         }
      }

      var18[var5++] = (var2 - 1.0 - var22) / this.II1llll1l111l11l11Illl1IIlIll;
      var18[var5] = Math.abs(var1[var24][0]) * (var11 > 0.0 ? 1.0 : 0.0);
      return var18;
   }

   double II1Il11l111II11IIl(double[] var1, double var2, double var4, boolean var6, double[] var7, int var8, double[] var9) {
      double[] var10 = l1I1IlllIlI(this.ll11I11l11I1IlllI1I1, var1, this.l11l1111I1I11I1Il);
      System.arraycopy(var10, 0, var9, 0, var10.length);
      double var11 = var10[0];
      double var13 = var10[1];
      double[] var15 = new double[this.l11llII1I + 1];
      System.arraycopy(var10, 2, var15, 0, this.l11llII1I + 1);
      int var16 = 2 + this.l11llII1I + 1;
      double[] var17 = new double[this.lIl1I1Il1lII1I11l1IIll1lIIlI];
      double[] var18 = new double[this.lIl1I1Il1lII1I11l1IIll1lIIlI];
      double[] var19 = new double[this.lIl1I1Il1lII1I11l1IIll1lIIlI];
      boolean var20 = var7[var8 + 1] < PotionItemFilter(var13);
      double var21 = var20 ? -var4 : var4;
      boolean var23 = var21 == Math.signum(var2) && var2 != 0.0;
      double var24 = var23 ? Math.abs(var2) : 0.0;

      for (int var26 = 0; var26 < this.lIl1I1Il1lII1I11l1IIll1lIIlI; var26++) {
         var17[var26] = var10[var16 + var26];
         double var27 = this.ll1IIII11lIllI11l11IIllIIllI * PotionItemFilter(var10[var16 + 2 * this.lIl1I1Il1lII1I11l1IIll1lIIlI + var26]);
         double var29 = this.I1IIl11Il1 * PotionItemFilter(var10[var16 + 3 * this.lIl1I1Il1lII1I11l1IIll1lIIlI + var26]);
         var18[var26] = var27 * var24 + var29;
         var19[var26] = Math.log(
            NetRegionManager(var10[var16 + this.lIl1I1Il1lII1I11l1IIll1lIIlI + var26])
               + this.Il1IIl1l1llIl
               + this.I11l1IlII1lIIl1lI1IlII111 * var18[var26]
         );
      }

      boolean var31 = var7[var8] < PotionItemFilter(var11);
      double var32 = this.II1Il11l111II11IIl(var15, var17, var18, var19, var7[var8 + 2], var7[var8 + 3], var7[var8 + 4]);
      double var33 = var31 ? 0.0 : var21 * var32;
      return var6 ? 0.0 : var33;
   }

   static double NetRegionManager(double var0) {
      if (__avt == 23070) {
         return var0 > 20.0 ? var0 : Math.log1p(Math.exp(var0));
      } else {
         throw new IllegalStateException();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   static void PotionItemFilter(String var0, String var1) {
   }

   public double[] II1Il11l111II11IIl(double[] var1, double var2, double[] var4) {
      if (this.lIIl1IlIl1II == var1.length) {
         return var1;
      }

      if (this.lIIl1IlIl1II != var1.length + 3) {
         throw new IllegalStateException("раскладка геометрии: модель ждёт " + this.lIIl1IlIl1II);
      }

      double var5 = Math.toRadians(var2);
      double var7 = -var4[0] * Math.sin(var5) + var4[2] * Math.cos(var5);
      double var9 = -var4[0] * Math.cos(var5) - var4[2] * Math.sin(var5);
      double[] var11 = Arrays.copyOf(var1, this.lIIl1IlIl1II);
      var11[var1.length] = Math.tanh(var7 / 0.3);
      var11[var1.length + 1] = Math.tanh(var9 / 0.3);
      var11[var1.length + 2] = Math.tanh(var4[1] / 0.3);
      return var11;
   }

   public static double[] II1Il11l111II11IIl(double var0, double var2, double[] var4, double[] var5, double[] var6, double var7, double var9, double var11) {
      double var13 = var5[3] - var5[0];
      double var15 = (var5[0] + var5[3]) / 2.0;
      double var17 = (var5[1] + var5[4]) / 2.0;
      double var19 = (var5[2] + var5[5]) / 2.0;
      double var21 = var15 - var4[0];
      double var23 = var17 - var4[1];
      double var25 = var19 - var4[2];
      double var27 = Math.sqrt(var21 * var21 + var25 * var25 + 1.0E-12);
      double var29 = Math.toDegrees(Math.atan2(-var21, var25));
      double var31 = Math.toDegrees(Math.atan2(-var23, var27));
      double var33 = Math.toDegrees(Math.atan2(var13 * 0.5, var27));
      double var35 = Math.toDegrees(Math.atan2(-(var5[4] - var4[1]), var27));
      double var37 = Math.toDegrees(Math.atan2(-(var5[1] - var4[1]), var27));
      double var39 = 0.5 * Math.abs(var37 - var35);
      double var41 = l1IIl11lI(var29 - var0 + 180.0, 360.0) - 180.0;
      double var43 = var31 - var2;
      double var45 = Math.sqrt(var41 * var41 + var43 * var43 + 1.0E-12);
      return new double[]{
         I1lIIII1III1lIlIl1l(var41 / Math.max(var33, 0.001), 12.0),
         I1lIIII1III1lIlIl1l(var43 / Math.max(var39, 0.001), 12.0),
         Math.log1p(var45) / 5.0,
         var41 / var45,
         var43 / var45,
         Math.log1p(var33) / 3.0,
         Math.log1p(var39) / 3.0,
         var6[0],
         var6[1],
         var6[2],
         var6[3],
         var6[4],
         var7,
         var9,
         var11
      };
   }

   public static final class II1Il11l111II11IIl {
      public double I1ll1IIlIl11111lIlIIIIIIlllI1l;
      public double l1lIIlIl1I11lI11lI1l111I;
      public double l11lllI1IIl1lI1II1lI1l1I1l1lII;
      public double[] lIllI11ll1;
      public double[] I1Il1l1IlllII1llI11I1II1;
      private static final int __avt = 0;

      private static int __aetherealVaultGate() {
         return 0;
      }
   }
}
