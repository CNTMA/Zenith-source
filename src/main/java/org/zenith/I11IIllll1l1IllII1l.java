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
import java.lang.runtime.ObjectMethods;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Random;

public final class I11IIllll1l1IllII1l {
   public static final String ll1IIl1111ll111l1I111lllI1I = "neuraim_java_world_style_plan_v1";
   public static final String l1lI11ll1II1I11l1111lI1 = "neuraim_aim_world_v1.json";
   private final int IllIlI1llIlI111Ill;
   private final int IlIlI1111lI1IIl1lIll1l1II1Ill1;
   private final int llI1II1IIl1ll;
   private final int lIIl11lIlI;
   private final int IIll1lIII;
   private final int l1IlIIIllllII1II1;
   private final int ll11ll1ll11IlllI1I1I1l11IIl;
   private final int l1II1lII1III1lII;
   private final int III11Illl1lIlIl11lI;
   private final int Il11ll1I11l1llIII1l1IlIll1;
   private final int I1II1llI11l;
   private final int Il11l111IIIl;
   private final String IlIll1ll1lI1l1111l1;
   private final String II1I1II1l11lIlIIllIll1ll;
   private final float l11lllIlII1Il1lIll1l1l1Il1lI1;
   private final float ll1IlI1I1Ill11l11;
   private final float III1lI1lIllIIIl1I1111l1II;
   private final float IlI1lI111llIl1lIIIl;
   private final float lI11Il11I111IlIl1ll1111l1l;
   private final float I1II11I1lI1III111I;
   private final float II1Il1I11Ill1IlIllI1l;
   private final float IIlIIlllIIlI;
   private final float IllI1l111lI1l11llI1l1;
   private final int lll1l1I111llllIl1;
   private final float[] ll1111Il1II1I1;
   private final float[] lII1lll1l1l1l111;
   private final boolean[] IlI1lI1lIIIII1llIl11I1llIl;
   private final float[][][] IIII1II11lIIIII11IIIlll1Il1I11;
   private final float[][][] I11llllll11I111IlI111Ill11I;
   private final float[][] II1111Il1Il1l1l11I11IIIl11I;
   private final float[][] lllIIlIllIl1I11l1IIlI;
   private final float[] Il1l1llll1lI1IlIl;
   private final float[] lIII11l111l;
   private final float[][][][][] lIII11I11111I;
   private final float[][][][][] l1llIIllll;
   private final float[] IlI11lIll1lI11II1IlIl111I1;
   private final float[] l1IlIlI1ll1IIIIIIl1l1l1l;
   private final float[][] I11lIll11lI;
   private final float[][] I11llll111I1l1II1Il11I11lI;
   private final float[][] III1Illlll1IlI1l11IlIIIl11llI;
   private final float[][] lIl11I1lI1llll111l1l1I11IIIl;
   private final float[] l11IIll1llIl1Il11lI1I;
   private final float[] lIIlllIIllIl11l1IIl1l1I1I;
   private final float[] lIIIlIlIIl111ll;
   private final float[] lIl1IIIIII1Illl1lIlIIl1l1;
   private final float[] IlIIlIlll1l11;
   private final float[] I1111l1ll1llI1IllI1IlIlI1lI;
   private final float[] IlIIll1II11lIlI1IlI111lI1IIll;
   private final float[] l1IIIlIllI11ll;
   private final float[] l1III1IIlIl11ll11ll1ll111;
   private final float[] lllI1lIIl11lIIIl1lI1;
   private static final int __avt = 23070;

