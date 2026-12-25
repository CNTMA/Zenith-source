package org.zenith;

import java.util.Objects;
import lombok.Generated;
import net.minecraft.entity.Entity;
import net.minecraft.util.PlayerInput;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

public final class ll1ll1l11l1lllIIIIl1 implements Globals {
   private static final int __avt = 23070;

   public static double[] lll11lIl1IlllI11lIlI1IlIlIIIIl(double var0) {
      return II1Il11l111II11IIl(var0, GC.player.getYaw());
   }

   public static void II1Il11l111II11IIl(PlayerInputEvent var0, float var1, float var2) {
      float var3 = IlIll11I1lll1II1llI1I1II.II1Il11l111II11IIl(GC.player.input);
      float var4 = IlIll11I1lll1II1llI1I1II.l1I1IlllIlI(GC.player.input);
      double var5 = MathHelper.wrapDegrees(Math.toDegrees(l1IIIIl1lII1IlIIIll1(GC.player.isGliding() ? var1 : var2, var3, var4)));
      if (var3 != 0.0F || var4 != 0.0F) {
         float var7 = 0.0F;
         float var8 = 0.0F;
         float var9 = Float.MAX_VALUE;

         for (float var10 = -1.0F; var10 <= 1.0F; var10++) {
            for (float var11 = -1.0F; var11 <= 1.0F; var11++) {
               if (var11 != 0.0F || var10 != 0.0F) {
                  double var12 = MathHelper.wrapDegrees(Math.toDegrees(l1IIIIl1lII1IlIIIll1(var1, var10, var11)));
                  double var14 = Math.abs(MathHelper.wrapDegrees(var5 - var12));
                  if (var14 < var9) {
                     var9 = (float)var14;
                     var7 = var10;
                     var8 = var11;
                  }
               }
            }
         }

         var0.l1I1IlllIlI(var7, var8);
      }
   }

   public static boolean l1I111llIlI11l() {
      if (__avt != 23070) {
         throw new IllegalStateException();
      } else {
         return IlIll11I1lll1II1llI1I1II.II1Il11l111II11IIl(GC.player.input) != 0.0F
            || IlIll11I1lll1II1llI1I1II.l1I1IlllIlI(GC.player.input) != 0.0F
            || GC.player.input.playerInput.jump();
      }
   }

   public static double[] II1Il11l111II11IIl(double var0, float var2) {
      if (__avt == 23070) {
         float var3 = IlIll11I1lll1II1llI1I1II.II1Il11l111II11IIl(GC.player.input);
         float var4 = IlIll11I1lll1II1llI1I1II.l1I1IlllIlI(GC.player.input);
         if (var3 != 0.0F) {
            if (var4 > 0.0F) {
               var2 += var3 > 0.0F ? -25.0F : 45.0F;
            } else if (var4 < 0.0F) {
               var2 += var3 > 0.0F ? 25.0F : -25.0F;
            }

            var4 = 0.0F;
            var3 = var3 > 0.0F ? 1.0F : -1.0F;
         }

         double var5 = Math.sin(Math.toRadians(var2 + 90.0F));
         double var7 = Math.cos(Math.toRadians(var2 + 90.0F));
         double var9 = var3 * var0 * var7 + var4 * var0 * var5;
         double var11 = var3 * var0 * var5 - var4 * var0 * var7;
         return new double[]{var9, var11};
      } else {
         throw new IllegalStateException();
      }
   }

   public static PlayerInput II1Il11l111II11IIl(PlayerInput var0, double var1, float var3) {
      boolean var4 = var0.forward();
      boolean var5 = var0.backward();
      boolean var6 = var0.left();
      boolean var7 = var0.right();
      if (var1 >= -90.0F + var3 && var1 <= 90.0F - var3) {
         var4 = true;
      } else if (var1 < -90.0F - var3 || var1 > 90.0F + var3) {
         var5 = true;
      }

      if (var1 >= 0.0F + var3 && var1 <= 180.0F - var3) {
         var7 = true;
      } else if (var1 >= -180.0F + var3 && var1 <= 0.0F - var3) {
         var6 = true;
      }

      return new PlayerInput(var4, var5, var6, var7, var0.jump(), var0.sneak(), var0.sprint());
   }

