package org.zenith;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.List;

public final class lIIIIIll1IIlIllIIl11IlllI1ll {
   public static final String lll1IIIll1lllIlIl = "neuraim_java_center_motor_v2";
   public static final String I11IlII1lI111I = "neuraim_center_motor_v2.json";
   private final int llI1lIII1l11Il1I1ll1II;
   private final int llll11lIIIl1lII;
   private final int l1IIIlIII1l11II;
   private final int ll1lIlIlI1ll1lI1Il1lIll1IllIl;
   private final int lllIl1lIIlIII1ll1l11lI;
   private final int[] l1111lll1111llI1II1l1II;
   private final int IlII1111I11ll111llIlIl1I;
   private final int II1lllIll1Il1Il1I1ll1l1llII1I;
   private final float[] I1Ill1lI1llIIII1l1Il1lI;
   private final float[] lll1l1111I1Il1I1IIIll1l1llI;
   private final float[] I1llI1IIIll1I1II111l1;
   private final float[] III1lIIlIl1lIl1l1Il;
   private final float[] I1111l1l1l1;
   private final float[][][] IIl11l11lllIllI;
   private final float[][][] IIl1lllIll11I1I1llIl1lI111;
   private final float[][] llIll11I1IIIlll1llIIl;
   private final float[][] llI1I1lIlll1IIl1l1lI;
   private final float[][] lllIlII1lI11IlIIlII1;
   private final float[][] llIlIIlll11llI1lI1IllIl1;
   private final float[][] II1lI1l111l1lII;
   private final float[] Il11111I1lIIIII1;
   private final float[] l111IlIIlII1lIlllI1lIIl1;
   private final float[] lIlI1lIIllllIlllIlI1lI1l1lIIl;
   private final int[] l1I1II1lI1II = new int[2];
   private static final int __avt = 23070;

   private static int[] l1lll11l1l(JsonObject var0, String var1, int var2) {
      JsonArray var3 = lIIl11l111lIIl1ll(var0, var1);
      IllI1l1l1(var3.size() == var2, var1 + " length mismatch");
      int[] var4 = new int[var2];

      for (int var5 = 0; var5 < var2; var5++) {
         var4[var5] = var3.get(var5).getAsInt();
      }

      return var4;
   }

