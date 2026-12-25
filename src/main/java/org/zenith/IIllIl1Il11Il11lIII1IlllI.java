package org.zenith;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.lang.runtime.ObjectMethods;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.particle.DustParticleEffect;
import net.minecraft.particle.ParticleEffect;
import net.minecraft.particle.ParticleType;
import net.minecraft.particle.SimpleParticleType;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;
import org.joml.Matrix3f;
import org.joml.Matrix4f;
import org.joml.Vector3f;

public final class IIllIl1Il11Il11lIII1IlllI {
   private static final float[][] IIIlllIl1ll = new float[][]{
      {0.0F, 0.0F, 0.0F}, {0.0F, 0.0F, 0.0F}, {-5.0F, 2.0F, 0.0F}, {5.0F, 2.0F, 0.0F}, {-1.9F, 12.0F, 0.0F}, {1.9F, 12.0F, 0.0F}
   };
   private static final String[] lIIlI111I1111111IlI1lll11 = new String[]{"down", "up", "west", "north", "east", "south"};
   private static final float[][] IIlIl1IIIl1II = new float[][]{
      {0.0F, -1.0F, 0.0F}, {0.0F, 1.0F, 0.0F}, {-1.0F, 0.0F, 0.0F}, {0.0F, 0.0F, -1.0F}, {1.0F, 0.0F, 0.0F}, {0.0F, 0.0F, 1.0F}
   };
   private static final int[][] lIl11lII1IlIIIll1III = new int[][]{{5, 4, 0, 1}, {2, 3, 7, 6}, {0, 4, 7, 3}, {1, 0, 3, 2}, {5, 1, 2, 6}, {4, 5, 6, 7}};
   private static final float IIlI1l11lIlllI1I11IllI11l1I11 = 0.14375F;
   private static final float l11I1IlI1lll1llI = 0.0125F;
   private static final int __avt = __aetherealVaultGate();

   private static lIIIIIll1I1I1I.MojangApi l1lll11l1l(JsonObject var0, Map<String, Integer> var1) {
      if (var0 == null) {
         return null;
      }

      float[] var2 = II1Il11l111II11IIl(var0.get("grip"), 3, 0.0F);
      Integer var3 = (Integer)var1.get(l1I1IlllIlI(var0, "arrowBone", ""));
      return new lIIIIIll1I1I1I.MojangApi(
         var2[0],
         var2[1],
         var2[2],
         l1I1IlllIlI(var0, "angle", 0.0F),
         l1I1IlllIlI(var0, "roll", 0.0F),
         l1I1IlllIlI(var0, "scale", 1.0F),
         I1I11llIlIIl1I1Illl1l1llI(l1I1IlllIlI(var0, "trail", null)),
         I1I11llIlIIl1I1Illl1l1llI(l1I1IlllIlI(var0, "hit", null)),
         var3 == null ? -1 : var3
      );
   }

