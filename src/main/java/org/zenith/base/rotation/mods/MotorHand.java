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

public final class MotorHand {
   public static final String I1l1Il1l1II = "neurotest-motor-hand-v1";
   int w;
   int II11lllI11I1llIIIl11IIIl11l;
   double IIIl1ll1l1Il1II11Ill1Il1l1I;
   double I11111lIlI11II1IlI1II1ll11I;
   double I1111ll1Il1lll1II1l1I1llll1l11;
   double l1l1II1IIl1llIIIlIlIlll1lII1I;
   double[] llllIlIll1l111II;
   double[][][] llI11l1I11ll1IIl1lII11Il1II;
   double[][] I11IIl11I11Il;
   public String lIlIIII11llIllI1lIlIl = "";
   private static final int __avt = 23070;

   public static MotorHand CloudAvatarApi(Path var0) throws IOException {
      try (InputStream var1 = Files.newInputStream(var0)) {
         return Animation(var1);
      }
   }

   int II1Il11l111II11IIl(MotorHand.II1Il11l111II11IIl var1, double[] var2, double var3) {
      double[] var5 = new double[]{
         lIIl11l111lIIl1ll(var2[0], this.l1l1II1IIl1llIIIlIlIlll1lII1I) * this.llllIlIll1l111II[0],
         lIIl11l111lIIl1ll(var2[1], this.l1l1II1IIl1llIIIlIlIlll1lII1I) * this.llllIlIll1l111II[1],
         lIIl11l111lIIl1ll(var1.I11lll1ll1lIlIl1Il1I1I[0], this.l1l1II1IIl1llIIIlIlIlll1lII1I) * this.llllIlIll1l111II[2],
         lIIl11l111lIIl1ll(var1.I11lll1ll1lIlIl1Il1I1I[1], this.l1l1II1IIl1llIIIlIlIlll1lII1I) * this.llllIlIll1l111II[3]
      };
      int var6 = this.II11lllI11I1llIIIl11IIIl11l;
      int[] var7 = new int[var6];
      double[] var8 = new double[var6];
      int var9 = 0;

      for (int var10 = 0; var10 < this.I11IIl11I11Il.length; var10++) {
         double[] var11 = this.I11IIl11I11Il[var10];
         double var12 = 0.0;

         for (int var14 = 0; var14 < 4; var14++) {
            double var15 = var11[var14] - var5[var14];
            var12 += var15 * var15;
         }

         if (var9 < var6 || var12 < var8[var9 - 1]) {
            int var17;
            for (var17 = var9 < var6 ? var9 : var6 - 1; var17 > 0 && var8[var17 - 1] > var12; var17--) {
               if (var17 < var6) {
                  var8[var17] = var8[var17 - 1];
                  var7[var17] = var7[var17 - 1];
               }
            }

            var8[var17] = var12;
            var7[var17] = var10;
            if (var9 < var6) {
               var9++;
            }
         }
      }

      return var7[Math.min(var6 - 1, (int)(var3 * var6))];
   }

   public MotorHand.II1Il11l111II11IIl lII11IlIl1l1I1IIl11II1llI() {
      if (__avt == 23070) {
         return new MotorHand.II1Il11l111II11IIl();
      } else {
         throw new IllegalStateException();
      }
   }

   static double lIIl11l111lIIl1ll(double var0, double var2) {
      if (__avt == 23070) {
         double var4 = var0 / var2;
         return Math.signum(var4) * Math.log(Math.abs(var4) + Math.sqrt(var4 * var4 + 1.0));
      } else {
         throw new IllegalStateException();
      }
   }

