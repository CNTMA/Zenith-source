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

public final class I1llI1lI1II1l1lI1IlIl {
   public static final String lIIIll11lI1IlI111IlI = "neuraim_java_ghost_actor_v1";
   public static final String I1I1lIIlIl11lIIl11l1111l11I1 = "neuraim_ghost_actor_v1.json";
   public static final int ll11ll1I1IllIlllIII11 = 0;
   public static final int II111l1Ill = 1;
   public static final int ll11llIllI1lI = 2;
   public static final int llIlIlllII1llIlII11lll1II1llI1 = 3;
   public static final int II1lIlI1Il = 4;
   private final String[] lI1Illl111II11111lllllII1Il1l;
   private final float[] llIIl11I11I1lllllIlIlII1I;
   private final int Il1I1llIIIlIlIllllllIIIlI1;
   private final int IIIIl11lII1I1lIllIl;
   private final int IllI11l1III;
   private final int l1llI1lI1l1I1lIIl1lIll;
   private final int l1llIlI1Il;
   private final float[][] l1lllIIll1llI11llII1I1IIIII;
   private final float[][] IIlI1I1IIl1IllllllI1IIIl;
   private final float[][] IIIl111Ill;
   private final float[] ll11l1lIIlII1lIlI1lIlI;
   private final float[] Il1Illlll11l1l1l11Il1;
   private final float[] l1I1lllll1I1Il11;
   private final float[] I1IIII1IlllI1II1lI;
   private final double lllIlIIllIl1lI1l1lI1lll1IIl;
   private final double lllI1l1111IIIl1lII1IIlIIl;
   private final double I1llIIlll11lIllIll;
   private final double I1II11llII1Illl1IlIII111IIl;
   private final double l1l11111lllIll1II;
   private final double IlllIlI1lIl;
   private final double IlIl1I1I1l1lI11I1llI;
   private final double lI11ll111l;
   private static final int __avt = 23070;

   private static JsonObject I1l11IIlIIIll1l1lI1II(JsonObject var0, String var1) {
      JsonElement var2 = var0.get(var1);
      IllI1l1l1(var2 != null && var2.isJsonObject(), "missing object " + var1);
      return var2.getAsJsonObject();
   }

   public String[] IlI1ll1l11IlllI111lIlIll111llI() {
      return (String[])this.lI1Illl111II11111lllllII1Il1l.clone();
   }

   public static I1llI1lI1II1l1lI1IlIl III1IIII111l() {
      for (Path var1 : List.of(
         Path.of("models", "neuraim_ghost_actor_v1.json"),
         Path.of("run", "models", "neuraim_ghost_actor_v1.json"),
         Path.of("neuraim_ghost_actor_v1.json"),
         Path.of("..", "models", "neuraim_ghost_actor_v1.json")
      )) {
         if (Files.isRegularFile(var1)) {
            try {
               I1llI1lI1II1l1lI1IlIl var2 = I1lIl1lIIl1l111lllIlIIlIIlI1(var1);
               System.out.println("[Neuraim] Loaded ghost actor " + var1.toAbsolutePath());
               return var2;
            } catch (IOException var4) {
               System.err.println("[Neuraim] Failed to load " + var1 + ": " + var4.getMessage());
            }
         }
      }

      InputStream var5 = l1l11lll1IIIlll11I1IIlI.lIIIIIll1IIlIllIIl11IlllI1ll("neuraim_ghost_actor_v1.json");
      if (var5 != null) {
         try {
            return l11II1IIl1IIlIll1IIl(var5);
         } catch (IOException var3) {
            System.err.println("[Neuraim] Bundled ghost actor is invalid: " + var3.getMessage());
         }
      }

      System.err.println("[Neuraim] neuraim_ghost_actor_v1.json not found; TestRotationModeV4 disabled");
      return null;
   }

   public double l1I11I1Il1IIll1IlllIllIl11l() {
      return this.IlIl1I1I1l1lI11I1llI;
   }

   private static double CaptchaLogger(JsonObject var0, String var1) {
      JsonElement var2 = var0.get(var1);
      IllI1l1l1(var2 != null && var2.isJsonPrimitive(), "missing number " + var1);
      return var2.getAsDouble();
   }

   public double l1l1Il111I1() {
      return this.IlllIlI1lIl;
   }

