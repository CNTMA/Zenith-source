package org.zenith;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;

public class llIl1I1l1Il1IlIlI {
   private static final String[] lII1I1111l1Il1l = new String[]{
      "rotation_model_v22_2_joint_codebook.json", "rotation_model_v22_1_joint_codebook.json", "rotation_model_v22_joint_codebook.json"
   };
   private static final int lIllI1III11IIIl = 22;
   private static final String llIII1l1111llI1llI1llIlllI1 = "joint_nonuniform_codebook_residual_rotation_policy_v22";
   private static final String l1IllIIlIllII1l1l1 = "joint_nonuniform_codebook_residual_rotation_policy_v22_1";
   private static final String I1l1I1lIIl1I111l111l = "joint_nonuniform_codebook_class_conditioned_residual_rotation_policy_v22_2";
   private static final String l1lI11I111IlllI1lII1Ill = "joint_codebook_plus_residual_count_policy";
   private static final String I1lI11llIll1l1llIlIll1l11 = "joint_codebook_plus_class_conditioned_residual_count_policy";
   private static final float lIIlI11I1111II1l1llI = 0.5F;
   private boolean loaded = false;
   private llIl1I1l1Il1IlIlI.lIIl11l111lIIl1ll l1lII1I1IIIIIlllIll1lI;
   private int llI1lIII1lIIIl1 = 24;
   private final Deque<float[]> llIlI11I1I1lIl1IlIII1lII = new ArrayDeque<>();
   private static final int __avt = __aetherealVaultGate();

   private float tanh(float var1) {
      return (float)Math.tanh(var1);
   }

   private void l11II1IIl1IIlIll1IIl(float[] var1) {
      if (var1 != null
         && var1.length >= 2
         && this.l1lII1I1IIIIIlllIll1lI.l1I11I1Il1l1IlIll11 != null
         && this.l1lII1I1IIIIIlllIll1lI.l1I11I1Il1l1IlIll11.enabled) {
         var1[0] = this.clamp(
            var1[0], -this.l1lII1I1IIIIIlllIll1lI.l1I11I1Il1l1IlIll11.lIllI1IIIllIl1[0], this.l1lII1I1IIIIIlllIll1lI.l1I11I1Il1l1IlIll11.lIllI1IIIllIl1[0]
         );
         var1[1] = this.clamp(
            var1[1], -this.l1lII1I1IIIIIlllIll1lI.l1I11I1Il1l1IlIll11.lIllI1IIIllIl1[1], this.l1lII1I1IIIIIlllIll1lI.l1I11I1Il1l1IlIll11.lIllI1IIIllIl1[1]
         );
      }
   }

   private JsonObject l1I1IIl111Il1l1l(JsonObject var1, String var2) {
      JsonElement var3 = this.l11IllI1I11(var1, var2);
      if (!var3.isJsonObject()) {
         throw new IllegalArgumentException("Model JSON field is not an object: " + var2);
      } else {
         return var3.getAsJsonObject();
      }
   }

   public float Ill111lI1lIII1l1() {
      return this.l1lII1I1IIIIIlllIll1lI != null && this.l1lII1I1IIIIIlllIll1lI.II11lIIIIlIIIlI != null
         ? this.l1lII1I1IIIIIlllIll1lI.II11lIIIIlIIIlI.III111I11l1l1lI1I1
         : 650.0F;
   }

   private JsonArray l1IIIIl1lII1IlIIIll1(JsonObject var1, String var2) {
      if (var1 != null && var1.has(var2) && !var1.get(var2).isJsonNull()) {
         JsonElement var3 = var1.get(var2);
         return var3.isJsonArray() ? var3.getAsJsonArray() : new JsonArray();
      } else {
         return new JsonArray();
      }
   }

   private boolean l1I1IlllIlI(JsonObject var1, String var2, boolean var3) {
      return var1 != null && var1.has(var2) && !var1.get(var2).isJsonNull() ? var1.get(var2).getAsBoolean() : var3;
   }

   private void MotorRotationConfig(String var1) {
      if (this.ll1lIllIIIl1I1()) {
         System.err.println(var1);
      }
   }

   public void Il1IlllllI11llIIlIl1I11lII111() {
      this.llIlI11I1I1lIl1IlIII1lII.clear();
   }

   private llIl1I1l1Il1IlIlI.II1Il11l111II11IIl lIIl11l111lIIl1ll(float[] var1, float[] var2) {
      if (var2.length < this.l1lII1I1IIIIIlllIll1lI.II1IIllIlIl1IlIll * 2) {
         return null;
      }

      float[] var3 = this.II1Il11l111II11IIl(var1, this.l1lII1I1IIIIIlllIll1lI.l1IlI11IIIlIlIll1I1IllII);
      if (var3 == null) {
         return null;
      }

      String var4 = this.l1lII1I1IIIIIlllIll1lI.ll1ll1l11I11lIl1I1lll;
      if ("argmax".equals(var4) || "sample".equals(var4)) {
         int var17 = this.I1l11IIlIIIll1l1lI1II(var1);
         float[] var19 = this.IllI1l1l1(var2, var17);
         float[] var21 = (float[])this.l1lII1I1IIIIIlllIll1lI.III1lIll1Il1[var17].clone();
         return new llIl1I1l1Il1IlIlI.II1Il11l111II11IIl(new float[]{var21[0] + var19[0], var21[1] + var19[1]}, var21, var19, var3[var17]);
      }

      if ("topk".equals(var4)) {
         int var16 = Math.min(Math.max(1, this.l1lII1I1IIIIIlllIll1lI.llIII1Il1l1l11lI1IlIIllII1), this.l1lII1I1IIIIIlllIll1lI.II1IIllIlIl1IlIll);
         int[] var18 = this.l1lll11l1l(var1, var16);
         float[] var20 = new float[var18.length];

         for (int var22 = 0; var22 < var18.length; var22++) {
            var20[var22] = var1[var18[var22]];
         }

         float[] var23 = this.II1Il11l111II11IIl(var20, this.l1lII1I1IIIIIlllIll1lI.l1IlI11IIIlIlIll1I1IllII);
         if (var23 == null) {
            return null;
         }

         float[] var24 = new float[2];
         float[] var25 = new float[2];
         float var11 = 0.0F;

         for (int var12 = 0; var12 < var18.length; var12++) {
            int var13 = var18[var12];
            float[] var14 = this.IllI1l1l1(var2, var13);
            float var15 = var23[var12];
            var25[0] += this.l1lII1I1IIIIIlllIll1lI.III1lIll1Il1[var13][0] * var15;
            var25[1] += this.l1lII1I1IIIIIlllIll1lI.III1lIll1Il1[var13][1] * var15;
            var24[0] += (this.l1lII1I1IIIIIlllIll1lI.III1lIll1Il1[var13][0] + var14[0]) * var15;
            var24[1] += (this.l1lII1I1IIIIIlllIll1lI.III1lIll1Il1[var13][1] + var14[1]) * var15;
            var11 = Math.max(var11, var3[var13]);
         }

         return new llIl1I1l1Il1IlIlI.II1Il11l111II11IIl(var24, var25, new float[]{var24[0] - var25[0], var24[1] - var25[1]}, var11);
      } else {
         float[] var5 = new float[2];
         float[] var6 = new float[2];
         float var7 = 0.0F;

         for (int var8 = 0; var8 < this.l1lII1I1IIIIIlllIll1lI.II1IIllIlIl1IlIll; var8++) {
            float var9 = var3[var8];
            float[] var10 = this.IllI1l1l1(var2, var8);
            var6[0] += this.l1lII1I1IIIIIlllIll1lI.III1lIll1Il1[var8][0] * var9;
            var6[1] += this.l1lII1I1IIIIIlllIll1lI.III1lIll1Il1[var8][1] * var9;
            var5[0] += (this.l1lII1I1IIIIIlllIll1lI.III1lIll1Il1[var8][0] + var10[0]) * var9;
            var5[1] += (this.l1lII1I1IIIIIlllIll1lI.III1lIll1Il1[var8][1] + var10[1]) * var9;
            var7 = Math.max(var7, var9);
         }

         return new llIl1I1l1Il1IlIlI.II1Il11l111II11IIl(var5, var6, new float[]{var5[0] - var6[0], var5[1] - var6[1]}, var7);
      }
   }

   private File[] llIl1II111I() {
      String[] var1 = new String[]{"models", "run/models", "scripts", "../models", "../scripts", ""};
      ArrayList var2 = new ArrayList();

      for (String var6 : var1) {
         for (String var10 : lII1I1111l1Il1l) {
            var2.add(var6.isEmpty() ? new File(var10) : new File(var6, var10));
         }
      }

      return var2.toArray(new File[0]);
   }