   public static MotorHand Animation(InputStream var0) throws IOException {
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
      String var18 = var1.get("format").getAsString();
      if (!"neurotest-motor-hand-v1".equals(var18)) {
         throw new IOException("формат " + var18 + ", ожидался neurotest-motor-hand-v1");
      }

      MotorHand var3 = new MotorHand();
      JsonObject var4 = var1.getAsJsonObject("params");
      var3.w = var4.get("w").getAsInt();
      var3.II11lllI11I1llIIIl11IIIl11l = var4.get("knn").getAsInt();
      var3.IIIl1ll1l1Il1II11Ill1Il1l1I = var4.get("alpha").getAsDouble();
      var3.I11111lIlI11II1IlI1II1ll11I = var4.get("slo").getAsDouble();
      var3.I1111ll1Il1lll1II1l1I1llll1l11 = var4.get("shi").getAsDouble();
      var3.l1l1II1IIl1llIIIlIlIlll1lII1I = var4.get("comp_c").getAsDouble();
      var3.llllIlIll1l111II = IIl1IlII1III1IIl1IIl(var4.getAsJsonArray("kw"));
      JsonArray var5 = var1.getAsJsonArray("seqs");
      JsonArray var6 = var1.getAsJsonArray("prev");
      int var7 = var5.size();
      var3.llI11l1I11ll1IIl1lII11Il1II = new double[var7][][];
      var3.I11IIl11I11Il = new double[var7][4];

      for (int var8 = 0; var8 < var7; var8++) {
         JsonArray var9 = var5.get(var8).getAsJsonArray();
         double[][] var10 = new double[var9.size()][];
         double var11 = 0.0;
         double var13 = 0.0;

         for (int var15 = 0; var15 < var10.length; var15++) {
            var10[var15] = IIl1IlII1III1IIl1IIl(var9.get(var15).getAsJsonArray());
            var11 += var10[var15][0];
            var13 += var10[var15][1];
         }

         if (var10.length != var3.w) {
            throw new IOException("отрезок " + var8 + " длиной " + var10.length + ", ждём " + var3.w);
         }

         var3.llI11l1I11ll1IIl1lII11Il1II[var8] = var10;
         double[] var19 = IIl1IlII1III1IIl1IIl(var6.get(var8).getAsJsonArray());
         var3.I11IIl11I11Il[var8][0] = lIIl11l111lIIl1ll(var11, var3.l1l1II1IIl1llIIIlIlIlll1lII1I) * var3.llllIlIll1l111II[0];
         var3.I11IIl11I11Il[var8][1] = lIIl11l111lIIl1ll(var13, var3.l1l1II1IIl1llIIIlIlIlll1lII1I) * var3.llllIlIll1l111II[1];
         var3.I11IIl11I11Il[var8][2] = lIIl11l111lIIl1ll(var19[0], var3.l1l1II1IIl1llIIIlIlIlll1lII1I) * var3.llllIlIll1l111II[2];
         var3.I11IIl11I11Il[var8][3] = lIIl11l111lIIl1ll(var19[1], var3.l1l1II1IIl1llIIIlIlIlll1lII1I) * var3.llllIlIll1l111II[3];
      }

      var3.llI1lIII(var1.getAsJsonObject("ref"));
      return var3;
   }

   static double[] IIl1IlII1III1IIl1IIl(JsonArray var0) {
      double[] var1 = new double[var0.size()];

      for (int var2 = 0; var2 < var0.size(); var2++) {
         var1[var2] = var0.get(var2).getAsDouble();
      }

      return var1;
   }