   public int[] l1IIl11lI(float[][] var1) {
      IllI1l1l1(var1 != null && var1.length == this.llI1lIII1l11Il1I1ll1II, "history tick count mismatch");
      float[][] var2 = new float[this.lllIl1lIIlIII1ll1l11lI][this.ll1lIlIlI1ll1lI1Il1lIll1IllIl];

      for (float[] var6 : var1) {
         IllI1l1l1(var6 != null && var6.length == this.llll11lIIIl1lII, "history feature width mismatch");
         float[] var7 = new float[this.l1IIIlIII1l11II];

         for (int var8 = 0; var8 < this.l1IIIlIII1l11II; var8++) {
            var7[var8] = (var6[this.l1111lll1111llI1II1l1II[var8]] - this.I1Ill1lI1llIIII1l1Il1lI[var8]) / this.lll1l1111I1Il1I1IIIll1l1llI[var8];
         }

         for (int var17 = 0; var17 < this.lllIl1lIIlIII1ll1l11lI; var17++) {
            var2[var17] = II1Il11l111II11IIl(
               var7,
               var2[var17],
               this.IIl11l11lllIllI[var17],
               this.IIl1lllIll11I1I1llIl1lI111[var17],
               this.llIll11I1IIIlll1llIIl[var17],
               this.llI1I1lIlll1IIl1l1lI[var17],
               this.ll1lIlIlI1ll1lI1Il1lIll1IllIl
            );
            var7 = var2[var17];
         }
      }

      float[] var12 = lI1IlIl1I11II111l11l(
         II1Il11l111II11IIl(
            this.lllIlII1lI11IlIIlII1,
            this.Il11111I1lIIIII1,
            l1I1IlllIlI(var2[this.lllIl1lIIlIII1ll1l11lI - 1], this.I1llI1IIIll1I1II111l1, this.III1lIIlIl1lIl1l1Il)
         )
      );
      float[] var13 = II1Il11l111II11IIl(this.llIlIIlll11llI1lI1IllIl1, this.l111IlIIlII1lIlllI1lIIl1, var12);
      float[] var14 = II1Il11l111II11IIl(this.II1lI1l111l1lII, this.lIlI1lIIllllIlllIlI1lI1l1lIIl, var12);
      if (this.l1I1II1lI1II[0] == 0 && this.l1I1II1lI1II[1] == 0) {
         this.I1lIIII1III1lIlIl1l(var1);
      }

      int[] var15 = new int[2];

      for (int var16 = 0; var16 < 2; var16++) {
         int var18 = 0;

         for (int var9 = 1; var9 < 5; var9++) {
            if (var13[var16 * 5 + var9] > var13[var16 * 5 + var18]) {
               var18 = var9;
            }
         }

         int var19 = this.l1I1II1lI1II[var16] == 0 ? 1 : this.l1I1II1lI1II[var16];

         int var10 = switch (var18) {
            case 1 -> var19;
            case 2 -> -var19;
            case 3 -> 1;
            case 4 -> -1;
            default -> 0;
         };
         if (var10 == 0) {
            var15[var16] = 0;
         } else {
            int var11 = IIlIlll11I1III1IIlIl111111ll(1.0 + Math.exp(Math.max(-5.0, Math.min(5.0, var14[var16]))) * this.I1111l1l1l1[var16]);
            var15[var16] = var10 * var11;
            this.l1I1II1lI1II[var16] = var10;
         }
      }

      return var15;
   }

   public static lIIIIIll1IIlIllIIl11IlllI1ll IlllIlllllllIIlI1lI11I11lIll(Path var0) throws IOException {
      if (__avt == 23070) {
         try (BufferedReader var1 = Files.newBufferedReader(var0, StandardCharsets.UTF_8)) {
            return l1lll11l1l(var1);
         }
      } else {
         throw new IllegalStateException();
      }
   }

   public int l1IIlIIl1III11I() {
      return this.llI1lIII1l11Il1I1ll1II;
   }

   private static int IIlIlll11I1III1IIlIl111111ll(double var0) {
      return Double.isFinite(var0) ? (int)Math.rint(var0) : 0;
   }

   private void I1lIIII1III1lIlIl1l(float[][] var1) {
      int[] var2 = new int[]{this.IlII1111I11ll111llIlIl1I, this.II1lllIll1Il1Il1I1ll1l1llII1I};

      for (int var3 = 0; var3 < 2; var3++) {
         for (int var4 = this.llI1lIII1l11Il1I1ll1II - 1; var4 >= 0; var4--) {
            float var5 = var1[var4][var2[var3]];
            if (var5 != 0.0F) {
               this.l1I1II1lI1II[var3] = var5 > 0.0F ? 1 : -1;
               break;
            }
         }
      }
   }

   private static String I1lIIII1III1lIlIl1l(JsonObject var0, String var1) {
      return var0.get(var1).getAsString();
   }

   private static lIIIIIll1IIlIllIIl11IlllI1ll l1lll11l1l(Reader var0) throws IOException {
      try {
         JsonObject var1 = (JsonObject)new Gson().fromJson(var0, JsonObject.class);
         IllI1l1l1(var1 != null, "empty model JSON");
         return new lIIIIIll1IIlIllIIl11IlllI1ll(var1);
      } catch (RuntimeException var2) {
         throw new IOException("invalid center motor: " + var2.getMessage(), var2);
      }
   }

   private static void IllI1l1l1(boolean var0, String var1) {
      if (!var0) {
         throw new IllegalArgumentException(var1);
      }
   }