   private void lI1Il1ll1l1l11III(String var1) {
      if (__avt == 23070) {
         if (this.ll1lIllIIIl1I1()) {
            I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III(var1);
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private float[] Il11lIIlI111Il(float[] var1, float[] var2, llIl1I1l1Il1IlIlI.IllI1l1l1 var3, int var4) {
      return null;
   }

   public String[] I11I1III1I1I11111lllII111l() {
      return this.l1lII1I1IIIIIlllIll1lI != null && this.l1lII1I1IIIIIlllIll1lI.IIlIII1I1Il1I111IlIl1lII != null
         ? (String[])this.l1lII1I1IIIIIlllIll1lI.IIlIII1I1Il1I111IlIl1lII.clone()
         : new String[0];
   }

   private boolean IIlIIIIl1llI(String var1) {
      InputStream var2 = l1l11lll1IIIlll11I1IIlI.lI1IlIl1I11II111l11l(llIl1I1l1Il1IlIlI.class.getClassLoader().getResourceAsStream(var1));
      if (var2 == null) {
         return false;
      }

      try (var2) {
         this.MotorClaudeRotationConfig("[DeepLearning] Loading V22 rotation model from jar: " + var1);
         this.l1lll11l1l(var2);
         return true;
      } catch (IOException | RuntimeException var8) {
         this.MotorRotationConfig("[DeepLearning] Failed V22 resource " + var1 + ": " + var8.getMessage());
         return false;
      }
   }

   private int l1I1IlllIlI(JsonObject var1, String var2, int var3) {
      return var1 != null && var1.has(var2) && !var1.get(var2).isJsonNull() ? var1.get(var2).getAsInt() : var3;
   }

   private String IllI1l1l1(JsonObject var1, String var2, String var3) {
      return var1 != null && var1.has(var2) && !var1.get(var2).isJsonNull() ? var1.get(var2).getAsString() : var3;
   }

   private int[] l1lll11l1l(float[] var1, int var2) {
      int var3 = Math.min(Math.max(1, var2), var1.length);
      int[] var4 = new int[var3];
      float[] var5 = new float[var3];

      for (int var6 = 0; var6 < var3; var6++) {
         var4[var6] = -1;
         var5[var6] = -Float.MAX_VALUE;
      }

      for (int var9 = 0; var9 < var1.length; var9++) {
         float var7 = var1[var9];
         if (!(var7 <= var5[var3 - 1])) {
            int var8;
            for (var8 = var3 - 1; var8 > 0 && var7 > var5[var8 - 1]; var8--) {
               var5[var8] = var5[var8 - 1];
               var4[var8] = var4[var8 - 1];
            }

            var5[var8] = var7;
            var4[var8] = var9;
         }
      }

      for (int var10 = 0; var10 < var3; var10++) {
         if (var4[var10] < 0) {
            var4[var10] = 0;
         }
      }

      return var4;
   }

   private llIl1I1l1Il1IlIlI.II1Il11l111II11IIl l1lll11l1l(float[] var1, float[] var2) {
      if (var2.length < 2) {
         return null;
      }

      llIl1I1l1Il1IlIlI.Animation var3 = this.lIIIlI1III1(var1);
      if (var3 == null) {
         return null;
      }

      float[] var4 = this.IIl1IlII1III1IIl1IIl(var3.IIlIllII11IlIl1l1Il);
      float[] var5 = new float[]{this.tanh(var2[0]) * var4[0], this.tanh(var2[1]) * var4[1]};
      return new llIl1I1l1Il1IlIlI.II1Il11l111II11IIl(
         new float[]{var3.lI1I11IIII1l1IlI1Il1l11I[0] + var5[0], var3.lI1I11IIII1l1IlI1Il1l11I[1] + var5[1]},
         var3.lI1I11IIII1l1IlI1Il1l11I,
         var5,
         var3.I1Il1lll1II
      );
   }

   private float CaptchaLogger(float var1) {
      if (var1 >= 0.0F) {
         float var3 = (float)Math.exp(-var1);
         return 1.0F / (1.0F + var3);
      } else {
         float var2 = (float)Math.exp(var1);
         return var2 / (1.0F + var2);
      }
   }

   private JsonArray lI1IlIl1I11II111l11l(JsonObject var1, String var2) {
      JsonElement var3 = this.l11IllI1I11(var1, var2);
      if (!var3.isJsonArray()) {
         throw new IllegalArgumentException("Model JSON field is not an array: " + var2);
      } else {
         return var3.getAsJsonArray();
      }
   }

   public llIl1I1l1Il1IlIlI.MojangApi lIIIlI1III1(JsonObject var1) {
      return null;
   }

   private llIl1I1l1Il1IlIlI.MojangApi Il11lIIlI111Il(JsonObject var1) {
      llIl1I1l1Il1IlIlI.MojangApi var2 = new llIl1I1l1Il1IlIlI.MojangApi();
      var2.enabled = false;
      var2.lIllI1IIIllIl1 = new float[]{720.0F, 360.0F};
      if (var1 == null) {
         return var2;
      }

      var2.enabled = this.l1I1IlllIlI(var1, "enabled", true);
      float[] var3 = this.Ill111IlI11l(this.l1IIIIl1lII1IlIIIll1(var1, "max_abs_count"));
      if (var3.length >= 2 && this.isFinite(var3[0]) && this.isFinite(var3[1]) && var3[0] > 0.0F && var3[1] > 0.0F) {
         var2.lIllI1IIIllIl1 = new float[]{Math.abs(var3[0]), Math.abs(var3[1])};
      }

      return var2;
   }

   private float[][] llllIlI1llIIIlIII1I() {
      float[][] var1 = new float[this.llI1lIII1lIIIl1][this.l1lII1I1IIIIIlllIll1lI.lI1llII1lI1l1IIlIIIlIll1I111I];
      if (this.llIlI11I1I1lIl1IlIII1lII.isEmpty()) {
         return var1;
      }

      float[] var2 = this.llIlI11I1I1lIl1IlIII1lII.peekFirst();
      int var3 = this.llI1lIII1lIIIl1 - this.llIlI11I1I1lIl1IlIII1lII.size();

      for (int var4 = 0; var4 < var3; var4++) {
         var1[var4] = (float[])var2.clone();
      }

      int var7 = Math.max(0, var3);

      for (float[] var6 : this.llIlI11I1I1lIl1IlIII1lII) {
         if (var7 >= var1.length) {
            break;
         }

         var1[var7++] = (float[])var6.clone();
      }

      return var1;
   }

   private JsonElement l11IllI1I11(JsonObject var1, String var2) {
      if (var1 != null && var1.has(var2) && !var1.get(var2).isJsonNull()) {
         return var1.get(var2);
      } else {
         throw new IllegalArgumentException("Model JSON missing field: " + var2);
      }
   }

   public float lIIlIll1l1llllll1III111l() {
      return this.l1lII1I1IIIIIlllIll1lI != null && this.l1lII1I1IIIIIlllIll1lI.II11lIIIIlIIIlI != null
         ? this.l1lII1I1IIIIIlllIll1lI.II11lIIIIlIIIlI.III1lIl1lllI1lI1lllIl1I1I1Il
         : 850.0F;
   }

   private boolean isFinite(float var1) {
      return !Float.isNaN(var1) && !Float.isInfinite(var1);
   }

   private float[] IllI1l1l1(float[] var1, int var2) {
      float[] var3 = this.IIl1IlII1III1IIl1IIl(this.l1lII1I1IIIIIlllIll1lI.l1IIIlIl11lII11111lIll1[var2]);
      int var4 = var2 * 2;
      return new float[]{this.tanh(var1[var4]) * var3[0], this.tanh(var1[var4 + 1]) * var3[1]};
   }

   public int Il11lI1lI1IIIII11I1() {
      return this.l1lII1I1IIIIIlllIll1lI == null ? -1 : this.l1lII1I1IIIIIlllIll1lI.lI1llII1lI1l1IIlIIIlIll1I111I;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private String ItemFilter(JsonObject var1, String var2) {
      return this.l11IllI1I11(var1, var2).getAsString();
   }

   private float clamp(float var1, float var2, float var3) {
      if (var2 > var3) {
         float var4 = var2;
         var2 = var3;
         var3 = var4;
      }

      return Math.max(var2, Math.min(var3, var1));
   }

   private int Illll1l1l1Il(JsonObject var1, String var2) {
      return this.l11IllI1I11(var1, var2).getAsInt();
   }

   private float[] Ill111IlI11l(JsonArray var1) {
      if (var1 == null) {
         return new float[0];
      }

      float[] var2 = new float[var1.size()];

      for (int var3 = 0; var3 < var1.size(); var3++) {
         var2[var3] = var1.get(var3).getAsFloat();
      }

      return var2;
   }

   private int I1l11IIlIIIll1l1lI1II(float[] var1) {
      int var2 = 0;
      float var3 = -Float.MAX_VALUE;

      for (int var4 = 0; var4 < var1.length; var4++) {
         if (var1[var4] > var3) {
            var3 = var1[var4];
            var2 = var4;
         }
      }

      return var2;
   }

   private float[] II1Il11l111II11IIl(float[] var1, float[] var2, llIl1I1l1Il1IlIlI.IllI1l1l1 var3, int var4) {
      float[] var5 = this.II1Il11l111II11IIl(var1, var3.lIl1llIIlIlIlI111I, var3.II1IllIIlI);
      float[] var6 = this.II1Il11l111II11IIl(var2, var3.lI1lIIIIll1I1111l1, var3.l11llIIIIll);
      float[] var7 = new float[var4];

      for (int var8 = 0; var8 < var4; var8++) {
         float var9 = this.CaptchaLogger(var5[var8] + var6[var8]);
         float var10 = this.CaptchaLogger(var5[var4 + var8] + var6[var4 + var8]);
         float var11 = (float)Math.tanh(var5[var4 * 2 + var8] + var9 * var6[var4 * 2 + var8]);
         var7[var8] = (1.0F - var10) * var11 + var10 * var2[var8];
      }

      return var7;
   }

   private float[] II1Il11l111II11IIl(float[] var1, llIl1I1l1Il1IlIlI.l1I1IlllIlI var2) {
      float[] var3 = new float[var1.length];

      for (int var4 = 0; var4 < var1.length; var4++) {
         float var5 = Math.max(Math.abs(var2.IllII1ll1lIIIl1IllII[var4]), 1.0E-6F);
         var3[var4] = (var1[var4] - var2.llIlI1lll1I1II111l1lII[var4]) / var5;
      }

      return var3;
   }

   private boolean l1I1IIl111Il1l1l(float[] var1) {
      if (var1 == null) {
         return false;
      }

      for (float var5 : var1) {
         if (!this.isFinite(var5)) {
            return false;
         }
      }

      return true;
   }

   public void l1ll1III1IlI11I11llI() {
      this.loaded = false;
      this.l1lII1I1IIIIIlllIll1lI = null;
      this.Il1IlllllI11llIIlIl1I11lII111();

      try {
         for (File var4 : this.llIl1II111I()) {
            if (this.l1I1IlllIlI(var4)) {
               this.lI1Il1ll1l1l11III(var4.getAbsolutePath());
               return;
            }
         }

         for (String var9 : lII1I1111l1Il1l) {
            if (this.IIlIIIIl1llI("models/" + var9)) {
               this.lI1Il1ll1l1l11III("jar:models/" + var9);
               return;
            }
         }

         this.MotorRotationConfig("[DeepLearning] No V22 joint-codebook rotation model found. Checked only V22 filenames; no v17 fallback is attempted.");
      } catch (Exception var5) {
         this.MotorRotationConfig("[DeepLearning] Failed to load V22 rotation model: " + var5.getMessage());
         this.II1Il11l111II11IIl(var5);
      }
   }

   public llIl1I1l1Il1IlIlI.l1IIl11lI II1Il11l111II11IIl(float[] var1, float var2, float var3) {
      if (this.I1IlIIlll1Il11lllI11Il() && var1 != null) {
         if (var1.length != this.l1lII1I1IIIIIlllIll1lI.lI1llII1lI1l1IIlIIIlIll1I111I) {
            this.MotorRotationConfig(
               "[DeepLearning] Invalid V22 feature count: " + var1.length + ", expected " + this.l1lII1I1IIIIIlllIll1lI.lI1llII1lI1l1IIlIIIlIll1I111I
            );
            return null;
         } else if (this.l1I1IIl111Il1l1l(var1) && this.isFinite(var2) && this.isFinite(var3)) {
            this.llIlI11I1I1lIl1IlIII1lII.addLast((float[])var1.clone());
            this.l11ll11l1Il11l1IIII1II();
            float[] var4 = this.IllI1l1l1(this.llllIlI1llIIIlIII1I());
            return var4 != null && this.l1I1IIl111Il1l1l(var4) ? this.l1I1IlllIlI(var4, var2, var3) : null;
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   private void TokenRotationConfig(String var1) {
      JsonObject var2 = (JsonObject)new Gson().fromJson(var1, JsonObject.class);
      llIl1I1l1Il1IlIlI.lIIl11l111lIIl1ll var3 = this.IlI11II1l1Ill1lllIl1(var2);
      this.l1lII1I1IIIIIlllIll1lI = var3;
      this.llI1lIII1lIIIl1 = Math.max(1, var3.llI1lIII1lIIIl1);
      this.loaded = true;
      this.Il1IlllllI11llIIlIl1I11lII111();
      this.MotorClaudeRotationConfig("[DeepLearning] V22 model loaded successfully: " + var3.l1111I11II1I1lI1llI1);
      this.MotorClaudeRotationConfig("[DeepLearning] Input: " + this.Il11lI1lI1IIIII11I1() + ", sequence: " + this.llI1lIII1lIIIl1 + ", horizon: " + var3.I11llI1l11ll);
      this.MotorClaudeRotationConfig(
         "[DeepLearning] Hidden: "
            + var3.IlIIl1Ill1II11l1
            + ", FC: "
            + var3.llI1IllI1l1IIl1I111I
            + ", layers: "
            + var3.l1l1IIIIl1IIllIIIlI
            + ", joint codes: "
            + var3.II1IIllIlIl1IlIll
      );
      this.MotorClaudeRotationConfig(
         "[DeepLearning] Decode: "
            + var3.ll1ll1l11I11lIl1I1lll
            + ", topk="
            + var3.llIII1Il1l1l11lI1IlIIllII1
            + ", class-conditioned residual="
            + var3.II1lI11IIllIIIlII11Il11
      );
   }

   private float lIIl11l111lIIl1ll(float var1, float var2) {
      return this.isFinite(var1) && var1 > 0.0F ? var1 : var2;
   }

   private boolean ll1lIllIIIl1I1() {
      if (__avt == 23070) {
         try {
            return org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().lI11II1lI11llI1I1lIIl().getUsername().equals("Bogdan");
         } catch (Throwable var2) {
            return false;
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private llIl1I1l1Il1IlIlI.l1lll11l1l IIIl1llll1lIIlI1lIlII1l1lI1III(JsonObject var1) {
      float[][] var2 = this.I1l11IIlIIIll1l1lI1II(this.lI1IlIl1I11II111l11l(var1, "weight"));
      float[] var3 = this.Ill111IlI11l(this.lI1IlIl1I11II111l11l(var1, "bias"));
      if (var2.length != var3.length) {
         throw new IllegalArgumentException("Linear layer weight/bias size mismatch");
      } else {
         return new llIl1I1l1Il1IlIlI.l1lll11l1l(var2, var3);
      }
   }

   public float II1Il1l1II1I111lIll1lI1l11I() {
      return this.l1lII1I1IIIIIlllIll1lI == null ? 0.0F : this.l1lII1I1IIIIIlllIll1lI.IlllI1lll11lIl;
   }

   private llIl1I1l1Il1IlIlI.lIIl11l111lIIl1ll IlI11II1l1Ill1lllIl1(JsonObject var1) {
      if (var1 == null) {
         throw new IllegalArgumentException("Model JSON is empty");
      }

      String var2 = this.ItemFilter(var1, "model_type");
      if (!this.I1lI1lll1ll11Il(var2)) {
         throw new IllegalArgumentException("Unsupported V22 model_type: " + var2);
      }

      int var3 = this.Illll1l1l1Il(var1, "schema_version");
      if (var3 != 22) {
         throw new IllegalArgumentException("Unsupported V22 model schema_version: " + var3);
      }

      String var4 = this.ItemFilter(var1, "output_mode");
      if (!"joint_codebook_plus_residual_count_policy".equals(var4) && !"joint_codebook_plus_class_conditioned_residual_count_policy".equals(var4)) {
         throw new IllegalArgumentException("Unsupported V22 output_mode: " + var4);
      }

      JsonObject var5 = this.l1I1IIl111Il1l1l(var1, "normalization");
      JsonObject var6 = this.l1I1IIl111Il1l1l(var1, "architecture");
      JsonObject var7 = this.l1I1IIl111Il1l1l(var1, "policy_config");
      JsonObject var8 = this.l1I1IIl111Il1l1l(var1, "state_dict");
      int var9 = this.Illll1l1l1Il(var7, "schema_version");
      if (var9 != 22) {
         throw new IllegalArgumentException("Unsupported policy_config schema_version: " + var9);
      }

      llIl1I1l1Il1IlIlI.lIIl11l111lIIl1ll var10 = new llIl1I1l1Il1IlIlI.lIIl11l111lIIl1ll();
      var10.l1111I11II1I1lI1llI1 = var2;
      var10.I11IllIll1l1111111lI = var4;
      var10.Illll1Illl1lll111II1lIIl = var3;
      var10.llI1lIII1lIIIl1 = this.Illll1l1l1Il(var1, "window");
      var10.I11llI1l11ll = this.Illll1l1l1Il(var1, "future_horizon");
      var10.lI1llII1lI1l1IIlIIIlIll1I111I = this.Illll1l1l1Il(var6, "input_size");
      var10.IlIIl1Ill1II11l1 = this.Illll1l1l1Il(var6, "hidden");
      var10.l1l1IIIIl1IIllIIIlI = this.Illll1l1l1Il(var6, "layers");
      var10.llI1IllI1l1IIl1I111I = this.Illll1l1l1Il(var6, "fc");
      var10.II1IIllIlIl1IlIll = this.Illll1l1l1Il(var6, "joint_codes");
      var10.l1IlI11IIIlIlIll1I1IllII = Math.max(0.05F, this.IllI1l1l1(var6, "joint_temperature", 1.0F));
      var10.ll1ll1l11I11lIl1I1lll = this.Illl11Illl1ll(this.IllI1l1l1(var6, "joint_inference_mode", "topk"));
      var10.llIII1Il1l1l11lI1IlIIllII1 = Math.max(1, this.l1I1IlllIlI(var6, "joint_inference_topk", 5));
      var10.I1Il1I1lIl11 = Math.max(0.0F, this.IllI1l1l1(var6, "residual_width_multiplier", 1.0F));
      var10.lIlII1lIl1IIIl1l = Math.max(0.0F, this.IllI1l1l1(var6, "residual_min_count", 0.15F));
      var10.IlI1lII1I1Illl11llII1l1l111l = Math.max(var10.lIlII1lIl1IIIl1l, this.IllI1l1l1(var6, "residual_max_count", 24.0F));
      var10.IIlIII1I1Il1I111IlIl1lII = this.Animation(this.lI1IlIl1I11II111l11l(var1, "feature_columns"));
      var10.IIl11l1III1l1IIl1lIIlI1III1 = this.Animation(this.lI1IlIl1I11II111l11l(var1, "target_columns"));
      var10.IlllI1lll11lIl = this.IlIlII1l1lI1I1l1III1llllI1111(var1, "mouse_gcd");
      var10.I1l1I1II11IIl1lIll1I1II1lIIl = this.IllI1l1l1(var7, "move_threshold", 0.5F);
      var10.II1lI11IIllIIIlII11Il11 = "joint_codebook_plus_class_conditioned_residual_count_policy".equals(var4)
         || "joint_nonuniform_codebook_class_conditioned_residual_rotation_policy_v22_2".equals(var2);
      if (this.isFinite(var10.IlllI1lll11lIl) && !(var10.IlllI1lll11lIl <= 0.0F)) {
         if (var10.IIlIII1I1Il1I111IlIl1lII.length != var10.lI1llII1lI1l1IIlIIIlIll1I111I) {
            throw new IllegalArgumentException(
               "Model feature_columns size mismatch: " + var10.IIlIII1I1Il1I111IlIl1lII.length + " != " + var10.lI1llII1lI1l1IIlIIIlIll1I111I
            );
         }

         if (var10.II1IIllIlIl1IlIll <= 0) {
            throw new IllegalArgumentException("Model architecture has invalid joint_codes");
         }

         var10.lllI1l1lIlIIIl1IIl11lIlIIl111 = this.lI1lIIlIIll1(var5);
         if (var10.lllI1l1lIlIIIl1IIl11lIlIIl111.llIlI1lll1I1II111l1lII.length == var10.lI1llII1lI1l1IIlIIIlIll1I111I
            && var10.lllI1l1lIlIIIl1IIl11lIlIIl111.IllII1ll1lIIIl1IllII.length == var10.lI1llII1lI1l1IIlIIIlIll1I111I) {
            JsonObject var11 = this.l1I1IIl111Il1l1l(var7, "joint_codebook");
            var10.III1lIll1Il1 = this.I1l11IIlIIIll1l1lI1II(this.lI1IlIl1I11II111l11l(var11, "centers"));
            var10.l1IIIlIl11lII11111lIll1 = this.I1l11IIlIIIll1l1lI1II(this.lI1IlIl1I11II111l11l(var11, "residual_limits"));
            var10.llllIl111l11llllll1Il11II = this.Ill111IlI11l(this.l1IIIIl1lII1IlIIIll1(var11, "scales"));
            if (var10.III1lIll1Il1.length == var10.II1IIllIlIl1IlIll && var10.l1IIIlIl11lII11111lIll1.length == var10.II1IIllIlIl1IlIll) {
               for (int var12 = 0; var12 < var10.II1IIllIlIl1IlIll; var12++) {
                  if (var10.III1lIll1Il1[var12].length != 2 || var10.l1IIIlIl11lII11111lIll1[var12].length != 2) {
                     throw new IllegalArgumentException("joint_codebook centers/residual_limits must be [K][2]");
                  }
               }

               var10.llII1llIIl = this.II1Il11l111II11IIl(this.lI1IlIl1I11II111l11l(var8, "gru_layers"), var10.l1l1IIIIl1IIllIIIlI);
               var10.l1I1III11l11III1lII1ll1II1l = this.IIIl1llll1lIIlI1lIlII1l1lI1III(this.l1I1IIl111Il1l1l(var8, "fc1"));
               var10.IIIIlII11llIIIlIlIl = this.IIIl1llll1lIIlI1lIlII1l1lI1III(this.l1I1IIl111Il1l1l(var8, "fc2"));
               var10.IIl1l1IlII11lI1 = this.IIIl1llll1lIIlI1lIlII1l1lI1III(this.l1I1IIl111Il1l1l(var8, "joint_code_head"));
               var10.lIl11II11lIIlll1I1lllIlIIIlII = this.IIIl1llll1lIIlI1lIlII1l1lI1III(this.l1I1IIl111Il1l1l(var8, "count_residual_head"));
               int var13 = var10.II1lI11IIllIIIlII11Il11 ? var10.I11llI1l11ll * var10.II1IIllIlIl1IlIll * 2 : var10.I11llI1l11ll * 2;
               if (var10.lIl11II11lIIlll1I1lllIlIIIlII.llIl1lllIlII1IIIII.length == var10.I11llI1l11ll * var10.II1IIllIlIl1IlIll * 2) {
                  var10.II1lI11IIllIIIlII11Il11 = true;
                  var13 = var10.I11llI1l11ll * var10.II1IIllIlIl1IlIll * 2;
               }

               if (var10.IIl1l1IlII11lI1.llIl1lllIlII1IIIII.length < var10.I11llI1l11ll * var10.II1IIllIlIl1IlIll) {
                  throw new IllegalArgumentException("joint_code_head output is too small");
               }

               if (var10.lIl11II11lIIlll1I1lllIlIIIlII.llIl1lllIlII1IIIII.length < var13) {
                  throw new IllegalArgumentException("count_residual_head output is too small for this V22 model");
               }

               var10.l1I11I1Il1l1IlIll11 = this.Il11lIIlI111Il(this.IIIlll111l111(var7, "runtime_safety"));
               var10.II11lIIIIlIIIlI = this.ll1lII1l1I1IlIl1II1(this.IIIlll111l111(var7, "runtime_feature_builder"));
               this.II1Il11l111II11IIl(var10);
               return var10;
            } else {
               throw new IllegalArgumentException("joint_codebook count mismatch");
            }
         } else {
            throw new IllegalArgumentException("V22 normalization size mismatch");
         }
      } else {
         throw new IllegalArgumentException("Model config has invalid mouse_gcd");
      }
   }

   private llIl1I1l1Il1IlIlI.l1IIl11lI l1I1IlllIlI(float[] var1, float var2, float var3) {
      float[] var4 = this.II1Il11l111II11IIl(
         var1, this.l1lII1I1IIIIIlllIll1lI.IIl1l1IlII11lI1.lll1ll1l11l1lIll1l11IlIIl, this.l1lII1I1IIIIIlllIll1lI.IIl1l1IlII11lI1.llIl1lllIlII1IIIII
      );
      if (var4.length >= this.l1lII1I1IIIIIlllIll1lI.II1IIllIlIl1IlIll && this.l1I1IIl111Il1l1l(var4)) {
         float[] var5 = new float[this.l1lII1I1IIIIIlllIll1lI.II1IIllIlIl1IlIll];
         System.arraycopy(var4, 0, var5, 0, this.l1lII1I1IIIIIlllIll1lI.II1IIllIlIl1IlIll);
         float[] var6 = this.II1Il11l111II11IIl(
            var1,
            this.l1lII1I1IIIIIlllIll1lI.lIl11II11lIIlll1I1lllIlIIIlII.lll1ll1l11l1lIll1l11IlIIl,
            this.l1lII1I1IIIIIlllIll1lI.lIl11II11lIIlll1I1lllIlIIIlII.llIl1lllIlII1IIIII
         );
         if (!this.l1I1IIl111Il1l1l(var6)) {
            return null;
         }

         llIl1I1l1Il1IlIlI.II1Il11l111II11IIl var7 = this.l1lII1I1IIIIIlllIll1lI.II1lI11IIllIIIlII11Il11
            ? this.lIIl11l111lIIl1ll(var5, var6)
            : this.l1lll11l1l(var5, var6);
         if (var7 != null
            && this.l1I1IIl111Il1l1l(var7.lI11Il1lI1l)
            && this.l1I1IIl111Il1l1l(var7.lllI11IllIlI1I111lIlI1Ill)
            && this.l1I1IIl111Il1l1l(var7.Il1l111I111III11I1111ll1)) {
            float[] var8 = (float[])var7.lI11Il1lI1l.clone();
            this.l11II1IIl1IIlIll1IIl(var8);
            float var9 = var8[0] * this.l1lII1I1IIIIIlllIll1lI.IlllI1lll11lIl;
            float var10 = var8[1] * this.l1lII1I1IIIIIlllIll1lI.IlllI1lll11lIl;
            if (this.isFinite(var9) && this.isFinite(var10)) {
               float var11 = this.CaptchaLogger((Math.abs(var8[0]) - this.l1lII1I1IIIIIlllIll1lI.I1l1I1II11IIl1lIll1I1II1lIIl) * 3.0F);
               float var12 = this.CaptchaLogger((Math.abs(var8[1]) - this.l1lII1I1IIIIIlllIll1lI.I1l1I1II11IIl1lIll1I1II1lIIl) * 3.0F);
               float var13 = this.CaptchaLogger(
                  (Math.max(Math.abs(var8[0]), Math.abs(var8[1])) - this.l1lII1I1IIIIIlllIll1lI.I1l1I1II11IIl1lIll1I1II1lIIl) * 3.0F
               );
               return new llIl1I1l1Il1IlIlI.l1IIl11lI(
                  var9,
                  var10,
                  var9 - var2,
                  var10 - var3,
                  var11,
                  var12,
                  var13,
                  var7.lllI11IllIlI1I111lIlI1Ill[0],
                  var7.lllI11IllIlI1I111lIlI1Ill[1],
                  var7.Il1l111I111III11I1111ll1[0],
                  var7.Il1l111I111III11I1111ll1[1],
                  var8[0],
                  var8[1]
               );
            } else {
               return null;
            }
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   public float lI1I111ll11lI1I() {
      return this.l1lII1I1IIIIIlllIll1lI != null && this.l1lII1I1IIIIIlllIll1lI.II11lIIIIlIIIlI != null
         ? this.l1lII1I1IIIIIlllIll1lI.II11lIIIIlIIIlI.l1IIII1l1ll11l11l1I1l1l1llll1l
         : 250.0F;
   }

   private float[][] I1l11IIlIIIll1l1lI1II(JsonArray var1) {
      if (var1 == null) {
         return new float[0][0];
      }

      float[][] var2 = new float[var1.size()][];

      for (int var3 = 0; var3 < var1.size(); var3++) {
         var2[var3] = this.Ill111IlI11l(var1.get(var3).getAsJsonArray());
      }

      return var2;
   }

   private String[] Animation(JsonArray var1) {
      String[] var2 = new String[var1.size()];

      for (int var3 = 0; var3 < var1.size(); var3++) {
         var2[var3] = var1.get(var3).getAsString();
      }

      return var2;
   }

   public boolean isLoaded() {
      return this.loaded;
   }

   private llIl1I1l1Il1IlIlI.Animation lIIIlI1III1(float[] var1) {
      float[] var2 = this.II1Il11l111II11IIl(var1, this.l1lII1I1IIIIIlllIll1lI.l1IlI11IIIlIlIll1I1IllII);
      if (var2 == null) {
         return null;
      }

      String var3 = this.l1lII1I1IIIIIlllIll1lI.ll1ll1l11I11lIl1I1lll;
      if ("argmax".equals(var3) || "sample".equals(var3)) {
         int var15 = this.I1l11IIlIIIll1l1lI1II(var1);
         return new llIl1I1l1Il1IlIlI.Animation(
            (float[])this.l1lII1I1IIIIIlllIll1lI.III1lIll1Il1[var15].clone(),
            (float[])this.l1lII1I1IIIIIlllIll1lI.l1IIIlIl11lII11111lIll1[var15].clone(),
            var2[var15]
         );
      }

      if ("topk".equals(var3)) {
         int var14 = Math.min(Math.max(1, this.l1lII1I1IIIIIlllIll1lI.llIII1Il1l1l11lI1IlIIllII1), this.l1lII1I1IIIIIlllIll1lI.II1IIllIlIl1IlIll);
         int[] var16 = this.l1lll11l1l(var1, var14);
         float[] var17 = new float[var16.length];

         for (int var18 = 0; var18 < var16.length; var18++) {
            var17[var18] = var1[var16[var18]];
         }

         float[] var19 = this.II1Il11l111II11IIl(var17, this.l1lII1I1IIIIIlllIll1lI.l1IlI11IIIlIlIll1I1IllII);
         if (var19 == null) {
            return null;
         }

         float[] var20 = new float[2];
         float[] var9 = new float[2];
         float var10 = 0.0F;

         for (int var11 = 0; var11 < var16.length; var11++) {
            int var12 = var16[var11];
            float var13 = var19[var11];
            var20[0] += this.l1lII1I1IIIIIlllIll1lI.III1lIll1Il1[var12][0] * var13;
            var20[1] += this.l1lII1I1IIIIIlllIll1lI.III1lIll1Il1[var12][1] * var13;
            var9[0] += this.l1lII1I1IIIIIlllIll1lI.l1IIIlIl11lII11111lIll1[var12][0] * var13;
            var9[1] += this.l1lII1I1IIIIIlllIll1lI.l1IIIlIl11lII11111lIll1[var12][1] * var13;
            var10 = Math.max(var10, var2[var12]);
         }

         return new llIl1I1l1Il1IlIlI.Animation(var20, var9, var10);
      } else {
         float[] var4 = new float[2];
         float[] var5 = new float[2];
         float var6 = 0.0F;

         for (int var7 = 0; var7 < this.l1lII1I1IIIIIlllIll1lI.II1IIllIlIl1IlIll; var7++) {
            float var8 = var2[var7];
            var4[0] += this.l1lII1I1IIIIIlllIll1lI.III1lIll1Il1[var7][0] * var8;
            var4[1] += this.l1lII1I1IIIIIlllIll1lI.III1lIll1Il1[var7][1] * var8;
            var5[0] += this.l1lII1I1IIIIIlllIll1lI.l1IIIlIl11lII11111lIll1[var7][0] * var8;
            var5[1] += this.l1lII1I1IIIIIlllIll1lI.l1IIIlIl11lII11111lIll1[var7][1] * var8;
            var6 = Math.max(var6, var8);
         }

         return new llIl1I1l1Il1IlIlI.Animation(var4, var5, var6);
      }
   }

   private JsonObject IIIlll111l111(JsonObject var1, String var2) {
      if (var1 != null && var1.has(var2) && !var1.get(var2).isJsonNull()) {
         JsonElement var3 = var1.get(var2);
         return var3.isJsonObject() ? var3.getAsJsonObject() : null;
      } else {
         return null;
      }
   }

   private boolean l1I1IlllIlI(File var1) {
      if (var1 != null && var1.exists() && var1.isFile()) {
         try {
            this.IllI1l1l1(var1);
            return true;
         } catch (IOException | RuntimeException var3) {
            this.MotorRotationConfig("[DeepLearning] Failed V22 candidate " + var1.getPath() + ": " + var3.getMessage());
            return false;
         }
      } else {
         return false;
      }
   }

   private void II1Il11l111II11IIl(llIl1I1l1Il1IlIlI.lIIl11l111lIIl1ll var1) {
      if (var1.l1I1III11l11III1lII1ll1II1l.lll1ll1l11l1lIll1l11IlIIl.length != var1.llI1IllI1l1IIl1I111I
         || var1.IIIIlII11llIIIlIlIl.lll1ll1l11l1lIll1l11IlIIl.length != var1.llI1IllI1l1IIl1I111I) {
         throw new IllegalArgumentException("FC layer output size mismatch");
      } else if (var1.IIl1l1IlII11lI1.lll1ll1l11l1lIll1l11IlIIl.length < var1.I11llI1l11ll * var1.II1IIllIlIl1IlIll) {
         throw new IllegalArgumentException("joint_code_head weight output size mismatch");
      } else if (var1.IlIIl1Ill1II11l1 <= 0 || var1.llI1IllI1l1IIl1I111I <= 0 || var1.l1l1IIIIl1IIllIIIlI <= 0) {
         throw new IllegalArgumentException("Invalid V22 architecture sizes");
      }
   }

   private llIl1I1l1Il1IlIlI.I1lIIII1III1lIlIl1l ll1lII1l1I1IlIl1II1(JsonObject var1) {
      llIl1I1l1Il1IlIlI.I1lIIII1III1lIlIl1l var2 = new llIl1I1l1Il1IlIlI.I1lIIII1III1lIlIl1l();
      var2.III1lIl1lllI1lI1lllIl1I1I1Il = 850.0F;
      var2.III111I11l1l1lI1I1 = 650.0F;
      var2.l1IIII1l1ll11l11l1I1l1l1llll1l = 250.0F;
      var2.lI1IIIl1IlII111ll1IlI1111I11 = 0.6F;
      if (var1 == null) {
         return var2;
      }

      var2.III1lIl1lllI1lI1lllIl1I1I1Il = this.lIIl11l111lIIl1ll(
         this.IllI1l1l1(var1, "max_stable_width_yaw_count", var2.III1lIl1lllI1lI1lllIl1I1I1Il), var2.III1lIl1lllI1lI1lllIl1I1I1Il
      );
      var2.III111I11l1l1lI1I1 = this.lIIl11l111lIIl1ll(this.IllI1l1l1(var1, "max_stable_height_pitch_count", var2.III111I11l1l1lI1I1), var2.III111I11l1l1lI1I1);
      var2.l1IIII1l1ll11l11l1I1l1l1llll1l = this.lIIl11l111lIIl1ll(
         this.IllI1l1l1(var1, "max_stable_inside_center_count", var2.l1IIII1l1ll11l11l1I1l1l1llll1l), var2.l1IIII1l1ll11l11l1I1l1l1llll1l
      );
      var2.lI1IIIl1IlII111ll1IlI1111I11 = Math.max(
         0.05F, this.lIIl11l111lIIl1ll(this.IllI1l1l1(var1, "close_xz_threshold", var2.lI1IIIl1IlII111ll1IlI1111I11), var2.lI1IIIl1IlII111ll1IlI1111I11)
      );
      return var2;
   }

   private float IlIlII1l1lI1I1l1III1llllI1111(JsonObject var1, String var2) {
      return this.l11IllI1I11(var1, var2).getAsFloat();
   }

   private llIl1I1l1Il1IlIlI.IllI1l1l1[] II1Il11l111II11IIl(JsonArray var1, int var2) {
      if (var1.size() != var2) {
         throw new IllegalArgumentException("gru_layers count mismatch");
      }

      llIl1I1l1Il1IlIlI.IllI1l1l1[] var3 = new llIl1I1l1Il1IlIlI.IllI1l1l1[var2];

      for (int var4 = 0; var4 < var2; var4++) {
         JsonObject var5 = var1.get(var4).getAsJsonObject();
         llIl1I1l1Il1IlIlI.IllI1l1l1 var6 = new llIl1I1l1Il1IlIlI.IllI1l1l1();
         var6.lIl1llIIlIlIlI111I = this.I1l11IIlIIIll1l1lI1II(this.lI1IlIl1I11II111l11l(var5, "weight_ih"));
         var6.lI1lIIIIll1I1111l1 = this.I1l11IIlIIIll1l1lI1II(this.lI1IlIl1I11II111l11l(var5, "weight_hh"));
         var6.II1IllIIlI = this.Ill111IlI11l(this.lI1IlIl1I11II111l11l(var5, "bias_ih"));
         var6.l11llIIIIll = this.Ill111IlI11l(this.lI1IlIl1I11II111l11l(var5, "bias_hh"));
         var3[var4] = var6;
      }

      return var3;
   }

   private int[] lIIlIll1l1llllll1III111l(float[] var1, int var2) {
      return null;
   }

   public void l1lll11l1l(InputStream var1) throws IOException {
      String var2 = new String(var1.readAllBytes(), StandardCharsets.UTF_8);
      if (!this.I11IIllll1l1IllII1l(var2)) {
         throw new IOException("Unsupported V22 rotation model payload format");
      }

      this.TokenRotationConfig(var2);
   }

   private String Illl11Illl1ll(String var1) {
      if (var1 == null) {
         return "topk";
      }

      String var2 = var1.toLowerCase();
      return !"soft".equals(var2) && !"argmax".equals(var2) && !"topk".equals(var2) && !"sample".equals(var2) ? "topk" : var2;
   }

   public boolean I1IlIIlll1Il11lllI11Il() {
      return this.loaded && this.l1lII1I1IIIIIlllIll1lI != null && this.I1lI1lll1ll11Il(this.l1lII1I1IIIIIlllIll1lI.l1111I11II1I1lI1llI1);
   }

   private float IllI1l1l1(JsonObject var1, String var2, float var3) {
      return var1 != null && var1.has(var2) && !var1.get(var2).isJsonNull() ? var1.get(var2).getAsFloat() : var3;
   }

   public float lllI1I1II11l1I() {
      return this.l1lII1I1IIIIIlllIll1lI != null && this.l1lII1I1IIIIIlllIll1lI.II11lIIIIlIIIlI != null
         ? this.l1lII1I1IIIIIlllIll1lI.II11lIIIIlIIIlI.lI1IIIl1IlII111ll1IlI1111I11
         : 0.6F;
   }

   private float[] II1Il11l111II11IIl(float[] var1, float[][] var2, float[] var3) {
      int var4 = var2.length;
      float[] var5 = new float[var4];

      for (int var6 = 0; var6 < var4; var6++) {
         float var7 = var3 != null && var6 < var3.length ? var3[var6] : 0.0F;
         float[] var8 = var2[var6];
         int var9 = Math.min(var1.length, var8.length);

         for (int var10 = 0; var10 < var9; var10++) {
            var7 += var8[var10] * var1[var10];
         }

         var5[var6] = var7;
      }

      return var5;
   }

   private void II1Il11l111II11IIl(Exception var1) {
      if (this.ll1lIllIIIl1I1()) {
         var1.printStackTrace();
      }
   }

   public void IllI1l1l1(File var1) throws IOException {
      if (var1 != null && var1.exists() && var1.isFile()) {
         try (FileInputStream var2 = new FileInputStream(var1)) {
            this.MotorClaudeRotationConfig("[DeepLearning] Loading V22 rotation model from: " + var1.getPath());
            this.l1lll11l1l(var2);
         }
      } else {
         throw new IOException("Model file not found");
      }
   }

   private boolean I1lI1lll1ll11Il(String var1) {
      return "joint_nonuniform_codebook_residual_rotation_policy_v22".equals(var1)
         || "joint_nonuniform_codebook_residual_rotation_policy_v22_1".equals(var1)
         || "joint_nonuniform_codebook_class_conditioned_residual_rotation_policy_v22_2".equals(var1);
   }

   private void MotorClaudeRotationConfig(String var1) {
      if (this.ll1lIllIIIl1I1()) {
         System.out.println(var1);
      }
   }

   private void l11ll11l1Il11l1IIII1II() {
      while (this.llIlI11I1I1lIl1IlIII1lII.size() > this.llI1lIII1lIIIl1) {
         this.llIlI11I1I1lIl1IlIII1lII.removeFirst();
      }
   }

   private float[] IIl1IlII1III1IIl1IIl(float[] var1) {
      return new float[]{
         this.clamp(
            var1[0] * this.l1lII1I1IIIIIlllIll1lI.I1Il1I1lIl11,
            this.l1lII1I1IIIIIlllIll1lI.lIlII1lIl1IIIl1l,
            this.l1lII1I1IIIIIlllIll1lI.IlI1lII1I1Illl11llII1l1l111l
         ),
         this.clamp(
            var1[1] * this.l1lII1I1IIIIIlllIll1lI.I1Il1I1lIl11,
            this.l1lII1I1IIIIIlllIll1lI.lIlII1lIl1IIIl1l,
            this.l1lII1I1IIIIIlllIll1lI.IlI1lII1I1Illl11llII1l1l111l
         )
      };
   }

   public int Ill1IIlI1lIlIIIl111l() {
      return this.Il11lI1lI1IIIII11I1();
   }

   private float[] IIIlll111l111(float[] var1) {
      float[] var2 = new float[var1.length];

      for (int var3 = 0; var3 < var1.length; var3++) {
         float var4 = var1[var3];
         var2[var3] = 0.5F * var4 * (1.0F + (float)Math.tanh(Math.sqrt(0.6366197723675814) * (var4 + 0.044715F * var4 * var4 * var4)));
      }

      return var2;
   }

   private llIl1I1l1Il1IlIlI.l1I1IlllIlI lI1lIIlIIll1(JsonObject var1) {
      return new llIl1I1l1Il1IlIlI.l1I1IlllIlI(
         this.Ill111IlI11l(this.lI1IlIl1I11II111l11l(var1, "mean")), this.Ill111IlI11l(this.lI1IlIl1I11II111l11l(var1, "std"))
      );
   }

   private boolean I11IIllll1l1IllII1l(String var1) {
      if (var1 == null) {
         return false;
      }

      for (int var2 = 0; var2 < var1.length(); var2++) {
         char var3 = var1.charAt(var2);
         if (var3 != '\ufeff' && !Character.isWhitespace(var3)) {
            return var3 == '{';
         }
      }

      return false;
   }

   private float[] IllI1l1l1(float[][] var1) {
      if (var1 != null && this.l1lII1I1IIIIIlllIll1lI != null && this.l1lII1I1IIIIIlllIll1lI.lllI1l1lIlIIIl1IIl11lIlIIl111 != null) {
         float[][] var2 = new float[var1.length][];

         for (int var3 = 0; var3 < var1.length; var3++) {
            var2[var3] = this.II1Il11l111II11IIl(var1[var3], this.l1lII1I1IIIIIlllIll1lI.lllI1l1lIlIIIl1IIl11lIlIIl111);
         }

         for (int var8 = 0; var8 < this.l1lII1I1IIIIIlllIll1lI.l1l1IIIIl1IIllIIIlI; var8++) {
            llIl1I1l1Il1IlIlI.IllI1l1l1 var4 = this.l1lII1I1IIIIIlllIll1lI.llII1llIIl[var8];
            float[] var5 = new float[this.l1lII1I1IIIIIlllIll1lI.IlIIl1Ill1II11l1];
            float[][] var6 = new float[var1.length][this.l1lII1I1IIIIIlllIll1lI.IlIIl1Ill1II11l1];

            for (int var7 = 0; var7 < var1.length; var7++) {
               var5 = this.II1Il11l111II11IIl(var2[var7], var5, var4, this.l1lII1I1IIIIIlllIll1lI.IlIIl1Ill1II11l1);
               var6[var7] = (float[])var5.clone();
            }

            var2 = var6;
         }

         float[] var9 = var2[var2.length - 1];
         float[] var10 = this.IIIlll111l111(
            this.II1Il11l111II11IIl(
               var9,
               this.l1lII1I1IIIIIlllIll1lI.l1I1III11l11III1lII1ll1II1l.lll1ll1l11l1lIll1l11IlIIl,
               this.l1lII1I1IIIIIlllIll1lI.l1I1III11l11III1lII1ll1II1l.llIl1lllIlII1IIIII
            )
         );
         return this.IIIlll111l111(
            this.II1Il11l111II11IIl(
               var10,
               this.l1lII1I1IIIIIlllIll1lI.IIIIlII11llIIIlIlIl.lll1ll1l11l1lIll1l11IlIIl,
               this.l1lII1I1IIIIIlllIll1lI.IIIIlII11llIIIlIlIl.llIl1lllIlII1IIIII
            )
         );
      } else {
         return null;
      }
   }

   private float[] II1Il11l111II11IIl(float[] var1, float var2) {
      if (var1 != null && var1.length != 0) {
         float var3 = Math.max(0.05F, var2);
         float var4 = -Float.MAX_VALUE;

         for (float var8 : var1) {
            float var9 = var8 / var3;
            if (this.isFinite(var9)) {
               var4 = Math.max(var4, var9);
            }
         }

         if (!this.isFinite(var4)) {
            return null;
         }

         float var10 = 0.0F;
         float[] var11 = new float[var1.length];

         for (int var12 = 0; var12 < var1.length; var12++) {
            float var14 = (float)Math.exp(var1[var12] / var3 - var4);
            var11[var12] = var14;
            var10 += var14;
         }

         if (this.isFinite(var10) && !(var10 <= 0.0F)) {
            for (int var13 = 0; var13 < var11.length; var13++) {
               var11[var13] /= var10;
            }

            return var11;
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   public static final class I1lIIII1III1lIlIl1l {
      float III1lIl1lllI1lI1lllIl1I1I1Il;
      float III111I11l1l1lI1I1;
      float l1IIII1l1ll11l11l1I1l1l1llll1l;
      float lI1IIIl1IlII111ll1IlI1111I11;
      private static final int __avt = 0;

      private static int __aetherealVaultGate() {
         return 0;
      }
   }

   public static final class II1Il11l111II11IIl {
      final float[] lI11Il1lI1l;
      final float[] lllI11IllIlI1I111lIlI1Ill;
      final float[] Il1l111I111III11I1111ll1;
      final float l1l11II1IIIl1IlIlIll;
      private static final int __avt = 0;

      private II1Il11l111II11IIl(float[] var1, float[] var2, float[] var3, float var4) {
         this.lI11Il1lI1l = var1;
         this.lllI11IllIlI1I111lIlI1Ill = var2;
         this.Il1l111I111III11I1111ll1 = var3;
         this.l1l11II1IIIl1IlIlIll = var4;
      }

      private static int __aetherealVaultGate() {
         return 0;
      }
   }

   public static final class Animation {
      final float[] lI1I11IIII1l1IlI1Il1l11I;
      final float[] IIlIllII11IlIl1l1Il;
      final float I1Il1lll1II;
      private static final int __avt = 0;

      private static int __aetherealVaultGate() {
         return 0;
      }

      private Animation(float[] var1, float[] var2, float var3) {
         this.lI1I11IIII1l1IlI1Il1l11I = var1;
         this.IIlIllII11IlIl1l1Il = var2;
         this.I1Il1lll1II = var3;
      }
   }

   public static final class IllI1l1l1 {
      float[][] lIl1llIIlIlIlI111I;
      float[][] lI1lIIIIll1I1111l1;
      float[] II1IllIIlI;
      float[] l11llIIIIll;
      private static final int __avt = 0;

      private static int __aetherealVaultGate() {
         return 0;
      }
   }

   public static final class MojangApi {
      boolean enabled;
      float[] lIllI1IIIllIl1;
      private static final int __avt = 0;

      private static int __aetherealVaultGate() {
         return 0;
      }
   }

   public static final class l1I1IlllIlI {
      final float[] llIlI1lll1I1II111l1lII;
      final float[] IllII1ll1lIIIl1IllII;
      private static final int __avt = 0;

      private static int __aetherealVaultGate() {
         return 0;
      }

      private l1I1IlllIlI(float[] var1, float[] var2) {
         this.llIlI1lll1I1II111l1lII = var1;
         this.IllII1ll1lIIIl1IllII = var2;
      }
   }

   public static final class l1IIl11lI {
      private final float II11l1IIIll1lIIllI111l1II;
      private final float lIll1111l1l1llll111llIIll;
      private final float ll1l1II1Illl;
      private final float IIIl1IIll;
      private final float l1l11IIll1I111;
      private final float llIllllIlI1l1lllI1II1Illl;
      private final float IIIlIIIll1IlI1lI1ll1;
      private final float IlllIII1l1II11II1ll1I1IIlI1I;
      private final float IIIIl1l1lI1IlI1l1III1Il;
      private final float I1111lI1l1lI11lIllIl1l1I11I;
      private final float II1l1II1111Il1Il;
      private final float lIII1Ill1III11IIll1IllI1ll1lII;
      private final float llIIl111I11llI1II11l11l1II1ll;
      private final float IIIlI1ll1Illl1ll1I1I1I;
      private final float IIIIIlIIIIl;
      private final float l1Il1l1lllllll1I1III1Il1I1;
      private final float l1lII111lIIIl1IIlllI;
      private final float II11l11l1IllIlllI;
      private final float lII1IIl1I1Ill1l1l11llI11;
      private static final int __avt = 23070;

      private l1IIl11lI(
         float var1,
         float var2,
         float var3,
         float var4,
         float var5,
         float var6,
         float var7,
         float var8,
         float var9,
         float var10,
         float var11,
         float var12,
         float var13
      ) {
         this(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var12, var13, var12, var13, 0.0F, 0.0F);
      }

      public float[] IlIlll1lIlllI() {
         return new float[]{this.II11l1IIIll1lIIllI111l1II, this.lIll1111l1l1llll111llIIll};
      }

      public float l1IllII11IlIlI1I1l1IIl1I1ll1() {
         if (__avt == 23070) {
            return this.lIll1111l1l1llll111llIIll;
         } else {
            throw new IllegalStateException();
         }
      }

      public float Il1lI11111I1IIIl1I1lI111I1l() {
         return this.lII1IIl1I1Ill1l1l11llI11;
      }

      public float III1llIII1IIllI11Ill1llll1() {
         return this.lIII1Ill1III11IIll1IllI1ll1lII;
      }

      public float lIl111ll1l111lIIlIlI1I1() {
         return this.l1lII111lIIIl1IIlllI;
      }

      public llIl1I1l1Il1IlIlI.l1IIl11lI II1Il11l111II11IIl(
         float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, float var10
      ) {
         return new llIl1I1l1Il1IlIlI.l1IIl11lI(
            var1,
            var2,
            var1 - var3,
            var2 - var4,
            this.l1l11IIll1I111,
            this.llIllllIlI1l1lllI1II1Illl,
            this.IIIlIIIll1IlI1lI1ll1,
            this.IlllIII1l1II11II1ll1I1IIlI1I,
            this.IIIIl1l1lI1IlI1l1III1Il,
            this.I1111lI1l1lI11lIllIl1l1I11I,
            this.II1l1II1111Il1Il,
            this.lIII1Ill1III11IIll1IllI1ll1lII,
            this.llIIl111I11llI1II11l11l1II1ll,
            var5,
            var6,
            var7,
            var8,
            var9,
            var10
         );
      }

      public float I1IlI1I11I1() {
         return this.IIIlIIIll1IlI1lI1ll1;
      }

      public float I1Il1l1l111II11Illlll11lIIIIl() {
         if (__avt == 23070) {
            return this.II11l1IIIll1lIIllI111l1II;
         } else {
            throw new IllegalStateException();
         }
      }

      public float IlIIIIllll1l1() {
         return this.l1Il1l1lllllll1I1III1Il1I1;
      }

      public float I1Il1l1IIIlllI1() {
         return this.l1l11IIll1I111;
      }

      public float l11I1I11lI1IIl1lll() {
         return Math.abs(this.lIll1111l1l1llll111llIIll);
      }

      public llIl1I1l1Il1IlIlI.l1IIl11lI Ijl1lI(float var1, float var2, float var3, float var4) {
         return null;
      }

      public float lI1lIIIlII1I() {
         return this.IIIIIlIIIIl;
      }

      public float llI1l1I1IIlIII() {
         return this.llIIl111I11llI1II11l11l1II1ll;
      }

      public float lIlI1111111ll111l1lllIIlIII() {
         return this.II11l11l1IllIlllI;
      }

      public float l1I111I1IIIlI() {
         return this.I1111lI1l1lI11lIllIl1l1I11I;
      }

      public float l11IlI1lI1llIll() {
         return this.II1l1II1111Il1Il;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public float IlllIl1l1I1II1ll11II() {
         return this.llIllllIlI1l1lllI1II1Illl;
      }

      private l1IIl11lI(
         float var1,
         float var2,
         float var3,
         float var4,
         float var5,
         float var6,
         float var7,
         float var8,
         float var9,
         float var10,
         float var11,
         float var12,
         float var13,
         float var14,
         float var15,
         float var16,
         float var17,
         float var18,
         float var19
      ) {
         this.II11l1IIIll1lIIllI111l1II = var1;
         this.lIll1111l1l1llll111llIIll = var2;
         this.ll1l1II1Illl = var3;
         this.IIIl1IIll = var4;
         this.l1l11IIll1I111 = var5;
         this.llIllllIlI1l1lllI1II1Illl = var6;
         this.IIIlIIIll1IlI1lI1ll1 = var7;
         this.IlllIII1l1II11II1ll1I1IIlI1I = var8;
         this.IIIIl1l1lI1IlI1l1III1Il = var9;
         this.I1111lI1l1lI11lIllIl1l1I11I = var10;
         this.II1l1II1111Il1Il = var11;
         this.lIII1Ill1III11IIll1IllI1ll1lII = var12;
         this.llIIl111I11llI1II11l11l1II1ll = var13;
         this.IIIlI1ll1Illl1ll1I1I1I = var14;
         this.IIIIIlIIIIl = var15;
         this.l1Il1l1lllllll1I1III1Il1I1 = var16;
         this.l1lII111lIIIl1IIlllI = var17;
         this.II11l11l1IllIlllI = var18;
         this.lII1IIl1I1Ill1l1l11llI11 = var19;
      }

      public float II1II111lII11IlIl111IIII1II() {
         return Math.abs(this.II11l1IIIll1lIIllI111l1II);
      }

      public float l1IIllI11l111IlI1II11lIl11II() {
         return this.IIIIl1l1lI1IlI1l1III1Il;
      }

      public llIl1I1l1Il1IlIlI.l1IIl11lI I1l1llll1llIlIl1II11II(float var1, float var2, float var3, float var4) {
         return new llIl1I1l1Il1IlIlI.l1IIl11lI(
            var1,
            var2,
            var1 - var3,
            var2 - var4,
            this.l1l11IIll1I111,
            this.llIllllIlI1l1lllI1II1Illl,
            this.IIIlIIIll1IlI1lI1ll1,
            this.IlllIII1l1II11II1ll1I1IIlI1I,
            this.IIIIl1l1lI1IlI1l1III1Il,
            this.I1111lI1l1lI11lIllIl1l1I11I,
            this.II1l1II1111Il1Il,
            this.lIII1Ill1III11IIll1IllI1ll1lII,
            this.llIIl111I11llI1II11l11l1II1ll,
            this.IIIlI1ll1Illl1ll1I1I1I,
            this.IIIIIlIIIIl,
            this.l1Il1l1lllllll1I1III1Il1I1,
            this.l1lII111lIIIl1IIlllI,
            this.II11l11l1IllIlllI,
            this.lII1IIl1I1Ill1l1l11llI11
         );
      }

      public float Il1I1lll1Il11IIl1() {
         return this.IIIl1IIll;
      }

      public float IIll111ll11llI11Il11lII1lIl() {
         return this.IlllIII1l1II11II1ll1I1IIlI1I;
      }

      public float IlIllll11l1l1llIll() {
         return this.ll1l1II1Illl;
      }

      public float lIIllllIllIIl11IlIlI() {
         return this.IIIlI1ll1Illl1ll1I1I1I;
      }
   }

   public static final class l1lll11l1l {
      final float[][] lll1ll1l11l1lIll1l11IlIIl;
      final float[] llIl1lllIlII1IIIII;
      private static final int __avt = 0;

      private static int __aetherealVaultGate() {
         return 0;
      }

      private l1lll11l1l(float[][] var1, float[] var2) {
         this.lll1ll1l11l1lIll1l11IlIIl = var1;
         this.llIl1lllIlII1IIIII = var2;
      }
   }

   public static final class lIIl11l111lIIl1ll {
      String l1111I11II1I1lI1llI1;
      String I11IllIll1l1111111lI;
      int Illll1Illl1lll111II1lIIl;
      int llI1lIII1lIIIl1;
      int I11llI1l11ll;
      int lI1llII1lI1l1IIlIIIlIll1I111I;
      int IlIIl1Ill1II11l1;
      int l1l1IIIIl1IIllIIIlI;
      int llI1IllI1l1IIl1I111I;
      int II1IIllIlIl1IlIll;
      float l1IlI11IIIlIlIll1I1IllII;
      String ll1ll1l11I11lIl1I1lll;
      int llIII1Il1l1l11lI1IlIIllII1;
      float I1Il1I1lIl11;
      float lIlII1lIl1IIIl1l;
      float IlI1lII1I1Illl11llII1l1l111l;
      boolean II1lI11IIllIIIlII11Il11;
      String[] IIlIII1I1Il1I111IlIl1lII;
      String[] IIl11l1III1l1IIl1lIIlI1III1;
      float IlllI1lll11lIl;
      float I1l1I1II11IIl1lIll1I1II1lIIl;
      llIl1I1l1Il1IlIlI.l1I1IlllIlI lllI1l1lIlIIIl1IIl11lIlIIl111;
      llIl1I1l1Il1IlIlI.IllI1l1l1[] llII1llIIl;
      llIl1I1l1Il1IlIlI.l1lll11l1l l1I1III11l11III1lII1ll1II1l;
      llIl1I1l1Il1IlIlI.l1lll11l1l IIIIlII11llIIIlIlIl;
      llIl1I1l1Il1IlIlI.l1lll11l1l IIl1l1IlII11lI1;
      llIl1I1l1Il1IlIlI.l1lll11l1l lIl11II11lIIlll1I1lllIlIIIlII;
      float[][] III1lIll1Il1;
      float[][] l1IIIlIl11lII11111lIll1;
      float[] llllIl111l11llllll1Il11II;
      llIl1I1l1Il1IlIlI.MojangApi l1I11I1Il1l1IlIll11;
      llIl1I1l1Il1IlIlI.I1lIIII1III1lIlIl1l II11lIIIIlIIIlI;
      private static final int __avt = 0;

      private static int __aetherealVaultGate() {
         return 0;
      }
   }
}
