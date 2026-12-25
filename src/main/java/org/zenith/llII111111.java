package org.zenith;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.InputStream;
import java.lang.runtime.ObjectMethods;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import net.minecraft.block.BlockState;
import net.minecraft.screen.slot.Slot;

public final class llII111111 {
   public static final int lIII1llI1l1l1IIll = 59;
   public static final int I11IIIlIllll1 = 0;
   public static final int IIIII1IlIlI1I1lllIIl1 = 1;
   public static final int Il1lIII1I1 = 2;
   private static final String IllIl111llI11llIl11Ill1l1ll1 = "/assets/zenith/pointclick/human_burst_intent.json";
   private static final Path lIllIIl1lIl1lI = Path.of("human_burst_intent.json");
   private final int lIIIIIIIlI;
   private final int lll11l11llllI1ll;
   private final int I11ll1IIll1l11;
   private final int III1I1IIIlI11IlI11;
   private final llII111111.II1Il11l111II11IIl[] lll111II1II11lIl1lI;
   private final llII111111.lIIl11l111lIIl1ll[] Ill1lllll1ll11IIl;
   private final llII111111.IllI1l1l1[] llIlll1l1I111Il11llI1I;
   private final float[][] IlIlIIIlIIII;
   private final float[] llIll1I11;
   private final float[][] IIl1I1Il11I1lIlIIIIlI;
   private final float[] I1l11IlIlI;
   private final float[][] IIllIlll1l1IIIlllII11lll1l;
   private final float[] lIlIl1l1ll;
   private final float[] II1ll11lIIIIl1lI11II1I;
   private final float[] lIlI111II;
   private final float lII1III1lIlIIll1l11ll1I;
   private final float[][] lIl111lllIlIl;
   private final float[] I1lI1l1III1lI1l11l1ll1l1I;
   private final float[][] I1l1Il1111I1IIl;
   private final float[] l1I1IIll1IlI111IlI11III1Ill1Il;
   private final float[][] I1I11IIII1l111I;
   private final float[] l1llI1llllllI1I;
   private final float[][] llI1lIlIIlI1l11llIll1l;
   private final float[] I1Il1l1lIlll1111l111Illll1I;
   private final float[][] ll11II11ll1ll1lII;
   private final float[] ll1l1l11lIII1;
   private final float[][] ll1II111lIl;
   private final float[] lIII11l1llIllI;
   private final float[][] llII1l1I11l1Il1l1I11lIIIl;
   private final float[] lll1III111IIlIl1I1lI;
   private final float[][] l111l111ll;
   private int I11IIlIllIllll1IIllllIlI1l;
   private static final int __avt = __aetherealVaultGate();

   public void reset() {
      this.I11IIlIllIllll1IIllllIlI1l = 0;
   }

   private static float[] IllI1l1l1(float[] var0, float[][] var1, float[] var2) {
      return l1I1IlllIlI(var0, var1, var2);
   }

   private float[] II1Il11l111II11IIl(float[] var1, float[] var2, llII111111.IllI1l1l1 var3) {
      int var4 = this.lll11l11llllI1ll;
      float[] var5 = l1I1IlllIlI(var1, var3.l1l1l11IllIIl1l1I1llI1l(), var3.lI1lI1llIlll1Il1lII1I1l());
      float[] var6 = l1I1IlllIlI(var2, var3.l1Il111lIlI(), var3.ll1IlIIll11II11II1111());
      float[] var7 = new float[var4];

      for (int var8 = 0; var8 < var4; var8++) {
         float var9 = CaptchaLogger(var5[var8] + var6[var8]);
         float var10 = CaptchaLogger(var5[var4 + var8] + var6[var4 + var8]);
         float var11 = (float)Math.tanh(var5[2 * var4 + var8] + var9 * var6[2 * var4 + var8]);
         var7[var8] = (1.0F - var10) * var11 + var10 * var2[var8];
      }

      return var7;
   }

   private static float l1IIl11lI(float[] var0, float[] var1) {
      IllI1l1l1(var0.length == var1.length, "parity vector length");
      float var2 = 0.0F;

      for (int var3 = 0; var3 < var0.length; var3++) {
         var2 = Math.max(var2, Math.abs(var0[var3] - var1[var3]));
      }

      return var2;
   }

   private static float II1Il11l111II11IIl(float var0, llII111111.II1Il11l111II11IIl var1, String var2) {
      float var3 = (var0 - var1.IIlIl1llll11IIll()) / var1.lI1IllIIII11Il11I11l11I1I1II1();
      IllI1l1l1(Float.isFinite(var3), "non-finite normalized " + var2);
      return var3;
   }

   private static float II1Il11l111II11IIl(float var0, llII111111.II1Il11l111II11IIl var1) {
      IllI1l1l1(Float.isFinite(var0), "non-finite " + var1.name());

      return switch (var1.Il1llI1l11lIIIII1l1II()) {
         case "signed_mu" -> (float)(Math.signum(var0) * Math.log1p(Math.abs(var0) / var1.I1ll1Ill1l1I1()));
         case "log1p" -> (float)Math.log1p(Math.max(var0, 0.0F) / var1.I1ll1Ill1l1I1());
         case "linear" -> var0;
         default -> throw new IllegalStateException("unsupported feature transform " + var1.Il1llI1l11lIIIII1l1II());
      };
   }

   public void l1I1IlllIlI(float[] var1, float var2) {
      float[] var3 = this.IllI1l1l1(var1, var2);
      if (this.I11IIlIllIllll1IIllllIlI1l < this.III1I1IIIlI11IlI11) {
         this.l111l111ll[this.I11IIlIllIllll1IIllllIlI1l++] = var3;
      } else {
         System.arraycopy(this.l111l111ll, 1, this.l111l111ll, 0, this.III1I1IIIlI11IlI11 - 1);
         this.l111l111ll[this.III1I1IIIlI11IlI11 - 1] = var3;
      }
   }