   public I1llI1lI1II1l1lI1IlIl.II1Il11l111II11IIl I1I1lI111lII1(float[][] var1) {
      IllI1l1l1(var1 != null && var1.length == this.Il1I1llIIIlIlIllllllIIIlI1, "history tick count mismatch");
      float[] var2 = new float[this.IllI11l1III];
      int var3 = 0;

      for (float[] var7 : var1) {
         IllI1l1l1(var7 != null && var7.length == this.IIIIl11lII1I1lIllIl, "history channel width mismatch");

         for (int var8 = 0; var8 < this.IIIIl11lII1I1lIllIl; var8++) {
            var2[var3++] = var7[var8] / this.llIIl11I11I1lllllIlIlII1I[var8];
         }
      }

      float[] var13 = IlIlII1l1lI1I1l1III1llllI1111(
         II1Il11l111II11IIl(this.l1lllIIll1llI11llII1I1IIIII, this.ll11l1lIIlII1lIlI1lIlI, var2, this.l1llI1lI1l1I1lIIl1lIll)
      );
      float[] var14 = IlIlII1l1lI1I1l1III1llllI1111(
         II1Il11l111II11IIl(this.IIlI1I1IIl1IllllllI1IIIl, this.Il1Illlll11l1l1l11Il1, var13, this.l1llI1lI1l1I1lIIl1lIll)
      );
      float[] var15 = II1Il11l111II11IIl(this.IIIl111Ill, this.l1I1lllll1I1Il11, var14, this.l1I1lllll1I1Il11.length);
      double[] var16 = new double[var15.length];

      for (int var17 = 0; var17 < var15.length; var17++) {
         var16[var17] = Math.tanh(var15[var17]) * this.I1IIII1IlllI1II1lI[var17];
      }

      boolean var18 = var16[4] > 0.0;
      long var9 = var18 ? 0L : Math.round(I1lIIII1III1lIlIl1l(var16[0], -this.lllI1l1111IIIl1lII1IIlIIl, this.lllI1l1111IIIl1lII1IIlIIl));
      long var11 = var18 ? 0L : Math.round(I1lIIII1III1lIlIl1l(var16[1], -this.I1llIIlll11lIllIll, this.I1llIIlll11lIllIll));
      return new I1llI1lI1II1l1lI1IlIl.II1Il11l111II11IIl(
         (int)var9, (int)var11, this.CloudSocial(var16[2]), this.CloudSocial(var16[3]), var18
      );
   }

   private static void IllI1l1l1(boolean var0, String var1) {
      if (!var0) {
         throw new IllegalStateException(var1);
      }
   }

   private static float[][] II1Il11l111II11IIl(JsonObject var0, String var1, int var2, int var3) {
      JsonArray var4 = lIIl11l111lIIl1ll(var0, var1);
      IllI1l1l1(var4.size() == var2, var1 + " must have " + var2 + " rows, got " + var4.size());
      float[][] var5 = new float[var2][var3];

      for (int var6 = 0; var6 < var2; var6++) {
         JsonArray var7 = var4.get(var6).getAsJsonArray();
         IllI1l1l1(var7.size() == var3, var1 + " row " + var6 + " must have " + var3 + " columns");

         for (int var8 = 0; var8 < var3; var8++) {
            var5[var6][var8] = var7.get(var8).getAsFloat();
         }
      }

      return var5;
   }

