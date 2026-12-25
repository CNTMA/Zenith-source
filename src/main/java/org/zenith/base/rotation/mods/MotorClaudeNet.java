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
import net.minecraft.util.math.Vec3d;
import org.zenith.Rotation;

public final class MotorClaudeNet {
   public static final String I11lIIIIIlI1IllI1 = "neurotest-motor-claude-v1";
   static final double lIIIIII1IIl = 1.0E-7;
   int II111l11IlIlII111Il;
   int I11I11l1lI1Il1l1;
   int IlI1I1l1III11llIII11l1l1l11;
   int ll1lIlllII1l1lI1;
   int I1IlI1lIIlll1l1lI11111lIlI;
   int l11llII1I;
   int lIl1I1Il1lII1I11l1IIll1lIIlI;
   int l1l1llIIIlII11ll;
   int l1I1IlIII1I1lI11IIII;
   double I11l11l1Il11l1;
   double lIllIII1IIII1Il1III1IlI11;
   double l1IllI11llllII1l1l1;
   double II11lIII1II11Il1l11l1III1;
   double IllI11Ill1lIIlI1111;
   double lll1I1I1IlI11I1ll;
   double lll1llIIIl;
   double ll1IIII11lIllI11l11IIllIIllI;
   double lIl1IlllI1II11llllI1IIl1lIlI;
   double I11llI1IIlIIlIll1lll;
   double Il1IIl1l1llIl;
   double I11l1IlII1lIIl1lI1IlII111;
   double IIIlllIl1ll1llIl1Ill1I;
   double I11I1IllllIl11l11ll11I1;
   double I1lIIlII1Il1Illl11IIIIlI1;
   double l111lI1IIIlIlllIl1l1IlI;
   double[][] Illll11Il1lll1II1IIII;
   double[][] II1llI1IIlIIllIIll;
   double[][] I111I1l1lIl1IIl11;
   double[][] II1I1IIIII1l1I;
   double[][] IlIl1Il1l11l;
   double[][] lIl11I111llI;
   double[][] I1I1l11l1ll1;
   double[] IIlI1IIII1IIl1ll1lIl;
   double[] ll11III1llI;
   double[] IlIlll111lll;
   double[] II11I11II1;
   double[] l1I11lII11l1lIllllll1l;
   double[] l11IIIIIl11l1llIlIIIIII;
   double[] l1I1I11llllIIlIIIIII11;
   public String lIlIIII11llIllI1lIlIl = "";
   private static final int __avt = 23070;