   private static float[][] MojangApi(JsonArray var0) {
      float[][] var1 = new float[var0.size()][];

      for (int var2 = 0; var2 < var1.length; var2++) {
         var1[var2] = I1lIIII1III1lIlIl1l(var0.get(var2).getAsJsonArray());
      }

      return var1;
   }

   private static float[] I1lIIII1III1lIlIl1l(JsonArray var0) {
      float[] var1 = new float[var0.size()];

      for (int var2 = 0; var2 < var1.length; var2++) {
         var1[var2] = var0.get(var2).getAsFloat();
      }

      return var1;
   }

   private void l1IlI1llIllIIII11III11I1llI1I() {
      II1Il11l111II11IIl(this.IlIlIIIlIIII, this.llIll1I11, this.lll11l11llllI1ll, this.lll11l11llllI1ll, "attention projection");
      II1Il11l111II11IIl(this.IIl1I1Il11I1lIlIIIIlI, this.I1l11IlIlI, this.lll11l11llllI1ll, 1, "attention score");
      II1Il11l111II11IIl(this.IIllIlll1l1IIIlllII11lll1l, this.lIlIl1l1ll, this.lll11l11llllI1ll * 2, this.lll11l11llllI1ll, "trunk");
      IllI1l1l1(this.II1ll11lIIIIl1lI11II1I.length == this.lll11l11llllI1ll && this.lIlI111II.length == this.lll11l11llllI1ll, "layer norm");
      II1Il11l111II11IIl(this.lIl111lllIlIl, this.I1lI1l1III1lI1l11l1ll1l1I, this.lll11l11llllI1ll, 3, "mode head");
      II1Il11l111II11IIl(this.I1l1Il1111I1IIl, this.l1I1IIll1IlI111IlI11III1Ill1Il, this.lll11l11llllI1ll, this.I11ll1IIll1l11 - 1, "horizon head");
      II1Il11l111II11IIl(this.I1I11IIII1l111I, this.l1llI1llllllI1I, this.lll11l11llllI1ll, 2, "motion head");
      II1Il11l111II11IIl(this.llI1lIlIIlI1l11llIll1l, this.I1Il1l1lIlll1111l111Illll1I, this.lll11l11llllI1ll, 2, "aim head");
      II1Il11l111II11IIl(this.ll11II11ll1ll1lII, this.ll1l1l11lIII1, this.lll11l11llllI1ll, 2, "terminal head");
      II1Il11l111II11IIl(this.ll1II111lIl, this.lIII11l1llIllI, this.lll11l11llllI1ll, 2, "residual head");
      II1Il11l111II11IIl(this.llII1l1I11l1Il1l1I11lIIIl, this.lll1III111IIlIl1I1lI, this.lll11l11llllI1ll, 1, "commit head");
      IllI1l1l1(Float.isFinite(this.lII1III1lIlIIll1l11ll1I) && this.lII1III1lIlIIll1l11ll1I > 0.0F, "layer norm epsilon");
   }

   private static void II1Il11l111II11IIl(float[][] var0, float[] var1, int var2, int var3, String var4) {
      IllI1l1l1(var0.length == var3 && var1.length == var3, var4 + " output size");

      for (float[] var8 : var0) {
         IllI1l1l1(var8.length == var2, var4 + " input size");
      }
   }

   public static llII111111 II1I1I1lIIl1l1IllI1111l1lII() {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      llII111111 var0 = I111IIll11l(lIllIIl1lIl1lI);
      if (var0 != null) {
         return var0;
      }

      try (InputStream var1 = llII111111.class.getResourceAsStream("/assets/zenith/pointclick/human_burst_intent.json")) {
         return var1 == null
            ? null
            : CloudManager(new String(var1.readAllBytes(), StandardCharsets.UTF_8), "/assets/zenith/pointclick/human_burst_intent.json");
      } catch (Throwable var6) {
         System.err.println("[HumanBurst] failed to load /assets/zenith/pointclick/human_burst_intent.json: " + var6);
         return null;
      }
   }

   private static void IllI1l1l1(boolean var0, String var1) {
      if (!var0) {
         throw new IllegalStateException("invalid human-burst artifact: " + var1);
      }
   }