   private static float[] lI1IlIl1I11II111l11l(float[] var0) {
      for (int var1 = 0; var1 < var0.length; var1++) {
         var0[var1] *= CaptchaLogger(var0[var1]);
      }

      return var0;
   }

   private static float[] II1Il11l111II11IIl(float[][] var0, float[] var1, float[] var2) {
      float[] var3 = new float[var0.length];

      for (int var4 = 0; var4 < var0.length; var4++) {
         float var5 = var1[var4];

         for (int var6 = 0; var6 < var2.length; var6++) {
            var5 += var0[var4][var6] * var2[var6];
         }

         var3[var4] = var5;
      }

      return var3;
   }

   private static float[] II1Il11l111II11IIl(float[] var0, float[] var1, float[][] var2, float[][] var3, float[] var4, float[] var5, int var6) {
      float[] var7 = II1Il11l111II11IIl(var2, var4, var0);
      float[] var8 = II1Il11l111II11IIl(var3, var5, var1);
      float[] var9 = new float[var6];

      for (int var10 = 0; var10 < var6; var10++) {
         float var11 = CaptchaLogger(var7[var10] + var8[var10]);
         float var12 = CaptchaLogger(var7[var6 + var10] + var8[var6 + var10]);
         float var13 = (float)Math.tanh(var7[2 * var6 + var10] + var11 * var8[2 * var6 + var10]);
         var9[var10] = (1.0F - var12) * var13 + var12 * var1[var10];
      }

      return var9;
   }