   public static void main(String[] var0) throws Exception {
      MotorClaudeNet var1 = CaptchaLogger(Path.of(var0[0]));
      System.out.println(var1.lIlIIII11llIllI1lIlIl);
      System.out
         .println("ок: скрытых " + var1.II111l11IlIlII111Il + ", признаков " + var1.I11I11l1lI1Il1l1 + ", K по умолчанию " + var1.l111lI1IIIlIlllIl1l1IlI);
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   double l1I1lI1I11(double var1) {
      return Math.signum(var1) * this.CloudAvatarApi(var1) / 3.0;
   }

   static double asinh(double var0) {
      return Math.log(var0 + Math.sqrt(var0 * var0 + 1.0));
   }

   double[] l1I1IlllIlI(double[][] var1, double[] var2, double[][] var3, double[] var4, double[] var5) {
      double[] var6 = II1Il11l111II11IIl(var3, var4, lIll1Il1lll111l11l1I1llllI(II1Il11l111II11IIl(var1, var2, var5)));
      if (this.I1lIIlII1Il1Illl11IIIIlI1 != 1.0) {
         int var7 = 2 + this.l11llII1I + 1;

         for (int var8 = 2; var8 < var7 + this.lIl1I1Il1lII1I11l1IIll1lIIlI; var8++) {
            var6[var8] /= this.I1lIIlII1Il1Illl11IIIIlI1;
         }
      }

      return var6;
   }

   static double I1l1llll1llIlIl1II11II(double var0) {
      return var0 > 0.0 ? var0 + Math.log1p(Math.exp(-var0)) : Math.log1p(Math.exp(var0));
   }

   static double PotionItemFilter(double var0) {
      if (__avt == 23070) {
         return 1.0 / (1.0 + Math.exp(-var0));
      } else {
         throw new IllegalStateException();
      }
   }

   double[] l1I1IlllIlI(double[] var1, double[] var2) {
      double[] var3 = II1Il11l111II11IIl(this.II1llI1IIlIIllIIll, this.ll11III1llI, var1);
      double[] var4 = II1Il11l111II11IIl(this.I111I1l1lIl1IIl11, this.IlIlll111lll, var2);
      double[] var5 = new double[this.II111l11IlIlII111Il];

      for (int var6 = 0; var6 < this.II111l11IlIlII111Il; var6++) {
         double var7 = PotionItemFilter(var3[var6] + var4[var6]);
         double var9 = PotionItemFilter(var3[this.II111l11IlIlII111Il + var6] + var4[this.II111l11IlIlII111Il + var6]);
         double var11 = Math.tanh(var3[2 * this.II111l11IlIlII111Il + var6] + var7 * var4[2 * this.II111l11IlIlII111Il + var6]);
         var5[var6] = (1.0 - var9) * var11 + var9 * var2[var6];
      }

      return var5;
   }

   static int l1I1IlllIlI(double[] var0, double var1) {
      double[] var3 = I1I1lI111lII1(var0);
      double var4 = 0.0;

      for (int var6 = 0; var6 < var3.length; var6++) {
         var4 += Math.exp(var3[var6]);
         if (var4 > var1) {
            return var6;
         }
      }

      return var3.length - 1;
   }

   public int I1l11IIl11IllIl11I11II11l1II1l() {
      return this.l1l1llIIIlII11ll;
   }

   static double[] II1Il11l111II11IIl(double[][] var0, double[] var1, double[] var2) {
      double[] var3 = new double[var0.length];

      for (int var4 = 0; var4 < var0.length; var4++) {
         double var5 = 0.0;
         double[] var7 = var0[var4];

         for (int var8 = 0; var8 < var7.length; var8++) {
            var5 += var7[var8] * var2[var8];
         }

         var3[var4] = var5 + var1[var4];
      }

      return var3;
   }

   public double ll1IlI1() {
      return this.l111lI1IIIlIlllIl1l1IlI;
   }

   void II1Il11l111II11IIl(MotorClaudeNet.II1Il11l111II11IIl var1, double[] var2) {
      boolean var3 = true;

      for (int var4 = 0; var4 < 2; var4++) {
         boolean var5 = var2[var4] == 0.0;
         double var6 = Math.signum(var2[var4]);
         boolean var8 = !var5 && var1.Ill1IlI1IlIll1l11I1lIllI1lI[var4] != 0.0 && var6 != var1.Ill1IlI1IlIll1l11I1lIllI1lI[var4];
         var1.lllI1l11111l1IIII111II1IlI1l[var4] = var5 ? var1.lllI1l11111l1IIII111II1IlI1l[var4] + 1.0 : 0.0;
         var1.llll1llIllIIllI1llll1I1I[var4] = var8 ? 0.0 : var1.llll1llIllIIllI1llll1I1I[var4] + 1.0;
         if (!var5) {
            var1.Ill1IlI1IlIll1l11I1lIllI1lI[var4] = var6;
            var1.IIlI11Il11l[var4] = Math.abs(var2[var4]);
         }

         var3 &= var5;
      }

      var1.l11lIlllIII1Il1Il = var3 ? 0.0 : var1.l11lIlllIII1Il1Il + 1.0;
      var1.III1lIIIl11 = var3 ? var1.III1lIIIl11 + 1.0 : 0.0;

      for (int var9 = 0; var9 + 1 < this.ll1lIlllII1l1lI1; var9++) {
         var1.lIIl1l1I1Il1l1l1IllIIllI1II[var9][0] = var1.lIIl1l1I1Il1l1l1IllIIllI1II[var9 + 1][0];
         var1.lIIl1l1I1Il1l1l1IllIIllI1II[var9][1] = var1.lIIl1l1I1Il1l1l1IllIIllI1II[var9 + 1][1];
      }

      var1.lIIl1l1I1Il1l1l1IllIIllI1II[this.ll1lIlllII1l1lI1 - 1][0] = var2[0];
      var1.lIIl1l1I1Il1l1l1IllIIllI1II[this.ll1lIlllII1l1lI1 - 1][1] = var2[1];
   }

   static double[] NbtItemFilter(JsonObject var0, String var1) throws IOException {
      JsonElement var2 = var0.get(var1);
      if (var2 == null) {
         throw new IOException("нет весов " + var1);
      } else {
         return IIl1IlII1III1IIl1IIl(var2.getAsJsonArray());
      }
   }

   public Rotation main(Vec3d var1) {
      return null;
   }

   void llI1lIII(JsonObject var1) throws IOException {
      double var2 = var1.get("g").getAsDouble();
      double var4 = var1.get("log_k").getAsDouble();
      MotorClaudeNet.II1Il11l111II11IIl var6 = this.l1111111llII1lI();
      double var7 = 0.0;
      double var9 = 0.0;
      int var11 = 0;
      int var12 = 0;

      for (JsonElement var14 : var1.getAsJsonArray("ticks")) {
         JsonObject var15 = var14.getAsJsonObject();
         double[] var16 = var15.get("force").isJsonNull() ? null : IIl1IlII1III1IIl1IIl(var15.getAsJsonArray("force"));
         MotorClaudeNet.l1I1IlllIlI var17 = this.II1Il11l111II11IIl(
            var6,
            IIl1IlII1III1IIl1IIl(var15.getAsJsonArray("r")),
            IIl1IlII1III1IIl1IIl(var15.getAsJsonArray("bvel")),
            var15.get("pitch").getAsDouble(),
            var2,
            var4,
            IIl1IlII1III1IIl1IIl(var15.getAsJsonArray("u")),
            var16
         );
         var7 = Math.max(var7, IllI1l1l1(var17.Ill1l1lI11Ill, IIl1IlII1III1IIl1IIl(var15.getAsJsonArray("x"))));
         var9 = Math.max(var9, IllI1l1l1(var17.lIllI11ll1, IIl1IlII1III1IIl1IIl(var15.getAsJsonArray("oy"))));
         var9 = Math.max(var9, IllI1l1l1(var17.I1Il1l1IlllII1llI11I1II1, IIl1IlII1III1IIl1IIl(var15.getAsJsonArray("op"))));
         double[] var18 = IIl1IlII1III1IIl1IIl(var15.getAsJsonArray("c"));
         if (var17.lIIIIIIll != var18[0] || var17.l1l111I11II1II != var18[1]) {
            var11++;
         }

         var12++;
      }

      this.lIlIIII11llIllI1lIlIl = String.format(
         "мотор Claude: признаки сошлись до %.2e, выходы голов до %.2e, счета совпали в %range из %range", var7, var9, var12 - var11, var12
      );
      if (var7 > 1.0E-7 || var9 > 1.0E-7 || var11 > 0) {
         throw new IOException("ЭТАЛОН РАЗОШЁЛСЯ — " + this.lIlIIII11llIllI1lIlIl);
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

   double CloudAvatarApi(double var1) {
      return Math.log1p(Math.abs(var1) / this.I11l11l1Il11l1);
   }

   static double IllI1l1l1(double[] var0, double[] var1) {
      if (var0.length != var1.length) {
         return Double.POSITIVE_INFINITY;
      }

      double var2 = 0.0;

      for (int var4 = 0; var4 < var0.length; var4++) {
         var2 = Math.max(var2, Math.abs(var0[var4] - var1[var4]));
      }

      return var2;
   }

   static double[] IIl1IlII1III1IIl1IIl(JsonArray var0) {
      double[] var1 = new double[var0.size()];

      for (int var2 = 0; var2 < var0.size(); var2++) {
         var1[var2] = var0.get(var2).getAsDouble();
      }

      return var1;
   }

   static double[] lIll1Il1lll111l11l1I1llllI(double[] var0) {
      double[] var1 = new double[var0.length];

      for (int var2 = 0; var2 < var0.length; var2++) {
         var1[var2] = CaptchaLogger(var0[var2]);
      }

      return var1;
   }

   double II1Il11l111II11IIl(double[] var1, double var2, double var4, double[] var6, int var7) {
      boolean var8 = var6[var7] < PotionItemFilter(var1[0]);
      boolean var9 = var6[var7 + 1] < PotionItemFilter(var1[1]);
      double var10 = var9 ? -var4 : var4;
      double[] var12 = new double[this.l11llII1I + 1];
      System.arraycopy(var1, 2, var12, 0, this.l11llII1I + 1);
      int var13 = l1I1IlllIlI(var12, var6[var7 + 2]);
      double var14;
      if (var13 < this.l11llII1I) {
         var14 = var13 + 1.0;
      } else {
         double var16 = var2 != 0.0 && Math.signum(var2) == var10 ? Math.abs(var2) : 0.0;
         int var18 = 2 + this.l11llII1I + 1;
         double[] var19 = new double[this.lIl1I1Il1lII1I11l1IIll1lIIlI];
         double[] var20 = new double[this.lIl1I1Il1lII1I11l1IIll1lIIlI];
         double[] var21 = new double[this.lIl1I1Il1lII1I11l1IIll1lIIlI];
         double[] var22 = new double[this.lIl1I1Il1lII1I11l1IIll1lIIlI];

         for (int var23 = 0; var23 < this.lIl1I1Il1lII1I11l1IIll1lIIlI; var23++) {
            var19[var23] = var1[var18 + var23];
         }

         double[] var33 = I1I1lI111lII1(var19);
         double var24 = this.l11llII1I + 0.5;

         for (int var26 = 0; var26 < this.lIl1I1Il1lII1I11l1IIll1lIIlI; var26++) {
            double var27 = this.ll1IIII11lIllI11l11IIllIIllI * PotionItemFilter(var1[var18 + 2 * this.lIl1I1Il1lII1I11l1IIll1lIIlI + var26]);
            double var29 = Math.exp(
               Math.max(this.lIl1IlllI1II11llllI1IIl1lIlI, Math.min(this.I11llI1IIlIIlIll1lll, var1[var18 + 3 * this.lIl1I1Il1lII1I11l1IIll1lIIlI + var26]))
            );
            var20[var26] = var27 * var16 + var29;
            var21[var26] = (
                  I1l1llll1llIlIl1II11II(var1[var18 + this.lIl1I1Il1lII1I11l1IIll1lIIlI + var26])
                     + this.Il1IIl1l1llIl
                     + this.I11l1IlII1lIIl1lI1IlII111 * var20[var26]
               )
               * this.I11I1IllllIl11l11ll11I1;
            var22[var26] = var33[var26] + SkullItemFilter(-(var24 - var20[var26]) / var21[var26]);
         }

         int var34 = l1I1IlllIlI(var22, var6[var7 + 3]);
         double var35 = PotionItemFilter((var24 - var20[var34]) / var21[var34]);
         double var36 = Math.min(Math.max(var35 + (1.0 - var35) * var6[var7 + 4], 1.0E-6), 0.999999);
         double var31 = var20[var34] + var21[var34] * (Math.log(var36) - Math.log1p(-var36));
         var14 = Math.min(Math.max(Math.rint(var31), this.l11llII1I + 1.0), this.IIIlllIl1ll1llIl1Ill1I);
      }

      return var8 ? 0.0 : var10 * var14;
   }

   static double CaptchaLogger(double var0) {
      return var0 > 0.0 ? var0 : Math.expm1(var0);
   }

   static void l1I1IlllIlI(boolean var0, String var1) throws IOException {
      if (!var0) {
         throw new IOException("не тот размер: " + var1);
      }
   }

   static double SkullItemFilter(double var0) {
      return var0 >= 0.0 ? -Math.log1p(Math.exp(-var0)) : var0 - Math.log1p(Math.exp(var0));
   }

   public static MotorClaudeNet CaptchaLogger(Path var0) throws IOException {
      try (InputStream var1 = Files.newInputStream(var0)) {
         return MojangApi(var1);
      }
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

   double[] II1Il11l111II11IIl(MotorClaudeNet.II1Il11l111II11IIl var1, double[] var2, double[] var3, double var4, double var6, double var8) {
      double[] var10 = new double[this.I11I11l1lI1Il1l1];
      int var11 = 0;
      double[][] var12 = var1.lIIl1l1I1Il1l1l1IllIIllI1II;
      double[] var13 = var12[this.ll1lIlllII1l1lI1 - 1];
      double[] var14 = var12[this.ll1lIlllII1l1lI1 - 2];
      double[] var15 = var12[this.ll1lIlllII1l1lI1 - 3];

      for (int var16 = 0; var16 < 2; var16++) {
         var10[var11++] = this.l1I1lI1I11(var13[var16]);
      }

      for (int var40 = 0; var40 < 2; var40++) {
         var10[var11++] = this.l1I1lI1I11(var14[var40]);
      }

      for (int var41 = 0; var41 < 2; var41++) {
         var10[var11++] = this.l1I1lI1I11(var15[var41]);
      }

      for (int var42 = 0; var42 < 2; var42++) {
         var10[var11++] = this.l1I1lI1I11(var13[var42] - 2.0 * var14[var42] + var15[var42]);
      }

      for (int var43 = 0; var43 < 2; var43++) {
         var10[var11++] = Math.log1p(var1.lllI1l11111l1IIII111II1IlI1l[var43]) / 3.0;
      }

      for (int var44 = 0; var44 < 2; var44++) {
         var10[var11++] = Math.log1p(var1.llll1llIllIIllI1llll1I1I[var44]) / 3.0;
      }

      for (int var45 = 0; var45 < 2; var45++) {
         double var17 = Double.NEGATIVE_INFINITY;

         for (int var19 = this.ll1lIlllII1l1lI1 - this.I1IlI1lIIlll1l1lI11111lIlI; var19 < this.ll1lIlllII1l1lI1; var19++) {
            var17 = Math.max(var17, this.CloudAvatarApi(var12[var19][var45]));
         }

         var10[var11++] = (this.CloudAvatarApi(var12[this.ll1lIlllII1l1lI1 - 1][var45]) - var17) / 3.0;
      }

      for (int var46 = 0; var46 < 2; var46++) {
         var10[var11++] = this.CloudAvatarApi(var1.IIlI11Il11l[var46]) / 3.0;
      }

      for (int var54 : new int[]{3, 10, 30}) {
         for (int var20 = 0; var20 < 2; var20++) {
            double var21 = 0.0;

            for (int var23 = this.ll1lIlllII1l1lI1 - var54; var23 < this.ll1lIlllII1l1lI1; var23++) {
               var21 += this.CloudAvatarApi(var12[var23][var20]);
            }

            var10[var11++] = var21 / var54 / 3.0;
         }
      }

      for (int var55 : new int[]{3, 10, 30}) {
         double var56 = 0.0;

         for (int var22 = this.ll1lIlllII1l1lI1 - var55; var22 < this.ll1lIlllII1l1lI1; var22++) {
            var56 += var12[var22][0] == 0.0 && var12[var22][1] == 0.0 ? 1.0 : 0.0;
         }

         var10[var11++] = var56 / var55;
      }

      var10[var11++] = Math.min(var1.l11lIlllIII1Il1Il, this.lIllIII1IIII1Il1III1IlI11) / this.lIllIII1IIII1Il1III1IlI11;
      var10[var11++] = Math.tanh(var1.l11lIlllIII1Il1Il / this.l1IllI11llllII1l1l1);
      var10[var11++] = Math.min(var1.III1lIIIl11, this.lIllIII1IIII1Il1III1IlI11) / this.lIllIII1IIII1Il1III1IlI11;
      var10[var11++] = Math.tanh(var1.III1lIIIl11 / this.l1IllI11llllII1l1l1);
      double[] var49 = new double[]{
         Math.abs(var2[0]) < this.II11lIII1II11Il1l11l1III1 ? 0.0 : var2[0], Math.abs(var2[1]) < this.II11lIII1II11Il1l11l1III1 ? 0.0 : var2[1]
      };
      double var52 = Math.sqrt(var49[0] * var49[0] + var49[1] * var49[1]);
      var10[var11++] = this.l1I1lI1I11(var49[0]);
      var10[var11++] = this.l1I1lI1I11(var49[1]);
      var10[var11++] = var49[0] / (var52 + this.IllI11Ill1lIIlI1111);
      var10[var11++] = var49[1] / (var52 + this.IllI11Ill1lIIlI1111);
      var10[var11++] = asinh(var52) / 3.0;
      var10[var11++] = Math.signum(var13[0]) * Math.signum(var49[0]);
      var10[var11++] = Math.signum(var13[1]) * Math.signum(var49[1]);
      var10[var11++] = this.l1I1lI1I11(var3[0]);
      var10[var11++] = this.l1I1lI1I11(var3[1]);
      var10[var11++] = var4 - this.lll1I1I1IlI11I1ll;
      var10[var11++] = var6 / 90.0;
      var10[var11++] = var8 - this.lll1llIIIl;
      if (var11 != this.I11I11l1lI1Il1l1) {
         throw new IllegalStateException("признаков " + var11 + ", ждём " + this.I11I11l1lI1Il1l1);
      } else {
         return var10;
      }
   }

   public static MotorClaudeNet MojangApi(InputStream var0) throws IOException {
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
      if (!"neurotest-motor-claude-v1".equals(var8)) {
         throw new IOException("формат " + var8 + ", ожидался neurotest-motor-claude-v1");
      }

      MotorClaudeNet var3 = new MotorClaudeNet();
      JsonObject var4 = var1.getAsJsonObject("const");
      var3.II111l11IlIlII111Il = var4.get("hid").getAsInt();
      var3.I11I11l1lI1Il1l1 = var4.get("n_feat").getAsInt();
      var3.IlI1I1l1III11llIII11l1l1l11 = var4.get("n_out").getAsInt();
      var3.ll1lIlllII1l1lI1 = var4.get("hist").getAsInt();
      var3.I1IlI1lIIlll1l1lI11111lIlI = var4.get("peak").getAsInt();
      var3.l11llII1I = var4.get("m_core").getAsInt();
      var3.lIl1I1Il1lII1I11l1IIll1lIIlI = var4.get("k_mix").getAsInt();
      var3.l1l1llIIIlII11ll = var4.get("warm").getAsInt();
      var3.l1I1IlIII1I1lI11IIII = var4.get("n_u").getAsInt();
      var3.I11l11l1Il11l1 = var4.get("sc").getAsDouble();
      var3.lIllIII1IIII1Il1III1IlI11 = var4.get("fine").getAsDouble();
      var3.l1IllI11llllII1l1l1 = var4.get("coarse").getAsDouble();
      var3.II11lIII1II11Il1l11l1III1 = var4.get("r_eps").getAsDouble();
      var3.IllI11Ill1lIIlI1111 = var4.get("dir_eps").getAsDouble();
      var3.lll1I1I1IlI11I1ll = var4.get("log_k0").getAsDouble();
      var3.lll1llIIIl = var4.get("log_g0").getAsDouble();
      var3.ll1IIII11lIllI11l11IIllIIllI = var4.get("k_max").getAsDouble();
      var3.lIl1IlllI1II11llllI1IIl1lIlI = var4.get("b_log_lo").getAsDouble();
      var3.I11llI1IIlIIlIll1lll = var4.get("b_log_hi").getAsDouble();
      var3.Il1IIl1l1llIl = var4.get("s_min").getAsDouble();
      var3.I11l1IlII1lIIl1lI1IlII111 = var4.get("s_rel").getAsDouble();
      var3.IIIlllIl1ll1llIl1Ill1I = var4.get("c_max").getAsDouble();
      var3.I11I1IllllIl11l11ll11I1 = var4.get("tau").getAsDouble();
      var3.I1lIIlII1Il1Illl11IIIIlI1 = var4.get("temp_d").getAsDouble();
      var3.l111lI1IIIlIlllIl1l1IlI = var4.get("k_default").getAsDouble();
      JsonObject var5 = var1.getAsJsonObject("weights");
      var3.Illll11Il1lll1II1IIII = PotionItemFilter(var5, "inp.0.weight");
      var3.IIlI1IIII1IIl1ll1lIl = NbtItemFilter(var5, "inp.0.bias");
      var3.II1llI1IIlIIllIIll = PotionItemFilter(var5, "gru.weight_ih_l0");
      var3.I111I1l1lIl1IIl11 = PotionItemFilter(var5, "gru.weight_hh_l0");
      var3.ll11III1llI = NbtItemFilter(var5, "gru.bias_ih_l0");
      var3.IlIlll111lll = NbtItemFilter(var5, "gru.bias_hh_l0");
      var3.II1I1IIIII1l1I = PotionItemFilter(var5, "hy.0.weight");
      var3.II11I11II1 = NbtItemFilter(var5, "hy.0.bias");
      var3.IlIl1Il1l11l = PotionItemFilter(var5, "hy.2.weight");
      var3.l1I11lII11l1lIllllll1l = NbtItemFilter(var5, "hy.2.bias");
      var3.lIl11I111llI = PotionItemFilter(var5, "hp.0.weight");
      var3.l11IIIIIl11l1llIlIIIIII = NbtItemFilter(var5, "hp.0.bias");
      var3.I1I1l11l1ll1 = PotionItemFilter(var5, "hp.2.weight");
      var3.l1I1I11llllIIlIIIIII11 = NbtItemFilter(var5, "hp.2.bias");
      l1I1IlllIlI(var3.Illll11Il1lll1II1IIII[0].length == var3.I11I11l1lI1Il1l1 && var3.Illll11Il1lll1II1IIII.length == var3.II111l11IlIlII111Il, "вход");
      l1I1IlllIlI(var3.II1llI1IIlIIllIIll.length == 3 * var3.II111l11IlIlII111Il && var3.II1llI1IIlIIllIIll[0].length == var3.II111l11IlIlII111Il, "GRU вход");
      l1I1IlllIlI(
         var3.I111I1l1lIl1IIl11.length == 3 * var3.II111l11IlIlII111Il && var3.I111I1l1lIl1IIl11[0].length == var3.II111l11IlIlII111Il, "GRU состояние"
      );
      l1I1IlllIlI(var3.IlIl1Il1l11l.length == var3.IlI1I1l1III11llIII11l1l1l11 && var3.I1I1l11l1ll1.length == var3.IlI1I1l1III11llIII11l1l1l11, "головы");
      l1I1IlllIlI(var3.lIl11I111llI[0].length == var3.II111l11IlIlII111Il + 2, "голова pitch");
      var3.llI1lIII(var1.getAsJsonObject("ref"));
      return var3;
   }

   public MotorClaudeNet.l1I1IlllIlI II1Il11l111II11IIl(
      MotorClaudeNet.II1Il11l111II11IIl var1, double[] var2, double[] var3, double var4, double var6, double var8, double[] var10, double[] var11
   ) {
      MotorClaudeNet.l1I1IlllIlI var12 = new MotorClaudeNet.l1I1IlllIlI();
      var12.Ill1l1lI11Ill = this.II1Il11l111II11IIl(var1, var2, var3, var8, var4, Math.log(var6));
      var1.l11l1Illl1IlllI1lIlIl111 = this.l1I1IlllIlI(
         lIll1Il1lll111l11l1I1llllI(II1Il11l111II11IIl(this.Illll11Il1lll1II1IIII, this.IIlI1IIII1IIl1ll1lIl, var12.Ill1l1lI11Ill)),
         var1.l11l1Illl1IlllI1lIlIl111
      );
      double[] var13 = new double[]{
         var1.Ill1IlI1IlIll1l11I1lIllI1lI[0] == 0.0 ? 1.0 : var1.Ill1IlI1IlIll1l11I1lIllI1lI[0],
         var1.Ill1IlI1IlIll1l11I1lIllI1lI[1] == 0.0 ? 1.0 : var1.Ill1IlI1IlIll1l11I1lIllI1lI[1]
      };
      var12.lIllI11ll1 = this.l1I1IlllIlI(this.II1I1IIIII1l1I, this.II11I11II1, this.IlIl1Il1l11l, this.l1I11lII11l1lIllllll1l, var1.l11l1Illl1IlllI1lIlIl111);
      var12.lIIIIIIll = var11 != null ? var11[0] : this.II1Il11l111II11IIl(var12.lIllI11ll1, var1.IlI1Il1II11l[0], var13[0], var10, 0);
      double[] var14 = new double[this.II111l11IlIlII111Il + 2];
      System.arraycopy(var1.l11l1Illl1IlllI1lIlIl111, 0, var14, 0, this.II111l11IlIlII111Il);
      var14[this.II111l11IlIlII111Il] = this.l1I1lI1I11(var12.lIIIIIIll * var6);
      var14[this.II111l11IlIlII111Il + 1] = var12.lIIIIIIll == 0.0 ? 1.0 : 0.0;
      var12.I1Il1l1IlllII1llI11I1II1 = this.l1I1IlllIlI(this.lIl11I111llI, this.l11IIIIIl11l1llIlIIIIII, this.I1I1l11l1ll1, this.l1I1I11llllIIlIIIIII11, var14);
      var12.l1l111I11II1II = var11 != null ? var11[1] : this.II1Il11l111II11IIl(var12.I1Il1l1IlllII1llI11I1II1, var1.IlI1Il1II11l[1], var13[1], var10, 5);
      this.II1Il11l111II11IIl(var1, new double[]{var12.lIIIIIIll * var6, var12.l1l111I11II1II * var6});
      var1.IlI1Il1II11l[0] = var12.lIIIIIIll;
      var1.IlI1Il1II11l[1] = var12.l1l111I11II1II;
      return var12;
   }

   public int Il1I1IIIllIll1() {
      return this.l1I1IlIII1I1lI11IIII;
   }

   public MotorClaudeNet.II1Il11l111II11IIl l1111111llII1lI() {
      if (__avt == 23070) {
         return new MotorClaudeNet.II1Il11l111II11IIl();
      } else {
         throw new IllegalStateException();
      }
   }

   public final class II1Il11l111II11IIl {
      final double[][] lIIl1l1I1Il1l1l1IllIIllI1II = new double[MotorClaudeNet.this.ll1lIlllII1l1lI1][2];
      final double[] lllI1l11111l1IIII111II1IlI1l = new double[2];
      final double[] llll1llIllIIllI1llll1I1I = new double[2];
      final double[] Ill1IlI1IlIll1l11I1lIllI1lI = new double[2];
      final double[] IIlI11Il11l = new double[2];
      final double[] IlI1Il1II11l = new double[2];
      double l11lIlllIII1Il1Il;
      double III1lIIIl11;
      double[] l11l1Illl1IlllI1lIlIl111 = new double[MotorClaudeNet.this.II111l11IlIlII111Il];
      private static final int __avt = 0;

      private static int __aetherealVaultGate() {
         return 0;
      }
   }

   public static final class l1I1IlllIlI {
      public double lIIIIIIll;
      public double l1l111I11II1II;
      public double[] Ill1l1lI11Ill;
      public double[] lIllI11ll1;
      public double[] I1Il1l1IlllII1llI11I1II1;
      private static final int __avt = 0;

      private static int __aetherealVaultGate() {
         return 0;
      }
   }
}