   private static llII111111.l1lll11l1l lIl1l1l11ll1lI1I1I() {
      return new llII111111.l1lll11l1l(0, 0, 0.0F, 0.0F, 0.5F, 0.5F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
   }

   private llII111111.l1lll11l1l II1Il11l111II11IIl(llII111111.l1I1IlllIlI var1) {
      int var2 = I1l11IIlIIIll1l1lI1II(var1.IlIl1I1lII1IllllllIIlIIIll11());
      float[] var3 = ItemFilter(var1.lll1I1lIlIlIl1I1lllllII11lI());
      double var4 = 0.0;

      for (int var6 = 0; var6 < var3.length; var6++) {
         var4 += var3[var6] * (var6 + 2);
      }

      int var11 = Math.max(2, Math.min(this.I11ll1IIll1l11, (int)Math.round(var4)));
      if (var2 == 0) {
         var11 = 0;
      } else if (var2 == 1) {
         var11 = 1;
      }

      float[] var7 = new float[]{
         var1.l1IlI1Ill1IlIIl1l1111l1lII1111()[0],
         var1.l1IlI1Ill1IlIIl1l1111l1lII1111()[1],
         var1.lI111IlI11()[0],
         var1.lI111IlI11()[1],
         var1.III1lI1l1lIl()[0],
         var1.III1lI1l1lIl()[1]
      };
      float[] var8 = new float[this.Ill1lllll1ll11IIl.length];

      for (int var9 = 0; var9 < var8.length; var9++) {
         float var10 = var7[var9] * this.Ill1lllll1ll11IIl[var9].lI1IllIIII11Il11I11l11I1I1II1() + this.Ill1lllll1ll11IIl[var9].IIlIl1llll11IIll();
         var8[var9] = II1Il11l111II11IIl(var10, this.Ill1lllll1ll11IIl[var9]);
      }

      return new llII111111.l1lll11l1l(
         var2,
         var11,
         var8[0],
         var8[1],
         CaptchaLogger(var1.lII111l1lIIIl()[0]),
         CaptchaLogger(var1.lII111l1lIIIl()[1]),
         var8[2],
         var8[3],
         var8[4],
         var8[5],
         CaptchaLogger(var1.l1I111I111l1())
      );
   }

   private float[] IllI1l1l1(float[] var1, float var2) {
      if (var1 != null && var1.length == 59) {
         IllI1l1l1(Float.isFinite(var2) && var2 > 0.0F, "mouse GCD");
         float[] var3 = new float[this.lIIIIIIIlI];

         for (int var4 = 0; var4 < 59; var4++) {
            float var5 = var4 == 26 ? IlIlII1l1lI1I1l1III1llllI1111(var1[var4], var2) : var1[var4];
            var3[var4] = II1Il11l111II11IIl(II1Il11l111II11IIl(var5, this.lll111II1II11lIl1lI[var4]), this.lll111II1II11lIl1lI[var4], "feature " + var4);
         }

         double var6 = Math.toRadians(var1[0] * var2);
         var3[59] = II1Il11l111II11IIl((float)Math.sin(var6), this.lll111II1II11lIl1lI[59], "yaw sine");
         var3[60] = II1Il11l111II11IIl((float)Math.cos(var6), this.lll111II1II11lIl1lI[60], "yaw cosine");
         return var3;
      } else {
         throw new IllegalArgumentException("expected 59 raw features");
      }
   }

   private static int I1l11IIlIIIll1l1lI1II(float[] var0) {
      int var1 = 0;

      for (int var2 = 1; var2 < var0.length; var2++) {
         if (var0[var2] > var0[var1]) {
            var1 = var2;
         }
      }

      return var1;
   }

   private static float IlIlII1l1lI1I1l1III1llllI1111(float var0, float var1) {
      float var2 = 360.0F / var1;
      return var0 - var2 * (float)Math.floor((var0 + var2 * 0.5F) / var2);
   }

   private static llII111111 I111IIll11l(Path var0) {
      if (__avt == 23070) {
         try {
            return !Files.isRegularFile(var0)
               ? null
               : CloudManager(Files.readString(var0, StandardCharsets.UTF_8), var0.toAbsolutePath().toString());
         } catch (Throwable var2) {
            System.err.println("[HumanBurst] failed to load " + var0 + ": " + var2);
            return null;
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private llII111111.l1I1IlllIlI II1Il11l111II11IIl(float[][] var1, int var2) {
      IllI1l1l1(var2 > 0 && var2 <= var1.length, "history length");
      float[][] var3 = new float[this.llIlll1l1I111Il11llI1I.length][this.lll11l11llllI1ll];
      float[][] var4 = new float[var2][this.lll11l11llllI1ll];

      for (int var5 = 0; var5 < var2; var5++) {
         float[] var6 = var1[var5];

         for (int var7 = 0; var7 < this.llIlll1l1I111Il11llI1I.length; var7++) {
            var3[var7] = this.II1Il11l111II11IIl(var6, var3[var7], this.llIlll1l1I111Il11llI1I[var7]);
            var6 = var3[var7];
         }

         var4[var5] = (float[])var6.clone();
      }

      float[] var11 = new float[var2];

      for (int var12 = 0; var12 < var2; var12++) {
         float[] var14 = IllI1l1l1(var4[var12], this.IlIlIIIlIIII, this.llIll1I11);

         for (int var8 = 0; var8 < var14.length; var8++) {
            var14[var8] = (float)Math.tanh(var14[var8]);
         }

         var11[var12] = IllI1l1l1(var14, this.IIl1I1Il11I1lIlIIIIlI, this.I1l11IlIlI)[0];
      }

      float[] var13 = ItemFilter(var11);
      float[] var15 = new float[this.lll11l11llllI1ll];

      for (int var16 = 0; var16 < var2; var16++) {
         for (int var9 = 0; var9 < this.lll11l11llllI1ll; var9++) {
            var15[var9] += var13[var16] * var4[var16][var9];
         }
      }

      float[] var17 = new float[this.lll11l11llllI1ll * 2];
      System.arraycopy(var4[var2 - 1], 0, var17, 0, this.lll11l11llllI1ll);
      System.arraycopy(var15, 0, var17, this.lll11l11llllI1ll, this.lll11l11llllI1ll);
      float[] var18 = IllI1l1l1(var17, this.IIllIlll1l1IIIlllII11lll1l, this.lIlIl1l1ll);

      for (int var10 = 0; var10 < var18.length; var10++) {
         var18[var10] *= CaptchaLogger(var18[var10]);
      }

      var18 = this.PotionItemFilter(var18);
      return new llII111111.l1I1IlllIlI(
         IllI1l1l1(var18, this.lIl111lllIlIl, this.I1lI1l1III1lI1l11l1ll1l1I),
         IllI1l1l1(var18, this.I1l1Il1111I1IIl, this.l1I1IIll1IlI111IlI11III1Ill1Il),
         IllI1l1l1(var18, this.I1I11IIII1l111I, this.l1llI1llllllI1I),
         IllI1l1l1(var18, this.llI1lIlIIlI1l11llIll1l, this.I1Il1l1lIlll1111l111Illll1I),
         IllI1l1l1(var18, this.ll11II11ll1ll1lII, this.ll1l1l11lIII1),
         IllI1l1l1(var18, this.ll1II111lIl, this.lIII11l1llIllI),
         IllI1l1l1(var18, this.llII1l1I11l1Il1l1I11lIIIl, this.lll1III111IIlIl1I1lI)[0]
      );
   }

   public llII111111.l1lll11l1l I11I1llll11IIl1IIl1I1ll1I1I1l1() {
      return this.I11IIlIllIllll1IIllllIlI1l == 0
         ? lIl1l1l11ll1lI1I1I()
         : this.II1Il11l111II11IIl(this.II1Il11l111II11IIl(this.l111l111ll, this.I11IIlIllIllll1IIllllIlI1l));
   }

   private static void II1Il11l111II11IIl(llII111111 var0, JsonArray var1) {
      for (int var2 = 0; var2 < var1.size(); var2++) {
         JsonObject var3 = var1.get(var2).getAsJsonObject();
         JsonArray var4 = var3.getAsJsonArray("raw_history");
         float[][] var5 = new float[var4.size()][];
         float var6 = var3.get("mouse_gcd").getAsFloat();

         for (int var7 = 0; var7 < var4.size(); var7++) {
            var5[var7] = var0.IllI1l1l1(I1lIIII1III1lIlIl1l(var4.get(var7).getAsJsonArray()), var6);
         }

         llII111111.l1I1IlllIlI var11 = var0.II1Il11l111II11IIl(var5, var5.length);
         float var8 = 0.0F;
         var8 = Math.max(var8, l1IIl11lI(var11.IlIl1I1lII1IllllllIIlIIIll11(), I1lIIII1III1lIlIl1l(var3.getAsJsonArray("mode_logits"))));
         var8 = Math.max(var8, l1IIl11lI(var11.lll1I1lIlIlIl1I1lllllII11lI(), I1lIIII1III1lIlIl1l(var3.getAsJsonArray("horizon_logits"))));
         var8 = Math.max(var8, l1IIl11lI(var11.l1IlI1Ill1IlIIl1l1111l1lII1111(), I1lIIII1III1lIlIl1l(var3.getAsJsonArray("motion"))));
         var8 = Math.max(var8, l1IIl11lI(var11.lII111l1lIIIl(), I1lIIII1III1lIlIl1l(var3.getAsJsonArray("aim_logits"))));
         var8 = Math.max(var8, l1IIl11lI(var11.lI111IlI11(), I1lIIII1III1lIlIl1l(var3.getAsJsonArray("terminal"))));
         var8 = Math.max(var8, l1IIl11lI(var11.III1lI1l1lIl(), I1lIIII1III1lIlIl1l(var3.getAsJsonArray("residual"))));
         var8 = Math.max(var8, Math.abs(var11.l1I111I111l1() - var3.get("commit_logit").getAsFloat()));
         IllI1l1l1(var8 <= 0.005F, "parity case " + var2 + ", error=" + var8);
         llII111111.l1lll11l1l var9 = var0.II1Il11l111II11IIl(var11);
         JsonObject var10 = var3.getAsJsonObject("intent");
         IllI1l1l1(var9.l11Il1IlllIllI() == var10.get("mode").getAsInt(), "parity mode " + var2);
         IllI1l1l1(var9.l11l1I1II11I1I1ll1l111II11I() == var10.get("horizon_ticks").getAsInt(), "parity horizon " + var2);
      }
   }

   private float[] PotionItemFilter(float[] var1) {
      double var2 = 0.0;

      for (float var7 : var1) {
         var2 += var7;
      }

      var2 /= var1.length;
      double var13 = 0.0;

      for (float var9 : var1) {
         double var10 = var9 - var2;
         var13 += var10 * var10;
      }

      var13 /= var1.length;
      double var16 = 1.0 / Math.sqrt(var13 + this.lII1III1lIlIIll1l11ll1I);
      float[] var18 = new float[var1.length];

      for (int var19 = 0; var19 < var18.length; var19++) {
         var18[var19] = (float)((var1[var19] - var2) * var16) * this.II1ll11lIIIIl1lI11II1I[var19] + this.lIlI111II[var19];
      }

      return var18;
   }

   private static float II1Il11l111II11IIl(float var0, llII111111.lIIl11l111lIIl1ll var1) {
      return switch (var1.Il1llI1l11lIIIII1l1II()) {
         case "signed_mu" -> (float)(Math.signum(var0) * Math.expm1(Math.abs(var0)) * var1.I1ll1Ill1l1I1());
         case "log1p" -> (float)Math.max(Math.expm1(var0) * var1.I1ll1Ill1l1I1(), 0.0);
         case "linear" -> var0;
         default -> throw new IllegalStateException("unsupported target transform " + var1.Il1llI1l11lIIIII1l1II());
      };
   }

   private static float CaptchaLogger(float var0) {
      if (var0 >= 0.0F) {
         double var3 = Math.exp(-var0);
         return (float)(1.0 / (1.0 + var3));
      } else {
         double var1 = Math.exp(var0);
         return (float)(var1 / (1.0 + var1));
      }
   }

   private llII111111(
      int var1,
      int var2,
      int var3,
      int var4,
      llII111111.II1Il11l111II11IIl[] var5,
      llII111111.lIIl11l111lIIl1ll[] var6,
      llII111111.IllI1l1l1[] var7,
      float[][] var8,
      float[] var9,
      float[][] var10,
      float[] var11,
      float[][] var12,
      float[] var13,
      float[] var14,
      float[] var15,
      float var16,
      float[][] var17,
      float[] var18,
      float[][] var19,
      float[] var20,
      float[][] var21,
      float[] var22,
      float[][] var23,
      float[] var24,
      float[][] var25,
      float[] var26,
      float[][] var27,
      float[] var28,
      float[][] var29,
      float[] var30
   ) {
      this.lIIIIIIIlI = var1;
      this.lll11l11llllI1ll = var2;
      this.I11ll1IIll1l11 = var3;
      this.III1I1IIIlI11IlI11 = var4;
      this.lll111II1II11lIl1lI = var5;
      this.Ill1lllll1ll11IIl = var6;
      this.llIlll1l1I111Il11llI1I = var7;
      this.IlIlIIIlIIII = var8;
      this.llIll1I11 = var9;
      this.IIl1I1Il11I1lIlIIIIlI = var10;
      this.I1l11IlIlI = var11;
      this.IIllIlll1l1IIIlllII11lll1l = var12;
      this.lIlIl1l1ll = var13;
      this.II1ll11lIIIIl1lI11II1I = var14;
      this.lIlI111II = var15;
      this.lII1III1lIlIIll1l11ll1I = var16;
      this.lIl111lllIlIl = var17;
      this.I1lI1l1III1lI1l11l1ll1l1I = var18;
      this.I1l1Il1111I1IIl = var19;
      this.l1I1IIll1IlI111IlI11III1Ill1Il = var20;
      this.I1I11IIII1l111I = var21;
      this.l1llI1llllllI1I = var22;
      this.llI1lIlIIlI1l11llIll1l = var23;
      this.I1Il1l1lIlll1111l111Illll1I = var24;
      this.ll11II11ll1ll1lII = var25;
      this.ll1l1l11lIII1 = var26;
      this.ll1II111lIl = var27;
      this.lIII11l1llIllI = var28;
      this.llII1l1I11l1Il1l1I11lIIIl = var29;
      this.lll1III111IIlIl1I1lI = var30;
      this.l111l111ll = new float[var4][var1];
   }

   private static float[] l1I1IlllIlI(float[] var0, float[][] var1, float[] var2) {
      float[] var3 = new float[var2.length];

      for (int var4 = 0; var4 < var3.length; var4++) {
         double var5 = var2[var4];

         for (int var7 = 0; var7 < var0.length; var7++) {
            var5 += var1[var4][var7] * var0[var7];
         }

         var3[var4] = (float)var5;
      }

      return var3;
   }

   private static llII111111 CloudManager(String var0, String var1) {
      JsonObject var2 = JsonParser.parseString(var0).getAsJsonObject();
      IllI1l1l1(var2.get("format_version").getAsInt() == 2, "format version");
      IllI1l1l1("human_burst_target_relative_gru_bump".equals(var2.get("model").getAsString()), "model name");
      JsonObject var3 = var2.getAsJsonObject("architecture");
      int var4 = var3.get("input_size").getAsInt();
      int var5 = var3.get("hidden_size").getAsInt();
      int var6 = var3.get("layers").getAsInt();
      int var7 = var3.get("max_horizon").getAsInt();
      int var8 = var2.get("history_ticks").getAsInt();
      IllI1l1l1(var4 == 61, "input size");
      IllI1l1l1(var5 > 0 && var6 > 0 && var7 >= 2 && var8 > 0, "architecture");
      JsonArray var9 = var2.getAsJsonArray("feature_spec");
      IllI1l1l1(var9.size() == var4, "feature count");
      llII111111.II1Il11l111II11IIl[] var10 = new llII111111.II1Il11l111II11IIl[var4];

      for (int var11 = 0; var11 < var4; var11++) {
         JsonObject var12 = var9.get(var11).getAsJsonObject();
         var10[var11] = new llII111111.II1Il11l111II11IIl(
            var12.get("name").getAsString(),
            var12.get("transform").getAsString(),
            var12.get("scale").getAsFloat(),
            var12.get("mean").getAsFloat(),
            var12.get("std").getAsFloat()
         );
         IllI1l1l1(Float.isFinite(var10[var11].lI1IllIIII11Il11I11l11I1I1II1()) && var10[var11].lI1IllIIII11Il11I11l11I1I1II1() > 0.0F, "feature std " + var11);
      }

      IllI1l1l1("target_yaw_error_sin".equals(var10[var4 - 2].name()), "yaw sine feature");
      IllI1l1l1("target_yaw_error_cos".equals(var10[var4 - 1].name()), "yaw cosine feature");
      JsonArray var19 = var2.getAsJsonArray("target_spec");
      IllI1l1l1(var19.size() == 6, "target count");
      llII111111.lIIl11l111lIIl1ll[] var20 = new llII111111.lIIl11l111lIIl1ll[6];

      for (int var13 = 0; var13 < var20.length; var13++) {
         JsonObject var14 = var19.get(var13).getAsJsonObject();
         var20[var13] = new llII111111.lIIl11l111lIIl1ll(
            var14.get("transform").getAsString(), var14.get("scale").getAsFloat(), var14.get("mean").getAsFloat(), var14.get("std").getAsFloat()
         );
         IllI1l1l1(Float.isFinite(var20[var13].lI1IllIIII11Il11I11l11I1I1II1()) && var20[var13].lI1IllIIII11Il11I11l11I1I1II1() > 0.0F, "target std " + var13);
      }

      JsonObject var21 = var2.getAsJsonObject("weights");
      JsonArray var22 = var21.getAsJsonArray("gru_layers");
      IllI1l1l1(var22.size() == var6, "GRU layer count");
      llII111111.IllI1l1l1[] var15 = new llII111111.IllI1l1l1[var6];
      int var16 = var4;

      for (int var17 = 0; var17 < var6; var17++) {
         JsonObject var18 = var22.get(var17).getAsJsonObject();
         var15[var17] = new llII111111.IllI1l1l1(
            MojangApi(var18.getAsJsonArray("weight_ih")),
            MojangApi(var18.getAsJsonArray("weight_hh")),
            I1lIIII1III1lIlIl1l(var18.getAsJsonArray("bias_ih")),
            I1lIIII1III1lIlIl1l(var18.getAsJsonArray("bias_hh"))
         );
         II1Il11l111II11IIl(var15[var17], var16, var5, "GRU layer " + var17);
         var16 = var5;
      }

      llII111111 var23 = new llII111111(
         var4,
         var5,
         var7,
         var8,
         var10,
         var20,
         var15,
         MojangApi(var21.getAsJsonArray("attention_projection_weight")),
         I1lIIII1III1lIlIl1l(var21.getAsJsonArray("attention_projection_bias")),
         MojangApi(var21.getAsJsonArray("attention_score_weight")),
         I1lIIII1III1lIlIl1l(var21.getAsJsonArray("attention_score_bias")),
         MojangApi(var21.getAsJsonArray("trunk_weight")),
         I1lIIII1III1lIlIl1l(var21.getAsJsonArray("trunk_bias")),
         I1lIIII1III1lIlIl1l(var21.getAsJsonArray("layer_norm_weight")),
         I1lIIII1III1lIlIl1l(var21.getAsJsonArray("layer_norm_bias")),
         var21.get("layer_norm_epsilon").getAsFloat(),
         MojangApi(var21.getAsJsonArray("mode_weight")),
         I1lIIII1III1lIlIl1l(var21.getAsJsonArray("mode_bias")),
         MojangApi(var21.getAsJsonArray("horizon_weight")),
         I1lIIII1III1lIlIl1l(var21.getAsJsonArray("horizon_bias")),
         MojangApi(var21.getAsJsonArray("motion_weight")),
         I1lIIII1III1lIlIl1l(var21.getAsJsonArray("motion_bias")),
         MojangApi(var21.getAsJsonArray("aim_weight")),
         I1lIIII1III1lIlIl1l(var21.getAsJsonArray("aim_bias")),
         MojangApi(var21.getAsJsonArray("terminal_weight")),
         I1lIIII1III1lIlIl1l(var21.getAsJsonArray("terminal_bias")),
         MojangApi(var21.getAsJsonArray("residual_weight")),
         I1lIIII1III1lIlIl1l(var21.getAsJsonArray("residual_bias")),
         MojangApi(var21.getAsJsonArray("commit_weight")),
         I1lIIII1III1lIlIl1l(var21.getAsJsonArray("commit_bias"))
      );
      var23.l1IlI1llIllIIII11III11I1llI1I();
      II1Il11l111II11IIl(var23, var2.getAsJsonArray("parity"));
      System.out.println("[HumanBurst] loaded " + var1 + " (GRU" + var5 + "x" + var6 + ", attention, history=" + var8 + ")");
      return var23;
   }

   private static void II1Il11l111II11IIl(llII111111.IllI1l1l1 var0, int var1, int var2, String var3) {
      II1Il11l111II11IIl(var0.l1l1l11IllIIl1l1I1llI1l(), var0.lI1lI1llIlll1Il1lII1I1l(), var1, var2 * 3, var3 + " input");
      II1Il11l111II11IIl(var0.l1Il111lIlI(), var0.ll1IlIIll11II11II1111(), var2, var2 * 3, var3 + " hidden");
   }

   private static float[] ItemFilter(float[] var0) {
      float var1 = var0[0];

      for (int var2 = 1; var2 < var0.length; var2++) {
         var1 = Math.max(var1, var0[var2]);
      }

      float[] var6 = new float[var0.length];
      double var3 = 0.0;

      for (int var5 = 0; var5 < var6.length; var5++) {
         var6[var5] = (float)Math.exp(var0[var5] - var1);
         var3 += var6[var5];
      }

      for (int var7 = 0; var7 < var6.length; var7++) {
         var6[var7] /= (float)var3;
      }

      return var6;
   }

   public static final class II1Il11l111II11IIl {
      private final String llIlI1IlIlllIIl11I1l11I1;
      private final String lIl1llI1lI1lll11ll1IIlIl;
      private final float lll1ll1IlIlII11l1IlI11111l11;
      private final float IIII111I11IllIl;
      private final float I11I1l1111I111;
      private static final int __avt = 23070;

      public float lI1IllIIII11Il11I11l11I1I1II1() {
         return this.I11I1l1111I111;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.llIlI1IlIlllIIl11I1l11I1, this.lIl1llI1lI1lll11ll1IIlIl, this.lll1ll1IlIlII11l1IlI11111l11, this.IIII111I11IllIl, this.I11I1l1111I111);
      }

      public float I1ll1Ill1l1I1() {
         return this.lll1ll1IlIlII11l1IlI11111l11;
      }

      private II1Il11l111II11IIl(String var1, String var2, float var3, float var4, float var5) {
         this.llIlI1IlIlllIIl11I1l11I1 = var1;
         this.lIl1llI1lI1lll11ll1IIlIl = var2;
         this.lll1ll1IlIlII11l1IlI11111l11 = var3;
         this.IIII111I11IllIl = var4;
         this.I11I1l1111I111 = var5;
      }

      public String name() {
         return this.llIlI1IlIlllIIl11I1l11I1;
      }

      @Override
      public final String toString() {
         return "II1Il11l111II11IIl[" + "name=" + this.llIlI1IlIlllIIl11I1l11I1 + ", " + "transform=" + this.lIl1llI1lI1lll11ll1IIlIl + ", " + "scale=" + this.lll1ll1IlIlII11l1IlI11111l11 + ", " + "mean=" + this.IIII111I11IllIl + ", " + "std=" + this.I11I1l1111I111 + "]";
      }

      public float IIlIl1llll11IIll() {
         return this.IIII111I11IllIl;
      }

      public double Il1llI1l11lIIIII1l1II(BlockState var1, Slot var2) {
         return 0.0;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public String Il1llI1l11lIIIII1l1II() {
         return this.lIl1llI1lI1lll11ll1IIlIl;
      }
   }

   public static final class IllI1l1l1 {
      private final float[][] l1I1IllIIIlII1llI;
      private final float[][] I1l1lIllI1IllI111lI11;
      private final float[] Il1lIlll1lI11IllIIll;
      private final float[] Il1l1lI1Il1I1l1lll;
      private static final int __avt = 23070;

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.l1I1IllIIIlII1llI, this.I1l1lIllI1IllI111lI11, this.Il1lIlll1lI11IllIIll, this.Il1l1lI1Il1I1l1lll);
      }

      public final float[] l1c1II() {
         return null;
      }

      public float[] ll1IlIIll11II11II1111() {
         return this.Il1l1lI1Il1I1l1lll;
      }

      public float[] lI1lI1llIlll1Il1lII1I1l() {
         return this.Il1lIlll1lI11IllIIll;
      }

      public float[][] l1Il111lIlI() {
         return this.I1l1lIllI1IllI111lI11;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      private IllI1l1l1(float[][] var1, float[][] var2, float[] var3, float[] var4) {
         this.l1I1IllIIIlII1llI = var1;
         this.I1l1lIllI1IllI111lI11 = var2;
         this.Il1lIlll1lI11IllIIll = var3;
         this.Il1l1lI1Il1I1l1lll = var4;
      }

      public float[][] l1l1l11IllIIl1l1I1llI1l() {
         return this.l1I1IllIIIlII1llI;
      }

      @Override
      public final String toString() {
         return "IllI1l1l1[" + "weightInput=" + this.l1I1IllIIIlII1llI + ", " + "weightHidden=" + this.I1l1lIllI1IllI111lI11 + ", " + "biasInput=" + this.Il1lIlll1lI11IllIIll + ", " + "biasHidden=" + this.Il1l1lI1Il1I1l1lll + "]";
      }
   }

   public static final class l1I1IlllIlI {
      private final float[] I1lI1lII1l1111lII111l;
      private final float[] I1IIl1l11Il1Il11l;
      private final float[] II11IIIIllI1II;
      private final float[] I1I1IIllIllIl111ll1ll;
      private final float[] llIlllIl1lIlllI1llI1ll1IlI;
      private final float[] lII1l111lIl1I11IIIl11lIlI;
      private final float ll1IlIlIlII11lIIIl11II1Il111;
      private static final int __avt = 23070;

      public float l1I111I111l1() {
         return this.ll1IlIlIlII11lIIIl11II1Il111;
      }

      public float[] lII111l1lIIIl() {
         return this.I1I1IIllIllIl111ll1ll;
      }

      public float[] III1lI1l1lIl() {
         return this.lII1l111lIl1I11IIIl11lIlI;
      }

      public float[] IlIl1I1lII1IllllllIIlIIIll11() {
         return this.I1lI1lII1l1111lII111l;
      }

      @Override
      public final String toString() {
         return "l1I1IlllIlI[" + "modeLogits=" + this.I1lI1lII1l1111lII111l + ", " + "horizonLogits=" + this.I1IIl1l11Il1Il11l + ", " + "motion=" + this.II11IIIIllI1II + ", " + "aimLogits=" + this.I1I1IIllIllIl111ll1ll + ", " + "terminal=" + this.llIlllIl1lIlllI1llI1ll1IlI + ", " + "residual=" + this.lII1l111lIl1I11IIIl11lIlI + ", " + "commitLogit=" + this.ll1IlIlIlII11lIIIl11II1Il111 + "]";
      }

      public float[] lll1I1lIlIlIl1I1lllllII11lI() {
         return this.I1IIl1l11Il1Il11l;
      }

      public float[] l1IlI1Ill1IlIIl1l1111l1lII1111() {
         return this.II11IIIIllI1II;
      }

      private l1I1IlllIlI(float[] var1, float[] var2, float[] var3, float[] var4, float[] var5, float[] var6, float var7) {
         this.I1lI1lII1l1111lII111l = var1;
         this.I1IIl1l11Il1Il11l = var2;
         this.II11IIIIllI1II = var3;
         this.I1I1IIllIllIl111ll1ll = var4;
         this.llIlllIl1lIlllI1llI1ll1IlI = var5;
         this.lII1l111lIl1I11IIIl11lIlI = var6;
         this.ll1IlIlIlII11lIIIl11II1Il111 = var7;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.I1lI1lII1l1111lII111l, this.I1IIl1l11Il1Il11l, this.II11IIIIllI1II, this.I1I1IIllIllIl111ll1ll, this.llIlllIl1lIlllI1llI1ll1IlI, this.lII1l111lIl1I11IIIl11lIlI, this.ll1IlIlIlII11lIIIl11II1Il111);
      }

      public float[] lI111IlI11() {
         return this.llIlllIl1lIlllI1llI1ll1IlI;
      }
   }

   public static final class l1lll11l1l {
      private final int lIIlllI1lIlIlIIlII;
      private final int l1II1Il1l1llIll11;
      private final float I1111IIl1IIlllI1l1I;
      private final float lll11IllIIl1lIlllI1IlII;
      private final float l1lIlI11lllIlllIllllllIIII;
      private final float lI1l1llI11lI11Il1llI11I;
      private final float ll1II1IIl111111;
      private final float llllllIllI1lIIlI1Il;
      private final float IllII1ll1IlII11;
      private final float l1IIIlII11l1ll;
      private final float llIIllllIlIII1III11IlII1lIl;
      private static final int __avt = 23070;

      public float I1l1l1I1I11llII11l() {
         return this.llllllIllI1lIIlI1Il;
      }

      public float l1IIl1IIl1lIlll() {
         return this.IllII1ll1IlII11;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public float I1IIIlI11Il1() {
         return this.I1111IIl1IIlllI1l1I;
      }

      public float I1I1IIII1I1II1lll11l1l1lIIlI1() {
         return this.l1IIIlII11l1ll;
      }

      public float IllllllIl1Il() {
         return this.lI1l1llI11lI11Il1llI11I;
      }

      public float IlIlI1llII1IIlII1IIlIlIllIII() {
         return this.l1lIlI11lllIlllIllllllIIII;
      }

      @Override
      public final String toString() {
         return "l1lll11l1l[" + "mode=" + this.lIIlllI1lIlIlIIlII + ", " + "horizonTicks=" + this.l1II1Il1l1llIll11 + ", " + "targetYawVelocityCountsPerTick=" + this.I1111IIl1IIlllI1l1I + ", " + "targetPitchVelocityCountsPerTick=" + this.lll11IllIIl1lIlllI1IlII + ", " + "aimX=" + this.l1lIlI11lllIlllIllllllIIII + ", " + "aimY=" + this.lI1l1llI11lI11Il1llI11I + ", " + "terminalYawCountsPerSecond=" + this.ll1II1IIl111111 + ", " + "terminalPitchCountsPerSecond=" + this.llllllIllI1lIIlI1Il + ", " + "residualYawRmsCounts=" + this.IllII1ll1IlII11 + ", " + "residualPitchRmsCounts=" + this.l1IIIlII11l1ll + ", " + "commitProbability=" + this.llIIllllIlIII1III11IlII1lIl + "]";
      }

      public l1lll11l1l(int var1, int var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, float var10, float var11) {
         this.lIIlllI1lIlIlIIlII = var1;
         this.l1II1Il1l1llIll11 = var2;
         this.I1111IIl1IIlllI1l1I = var3;
         this.lll11IllIIl1lIlllI1IlII = var4;
         this.l1lIlI11lllIlllIllllllIIII = var5;
         this.lI1l1llI11lI11Il1llI11I = var6;
         this.ll1II1IIl111111 = var7;
         this.llllllIllI1lIIlI1Il = var8;
         this.IllII1ll1IlII11 = var9;
         this.l1IIIlII11l1ll = var10;
         this.llIIllllIlIII1III11IlII1lIl = var11;
      }

      public int l11l1I1II11I1I1ll1l111II11I() {
         return this.l1II1Il1l1llIll11;
      }

      public float Il1111l11l11I11lIIl1I11() {
         return this.ll1II1IIl111111;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.lIIlllI1lIlIlIIlII, this.l1II1Il1l1llIll11, this.I1111IIl1IIlllI1l1I, this.lll11IllIIl1lIlllI1IlII, this.l1lIlI11lllIlllIllllllIIII, this.lI1l1llI11lI11Il1llI11I, this.ll1II1IIl111111, this.llllllIllI1lIIlI1Il, this.IllII1ll1IlII11, this.l1IIIlII11l1ll, this.llIIllllIlIII1III11IlII1lIl);
      }

      public float I1l11I1lllI1I1l1I1Ill1I1Il() {
         return this.lll11IllIIl1lIlllI1IlII;
      }

      public float I1IllI1l1lIIII() {
         return this.llIIllllIlIII1III11IlII1lIl;
      }

      public int l11Il1IlllIllI() {
         return this.lIIlllI1lIlIlIIlII;
      }
   }

   public static final class lIIl11l111lIIl1ll {
      private final String II11ll1lIll1llllIlIlll1Illl;
      private final float Il1lIl1llIl1;
      private final float lII1l11l1lIl1I;
      private final float llI11lllI1llI1l111Il1lIIl1I11l;
      private static final int __avt = 23070;

      @Override
      public final String toString() {
         return "lIIl11l111lIIl1ll[" + "transform=" + this.II11ll1lIll1llllIlIlll1Illl + ", " + "scale=" + this.Il1lIl1llIl1 + ", " + "mean=" + this.lII1l11l1lIl1I + ", " + "std=" + this.llI11lllI1llI1l111Il1lIIl1I11l + "]";
      }

      public float lI1IllIIII11Il11I11l11I1I1II1() {
         return this.llI11lllI1llI1l111Il1lIIl1I11l;
      }

      public float I1ll1Ill1l1I1() {
         return this.Il1lIl1llIl1;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      private lIIl11l111lIIl1ll(String var1, float var2, float var3, float var4) {
         this.II11ll1lIll1llllIlIlll1Illl = var1;
         this.Il1lIl1llIl1 = var2;
         this.lII1l11l1lIl1I = var3;
         this.llI11lllI1llI1l111Il1lIIl1I11l = var4;
      }

      public float IIlIl1llll11IIll() {
         return this.lII1l11l1lIl1I;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.II11ll1lIll1llllIlIlll1Illl, this.Il1lIl1llIl1, this.lII1l11l1lIl1I, this.llI11lllI1llI1l111Il1lIIl1I11l);
      }

      public String Il1llI1l11lIIIII1l1II() {
         return this.II11ll1lIll1llllIlIlll1Illl;
      }
   }
}
