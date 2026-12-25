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

public final class I1llll1l111IlI11l11IIIl1I1I11I {
   public static final String llIll1l1l1lIl1I1I1llIl1l1 = "neuraim_java_contract_tandem_v1";
   public static final String lIl1IllII111l111IIIllllll1l1 = "neuraim_contract_tandem_v1.json";
   private static final int IIIl11Illl1l11III1 = 2;
   private static final int lI111Il1l1Il = 6;
   private static final int l1ll11ll1III1l1llI = 14;
   private static final int l1llI11IIllII1l1IlII = 6;
   private static final int lllIIllllllIIlI1I1 = 5;
   private static final float l1l1IIIl11III1lI1IlIIIl111llI = 50.0F;
   private final int l11llI1lI;
   private final int IIl11ll1llll1ll1lll1;
   private final int I1lllllI1Il11I11I1;
   private final int lIIl111I1llI1IIlIl1l1;
   private final int II11llI1lllIII11llIIllIIIIl;
   private final int IlI1lI111lIIlI11;
   private final int I11I1lI1I1;
   private final int I1l1I1Il;
   private final int ll1I1Il1l1lIl1I111l1I1lI1;
   private final int II11IlIll1lIlI1I1lI;
   private final int IIII1l11II1lIlII1l;
   private final int IlI11I11llII1IIl11IlllI;
   private final int llIIl1111l;
   private final float lIl11I1lIl1I1I1lIll11111I1l;
   private final float l1lllI1I1I1l11;
   private final float l1ll1IllIIIIIl;
   private final int[] lIlIlll1I1IIl1III1;
   private final int[] llIIll111IllII1I;
   private final float[] l11llll1II1IIl111l11I;
   private final float[] llIIllI1I1lI1IllII1I;
   private final float[] IIIIllll11II1l1l1l11l1;
   private final float[] IlIlIl1I1lIlIII1111I;
   private final float[] l1IllI111l1ll1l;
   private final float[] I1l1lI1lIl11II1Il;
   private final float[][][] I1l1lll1llll1IlI;
   private final float[][][] I1IllI1lllIlIIIIllI11II111l;
   private final float[][] llIllI1IIIIlll1lIlI1l11I;
   private final float[][] l1I1ll11Ill11I1II1I1Il;
   private final float[] lIIIlIlI1IIII1Ill1llI1Il;
   private final float[] I1IIl1llll11lll;
   private final float[][] IllII11lII1I1ll1ll1l1II1Ill;
   private final float[][] lI1IIIlI1I1IIIl11lll1111lll11;
   private final float[][] I1IIlIlllIlIlllI1lII111lIl11I;
   private final float[] IlIII1lI1IIIll1IllI1IIIl;
   private final float[] l1I111llIlI11l;
   private final float[] lll1I1llIl1l1lIIl1lI1;
   private final float[][][] lII11l1lIlIl1ll1I1II1IlllIIlll;
   private final float[][][] I111llIlIlllII1l11llIlIl;
   private final float[][] IlIll11ll1I1Ill;
   private final float[][] lIIllII1ll;
   private final float[][] l1I11l11Il11III1III1;
   private final float[][] lI1I1l111IlIlII1Il;
   private final float[][] lll1l11IIIIIIllI;
   private final float[][] l1lllII1lIllII1IllIl;
   private final float[][] Il1Il1I1lllI1ll1lI1;
   private final float[][] lIIl1IIl1;
   private final float[][] ll1lIII1I1I1I11I111l1I1ll;
   private final float[] lIIl11II1lllIII1Il;
   private final float[] IIlIlIIIl111IIllIl1IllI111;
   private final float[] lI1I1llI1I1IIlIIII1Illll1lI1l1;
   private final float[] I1111ll111l1;
   private final float[] IlI1Il1I1llIlI;
   private final float[] ll1Il1IIIl1lI;
   private final float[] llIII1l1I1llIIllI;
   private final float[] II11llIlllllI1l1lllI11l1IlI;
   private final float[] III1llIIlI11I1IIIl11l1l11l11;
   private static final int __avt = 23070;

   private static void IllI1l1l1(boolean var0, String var1) {
      if (!var0) {
         throw new IllegalArgumentException(var1);
      }
   }