   private lIIIIIll1IIlIllIIl11IlllI1ll(JsonObject var1) {
      IllI1l1l1("neuraim_java_center_motor_v2".equals(I1lIIII1III1lIlIl1l(var1, "format")), "unexpected center motor format");
      JsonObject var2 = I1l11IIlIIIll1l1lI1II(var1, "runtime");
      JsonObject var3 = I1l11IIlIIIll1l1lI1II(var1, "features");
      this.llI1lIII1l11Il1I1ll1II = SkullItemFilter(var2, "history_ticks");
      this.llll11lIIIl1lII = SkullItemFilter(var2, "raw_input_dim");
      this.l1IIIlIII1l11II = SkullItemFilter(var2, "model_input_dim");
      this.l1111lll1111llI1II1l1II = l1lll11l1l(var3, "model_feature_indices", this.l1IIIlIII1l11II);
      this.IlII1111I11ll111llIlIl1I = SkullItemFilter(var3, "action_yaw_raw_index");
      this.II1lllIll1Il1Il1I1ll1l1llII1I = SkullItemFilter(var3, "action_pitch_raw_index");
      this.I1Ill1lI1llIIII1l1Il1lI = IllI1l1l1(var3, "mean", this.l1IIIlIII1l11II);
      this.lll1l1111I1Il1I1IIIll1l1llI = IllI1l1l1(var3, "scale", this.l1IIIlIII1l11II);
      JsonObject var4 = I1l11IIlIIIll1l1lI1II(var1, "architecture");
      JsonObject var5 = I1l11IIlIIIll1l1lI1II(var1, "weights");
      this.ll1lIlIlI1ll1lI1Il1lIll1IllIl = SkullItemFilter(var4, "hidden_dim");
      this.lllIl1lIIlIII1ll1l11lI = SkullItemFilter(var4, "num_layers");
      IllI1l1l1(
         this.llI1lIII1l11Il1I1ll1II == 16 && this.l1IIIlIII1l11II == 34 && this.llll11lIIIl1lII == 54 && this.lllIl1lIIlIII1ll1l11lI == 2,
         "unsupported architecture"
      );
      this.IIl11l11lllIllI = new float[this.lllIl1lIIlIII1ll1l11lI][][];
      this.IIl1lllIll11I1I1llIl1lI111 = new float[this.lllIl1lIIlIII1ll1l11lI][][];
      this.llIll11I1IIIlll1llIIl = new float[this.lllIl1lIIlIII1ll1l11lI][];
      this.llI1I1lIlll1IIl1l1lI = new float[this.lllIl1lIIlIII1ll1l11lI][];

      for (int var6 = 0; var6 < this.lllIl1lIIlIII1ll1l11lI; var6++) {
         int var7 = var6 == 0 ? this.l1IIIlIII1l11II : this.ll1lIlIlI1ll1lI1Il1lIll1IllIl;
         this.IIl11l11lllIllI[var6] = II1Il11l111II11IIl(var5, "encoder.weight_ih_l" + var6, 3 * this.ll1lIlIlI1ll1lI1Il1lIll1IllIl, var7);
         this.IIl1lllIll11I1I1llIl1lI111[var6] = II1Il11l111II11IIl(
            var5, "encoder.weight_hh_l" + var6, 3 * this.ll1lIlIlI1ll1lI1Il1lIll1IllIl, this.ll1lIlIlI1ll1lI1Il1lIll1IllIl
         );
         this.llIll11I1IIIlll1llIIl[var6] = IllI1l1l1(var5, "encoder.bias_ih_l" + var6, 3 * this.ll1lIlIlI1ll1lI1Il1lIll1IllIl);
         this.llI1I1lIlll1IIl1l1lI[var6] = IllI1l1l1(var5, "encoder.bias_hh_l" + var6, 3 * this.ll1lIlIlI1ll1lI1Il1lIll1IllIl);
      }

      this.I1llI1IIIll1I1II111l1 = IllI1l1l1(var5, "norm.weight", this.ll1lIlIlI1ll1lI1Il1lIll1IllIl);
      this.III1lIIlIl1lIl1l1Il = IllI1l1l1(var5, "norm.bias", this.ll1lIlIlI1ll1lI1Il1lIll1IllIl);
      this.lllIlII1lI11IlIIlII1 = II1Il11l111II11IIl(var5, "shared.0.weight", this.ll1lIlIlI1ll1lI1Il1lIll1IllIl, this.ll1lIlIlI1ll1lI1Il1lIll1IllIl);
      this.Il11111I1lIIIII1 = IllI1l1l1(var5, "shared.0.bias", this.ll1lIlIlI1ll1lI1Il1lIll1IllIl);
      this.llIlIIlll11llI1lI1IllIl1 = II1Il11l111II11IIl(var5, "mode_head.weight", 10, this.ll1lIlIlI1ll1lI1Il1lIll1IllIl);
      this.l111IlIIlII1lIlllI1lIIl1 = IllI1l1l1(var5, "mode_head.bias", 10);
      this.II1lI1l111l1lII = II1Il11l111II11IIl(var5, "magnitude_head.weight", 2, this.ll1lIlIlI1ll1lI1Il1lIll1IllIl);
      this.lIlI1lIIllllIlllIlI1lI1l1lIIl = IllI1l1l1(var5, "magnitude_head.bias", 2);
      this.I1111l1l1l1 = IllI1l1l1(var5, "action_scales", 2);
   }

   private static int SkullItemFilter(JsonObject var0, String var1) {
      return var0.get(var1).getAsInt();
   }

   private static float CaptchaLogger(float var0) {
      return (float)(1.0 / (1.0 + Math.exp(-var0)));
   }

