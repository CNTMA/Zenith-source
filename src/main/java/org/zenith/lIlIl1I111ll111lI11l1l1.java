package org.zenith;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public final class lIlIl1I111ll111lI11l1l1 {
   public static final int l111lIIlIII1 = 3;
   public static final int IIllIlI11IIIIII = 4;
   public static final float l1lIlI1IIIlII1I1 = -2.5F;
   public static final float IllI1l11Ill11IlIIIllI1I11l11I1 = 0.7F;
   private static final int llI1IlIl1ll = 0;
   private static final int Il11l1ll11l = 1;
   private static final int Ill1IIlll1 = 2;
   public String[] IIlIll1I1I1l1;
   public int[] l1II11llIIlllllI1lIlII1l1lI;
   public float[] IIl11lI1llI1I11;
   public float[] std;
   public float I1l1I1II11IIl1lIll1I1II1lIIl;
   public int I1I11l1III;
   public int II1l1l1ll1IlIllI1I1III1lll11l;
   public int ll1111lllllII;
   public int IIIlllI111ll111lII1;
   private float[][] Il1IIIlIllI11I1IIIIIl1l1lI;
   private float[] III1IIIlll1I1llIlI1I1l1I;
   private float[] Il1lll111I1111lI11Il1II1I1I1;
   private float[] I11I1lIIlll111Illl11ll1;
   private float[][] lI1l1I1l1lII11llIIlIll11;
   private float[] II11l111I111IllllI1l;
   private float[][] lIlIIll1II;
   private float[] IIlllIlIIllIIl11IIIl1I1;
   private float[][] lIl1l1lll1Il111l11lIIllll111;
   private float[] IIIIlIIIll111lll;
   private float[][] lIlI1Ill1IlII1l1Il1;
   private float[] lll1l1lIIl1lIIIIl11lI;
   private float[][] I1I1Il11l1I1l;
   private float[] l1I1I1I111Illl1lII1II111lI;
   private static final String IIl1I1ll1llIIllIIIII = "/assets/zenith/aimpipe/intent_selector.json";
   private static final Path ll1lIIIlI1llI1l1111II1lI = Path.of("intent_selector.json");
   private static final Path[] lIIl1IIl1lII11III1lI = new Path[]{
      Path.of("..", "scripts", "motor_intents", "out", "intent_selector.json"), Path.of("scripts", "motor_intents", "out", "intent_selector.json")
   };
   private static final int __avt = __aetherealVaultGate();

   private static float[][] IIl1IlII1III1IIl1IIl(JsonObject var0, String var1) {
      JsonArray var2 = var0.getAsJsonArray(var1);
      float[][] var3 = new float[var2.size()][];

      for (int var4 = 0; var4 < var2.size(); var4++) {
         JsonArray var5 = var2.get(var4).getAsJsonArray();
         var3[var4] = new float[var5.size()];

         for (int var6 = 0; var6 < var5.size(); var6++) {
            var3[var4][var6] = var5.get(var6).getAsFloat();
         }
      }

      return var3;
   }

   private static void II1Il11l111II11IIl(float[] var0, float[] var1, float[] var2) {
      double var3 = 0.0;

      for (float var8 : var0) {
         var3 += var8;
      }

      var3 /= var0.length;
      double var14 = 0.0;

      for (float var10 : var0) {
         double var11 = var10 - var3;
         var14 += var11 * var11;
      }

      var14 /= var0.length;
      double var17 = 1.0 / Math.sqrt(var14 + 1.0E-5);

      for (int var19 = 0; var19 < var0.length; var19++) {
         var0[var19] = (float)((var0[var19] - var3) * var17 * var1[var19] + var2[var19]);
      }
   }

   private static WardrobeSlot I1lrll() {
      return null;
   }

   public static float I1l1llll1llIlIl1II11II(float var0) {
      if (__avt == 23070) {
         return (float)Math.copySign(Math.log1p(Math.abs(var0)), var0);
      } else {
         throw new IllegalStateException();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private static lIlIl1I111ll111lI11l1l1 lIII1l11II1II1IlIlII1lIlI1I() {
      try (InputStream var0 = lIlIl1I111ll111lI11l1l1.class.getResourceAsStream("/assets/zenith/aimpipe/intent_selector.json")) {
         return var0 == null ? null : JsonFileUtils(new String(var0.readAllBytes(), StandardCharsets.UTF_8), "/assets/zenith/aimpipe/intent_selector.json");
      } catch (Throwable var5) {
         System.err.println("[MotorIntent] failed to load /assets/zenith/aimpipe/intent_selector.json: " + var5);
         return null;
      }
   }

   private static float[] II1Il11l111II11IIl(float[][] var0, float[] var1, float[] var2) {
      float[] var3 = new float[var0.length];

      for (int var4 = 0; var4 < var0.length; var4++) {
         float var5 = var1[var4];
         float[] var6 = var0[var4];

         for (int var7 = 0; var7 < var2.length; var7++) {
            var5 += var6[var7] * var2[var7];
         }

         var3[var4] = var5;
      }

      return var3;
   }

   public static lIlIl1I111ll111lI11l1l1 IIllIlII1I1() {
      lIlIl1I111ll111lI11l1l1 var0 = I1l1llll1llIlIl1II11II(ll1lIIIlI1llI1l1111II1lI);
      if (var0 != null) {
         return var0;
      }

      for (Path var4 : lIIl1IIl1lII11III1lI) {
         var0 = I1l1llll1llIlIl1II11II(var4);
         if (var0 != null) {
            return var0;
         }
      }

      return lIII1l11II1II1IlIlII1lIlI1I();
   }

   private static float[] l11II1IIl1IIlIll1IIl(JsonObject var0, String var1) {
      JsonArray var2 = var0.getAsJsonArray(var1);
      float[] var3 = new float[var2.size()];

      for (int var4 = 0; var4 < var2.size(); var4++) {
         var3[var4] = var2.get(var4).getAsFloat();
      }

      return var3;
   }

   private static lIlIl1I111ll111lI11l1l1 JsonFileUtils(String var0, String var1) {
      JsonObject var2 = JsonParser.parseString(var0).getAsJsonObject();
      if (!"motor_intent_selector_mlp".equals(var2.get("model").getAsString())) {
         throw new IllegalStateException("unexpected selector model");
      }

      if (var2.get("format_version").getAsInt() != 3) {
         throw new IllegalStateException("unsupported selector format_version " + var2.get("format_version").getAsInt() + " (need 3)");
      }

      JsonObject var3 = var2.getAsJsonObject("architecture");
      lIlIl1I111ll111lI11l1l1 var4 = new lIlIl1I111ll111lI11l1l1();
      var4.I1I11l1III = var3.get("input_dim").getAsInt();
      var4.II1l1l1ll1IlIllI1I1III1lll11l = var3.get("hidden").getAsInt();
      var4.ll1111lllllII = var3.get("mixture_components").getAsInt();
      var4.IIIlllI111ll111lII1 = var3.get("rest_mixture_components").getAsInt();
      JsonArray var5 = var3.getAsJsonArray("intents");
      if (var5.size() != 4) {
         throw new IllegalStateException("selector intent taxonomy mismatch");
      }

      for (int var6 = 0; var6 < var5.size(); var6++) {
         if (!lIll1II1l111IIIIII1l.I11Il11lllllllI1IlllI[var6].equals(var5.get(var6).getAsString())) {
            throw new IllegalStateException("selector intent order mismatch");
         }
      }

      if (var3.getAsJsonArray("param_names").size() != 4) {
         throw new IllegalStateException("selector param count mismatch");
      }

      var4.I1l1I1II11IIl1lIll1I1II1lIIl = var2.get("move_threshold").getAsFloat();
      JsonArray var12 = var2.getAsJsonArray("feature_spec");
      if (var12.size() != var4.I1I11l1III) {
         throw new IllegalStateException("feature spec size mismatch");
      }

      var4.IIlIll1I1I1l1 = new String[var12.size()];
      var4.l1II11llIIlllllI1lIlII1l1lI = new int[var12.size()];
      var4.IIl11lI1llI1I11 = new float[var12.size()];
      var4.std = new float[var12.size()];

      for (int var7 = 0; var7 < var12.size(); var7++) {
         JsonObject var8 = var12.get(var7).getAsJsonObject();
         var4.IIlIll1I1I1l1[var7] = var8.get("name").getAsString();
         String var9 = var8.get("transform").getAsString();
         int[] var10000 = var4.l1II11llIIlllllI1lIlII1l1lI;

         var10000[var7] = switch (var9) {
            case "signed_log" -> 1;
            case "log1p" -> 2;
            case "linear" -> 0;
            default -> throw new IllegalStateException("unknown transform " + var9);
         };
         var4.IIl11lI1llI1I11[var7] = var8.get("mean").getAsFloat();
         var4.std[var7] = var8.get("std").getAsFloat();
      }

      JsonObject var13 = var2.getAsJsonObject("weights");
      var4.Il1IIIlIllI11I1IIIIIl1l1lI = IIl1IlII1III1IIl1IIl(var13, "backbone.0.weight");
      var4.III1IIIlll1I1llIlI1I1l1I = l11II1IIl1IIlIll1IIl(var13, "backbone.0.bias");
      var4.Il1lll111I1111lI11Il1II1I1I1 = l11II1IIl1IIlIll1IIl(var13, "backbone.1.weight");
      var4.I11I1lIIlll111Illl11ll1 = l11II1IIl1IIlIll1IIl(var13, "backbone.1.bias");
      var4.lI1l1I1l1lII11llIIlIll11 = IIl1IlII1III1IIl1IIl(var13, "backbone.4.weight");
      var4.II11l111I111IllllI1l = l11II1IIl1IIlIll1IIl(var13, "backbone.4.bias");
      var4.lIlIIll1II = IIl1IlII1III1IIl1IIl(var13, "move_head.weight");
      var4.IIlllIlIIllIIl11IIIl1I1 = l11II1IIl1IIlIll1IIl(var13, "move_head.bias");
      var4.lIl1l1lll1Il111l11lIIllll111 = IIl1IlII1III1IIl1IIl(var13, "intent_head.weight");
      var4.IIIIlIIIll111lll = l11II1IIl1IIlIll1IIl(var13, "intent_head.bias");
      var4.lIlI1Ill1IlII1l1Il1 = IIl1IlII1III1IIl1IIl(var13, "params_head.weight");
      var4.lll1l1lIIl1lIIIIl11lI = l11II1IIl1IIlIll1IIl(var13, "params_head.bias");
      var4.I1I1Il11l1I1l = IIl1IlII1III1IIl1IIl(var13, "rest_head.weight");
      var4.l1I1I1I111Illl1lII1II111lI = l11II1IIl1IIlIll1IIl(var13, "rest_head.bias");
      int var14 = 4 * var4.ll1111lllllII * 9;
      if (var4.lIlI1Ill1IlII1l1Il1.length != var14) {
         throw new IllegalStateException("params head size mismatch: " + var4.lIlI1Ill1IlII1l1Il1.length + " vs " + var14);
      } else if (var4.I1I1Il11l1I1l.length != var4.IIIlllI111ll111lII1 * 3) {
         throw new IllegalStateException("rest head size mismatch");
      } else if (var4.Il1IIIlIllI11I1IIIIIl1l1lI[0].length == var4.I1I11l1III && var4.Il1IIIlIllI11I1IIIIIl1l1lI.length == var4.II1l1l1ll1IlIllI1I1III1lll11l) {
         System.out
            .println(
               "[MotorIntent] loaded selector "
                  + var1
                  + " (in="
                  + var4.I1I11l1III
                  + ", hidden="
                  + var4.II1l1l1ll1IlIllI1I1III1lll11l
                  + ", mixture="
                  + var4.ll1111lllllII
                  + ", threshold="
                  + var4.I1l1I1II11IIl1lIll1I1II1lIIl
                  + ")"
            );
         return var4;
      } else {
         throw new IllegalStateException("backbone.0 shape mismatch");
      }
   }

   public lIlIl1I111ll111lI11l1l1.II1Il11l111II11IIl I1I1lI111lII1(float[] var1) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      float[] var2 = new float[this.I1I11l1III];

      for (int var3 = 0; var3 < this.I1I11l1III; var3++) {
         float var4 = var1[var3];

         var4 = switch (this.l1II11llIIlllllI1lIlII1l1lI[var3]) {
            case 1 -> I1l1llll1llIlIl1II11II(var4);
            case 2 -> (float)Math.log1p(Math.max(var4, 0.0F));
            default -> var4;
         };
         var2[var3] = (var4 - this.IIl11lI1llI1I11[var3]) / this.std[var3];
      }

      float[] var13 = II1Il11l111II11IIl(this.Il1IIIlIllI11I1IIIIIl1l1lI, this.III1IIIlll1I1llIlI1I1l1I, var2);
      II1Il11l111II11IIl(var13, this.Il1lll111I1111lI11Il1II1I1I1, this.I11I1lIIlll111Illl11ll1);
      lIll1Il1lll111l11l1I1llllI(var13);
      float[] var15 = II1Il11l111II11IIl(this.lI1l1I1l1lII11llIIlIll11, this.II11l111I111IllllI1l, var13);
      lIll1Il1lll111l11l1I1llllI(var15);
      lIlIl1I111ll111lI11l1l1.II1Il11l111II11IIl var5 = new lIlIl1I111ll111lI11l1l1.II1Il11l111II11IIl();
      var5.II1IlII11I1I1I1Il11Il1 = II1Il11l111II11IIl(this.lIlIIll1II, this.IIlllIlIIllIIl11IIIl1I1, var15)[0];
      float[] var6 = II1Il11l111II11IIl(this.lIl1l1lll1Il111l11lIIllll111, this.IIIIlIIIll111lll, var15);
      System.arraycopy(var6, 0, var5.I1IIlI1lIIllI11I1III, 0, var6.length);
      float[] var7 = II1Il11l111II11IIl(this.lIlI1Ill1IlII1l1Il1, this.lll1l1lIIl1lIIIIl11lI, var15);
      byte var8 = 9;
      var5.l1IlllI = new float[4][this.ll1111lllllII][var8];
      int var9 = 0;

      for (int var10 = 0; var10 < 4; var10++) {
         for (int var11 = 0; var11 < this.ll1111lllllII; var11++) {
            for (int var12 = 0; var12 < var8; var12++) {
               var5.l1IlllI[var10][var11][var12] = var7[var9++];
            }
         }
      }

      float[] var17 = II1Il11l111II11IIl(this.I1I1Il11l1I1l, this.l1I1I1I111Illl1lII1II111lI, var15);
      var5.I1l11IlIlI1111lIlIlllI11IlIIl1 = new float[this.IIIlllI111ll111lII1][3];
      var9 = 0;

      for (int var18 = 0; var18 < this.IIIlllI111ll111lII1; var18++) {
         for (int var19 = 0; var19 < 3; var19++) {
            var5.I1l11IlIlI1111lIlIlllI11IlIIl1[var18][var19] = var17[var9++];
         }
      }

      return var5;
   }

   private static lIlIl1I111ll111lI11l1l1 I1l1llll1llIlIl1II11II(Path var0) {
      try {
         return !Files.isRegularFile(var0) ? null : JsonFileUtils(Files.readString(var0, StandardCharsets.UTF_8), var0.toAbsolutePath().toString());
      } catch (Throwable var2) {
         System.err.println("[MotorIntent] failed to load " + var0 + ": " + var2);
         return null;
      }
   }

   private static double I1I1lI111lII1(double var0) {
      double var2 = Math.signum(var0);
      double var4 = Math.abs(var0);
      double var6 = 1.0 / (1.0 + 0.3275911 * var4);
      double var8 = 1.0
         - ((((1.061405429 * var6 - 1.453152027) * var6 + 1.421413741) * var6 - 0.284496736) * var6 + 0.254829592) * var6 * Math.exp(-var4 * var4);
      return var2 * var8;
   }

   private static void lIll1Il1lll111l11l1I1llllI(float[] var0) {
      for (int var1 = 0; var1 < var0.length; var1++) {
         double var2 = var0[var1];
         var0[var1] = (float)(0.5 * var2 * (1.0 + I1I1lI111lII1(var2 / Math.sqrt(2.0))));
      }
   }

   public static final class II1Il11l111II11IIl {
      public float II1IlII11I1I1I1Il11Il1;
      public final float[] I1IIlI1lIIllI11I1III = new float[4];
      public float[][][] l1IlllI;
      public float[][] I1l11IlIlI1111lIlIlllI11IlIIl1;
      private static final int __avt = 0;

      private static int __aetherealVaultGate() {
         return 0;
      }
   }
}