   private static void II1Il11l111II11IIl(List<IIllIl1Il11Il11lIII1IlllI.II1Il11l111II11IIl> var0, int var1, JsonObject var2, int var3, int var4, float var5) {
      float[] var6 = II1Il11l111II11IIl(var2.get("from"), 3, 0.0F);
      float[] var7 = II1Il11l111II11IIl(var2.get("size"), 3, 0.0F);
      float var8 = l1I1IlllIlI(var2, "inflate", 0.0F);
      boolean var9 = I1I1lI111lII1(var2, "mirror");
      float[] var10 = II1Il11l111II11IIl(var2.get("rotation"), 3, 0.0F);
      boolean var11 = var10[0] == 0.0F && var10[1] == 0.0F && var10[2] == 0.0F;
      boolean var12 = !Float.isNaN(var5)
         && var11
         && var6[0] - var8 < var5
         && var6[0] + var7[0] + var8 > var5
         && var6[2] - var8 < 0.0F
         && var6[2] + var7[2] + var8 > 0.0F;
      int var13 = (var12 ? 32 : 0)
         | (I1I1lI111lII1(var2, "glow") ? 1 : 0)
         | (I1I1lI111lII1(var2, "translucent") ? 2 : 0)
         | (I1I1lI111lII1(var2, "detail") ? 4 : 0)
         | (I1I1lI111lII1(var2, "glass") ? 10 : 0)
         | (var2.has("sparkle") && var2.get("sparkle").isJsonPrimitive() && I1I1lI111lII1(var2, "sparkle") ? 16 : 0)
         | (var2.has("sheen") && var2.get("sheen").isJsonPrimitive() && I1I1lI111lII1(var2, "sheen") ? 64 : 0);
      HashSet var14 = new HashSet();
      if (var2.has("sparkle") && var2.get("sparkle").isJsonArray()) {
         for (JsonElement var16 : var2.getAsJsonArray("sparkle")) {
            var14.add(var16.getAsString());
         }
      }

      HashSet var37 = new HashSet();
      if (var2.has("sheen") && var2.get("sheen").isJsonArray()) {
         for (JsonElement var17 : var2.getAsJsonArray("sheen")) {
            var37.add(var17.getAsString());
         }
      }

      float var39 = var6[0] - var8;
      float var40 = var6[1] - var8;
      float var18 = var6[2] - var8;
      float var19 = var6[0] + var7[0] + var8;
      float var20 = var6[1] + var7[1] + var8;
      float var21 = var6[2] + var7[2] + var8;
      if (var9) {
         float var22 = var19;
         var19 = var39;
         var39 = var22;
      }

      float[][] var41 = new float[][]{
         {var39, var40, var18},
         {var19, var40, var18},
         {var19, var20, var18},
         {var39, var20, var18},
         {var39, var40, var21},
         {var19, var40, var21},
         {var19, var20, var21},
         {var39, var20, var21}
      };
      float[] var23 = II1Il11l111II11IIl(var2.get("rotation"), 3, 0.0F);
      Matrix3f var24 = null;
      if (var23[0] != 0.0F || var23[1] != 0.0F || var23[2] != 0.0F) {
         float[] var25 = II1Il11l111II11IIl(var2.get("origin"), 3, 0.0F);
         var24 = new Matrix3f().rotationZYX((float)Math.toRadians(var23[2]), (float)Math.toRadians(var23[1]), (float)Math.toRadians(var23[0]));
         Vector3f var26 = new Vector3f();

         for (float[] var30 : var41) {
            var26.set(var30[0] - var25[0], var30[1] - var25[1], var30[2] - var25[2]);
            var24.transform(var26);
            var30[0] = var26.x + var25[0];
            var30[1] = var26.y + var25[1];
            var30[2] = var26.z + var25[2];
         }
      }

      float[][] var42 = II1Il11l111II11IIl(var2, var7);

      for (int var43 = 0; var43 < 6; var43++) {
         float[] var44 = var42[var43];
         if (var44 != null) {
            int[] var45 = lIl11lII1IlIIIll1III[var43];
            float[] var46 = new float[12];

            for (int var47 = 0; var47 < 4; var47++) {
               float[] var31 = var41[var45[var9 ? 3 - var47 : var47]];
               var46[var47 * 3] = var31[0] / 16.0F;
               var46[var47 * 3 + 1] = var31[1] / 16.0F;
               var46[var47 * 3 + 2] = var31[2] / 16.0F;
            }

            float var48 = var44[0] / var3;
            float var49 = var44[1] / var4;
            float var32 = var44[2] / var3;
            float var33 = var44[3] / var4;
            float[] var34 = var9
               ? new float[]{var32, var33, var48, var33, var48, var49, var32, var49}
               : new float[]{var32, var49, var48, var49, var48, var33, var32, var33};
            Vector3f var35 = new Vector3f(IIlIl1IIIl1II[var43][0] * (var9 ? -1 : 1), IIlIl1IIIl1II[var43][1], IIlIl1IIIl1II[var43][2]);
            if (var24 != null) {
               var24.transform(var35);
            }

            int var36 = var14.contains(lIIlI111I1111111IlI1lll11[var43]) ? var13 | 16 : var13;
            if (var37.contains(lIIlI111I1111111IlI1lll11[var43])) {
               var36 |= 64;
            }

            var0.add(new IIllIl1Il11Il11lIII1IlllI.II1Il11l111II11IIl(var1, var36, var46, var34, new float[]{var35.x, var35.y, var35.z}));
         }
      }
   }

   private static List<JsonObject> l1IIl11lI(JsonArray var0) {
      ArrayList var1 = new ArrayList();

      for (JsonElement var3 : var0) {
         if (var3.isJsonObject()) {
            var1.add(var3.getAsJsonObject());
         }
      }

      ArrayList var8 = new ArrayList(var1.size());
      HashSet var9 = new HashSet();
      boolean var4 = true;

      while (!var1.isEmpty() && var4) {
         var4 = false;
         int var5 = 0;

         while (var5 < var1.size()) {
            JsonObject var6 = (JsonObject)var1.get(var5);
            String var7 = l1I1IlllIlI(var6, "parent", null);
            if (var7 != null && !var9.contains(var7)) {
               var5++;
            } else {
               var8.add(var6);
               var9.add(l1I1IlllIlI(var6, "name", ""));
               var1.remove(var5);
               var4 = true;
            }
         }
      }

      var8.addAll(var1);
      return var8;
   }