   public static lIIIIIll1IIlIllIIl11IlllI1ll lIll1Il1lll111l11l1I1llllI(InputStream var0) throws IOException {
      if (__avt == 23070) {
         try (InputStreamReader var1 = new InputStreamReader(var0, StandardCharsets.UTF_8)) {
            return l1lll11l1l(var1);
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private static float[][] II1Il11l111II11IIl(JsonObject var0, String var1, int var2, int var3) {
      JsonArray var4 = lIIl11l111lIIl1ll(var0, var1);
      IllI1l1l1(var4.size() == var2, var1 + " rows mismatch");
      float[][] var5 = new float[var2][var3];

      for (int var6 = 0; var6 < var2; var6++) {
         JsonArray var7 = var4.get(var6).getAsJsonArray();
         IllI1l1l1(var7.size() == var3, var1 + " cols mismatch");

         for (int var8 = 0; var8 < var3; var8++) {
            var5[var6][var8] = var7.get(var8).getAsFloat();
         }
      }

      return var5;
   }

   private static float[] l1I1IlllIlI(float[] var0, float[] var1, float[] var2) {
      float var3 = 0.0F;

      for (float var7 : var0) {
         var3 += var7;
      }

      var3 /= var0.length;
      float var11 = 0.0F;

      for (float var8 : var0) {
         float var9 = var8 - var3;
         var11 += var9 * var9;
      }

      var11 /= var0.length;
      float var14 = (float)(1.0 / Math.sqrt(var11 + 1.0E-5));
      float[] var16 = new float[var0.length];

      for (int var18 = 0; var18 < var0.length; var18++) {
         var16[var18] = (var0[var18] - var3) * var14 * var1[var18] + var2[var18];
      }

      return var16;
   }

   private static JsonArray lIIl11l111lIIl1ll(JsonObject var0, String var1) {
      JsonElement var2 = var0.get(var1);
      IllI1l1l1(var2 != null && var2.isJsonArray(), "missing array " + var1);
      return var2.getAsJsonArray();
   }

   public int I111Il1Il1I1Il11111() {
      return this.llll11lIIIl1lII;
   }

   private static float[] IllI1l1l1(JsonObject var0, String var1, int var2) {
      JsonArray var3 = lIIl11l111lIIl1ll(var0, var1);
      IllI1l1l1(var3.size() == var2, var1 + " length mismatch");
      float[] var4 = new float[var2];

      for (int var5 = 0; var5 < var2; var5++) {
         var4[var5] = var3.get(var5).getAsFloat();
         IllI1l1l1(Float.isFinite(var4[var5]), "non-finite " + var1);
      }

      return var4;
   }

   public static lIIIIIll1IIlIllIIl11IlllI1ll l11l1ll111() {
      for (Path var1 : List.of(
         Path.of("models", "neuraim_center_motor_v2.json"),
         Path.of("run", "models", "neuraim_center_motor_v2.json"),
         Path.of("neuraim_center_motor_v2.json"),
         Path.of("..", "models", "neuraim_center_motor_v2.json")
      )) {
         if (Files.isRegularFile(var1)) {
            try {
               lIIIIIll1IIlIllIIl11IlllI1ll var2 = IlllIlllllllIIlI1lI11I11lIll(var1);
               System.out.println("[Neuraim] Loaded center motor " + var1.toAbsolutePath());
               return var2;
            } catch (IOException var4) {
               System.err.println("[Neuraim] Failed to load " + var1 + ": " + var4.getMessage());
            }
         }
      }

      InputStream var5 = l1l11lll1IIIlll11I1IIlI.lIIIIIll1IIlIllIIl11IlllI1ll("neuraim_center_motor_v2.json");
      if (var5 != null) {
         try {
            return lIll1Il1lll111l11l1I1llllI(var5);
         } catch (IOException var3) {
            System.err.println("[Neuraim] Bundled center motor is invalid: " + var3.getMessage());
         }
      }

      System.err.println("[Neuraim] neuraim_center_motor_v2.json not found; TestRotationModeV3 disabled");
      return null;
   }

   private static JsonObject I1l11IIlIIIll1l1lI1II(JsonObject var0, String var1) {
      JsonElement var2 = var0.get(var1);
      IllI1l1l1(var2 != null && var2.isJsonObject(), "missing object " + var1);
      return var2.getAsJsonObject();
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private static int II1Il11l111II11IIl(JsonObject var0, String var1) {
      return 0;
   }

   public void reset() {
      Arrays.fill(this.l1I1II1lI1II, 0);
   }
}