   public static double CloudSocial(Entity var0) {
      double var1 = var0.getX() - var0.lastX;
      double var3 = var0.getY() - var0.lastY;
      double var5 = var0.getZ() - var0.lastZ;
      return Math.sqrt(var1 * var1 + var5 * var5 + var3 * var3);
   }

   public static void II1Il11l111II11IIl(double var0) {
   }

   public static void II1IIlI11I1IlIllIIIIII111lll1I(double var0) {
      double[] var2 = lll11lIl1IlllI11lIlI1IlIlIIIIl(var0);
      Objects.requireNonNull(GC.player).setVelocity(var2[0], GC.player.getVelocity().getY(), var2[1]);
   }

   @Generated
   private ll1ll1l11l1lllIIIIl1() {
      throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
   }

   public static void CloudAvatarApi(double var0, double var2) {
      double[] var4 = lll11lIl1IlllI11lIlI1IlIlIIIIl(var0);
      Objects.requireNonNull(GC.player).setVelocity(var4[0], var2, var4[1]);
   }

   public static double IllI1l1l1(Vec3d var0, float var1) {
      float var2 = (float)Math.atan2(-var0.x, var0.z);
      double var3 = Math.toRadians(MathHelper.wrapDegrees(var1));
      return Math.toDegrees(MathHelper.wrapDegrees(var2 - var3));
   }

   public static double[] II1Il11l111II11IIl(double var0, float var2, Vec3d var3, double var4) {
      float var6 = IlIll11I1lll1II1llI1I1II.II1Il11l111II11IIl(GC.player.input);
      float var7 = IlIll11I1lll1II1llI1I1II.l1I1IlllIlI(GC.player.input);
      double var8 = var3.x;
      double var10 = var3.z;
      if (var4 < 1.0E-8) {
         return new double[]{0.0, 0.0};
      }

      if (var6 != 0.0F) {
         if (var7 > 0.0F) {
            var2 += var6 > 0.0F ? -45.0F : 45.0F;
         } else if (var7 < 0.0F) {
            var2 += var6 > 0.0F ? 45.0F : -45.0F;
         }

         var7 = 0.0F;
         var6 = var6 > 0.0F ? 1.0F : -1.0F;
      }

      double var12 = Math.sin(Math.toRadians(var2 + 90.0F));
      double var14 = Math.cos(Math.toRadians(var2 + 90.0F));
      double var16 = var6 * var0 * var14 + var7 * var0 * var12;
      double var18 = var6 * var0 * var12 - var7 * var0 * var14;
      double var20 = var8 - var16;
      double var22 = var10 - var18;
      if (Math.signum(var8) != Math.signum(var20)) {
         double var24 = Math.abs(var8) / (Math.abs(var16) + 1.0E-8);
         var16 *= var24 * 0.9;
      }

      if (Math.signum(var10) != Math.signum(var22)) {
         double var26 = Math.abs(var10) / (Math.abs(var18) + 1.0E-8);
         var18 *= var26 * 0.9;
      }

      return new double[]{var16, var18, 1.0};
   }

   public static double l1IIIIl1lII1IlIIIll1(float var0, float var1, float var2) {
      if (var1 < 0.0F) {
         var0 += 180.0F;
      }

      float var3 = 1.0F;
      if (var1 < 0.0F) {
         var3 = -0.5F;
      }

      if (var1 > 0.0F) {
         var3 = 0.5F;
      }

      if (var2 > 0.0F) {
         var0 -= 90.0F * var3;
      }

      if (var2 < 0.0F) {
         var0 += 90.0F * var3;
      }

      return Math.toRadians(var0);
   }

   public static PlayerInput II1Il11l111II11IIl(PlayerInput var0, double var1) {
      return II1Il11l111II11IIl(var0, var1, 20.0F);
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }
}