   public int l1llI11ll11IlIlI1l1l1llI() {
      return this.Il11l111IIIl;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public int l1IIlIIl1III11I() {
      return this.I1II1llI11l;
   }

   public String I1II1I1I1111l1lI11() {
      return this.II1I1II1l11lIlIIllIll1ll;
   }

   private I11IIllll1l1IllII1l(JsonObject var1) {
      IllI1l1l1("neuraim_java_world_style_plan_v1".equals(I1lIIII1III1lIlIl1l(var1, "format")), "unexpected model format");
      JsonObject var2 = I1l11IIlIIIll1l1lI1II(var1, "architecture");
      this.IllIlI1llIlI111Ill = SkullItemFilter(var2, "input_dim");
      this.IlIlI1111lI1IIl1lIll1l1II1Ill1 = SkullItemFilter(var2, "hidden_dim");
      this.llI1II1IIl1ll = SkullItemFilter(var2, "num_layers");
      this.lIIl11lIlI = SkullItemFilter(var2, "horizons");
      this.IIll1lIII = SkullItemFilter(var2, "style_dim");
      this.l1IlIIIllllII1II1 = SkullItemFilter(var2, "physics_input_dim");
      this.Il11ll1I11l1llIII1l1IlIll1 = SkullItemFilter(var2, "physics_embedding_dim");
      this.ll11ll1ll11IlllI1I1I1l11IIl = SkullItemFilter(var2, "wall_channels");
      this.l1II1lII1III1lII = SkullItemFilter(var2, "wall_size");
      this.III11Illl1lIlIl11lI = SkullItemFilter(var2, "wall_embedding_dim");
      this.l11lllIlII1Il1lIll1l1l1Il1lI1 = I1l1llll1llIlIl1II11II(var2, "count_scale");
      this.ll1IlI1I1Ill11l11 = I1l1llll1llIlIl1II11II(var2, "min_log_scale");
      this.III1lI1lIllIIIl1I1111l1II = I1l1llll1llIlIl1II11II(var2, "max_log_scale");
      this.IlI1lI111llIl1lIIIl = I1l1llll1llIlIl1II11II(var2, "max_correlation");
      IllI1l1l1(this.llI1II1IIl1ll > 0, "num_layers must be positive");
      IllI1l1l1(this.l1II1lII1III1lII == 8 && this.ll11ll1ll11IlllI1I1I1l11IIl == 3, "only a 3x8x8x8 cube is supported");
      JsonObject var3 = I1l11IIlIIIll1l1lI1II(var1, "runtime");
      this.I1II1llI11l = SkullItemFilter(var3, "history_ticks");
      this.Il11l111IIIl = SkullItemFilter(var3, "style_refresh_ticks");
      this.lI11Il11I111IlIl1ll1111l1l = I1l1llll1llIlIl1II11II(var3, "variance_temperature");
      this.IlIll1ll1lI1l1111l1 = I1lIIII1III1lIlIl1l(var3, "action_mode");
      this.II1I1II1l11lIlIIllIll1ll = I1lIIII1III1lIlIl1l(var3, "style_scope");
      IllI1l1l1(this.IlIll1ll1lI1l1111l1.equals("sampled") || this.IlIll1ll1lI1l1111l1.equals("means"), "unsupported action mode");
      IllI1l1l1(this.II1I1II1l11lIlIIllIll1ll.equals("target_session"), "unsupported style scope");
      this.IlI1lI1lIIIII1llIl11I1llIl = new boolean[this.IllIlI1llIlI111Ill];
      JsonArray var4 = var3.getAsJsonArray("masked_history_feature_indices");
      if (var4 != null) {
         for (JsonElement var6 : var4) {
            int var7 = var6.getAsInt();
            IllI1l1l1(var7 >= 0 && var7 < this.IllIlI1llIlI111Ill, "masked feature index out of range");
            this.IlI1lI1lIIIII1llIl11I1llIl[var7] = true;
         }
      }

      JsonObject var11 = I1l11IIlIIIll1l1lI1II(var1, "collision_cube");
      IllI1l1l1(SkullItemFilter(var11, "size") == this.l1II1lII1III1lII, "collision cube size mismatch");
      this.I1II11I1lI1III111I = I1l1llll1llIlIl1II11II(var11, "horizontal_radius");
      this.II1Il1I11Ill1IlIllI1l = I1l1llll1llIlIl1II11II(var11, "min_y_offset");
      this.IIlIIlllIIlI = I1l1llll1llIlIl1II11II(var11, "max_y_offset");
      this.lll1l1I111llllIl1 = SkullItemFilter(var11, "occupancy_samples_per_axis");
      this.IllI1l111lI1l11llI1l1 = I1l1llll1llIlIl1II11II(var11, "distance_cap");
      JsonObject var12 = I1l11IIlIIIll1l1lI1II(var1, "standardizer");
      IllI1l1l1(lIIl11l111lIIl1ll(var12, "columns").size() == this.IllIlI1llIlI111Ill, "standardizer column count mismatch");
      this.ll1111Il1II1I1 = IllI1l1l1(var12, "mean", this.IllIlI1llIlI111Ill);
      this.lII1lll1l1l1l111 = IllI1l1l1(var12, "scale", this.IllIlI1llIlI111Ill);

      for (float var10 : this.lII1lll1l1l1l111) {
         IllI1l1l1(Float.isFinite(var10) && var10 > 0.0F, "invalid feature scale");
      }

      JsonObject var14 = I1l11IIlIIIll1l1lI1II(var1, "weights");
      this.IIII1II11lIIIII11IIIlll1Il1I11 = new float[this.llI1II1IIl1ll][][];
      this.I11llllll11I111IlI111Ill11I = new float[this.llI1II1IIl1ll][][];
      this.II1111Il1Il1l1l11I11IIIl11I = new float[this.llI1II1IIl1ll][];
      this.lllIIlIllIl1I11l1IIlI = new float[this.llI1II1IIl1ll][];

      for (int var15 = 0; var15 < this.llI1II1IIl1ll; var15++) {
         int var17 = var15 == 0 ? this.IllIlI1llIlI111Ill : this.IlIlI1111lI1IIl1lIll1l1II1Ill1;
         this.IIII1II11lIIIII11IIIlll1Il1I11[var15] = II1Il11l111II11IIl(var14, "encoder.weight_ih_l" + var15, 3 * this.IlIlI1111lI1IIl1lIll1l1II1Ill1, var17);
         this.I11llllll11I111IlI111Ill11I[var15] = II1Il11l111II11IIl(
            var14, "encoder.weight_hh_l" + var15, 3 * this.IlIlI1111lI1IIl1lIll1l1II1Ill1, this.IlIlI1111lI1IIl1lIll1l1II1Ill1
         );
         this.II1111Il1Il1l1l11I11IIIl11I[var15] = IllI1l1l1(var14, "encoder.bias_ih_l" + var15, 3 * this.IlIlI1111lI1IIl1lIll1l1II1Ill1);
         this.lllIIlIllIl1I11l1IIlI[var15] = IllI1l1l1(var14, "encoder.bias_hh_l" + var15, 3 * this.IlIlI1111lI1IIl1lIll1l1II1Ill1);
      }

      this.Il1l1llll1lI1IlIl = IllI1l1l1(var14, "history_norm.weight", this.IlIlI1111lI1IIl1lIll1l1II1Ill1);
      this.lIII11l111l = IllI1l1l1(var14, "history_norm.bias", this.IlIlI1111lI1IIl1lIll1l1II1Ill1);
      this.lIII11I11111I = II1Il11l111II11IIl(var14, "wall_encoder.0.weight", 16, this.ll11ll1ll11IlllI1I1I1l11IIl, 3, 3, 3);
      this.IlI11lIll1lI11II1IlIl111I1 = IllI1l1l1(var14, "wall_encoder.0.bias", 16);
      this.l1llIIllll = II1Il11l111II11IIl(var14, "wall_encoder.3.weight", 32, 16, 3, 3, 3);
      this.l1IlIlI1ll1IIIIIIl1l1l1l = IllI1l1l1(var14, "wall_encoder.3.bias", 32);
      this.I11lIll11lI = II1Il11l111II11IIl(var14, "wall_encoder.7.weight", this.III11Illl1lIlIl11lI, 256);
      this.l11IIll1llIl1Il11lI1I = IllI1l1l1(var14, "wall_encoder.7.bias", this.III11Illl1lIlIl11lI);
      this.lIIlllIIllIl11l1IIl1l1I1I = IllI1l1l1(var14, "wall_encoder.8.weight", this.III11Illl1lIlIl11lI);
      this.lIIIlIlIIl111ll = IllI1l1l1(var14, "wall_encoder.8.bias", this.III11Illl1lIlIl11lI);
      this.I11llll111I1l1II1Il11I11lI = II1Il11l111II11IIl(var14, "physics_encoder.0.weight", this.Il11ll1I11l1llIII1l1IlIll1, this.l1IlIIIllllII1II1);
      this.lIl1IIIIII1Illl1lIlIIl1l1 = IllI1l1l1(var14, "physics_encoder.0.bias", this.Il11ll1I11l1llIII1l1IlIll1);
      this.IlIIlIlll1l11 = IllI1l1l1(var14, "physics_encoder.1.weight", this.Il11ll1I11l1llIII1l1IlIll1);
      this.I1111l1ll1llI1IllI1IlIlI1lI = IllI1l1l1(var14, "physics_encoder.1.bias", this.Il11ll1I11l1llIII1l1IlIll1);
      int var16 = this.IlIlI1111lI1IIl1lIll1l1II1Ill1 + this.IIll1lIII + this.III11Illl1lIlIl11lI + this.Il11ll1I11l1llIII1l1IlIll1;
      this.III1Illlll1IlI1l11IlIIIl11llI = II1Il11l111II11IIl(var14, "style_fusion.0.weight", this.IlIlI1111lI1IIl1lIll1l1II1Ill1, var16);
      this.IlIIll1II11lIlI1IlI111lI1IIll = IllI1l1l1(var14, "style_fusion.0.bias", this.IlIlI1111lI1IIl1lIll1l1II1Ill1);
      this.l1IIIlIllI11ll = IllI1l1l1(var14, "style_fusion.1.weight", this.IlIlI1111lI1IIl1lIll1l1II1Ill1);
      this.l1III1IIlIl11ll11ll1ll111 = IllI1l1l1(var14, "style_fusion.1.bias", this.IlIlI1111lI1IIl1lIll1l1II1Ill1);
      this.lIl11I1lI1llll111l1l1I11IIIl = II1Il11l111II11IIl(var14, "plan_head.weight", this.lIIl11lIlI * 5, this.IlIlI1111lI1IIl1lIll1l1II1Ill1);
      this.lllI1lIIl11lIIIl1lI1 = IllI1l1l1(var14, "plan_head.bias", this.lIIl11lIlI * 5);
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

   private static float[][][][][] II1Il11l111II11IIl(JsonObject var0, String var1, int var2, int var3, int var4, int var5, int var6) {
      JsonArray var7 = lIIl11l111lIIl1ll(var0, var1);
      IllI1l1l1(var7.size() == var2, var1 + " dim0");
      float[][][][][] var8 = new float[var2][var3][var4][var5][var6];

      for (int var9 = 0; var9 < var2; var9++) {
         JsonArray var10 = var7.get(var9).getAsJsonArray();
         IllI1l1l1(var10.size() == var3, var1 + " dim1");

         for (int var11 = 0; var11 < var3; var11++) {
            JsonArray var12 = var10.get(var11).getAsJsonArray();
            IllI1l1l1(var12.size() == var4, var1 + " dim2");

            for (int var13 = 0; var13 < var4; var13++) {
               JsonArray var14 = var12.get(var13).getAsJsonArray();
               IllI1l1l1(var14.size() == var5, var1 + " dim3");

               for (int var15 = 0; var15 < var5; var15++) {
                  JsonArray var16 = var14.get(var15).getAsJsonArray();
                  IllI1l1l1(var16.size() == var6, var1 + " dim4");

                  for (int var17 = 0; var17 < var6; var17++) {
                     var8[var9][var11][var13][var15][var17] = var16.get(var17).getAsFloat();
                  }
               }
            }
         }
      }

      return var8;
   }

   public int[][] l1I1IlllIlI(float[][] var1, float[] var2, float[][][][] var3, float[] var4) {
      I11IIllll1l1IllII1l.II1Il11l111II11IIl var5 = this.II1Il11l111II11IIl(var1, var2, var3, var4);
      int[][] var6 = new int[this.lIIl11lIlI][2];

      for (int var7 = 0; var7 < this.lIIl11lIlI; var7++) {
         var6[var7][0] = I111IIll11l(var5.l1llIIIIllll11Il1l[var7][0]);
         var6[var7][1] = I111IIll11l(var5.l1llIIIIllll11Il1l[var7][1]);
      }

      return var6;
   }

   public int I111Il1Il1I1Il11111() {
      return this.IllIlI1llIlI111Ill;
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

   public String l1111I1l1l11l1l1l1II111l() {
      return this.IlIll1ll1lI1l1111l1;
   }

   public int IIIl1IIIIIlIl() {
      return this.lll1l1I111llllIl1;
   }

   public float[] Il1lIll11l1Il() {
      return new float[this.IIll1lIII];
   }

   public int IIIll1l1Illl11111Il1lI1lIII() {
      return this.l1IlIIIllllII1II1;
   }

   private static float[] IllI1l1l1(float[][] var0, float[] var1, float... var2) {
      return null;
   }

   private float[] II1Il11l111II11IIl(float[] var1, float[] var2, int var3) {
      float[] var4 = II1Il11l111II11IIl(this.IIII1II11lIIIII11IIIlll1Il1I11[var3], this.II1111Il1Il1l1l11I11IIIl11I[var3], var1);
      float[] var5 = II1Il11l111II11IIl(this.I11llllll11I111IlI111Ill11I[var3], this.lllIIlIllIl1I11l1IIlI[var3], var2);
      float[] var6 = new float[this.IlIlI1111lI1IIl1lIll1l1II1Ill1];

      for (int var7 = 0; var7 < this.IlIlI1111lI1IIl1lIll1l1II1Ill1; var7++) {
         float var8 = CaptchaLogger(var4[var7] + var5[var7]);
         float var9 = CaptchaLogger(var4[this.IlIlI1111lI1IIl1lIll1l1II1Ill1 + var7] + var5[this.IlIlI1111lI1IIl1lIll1l1II1Ill1 + var7]);
         float var10 = (float)Math.tanh(var4[2 * this.IlIlI1111lI1IIl1lIll1l1II1Ill1 + var7] + var8 * var5[2 * this.IlIlI1111lI1IIl1lIll1l1II1Ill1 + var7]);
         var6[var7] = (1.0F - var9) * var10 + var9 * var2[var7];
      }

      return var6;
   }

   public int ll11lllIIl11II11() {
      return this.lIIl11lIlI;
   }

   private static float CaptchaLogger(float var0) {
      return (float)(1.0 / (1.0 + Math.exp(-var0)));
   }

   private static void II1Il11l111II11IIl(float[][][][] var0, int var1, int var2) {
      IllI1l1l1(var0 != null && var0.length == var1, "wall channel mismatch");

      for (float[][][] var6 : var0) {
         IllI1l1l1(var6.length == var2, "wall depth mismatch");

         for (float[][] var10 : var6) {
            IllI1l1l1(var10.length == var2, "wall height mismatch");

            for (float[] var14 : var10) {
               IllI1l1l1(var14.length == var2, "wall width mismatch");
            }
         }
      }
   }

   public float[] II1Il11l111II11IIl(Random var1) {
      float[] var2 = new float[this.IIll1lIII];

      for (int var3 = 0; var3 < var2.length; var3++) {
         var2[var3] = (float)var1.nextGaussian();
      }

      return var2;
   }

   public float IIllIIll11II1llI1II1l1lIlI1() {
      return this.IIlIIlllIIlI;
   }

   public float II1I1IlI1I1I1() {
      return this.IllI1l111lI1l11llI1l1;
   }

   private static float[][][][] II1Il11l111II11IIl(float[][][][] var0, float[][][][][] var1, float[] var2) {
      int var3 = var1.length;
      int var4 = var0.length;
      int var5 = var0[0].length;
      int var6 = var0[0][0].length;
      int var7 = var0[0][0][0].length;
      float[][][][] var8 = new float[var3][var5][var6][var7];

      for (int var9 = 0; var9 < var3; var9++) {
         for (int var10 = 0; var10 < var5; var10++) {
            for (int var11 = 0; var11 < var6; var11++) {
               for (int var12 = 0; var12 < var7; var12++) {
                  float var13 = var2[var9];

                  for (int var14 = 0; var14 < var4; var14++) {
                     for (int var15 = 0; var15 < 3; var15++) {
                        for (int var16 = 0; var16 < 3; var16++) {
                           for (int var17 = 0; var17 < 3; var17++) {
                              int var18 = var10 + var15 - 1;
                              int var19 = var11 + var16 - 1;
                              int var20 = var12 + var17 - 1;
                              if (var18 >= 0 && var18 < var5 && var19 >= 0 && var19 < var6 && var20 >= 0 && var20 < var7) {
                                 var13 += var1[var9][var14][var15][var16][var17] * var0[var14][var18][var19][var20];
                              }
                           }
                        }
                     }
                  }

                  var8[var9][var10][var11][var12] = var13;
               }
            }
         }
      }

      return var8;
   }

   public static I11IIllll1l1IllII1l FriendPreferences(Path var0) throws IOException {
      if (__avt == 23070) {
         try (BufferedReader var1 = Files.newBufferedReader(var0, StandardCharsets.UTF_8)) {
            return IllI1l1l1(var1);
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private static float l1l1I1I1II1Il1l1lI(float var0) {
      return 0.5F * var0 * (1.0F + Il1lI1l1I1II1I1IIIllI(var0 * 0.70710677F));
   }

   private static float[][][][] l1I1IlllIlI(float[][][][] var0) {
      int var1 = var0.length;
      int var2 = var0[0].length / 2;
      int var3 = var0[0][0].length / 2;
      int var4 = var0[0][0][0].length / 2;
      float[][][][] var5 = new float[var1][var2][var3][var4];

      for (int var6 = 0; var6 < var1; var6++) {
         for (int var7 = 0; var7 < var2; var7++) {
            for (int var8 = 0; var8 < var3; var8++) {
               for (int var9 = 0; var9 < var4; var9++) {
                  float var10 = -Float.MAX_VALUE;

                  for (int var11 = 0; var11 < 2; var11++) {
                     for (int var12 = 0; var12 < 2; var12++) {
                        for (int var13 = 0; var13 < 2; var13++) {
                           var10 = Math.max(var10, var0[var6][2 * var7 + var11][2 * var8 + var12][2 * var9 + var13]);
                        }
                     }
                  }

                  var5[var6][var7][var8][var9] = var10;
               }
            }
         }
      }

      return var5;
   }

   private static float[] IIIlll111l111(float[] var0) {
      float[] var1 = new float[var0.length];

      for (int var2 = 0; var2 < var0.length; var2++) {
         var1[var2] = l1l1I1I1II1Il1l1lI(var0[var2]);
      }

      return var1;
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

   private static void IllI1l1l1(boolean var0, String var1) {
      if (!var0) {
         throw new IllegalArgumentException(var1);
      }
   }

   public static I11IIllll1l1IllII1l lIlI11l1II1I1I11llIlIl111l1I() {
      for (Path var1 : List.of(
         Path.of("models", "neuraim_aim_world_v1.json"),
         Path.of("run", "models", "neuraim_aim_world_v1.json"),
         Path.of("neuraim_aim_world_v1.json"),
         Path.of("..", "models", "neuraim_aim_world_v1.json")
      )) {
         if (Files.isRegularFile(var1)) {
            try {
               I11IIllll1l1IllII1l var2 = FriendPreferences(var1);
               System.out.println("[Neuraim] Loaded " + var1.toAbsolutePath());
               return var2;
            } catch (IOException var4) {
               System.err.println("[Neuraim] Failed to load " + var1 + ": " + var4.getMessage());
            }
         }
      }

      InputStream var5 = l1l11lll1IIIlll11I1IIlI.lIIIIIll1IIlIllIIl11IlllI1ll("neuraim_aim_world_v1.json");
      if (var5 != null) {
         try {
            return I1I1lI111lII1(var5);
         } catch (IOException var3) {
            System.err.println("[Neuraim] Bundled model is invalid: " + var3.getMessage());
         }
      }

      System.err.println("[Neuraim] neuraim_aim_world_v1.json not found; TestRotationModeV3 disabled");
      return null;
   }

   public float lI1l1I1l1l1Il() {
      return this.I1II11I1lI1III111I;
   }

   private static I11IIllll1l1IllII1l IllI1l1l1(Reader var0) throws IOException {
      try {
         JsonObject var1 = (JsonObject)new Gson().fromJson(var0, JsonObject.class);
         IllI1l1l1(var1 != null, "empty model JSON");
         return new I11IIllll1l1IllII1l(var1);
      } catch (RuntimeException var2) {
         throw new IOException("invalid Neuraim model JSON: " + var2.getMessage(), var2);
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

   private static float[] IllI1l1l1(float[][][][] var0) {
      float[] var1 = new float[var0.length * var0[0].length * var0[0][0].length * var0[0][0][0].length];
      int var2 = 0;

      for (float[][][] var6 : var0) {
         for (float[][] var10 : var6) {
            for (float[] var14 : var10) {
               for (float var18 : var14) {
                  var1[var2++] = var18;
               }
            }
         }
      }

      return var1;
   }

   private static JsonObject I1l11IIlIIIll1l1lI1II(JsonObject var0, String var1) {
      JsonElement var2 = var0.get(var1);
      IllI1l1l1(var2 != null && var2.isJsonObject(), "missing object " + var1);
      return var2.getAsJsonObject();
   }

   public int Il1lIIl11111IlI1IlII1() {
      return this.l1II1lII1III1lII;
   }

   public static I11IIllll1l1IllII1l I1I1lI111lII1(InputStream var0) throws IOException {
      if (__avt == 23070) {
         try (InputStreamReader var1 = new InputStreamReader(var0, StandardCharsets.UTF_8)) {
            return IllI1l1l1(var1);
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private static String I1lIIII1III1lIlIl1l(JsonObject var0, String var1) {
      JsonElement var2 = var0.get(var1);
      IllI1l1l1(var2 != null && var2.isJsonPrimitive(), "missing string " + var1);
      return var2.getAsString();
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

   public int[][] II1Il11l111II11IIl(float[][] var1, float[] var2, float[][][][] var3, float[] var4, Random var5) {
      IllI1l1l1(var5 != null, "random must not be null");
      I11IIllll1l1IllII1l.II1Il11l111II11IIl var6 = this.II1Il11l111II11IIl(var1, var2, var3, var4);
      int[][] var7 = new int[this.lIIl11lIlI][2];
      double var8 = Math.sqrt(this.lI11Il11I111IlIl1ll1111l1l);

      for (int var10 = 0; var10 < this.lIIl11lIlI; var10++) {
         double var11 = var5.nextGaussian();
         double var13 = var5.nextGaussian();
         double var15 = var6.I1Il1lIll1lI1[var10];
         double var17 = var15 * var11 + Math.sqrt(Math.max(1.0E-6, 1.0 - var15 * var15)) * var13;
         var7[var10][0] = I111IIll11l(var6.l1llIIIIllll11Il1l[var10][0] + Math.exp(var6.lll1Il1l11ll1l1II111IIlI11[var10][0]) * var8 * var11);
         var7[var10][1] = I111IIll11l(var6.l1llIIIIllll11Il1l[var10][1] + Math.exp(var6.lll1Il1l11ll1l1II111IIlI11[var10][1]) * var8 * var17);
      }

      return var7;
   }

   public float l11lIllllIIll111III11IIl() {
      return this.II1Il1I11Ill1IlIllI1l;
   }

   private static float clamp(float var0, float var1, float var2) {
      return Math.max(var1, Math.min(var2, var0));
   }

   private float[] l1lll11l1l(float[][] var1) {
      float[][] var2 = new float[this.llI1II1IIl1ll][this.IlIlI1111lI1IIl1lIll1l1II1Ill1];

      for (float[] var6 : var1) {
         float[] var7 = var6;

         for (int var8 = 0; var8 < this.llI1II1IIl1ll; var8++) {
            var2[var8] = this.II1Il11l111II11IIl(var7, var2[var8], var8);
            var7 = var2[var8];
         }
      }

      return l1I1IlllIlI(var2[this.llI1II1IIl1ll - 1], this.Il1l1llll1lI1IlIl, this.lIII11l111l);
   }

   private static float I1l1llll1llIlIl1II11II(JsonObject var0, String var1) {
      JsonElement var2 = var0.get(var1);
      IllI1l1l1(var2 != null && var2.isJsonPrimitive(), "missing number " + var1);
      float var3 = var2.getAsFloat();
      IllI1l1l1(Float.isFinite(var3), "non-finite " + var1);
      return var3;
   }

   private float[] II1Il11l111II11IIl(float[][][][] var1) {
      float[][][][] var2 = l1I1IlllIlI(l1lll11l1l(II1Il11l111II11IIl(var1, this.lIII11I11111I, this.IlI11lIll1lI11II1IlIl111I1)));
      float[] var3 = IllI1l1l1(l1I1IlllIlI(l1lll11l1l(II1Il11l111II11IIl(var2, this.l1llIIllll, this.l1IlIlI1ll1IIIIIIl1l1l1l))));
      IllI1l1l1(var3.length == 256, "wall flatten mismatch");
      return IIIlll111l111(
         l1I1IlllIlI(II1Il11l111II11IIl(this.I11lIll11lI, this.l11IIll1llIl1Il11lI1I, var3), this.lIIlllIIllIl11l1IIl1l1I1I, this.lIIIlIlIIl111ll)
      );
   }

   public I11IIllll1l1IllII1l.II1Il11l111II11IIl II1Il11l111II11IIl(float[][] var1, float[] var2, float[][][][] var3, float[] var4) {
      IllI1l1l1(var1 != null && var1.length == this.I1II1llI11l, "history tick count mismatch");
      IllI1l1l1(var2 != null && var2.length == this.IIll1lIII, "style width mismatch");
      IllI1l1l1(var4 != null && var4.length == this.l1IlIIIllllII1II1, "physics width mismatch");
      II1Il11l111II11IIl(var3, this.ll11ll1ll11IlllI1I1I1l11IIl, this.l1II1lII1III1lII);
      float[][] var5 = new float[this.I1II1llI11l][this.IllIlI1llIlI111Ill];

      for (int var6 = 0; var6 < this.I1II1llI11l; var6++) {
         IllI1l1l1(var1[var6] != null && var1[var6].length == this.IllIlI1llIlI111Ill, "history feature width mismatch");

         for (int var7 = 0; var7 < this.IllIlI1llIlI111Ill; var7++) {
            var5[var6][var7] = this.IlI1lI1lIIIII1llIl11I1llIl[var7] ? 0.0F : (var1[var6][var7] - this.ll1111Il1II1I1[var7]) / this.lII1lll1l1l1l111[var7];
            IllI1l1l1(Float.isFinite(var5[var6][var7]), "non-finite history feature");
         }
      }

      float[] var17 = this.l1lll11l1l(var5);
      float[] var18 = this.II1Il11l111II11IIl(var3);
      float[] var8 = IIIlll111l111(
         l1I1IlllIlI(
            II1Il11l111II11IIl(this.I11llll111I1l1II1Il11I11lI, this.lIl1IIIIII1Illl1lIlIIl1l1, var4), this.IlIIlIlll1l11, this.I1111l1ll1llI1IllI1IlIlI1lI
         )
      );
      float[] var9 = IIIlll111l111(
         l1I1IlllIlI(
            II1Il11l111II11IIl(this.III1Illlll1IlI1l11IlIIIl11llI, this.IlIIll1II11lIlI1IlI111lI1IIll, lIIl11l111lIIl1ll(var17, var2, var18, var8)),
            this.l1IIIlIllI11ll,
            this.l1III1IIlIl11ll11ll1ll111
         )
      );
      float[] var10 = II1Il11l111II11IIl(this.lIl11I1lI1llll111l1l1I11IIIl, this.lllI1lIIl11lIIIl1lI1, var9);
      float[][] var11 = new float[this.lIIl11lIlI][2];
      float[][] var12 = new float[this.lIIl11lIlI][2];
      float[] var13 = new float[this.lIIl11lIlI];
      float var14 = (float)Math.log(this.l11lllIlII1Il1lIll1l1l1Il1lI1);

      for (int var15 = 0; var15 < this.lIIl11lIlI; var15++) {
         int var16 = var15 * 5;
         var11[var15][0] = var10[var16] * this.l11lllIlII1Il1lIll1l1l1Il1lI1;
         var11[var15][1] = var10[var16 + 1] * this.l11lllIlII1Il1lIll1l1l1Il1lI1;
         var12[var15][0] = clamp(var10[var16 + 2], this.ll1IlI1I1Ill11l11, this.III1lI1lIllIIIl1I1111l1II) + var14;
         var12[var15][1] = clamp(var10[var16 + 3], this.ll1IlI1I1Ill11l11, this.III1lI1lIllIIIl1I1111l1II) + var14;
         var13[var15] = (float)Math.tanh(var10[var16 + 4]) * this.IlI1lI111llIl1lIIIl;
      }

      return new I11IIllll1l1IllII1l.II1Il11l111II11IIl(var17, var18, var8, var9, var11, var12, var13);
   }

   private static JsonArray lIIl11l111lIIl1ll(JsonObject var0, String var1) {
      JsonElement var2 = var0.get(var1);
      IllI1l1l1(var2 != null && var2.isJsonArray(), "missing array " + var1);
      return var2.getAsJsonArray();
   }

   private static int SkullItemFilter(JsonObject var0, String var1) {
      return Math.round(I1l1llll1llIlIl1II11II(var0, var1));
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
      float var14 = (float)(1.0 / Math.sqrt(var11 + 1.0E-5F));
      float[] var16 = new float[var0.length];

      for (int var18 = 0; var18 < var0.length; var18++) {
         var16[var18] = (var0[var18] - var3) * var14 * var1[var18] + var2[var18];
      }

      return var16;
   }

   private static float[][][][] l1lll11l1l(float[][][][] var0) {
      for (int var1 = 0; var1 < var0.length; var1++) {
         for (int var2 = 0; var2 < var0[var1].length; var2++) {
            for (int var3 = 0; var3 < var0[var1][var2].length; var3++) {
               for (int var4 = 0; var4 < var0[var1][var2][var3].length; var4++) {
                  var0[var1][var2][var3][var4] = l1l1I1I1II1Il1l1lI(var0[var1][var2][var3][var4]);
               }
            }
         }
      }

      return var0;
   }

   public static final class II1Il11l111II11IIl {
      private final float[] lIIIl1lIIl1ll1l1IlIII1ll;
      private final float[] I1IIIIIIlIl11ll111lIl1ll1l;
      private final float[] l11lIl1l1lII111lIlll1I11lllI1;
      private final float[] l1I1lIIlIl1lI;
      private final float[][] l1llIIIIllll11Il1l;
      private final float[][] lll1Il1l11ll1l1II111IIlI11;
      private final float[] I1Il1lIll1lI1;
      private static final int __avt = 23070;

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.lIIIl1lIIl1ll1l1IlIII1ll, this.I1IIIIIIlIl11ll111lIl1ll1l, this.l11lIl1l1lII111lIlll1I11lllI1, this.l1I1lIIlIl1lI, this.l1llIIIIllll11Il1l, this.lll1Il1l11ll1l1II111IIlI11, this.I1Il1lIll1lI1);
      }

      public float[] l11II1l111lII1lI1I11l1III() {
         return this.I1IIIIIIlIl11ll111lIl1ll1l;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public float[] l1ll1llI1ll1Il11l111ll111l1111() {
         return this.I1Il1lIll1lI1;
      }

      public float[] IllIl1IIllIIIIl1I1I1l1I111() {
         return this.l1I1lIIlIl1lI;
      }

      public II1Il11l111II11IIl(float[] var1, float[] var2, float[] var3, float[] var4, float[][] var5, float[][] var6, float[] var7) {
         this.lIIIl1lIIl1ll1l1IlIII1ll = var1;
         this.I1IIIIIIlIl11ll111lIl1ll1l = var2;
         this.l11lIl1l1lII111lIlll1I11lllI1 = var3;
         this.l1I1lIIlIl1lI = var4;
         this.l1llIIIIllll11Il1l = var5;
         this.lll1Il1l11ll1l1II111IIlI11 = var6;
         this.I1Il1lIll1lI1 = var7;
      }

      @Override
      public final String toString() {
         return "II1Il11l111II11IIl[" + "historyEmbedding=" + this.lIIIl1lIIl1ll1l1IlIII1ll + ", " + "wallEmbedding=" + this.I1IIIIIIlIl11ll111lIl1ll1l + ", " + "physicsEmbedding=" + this.l11lIl1l1lII111lIlll1I11lllI1 + ", " + "fused=" + this.l1I1lIIlIl1lI + ", " + "means=" + this.l1llIIIIllll11Il1l + ", " + "logScales=" + this.lll1Il1l11ll1l1II111IIlI11 + ", " + "correlations=" + this.I1Il1lIll1lI1 + "]";
      }

      public float[][] I1I1l1111IIIIlIII() {
         return this.lll1Il1l11ll1l1II111IIlI11;
      }

      public float[] l1111IIIllI1l1() {
         return this.l11lIl1l1lII111lIlll1I11lllI1;
      }

      public float[] IIllllIIlll() {
         return this.lIIIl1lIIl1ll1l1IlIII1ll;
      }

      public float[][] IlIlIII1IIl111l() {
         return this.l1llIIIIllll11Il1l;
      }
   }
}