   public double[] II1Il11l111II11IIl(MotorHand.II1Il11l111II11IIl var1, double[] var2, double[] var3, double var4, double var6) {
      double var8 = II1Il11l111II11IIl(var2[0] - var3[0]);
      double var10 = var2[1] - var3[1];
      double var12 = 0.0;
      double var14 = 0.0;
      if (var1.l11l11lI1Ill1l11III1lI11ll != null) {
         var12 = II1Il11l111II11IIl(var2[0] - var1.l11l11lI1Ill1l11III1lI11ll[0]);
         var14 = var2[1] - var1.l11l11lI1Ill1l11III1lI11ll[1];
      }

      var1.l11l11lI1Ill1l11III1lI11ll = new double[]{var2[0], var2[1]};
      int var16 = -1;
      if (var1.lI11IlI111lllI1IIl1III1II == null || var1.pos >= this.w) {
         double[] var17 = new double[]{this.IIIl1ll1l1Il1II11Ill1Il1l1I * var8 + var12 * this.w, this.IIIl1ll1l1Il1II11Ill1Il1l1I * var10 + var14 * this.w};
         var16 = this.II1Il11l111II11IIl(var1, var17, var6);
         double[][] var18 = this.llI11l1I11ll1IIl1lII11Il1II[var16];
         double[][] var19 = new double[this.w][2];

         for (int var20 = 0; var20 < 2; var20++) {
            double var21 = 0.0;

            for (int var23 = 0; var23 < this.w; var23++) {
               var21 += var18[var23][var20];
            }

            double var30 = 1.0;
            if (Math.abs(var21) > 1.0E-9 && Math.abs(var17[var20]) > 1.0E-9 && Math.signum(var21) == Math.signum(var17[var20])) {
               var30 = Math.min(Math.max(var17[var20] / var21, this.I11111lIlI11II1IlI1II1ll11I), this.I1111ll1Il1lll1II1l1I1llll1l11);
            }

            for (int var25 = 0; var25 < this.w; var25++) {
               var19[var25][var20] = var18[var25][var20] * var30;
            }
         }

         var1.lI11IlI111lllI1IIl1III1II = var19;
         var1.pos = 0;
      }

      double[] var26 = var1.lI11IlI111lllI1IIl1III1II[var1.pos++];
      var1.I11lll1ll1lIlIl1Il1I1I[0] = var26[0];
      var1.I11lll1ll1lIlIl1Il1I1I[1] = var26[1];
      double[] var27 = new double[3];

      for (int var28 = 0; var28 < 2; var28++) {
         double var29 = var26[var28] + var1.Il11Ill1I11l11III1l11Il1I[var28];
         var27[var28] = Math.rint(var29 / var4);
         var1.Il11Ill1I11l11III1l11Il1I[var28] = var29 - var27[var28] * var4;
      }

      var27[2] = var16;
      return var27;
   }

   void llI1lIII(JsonObject var1) throws IOException {
      double var2 = var1.get("g").getAsDouble();
      MotorHand.II1Il11l111II11IIl var4 = this.lII11IlIl1l1I1IIl11II1llI();
      int var5 = 0;
      int var6 = 0;
      int var7 = 0;

      for (JsonElement var9 : var1.getAsJsonArray("ticks")) {
         JsonObject var10 = var9.getAsJsonObject();
         double[] var11 = this.II1Il11l111II11IIl(
            var4, IIl1IlII1III1IIl1IIl(var10.getAsJsonArray("target")), IIl1IlII1III1IIl1IIl(var10.getAsJsonArray("cam")), var2, var10.get("u").getAsDouble()
         );
         double[] var12 = IIl1IlII1III1IIl1IIl(var10.getAsJsonArray("c"));
         int var13 = var10.get("idx").getAsInt();
         if (var11[0] != var12[0] || var11[1] != var12[1] || (int)var11[2] != var13) {
            var5++;
         }

         if (var13 >= 0) {
            var7++;
         }

         var6++;
      }

      this.lIlIIII11llIllI1lIlIl = String.format(
         "рука: отрезков %range по %range тиков; эталон совпал в %range из %range тиков (%range выборов)", this.llI11l1I11ll1IIl1lII11Il1II.length, this.w, var6 - var5, var6, var7
      );
      if (var5 > 0) {
         throw new IOException("ЭТАЛОН РАЗОШЁЛСЯ — " + this.lIlIIII11llIllI1lIlIl);
      }
   }

   static double II1Il11l111II11IIl(double var0) {
      double var2 = (var0 + 180.0) % 360.0;
      if (var2 < 0.0) {
         var2 += 360.0;
      }

      return var2 - 180.0;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public static void main(String[] var0) throws Exception {
      MotorHand var1 = CloudAvatarApi(Path.of(var0[0]));
      System.out.println(var1.lIlIIII11llIllI1lIlIl);
   }

   public final class II1Il11l111II11IIl {
      double[][] lI11IlI111lllI1IIl1III1II;
      int pos;
      final double[] I11lll1ll1lIlIl1Il1I1I = new double[2];
      final double[] Il11Ill1I11l11III1l11Il1I = new double[2];
      double[] l11l11lI1Ill1l11III1lI11ll;
      private static final int __avt = 0;

      private static int __aetherealVaultGate() {
         return 0;
      }
   }
}
