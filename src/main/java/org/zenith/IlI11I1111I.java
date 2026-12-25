package org.zenith;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.InputStream;
import java.lang.runtime.ObjectMethods;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public final class IlI11I1111I {
   private static final String[] I1llllII1I = new String[]{
      "target_center_delta_yaw_count_units",
      "target_center_delta_pitch_count_units",
      "target_box_min_delta_yaw_count_units",
      "target_box_max_delta_yaw_count_units",
      "target_box_min_delta_pitch_count_units",
      "target_box_max_delta_pitch_count_units",
      "target_box_width_yaw_count_units",
      "target_box_height_pitch_count_units",
      "target_center_distance",
      "sim_2t_target_center_delta_yaw_count_units",
      "sim_2t_target_center_delta_pitch_count_units",
      "target_motion_x",
      "target_motion_y",
      "target_motion_z",
      "player_motion_x",
      "player_motion_y",
      "player_motion_z"
   };
   private static final String lIIlIlIII1ll11 = "/assets/zenith/aimpipe/burst_sum_model.json";
   private static final Path[] l1111l1l1l111 = new Path[]{Path.of("burst_sum_model_6t.json"), Path.of("burst_sum_model.json")};
   private static final Path[] I1II1II1III11Il1 = new Path[]{
      Path.of("..", "scripts", "out", "burst_sum_model_6t.json"),
      Path.of("scripts", "out", "burst_sum_model_6t.json"),
      Path.of("..", "scripts", "test", "aimpipe", "out", "burst_sum_model.json"),
      Path.of("scripts", "test", "aimpipe", "out", "burst_sum_model.json")
   };
   private final IlI11I1111I.II1Il11l111II11IIl[] llII1ll1l1l1Ill1lIllIlI;
   private final float[] I111IIlIl1I1l1;
   private final float[] I1II1lI1I1IlI;
   private final float lII1111IlI1l1I1lI11ll;
   private final float[][] I11I1lI11l1lIll1I1llI1I11Ill;
   private final float[] IlI11I1ll1lII1I;
   private final float[][] IIIlIllI1IIIl1lIl1;
   private final float[] lIll11l1lII1IIl;
   private final float[][] lIlII1l1;
   private final float[] lIl11lII1IlI1I;
   private static final int __avt = __aetherealVaultGate();

   private IlI11I1111I(
      IlI11I1111I.II1Il11l111II11IIl[] var1,
      float[] var2,
      float[] var3,
      float var4,
      float[][] var5,
      float[] var6,
      float[][] var7,
      float[] var8,
      float[][] var9,
      float[] var10
   ) {
      this.llII1ll1l1l1Ill1lIllIlI = var1;
      this.I111IIlIl1I1l1 = var2;
      this.I1II1lI1I1IlI = var3;
      this.lII1111IlI1l1I1lI11ll = var4;
      this.I11I1lI11l1lIll1I1llI1I11Ill = var5;
      this.IlI11I1ll1lII1I = var6;
      this.IIIlIllI1IIIl1lIl1 = var7;
      this.lIll11l1lII1IIl = var8;
      this.lIlII1l1 = var9;
      this.lIl11lII1IlI1I = var10;
   }

   private static IlI11I1111I lIlll1llIl() {
      try (InputStream var0 = IlI11I1111I.class.getResourceAsStream("/assets/zenith/aimpipe/burst_sum_model.json")) {
         return var0 == null
            ? null
            : lIIll1llIll11I11Il(new String(var0.readAllBytes(), StandardCharsets.UTF_8), "/assets/zenith/aimpipe/burst_sum_model.json");
      } catch (Throwable var5) {
         System.err.println("[BurstSumModel] failed to load /assets/zenith/aimpipe/burst_sum_model.json: " + var5);
         return null;
      }
   }

   private static float II1Il11l111II11IIl(float var0, IlI11I1111I.II1Il11l111II11IIl var1) {
      return switch (var1.Il1llI1l11lIIIII1l1II()) {
         case "density" -> (float)(Math.signum(var0) * Math.log1p(Math.abs(var0) / var1.I1ll1Ill1l1I1()));
         case "log" -> (float)Math.log1p(Math.max(var0, 0.0F));
         case "lin", "linear" -> var0;
         default -> throw new IllegalStateException("unknown burst-sum feature transform " + var1.Il1llI1l11lIIIII1l1II());
      };
   }

   private static float[][] MojangApi(JsonArray var0) {
      float[][] var1 = new float[var0.size()][];

      for (int var2 = 0; var2 < var1.length; var2++) {
         var1[var2] = I1lIIII1III1lIlIl1l(var0.get(var2).getAsJsonArray());
      }

      return var1;
   }

   private static IlI11I1111I lIIll1llIll11I11Il(String var0, String var1) {
      JsonObject var2 = JsonParser.parseString(var0).getAsJsonObject();
      if (var2.get("format_version").getAsInt() != 1) {
         throw new IllegalStateException("unsupported burst-sum model format");
      }

      JsonArray var3 = var2.getAsJsonArray("feature_spec");
      if (var3.size() != I1llllII1I.length) {
         throw new IllegalStateException("burst-sum feature count mismatch");
      }

      IlI11I1111I.II1Il11l111II11IIl[] var4 = new IlI11I1111I.II1Il11l111II11IIl[var3.size()];

      for (int var5 = 0; var5 < var4.length; var5++) {
         JsonObject var6 = var3.get(var5).getAsJsonObject();
         if (!I1llllII1I[var5].equals(var6.get("name").getAsString())) {
            throw new IllegalStateException("burst-sum feature order mismatch at " + var5);
         }

         var4[var5] = new IlI11I1111I.II1Il11l111II11IIl(
            var6.get("transform").getAsString(), var6.get("scale").getAsFloat(), var6.get("mean").getAsFloat(), var6.get("std").getAsFloat()
         );
         if (!Float.isFinite(var4[var5].lI1IllIIII11Il11I11l11I1I1II1()) || var4[var5].lI1IllIIII11Il11I11l11I1I1II1() <= 0.0F) {
            throw new IllegalStateException("invalid burst-sum feature normalization");
         }
      }

      JsonObject var20 = var2.has("output_transform") ? var2.getAsJsonObject("output_transform") : var2.getAsJsonObject("output");
      if (var20.has("type") && !"signed_mu".equals(var20.get("type").getAsString())) {
         throw new IllegalStateException("unsupported burst-sum output transform");
      }

      float var21 = var20.get("scale").getAsFloat();
      float[] var7 = I1lIIII1III1lIlIl1l(var20.getAsJsonArray("mean"));
      float[] var8 = I1lIIII1III1lIlIl1l(var20.getAsJsonArray("std"));
      float[][] var9;
      float[] var10;
      float[][] var11;
      float[] var12;
      float[][] var13;
      float[] var14;
      if (var2.has("network")) {
         JsonObject var15 = var2.getAsJsonObject("network");
         if (!"tanh".equals(var15.get("activation").getAsString())) {
            throw new IllegalStateException("unsupported burst-sum activation");
         }

         JsonArray var16 = var15.getAsJsonArray("layers");
         if (var16.size() != 3) {
            throw new IllegalStateException("burst-sum network must contain three layers");
         }

         JsonObject var17 = var16.get(0).getAsJsonObject();
         JsonObject var18 = var16.get(1).getAsJsonObject();
         JsonObject var19 = var16.get(2).getAsJsonObject();
         var9 = MojangApi(var17.getAsJsonArray("weight"));
         var10 = I1lIIII1III1lIlIl1l(var17.getAsJsonArray("bias"));
         var11 = MojangApi(var18.getAsJsonArray("weight"));
         var12 = I1lIIII1III1lIlIl1l(var18.getAsJsonArray("bias"));
         var13 = MojangApi(var19.getAsJsonArray("weight"));
         var14 = I1lIIII1III1lIlIl1l(var19.getAsJsonArray("bias"));
      } else {
         JsonObject var22 = var2.getAsJsonObject("weights");
         var9 = MojangApi(var22.getAsJsonArray("layer_0_weight"));
         var10 = I1lIIII1III1lIlIl1l(var22.getAsJsonArray("layer_0_bias"));
         var11 = MojangApi(var22.getAsJsonArray("layer_1_weight"));
         var12 = I1lIIII1III1lIlIl1l(var22.getAsJsonArray("layer_1_bias"));
         var13 = MojangApi(var22.getAsJsonArray("layer_2_weight"));
         var14 = I1lIIII1III1lIlIl1l(var22.getAsJsonArray("layer_2_bias"));
      }

      II1Il11l111II11IIl(var9, var10, var4.length, "layer 0");
      II1Il11l111II11IIl(var11, var12, var10.length, "layer 1");
      II1Il11l111II11IIl(var13, var14, var12.length, "layer 2");
      if (var14.length == 2 && var7.length == 2 && var8.length == 2 && Float.isFinite(var21) && !(var21 <= 0.0F)) {
         IlI11I1111I var23 = new IlI11I1111I(var4, var7, var8, var21, var9, var10, var11, var12, var13, var14);
         System.out.println("[BurstSumModel] loaded " + var1 + " (features=" + var4.length + ", hidden=" + var10.length + ")");
         return var23;
      } else {
         throw new IllegalStateException("invalid burst-sum output shape");
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private static IlI11I1111I IlIlII1l1lI1I1l1III1llllI1111(Path var0) {
      try {
         return !Files.isRegularFile(var0) ? null : lIIll1llIll11I11Il(Files.readString(var0, StandardCharsets.UTF_8), var0.toAbsolutePath().toString());
      } catch (Throwable var2) {
         System.err.println("[BurstSumModel] failed to load " + var0 + ": " + var2);
         return null;
      }
   }

   static IlI11I1111I lIlll1llIl(Path var0) {
      return null;
   }

   private static void II1Il11l111II11IIl(float[][] var0, float[] var1, int var2, String var3) {
      if (var0.length != var1.length) {
         throw new IllegalStateException(var3 + " output size mismatch");
      }

      for (float[] var7 : var0) {
         if (var7.length != var2) {
            throw new IllegalStateException(var3 + " input size mismatch");
         }
      }
   }

   private static float[] II1Il11l111II11IIl(float[] var0, float[][] var1, float[] var2, boolean var3) {
      float[] var4 = new float[var2.length];

      for (int var5 = 0; var5 < var4.length; var5++) {
         double var6 = var2[var5];

         for (int var8 = 0; var8 < var0.length; var8++) {
            var6 += var1[var5][var8] * var0[var8];
         }

         var4[var5] = var3 ? (float)Math.tanh(var6) : (float)var6;
      }

      return var4;
   }

   private static float[] I1lIIII1III1lIlIl1l(JsonArray var0) {
      float[] var1 = new float[var0.size()];

      for (int var2 = 0; var2 < var1.length; var2++) {
         var1[var2] = var0.get(var2).getAsFloat();
      }

      return var1;
   }

   public int[] l1lll11l1l(float[] var1) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      float[] var2 = this.lIIl11l111lIIl1ll(var1);
      if (var2 == null) {
         return null;
      }

      float[] var3 = II1Il11l111II11IIl(var2, this.I11I1lI11l1lIll1I1llI1I11Ill, this.IlI11I1ll1lII1I, true);
      float[] var4 = II1Il11l111II11IIl(var3, this.IIIlIllI1IIIl1lIl1, this.lIll11l1lII1IIl, true);
      float[] var5 = II1Il11l111II11IIl(var4, this.lIlII1l1, this.lIl11lII1IlI1I, false);
      int[] var6 = new int[2];

      for (int var7 = 0; var7 < var6.length; var7++) {
         double var8 = var5[var7] * this.I1II1lI1I1IlI[var7] + this.I111IIlIl1I1l1[var7];
         var8 = Math.signum(var8) * Math.expm1(Math.abs(var8)) * this.lII1111IlI1l1I1lI11ll;
         if (!Double.isFinite(var8) || var8 < -2.1474836E9F || var8 > 2.147483647E9) {
            return null;
         }

         var6[var7] = (int)Math.round(var8);
      }

      return var6;
   }

   public static IlI11I1111I IIl11II1lII1ll11lIIl1() {
      for (Path var4 : l1111l1l1l111) {
         IlI11I1111I var0 = IlIlII1l1lI1I1l1III1llllI1111(var4);
         if (var0 != null) {
            return var0;
         }
      }

      for (Path var9 : I1II1II1III11Il1) {
         IlI11I1111I var5 = IlIlII1l1lI1I1l1III1llllI1111(var9);
         if (var5 != null) {
            return var5;
         }
      }

      return lIlll1llIl();
   }

   private float[] lIIl11l111lIIl1ll(float[] var1) {
      if (__avt == 23070) {
         if (var1 != null && var1.length == this.llII1ll1l1l1Ill1lIllIlI.length) {
            float[] var2 = new float[this.llII1ll1l1l1Ill1lIllIlI.length];

            for (int var3 = 0; var3 < var2.length; var3++) {
               float var4 = II1Il11l111II11IIl(var1[var3], this.llII1ll1l1l1Ill1lIllIlI[var3]);
               var4 = (var4 - this.llII1ll1l1l1Ill1lIllIlI[var3].IIlIl1llll11IIll()) / this.llII1ll1l1l1Ill1lIllIlI[var3].lI1IllIIII11Il11I11l11I1I1II1();
               if (!Float.isFinite(var4)) {
                  return null;
               }

               var2[var3] = var4;
            }

            return var2;
         } else {
            return null;
         }
      } else {
         throw new IllegalStateException();
      }
   }

   public static final class II1Il11l111II11IIl {
      private final String l1lll1I1l1l1llIIIIIlIIIlI1;
      private final float lI1ll1II1lIIl;
      private final float I1II1IllI1;
      private final float llI111Illl1III1l1l1l1II;
      private static final int __avt = 23070;

      public float IIlIl1llll11IIll() {
         return this.I1II1IllI1;
      }

      @Override
      public final String toString() {
         return "II1Il11l111II11IIl[" + "transform=" + this.l1lll1I1l1l1llIIIIIlIIIlI1 + ", " + "scale=" + this.lI1ll1II1lIIl + ", " + "mean=" + this.I1II1IllI1 + ", " + "std=" + this.llI111Illl1III1l1l1l1II + "]";
      }

      private II1Il11l111II11IIl(String var1, float var2, float var3, float var4) {
         this.l1lll1I1l1l1llIIIIIlIIIlI1 = var1;
         this.lI1ll1II1lIIl = var2;
         this.I1II1IllI1 = var3;
         this.llI111Illl1III1l1l1l1II = var4;
      }

      public float lI1IllIIII11Il11I11l11I1I1II1() {
         return this.llI111Illl1III1l1l1l1II;
      }

      public float I1ll1Ill1l1I1() {
         return this.lI1ll1II1lIIl;
      }

      public String Il1llI1l11lIIIII1l1II() {
         return this.l1lll1I1l1l1llIIIIIlIIIlI1;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.l1lll1I1l1l1llIIIIIlIIIlI1, this.lI1ll1II1lIIl, this.I1II1IllI1, this.llI111Illl1III1l1l1l1II);
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }
}
