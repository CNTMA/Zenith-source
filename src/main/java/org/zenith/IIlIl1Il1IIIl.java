package org.zenith;

import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Random;
import lombok.Generated;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;
import org.zenith.client.modules.impl.combat.Aura;

public class IIlIl1Il1IIIl implements Globals {
   private static final double yu = 0.15;
   private static final int yv = 14;
   private static final int yw = 14;
   private final Random yx = new SecureRandom();
   private Vec3d yy = Vec3d.ZERO;
   private static final int __avt = 23070;

   @Generated
   public Random I1I1Ill1lI1IllllIl111lllII11() {
      return this.yx;
   }

   private Vec3d l1I1IlllIlI(Vec3d var1, List<Vec3d> var2, float var3, boolean var4) {
      if (var2 != null && !var2.isEmpty()) {
         Vec3d var5 = this.II1IIlI11I1IlIllIIIIII111lll1I(var2);
         return this.II1Il11l111II11IIl(var1, var5, var3, var4)
            ? var5
            : var2.stream()
               .filter(var4x -> this.II1Il11l111II11IIl(var1, var4x, var3, var4))
               .min(Comparator.comparingDouble(var1x -> var1x.squaredDistanceTo(var5)))
               .orElse(null);
      } else {
         return null;
      }
   }

   private List<Vec3d> l1lll11l1l(List<Vec3d> var1, float var2) {
      if (var1 != null && !var1.isEmpty()) {
         Vec3d var3 = GC.player.getEyePos();
         double var4 = Math.max(0.0, var2 - 0.3);
         double var6 = var4 * var4;
         ArrayList var8 = new ArrayList();

         for (Vec3d var10 : var1) {
            if (var3.squaredDistanceTo(var10) < var6) {
               var8.add(var10);
            }
         }

         return var8;
      } else {
         return List.of();
      }
   }

   public Vec3d l1I1IlllIlI(Vec3d var1, Box var2, float var3, Vec3d var4, boolean var5) {
      if (__avt == 23070) {
         List var6 = this.II1Il11l111II11IIl(var1, var2, var3, var5);
         List var7 = this.l1lll11l1l(var6, var3);
         Vec3d var8 = this.II1Il11l111II11IIl(var1, var7, var3, var5);
         if (var8 == null) {
            var8 = this.II1Il11l111II11IIl(var1, var6, var3, var5);
         }

         if (var8 == null) {
            var8 = this.l1I1IlllIlI(var1, var6);
         }

         this.CosmeticsConfig(var4);
         return (var8 == null ? var2.getCenter() : var8).add(this.yy);
      } else {
         throw new IllegalStateException();
      }
   }

   private static boolean II1Il11l111II11IIl(Vec3d var0, Box var1, float var2) {
      double var3 = Math.max(0.0, Math.max(var1.minX - var0.x, var0.x - var1.maxX));
      double var5 = Math.max(0.0, Math.max(var1.minY - var0.y, var0.y - var1.maxY));
      double var7 = Math.max(0.0, Math.max(var1.minZ - var0.z, var0.z - var1.maxZ));
      double var9 = Math.abs((double)var2) + 1.0E-4;
      return var3 * var3 + var5 * var5 + var7 * var7 > var9 * var9;
   }

