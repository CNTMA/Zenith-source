package org.zenith;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;
import org.mozilla.javascript.Scriptable;

public final class llI1l111111I1lll1IIl11lllIIl1 {
   private static final float l1lII1lI11IlI1I1lIl1lII = 16.0F;
   private static final int __avt = 23070;

   private static float[] II1Il11l111II11IIl(String var0, int var1, float var2) {
      float[] var3 = new float[var1];
      Arrays.fill(var3, var2);
      if (var0 != null && !var0.isBlank()) {
         String[] var4 = var0.split(",");

         for (int var5 = 0; var5 < var1 && var5 < var4.length; var5++) {
            try {
               var3[var5] = Float.parseFloat(var4[var5].strip());
            } catch (NumberFormatException var7) {
            }
         }

         return var3;
      } else {
         return var3;
      }
   }

   public static lll11lIl1IlllI11lIlI1IlIlIIIIl NbtItemFilter(String var0, String var1) {
      if (__avt == 23070) {
         lll11lIl1IlllI11lIlI1IlIlIIIIl.l1I1IlllIlI var2 = new lll11lIl1IlllI11lIlI1IlIlIIIIl.l1I1IlllIlI();
         JsonObject var3 = null;

         try {
            var3 = I1l11IIlIIIll1l1lI1II(JsonParser.parseString(var0).getAsJsonObject(), "Techne");
         } catch (RuntimeException var10) {
         }

         if (var3 == null) {
            return var2.ll1I1IlIIIIII();
         }

         HashSet var4 = new HashSet();
         int var5 = 0;

         for (JsonElement var7 : l1I1IlllIlI(var3.get("Models"))) {
            if (var7.isJsonObject()) {
               JsonObject var8 = var7.getAsJsonObject();
               JsonObject var9 = I1l11IIlIIIll1l1lI1II(var8, "Model");
               II1Il11l111II11IIl(var2, var9 == null ? var8 : var9, var1, var4, var5++);
            }
         }

         return var2.ll1I1IlIIIIII();
      } else {
         throw new IllegalStateException();
      }
   }

   public static lll11lIl1IlllI11lIlI1IlIlIIIIl II1l11Il1I1I(String var0) {
      if (__avt == 23070) {
         return NbtItemFilter(var0, null);
      } else {
         throw new IllegalStateException();
      }
   }

   private static JsonObject I1l11IIlIIIll1l1lI1II(JsonObject var0, String var1) {
      return var0 != null && var0.has(var1) && var0.get(var1).isJsonObject() ? var0.getAsJsonObject(var1) : null;
   }

   private static float[] II1Il11l111II11IIl(float[] var0, float[] var1, boolean var2, int var3, float var4, float var5) {
      float var6 = var1[0];
      float var7 = var1[1];
      float var8 = var1[2];
      float var9;
      float var10;
      float var11;
      float var12;
      switch (var3) {
         case 0:
            var9 = var0[0] + var8 + var6 + var8;
            var10 = var0[1] + var8;
            var11 = var6;
            var12 = var7;
            break;
         case 1:
            var9 = var0[0] + var8;
            var10 = var0[1] + var8;
            var11 = var6;
            var12 = var7;
            break;
         case 2:
            var9 = var0[0];
            var10 = var0[1] + var8;
            var11 = var8;
            var12 = var7;
            break;
         case 3:
            var9 = var0[0] + var8 + var6;
            var10 = var0[1] + var8;
            var11 = var8;
            var12 = var7;
            break;
         case 4:
            var9 = var0[0] + var8;
            var10 = var0[1];
            var11 = var6;
            var12 = var8;
            break;
         default:
            var9 = var0[0] + var8 + var6;
            var10 = var0[1];
            var11 = var6;
            var12 = var8;
      }

      float var13 = var9 / var4;
      float var14 = var10 / var5;
      float var15 = (var9 + var11) / var4;
      float var16 = (var10 + var12) / var5;
      if (var2) {
         float var17 = var13;
         var13 = var15;
         var15 = var17;
      }

      return new float[]{var13, var16, var15, var16, var15, var14, var13, var14};
   }

   private llI1l111111I1lll1IIl11lllIIl1() {
   }

   private static JsonArray l1I1IlllIlI(JsonElement var0) {
      if (var0 == null || var0.isJsonNull()) {
         return new JsonArray();
      }

      if (var0.isJsonArray()) {
         return var0.getAsJsonArray();
      }

      JsonArray var1 = new JsonArray(1);
      var1.add(var0);
      return var1;
   }

   private static Object II1Il11l111II11IIl(Scriptable var0, Object[] var1) {
      return null;
   }

