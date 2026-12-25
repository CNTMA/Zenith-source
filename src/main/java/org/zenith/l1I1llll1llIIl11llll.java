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
import java.util.List;
import java.util.Random;

public final class l1I1llll1llIIl11llll {
   public static final String l1l1lll1lIl11ll = "neuraim_java_endpoint_pipeline_v1";
   public static final String lIIII1111I1IlI1II1lllI = "neuraim_endpoint_pipeline_v1.json";
   private static final int lII1IlIIl1lIl11l1I11lIlI1111l = 2;
   private static final int Illlll111l11III111lI1IIll = 14;
   private static final int lIIIlIII11 = 6;
   private static final float Il11lllIlllIl1I1llIllllI = 50.0F;
   private final int IlIll1l1I1II11lIIIlIIl1;
   private final int I1lII1ll111l11lIIIl;
   private final int lIIl1IIIIIIl11I11ll1l;
   private final int I1IlI1l1lI;
   private final int IllIIIIl1llllIllI1lI1;
   private final int lIIIllI11Il1l11IllllI11l;
   private final int lIIIlllIll1I11l11IIlllI;
   private final float IIl11lIIlIlllll1l111lI;
   private final float IIl111IlIIl1I11ll111I1l11l1;
   private final float[] l11I11II1IlllI;
   private final float[] llIIlI1IIlllI1II1III1;
   private final float[] lI1I1llI1l1II1IlIll;
   private final float[] IIIlIlIIlII11Il1;
   private final int[] IlI111l;
   private final float[][] IIlIl11l1lllI1l11lIIlllI;
   private final float[][] IllI1lll1I;
   private final float[][] I1llI1I1I1I1lI1llII11IlII;
   private final float[] llIIIll111I1l;
   private final float[] llIIIlI11II1IIIllllIIII11Il;
   private final float[] Il11I1l1ll1l11II11I1l1;
   private final float[][] l1lII1I1lllllI1IIl1lIIl1;
   private final float[][] Il1l1I1II11llI1ll1111;
   private final float[][] Il1111ll1Illl1I1I;
   private final float[] llII11l1ll1IlllI1l11l;
   private final float[] I1II1I111I;
   private final float[] llllIlll1IIl1I1l11I;
   private final float II1I1I1lI1IIIIlll11lIIl;
   private final float I1IlIl1lII1IIl11l1ll;
   private final float lII1I1Il1llIIlI111llIIl11;
   private final float ll11l1II11IIIIII1l;
   private final float[][] lI11ll1IIl1llIllI;
   private final float[][] I1l111l1lI11lI;
   private final float[][] ll1lIII1I1Il11III111llI1111;
   private final float[] llII1IIII1I1lIlI;
   private final float[] IIll1l1ll1;
   private final float[] lI111llIIIl111II1111l1;
   private final float[][] lllllI1llIlIlIl11II1IlI1Il1l1I;
   private final float[][] IIIIIII1lIl11llI1I1Ill1IIl;
   private final float[] lIllIlI11lI1ll1I;
   private final float[] IlIlII11I111II;
   private final float[][] I1Il1IlIII1ll1l1Il11l1llI1l;
   private final float[][] lIllI1lIII;
   private final float[][] l1l1l111lIIlI;
   private final float[] lII1l1Il1Il1IIIlI11I;
   private final float[] lIIlIlIlI1;
   private final float[] IIIl11IIIll;
   private static final int __avt = 23070;

