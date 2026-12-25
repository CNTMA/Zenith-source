package org.zenith;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public final class I1lIII1I1l1I {
   public static final int IIl1lII1I1lI11l1lIllIll = 11;
   public static final int Il1lIIl1l1l1I1Il1II11I1 = 50;
   private static final String IIlIl11l1IIII1Illll1l1 = "/assets/zenith/pointclick/point_click_dqn.json";
   private static final Path l1llIll111l1lllI1I = Path.of("point_click_dqn.json");
   private final float[][] IIII111Ill1I1IIl11ll1l1Ill;
   private final float[] Ill1IlIIIllll11l1;
   private final float[][] Ill11lIlIIIIlI11;
   private final float[] l1I1l1ll1llII111I11II1IlI1;
   private static final int __avt = __aetherealVaultGate();

   public static I1lIII1I1l1I IIlIl1I1IIII1I() {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      I1lIII1I1l1I var0 = IIlIlll11I1III1IIlIl111111ll(l1llIll111l1lllI1I);
      if (var0 != null) {
         return var0;
      }

      try (InputStream var1 = I1lIII1I1l1I.class.getResourceAsStream("/assets/zenith/pointclick/point_click_dqn.json")) {
         return var1 == null
            ? null
            : I1lIl1lIIl1l111lllIlIIlIIlI1(new String(var1.readAllBytes(), StandardCharsets.UTF_8), "/assets/zenith/pointclick/point_click_dqn.json");
      } catch (Throwable var6) {
         System.err.println("[PointClick] failed to load /assets/zenith/pointclick/point_click_dqn.json: " + var6);
         return null;
      }
   }

   private static I1lIII1I1l1I I1lIl1lIIl1l111lllIlIIlIIlI1(String var0, String var1) {
      JsonObject var2 = JsonParser.parseString(var0).getAsJsonObject();
      if (var2.get("format_version").getAsInt() == 1 && "point_and_click_dqn".equals(var2.get("model").getAsString())) {
         JsonObject var3 = var2.getAsJsonObject("architecture");
         IllI1l1l1(var3.get("input").getAsInt() == 11, "input size");
         IllI1l1l1(var3.get("output").getAsInt() == 50, "output size");
         int var4 = var3.get("hidden").getAsInt();
         JsonObject var5 = var2.getAsJsonObject("weights");
         I1lIII1I1l1I var6 = new I1lIII1I1l1I(
            II1Il11l111II11IIl(var5.getAsJsonArray("hidden_kernel"), 11, var4),
            l1I1IlllIlI(var5.getAsJsonArray("hidden_bias"), var4),
            II1Il11l111II11IIl(var5.getAsJsonArray("output_kernel"), var4, 50),
            l1I1IlllIlI(var5.getAsJsonArray("output_bias"), 50)
         );
         II1Il11l111II11IIl(var6, var2.getAsJsonArray("parity"));
         System.out.println("[PointClick] loaded DQN " + var1 + " (11x" + var4 + "x50)");
         return var6;
      } else {
         throw new IllegalStateException("unsupported point-click policy artifact");
      }
   }

   private static I1lIII1I1l1I IIlIlll11I1III1IIlIl111111ll(Path var0) {
      if (__avt == 23070) {
         try {
            return !Files.isRegularFile(var0)
               ? null
               : I1lIl1lIIl1l111lllIlIIlIIlI1(Files.readString(var0, StandardCharsets.UTF_8), var0.toAbsolutePath().toString());
         } catch (Throwable var2) {
            System.err.println("[PointClick] failed to load " + var0 + ": " + var2);
            return null;
         }
      } else {
         throw new IllegalStateException();
      }
   }

   public float[] I1l1llll1llIlIl1II11II(float[] var1) {
      if (var1.length != 11) {
         throw new IllegalArgumentException("expected 11 inputs");
      }

      float[] var2 = new float[this.Ill1IlIIIllll11l1.length];

      for (int var3 = 0; var3 < var2.length; var3++) {
         float var4 = this.Ill1IlIIIllll11l1[var3];

         for (int var5 = 0; var5 < var1.length; var5++) {
            var4 += var1[var5] * this.IIII111Ill1I1IIl11ll1l1Ill[var5][var3];
         }

         var2[var3] = Math.max(var4, 0.0F);
      }

      float[] var6 = (float[])this.l1I1l1ll1llII111I11II1IlI1.clone();

      for (int var7 = 0; var7 < var6.length; var7++) {
         for (int var8 = 0; var8 < var2.length; var8++) {
            var6[var7] += var2[var8] * this.Ill11lIlIIIIlI11[var8][var7];
         }
      }

      return var6;
   }

   public int SkullItemFilter(float[] var1) {
      float[] var2 = this.I1l1llll1llIlIl1II11II(var1);
      int var3 = 0;

      for (int var4 = 1; var4 < var2.length; var4++) {
         if (var2[var4] > var2[var3]) {
            var3 = var4;
         }
      }

      return var3;
   }

   private static float[][] II1Il11l111II11IIl(JsonArray var0, int var1, int var2) {
      IllI1l1l1(var0.size() == var1, "matrix rows");
      float[][] var3 = new float[var1][var2];

      for (int var4 = 0; var4 < var1; var4++) {
         var3[var4] = l1I1IlllIlI(var0.get(var4).getAsJsonArray(), var2);
      }

      return var3;
   }

   private static void II1Il11l111II11IIl(I1lIII1I1l1I var0, JsonArray var1) {
      for (int var2 = 0; var2 < var1.size(); var2++) {
         JsonObject var3 = var1.get(var2).getAsJsonObject();
         float[] var4 = l1I1IlllIlI(var3.getAsJsonArray("input"), 11);
         float[] var5 = l1I1IlllIlI(var3.getAsJsonArray("q_values"), 50);
         float[] var6 = var0.I1l1llll1llIlIl1II11II(var4);
         float var7 = 0.0F;

         for (int var8 = 0; var8 < var6.length; var8++) {
            var7 = Math.max(var7, Math.abs(var6[var8] - var5[var8]));
         }

         IllI1l1l1(var7 <= 0.002F, "parity case " + var2 + ", error=" + var7);
         IllI1l1l1(var0.SkullItemFilter(var4) == var3.get("action").getAsInt(), "parity action " + var2);
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private I1lIII1I1l1I(float[][] var1, float[] var2, float[][] var3, float[] var4) {
      this.IIII111Ill1I1IIl11ll1l1Ill = var1;
      this.Ill1IlIIIllll11l1 = var2;
      this.Ill11lIlIIIIlI11 = var3;
      this.l1I1l1ll1llII111I11II1IlI1 = var4;
   }

   private static void IllI1l1l1(boolean var0, String var1) {
      if (!var0) {
         throw new IllegalStateException("invalid point-click artifact: " + var1);
      }
   }

   private static float[] l1I1IlllIlI(JsonArray var0, int var1) {
      IllI1l1l1(var0.size() == var1, "vector length");
      float[] var2 = new float[var1];

      for (int var3 = 0; var3 < var1; var3++) {
         var2[var3] = var0.get(var3).getAsFloat();
      }

      return var2;
   }
}