   private static void II1Il11l111II11IIl(lll11lIl1IlllI11lIlI1IlIlIIIIl.l1I1IlllIlI var0, JsonObject var1, String var2, Set<String> var3, int var4) {
      String var5 = var2 != null && !var2.isBlank() ? var2 : l1I1IlllIlI(var1, "@texture", "");
      int var6 = var0.l1I1lII1llI1Il1I11lII1lll(var5);
      float[] var7 = II1Il11l111II11IIl(l1I1IlllIlI(var1, "TextureSize", ""), 2, 0.0F);
      float var8 = var7[0] > 0.0F ? var7[0] : 64.0F;
      float var9 = var7[1] > 0.0F ? var7[1] : 32.0F;
      float[] var10 = II1Il11l111II11IIl(l1I1IlllIlI(var1, "GlScale", ""), 3, 1.0F);

      for (int var11 = 0; var11 < 3; var11++) {
         if (var10[var11] == 0.0F) {
            var10[var11] = 1.0F;
         }
      }

      int var15 = var0.II1Il11l111II11IIl(II1Il11l111II11IIl(var3, l1I1IlllIlI(var1, "Name", "model" + var4)), -1, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
      JsonObject var12 = I1l11IIlIIIll1l1lI1II(var1, "Geometry");
      if (var12 != null) {
         for (JsonElement var14 : l1I1IlllIlI(var12.get("Shape"))) {
            if (var14.isJsonObject()) {
               II1Il11l111II11IIl(var0, var15, var6, var14.getAsJsonObject(), var3, var10, var8, var9);
            }
         }
      }
   }

   private static void II1Il11l111II11IIl(
      lll11lIl1IlllI11lIlI1IlIlIIIIl.l1I1IlllIlI var0, int var1, int var2, JsonObject var3, Set<String> var4, float[] var5, float var6, float var7
   ) {
      float[] var8 = II1Il11l111II11IIl(l1I1IlllIlI(var3, "Position", ""), 3, 0.0F);
      float[] var9 = II1Il11l111II11IIl(l1I1IlllIlI(var3, "Offset", ""), 3, 0.0F);
      float[] var10 = II1Il11l111II11IIl(l1I1IlllIlI(var3, "Size", ""), 3, 0.0F);
      float[] var11 = II1Il11l111II11IIl(l1I1IlllIlI(var3, "Rotation", ""), 3, 0.0F);
      float[] var12 = II1Il11l111II11IIl(l1I1IlllIlI(var3, "TextureOffset", ""), 2, 0.0F);
      boolean var13 = "true".equals(l1I1IlllIlI(var3, "IsMirrored", "False").strip().toLowerCase(Locale.ROOT));
      int var14 = var0.II1Il11l111II11IIl(
         II1Il11l111II11IIl(var4, l1I1IlllIlI(var3, "@Name", "shape")),
         var1,
         II1Il11l111II11IIl(var8[0], var5[0]),
         II1Il11l111II11IIl(var8[1], var5[1]),
         II1Il11l111II11IIl(var8[2], var5[2]),
         (float)(-Math.toDegrees(var11[0])),
         (float)Math.toDegrees(var11[1]),
         (float)(-Math.toDegrees(var11[2]))
      );
      float[] var15 = new float[3];
      float[] var16 = new float[3];

      for (int var17 = 0; var17 < 3; var17++) {
         float var18 = II1Il11l111II11IIl(var8[var17] + var9[var17], var5[var17]);
         float var19 = II1Il11l111II11IIl(var8[var17] + var9[var17] + var10[var17], var5[var17]);
         var15[var17] = Math.min(var18, var19);
         var16[var17] = Math.max(var18, var19);
      }

      float var24 = var15[0];
      float var25 = var15[1];
      float var26 = var15[2];
      float var20 = var16[0];
      float var21 = var16[1];
      float var22 = var16[2];
      float[][] var23 = new float[][]{
         {var24, var25, var26},
         {var20, var25, var26},
         {var20, var21, var26},
         {var24, var21, var26},
         {var24, var25, var22},
         {var20, var25, var22},
         {var20, var21, var22},
         {var24, var21, var22}
      };
      II1Il11l111II11IIl(var0, var14, var2, var23, 5, 4, 7, 6, II1Il11l111II11IIl(var12, var10, var13, 0, var6, var7));
      II1Il11l111II11IIl(var0, var14, var2, var23, 0, 1, 2, 3, II1Il11l111II11IIl(var12, var10, var13, 1, var6, var7));
      II1Il11l111II11IIl(var0, var14, var2, var23, 4, 0, 3, 7, II1Il11l111II11IIl(var12, var10, var13, 2, var6, var7));
      II1Il11l111II11IIl(var0, var14, var2, var23, 1, 5, 6, 2, II1Il11l111II11IIl(var12, var10, var13, 3, var6, var7));
      II1Il11l111II11IIl(var0, var14, var2, var23, 3, 2, 6, 7, II1Il11l111II11IIl(var12, var10, var13, 4, var6, var7));
      II1Il11l111II11IIl(var0, var14, var2, var23, 4, 5, 1, 0, II1Il11l111II11IIl(var12, var10, var13, 5, var6, var7));
   }

   private static void II1Il11l111II11IIl(
      lll11lIl1IlllI11lIlI1IlIlIIIIl.l1I1IlllIlI var0, int var1, int var2, float[][] var3, int var4, int var5, int var6, int var7, float[] var8
   ) {
      int[] var9 = new int[]{var4, var5, var6, var7};
      float[] var10 = new float[12];

      for (int var11 = 0; var11 < 4; var11++) {
         var10[var11 * 3] = var3[var9[var11]][0];
         var10[var11 * 3 + 1] = var3[var9[var11]][1];
         var10[var11 * 3 + 2] = var3[var9[var11]][2];
      }

      var0.II1Il11l111II11IIl(var1, var2, var10, var8, null);
   }

   private static float II1Il11l111II11IIl(float var0, float var1) {
      return -var0 * var1 / 16.0F;
   }

   private static String l1I1IlllIlI(JsonObject var0, String var1, String var2) {
      try {
         return var0 != null && var0.has(var1) && var0.get(var1).isJsonPrimitive() ? var0.get(var1).getAsString() : var2;
      } catch (RuntimeException var4) {
         return var2;
      }
   }

   private static String II1Il11l111II11IIl(Set<String> var0, String var1) {
      String var2 = var1 != null && !var1.isBlank() ? var1 : "bone";
      String var3 = var2;
      int var4 = 2;

      while (!var0.add(var3)) {
         var3 = var2 + "#" + var4++;
      }

      return var3;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }
}