   private static String l1I1IlllIlI(JsonObject var0, String var1, String var2) {
      try {
         return var0 != null && var0.has(var1) && var0.get(var1).isJsonPrimitive() ? var0.get(var1).getAsString() : var2;
      } catch (RuntimeException var4) {
         return var2;
      }
   }

   private static float[] II1Il11l111II11IIl(JsonElement var0, int var1, float var2) {
      float[] var3 = new float[var1];
      Arrays.fill(var3, var2);
      if (var0 != null && var0.isJsonArray()) {
         JsonArray var4 = var0.getAsJsonArray();

         for (int var5 = 0; var5 < var1 && var5 < var4.size(); var5++) {
            try {
               var3[var5] = var4.get(var5).getAsFloat();
            } catch (RuntimeException var7) {
               var3[var5] = var2;
            }
         }

         return var3;
      } else {
         return var3;
      }
   }

   private static float l1I1IlllIlI(JsonObject var0, String var1, float var2) {
      try {
         return var0 != null && var0.has(var1) && var0.get(var1).isJsonPrimitive() ? var0.get(var1).getAsFloat() : var2;
      } catch (RuntimeException var4) {
         return var2;
      }
   }

   private static lIIIIIll1I1I1I.IllI1l1l1 IIllIl1Il11Il11lIII1IlllI(String var0) {
      try {
         return lIIIIIll1I1I1I.IllI1l1l1.valueOf(var0.strip().toUpperCase(Locale.ROOT));
      } catch (IllegalArgumentException var2) {
         return lIIIIIll1I1I1I.IllI1l1l1.lIII11lll1llllIIIlI1ll;
      }
   }

   private static float[] II1Il11l111II11IIl(float[] var0, int[] var1, int[] var2, float[] var3, float[] var4, int[] var5) {
      int var6 = var2.length;
      Matrix4f[] var7 = new Matrix4f[var6];

      for (int var8 = 0; var8 < var6; var8++) {
         Matrix4f var9 = var2[var8] >= 0 ? new Matrix4f(var7[var2[var8]]) : new Matrix4f();
         if (var2[var8] < 0 && var5[var8] >= 0) {
            float[] var10 = IIIlllIl1ll[var5[var8]];
            var9.translate(var10[0] / 16.0F, var10[1] / 16.0F, var10[2] / 16.0F);
         } else {
            var9.translate(var3[var8 * 3] / 16.0F, var3[var8 * 3 + 1] / 16.0F, var3[var8 * 3 + 2] / 16.0F);
         }

         var9.rotateZYX(var4[var8 * 3 + 2], var4[var8 * 3 + 1], var4[var8 * 3]);
         var7[var8] = var9;
      }

      float[] var14 = new float[]{Float.MAX_VALUE, Float.MAX_VALUE, Float.MAX_VALUE, -Float.MAX_VALUE, -Float.MAX_VALUE, -Float.MAX_VALUE};
      Vector3f var15 = new Vector3f();

      for (int var16 = 0; var16 < var1.length; var16++) {
         Matrix4f var11 = var7[var1[var16]];

         for (int var12 = 0; var12 < 4; var12++) {
            int var13 = var16 * 12 + var12 * 3;
            var11.transformPosition(var0[var13], var0[var13 + 1], var0[var13 + 2], var15);
            var14[0] = Math.min(var14[0], var15.x);
            var14[1] = Math.min(var14[1], var15.y);
            var14[2] = Math.min(var14[2], var15.z);
            var14[3] = Math.max(var14[3], var15.x);
            var14[4] = Math.max(var14[4], var15.y);
            var14[5] = Math.max(var14[5], var15.z);
         }
      }

      return var1.length == 0 ? new float[6] : var14;
   }

   private static float lIl1IllIII1lI(float var0) {
      float var1 = Math.abs(var0);
      if (var1 <= 0.14375F) {
         return var0;
      }

      float var2 = var1 - 0.14375F;
      float var3 = 0.14375F + 0.0125F * var2 / (var2 + 0.0125F);
      return Math.copySign(var3, var0);
   }

