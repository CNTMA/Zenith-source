package org.zenith;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;

public final class IIIl1llll1lIIlI1lIlII1l1lI1III {
   private static final float IlllllIIll1l1I1I11I = 16.0F;
   private final IIIl1llll1lIIlI1lIlII1l1lI1III.l1I1IlllIlI lIIll1lI1Il11lllIll;
   private final IIIl1llll1lIIlI1lIlII1l1lI1III.l1I1IlllIlI I11llIlIIl111;
   private static final String[] IIII1II1I1l11I = new String[]{"idle", "stand", "loop"};
   private static final String[] llIIIIIlIll11IlI1lIll11II = new String[]{"walk", "run", "move", "fly", "swim"};
   private static final int __avt = __aetherealVaultGate();

   public boolean II1Il11l111II11IIl(String var1, float var2, boolean var3, float[] var4) {
      IIIl1llll1lIIlI1lIlII1l1lI1III.l1I1IlllIlI var5 = var3 && this.I11llIlIIl111 != null ? this.I11llIlIIl111 : this.lIIll1lI1Il11lllIll;
      IIIl1llll1lIIlI1lIlII1l1lI1III.IllI1l1l1 var6 = var5.llllIll11l1I111III.get(var1);
      if (var6 != null && var4 != null && var4.length >= 9) {
         float var7 = var5.I1l11IIlIIIll1l1lI1II(var2);
         II1Il11l111II11IIl(var6.l1Illl1llI1IIl1ll1lIIlIllll11I, var7, var4, 0, 0.0F);
         II1Il11l111II11IIl(var6.III1lIIllIl1lI1lIll11I1l, var7, var4, 3, 0.0F);
         II1Il11l111II11IIl(var6.IIll11l1l1Il1I1IlllII11Il111, var7, var4, 6, 1.0F);
         var4[3] = -var4[3] / 16.0F;
         var4[4] /= 16.0F;
         var4[5] = -var4[5] / 16.0F;
         return true;
      } else {
         return false;
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public static IIIl1llll1lIIlI1lIlII1l1lI1III Render3DEvent(String var0) {
      if (var0 != null && !var0.isBlank()) {
         try {
            JsonElement var1 = JsonParser.parseString(var0);
            if (!var1.isJsonObject()) {
               return null;
            }

            JsonElement var2 = var1.getAsJsonObject().get("animations");
            if (var2 != null && var2.isJsonObject()) {
               LinkedHashMap var3 = new LinkedHashMap();

               for (Entry var5 : var2.getAsJsonObject().entrySet()) {
                  if (((JsonElement)var5.getValue()).isJsonObject()) {
                     var3.put((String)var5.getKey(), l1lll11l1l((String)var5.getKey(), ((JsonElement)var5.getValue()).getAsJsonObject()));
                  }
               }

               IIIl1llll1lIIlI1lIlII1l1lI1III.l1I1IlllIlI var7 = II1Il11l111II11IIl(var3, IIII1II1I1l11I, true);
               return var7 == null ? null : new IIIl1llll1lIIlI1lIlII1l1lI1III(var7, II1Il11l111II11IIl(var3, llIIIIIlIll11IlI1lIll11II, false));
            } else {
               return null;
            }
         } catch (RuntimeException var6) {
            return null;
         }
      } else {
         return null;
      }
   }

   private static void II1Il11l111II11IIl(float[] var0, int var1, float[] var2, int var3) {
      var2[var3] = var0[var1 * 3];
      var2[var3 + 1] = var0[var1 * 3 + 1];
      var2[var3 + 2] = var0[var1 * 3 + 2];
   }

   private static void II1Il11l111II11IIl(IIIl1llll1lIIlI1lIlII1l1lI1III.II1Il11l111II11IIl var0, float var1, float[] var2, int var3, float var4) {
      if (var0 == null) {
         var2[var3] = var4;
         var2[var3 + 1] = var4;
         var2[var3 + 2] = var4;
      } else {
         float[] var5 = var0.Ill1ll1lII1ll1lll;
         int var6 = var5.length - 1;
         if (var1 <= var5[0]) {
            II1Il11l111II11IIl(var0.I1l1I111Il1l1111IIl1Il, 0, var2, var3);
         } else if (var1 >= var5[var6]) {
            II1Il11l111II11IIl(var0.l1I111lII1I1, var6, var2, var3);
         } else {
            int var7 = 0;

            while (var7 < var6 && var5[var7 + 1] < var1) {
               var7++;
            }

            float var8 = var5[var7];
            float var9 = var5[var7 + 1];
            float var10 = var9 - var8 <= 1.0E-6F ? 0.0F : (var1 - var8) / (var9 - var8);
            if (var0.lIIl111Ill11lIlI11IlIl1lIIIl[var7]) {
               int var14 = Math.max(var7 - 1, 0);
               int var15 = Math.min(var7 + 2, var6);

               for (int var16 = 0; var16 < 3; var16++) {
                  var2[var3 + var16] = II1Il11l111II11IIl(
                     var0.I1l1I111Il1l1111IIl1Il[var14 * 3 + var16],
                     var0.I1l1I111Il1l1111IIl1Il[var7 * 3 + var16],
                     var0.l1I111lII1I1[(var7 + 1) * 3 + var16],
                     var0.l1I111lII1I1[var15 * 3 + var16],
                     var10
                  );
               }
            } else {
               for (int var11 = 0; var11 < 3; var11++) {
                  float var12 = var0.I1l1I111Il1l1111IIl1Il[var7 * 3 + var11];
                  float var13 = var0.l1I111lII1I1[(var7 + 1) * 3 + var11];
                  var2[var3 + var11] = var12 + (var13 - var12) * var10;
               }
            }
         }
      }
   }

   private static boolean I1I1lI111lII1(JsonObject var0, String var1) {
      try {
         return var0.has(var1) && var0.get(var1).isJsonPrimitive() && var0.get(var1).getAsBoolean();
      } catch (RuntimeException var3) {
         return false;
      }
   }

   private IIIl1llll1lIIlI1lIlII1l1lI1III(IIIl1llll1lIIlI1lIlII1l1lI1III.l1I1IlllIlI var1, IIIl1llll1lIIlI1lIlII1l1lI1III.l1I1IlllIlI var2) {
      this.lIIll1lI1Il11lllIll = var1;
      this.I11llIlIIl111 = var2;
   }

   public String lIIll1ll11111I1llII111IllI1ll() {
      if (__avt == 23070) {
         return this.I11llIlIIl111 == null ? "" : this.I11llIlIIl111.lIIIllll1IllI111I1III;
      } else {
         throw new IllegalStateException();
      }
   }

   private static float II1Il11l111II11IIl(float var0, float var1, float var2, float var3, float var4) {
      float var5 = var4 * var4;
      float var6 = var5 * var4;
      return 0.5F
         * (2.0F * var1 + (var2 - var0) * var4 + (2.0F * var0 - 5.0F * var1 + 4.0F * var2 - var3) * var5 + (3.0F * var1 - var0 - 3.0F * var2 + var3) * var6);
   }

   private static IIIl1llll1lIIlI1lIlII1l1lI1III.l1I1IlllIlI II1Il11l111II11IIl(
      Map<String, IIIl1llll1lIIlI1lIlII1l1lI1III.l1I1IlllIlI> var0, String[] var1, boolean var2
   ) {
      for (int var3 = 0; var3 < 2; var3++) {
         boolean var4 = var3 == 0;

         for (String var8 : var1) {
            for (IIIl1llll1lIIlI1lIlII1l1lI1III.l1I1IlllIlI var10 : var0.values()) {
               String var11 = var10.lIIIllll1IllI111I1III.toLowerCase(Locale.ROOT);
               if (var11.equals(var8) && !var11.contains("rare") && (var10.l11l1IlI1IIl1I1l11111l1llI1I || !var4)) {
                  return var10;
               }
            }
         }

         for (String var18 : var1) {
            for (IIIl1llll1lIIlI1lIlII1l1lI1III.l1I1IlllIlI var20 : var0.values()) {
               String var21 = var20.lIIIllll1IllI111I1III.toLowerCase(Locale.ROOT);
               if (var21.contains(var18) && !var21.contains("rare") && (var20.l11l1IlI1IIl1I1l11111l1llI1I || !var4)) {
                  return var20;
               }
            }
         }
      }

      if (!var2) {
         return null;
      }

      IIIl1llll1lIIlI1lIlII1l1lI1III.l1I1IlllIlI var12 = null;

      for (IIIl1llll1lIIlI1lIlII1l1lI1III.l1I1IlllIlI var15 : var0.values()) {
         if (var12 == null) {
            var12 = var15;
         }

         if (var15.l11l1IlI1IIl1I1l11111l1llI1I) {
            return var15;
         }
      }

      return var12;
   }

   private static IIIl1llll1lIIlI1lIlII1l1lI1III.l1I1IlllIlI l1lll11l1l(String var0, JsonObject var1) {
      HashMap var2 = new HashMap();
      float var3 = l1I1IlllIlI(var1, var2);
      float var4 = l1I1IlllIlI(var1, "animation_length", var3);
      return new IIIl1llll1lIIlI1lIlII1l1lI1III.l1I1IlllIlI(var0, I1I1lI111lII1(var1, "loop"), var4 <= 0.0F ? var3 : var4, var2);
   }

   private static float II1Il11l111II11IIl(IIIl1llll1lIIlI1lIlII1l1lI1III.II1Il11l111II11IIl var0) {
      return var0 == null ? 0.0F : var0.Ill1ll1lII1ll1lll[var0.Ill1ll1lII1ll1lll.length - 1];
   }

   private static float l1I1IlllIlI(JsonObject var0, Map<String, IIIl1llll1lIIlI1lIlII1l1lI1III.IllI1l1l1> var1) {
      JsonElement var2 = var0.get("bones");
      if (var2 != null && var2.isJsonObject()) {
         float var3 = 0.0F;

         for (Entry var5 : var2.getAsJsonObject().entrySet()) {
            if (((JsonElement)var5.getValue()).isJsonObject()) {
               JsonObject var6 = ((JsonElement)var5.getValue()).getAsJsonObject();
               IIIl1llll1lIIlI1lIlII1l1lI1III.IllI1l1l1 var7 = new IIIl1llll1lIIlI1lIlII1l1lI1III.IllI1l1l1();
               var7.l1Illl1llI1IIl1ll1lIIlIllll11I = IllI1l1l1(var6.get("rotation"));
               var7.III1lIIllIl1lI1lIll11I1l = IllI1l1l1(var6.get("position"));
               var7.IIll11l1l1Il1I1IlllII11Il111 = IllI1l1l1(var6.get("scale"));
               if (var7.l1Illl1llI1IIl1ll1lIIlIllll11I != null || var7.III1lIIllIl1lI1lIll11I1l != null || var7.IIll11l1l1Il1I1IlllII11Il111 != null) {
                  var3 = Math.max(
                     var3,
                     Math.max(
                        II1Il11l111II11IIl(var7.l1Illl1llI1IIl1ll1lIIlIllll11I),
                        Math.max(II1Il11l111II11IIl(var7.III1lIIllIl1lI1lIll11I1l), II1Il11l111II11IIl(var7.IIll11l1l1Il1I1IlllII11Il111))
                     )
                  );
                  var1.put((String)var5.getKey(), var7);
               }
            }
         }

         return var3;
      } else {
         return 0.0F;
      }
   }

   private static float l1I1IlllIlI(JsonObject var0, String var1, float var2) {
      try {
         return var0.has(var1) && var0.get(var1).isJsonPrimitive() ? var0.get(var1).getAsFloat() : var2;
      } catch (RuntimeException var4) {
         return var2;
      }
   }

   private static IIIl1llll1lIIlI1lIlII1l1lI1III.II1Il11l111II11IIl IllI1l1l1(JsonElement var0) {
      if (var0 == null) {
         return null;
      }

      if (var0.isJsonArray()) {
         float[] var14 = II1Il11l111II11IIl(var0, 0.0F);
         return new IIIl1llll1lIIlI1lIlII1l1lI1III.II1Il11l111II11IIl(new float[]{0.0F}, var14, (float[])var14.clone(), new boolean[]{false});
      }

      if (!var0.isJsonObject()) {
         return null;
      }

      JsonObject var1 = var0.getAsJsonObject();
      ArrayList var2 = new ArrayList(var1.size());

      for (Entry var4 : var1.entrySet()) {
         float var5;
         try {
            var5 = Float.parseFloat((String)var4.getKey());
         } catch (NumberFormatException var13) {
            continue;
         }

         JsonElement var6 = (JsonElement)var4.getValue();
         boolean var9 = false;
         float[] var7;
         float[] var8;
         if (var6.isJsonObject()) {
            JsonObject var10 = var6.getAsJsonObject();
            JsonElement var11 = var10.get("post");
            JsonElement var12 = var10.get("pre");
            var8 = II1Il11l111II11IIl(var11 != null ? var11 : var12, 0.0F);
            var7 = var12 != null ? II1Il11l111II11IIl(var12, 0.0F) : (float[])var8.clone();
            var9 = "catmullrom".equalsIgnoreCase(I1lIIII1III1lIlIl1l(var10, "lerp_mode"));
         } else {
            var8 = II1Il11l111II11IIl(var6, 0.0F);
            var7 = (float[])var8.clone();
         }

         var2.add(new float[]{var5, var7[0], var7[1], var7[2], var8[0], var8[1], var8[2], var9 ? 1.0F : 0.0F});
      }

      if (var2.isEmpty()) {
         return null;
      }

      var2.sort((var0x, var1x) -> Float.compare(var0x[0], var1x[0]));
      int var15 = var2.size();
      float[] var16 = new float[var15];
      float[] var17 = new float[var15 * 3];
      float[] var18 = new float[var15 * 3];
      boolean[] var19 = new boolean[var15];

      for (int var20 = 0; var20 < var15; var20++) {
         float[] var21 = (float[])var2.get(var20);
         var16[var20] = var21[0];
         var17[var20 * 3] = var21[1];
         var17[var20 * 3 + 1] = var21[2];
         var17[var20 * 3 + 2] = var21[3];
         var18[var20 * 3] = var21[4];
         var18[var20 * 3 + 1] = var21[5];
         var18[var20 * 3 + 2] = var21[6];
         var19[var20] = var21[7] != 0.0F;
      }

      return new IIIl1llll1lIIlI1lIlII1l1lI1III.II1Il11l111II11IIl(var16, var17, var18, var19);
   }

   public boolean Ill1l1IlIll() {
      return this.lIIll1lI1Il11lllIll.l11l1IlI1IIl1I1l11111l1llI1I;
   }

   private static float[] II1Il11l111II11IIl(JsonElement var0, float var1) {
      float[] var2 = new float[]{var1, var1, var1};
      if (var0 == null) {
         return var2;
      }

      if (var0.isJsonPrimitive()) {
         float var5 = l1I1IlllIlI(var0, var1);
         var2[0] = var5;
         var2[1] = var5;
         var2[2] = var5;
         return var2;
      }

      if (!var0.isJsonArray()) {
         return var2;
      }

      JsonArray var3 = var0.getAsJsonArray();

      for (int var4 = 0; var4 < 3 && var4 < var3.size(); var4++) {
         var2[var4] = l1I1IlllIlI(var3.get(var4), var1);
      }

      return var2;
   }

   private static String I1lIIII1III1lIlIl1l(JsonObject var0, String var1) {
      try {
         return var0.has(var1) && var0.get(var1).isJsonPrimitive() ? var0.get(var1).getAsString() : null;
      } catch (RuntimeException var3) {
         return null;
      }
   }

   public boolean II1Il11l111II11IIl(String var1, float var2, float[] var3) {
      return this.II1Il11l111II11IIl(var1, var2, false, var3);
   }

   private static float l1I1IlllIlI(JsonElement var0, float var1) {
      try {
         return var0.getAsFloat();
      } catch (RuntimeException var3) {
         return var1;
      }
   }

   public String name() {
      if (__avt == 23070) {
         return this.lIIll1lI1Il11lllIll.lIIIllll1IllI111I1III;
      } else {
         throw new IllegalStateException();
      }
   }

   public float lll1lI1llll1IIllIIIII1lll() {
      return this.lIIll1lI1Il11lllIll.l1Il11l1l1;
   }

   public static final class II1Il11l111II11IIl {
      private final float[] Ill1ll1lII1ll1lll;
      private final float[] l1I111lII1I1;
      private final float[] I1l1I111Il1l1111IIl1Il;
      private final boolean[] lIIl111Ill11lIlI11IlIl1lIIIl;
      private static final int __avt = 0;

      private static int __aetherealVaultGate() {
         return 0;
      }

      private II1Il11l111II11IIl(float[] var1, float[] var2, float[] var3, boolean[] var4) {
         this.Ill1ll1lII1ll1lll = var1;
         this.l1I111lII1I1 = var2;
         this.I1l1I111Il1l1111IIl1Il = var3;
         this.lIIl111Ill11lIlI11IlIl1lIIIl = var4;
      }
   }

   public static final class IllI1l1l1 {
      private IIIl1llll1lIIlI1lIlII1l1lI1III.II1Il11l111II11IIl l1Illl1llI1IIl1ll1lIIlIllll11I;
      private IIIl1llll1lIIlI1lIlII1l1lI1III.II1Il11l111II11IIl III1lIIllIl1lI1lIll11I1l;
      private IIIl1llll1lIIlI1lIlII1l1lI1III.II1Il11l111II11IIl IIll11l1l1Il1I1IlllII11Il111;
      private static final int __avt = 0;

      private static int __aetherealVaultGate() {
         return 0;
      }
   }

   public static final class l1I1IlllIlI {
      private final String lIIIllll1IllI111I1III;
      private final boolean l11l1IlI1IIl1I1l11111l1llI1I;
      private final float l1Il11l1l1;
      private final Map<String, IIIl1llll1lIIlI1lIlII1l1lI1III.IllI1l1l1> llllIll11l1I111III;
      private static final int __avt = 23070;

      private static int __aetherealVaultGate() {
         return 23070;
      }

      private float I1l11IIlIIIll1l1lI1II(float var1) {
         if (__avt == 23070) {
            if (this.l1Il11l1l1 <= 0.0F) {
               return 0.0F;
            }

            float var2 = var1 % this.l1Il11l1l1;
            return var2 < 0.0F ? var2 + this.l1Il11l1l1 : var2;
         } else {
            throw new IllegalStateException();
         }
      }

      private l1I1IlllIlI(String var1, boolean var2, float var3, Map<String, IIIl1llll1lIIlI1lIlII1l1lI1III.IllI1l1l1> var4) {
         this.lIIIllll1IllI111I1III = var1;
         this.l11l1IlI1IIl1I1l11111l1llI1I = var2;
         this.l1Il11l1l1 = var3;
         this.llllIll11l1I111III = var4;
      }
   }
}