   public static l1I1llll1llIIl11llll lI1lI1II1l() {
      for (Path var1 : List.of(
         Path.of("models", "neuraim_endpoint_pipeline_v1.json"),
         Path.of("run", "models", "neuraim_endpoint_pipeline_v1.json"),
         Path.of("neuraim_endpoint_pipeline_v1.json"),
         Path.of("..", "models", "neuraim_endpoint_pipeline_v1.json")
      )) {
         if (Files.isRegularFile(var1)) {
            try {
               l1I1llll1llIIl11llll var2 = CloudManager(var1);
               System.out.println("[Neuraim] Loaded endpoint pipeline " + var1.toAbsolutePath());
               return var2;
            } catch (IOException var4) {
               System.err.println("[Neuraim] Failed to load " + var1 + ": " + var4.getMessage());
            }
         }
      }

      InputStream var5 = l1l11lll1IIIlll11I1IIlI.lIIIIIll1IIlIllIIl11IlllI1ll("neuraim_endpoint_pipeline_v1.json");
      if (var5 != null) {
         try {
            return IIl1IlII1III1IIl1IIl(var5);
         } catch (IOException var3) {
            System.err.println("[Neuraim] Bundled endpoint pipeline is invalid: " + var3.getMessage());
         }
      }

      System.err.println("[Neuraim] neuraim_endpoint_pipeline_v1.json not found; TestRotationModeV3 disabled");
      return null;
   }

   private static JsonObject I1l11IIlIIIll1l1lI1II(JsonObject var0, String var1) {
      JsonElement var2 = var0.get(var1);
      IllI1l1l1(var2 != null && var2.isJsonObject(), "missing object " + var1);
      return var2.getAsJsonObject();
   }

   private static float CaptchaLogger(float var0) {
      return (float)(1.0 / (1.0 + Math.exp(-var0)));
   }

   private float[][] Animation(float[][] var1) {
      float[] var2 = var1[var1.length - 1];
      float[][] var3 = new float[2][6];
      int[] var4 = new int[]{27, 28};
      int[] var5 = new int[]{29, 30};
      int[] var6 = new int[]{33, 34};
      int[] var7 = new int[]{35, 36};
      int[] var8 = new int[]{41, 42};

      for (int var9 = 0; var9 < 2; var9++) {
         float var10 = 0.0F;

         for (int var11 = var1.length - 1; var11 >= 0; var11--) {
            float var12 = var1[var11][var4[var9]];
            if (var12 != 0.0F) {
               var10 = Math.signum(var12);
               break;
            }
         }

         var3[var9][0] = var2[var4[var9]];
         var3[var9][1] = var2[var5[var9]];
         var3[var9][2] = var2[var6[var9]];
         var3[var9][3] = var10 == 0.0F ? 50.0F : var2[var7[var9]];
         var3[var9][4] = var10;
         var3[var9][5] = var2[var8[var9]];
      }

      return var3;
   }

   private static float[] Illll1l1l1Il(float[] var0) {
      for (int var1 = 0; var1 < var0.length; var1++) {
         if (var0[var1] < 0.0F) {
            var0[var1] = (float)Math.expm1(var0[var1]);
         }
      }

      return var0;
   }

   public int I111Il1Il1I1Il11111() {
      return this.I1IlI1l1lI;
   }

   private static float[] lIIl11l111lIIl1ll(float[]... var0) {
      int var1 = 0;

      for (float[] var5 : var0) {
         var1 += var5.length;
      }

      float[] var8 = new float[var1];
      int var9 = 0;

      for (float[] var7 : var0) {
         System.arraycopy(var7, 0, var8, var9, var7.length);
         var9 += var7.length;
      }

      return var8;
   }

   public int l1IIlIIl1III11I() {
      return this.IlIll1l1I1II11lIIIlIIl1;
   }

   public float[] l1I1IlllIlI(Random var1) {
      return II1Il11l111II11IIl(var1, 5);
   }

   private static int I111IIll11l(double var0) {
      if (!Double.isFinite(var0)) {
         return 0;
      } else if (var0 >= 2.147483647E9) {
         return Integer.MAX_VALUE;
      } else {
         return var0 <= -2.1474836E9F ? Integer.MIN_VALUE : (int)Math.round(var0);
      }
   }

   private static float Il1lI1l1I1II1I1IIIllI(float var0) {
      float var1 = var0 < 0.0F ? -1.0F : 1.0F;
      double var2 = Math.abs((double)var0);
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
      return (float)(var1 * (1.0 - var6));
   }