   private double II1Il11l111II11IIl(Vec3d var1, Vec3d var2, Rotation var3) {
      if (var3 == null) {
         return Double.POSITIVE_INFINITY;
      }

      Rotation var4 = I1I111ll.IIIl1llll1lIIlI1lIlII1l1lI1III(var2.subtract(var1));
      l1I11III1lllIII1l var5 = var3.CosmeticsConfig(var4);
      return Math.hypot(var5.l1llI1lI1l1I1lIIl1lIll(), var5.l1llIlI1Il());
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   @Generated
   public Vec3d l11I1III11lIl11() {
      return this.yy;
   }

   public List<Vec3d> II1Il11l111II11IIl(Vec3d var1, Box var2, float var3, boolean var4) {
      if (II1Il11l111II11IIl(var1, var2, var3)) {
         return new ArrayList<>();
      }

      double var5 = var2.getLengthX();
      double var7 = var2.getLengthY();
      double var9 = var2.getLengthZ();
      int var11 = this.llI1l111111I1lll1IIl11lllIIl1(var5);
      int var12 = this.llI1l111111I1lll1IIl11lllIIl1(var9);
      int var13 = Math.max(2, 14);
      double var14 = var7 / (var13 - 1);
      double var16 = var2.minX;
      double var18 = var2.minY;
      double var20 = var2.minZ;
      double var22 = var11 <= 1 ? 0.0 : var5 / (var11 - 1);
      double var24 = var12 <= 1 ? 0.0 : var9 / (var12 - 1);
      ArrayList var26 = new ArrayList(var13 * var11 * var12);
      double var27 = (double)var3 * var3;

      for (int var29 = 0; var29 < var13; var29++) {
         double var30 = var18 + var29 * var14;

         for (int var32 = 0; var32 < var11; var32++) {
            double var33 = var16 + var32 * var22;

            for (int var35 = 0; var35 < var12; var35++) {
               double var36 = var20 + var35 * var24;
               if (!(l1lll11l1l(var1, var33, var30, var36) > var27)) {
                  Vec3d var38 = new Vec3d(var33, var30, var36);
                  if (this.II1Il11l111II11IIl(var1, var38, var3, var4)) {
                     var26.add(var38);
                  }
               }
            }
         }
      }

      return var26;
   }

   public Vec3d II1Il11l111II11IIl(Vec3d var1, Box var2, float var3, Vec3d var4, boolean var5) {
      if (__avt == 23070) {
         List var6 = this.II1Il11l111II11IIl(var1, var2, var3, var5);
         List var7 = this.l1lll11l1l(var6, var3);
         Vec3d var8 = this.l1I1IlllIlI(var1, var7, var3, var5);
         if (var8 == null) {
            var8 = this.l1I1IlllIlI(var1, var6, var3, var5);
         }

         if (var8 == null) {
            var8 = this.IllI1l1l1(var1, var6);
         }

         this.CosmeticsConfig(var4);
         return (var8 == null ? var2.getCenter() : var8).add(this.yy);
      } else {
         throw new IllegalStateException();
      }
   }

   private void CosmeticsConfig(Vec3d var1) {
      this.yy = this.yy.add(this.yx.nextGaussian(), this.yx.nextGaussian(), this.yx.nextGaussian()).multiply(var1);
   }

   private Vec3d IllI1l1l1(Vec3d var1, List<Vec3d> var2) {
      return var2 != null && !var2.isEmpty() ? var2.stream().min(Comparator.comparingDouble(var1x -> var1x.squaredDistanceTo(var1))).orElse(null) : null;
   }

   private Vec3d II1Il11l111II11IIl(Vec3d var1, List<Vec3d> var2, float var3, boolean var4) {
      if (var2 != null && !var2.isEmpty()) {
         Vec3d var5 = this.II1IIlI11I1IlIllIIIIII111lll1I(var2);
         return this.II1Il11l111II11IIl(var1, var5, var3, var4)
            ? var5
            : var2.stream()
               .filter(var4x -> this.II1Il11l111II11IIl(var1, var4x, var3, var4))
               .min(
                  Comparator.comparingDouble(
                     var1x -> {
                        l1I11III1lllIII1l var2x = II1Il11l111II11IIl.l1I1IlllIlI()
                           .PotionItemFilter()
                           .I1IIIII1IIlIIllIlI1I1l1l1lIII()
                           .CosmeticsConfig(Rotation.ItemFilter(var1x, var1));
                        return Math.abs(var2x.l1llI1lI1l1I1lIIl1lIll()) + Math.abs(var2x.l1llIlI1Il());
                     }
                  )
               )
               .orElse(null);
      } else {
         return null;
      }
   }

   private int llI1l111111I1lll1IIl11lllIIl1(double var1) {
      if (var1 <= 0.0) {
         return 1;
      }

      int var3 = (int)Math.ceil(var1 / 0.15) + 1;
      int var4 = Math.min(var3, 14);
      return Math.max(2, var4);
   }

   private static double l1lll11l1l(Vec3d var0, double var1, double var3, double var5) {
      double var7 = var1 - var0.x;
      double var9 = var3 - var0.y;
      double var11 = var5 - var0.z;
      return var7 * var7 + var9 * var9 + var11 * var11;
   }

   private Vec3d l1I1IlllIlI(Vec3d var1, List<Vec3d> var2) {
      return var2 != null && !var2.isEmpty()
         ? var2.stream()
            .min(
               Comparator.comparingDouble(
                  var1x -> {
                     l1I11III1lllIII1l var2x = II1Il11l111II11IIl.l1I1IlllIlI()
                        .PotionItemFilter()
                        .I1IIIII1IIlIIllIlI1I1l1l1lIII()
                        .CosmeticsConfig(Rotation.ItemFilter(var1x, var1));
                     return Math.abs(var2x.l1llI1lI1l1I1lIIl1lIll()) + Math.abs(var2x.l1llIlI1Il());
                  }
               )
            )
            .orElse(null)
         : null;
   }

   public boolean II1Il11l111II11IIl(LivingEntity var1, float var2, boolean var3) {
      Box var4 = var1.getBoundingBox();
      Vec3d var5 = GC.player.getEyePos();
      if (II1Il11l111II11IIl(var5, var4, var2)) {
         return false;
      }

      double var6 = var4.getLengthX();
      double var8 = var4.getLengthY();
      double var10 = var4.getLengthZ();
      int var12 = this.llI1l111111I1lll1IIl11lllIIl1(var6);
      int var13 = this.llI1l111111I1lll1IIl11lllIIl1(var10);
      int var14 = Math.max(2, 14);
      double var15 = var8 / (var14 - 1);
      double var17 = var4.minX;
      double var19 = var4.minY;
      double var21 = var4.minZ;
      double var23 = var12 <= 1 ? 0.0 : var6 / (var12 - 1);
      double var25 = var13 <= 1 ? 0.0 : var10 / (var13 - 1);
      double var27 = (double)var2 * var2;

      for (int var29 = 0; var29 < var14; var29++) {
         double var30 = var19 + var29 * var15;

         for (int var32 = 0; var32 < var12; var32++) {
            double var33 = var17 + var32 * var23;

            for (int var35 = 0; var35 < var13; var35++) {
               double var36 = var21 + var35 * var25;
               if (!(l1lll11l1l(var5, var33, var30, var36) > var27)) {
                  Vec3d var38 = new Vec3d(var33, var30, var36);
                  if (this.II1Il11l111II11IIl(var5, var38, var2, var3)) {
                     return true;
                  }
               }
            }
         }
      }

      return false;
   }

   private Vec3d II1IIlI11I1IlIllIIIIII111lll1I(List<Vec3d> var1) {
      double var2 = 0.0;
      double var4 = 0.0;
      double var6 = 0.0;
      int var8 = var1.size();

      for (Vec3d var10 : var1) {
         var2 += var10.x;
         var4 += var10.y;
         var6 += var10.z;
      }

      return new Vec3d(var2 / var8, var4 / var8, var6 / var8);
   }

   private boolean II1Il11l111II11IIl(Vec3d var1, Vec3d var2, float var3, boolean var4) {
      if (var1.squaredDistanceTo(var2) > (double)var3 * var3) {
         return false;
      }

      if (var4) {
         return true;
      }

      RaycastContext var5 = new RaycastContext(var1, var2, ShapeType.COLLIDER, FluidHandling.NONE, GC.player);
      BlockHitResult var6 = lIIII11lIIl1.II1Il11l111II11IIl(var5, Aura.lIII11IlIIIlIIl1llllI11I::II1Il11l111II11IIl);
      return var6.getType() != Type.BLOCK;
   }

   private boolean l1I1IlllIlI(LivingEntity var1, float var2, boolean var3) {
      return false;
   }
}