   private static JsonObject I1l11IIlIIIll1l1lI1II(JsonObject var0, String var1) {
      JsonElement var2 = var0.get(var1);
      IllI1l1l1(var2 != null && var2.isJsonObject(), "missing object " + var1);
      return var2.getAsJsonObject();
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

   public int lllIl11IIIlIIlI1() {
      return this.IIl11ll1llll1ll1lll1;
   }

   private static void II1Il11l111II11IIl(float[][] var0, int[] var1) {
      for (int var2 = 0; var2 < 2; var2++) {
         float var3 = var0[var2][0];
         float var4 = var0[var2][1];
         float var5 = Math.signum(var1[var2]);
         boolean var6 = var5 != 0.0F;
         boolean var7 = var6 && var0[var2][4] != 0.0F && var5 != var0[var2][4];
         float var8 = var1[var2] - var3;
         float var9 = var6 ? var0[var2][2] + 1.0F : 0.0F;
         float var10 = var7 ? 0.0F : Math.min(50.0F, var0[var2][3] + 1.0F);
         boolean var11 = var0[var2][4] == 0.0F || var5 != var0[var2][4];
         float var12 = !var6 ? 0.0F : (var11 ? Math.abs(var1[var2]) : Math.max(var0[var2][5], Math.abs(var1[var2])));
         var0[var2][0] = var1[var2];
         var0[var2][1] = var8;
         var0[var2][2] = var9;
         var0[var2][3] = var10;
         if (var6) {
            var0[var2][4] = var5;
         }

         var0[var2][5] = var12;
         if (!Float.isFinite(var4)) {
            throw new IllegalStateException("invalid motor state");
         }
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private static float[] lI1IlIl1I11II111l11l(float[] var0) {
      for (int var1 = 0; var1 < var0.length; var1++) {
         var0[var1] *= CaptchaLogger(var0[var1]);
      }

      return var0;
   }

   public int l1IIlIIl1III11I() {
      return this.l11llI1lI;
   }

   private static JsonArray lIIl11l111lIIl1ll(JsonObject var0, String var1) {
      JsonElement var2 = var0.get(var1);
      IllI1l1l1(var2 != null && var2.isJsonArray(), "missing array " + var1);
      return var2.getAsJsonArray();
   }

   private static float I1l1llll1llIlIl1II11II(JsonObject var0, String var1) {
      JsonElement var2 = var0.get(var1);
      IllI1l1l1(var2 != null && var2.isJsonPrimitive(), "missing number " + var1);
      float var3 = var2.getAsFloat();
      IllI1l1l1(Float.isFinite(var3), "non-finite " + var1);
      return var3;
   }

   public static I1llll1l111IlI11l11IIIl1I1I11I JsonFileUtils(Path var0) throws IOException {
      if (__avt == 23070) {
         try (BufferedReader var1 = Files.newBufferedReader(var0, StandardCharsets.UTF_8)) {
            return lIIl11l111lIIl1ll(var1);
         }
      } else {
         throw new IllegalStateException();
      }
   }

   public I1llll1l111IlI11l11IIIl1I1I11I.II1Il11l111II11IIl II1Il11l111II11IIl(I1llll1l111IlI11l11IIIl1I1I11I.IllI1l1l1 var1, float[][] var2, float[] var3) {
      IllI1l1l1(var1 != null, "session is required");
      this.I1l11IIlIIIll1l1lI1II(var2);
      IllI1l1l1(var3 != null && var3.length == this.I1l1I1Il, "noise width mismatch");
      I1llll1l111IlI11l11IIIl1I1I11I.l1I1IlllIlI var4 = this.II1Il11l111II11IIl(var2, var3);
      float[] var5 = this.II1Il11l111II11IIl(var4);
      float[] var6 = (float[])var4.IlIlIIlIlIl1ll1lllllIll1I.clone();
      float[] var7 = (float[])var4.I11IlllI11Ill11I1IlII11.clone();
      int[][] var8 = new int[this.IIl11ll1llll1ll1lll1][2];

      for (int var9 = 0; var9 < this.IIl11ll1llll1ll1lll1; var9++) {
         float[] var10 = this.II1Il11l111II11IIl(var1, var4, var5, var6, var7, var9);
         var1.IlllI111l1lIIll1I = II1Il11l111II11IIl(
            var10,
            var1.IlllI111l1lIIll1I,
            this.l1lllII1lIllII1IllIl,
            this.Il1Il1I1lllI1ll1lI1,
            this.ll1Il1IIIl1lI,
            this.llIII1l1I1llIIllI,
            this.ll1I1Il1l1lIl1I111l1I1lI1
         );
         float[] var11 = II1Il11l111II11IIl(this.lIIl1IIl1, this.II11llIlllllI1l1lllI11l1IlI, var1.IlllI111l1lIIll1I);
         float[] var12 = II1Il11l111II11IIl(this.ll1lIII1I1I1I11I111l1I1ll, this.III1llIIlI11I1IIIl11l1l11l11, var1.IlllI111l1lIIll1I);

         for (int var13 = 0; var13 < 2; var13++) {
            int var14 = l1I1IlllIlI(var11, var13 * 5, 5);
            int var15 = II1Il11l111II11IIl(var12, var13 * this.IlI11I11llII1IIl11IlllI * 3, this.IlI11I11llII1IIl11IlllI, 3);
            float var16 = ConfigManager(var12[var13 * this.IlI11I11llII1IIl11IlllI * 3 + var15 * 3 + 1]);
            var16 = Math.min(var16, (float)Math.log(this.llIIl1111l));
            int var17 = IllI1l1l1(IIlIlll11I1III1IIlIl111111ll(Math.exp(var16)), 1, this.llIIl1111l);
            var8[var9][var13] = IllI1l1l1(var14, var1.l1IlII1ll1l11lII111l11Illll[var13][4]) * var17;
         }

         II1Il11l111II11IIl(var1.l1IlII1ll1l11lII111l11Illll, var8[var9]);

         for (int var18 = 0; var18 < 2; var18++) {
            var6[var18] -= var8[var9][var18];
            var7[var18] = var4.II1I1lllIIl1 && var9 <= var4.l11I1III11lIl11 ? var7[var18] - var8[var9][var18] : 0.0F;
         }
      }

      return new I1llll1l111IlI11l11IIIl1I1I11I.II1Il11l111II11IIl(var4, var8);
   }

   private float[] II1Il11l111II11IIl(
      I1llll1l111IlI11l11IIIl1I1I11I.IllI1l1l1 var1, I1llll1l111IlI11l11IIIl1I1I11I.l1I1IlllIlI var2, float[] var3, float[] var4, float[] var5, int var6
   ) {
      float[] var7 = new float[]{this.l1lllI1I1I1l11, this.l1ll1IllIIIIIl};
      float[] var8 = new float[2];
      float[] var9 = new float[2];
      float[] var10 = new float[2];

      for (int var11 = 0; var11 < 2; var11++) {
         var8[var11] = var1.l1IlII1ll1l11lII111l11Illll[var11][0] / var7[var11];
         var9[var11] = var4[var11] / (var7[var11] * this.IIl11ll1llll1ll1lll1);
         var10[var11] = var5[var11] / (var7[var11] * this.IIl11ll1llll1ll1lll1);
      }

      float var13 = (float)(this.IIl11ll1llll1ll1lll1 - var6) / this.IIl11ll1llll1ll1lll1;
      float var12 = Math.max(0.0F, Math.min(this.IIl11ll1llll1ll1lll1, var2.l11I1III11lIl11 - var6 + 1.0F)) / this.IIl11ll1llll1ll1lll1;
      return lIIl11l111lIIl1ll(
         var8, this.Ill111IlI11l(var1.l1IlII1ll1l11lII111l11Illll), var9, var10, new float[]{var13, var12, var2.II1I1lllIIl1 ? 1.0F : 0.0F}, var3
      );
   }

   private static int IllI1l1l1(int var0, float var1) {
      int var2 = var1 == 0.0F ? 1 : (var1 > 0.0F ? 1 : -1);

      return switch (var0) {
         case 1 -> var2;
         case 2 -> -var2;
         case 3 -> 1;
         case 4 -> -1;
         default -> 0;
      };
   }

   public static I1llll1l111IlI11l11IIIl1I1I11I lIIIlI1III1(InputStream var0) throws IOException {
      if (__avt == 23070) {
         try (InputStreamReader var1 = new InputStreamReader(var0, StandardCharsets.UTF_8)) {
            return lIIl11l111lIIl1ll(var1);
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
         IllI1l1l1(var7.size() == var3, var1 + " columns mismatch");

         for (int var8 = 0; var8 < var3; var8++) {
            var5[var6][var8] = var7.get(var8).getAsFloat();
         }
      }

      return var5;
   }

   private float[] l1IIIIl1lII1IlIIIll1(float[] var1) {
      float[] var2 = new float[]{
         this.l1lllI1I1I1l11,
         this.l1ll1IllIIIIIl,
         this.l1lllI1I1I1l11,
         this.l1ll1IllIIIIIl,
         this.l1lllI1I1I1l11,
         this.l1ll1IllIIIIIl,
         50.0F,
         50.0F,
         50.0F,
         50.0F,
         1.0F,
         1.0F,
         this.l1lllI1I1I1l11,
         this.l1ll1IllIIIIIl
      };
      float[] var3 = new float[14];

      for (int var4 = 0; var4 < var3.length; var4++) {
         var3[var4] = var1[this.llIIll111IllII1I[var4]] / var2[var4];
      }

      return var3;
   }

   private static int IllI1l1l1(int var0, int var1, int var2) {
      return Math.max(var1, Math.min(var2, var0));
   }

   private static float CaptchaLogger(float var0) {
      return (float)(1.0 / (1.0 + Math.exp(-var0)));
   }

   private static float ConfigManager(float var0) {
      return var0 > 20.0F ? var0 : (float)Math.log1p(Math.exp(var0));
   }

   private void I1l11IIlIIIll1l1lI1II(float[][] var1) {
      IllI1l1l1(var1 != null && var1.length == this.l11llI1lI, "history tick count mismatch");

      for (float[] var5 : var1) {
         IllI1l1l1(var5 != null && var5.length == this.I1lllllI1Il11I11I1, "history feature width mismatch");

         for (float var9 : var5) {
            IllI1l1l1(Float.isFinite(var9), "non-finite history feature");
         }
      }
   }

   private static int II1Il11l111II11IIl(float[] var0, int var1, int var2, int var3) {
      int var4 = 0;

      for (int var5 = 1; var5 < var2; var5++) {
         if (var0[var1 + var5 * var3] > var0[var1 + var4 * var3]) {
            var4 = var5;
         }
      }

      return var4;
   }

   public I1llll1l111IlI11l11IIIl1I1I11I.II1Il11l111II11IIl II1Il11l111II11IIl(I1llll1l111IlI11l11IIIl1I1I11I.IllI1l1l1 var1, float[][] var2, Random var3) {
      IllI1l1l1(var3 != null, "random is required");
      return this.II1Il11l111II11IIl(var1, var2, new float[]{(float)var3.nextGaussian(), (float)var3.nextGaussian()});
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
            if (var1[var11][var4[var9]] != 0.0F) {
               var10 = Math.signum(var1[var11][var4[var9]]);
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

   private I1llll1l111IlI11l11IIIl1I1I11I.l1I1IlllIlI II1Il11l111II11IIl(float[][] var1, float[] var2) {
      float[][] var3 = new float[this.IlI1lI111lIIlI11][this.II11llI1lllIII11llIIllIIIIl];

      for (float[] var7 : var1) {
         float[] var8 = new float[this.lIIl111I1llI1IIlIl1l1];

         for (int var9 = 0; var9 < this.lIIl111I1llI1IIlIl1l1; var9++) {
            var8[var9] = (var7[this.lIlIlll1I1IIl1III1[var9]] - this.l11llll1II1IIl111l11I[var9]) / this.llIIllI1I1lI1IllII1I[var9];
         }

         for (int var22 = 0; var22 < this.IlI1lI111lIIlI11; var22++) {
            var3[var22] = II1Il11l111II11IIl(
               var8,
               var3[var22],
               this.I1l1lll1llll1IlI[var22],
               this.I1IllI1lllIlIIIIllI11II111l[var22],
               this.llIllI1IIIIlll1lIlI1l11I[var22],
               this.l1I1ll11Ill11I1II1I1Il[var22],
               this.II11llI1lllIII11llIIllIIIIl
            );
            var8 = var3[var22];
         }
      }

      float[] var17 = lI1IlIl1I11II111l11l(
         II1Il11l111II11IIl(
            this.IllII11lII1I1ll1ll1l1II1Ill,
            this.IlIII1lI1IIIll1IllI1IIIl,
            l1I1IlllIlI(var3[this.IlI1lI111lIIlI11 - 1], this.lIIIlIlI1IIII1Ill1llI1Il, this.I1IIl1llll11lll)
         )
      );
      int var18 = l1I1IlllIlI(II1Il11l111II11IIl(this.lI1IIIlI1I1IIIl11lll1111lll11, this.l1I111llIlI11l, var17), 0, 5);
      float[] var19 = II1Il11l111II11IIl(this.I1IIlIlllIlIlllI1lII111lIl11I, this.lll1I1llIl1l1lIIl1lI1, var17);
      int var20 = 7 + 6 * this.I1l1I1Il + 6;
      int var21 = var18 * this.I11I1lI1I1 * var20;
      int var23 = 0;
      float var10 = -Float.MAX_VALUE;

      for (int var11 = 0; var11 < this.I11I1lI1I1; var11++) {
         float var12 = var19[var21 + var11 * var20];
         if (var12 > var10) {
            var10 = var12;
            var23 = var11;
         }
      }

      int var24 = var21 + var23 * var20;
      float[] var25 = new float[6];

      for (int var13 = 0; var13 < 6; var13++) {
         float var14 = var19[var24 + 1 + var13];

         for (int var15 = 0; var15 < this.I1l1I1Il; var15++) {
            float var16 = 0.9F * (float)Math.tanh(var19[var24 + 1 + 6 + var13 * this.I1l1I1Il + var15]);
            var14 += this.lIl11I1lIl1I1I1lIll11111I1l * var16 * var2[var15];
         }

         float var27 = var14 * this.IlIlIl1I1lIlIII1111I[var13] + this.IIIIllll11II1l1l1l11l1[var13];
         var27 = Math.max(this.l1IllI111l1ll1l[var13], Math.min(this.I1l1lI1lIl11II1Il[var13], var27));
         var25[var13] = IIlIlll11I1III1IIlIl111111ll(Math.copySign(Math.expm1(Math.abs(var27)), var27));
      }

      boolean var26 = var18 != this.IIl11ll1llll1ll1lll1;
      return new I1llll1l111IlI11l11IIIl1I1I11I.l1I1IlllIlI(
         var18, var23, var26, new float[]{var25[0], var25[1]}, new float[]{var25[2], var25[3]}, var26 ? new float[]{var25[4], var25[5]} : new float[2]
      );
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

   private static I1llll1l111IlI11l11IIIl1I1I11I lIIl11l111lIIl1ll(Reader var0) throws IOException {
      try {
         JsonObject var1 = (JsonObject)new Gson().fromJson(var0, JsonObject.class);
         IllI1l1l1(var1 != null, "empty model JSON");
         return new I1llll1l111IlI11l11IIIl1I1I11I(var1);
      } catch (RuntimeException var2) {
         throw new IOException("invalid Neuraim contract model: " + var2.getMessage(), var2);
      }
   }

   public static I1llll1l111IlI11l11IIIl1I1I11I lIl1llI11IlII1Il() {
      for (Path var1 : List.of(
         Path.of("models", "neuraim_contract_tandem_v1.json"),
         Path.of("run", "models", "neuraim_contract_tandem_v1.json"),
         Path.of("neuraim_contract_tandem_v1.json"),
         Path.of("..", "models", "neuraim_contract_tandem_v1.json")
      )) {
         if (Files.isRegularFile(var1)) {
            try {
               I1llll1l111IlI11l11IIIl1I1I11I var2 = JsonFileUtils(var1);
               System.out.println("[Neuraim] Loaded contract tandem " + var1.toAbsolutePath());
               return var2;
            } catch (IOException var4) {
               System.err.println("[Neuraim] Failed to load " + var1 + ": " + var4.getMessage());
            }
         }
      }

      InputStream var5 = l1l11lll1IIIlll11I1IIlI.lIIIIIll1IIlIllIIl11IlllI1ll("neuraim_contract_tandem_v1.json");
      if (var5 != null) {
         try {
            return lIIIlI1III1(var5);
         } catch (IOException var3) {
            System.err.println("[Neuraim] Bundled contract tandem is invalid: " + var3.getMessage());
         }
      }

      System.err.println("[Neuraim] neuraim_contract_tandem_v1.json not found; TestRotationModeV3 disabled");
      return null;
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

   private static int IIlIlll11I1III1IIlIl111111ll(double var0) {
      return !Double.isFinite(var0) ? 0 : (int)Math.rint(var0);
   }

   private static int SkullItemFilter(JsonObject var0, String var1) {
      return Math.round(I1l1llll1llIlIl1II11II(var0, var1));
   }

   public I1llll1l111IlI11l11IIIl1I1I11I.IllI1l1l1 MojangApi(float[][] var1) {
      this.I1l11IIlIIIll1l1lI1II(var1);
      float[][] var2 = new float[this.II11IlIll1lIlI1I1lI][this.ll1I1Il1l1lIl1I111l1I1lI1];

      for (float[] var6 : var1) {
         float[] var7 = this.l1IIIIl1lII1IlIIIll1(var6);

         for (int var8 = 0; var8 < this.II11IlIll1lIlI1I1lI; var8++) {
            var2[var8] = II1Il11l111II11IIl(
               var7,
               var2[var8],
               this.lII11l1lIlIl1ll1I1II1IlllIIlll[var8],
               this.I111llIlIlllII1l11llIlIl[var8],
               this.IlIll11ll1I1Ill[var8],
               this.lIIllII1ll[var8],
               this.ll1I1Il1l1lIl1I111l1I1lI1
            );
            var7 = var2[var8];
         }
      }

      float[][] var9 = this.Animation(var1);
      float[] var10 = l11IllI1I11(
         II1Il11l111II11IIl(this.l1I11l11Il11III1III1, this.lIIl11II1lllIII1Il, lIIl11l111lIIl1ll(var2[this.II11IlIll1lIlI1I1lI - 1], this.Ill111IlI11l(var9)))
      );
      return new I1llll1l111IlI11l11IIIl1I1I11I.IllI1l1l1(var10, var9);
   }

   private static float[] IllI1l1l1(JsonObject var0, String var1, int var2) {
      JsonArray var3 = lIIl11l111lIIl1ll(var0, var1);
      IllI1l1l1(var3.size() == var2, var1 + " length mismatch");
      float[] var4 = new float[var2];

      for (int var5 = 0; var5 < var2; var5++) {
         var4[var5] = var3.get(var5).getAsFloat();
      }

      return var4;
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

      for (int var18 = 0; var18 < var16.length; var18++) {
         var16[var18] = (var0[var18] - var3) * var14 * var1[var18] + var2[var18];
      }

      return var16;
   }

   public int I111Il1Il1I1Il11111() {
      return this.I1lllllI1Il11I11I1;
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

   private static String I1lIIII1III1lIlIl1l(JsonObject var0, String var1) {
      JsonElement var2 = var0.get(var1);
      IllI1l1l1(var2 != null && var2.isJsonPrimitive(), "missing string " + var1);
      return var2.getAsString();
   }

   private I1llll1l111IlI11l11IIIl1I1I11I(JsonObject var1) {
      IllI1l1l1("neuraim_java_contract_tandem_v1".equals(I1lIIII1III1lIlIl1l(var1, "format")), "unexpected contract model format");
      JsonObject var2 = I1l11IIlIIIll1l1lI1II(var1, "runtime");
      this.l11llI1lI = SkullItemFilter(var2, "history_ticks");
      this.IIl11ll1llll1ll1lll1 = SkullItemFilter(var2, "block_ticks");
      this.lIl11I1lIl1I1I1lIll11111I1l = I1l1llll1llIlIl1II11II(var2, "shared_noise_scale");
      IllI1l1l1(this.l11llI1lI == 20 && this.IIl11ll1llll1ll1lll1 == 4, "unsupported temporal contract");
      IllI1l1l1("argmax".equals(I1lIIII1III1lIlIl1l(var2, "hit_selection")), "hit mode mismatch");
      IllI1l1l1("argmax".equals(I1lIIII1III1lIlIl1l(var2, "component_selection")), "component mode mismatch");
      JsonObject var3 = I1l11IIlIIIll1l1lI1II(var1, "features");
      this.I1lllllI1Il11I11I1 = lIIl11l111lIIl1ll(var3, "raw_columns").size();
      this.lIIl111I1llI1IIlIl1l1 = lIIl11l111lIIl1ll(var3, "planner_columns").size();
      IllI1l1l1(this.I1lllllI1Il11I11I1 == 54 && this.lIIl111I1llI1IIlIl1l1 == 34, "feature width mismatch");
      this.lIlIlll1I1IIl1III1 = l1lll11l1l(var3, "planner_feature_indices", this.lIIl111I1llI1IIlIl1l1);
      this.llIIll111IllII1I = l1lll11l1l(var3, "motor_feature_indices", 14);
      JsonObject var4 = I1l11IIlIIIll1l1lI1II(var1, "planner");
      JsonObject var5 = I1l11IIlIIIll1l1lI1II(var4, "architecture");
      IllI1l1l1(SkullItemFilter(var5, "input_dim") == this.lIIl111I1llI1IIlIl1l1, "planner input mismatch");
      this.II11llI1lllIII11llIIllIIIIl = SkullItemFilter(var5, "hidden_dim");
      this.IlI1lI111lIIlI11 = SkullItemFilter(var5, "num_layers");
      this.I11I1lI1I1 = SkullItemFilter(var5, "mixture_components");
      this.I1l1I1Il = SkullItemFilter(var5, "residual_rank");
      IllI1l1l1(this.IlI1lI111lIIlI11 == 2 && this.I1l1I1Il == 2, "unsupported planner architecture");
      JsonObject var6 = I1l11IIlIIIll1l1lI1II(var4, "scales");
      this.l11llll1II1IIl111l11I = IllI1l1l1(var6, "feature_mean", this.lIIl111I1llI1IIlIl1l1);
      this.llIIllI1I1lI1IllII1I = IllI1l1l1(var6, "feature_scale", this.lIIl111I1llI1IIlIl1l1);
      this.IIIIllll11II1l1l1l11l1 = IllI1l1l1(var6, "contract_mean", 6);
      this.IlIlIl1I1lIlIII1111I = IllI1l1l1(var6, "contract_scale", 6);
      this.l1IllI111l1ll1l = IllI1l1l1(var6, "contract_min", 6);
      this.I1l1lI1lIl11II1Il = IllI1l1l1(var6, "contract_max", 6);
      JsonObject var7 = I1l11IIlIIIll1l1lI1II(var4, "weights");
      this.I1l1lll1llll1IlI = new float[this.IlI1lI111lIIlI11][][];
      this.I1IllI1lllIlIIIIllI11II111l = new float[this.IlI1lI111lIIlI11][][];
      this.llIllI1IIIIlll1lIlI1l11I = new float[this.IlI1lI111lIIlI11][];
      this.l1I1ll11Ill11I1II1I1Il = new float[this.IlI1lI111lIIlI11][];

      for (int var8 = 0; var8 < this.IlI1lI111lIIlI11; var8++) {
         int var9 = var8 == 0 ? this.lIIl111I1llI1IIlIl1l1 : this.II11llI1lllIII11llIIllIIIIl;
         this.I1l1lll1llll1IlI[var8] = II1Il11l111II11IIl(var7, "encoder.weight_ih_l" + var8, 3 * this.II11llI1lllIII11llIIllIIIIl, var9);
         this.I1IllI1lllIlIIIIllI11II111l[var8] = II1Il11l111II11IIl(
            var7, "encoder.weight_hh_l" + var8, 3 * this.II11llI1lllIII11llIIllIIIIl, this.II11llI1lllIII11llIIllIIIIl
         );
         this.llIllI1IIIIlll1lIlI1l11I[var8] = IllI1l1l1(var7, "encoder.bias_ih_l" + var8, 3 * this.II11llI1lllIII11llIIllIIIIl);
         this.l1I1ll11Ill11I1II1I1Il[var8] = IllI1l1l1(var7, "encoder.bias_hh_l" + var8, 3 * this.II11llI1lllIII11llIIllIIIIl);
      }

      this.lIIIlIlI1IIII1Ill1llI1Il = IllI1l1l1(var7, "context.0.weight", this.II11llI1lllIII11llIIllIIIIl);
      this.I1IIl1llll11lll = IllI1l1l1(var7, "context.0.bias", this.II11llI1lllIII11llIIllIIIIl);
      this.IllII11lII1I1ll1ll1l1II1Ill = II1Il11l111II11IIl(var7, "context.1.weight", this.II11llI1lllIII11llIIllIIIIl, this.II11llI1lllIII11llIIllIIIIl);
      this.IlIII1lI1IIIll1IllI1IIIl = IllI1l1l1(var7, "context.1.bias", this.II11llI1lllIII11llIIllIIIIl);
      this.lI1IIIlI1I1IIIl11lll1111lll11 = II1Il11l111II11IIl(var7, "hit_head.weight", 5, this.II11llI1lllIII11llIIllIIIIl);
      this.l1I111llIlI11l = IllI1l1l1(var7, "hit_head.bias", 5);
      int var15 = 7 + 6 * this.I1l1I1Il + 6;
      this.I1IIlIlllIlIlllI1lII111lIl11I = II1Il11l111II11IIl(var7, "contract_head.weight", 5 * this.I11I1lI1I1 * var15, this.II11llI1lllIII11llIIllIIIIl);
      this.lll1I1llIl1l1lIIl1lI1 = IllI1l1l1(var7, "contract_head.bias", 5 * this.I11I1lI1I1 * var15);
      JsonObject var16 = I1l11IIlIIIll1l1lI1II(var1, "motor");
      JsonObject var10 = I1l11IIlIIIll1l1lI1II(var16, "architecture");
      this.ll1I1Il1l1lIl1I111l1I1lI1 = SkullItemFilter(var10, "hidden_dim");
      this.II11IlIll1lIlI1I1lI = SkullItemFilter(var10, "history_layers");
      this.IIII1l11II1lIlII1l = SkullItemFilter(var10, "contract_dim");
      this.IlI11I11llII1IIl11IlllI = SkullItemFilter(var10, "mixture_components");
      this.llIIl1111l = SkullItemFilter(var10, "maximum_magnitude");
      IllI1l1l1(this.II11IlIll1lIlI1I1lI == 2, "unsupported motor architecture");
      JsonObject var11 = I1l11IIlIIIll1l1lI1II(var16, "action_scales");
      this.l1lllI1I1I1l11 = I1l1llll1llIlIl1II11II(var11, "yaw");
      this.l1ll1IllIIIIIl = I1l1llll1llIlIl1II11II(var11, "pitch");
      JsonObject var12 = I1l11IIlIIIll1l1lI1II(var16, "weights");
      this.lII11l1lIlIl1ll1I1II1IlllIIlll = new float[this.II11IlIll1lIlI1I1lI][][];
      this.I111llIlIlllII1l11llIlIl = new float[this.II11IlIll1lIlI1I1lI][][];
      this.IlIll11ll1I1Ill = new float[this.II11IlIll1lIlI1I1lI][];
      this.lIIllII1ll = new float[this.II11IlIll1lIlI1I1lI][];

      for (int var13 = 0; var13 < this.II11IlIll1lIlI1I1lI; var13++) {
         int var14 = var13 == 0 ? 14 : this.ll1I1Il1l1lIl1I111l1I1lI1;
         this.lII11l1lIlIl1ll1I1II1IlllIIlll[var13] = II1Il11l111II11IIl(
            var12, "history_encoder.weight_ih_l" + var13, 3 * this.ll1I1Il1l1lIl1I111l1I1lI1, var14
         );
         this.I111llIlIlllII1l11llIlIl[var13] = II1Il11l111II11IIl(
            var12, "history_encoder.weight_hh_l" + var13, 3 * this.ll1I1Il1l1lIl1I111l1I1lI1, this.ll1I1Il1l1lIl1I111l1I1lI1
         );
         this.IlIll11ll1I1Ill[var13] = IllI1l1l1(var12, "history_encoder.bias_ih_l" + var13, 3 * this.ll1I1Il1l1lIl1I111l1I1lI1);
         this.lIIllII1ll[var13] = IllI1l1l1(var12, "history_encoder.bias_hh_l" + var13, 3 * this.ll1I1Il1l1lIl1I111l1I1lI1);
      }

      this.l1I11l11Il11III1III1 = II1Il11l111II11IIl(var12, "initial_hidden.0.weight", this.ll1I1Il1l1lIl1I111l1I1lI1, this.ll1I1Il1l1lIl1I111l1I1lI1 + 12);
      this.lIIl11II1lllIII1Il = IllI1l1l1(var12, "initial_hidden.0.bias", this.ll1I1Il1l1lIl1I111l1I1lI1);
      this.lI1I1l111IlIlII1Il = II1Il11l111II11IIl(var12, "contract_encoder.0.weight", this.IIII1l11II1lIlII1l, 8);
      this.IIlIlIIIl111IIllIl1IllI111 = IllI1l1l1(var12, "contract_encoder.0.bias", this.IIII1l11II1lIlII1l);
      this.lll1l11IIIIIIllI = II1Il11l111II11IIl(var12, "contract_encoder.2.weight", this.IIII1l11II1lIlII1l, this.IIII1l11II1lIlII1l);
      this.lI1I1llI1I1IIlIIII1Illll1lI1l1 = IllI1l1l1(var12, "contract_encoder.2.bias", this.IIII1l11II1lIlII1l);
      this.I1111ll111l1 = IllI1l1l1(var12, "contract_encoder.4.weight", this.IIII1l11II1lIlII1l);
      this.IlI1Il1I1llIlI = IllI1l1l1(var12, "contract_encoder.4.bias", this.IIII1l11II1lIlII1l);
      this.l1lllII1lIllII1IllIl = II1Il11l111II11IIl(var12, "decoder.weight_ih", 3 * this.ll1I1Il1l1lIl1I111l1I1lI1, 21 + this.IIII1l11II1lIlII1l);
      this.Il1Il1I1lllI1ll1lI1 = II1Il11l111II11IIl(var12, "decoder.weight_hh", 3 * this.ll1I1Il1l1lIl1I111l1I1lI1, this.ll1I1Il1l1lIl1I111l1I1lI1);
      this.ll1Il1IIIl1lI = IllI1l1l1(var12, "decoder.bias_ih", 3 * this.ll1I1Il1l1lIl1I111l1I1lI1);
      this.llIII1l1I1llIIllI = IllI1l1l1(var12, "decoder.bias_hh", 3 * this.ll1I1Il1l1lIl1I111l1I1lI1);
      this.lIIl1IIl1 = II1Il11l111II11IIl(var12, "mode_head.weight", 10, this.ll1I1Il1l1lIl1I111l1I1lI1);
      this.II11llIlllllI1l1lllI11l1IlI = IllI1l1l1(var12, "mode_head.bias", 10);
      this.ll1lIII1I1I1I11I111l1I1ll = II1Il11l111II11IIl(var12, "mixture_head.weight", 2 * this.IlI11I11llII1IIl11IlllI * 3, this.ll1I1Il1l1lIl1I111l1I1lI1);
      this.III1llIIlI11I1IIIl11l1l11l11 = IllI1l1l1(var12, "mixture_head.bias", 2 * this.IlI11I11llII1IIl11IlllI * 3);
   }

   public void lI1IlIl1I11II111l11l(boolean var1, String var2) {
   }

   private static int l1I1IlllIlI(float[] var0, int var1, int var2) {
      int var3 = 0;

      for (int var4 = 1; var4 < var2; var4++) {
         if (var0[var1 + var4] > var0[var1 + var3]) {
            var3 = var4;
         }
      }

      return var3;
   }

   private float[] Ill111IlI11l(float[][] var1) {
      float[] var2 = new float[]{
         this.l1lllI1I1I1l11,
         this.l1lllI1I1I1l11,
         50.0F,
         50.0F,
         1.0F,
         this.l1lllI1I1I1l11,
         this.l1ll1IllIIIIIl,
         this.l1ll1IllIIIIIl,
         50.0F,
         50.0F,
         1.0F,
         this.l1ll1IllIIIIIl
      };
      float[] var3 = new float[12];
      int var4 = 0;

      for (float[] var8 : var1) {
         for (float var12 : var8) {
            var3[var4] = var12 / var2[var4++];
         }
      }

      return var3;
   }

   private float[] II1Il11l111II11IIl(I1llll1l111IlI11l11IIIl1I1I11I.l1I1IlllIlI var1) {
      float[] var2 = new float[]{this.l1lllI1I1I1l11, this.l1ll1IllIIIIIl};
      float[] var3 = new float[8];

      for (int var4 = 0; var4 < 2; var4++) {
         var3[var4] = var1.IlIlIIlIlIl1ll1lllllIll1I[var4] / (var2[var4] * this.IIl11ll1llll1ll1lll1);
         var3[2 + var4] = var1.lI1IlII1llI111l111111II[var4] / var2[var4];
         var3[4 + var4] = var1.I11IlllI11Ill11I1IlII11[var4] / (var2[var4] * this.IIl11ll1llll1ll1lll1);
      }

      var3[6] = (float)var1.l11I1III11lIl11 / this.IIl11ll1llll1ll1lll1;
      var3[7] = var1.II1I1lllIIl1 ? 1.0F : 0.0F;
      float[] var6 = lI1IlIl1I11II111l11l(II1Il11l111II11IIl(this.lI1I1l111IlIlII1Il, this.IIlIlIIIl111IIllIl1IllI111, var3));
      float[] var5 = lI1IlIl1I11II111l11l(II1Il11l111II11IIl(this.lll1l11IIIIIIllI, this.lI1I1llI1I1IIlIIII1Illll1lI1l1, var6));
      return l1I1IlllIlI(var5, this.I1111ll111l1, this.IlI1Il1I1llIlI);
   }

   private static float[] l11IllI1I11(float[] var0) {
      for (int var1 = 0; var1 < var0.length; var1++) {
         var0[var1] = (float)Math.tanh(var0[var1]);
      }

      return var0;
   }

   public static final class II1Il11l111II11IIl {
      public final I1llll1l111IlI11l11IIIl1I1I11I.l1I1IlllIlI ll11III1lll1II;
      public final int[][] I1I1Ill1lI1IllllIl111lllII11;
      private static final int __avt = 0;

      private II1Il11l111II11IIl(I1llll1l111IlI11l11IIIl1I1I11I.l1I1IlllIlI var1, int[][] var2) {
         this.ll11III1lll1II = var1;
         this.I1I1Ill1lI1IllllIl111lllII11 = var2;
      }

      private static int __aetherealVaultGate() {
         return 0;
      }
   }

   public static final class IllI1l1l1 {
      private float[] IlllI111l1lIIll1I;
      private final float[][] l1IlII1ll1l11lII111l11Illll;
      private static final int __avt = 0;

      private IllI1l1l1(float[] var1, float[][] var2) {
         this.IlllI111l1lIIll1I = var1;
         this.l1IlII1ll1l11lII111l11Illll = var2;
      }

      private static int __aetherealVaultGate() {
         return 0;
      }
   }

   public static final class l1I1IlllIlI {
      public final int l11I1III11lIl11;
      public final int lll1Il1Il;
      public final boolean II1I1lllIIl1;
      public final float[] IlIlIIlIlIl1ll1lllllIll1I;
      public final float[] lI1IlII1llI111l111111II;
      public final float[] I11IlllI11Ill11I1IlII11;
      private static final int __avt = 0;

      private static int __aetherealVaultGate() {
         return 0;
      }

      private l1I1IlllIlI(int var1, int var2, boolean var3, float[] var4, float[] var5, float[] var6) {
         this.l11I1III11lIl11 = var1;
         this.lll1Il1Il = var2;
         this.II1I1lllIIl1 = var3;
         this.IlIlIIlIlIl1ll1lllllIll1I = var4;
         this.lI1IlII1llI111l111111II = var5;
         this.I11IlllI11Ill11I1IlII11 = var6;
      }
   }
}
