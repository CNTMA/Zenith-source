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

public final class KeyFixNet {
   public static final String llIIl1l1IIllIIlIll1I1I1I1Il1 = "neurotest-keyfix-v1";
   static final double llIl1IIlIIIllllII1l1l1II1Ill = 0.001;
   double[][][] I1Il1llI1II1lIllII1IIIIIIl1;
   double[][] II11I11l1IIll1llI1IllI1I1;
   public double III1IIIIllI11llII1;
   public double IlI1IllIllI1Il11l11I1Il11Il1;
   int lI1l1IlllIl;
   public String source = "?";
   public String lIlIIII11llIllI1lIlIl = "";
   private static final int __avt = 23070;

   public static int I1I1lI111lII1(int var0, int var1) {
      int var2 = var0 & 1;
      int var3 = var0 >> 1 & 1;
      int var4 = var0 >> 2;
      int var5 = var4 % 3 - 1;
      int var6 = var4 / 3 - 1;
      return (var6 > 0 ? 1 : 0) | (var6 < 0 ? 2 : 0) | (var5 > 0 ? 4 : 0) | (var5 < 0 ? 8 : 0) | var3 << 4 | var1 & 32 | var2 << 6;
   }

   public boolean I1l11IIlIIIll1l1lI1II(double[] var1) {
      return var1[21] > 0.5 && Math.exp(var1[29] * 2.0) < this.IlI1IllIllI1Il11l11I1Il11Il1;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   static double l1I1IIl111Il1l1l(double var0) {
      if (__avt == 23070) {
         return 0.5 * var0 * (1.0 + I1I1lI111lII1(var0 / Math.sqrt(2.0)));
      } else {
         throw new IllegalStateException();
      }
   }

   public static void main(String[] var0) throws IOException {
      try (InputStream var1 = Files.newInputStream(Path.of(var0[0]))) {
         System.out.println(I1lIIII1III1lIlIl1l(var1).lIlIIII11llIllI1lIlIl);
      }
   }

   public static KeyFixNet I1lIIII1III1lIlIl1l(InputStream var0) throws IOException {
      InputStreamReader var2 = new InputStreamReader(var0, StandardCharsets.UTF_8);

      JsonObject var1;
      try {
         var1 = JsonParser.parseReader(var2).getAsJsonObject();
      } catch (Throwable var15) {
         try {
            var2.close();
         } catch (Throwable var14) {
            var15.addSuppressed(var14);
         }

         throw var15;
      }

      var2.close();
      if (!"neurotest-keyfix-v1".equals(var1.get("format").getAsString())) {
         throw new IOException("формат " + var1.get("format").getAsString() + ", ждали neurotest-keyfix-v1");
      }

      KeyFixNet var16 = new KeyFixNet();
      var16.III1IIIIllI11llII1 = var1.get("q").getAsDouble();
      var16.IlI1IllIllI1Il11l11I1Il11Il1 = var1.get("max_dist").getAsDouble();
      var16.lI1l1IlllIl = var1.get("nf").getAsInt();
      var16.source = var1.get("source").getAsString();
      JsonArray var3 = var1.getAsJsonArray("layers");
      var16.I1Il1llI1II1lIllII1IIIIIIl1 = new double[var3.size()][][];
      var16.II11I11l1IIll1llI1IllI1I1 = new double[var3.size()][];

      for (int var4 = 0; var4 < var3.size(); var4++) {
         JsonObject var5 = var3.get(var4).getAsJsonObject();
         JsonArray var6 = var5.getAsJsonArray("w");
         var16.I1Il1llI1II1lIllII1IIIIIIl1[var4] = new double[var6.size()][];

         for (int var7 = 0; var7 < var6.size(); var7++) {
            var16.I1Il1llI1II1lIllII1IIIIIIl1[var4][var7] = I1I1lI111lII1(var6.get(var7).getAsJsonArray());
         }

         var16.II11I11l1IIll1llI1IllI1I1[var4] = I1I1lI111lII1(var5.getAsJsonArray("b"));
      }

      JsonObject var17 = var1.getAsJsonObject("ref");
      JsonArray var18 = var17.getAsJsonArray("x");
      JsonArray var19 = var17.getAsJsonArray("u");
      JsonArray var20 = var17.getAsJsonArray("logits");
      double var8 = 0.0;

      for (int var10 = 0; var10 < var18.size(); var10++) {
         double[] var11 = var16.lIIl11l111lIIl1ll(I1I1lI111lII1(var18.get(var10).getAsJsonArray()), var19.get(var10).getAsInt());
         double[] var12 = I1I1lI111lII1(var20.get(var10).getAsJsonArray());

         for (int var13 = 0; var13 < var11.length; var13++) {
            var8 = Math.max(var8, Math.abs(var11[var13] - var12[var13]));
         }
      }

      if (!(var8 < 0.001)) {
         throw new IOException("эталон поправщика не сошёлся: max |Δлогит| " + var8);
      }

      var16.lIlIIII11llIllI1lIlIl = String.format(
         "поправщик клавиш %s: эталон %range строк, max |Δлогит| %.1e, q %.2f, ближе %.1f блока",
         var16.source,
         var18.size(),
         var8,
         var16.III1IIIIllI11llII1,
         var16.IlI1IllIllI1Il11l11I1Il11Il1
      );
      return var16;
   }

   public int II1Il11l111II11IIl(double[] var1, int var2, Random var3) {
      double[] var4 = this.lIIl11l111lIIl1ll(var1, var2);
      double var5 = Double.NEGATIVE_INFINITY;

      for (double var10 : var4) {
         var5 = Math.max(var5, var10);
      }

      double var15 = 0.0;
      double[] var16 = new double[var4.length];

      for (int var17 = 0; var17 < var4.length; var17++) {
         var16[var17] = Math.exp(var4[var17] - var5);
         var15 += var16[var17];
      }

      double var18 = var3.nextDouble() * var15;
      double var12 = 0.0;

      for (int var14 = 0; var14 < var16.length; var14++) {
         var12 += var16[var14];
         if (var18 < var12) {
            return I1I1lI111lII1(var14, var2);
         }
      }

      return I1I1lI111lII1(var16.length - 1, var2);
   }

   public double[] lIIl11l111lIIl1ll(double[] var1, int var2) {
      double[] var3 = new double[this.lI1l1IlllIl + 8];
      System.arraycopy(var1, 0, var3, 0, this.lI1l1IlllIl);

      for (int var4 = 0; var4 < 7; var4++) {
         var3[this.lI1l1IlllIl + var4] = var2 >> var4 & 1;
      }

      var3[this.lI1l1IlllIl + 7] = this.III1IIIIllI11llII1;

      for (int var12 = 0; var12 < this.I1Il1llI1II1lIllII1IIIIIIl1.length; var12++) {
         double[][] var5 = this.I1Il1llI1II1lIllII1IIIIIIl1[var12];
         double[] var6 = new double[var5.length];

         for (int var7 = 0; var7 < var5.length; var7++) {
            double var8 = this.II11I11l1IIll1llI1IllI1I1[var12][var7];
            double[] var10 = var5[var7];

            for (int var11 = 0; var11 < var10.length; var11++) {
               var8 += var10[var11] * var3[var11];
            }

            var6[var7] = var12 < this.I1Il1llI1II1lIllII1IIIIIIl1.length - 1 ? l1I1IIl111Il1l1l(var8) : var8;
         }

         var3 = var6;
      }

      return var3;
   }

   static double I1I1lI111lII1(double var0) {
      if (__avt == 23070) {
         double var2 = Math.signum(var0);
         double var4 = Math.abs(var0);
         double var6 = 1.0 / (1.0 + 0.3275911 * var4);
         double var8 = 1.0
            - ((((1.061405429 * var6 - 1.453152027) * var6 + 1.421413741) * var6 - 0.284496736) * var6 + 0.254829592) * var6 * Math.exp(-var4 * var4);
         return var2 * var8;
      } else {
         throw new IllegalStateException();
      }
   }

   static double[] I1I1lI111lII1(JsonArray var0) {
      double[] var1 = new double[var0.size()];

      for (int var2 = 0; var2 < var1.length; var2++) {
         var1[var2] = var0.get(var2).getAsDouble();
      }

      return var1;
   }
}
