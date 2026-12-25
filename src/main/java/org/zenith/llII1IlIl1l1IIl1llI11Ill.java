package org.zenith;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.joml.Vector3f;
import project.weye.metadata.Allow2Generation;
import project.weye.metadata.Allow2Generation.GenerationLevel;

@Allow2Generation(level = GenerationLevel.FAST)
public final class llII1IlIl1l1IIl1llI11Ill {
   private static final int __avt = 23070;

   public static float[] II1Il11l111II11IIl(String var0, float var1, boolean var2) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      InputStream var3 = llII1IlIl1l1IIl1llI11Ill.class.getResourceAsStream(var0);
      if (var3 == null) {
         return null;
      }

      try (BufferedReader var4 = new BufferedReader(new InputStreamReader(var3, StandardCharsets.UTF_8))) {
         ArrayList var5 = new ArrayList();
         HashMap var6 = new HashMap();
         float var7 = Float.POSITIVE_INFINITY;
         float var8 = Float.POSITIVE_INFINITY;
         float var9 = Float.POSITIVE_INFINITY;
         float var10 = Float.NEGATIVE_INFINITY;
         float var11 = Float.NEGATIVE_INFINITY;
         float var12 = Float.NEGATIVE_INFINITY;

         String var13;
         while ((var13 = var4.readLine()) != null) {
            var13 = var13.trim();
            if (var13.startsWith("v ")) {
               String[] var14 = var13.split("\\s+");
               float var15 = Float.parseFloat(var14[1]);
               float var16 = Float.parseFloat(var14[2]) - var1;
               float var17 = Float.parseFloat(var14[3]);
               var5.add(new Vector3f(var15, var16, var17));
               var7 = Math.min(var7, var15);
               var10 = Math.max(var10, var15);
               var8 = Math.min(var8, var16);
               var11 = Math.max(var11, var16);
               var9 = Math.min(var9, var17);
               var12 = Math.max(var12, var17);
            } else if (var13.startsWith("f ")) {
               II1Il11l111II11IIl(var13.split("\\s+"), var5, var6);
            }
         }

         float var25 = 0.0F;
         float var26 = 0.0F;
         float var27 = 0.0F;
         float var28 = 1.0F;
         if (var2) {
            var25 = (var7 + var10) * 0.5F;
            var26 = (var8 + var11) * 0.5F;
            var27 = (var9 + var12) * 0.5F;
            float var18 = Math.max(var10 - var7, Math.max(var11 - var8, var12 - var9));
            var28 = var18 > 1.0E-5F ? 1.0F / var18 : 1.0F;
         }

         ArrayList var29 = new ArrayList();

         for (llII1IlIl1l1IIl1llI11Ill.II1Il11l111II11IIl var20 : var6.values()) {
            if (var20.count == 1 || !var20.Xw) {
               var29.add((var20.Xp - var25) * var28);
               var29.add((var20.Xq - var26) * var28);
               var29.add((var20.Xr - var27) * var28);
               var29.add((var20.Xs - var25) * var28);
               var29.add((var20.Xt - var26) * var28);
               var29.add((var20.Xu - var27) * var28);
            }
         }

         float[] var30 = new float[var29.size()];

         for (int var31 = 0; var31 < var29.size(); var31++) {
            var30[var31] = (Float)var29.get(var31);
         }

         return var30;
      } catch (Exception var23) {
         return null;
      }
   }

   private llII1IlIl1l1IIl1llI11Ill() {
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private static void II1Il11l111II11IIl(String[] var0, List<Vector3f> var1, Map<Long, llII1IlIl1l1IIl1llI11Ill.II1Il11l111II11IIl> var2) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      for (int var3 = 1; var3 < var0.length; var3++) {
         int var4 = var3 == var0.length - 1 ? 1 : var3 + 1;
         int var5 = Integer.parseInt(var0[var3].split("/")[0]) - 1;
         int var6 = Integer.parseInt(var0[var4].split("/")[0]) - 1;
         if (var5 != var6) {
            String[] var7 = var0[var3].split("/");
            int var8 = var7.length > 2 && !var7[2].isEmpty() ? Integer.parseInt(var7[2]) - 1 : -1;
            long var9 = (long)Math.min(var5, var6) << 32 | Math.max(var5, var6) & 4294967295L;
            llII1IlIl1l1IIl1llI11Ill.II1Il11l111II11IIl var11 = (llII1IlIl1l1IIl1llI11Ill.II1Il11l111II11IIl)var2.get(var9);
            if (var11 == null) {
               Vector3f var12 = (Vector3f)var1.get(var5);
               Vector3f var13 = (Vector3f)var1.get(var6);
               var2.put(var9, new llII1IlIl1l1IIl1llI11Ill.II1Il11l111II11IIl(var12.x, var12.y, var12.z, var13.x, var13.y, var13.z, var8));
            } else {
               var11.count++;
               if (var11.Xv != var8) {
                  var11.Xw = false;
               }
            }
         }
      }
   }

   public static final class II1Il11l111II11IIl {
      private final float Xp;
      private final float Xq;
      private final float Xr;
      private final float Xs;
      private final float Xt;
      private final float Xu;
      private final int Xv;
      private int count = 1;
      private boolean Xw = true;
      private static final int __avt = 0;

      private II1Il11l111II11IIl(float var1, float var2, float var3, float var4, float var5, float var6, int var7) {
         this.Xp = var1;
         this.Xq = var2;
         this.Xr = var3;
         this.Xs = var4;
         this.Xt = var5;
         this.Xu = var6;
         this.Xv = var7;
      }

      private static int __aetherealVaultGate() {
         return 0;
      }
   }
}