   private static JsonArray lIIl11l111lIIl1ll(JsonObject var0, String var1) {
      JsonElement var2 = var0.get(var1);
      IllI1l1l1(var2 != null && var2.isJsonArray(), "missing array " + var1);
      return var2.getAsJsonArray();
   }

   private static float[] l11IllI1I11(float[] var0) {
      for (int var1 = 0; var1 < var0.length; var1++) {
         var0[var1] = (float)Math.tanh(var0[var1]);
      }

      return var0;
   }

   private static String I1lIIII1III1lIlIl1l(JsonObject var0, String var1) {
      JsonElement var2 = var0.get(var1);
      IllI1l1l1(var2 != null && var2.isJsonPrimitive(), "missing string " + var1);
      return var2.getAsString();
   }

   private static int SkullItemFilter(JsonObject var0, String var1) {
      return Math.round(I1l1llll1llIlIl1II11II(var0, var1));
   }

   private static float I1l1llll1llIlIl1II11II(JsonObject var0, String var1) {
      JsonElement var2 = var0.get(var1);
      IllI1l1l1(var2 != null && var2.isJsonPrimitive(), "missing number " + var1);
      float var3 = var2.getAsFloat();
      IllI1l1l1(Float.isFinite(var3), "non-finite " + var1);
      return var3;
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

   private static void IllI1l1l1(boolean var0, String var1) {
      if (!var0) {
         throw new IllegalArgumentException(var1);
      }
   }

   public float[] IllI1l1l1(Random var1) {
      return II1Il11l111II11IIl(var1, this.lIIIlllIll1I11l11IIlllI);
   }

   private void I1l11IIlIIIll1l1lI1II(float[][] var1) {
      IllI1l1l1(var1 != null && var1.length == this.IlIll1l1I1II11lIIIlIIl1, "history tick count mismatch");

      for (float[] var5 : var1) {
         IllI1l1l1(var5 != null && var5.length == this.I1IlI1l1lI, "history feature width mismatch");

         for (float var9 : var5) {
            IllI1l1l1(Float.isFinite(var9), "non-finite history feature");
         }
      }
   }

   private static float[][] II1Il11l111II11IIl(JsonObject var0, String var1, int var2, int var3) {
      JsonArray var4 = lIIl11l111lIIl1ll(var0, var1);
      IllI1l1l1(var4.size() == var2, var1 + " rows mismatch");
      float[][] var5 = new float[var2][var3];

      for (int var6 = 0; var6 < var2; var6++) {
         JsonArray var7 = var4.get(var6).getAsJsonArray();
         IllI1l1l1(var7.size() == var3, var1 + " columns mismatch");

         for (int var8 = 0; var8 < var3; var8++) {
            var5[var6][var8] = var7.get(var8).getAsFloat();
         }
      }

      return var5;
   }

   public int III1III1l() {
      return this.lIIl1IIIIIIl11I11ll1l;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public static l1I1llll1llIIl11llll IIl1IlII1III1IIl1IIl(InputStream var0) throws IOException {
      if (__avt == 23070) {
         try (InputStreamReader var1 = new InputStreamReader(var0, StandardCharsets.UTF_8)) {
            return l1IIl11lI(var1);
         }
      } else {
         throw new IllegalStateException();
      }
   }

   public int[] II1Il11l111II11IIl(float[][] var1, int[] var2, float[] var3, Random var4) {
      IllI1l1l1(var4 != null, "random is required");
      float[] var5 = new float[2];
      float[] var6 = new float[2];
      float[] var7 = new float[2];

      for (int var8 = 0; var8 < 2; var8++) {
         var5[var8] = var4.nextFloat();
         var6[var8] = var4.nextFloat();
         var7[var8] = (float)var4.nextGaussian();
      }

      return this.II1Il11l111II11IIl(var1, var2, var3, var5, var6, var7);
   }

   private l1I1llll1llIIl11llll(JsonObject var1) {
      IllI1l1l1("neuraim_java_endpoint_pipeline_v1".equals(I1lIIII1III1lIlIl1l(var1, "format")), "unexpected endpoint model format");
      JsonObject var2 = I1l11IIlIIIll1l1lI1II(var1, "runtime");
      this.IlIll1l1I1II11lIIIlIIl1 = SkullItemFilter(var2, "history_ticks");
      this.I1lII1ll111l11lIIIl = SkullItemFilter(var2, "endpoint_horizon_ticks");
      this.lIIl1IIIIIIl11I11ll1l = SkullItemFilter(var2, "planner_noise_refresh_ticks");
      this.IIl11lIIlIlllll1l111lI = I1l1llll1llIlIl1II11II(var2, "motor_magnitude_std_fraction");
      IllI1l1l1(this.IlIll1l1I1II11lIIIlIIl1 == 20 && this.I1lII1ll111l11lIIIl == 5, "unsupported temporal contract");
      JsonObject var3 = I1l11IIlIIIll1l1lI1II(var1, "features");
      JsonArray var4 = lIIl11l111lIIl1ll(var3, "columns");
      this.I1IlI1l1lI = var4.size();
      IllI1l1l1(this.I1IlI1l1lI == 55, "closed-loop planner requires 55 features");
      IllI1l1l1("movement_input_jump".equals(var4.get(47).getAsString()), "planner feature order mismatch at movement_input_jump");
      this.IlI111l = l1lll11l1l(var3, "motor_feature_indices", 14);
      JsonObject var5 = I1l11IIlIIIll1l1lI1II(var1, "planner");
      JsonObject var6 = I1l11IIlIIIll1l1lI1II(var5, "architecture");
      IllI1l1l1(SkullItemFilter(var6, "input_dim") == this.I1IlI1l1lI, "planner input width mismatch");
      this.IllIIIIl1llllIllI1lI1 = SkullItemFilter(var6, "hidden_dim");
      IllI1l1l1(SkullItemFilter(var6, "num_layers") == 1, "only one planner GRU layer is supported");
      JsonObject var7 = I1l11IIlIIIll1l1lI1II(var5, "scales");
      this.l11I11II1IlllI = IllI1l1l1(var7, "feature_mean", this.I1IlI1l1lI);
      this.llIIlI1IIlllI1II1III1 = IllI1l1l1(var7, "feature_scale", this.I1IlI1l1lI);
      this.lI1I1llI1l1II1IlIll = IllI1l1l1(var7, "log_magnitude_mean", 2);
      this.IIIlIlIIlII11Il1 = IllI1l1l1(var7, "log_magnitude_scale", 2);

      for (float var11 : this.llIIlI1IIlllI1II1III1) {
         IllI1l1l1(var11 > 0.0F, "invalid feature scale");
      }

      JsonObject var13 = I1l11IIlIIIll1l1lI1II(var5, "weights");
      this.IIlIl11l1lllI1l11lIIlllI = II1Il11l111II11IIl(var13, "encoder.weight_ih_l0", 3 * this.IllIIIIl1llllIllI1lI1, this.I1IlI1l1lI);
      this.IllI1lll1I = II1Il11l111II11IIl(var13, "encoder.weight_hh_l0", 3 * this.IllIIIIl1llllIllI1lI1, this.IllIIIIl1llllIllI1lI1);
      this.llIIIll111I1l = IllI1l1l1(var13, "encoder.bias_ih_l0", 3 * this.IllIIIIl1llllIllI1lI1);
      this.llIIIlI11II1IIIllllIIII11Il = IllI1l1l1(var13, "encoder.bias_hh_l0", 3 * this.IllIIIIl1llllIllI1lI1);
      this.I1llI1I1I1I1lI1llII11IlII = II1Il11l111II11IIl(var13, "context.0.weight", this.IllIIIIl1llllIllI1lI1, this.IllIIIIl1llllIllI1lI1);
      this.Il11I1l1ll1l11II11I1l1 = IllI1l1l1(var13, "context.0.bias", this.IllIIIIl1llllIllI1lI1);
      this.l1lII1I1lllllI1IIl1lIIl1 = II1Il11l111II11IIl(var13, "mode_head.weight", 4, this.IllIIIIl1llllIllI1lI1);
      this.llII11l1ll1IlllI1l11l = IllI1l1l1(var13, "mode_head.bias", 4);
      this.Il1l1I1II11llI1ll1111 = II1Il11l111II11IIl(var13, "sign_head.weight", 2, this.IllIIIIl1llllIllI1lI1);
      this.I1II1I111I = IllI1l1l1(var13, "sign_head.bias", 2);
      this.Il1111ll1Illl1I1I = II1Il11l111II11IIl(var13, "magnitude_head.weight", 4, this.IllIIIIl1llllIllI1lI1);
      this.llllIlll1IIl1I1l11I = IllI1l1l1(var13, "magnitude_head.bias", 4);
      JsonObject var14 = I1l11IIlIIIll1l1lI1II(var1, "motor");
      JsonObject var15 = I1l11IIlIIIll1l1lI1II(var14, "architecture");
      this.lIIIllI11Il1l11IllllI11l = SkullItemFilter(var15, "hidden_dim");
      this.lIIIlllIll1I11l11IIlllI = SkullItemFilter(var15, "style_dim");
      this.IIl111IlIIl1I11ll111I1l11l1 = I1l1llll1llIlIl1II11II(var15, "sign_prior_strength");
      IllI1l1l1(SkullItemFilter(var15, "history_ticks") == this.IlIll1l1I1II11lIIIlIIl1, "motor history mismatch");
      JsonObject var16 = I1l11IIlIIIll1l1lI1II(var14, "scales");
      this.II1I1I1lI1IIIIlll11lIIl = I1l1llll1llIlIl1II11II(var16, "action_yaw");
      this.I1IlIl1lII1IIl11l1ll = I1l1llll1llIlIl1II11II(var16, "action_pitch");
      this.lII1I1Il1llIIlI111llIIl11 = I1l1llll1llIlIl1II11II(var16, "endpoint_yaw");
      this.ll11l1II11IIIIII1l = I1l1llll1llIlIl1II11II(var16, "endpoint_pitch");
      JsonObject var12 = I1l11IIlIIIll1l1lI1II(var14, "weights");
      this.lI11ll1IIl1llIllI = II1Il11l111II11IIl(var12, "history_encoder.weight_ih_l0", 3 * this.lIIIllI11Il1l11IllllI11l, 14);
      this.I1l111l1lI11lI = II1Il11l111II11IIl(var12, "history_encoder.weight_hh_l0", 3 * this.lIIIllI11Il1l11IllllI11l, this.lIIIllI11Il1l11IllllI11l);
      this.llII1IIII1I1lIlI = IllI1l1l1(var12, "history_encoder.bias_ih_l0", 3 * this.lIIIllI11Il1l11IllllI11l);
      this.IIll1l1ll1 = IllI1l1l1(var12, "history_encoder.bias_hh_l0", 3 * this.lIIIllI11Il1l11IllllI11l);
      this.ll1lIII1I1Il11III111llI1111 = II1Il11l111II11IIl(
         var12, "context.0.weight", this.lIIIllI11Il1l11IllllI11l, this.lIIIllI11Il1l11IllllI11l + 2 + this.lIIIlllIll1I11l11IIlllI + 12
      );
      this.lI111llIIIl111II1111l1 = IllI1l1l1(var12, "context.0.bias", this.lIIIllI11Il1l11IllllI11l);
      this.lllllI1llIlIlIl11II1IlI1Il1l1I = II1Il11l111II11IIl(var12, "decoder.weight_ih", 3 * this.lIIIllI11Il1l11IllllI11l, 17);
      this.IIIIIII1lIl11llI1I1Ill1IIl = II1Il11l111II11IIl(var12, "decoder.weight_hh", 3 * this.lIIIllI11Il1l11IllllI11l, this.lIIIllI11Il1l11IllllI11l);
      this.lIllIlI11lI1ll1I = IllI1l1l1(var12, "decoder.bias_ih", 3 * this.lIIIllI11Il1l11IllllI11l);
      this.IlIlII11I111II = IllI1l1l1(var12, "decoder.bias_hh", 3 * this.lIIIllI11Il1l11IllllI11l);
      this.I1Il1IlIII1ll1l1Il11l1llI1l = II1Il11l111II11IIl(var12, "active_head.weight", 2, this.lIIIllI11Il1l11IllllI11l);
      this.lII1l1Il1Il1IIIlI11I = IllI1l1l1(var12, "active_head.bias", 2);
      this.lIllI1lIII = II1Il11l111II11IIl(var12, "sign_head.weight", 2, this.lIIIllI11Il1l11IllllI11l);
      this.lIIlIlIlI1 = IllI1l1l1(var12, "sign_head.bias", 2);
      this.l1l1l111lIIlI = II1Il11l111II11IIl(var12, "magnitude_head.weight", 2, this.lIIIllI11Il1l11IllllI11l);
      this.IIIl11IIIll = IllI1l1l1(var12, "magnitude_head.bias", 2);
   }

   private static int[] l1lll11l1l(JsonObject var0, String var1, int var2) {
      JsonArray var3 = lIIl11l111lIIl1ll(var0, var1);
      IllI1l1l1(var3.size() == var2, var1 + " length mismatch");
      int[] var4 = new int[var2];

      for (int var5 = 0; var5 < var2; var5++) {
         var4[var5] = var3.get(var5).getAsInt();
      }

      return var4;
   }

   private static l1I1llll1llIIl11llll l1IIl11lI(Reader var0) throws IOException {
      try {
         JsonObject var1 = (JsonObject)new Gson().fromJson(var0, JsonObject.class);
         IllI1l1l1(var1 != null, "empty endpoint model JSON");
         return new l1I1llll1llIIl11llll(var1);
      } catch (RuntimeException var2) {
         throw new IOException("invalid Neuraim endpoint model: " + var2.getMessage(), var2);
      }
   }

   public int[] l1I1IlllIlI(float[][] var1, float[] var2) {
      this.I1l11IIlIIIll1l1lI1II(var1);
      IllI1l1l1(var2 != null && var2.length == 5, "planner noise width mismatch");
      float[] var3 = new float[this.IllIIIIl1llllIllI1lI1];

      for (float[] var7 : var1) {
         float[] var8 = new float[this.I1IlI1l1lI];

         for (int var9 = 0; var9 < this.I1IlI1l1lI; var9++) {
            var8[var9] = (var7[var9] - this.l11I11II1IlllI[var9]) / this.llIIlI1IIlllI1II1III1[var9];
         }

         var3 = II1Il11l111II11IIl(
            var8, var3, this.IIlIl11l1lllI1l11lIIlllI, this.IllI1lll1I, this.llIIIll111I1l, this.llIIIlI11II1IIIllllIIII11Il, this.IllIIIIl1llllIllI1lI1
         );
      }

      float[] var19 = Illll1l1l1Il(II1Il11l111II11IIl(this.I1llI1I1I1I1lI1llII11IlII, this.Il11I1l1ll1l11II11I1l1, var3));
      float[] var20 = II1Il11l111II11IIl(this.l1lII1I1lllllI1IIl1lIIl1, this.llII11l1ll1IlllI1l11l, var19);
      float[] var21 = II1Il11l111II11IIl(this.Il1l1I1II11llI1ll1111, this.I1II1I111I, var19);
      float[] var22 = II1Il11l111II11IIl(this.Il1111ll1Illl1I1I, this.llllIlll1IIl1I1l11I, var19);
      float var23 = Il11I1lI1llll1I1111ll(var2[0]);
      float[] var24 = ItemFilter(var20);
      int var10 = 3;
      float var11 = 0.0F;

      for (int var12 = 0; var12 < var24.length; var12++) {
         var11 += var24[var12];
         if (var23 <= var11) {
            var10 = var12;
            break;
         }
      }

      int[] var25 = new int[2];

      for (int var13 = 0; var13 < 2; var13++) {
         if ((var10 & 1 << var13) != 0) {
            float var14 = Il11I1lI1llll1I1111ll(var2[1 + var13]) < CaptchaLogger(var21[var13]) ? 1.0F : -1.0F;
            float var15 = -3.0F + 4.5F * CaptchaLogger(var22[2 + var13]);
            float var16 = var22[var13] + (float)Math.exp(var15) * var2[3 + var13];
            float var17 = var16 * this.IIIlIlIIlII11Il1[var13] + this.lI1I1llI1l1II1IlIll[var13];
            int var18 = I111IIll11l(Math.max(1.0, Math.expm1(var17)));
            var25[var13] = var14 > 0.0F ? var18 : -var18;
         }
      }

      return var25;
   }

   private static l1I1llll1llIIl11llll I111Il1Il1I1Il11111_R1() {
      return null;
   }

   public static l1I1llll1llIIl11llll CloudManager(Path var0) throws IOException {
      if (__avt == 23070) {
         try (BufferedReader var1 = Files.newBufferedReader(var0, StandardCharsets.UTF_8)) {
            return l1IIl11lI(var1);
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private static float Il11I1lI1llll1I1111ll(float var0) {
      return Math.max(1.0E-7F, Math.min(0.9999999F, 0.5F * (1.0F + Il1lI1l1I1II1I1IIIllI(var0 * 0.70710677F))));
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

   private static float[] ItemFilter(float[] var0) {
      float var1 = -Float.MAX_VALUE;

      for (float var5 : var0) {
         var1 = Math.max(var1, var5);
      }

      float[] var6 = new float[var0.length];
      float var7 = 0.0F;

      for (int var8 = 0; var8 < var0.length; var8++) {
         var6[var8] = (float)Math.exp(var0[var8] - var1);
         var7 += var6[var8];
      }

      for (int var9 = 0; var9 < var6.length; var9++) {
         var6[var9] /= var7;
      }

      return var6;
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

   public int[] II1Il11l111II11IIl(float[][] var1, int[] var2, float[] var3, float[] var4, float[] var5, float[] var6) {
      this.I1l11IIlIIIll1l1lI1II(var1);
      IllI1l1l1(var2 != null && var2.length == 2, "endpoint width mismatch");
      IllI1l1l1(var3 != null && var3.length == this.lIIIlllIll1I11l11IIlllI, "motor style width mismatch");
      IllI1l1l1(var4 != null && var4.length == 2, "active noise width mismatch");
      IllI1l1l1(var5 != null && var5.length == 2, "sign noise width mismatch");
      IllI1l1l1(var6 != null && var6.length == 2, "magnitude noise width mismatch");
      float[] var7 = new float[]{
         this.II1I1I1lI1IIIIlll11lIIl,
         this.I1IlIl1lII1IIl11l1ll,
         this.II1I1I1lI1IIIIlll11lIIl,
         this.I1IlIl1lII1IIl11l1ll,
         this.II1I1I1lI1IIIIlll11lIIl,
         this.I1IlIl1lII1IIl11l1ll,
         50.0F,
         50.0F,
         50.0F,
         50.0F,
         1.0F,
         1.0F,
         this.II1I1I1lI1IIIIlll11lIIl,
         this.I1IlIl1lII1IIl11l1ll
      };
      float[] var8 = new float[this.lIIIllI11Il1l11IllllI11l];

      for (float[] var12 : var1) {
         float[] var13 = new float[14];

         for (int var14 = 0; var14 < var13.length; var14++) {
            var13[var14] = var12[this.IlI111l[var14]] / var7[var14];
         }

         var8 = II1Il11l111II11IIl(
            var13, var8, this.lI11ll1IIl1llIllI, this.I1l111l1lI11lI, this.llII1IIII1I1lIlI, this.IIll1l1ll1, this.lIIIllI11Il1l11IllllI11l
         );
      }

      float[][] var32 = this.Animation(var1);
      float[] var33 = new float[]{
         this.II1I1I1lI1IIIIlll11lIIl,
         this.II1I1I1lI1IIIIlll11lIIl,
         50.0F,
         50.0F,
         1.0F,
         this.II1I1I1lI1IIIIlll11lIIl,
         this.I1IlIl1lII1IIl11l1ll,
         this.I1IlIl1lII1IIl11l1ll,
         50.0F,
         50.0F,
         1.0F,
         this.I1IlIl1lII1IIl11l1ll
      };
      float[] var34 = new float[12];
      int var35 = 0;

      for (int var36 = 0; var36 < 2; var36++) {
         for (int var38 = 0; var38 < 6; var38++) {
            var34[var35] = var32[var36][var38] / var33[var35++];
         }
      }

      float[] var37 = new float[]{var2[0] / this.lII1I1Il1llIIlI111llIIl11, var2[1] / this.ll11l1II11IIIIII1l};
      float[] var39 = lIIl11l111lIIl1ll(var8, var37, var3, var34);
      var8 = l11IllI1I11(II1Il11l111II11IIl(this.ll1lIII1I1Il11III111llI1111, this.lI111llIIIl111II1111l1, var39));
      float[] var15 = var1[var1.length - 1];
      float[] var16 = lIIl11l111lIIl1ll(
         var37, var34, new float[]{var15[27] / this.II1I1I1lI1IIIIlll11lIIl, var15[28] / this.I1IlIl1lII1IIl11l1ll}, new float[]{0.2F}
      );
      var8 = II1Il11l111II11IIl(
         var16,
         var8,
         this.lllllI1llIlIlIl11II1IlI1Il1l1I,
         this.IIIIIII1lIl11llI1I1Ill1IIl,
         this.lIllIlI11lI1ll1I,
         this.IlIlII11I111II,
         this.lIIIllI11Il1l11IllllI11l
      );
      float[] var17 = II1Il11l111II11IIl(this.I1Il1IlIII1ll1l1Il11l1llI1l, this.lII1l1Il1Il1IIIlI11I, var8);
      float[] var18 = II1Il11l111II11IIl(this.lIllI1lIII, this.lIIlIlIlI1, var8);
      float[] var19 = II1Il11l111II11IIl(this.l1l1l111lIIlI, this.IIIl11IIIll, var8);
      float[] var20 = new float[]{this.II1I1I1lI1IIIIlll11lIIl, this.I1IlIl1lII1IIl11l1ll};
      int[] var21 = new int[2];

      for (int var22 = 0; var22 < 2; var22++) {
         if (!(var4[var22] >= CaptchaLogger(var17[var22]))) {
            float var23 = Math.signum(var2[var22]);
            boolean var24 = var5[var22] < CaptchaLogger(var18[var22] + this.IIl111IlIIl1I11ll111I1l11l1 * var23);
            double var25 = Math.max(1.0, Math.abs(var2[var22]) / 5.0 + Math.tanh(var19[var22]) * var20[var22] * 0.5);
            double var27 = var25 + var20[var22] * this.IIl11lIIlIlllll1l111lI * var6[var22];
            int var29 = Math.max(1, I111IIll11l(var27));
            var21[var22] = var24 ? var29 : -var29;
         }
      }

      return var21;
   }

   private static float[] II1Il11l111II11IIl(Random var0, int var1) {
      float[] var2 = new float[var1];

      for (int var3 = 0; var3 < var1; var3++) {
         var2[var3] = (float)var0.nextGaussian();
      }

      return var2;
   }
}