   public static I1llI1lI1II1l1lI1IlIl l11II1IIl1IIlIll1IIl(InputStream var0) throws IOException {
      if (__avt == 23070) {
         try (InputStreamReader var1 = new InputStreamReader(var0, StandardCharsets.UTF_8)) {
            return I1lIIII1III1lIlIl1l(var1);
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private static JsonArray lIIl11l111lIIl1ll(JsonObject var0, String var1) {
      JsonElement var2 = var0.get(var1);
      IllI1l1l1(var2 != null && var2.isJsonArray(), "missing array " + var1);
      return var2.getAsJsonArray();
   }

   public int I1II1IlI1I1ll1l1I11I1ll1() {
      return this.IIIIl11lII1I1lIllIl;
   }

   private static int SkullItemFilter(JsonObject var0, String var1) {
      return (int)CaptchaLogger(var0, var1);
   }

   public int lllII1l1IlI1l() {
      return this.l1llIlI1Il;
   }

   private static float[] IlIlII1l1lI1I1l1III1llllI1111(float[] var0) {
      for (int var1 = 0; var1 < var0.length; var1++) {
         if (var0[var1] < 0.0F) {
            var0[var1] = 0.0F;
         }
      }

      return var0;
   }

   private static double I1lIIII1III1lIlIl1l(double var0, double var2, double var4) {
      return Math.max(var2, Math.min(var4, var0));
   }

   public static I1llI1lI1II1l1lI1IlIl I1lIl1lIIl1l111lllIlIIlIIlI1(Path var0) throws IOException {
      if (__avt == 23070) {
         try (BufferedReader var1 = Files.newBufferedReader(var0, StandardCharsets.UTF_8)) {
            return I1lIIII1III1lIlIl1l(var1);
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private I1llI1lI1II1l1lI1IlIl(JsonObject var1) {
      IllI1l1l1("neuraim_java_ghost_actor_v1".equals(I1lIIII1III1lIlIl1l(var1, "format")), "unexpected ghost actor format");
      JsonObject var2 = I1l11IIlIIIll1l1lI1II(var1, "observation");
      JsonArray var3 = lIIl11l111lIIl1ll(var2, "channels");
      this.lI1Illl111II11111lllllII1Il1l = new String[var3.size()];

      for (int var4 = 0; var4 < var3.size(); var4++) {
         this.lI1Illl111II11111lllllII1Il1l[var4] = var3.get(var4).getAsString();
      }

      this.IIIIl11lII1I1lIllIl = this.lI1Illl111II11111lllllII1Il1l.length;
      this.llIIl11I11I1lllllIlIlII1I = IllI1l1l1(var2, "scale", this.IIIIl11lII1I1lIllIl);
      this.Il1I1llIIIlIlIllllllIIIlI1 = SkullItemFilter(var2, "frames");
      this.l1llIlI1Il = SkullItemFilter(var2, "target_delay_ticks");
      IllI1l1l1("concatenated_oldest_first".equals(I1lIIII1III1lIlIl1l(var2, "layout")), "unsupported observation layout");
      IllI1l1l1(this.Il1I1llIIIlIlIllllllIIIlI1 >= 1 && this.IIIIl11lII1I1lIllIl >= 1, "empty observation contract");
      this.IllI11l1III = this.Il1I1llIIIlIlIllllllIIIlI1 * this.IIIIl11lII1I1lIllIl;
      JsonObject var9 = I1l11IIlIIIll1l1lI1II(var1, "network");
      this.l1llI1lI1l1I1lIIl1lIll = SkullItemFilter(var9, "hidden");
      IllI1l1l1("relu".equals(I1lIIII1III1lIlIl1l(var9, "activation")), "unsupported activation");
      JsonObject var5 = I1l11IIlIIIll1l1lI1II(var9, "weights");
      this.l1lllIIll1llI11llII1I1IIIII = II1Il11l111II11IIl(var5, "body.0.weight", this.l1llI1lI1l1I1lIIl1lIll, this.IllI11l1III);
      this.ll11l1lIIlII1lIlI1lIlI = IllI1l1l1(var5, "body.0.bias", this.l1llI1lI1l1I1lIIl1lIll);
      this.IIlI1I1IIl1IllllllI1IIIl = II1Il11l111II11IIl(var5, "body.2.weight", this.l1llI1lI1l1I1lIIl1lIll, this.l1llI1lI1l1I1lIIl1lIll);
      this.Il1Illlll11l1l1l11Il1 = IllI1l1l1(var5, "body.2.bias", this.l1llI1lI1l1I1lIIl1lIll);
      JsonObject var6 = I1l11IIlIIIll1l1lI1II(var1, "action");
      JsonArray var7 = lIIl11l111lIIl1ll(var6, "order");
      IllI1l1l1(
         var7.size() == 5
            && "yaw_counts".equals(var7.get(0).getAsString())
            && "pitch_counts".equals(var7.get(1).getAsString())
            && "forward".equals(var7.get(2).getAsString())
            && "sideways".equals(var7.get(3).getAsString())
            && "hold".equals(var7.get(4).getAsString()),
         "unexpected action channel order"
      );
      this.IIIl111Ill = II1Il11l111II11IIl(var5, "mean.weight", var7.size(), this.l1llI1lI1l1I1lIIl1lIll);
      this.l1I1lllll1I1Il11 = IllI1l1l1(var5, "mean.bias", var7.size());
      this.I1IIII1IlllI1II1lI = IllI1l1l1(var6, "scale", var7.size());
      this.lllIlIIllIl1lI1l1lI1lll1IIl = CaptchaLogger(var6, "mouse_degrees_per_count");
      this.lllI1l1111IIIl1lII1IIlIIl = CaptchaLogger(var6, "yaw_cap_counts");
      this.I1llIIlll11lIllIll = CaptchaLogger(var6, "pitch_cap_counts");
      this.I1II11llII1Illl1IlIII111IIl = CaptchaLogger(var6, "key_threshold");
      IllI1l1l1(this.lllIlIIllIl1lI1l1lI1lll1IIl > 0.0 && this.lllI1l1111IIIl1lII1IIlIIl > 0.0 && this.I1llIIlll11lIllIll > 0.0, "non-positive action geometry");
      JsonObject var8 = I1l11IIlIIIll1l1lI1II(I1l11IIlIIIll1l1lI1II(var1, "server_side_rules"), "attack");
      this.l1l11111lllIll1II = CaptchaLogger(var8, "recharge_per_tick");
      this.IlllIlI1lIl = CaptchaLogger(var8, "threshold_low");
      this.IlIl1I1I1l1lI11I1llI = CaptchaLogger(var8, "threshold_high");
      this.lI11ll111l = CaptchaLogger(var8, "full_charge_probability");
      IllI1l1l1(this.l1l11111lllIll1II > 0.0, "non-positive attack recharge");
   }

   private int CloudSocial(double var1) {
      if (var1 > this.I1II11llII1Illl1IlIII111IIl) {
         return 1;
      } else {
         return var1 < -this.I1II11llII1Illl1IlIII111IIl ? -1 : 0;
      }
   }

   private static float[] IllI1l1l1(JsonObject var0, String var1, int var2) {
      JsonArray var3 = lIIl11l111lIIl1ll(var0, var1);
      IllI1l1l1(var3.size() == var2, var1 + " must have " + var2 + " entries, got " + var3.size());
      float[] var4 = new float[var2];

      for (int var5 = 0; var5 < var2; var5++) {
         var4[var5] = var3.get(var5).getAsFloat();
      }

      return var4;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private static I1llI1lI1II1l1lI1IlIl I1lIIII1III1lIlIl1l(Reader var0) throws IOException {
      try {
         JsonObject var1 = (JsonObject)new Gson().fromJson(var0, JsonObject.class);
         IllI1l1l1(var1 != null, "empty model JSON");
         return new I1llI1lI1II1l1lI1IlIl(var1);
      } catch (RuntimeException var2) {
         throw new IOException("invalid ghost actor: " + var2.getMessage(), var2);
      }
   }

   public double Ill1I1I11IlI11lI11l() {
      return this.lI11ll111l;
   }

   private static float[] II1Il11l111II11IIl(float[][] var0, float[] var1, float[] var2, int var3) {
      float[] var4 = new float[var3];

      for (int var5 = 0; var5 < var3; var5++) {
         float[] var6 = var0[var5];
         float var7 = var1[var5];

         for (int var8 = 0; var8 < var6.length; var8++) {
            var7 += var6[var8] * var2[var8];
         }

         var4[var5] = var7;
      }

      return var4;
   }

   public double ll1II1l1lII11IlII1() {
      return this.lllIlIIllIl1lI1l1lI1lll1IIl;
   }

   private static String I1lIIII1III1lIlIl1l(JsonObject var0, String var1) {
      JsonElement var2 = var0.get(var1);
      IllI1l1l1(var2 != null && var2.isJsonPrimitive(), "missing string " + var1);
      return var2.getAsString();
   }

   public int Il1Ill11IllII1() {
      return this.Il1I1llIIIlIlIllllllIIIlI1;
   }

   public double l11l111lIlIl1llI1Il1I1Il() {
      return this.l1l11111lllIll1II;
   }

   public static final class II1Il11l111II11IIl {
      private final int llIlllll11IIII1llIIII1llI;
      private final int II1l11II1I1l;
      private final int I1lIII1l1;
      private final int l1Il1llI1l1II1ll11llI11I;
      private final boolean IIll1llIlllI11llIllII1ll1l;
      private static final int __avt = 23070;

      public int I1l1Illl1l11() {
         return this.II1l11II1I1l;
      }

      public boolean I1lllI1I1II11I() {
         return this.IIll1llIlllI11llIllII1ll1l;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public int l1lllI1lIIII1l() {
         return this.l1Il1llI1l1II1ll11llI11I;
      }

      @Override
      public final String toString() {
         return "II1Il11l111II11IIl[" + "yawCounts=" + this.llIlllll11IIII1llIIII1llI + ", " + "pitchCounts=" + this.II1l11II1I1l + ", " + "forward=" + this.I1lIII1l1 + ", " + "sideways=" + this.l1Il1llI1l1II1ll11llI11I + ", " + "hold=" + this.IIll1llIlllI11llIllII1ll1l + "]";
      }

      public int ll1Il11I1I1IlIl() {
         return this.I1lIII1l1;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.llIlllll11IIII1llIIII1llI, this.II1l11II1I1l, this.I1lIII1l1, this.l1Il1llI1l1II1ll11llI11I, this.IIll1llIlllI11llIllII1ll1l);
      }

      public int lI1l11Il111IIllIII1l1() {
         return this.llIlllll11IIII1llIIII1llI;
      }

      public II1Il11l111II11IIl(int var1, int var2, int var3, int var4, boolean var5) {
         this.llIlllll11IIII1llIIII1llI = var1;
         this.II1l11II1I1l = var2;
         this.I1lIII1l1 = var3;
         this.l1Il1llI1l1II1ll11llI11I = var4;
         this.IIll1llIlllI11llIllII1ll1l = var5;
      }
   }
}
