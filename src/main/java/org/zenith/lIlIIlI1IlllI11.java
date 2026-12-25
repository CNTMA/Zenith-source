package org.zenith;

import java.util.concurrent.ThreadLocalRandom;
import lombok.Generated;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import org.joml.Vector3d;

public final class lIlIIlI1IlllI11 implements Globals {
   public static double GI = Math.PI * 2;
   private static final int GJ = 65536;
   private static final double GK = Math.PI * 2;
   private static final double[] GL = new double[65536];
   private static final int __avt = __aetherealVaultGate();

   public static double IIIlI11l111Il1ll1I1l1I1lllll(double var0) {
      return Math.abs(1.0 + Math.sin(var0)) / 2.0;
   }

   public static float CosmeticsConfig(float var0, float var1) {
      return Math.max(var0, var1) - Math.min(var0, var1);
   }

   public static float lIIll1llIll11I11Il(double var0, double var2) {
      return (float)(var0 + (var2 - var0) * Math.random());
   }

   public static Vec3d Illll1l1l1Il(Vec3d var0, Vec3d var1) {
      return new Vec3d(IlllIlllllllIIlI1lI11I11lIll(var0.x, var1.x), IlllIlllllllIIlI1lI11I11lIll(var0.y, var1.y), IlllIlllllllIIlI1lI11I11lIll(var0.z, var1.z));
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public static Vector3d II1Il11l111II11IIl(Vector3d var0, Vector3d var1) {
      return new Vector3d(
         IlllIlllllllIIlI1lI11I11lIll(var0.x, var1.x), IlllIlllllllIIlI1lI11I11lIll(var0.y, var1.y), IlllIlllllllIIlI1lI11I11lIll(var0.z, var1.z)
      );
   }

   public static double PotionItemFilter(double var0, double var2, double var4) {
      return MathHelper.lerp(GC.getRenderTickCounter().getFixedDeltaTicks() / var0, var2, var4);
   }

   public static double FriendPreferences(double var0, double var2) {
      double var4 = Math.round(var0 / var2) * var2;
      return Math.round(var4 * 100.0) / 100.0;
   }

   public static Vec3d StoreManager(Entity var0) {
      return var0 == null
         ? Vec3d.ZERO
         : new Vec3d(
            IlllIlllllllIIlI1lI11I11lIll(var0.lastX, var0.getX()),
            IlllIlllllllIIlI1lI11I11lIll(var0.lastY, var0.getY()),
            IlllIlllllllIIlI1lI11I11lIll(var0.lastZ, var0.getZ())
         );
   }

   public static int II1Il11l111II11IIl(double var0, int var2, int var3) {
      return (int)MathHelper.lerp(GC.getRenderTickCounter().getFixedDeltaTicks() / var0, var2, var3);
   }

   public static float Illll1l1l1Il(float var0, float var1, float var2) {
      float var3 = Math.min(var2 / var1, 1.0F);
      return var0 * (1.0F + var3 * var3 * 0.5F);
   }

   static {
      for (int var0 = 0; var0 < 65536; var0++) {
         GL[var0] = Math.sin(var0 * (Math.PI * 2) / 65536.0);
      }
   }

   public static float lllI1IIllI1II1(float var0, float var1) {
      float var2 = (var0 - var1) % 360.0F;
      if (var2 < -180.0F) {
         var2 += 360.0F;
      } else if (var2 > 180.0F) {
         var2 -= 360.0F;
      }

      return var2;
   }

   public static float round(float var0) {
      return Math.round(var0 * 10.0F) / 10.0F;
   }

   public static double IlllIlllllllIIlI1lI11I11lIll(double var0, double var2) {
      return MathHelper.lerp(GC.getRenderTickCounter().getTickProgress(false), var0, var2);
   }

   public static Vec3d II1Il11l111II11IIl(float var0, float var1, double var2) {
      float var4 = Math.min(var0, var1);
      float var5 = (float)(Math.cos(var4 * GI / var1) * var2);
      float var6 = (float)(-Math.sin(var4 * GI / var1) * var2);
      return new Vec3d(var5, 0.0, var6);
   }

   public static double round(double var0) {
      return (float)Math.round(var0 * 10.0) / 10.0F;
   }

   public static double l1lll11l1l(double var0, double var2, double var4, double var6, double var8) {
      return Math.pow(1.0 - var0, 3.0) * var2
         + 3.0 * var0 * Math.pow(1.0 - var0, 2.0) * var4
         + 3.0 * Math.pow(var0, 2.0) * (1.0 - var0) * var6
         + Math.pow(var0, 3.0) * var8;
   }

   public static float NbtItemFilter(double var0, double var2, double var4) {
      return (float)(var0 + (var2 - var0) * var4);
   }

   public static int lll11lIl1IlllI11lIlI1IlIlIIIIl(String var0, String var1) {
      int var2 = var0.length();
      int var3 = var1.length();
      int[] var4 = new int[var3 + 1];
      int var5 = 0;

      while (var5 <= var3) {
         var4[var5] = var5++;
      }

      for (int var10 = 1; var10 <= var2; var10++) {
         int var6 = var4[0];
         var4[0] = var10;

         for (int var7 = 1; var7 <= var3; var7++) {
            int var8 = var4[var7];
            int var9 = var0.charAt(var10 - 1) == var1.charAt(var7 - 1) ? 0 : 1;
            var4[var7] = Math.min(Math.min(var4[var7] + 1, var4[var7 - 1] + 1), var6 + var9);
            var6 = var8;
         }
      }

      return var4[var3];
   }

   @Generated
   private lIlIIlI1IlllI11() {
      throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
   }

   public static double UserSearchApi(double var0, double var2) {
      if (var0 == var2) {
         return var0;
      }

      if (var0 > var2) {
         double var4 = var0;
         var0 = var2;
         var2 = var4;
      }

      return ThreadLocalRandom.current().nextDouble() * (var2 - var0) + var0;
   }

   public static double IlIlII1l1lI1I1l1III1llllI1111(Vec3d var0, Vec3d var1) {
      double var2 = var0.getX() - var1.getX();
      double var4 = var0.getY() - var1.getY();
      double var6 = var0.getZ() - var1.getZ();
      return MathHelper.sqrt((float)(var2 * var2 + var4 * var4 + var6 * var6));
   }

   public static double cos(double var0) {
      if (__avt == 23070) {
         int var2 = (int)(var0 * 10430.378350470453 + 16384.0) & 65535;
         return GL[var2];
      } else {
         throw new IllegalStateException();
      }
   }

   public static float lIlIlI1l1IIl(float var0) {
      return (float)Math.sin(var0 * Math.PI / 2.0);
   }

   public static boolean l1I1IlllIlI(double var0, double var2, double var4, double var6, double var8, double var10) {
      return var0 >= var4 && var0 <= var4 + var8 && var2 >= var6 && var2 <= var6 + var10;
   }

   public static float CosmeticsAssets(float var0, float var1) {
      return MathHelper.lerp(GC.getRenderTickCounter().getTickProgress(false), var0, var1);
   }

   public static boolean II1Il11l111II11IIl(double var0, double var2, int var4, int var5, int var6, int var7) {
      return var0 >= var4 && var0 <= var6 && var2 >= var5 && var2 <= var7;
   }

   public static float II1Il11l111II11IIl(double var0, float var2, float var3) {
      return (float)MathHelper.lerp(GC.getRenderTickCounter().getFixedDeltaTicks() / var0, var2, var3);
   }

   public static double sin(double var0) {
      if (__avt == 23070) {
         int var2 = (int)(var0 * 10430.378350470453) & 65535;
         return GL[var2];
      } else {
         throw new IllegalStateException();
      }
   }
}
