package org.zenith;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

public final class lIIIl1IllIlIIll1II {
   private static final int __avt = 23070;

   public static Vec3d II1Il11l111II11IIl(LivingEntity var0, Vec3d var1, Vec3d var2) {
      if (__avt == 23070) {
         return II1Il11l111II11IIl(var0, var1, var2, 3.2);
      } else {
         throw new IllegalStateException();
      }
   }

   public static Vec3d l1I1IlllIlI(LivingEntity var0, Vec3d var1, Vec3d var2, double var3) {
      float var5 = (float)(-Math.asin(MathHelper.clamp(var2.y, -1.0, 1.0)));
      double var6 = Math.sqrt(var2.x * var2.x + var2.z * var2.z);
      double var8 = var1.horizontalLength();
      double var10 = FriendPreferences(var0);
      double var12 = MathHelper.square(Math.cos(var5));
      var1 = var1.add(0.0, var10 * (-1.0 + var12 * 0.75), 0.0);
      if (var1.y < 0.0 && var6 > 0.0) {
         double var14 = var1.y * -0.1 * var12;
         var1 = var1.add(var2.x * var14 / var6, var14, var2.z * var14 / var6);
      }

      if (var5 < 0.0F && var6 > 0.0) {
         double var17 = var8 * -MathHelper.sin(var5) * 0.04;
         var1 = var1.add(-var2.x * var17 / var6, var17 * var3, -var2.z * var17 / var6);
      }

      if (var6 > 0.0) {
         var1 = var1.add((var2.x / var6 * var8 - var1.x) * 0.1, 0.0, (var2.z / var6 * var8 - var1.z) * 0.1);
      }

      return var1;
   }

   public static Vec3d II1Il11l111II11IIl(LivingEntity var0, Vec3d var1, Vec3d var2, double var3) {
      if (__avt == 23070) {
         return l1I1IlllIlI(var0, var1, var2, var3).multiply(0.99F, 0.98F, 0.99F);
      } else {
         throw new IllegalStateException();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private lIIIl1IllIlIIll1II() {
   }

   public static double FriendPreferences(LivingEntity var0) {
      double var1 = var0.getFinalGravity();
      return var0.getVelocity().y <= 0.0 && var0.hasStatusEffect(StatusEffects.SLOW_FALLING) ? Math.min(var1, 0.01) : var1;
   }
}