   private static void II1Il11l111II11IIl(float[] var0, int[] var1, int[] var2, int[] var3) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      int var4 = lIIIIIll1I1I1I.II1Il11l111II11IIl.Ill1I1I1Il.ordinal();
      int var5 = lIIIIIll1I1I1I.II1Il11l111II11IIl.I1II1Il11111l1I1.ordinal();

      for (int var6 = 0; var6 < var1.length; var6++) {
         int var7 = var1[var6];
         if (var2[var7] < 0 && (var3[var7] == var4 || var3[var7] == var5)) {
            float var8 = var3[var7] == var4 ? -0.0625F : 0.0625F;

            for (int var9 = 0; var9 < 4; var9++) {
               int var10 = var6 * 12 + var9 * 3;
               var0[var10] = var8 + lIl1IllIII1lI(var0[var10] - var8);
               var0[var10 + 2] = lIl1IllIII1lI(var0[var10 + 2]);
            }
         }
      }
   }

   private static Map<String, I1I11llIlIIl1I1Illl1l1llI> II1Il11l111II11IIl(JsonObject var0, Map<String, Integer> var1, int var2) {
      if (var0 == null) {
         return Collections.emptyMap();
      }

      LinkedHashMap var3 = new LinkedHashMap();

      for (Entry var5 : var0.entrySet()) {
         if (((JsonElement)var5.getValue()).isJsonObject()) {
            JsonObject var6 = ((JsonElement)var5.getValue()).getAsJsonObject();
            HashMap var7 = new HashMap();
            JsonObject var8 = I1l11IIlIIIll1l1lI1II(var6, "bones");
            float var9 = 0.0F;
            if (var8 != null) {
               for (Entry var11 : var8.entrySet()) {
                  Integer var12 = (Integer)var1.get(var11.getKey());
                  if (var12 != null && ((JsonElement)var11.getValue()).isJsonObject()) {
                     JsonObject var13 = ((JsonElement)var11.getValue()).getAsJsonObject();
                     boolean var14 = !I1I1lI111lII1(var13, "linear");
                     I1I11llIlIIl1I1Illl1l1llI.II1Il11l111II11IIl[] var15 = new I1I11llIlIIl1I1Illl1l1llI.II1Il11l111II11IIl[]{
                        II1Il11l111II11IIl(var13.get("rotation"), var14, 0.0F),
                        II1Il11l111II11IIl(var13.get("position"), var14, 0.0F),
                        II1Il11l111II11IIl(var13.get("scale"), var14, 1.0F)
                     };

                     for (I1I11llIlIIl1I1Illl1l1llI.II1Il11l111II11IIl var19 : var15) {
                        if (var19 != null) {
                           var9 = Math.max(var9, var19.IlIlll1IlIIllIlIIII11l[var19.IlIlll1IlIIllIlIIII11l.length - 1]);
                        }
                     }

                     var7.put(var12, var15);
                  }
               }
            }

            float var20 = l1I1IlllIlI(var6, "length", var9);
            boolean var21 = !var6.has("loop") || I1I1lI111lII1(var6, "loop");
            var3.put((String)var5.getKey(), new I1I11llIlIIl1I1Illl1l1llI((String)var5.getKey(), var20 <= 0.0F ? var9 : var20, var21, var7, var2));
         }
      }

      return var3;
   }

   private static float[][] II1Il11l111II11IIl(JsonObject var0, float[] var1) {
      float[][] var2 = new float[6][];
      JsonElement var3 = var0.get("faces");
      if (var3 != null && var3.isJsonObject()) {
         JsonObject var20 = var3.getAsJsonObject();

         for (int var21 = 0; var21 < 6; var21++) {
            JsonElement var22 = var20.get(lIIlI111I1111111IlI1lll11[var21]);
            if (var22 != null && var22.isJsonArray() && var22.getAsJsonArray().size() >= 4) {
               var2[var21] = II1Il11l111II11IIl(var22, 4, 0.0F);
            }
         }

         return var2;
      } else {
         JsonElement var4 = var0.get("uv");
         if (var4 != null && var4.isJsonArray()) {
            float[] var5 = II1Il11l111II11IIl(var4, 2, 0.0F);
            float var6 = var5[0];
            float var7 = var5[1];
            float var8 = var1[0];
            float var9 = var1[1];
            float var10 = var1[2];
            float var11 = var6;
            float var12 = var6 + var10;
            float var13 = var6 + var10 + var8;
            float var14 = var6 + var10 + var8 + var8;
            float var15 = var6 + var10 + var8 + var10;
            float var16 = var6 + var10 + var8 + var10 + var8;
            float var17 = var7;
            float var18 = var7 + var10;
            float var19 = var7 + var10 + var9;
            var2[0] = new float[]{var12, var17, var13, var18};
            var2[1] = new float[]{var13, var18, var14, var17};
            var2[2] = new float[]{var11, var18, var12, var19};
            var2[3] = new float[]{var12, var18, var13, var19};
            var2[4] = new float[]{var13, var18, var15, var19};
            var2[5] = new float[]{var15, var18, var16, var19};
            return var2;
         } else {
            return var2;
         }
      }
   }

   private static JsonObject I1l11IIlIIIll1l1lI1II(JsonObject var0, String var1) {
      return var0 != null && var0.has(var1) && var0.get(var1).isJsonObject() ? var0.getAsJsonObject(var1) : null;
   }

   private static lIIIIIll1I1I1I.I1lIIII1III1lIlIl1l lIIl11l111lIIl1ll(JsonObject var0, Map<String, Integer> var1) {
      if (var0 == null) {
         return null;
      }

      float[] var2 = new float[18];
      boolean var3 = false;
      JsonObject var4 = I1l11IIlIIIll1l1lI1II(var0, "idlePose");
      if (var4 != null) {
         String[] var5 = new String[]{"head", "body", "right_arm", "left_arm", "right_leg", "left_leg"};

         for (int var6 = 0; var6 < var5.length; var6++) {
            if (var4.has(var5[var6])) {
               float[] var7 = II1Il11l111II11IIl(var4.get(var5[var6]), 3, 0.0F);

               for (int var8 = 0; var8 < 3; var8++) {
                  var2[var6 * 3 + var8] = (float)Math.toRadians(var7[var8]);
               }

               var3 = true;
            }
         }
      }

      return new lIIIIIll1I1I1I.I1lIIII1III1lIlIl1l(
         var3 ? var2 : null, !var0.has("hideArmor") || I1I1lI111lII1(var0, "hideArmor"), II1Il11l111II11IIl(lIIl11l111lIIl1ll(var0, "aura"), var1)
      );
   }

   public static lIIIIIll1I1I1I II1Il11l111II11IIl(String var0, JsonObject var1, Identifier var2) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      JsonObject var3 = I1l11IIlIIIll1l1lI1II(var1, "texture");
      float[] var4 = II1Il11l111II11IIl(var3 == null ? null : var3.get("size"), 2, 64.0F);
      int var5 = Math.max(1, (int)var4[0]);
      int var6 = Math.max(1, (int)var4[1]);
      JsonArray var7 = lIIl11l111lIIl1ll(var1, "bones");
      List var8 = l1IIl11lI(var7);
      int var9 = Math.max(1, var8.size());
      String[] var10 = new String[var9];
      int[] var11 = new int[var9];
      float[] var12 = new float[var9 * 3];
      float[] var13 = new float[var9 * 3];
      int[] var14 = new int[var9];
      int[] var15 = new int[var9];
      lIIIIIll1I1I1I.IllI1l1l1[] var16 = new lIIIIIll1I1I1I.IllI1l1l1[var9];
      float[] var17 = new float[var9 * 4];
      HashMap var18 = new HashMap();
      if (var8.isEmpty()) {
         var10[0] = "root";
         var11[0] = -1;
         var14[0] = -1;
         var15[0] = 6;
         var16[0] = lIIIIIll1I1I1I.IllI1l1l1.lIII11lll1llllIIIlI1ll;
      }

      for (int var19 = 0; var19 < var8.size(); var19++) {
         JsonObject var20 = (JsonObject)var8.get(var19);
         String var21 = l1I1IlllIlI(var20, "name", "bone" + var19);
         var10[var19] = var21;
         Integer var22 = (Integer)var18.get(l1I1IlllIlI(var20, "parent", ""));
         var11[var19] = var22 == null ? -1 : var22;
         float[] var23 = II1Il11l111II11IIl(var20.get("pivot"), 3, 0.0F);
         float[] var24 = II1Il11l111II11IIl(var20.get("rotation"), 3, 0.0F);

         for (int var25 = 0; var25 < 3; var25++) {
            var12[var19 * 3 + var25] = var23[var25];
            var13[var19 * 3 + var25] = (float)Math.toRadians(var24[var25]);
         }

         var14[var19] = var11[var19] < 0 ? lIIIIIll1I1I1I(l1I1IlllIlI(var20, "anchor", null)) : -1;
         var15[var19] = var11[var19] >= 0 ? var15[var11[var19]] : (var14[var19] >= 0 ? var14[var19] : 6);
         JsonObject var49 = I1l11IIlIIIll1l1lI1II(var20, "driver");
         var16[var19] = var49 == null ? lIIIIIll1I1I1I.IllI1l1l1.lIII11lll1llllIIIlI1ll : IIllIl1Il11Il11lIII1IlllI(l1I1IlllIlI(var49, "type", "none"));
         float[] var26 = II1Il11l111II11IIl(var49 == null ? null : var49.get("args"), 4, 0.0F);
         System.arraycopy(var26, 0, var17, var19 * 4, 4);
         var18.put(var21, var19);
      }

      ArrayList var38 = new ArrayList();

      for (int var39 = 0; var39 < var8.size(); var39++) {
         JsonArray var41 = lIIl11l111lIIl1ll((JsonObject)var8.get(var39), "cubes");
         float var43 = Float.NaN;
         if (var11[var39] < 0 && var14[var39] == lIIIIIll1I1I1I.II1Il11l111II11IIl.Ill1I1I1Il.ordinal()) {
            var43 = -1.0F;
         } else if (var11[var39] < 0 && var14[var39] == lIIIIIll1I1I1I.II1Il11l111II11IIl.I1II1Il11111l1I1.ordinal()) {
            var43 = 1.0F;
         }

         for (JsonElement var47 : var41) {
            if (var47.isJsonObject()) {
               II1Il11l111II11IIl(var38, var39, var47.getAsJsonObject(), var5, var6, var43);
            }
         }
      }

      var38.sort((var1x, var2x) -> {
         int var3x = Integer.compare(var15[var1x.lIIIllI111], var15[var2x.lIIIllI111]);
         return var3x != 0 ? var3x : Integer.compare(var1x.lIIIllI111, var2x.lIIIllI111);
      });
      int var40 = var38.size();
      float[] var42 = new float[var40 * 12];
      float[] var44 = new float[var40 * 8];
      float[] var46 = new float[var40 * 3];
      int[] var48 = new int[var40];
      int[] var50 = new int[var40];

      for (int var51 = 0; var51 < var40; var51++) {
         IIllIl1Il11Il11lIII1IlllI.II1Il11l111II11IIl var27 = (IIllIl1Il11Il11lIII1IlllI.II1Il11l111II11IIl)var38.get(var51);
         System.arraycopy(var27.II1l1lIlI111IIl, 0, var42, var51 * 12, 12);
         System.arraycopy(var27.II111I111Il, 0, var44, var51 * 8, 8);
         System.arraycopy(var27.lII1lI1l1IlllI1l11l, 0, var46, var51 * 3, 3);
         var48[var51] = var27.lIIIllI111;
         var50[var51] = var27.l11ll11IlIII;
      }

      if (var0 != null && (var0.startsWith("clothing/") || var0.startsWith("characters/") || var0.startsWith("politicians/"))) {
         II1Il11l111II11IIl(var42, var48, var11, var14);
      }

      Map var52 = II1Il11l111II11IIl(I1l11IIlIIIll1l1lI1II(var1, "clips"), var18, var9);
      List var53 = II1Il11l111II11IIl(lIIl11l111lIIl1ll(var1, "effects"), var18);
      lIIIIIll1I1I1I.l1IIl11lI var28 = lI1ll11IlIl1II1lIlll1I(I1l11IIlIIIll1l1lI1II(var1, "pet"));
      lIIIIIll1I1I1I.MojangApi var29 = l1lll11l1l(I1l11IIlIIIll1l1lI1II(var1, "weapon"), var18);
      lIIIIIll1I1I1I.I1lIIII1III1lIlIl1l var30 = lIIl11l111lIIl1ll(I1l11IIlIIIll1l1lI1II(var1, "skin"), var18);
      float var31 = l1I1IlllIlI(var1, "lod", 24.0F);
      float[] var32 = II1Il11l111II11IIl(var42, var48, var11, var12, var13, var14);
      byte var33 = 0;

      for (JsonElement var35 : lIIl11l111lIIl1ll(var1, "hides")) {
         var33 |= switch (var35.getAsString().toLowerCase(Locale.ROOT)) {
            case "hat" -> 1;
            case "jacket" -> 2;
            case "sleeves" -> 4;
            case "pants" -> 8;
            case "cape" -> 16;
            default -> 0;
         };
      }

      return new lIIIIIll1I1I1I(
         var0,
         var2,
         var5,
         var6,
         var10,
         var11,
         var12,
         var13,
         var14,
         var15,
         var16,
         var17,
         var42,
         var44,
         var46,
         var48,
         var50,
         var52,
         var53,
         var28,
         var29,
         var30,
         var31,
         var32,
         var33
      );
   }

   private static int lIIIIIll1I1I1I(String var0) {
      if (var0 == null) {
         return -1;
      }

      try {
         return lIIIIIll1I1I1I.II1Il11l111II11IIl.valueOf(var0.strip().toUpperCase(Locale.ROOT)).ordinal();
      } catch (IllegalArgumentException var2) {
         return -1;
      }
   }

   private static I1I11llIlIIl1I1Illl1l1llI.II1Il11l111II11IIl II1Il11l111II11IIl(JsonElement var0, boolean var1, float var2) {
      if (var0 != null && var0.isJsonArray()) {
         JsonArray var3 = var0.getAsJsonArray();
         ArrayList var4 = new ArrayList(var3.size());

         for (JsonElement var6 : var3) {
            if (var6.isJsonArray()) {
               JsonArray var7 = var6.getAsJsonArray();
               float var8 = var7.size() > 0 ? var7.get(0).getAsFloat() : 0.0F;
               float var9 = var7.size() > 1 ? var7.get(1).getAsFloat() : var2;
               float var10 = var7.size() > 2 ? var7.get(2).getAsFloat() : var9;
               float var11 = var7.size() > 3 ? var7.get(3).getAsFloat() : var10;
               var4.add(new float[]{var8, var9, var10, var11});
            }
         }

         if (var4.isEmpty()) {
            return null;
         }

         var4.sort((var0x, var1x) -> Float.compare(var0x[0], var1x[0]));
         float[] var12 = new float[var4.size()];
         float[] var13 = new float[var4.size() * 3];

         for (int var14 = 0; var14 < var4.size(); var14++) {
            float[] var15 = (float[])var4.get(var14);
            var12[var14] = var15[0];
            var13[var14 * 3] = var15[1];
            var13[var14 * 3 + 1] = var15[2];
            var13[var14 * 3 + 2] = var15[3];
         }

         return new I1I11llIlIIl1I1Illl1l1llI.II1Il11l111II11IIl(var12, var13, var1);
      } else {
         return null;
      }
   }

   private static JsonArray lIIl11l111lIIl1ll(JsonObject var0, String var1) {
      return var0 != null && var0.has(var1) && var0.get(var1).isJsonArray() ? var0.getAsJsonArray(var1) : new JsonArray();
   }

   private static boolean I1I1lI111lII1(JsonObject var0, String var1) {
      try {
         return var0 != null && var0.has(var1) && var0.get(var1).isJsonPrimitive() && var0.get(var1).getAsBoolean();
      } catch (RuntimeException var3) {
         return false;
      }
   }

   public static ParticleEffect I1I11llIlIIl1I1Illl1l1llI(String var0) {
      if (var0 != null && !var0.isBlank()) {
         String var1 = var0.strip().toLowerCase(Locale.ROOT);
         if (var1.startsWith("dust:")) {
            String[] var6 = var1.split(":");

            try {
               int var7 = Integer.parseInt(var6[1].replace("#", ""), 16);
               float var8 = var6.length > 2 ? Float.parseFloat(var6[2]) : 1.0F;
               return new DustParticleEffect(var7, var8);
            } catch (RuntimeException var5) {
               return null;
            }
         } else {
            Identifier var2 = Identifier.tryParse(var1.contains(":") ? var1 : "minecraft:" + var1);
            if (var2 == null) {
               return null;
            }

            ParticleType var3 = (ParticleType)Registries.PARTICLE_TYPE.get(var2);
            return var3 instanceof SimpleParticleType var4 ? var4 : null;
         }
      } else {
         return null;
      }
   }

   private static List<lIIIIIll1I1I1I.l1lll11l1l> II1Il11l111II11IIl(JsonArray var0, Map<String, Integer> var1) {
      ArrayList var2 = new ArrayList();

      for (JsonElement var4 : var0) {
         if (var4.isJsonObject()) {
            lIIIIIll1I1I1I.l1lll11l1l var5 = IllI1l1l1(var4.getAsJsonObject(), var1);
            if (var5 != null) {
               var2.add(var5);
            }
         }
      }

      return var2;
   }

   private static lIIIIIll1I1I1I.l1lll11l1l IllI1l1l1(JsonObject var0, Map<String, Integer> var1) {
      ParticleEffect var2 = I1I11llIlIIl1I1Illl1l1llI(l1I1IlllIlI(var0, "particle", null));
      if (var2 == null) {
         return null;
      }

      Integer var3 = (Integer)var1.get(l1I1IlllIlI(var0, "bone", ""));
      float[] var4 = II1Il11l111II11IIl(var0.get("offset"), 3, 0.0F);
      float[] var5 = II1Il11l111II11IIl(var0.get("velocity"), 3, 0.0F);

      lIIIIIll1I1I1I.l1I1IlllIlI var6;
      try {
         var6 = lIIIIIll1I1I1I.l1I1IlllIlI.valueOf(l1I1IlllIlI(var0, "when", "always").toUpperCase(Locale.ROOT));
      } catch (IllegalArgumentException var8) {
         var6 = lIIIIIll1I1I1I.l1I1IlllIlI.IIl1ll11II1;
      }

      return new lIIIIIll1I1I1I.l1lll11l1l(
         var2,
         var3 == null ? -1 : var3,
         var4[0],
         var4[1],
         var4[2],
         l1I1IlllIlI(var0, "rate", 1.0F),
         var5[0],
         var5[1],
         var5[2],
         l1I1IlllIlI(var0, "spread", 0.05F),
         var6
      );
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private static lIIIIIll1I1I1I.l1IIl11lI lI1ll11IlIl1II1lIlll1I(JsonObject var0) {
      if (var0 == null) {
         return null;
      }

      lIIIIIll1I1I1I.lIIl11l111lIIl1ll var1;
      try {
         var1 = lIIIIIll1I1I1I.lIIl11l111lIIl1ll.valueOf(l1I1IlllIlI(var0, "kind", "walker").toUpperCase(Locale.ROOT));
      } catch (IllegalArgumentException var5) {
         var1 = lIIIIIll1I1I1I.lIIl11l111lIIl1ll.l1l11lIlIl;
      }

      ArrayList var2 = new ArrayList();

      for (JsonElement var4 : lIIl11l111lIIl1ll(var0, "behaviors")) {
         var2.add(var4.getAsString().toLowerCase(Locale.ROOT));
      }

      return new lIIIIIll1I1I1I.l1IIl11lI(
         var1,
         l1I1IlllIlI(var0, "scale", 1.0F),
         l1I1IlllIlI(var0, "speed", 1.0F),
         l1I1IlllIlI(var0, "hover", 0.0F),
         l1I1IlllIlI(var0, "quirk", ""),
         I1I11llIlIIl1I1Illl1l1llI(l1I1IlllIlI(var0, "accent", null)),
         List.copyOf(var2)
      );
   }

   private IIllIl1Il11Il11lIII1IlllI() {
   }

   public static final class II1Il11l111II11IIl {
      private final int lIIIllI111;
      private final int l11ll11IlIII;
      private final float[] II1l1lIlI111IIl;
      private final float[] II111I111Il;
      private final float[] lII1lI1l1IlllI1l11l;
      private static final int __avt = 23070;

      public float[] llI1llI1lI1l1() {
         return this.lII1lI1l1IlllI1l11l;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.lIIIllI111, this.l11ll11IlIII, this.II1l1lIlI111IIl, this.II111I111Il, this.lII1lI1l1IlllI1l11l);
      }

      @Override
      public final String toString() {
         return "II1Il11l111II11IIl[" + "bone=" + this.lIIIllI111 + ", " + "flags=" + this.l11ll11IlIII + ", " + "position=" + this.II1l1lIlI111IIl + ", " + "uv=" + this.II111I111Il + ", " + "normal=" + this.lII1lI1l1IlllI1l11l + "]";
      }

      public int I1l1I1II1ll1ll1111() {
         return this.l11ll11IlIII;
      }

      public float[] II11II1lIlIl1IIIlII1I1() {
         return this.II1l1lIlI111IIl;
      }

      public float[] I1l11l1IlI1I11ll11I1I1() {
         return this.II111I111Il;
      }

      public float[] Is1utI() {
         return null;
      }

      public int l1l1II1I1ll11l1IlI1lI11l1() {
         return this.lIIIllI111;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      private II1Il11l111II11IIl(int var1, int var2, float[] var3, float[] var4, float[] var5) {
         this.lIIIllI111 = var1;
         this.l11ll11IlIII = var2;
         this.II1l1lIlI111IIl = var3;
         this.II111I111Il = var4;
         this.lII1lI1l1IlllI1l11l = var5;
      }
   }
}
