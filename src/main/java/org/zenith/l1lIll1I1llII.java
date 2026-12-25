package org.zenith;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.block.BlockState;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;

public final class l1lIll1I1llII {
   private static final double[] l1I11lI1IlI11lIl1llII1 = new double[]{0.5, 0.2, 0.8};
   private static final int __avt = __aetherealVaultGate();

   public static BlockHitResult II1Il11l111II11IIl(BlockPos var0, BlockPos var1, Vec3d var2, double var3) {
      MinecraftClient var5 = MinecraftClient.getInstance();
      if (var5.world != null && var5.player != null) {
         BlockState var6 = var5.world.getBlockState(var0);
         VoxelShape var7 = var6.getOutlineShape(var5.world, var0);
         Box var8 = var7.isEmpty() ? new Box(var0) : var7.getBoundingBox().offset(var0);
         if (var8.squaredMagnitude(var2) > (var3 + 0.5) * (var3 + 0.5)) {
            return null;
         }

         double var9 = var3 * var3;

         for (Vec3d var12 : IllI1l1l1(var8, var2)) {
            if (!(var2.squaredDistanceTo(var12) > (var3 + 1.0) * (var3 + 1.0))) {
               BlockHitResult var13 = Ill111IlI11l(var2, var12);
               if (var13 != null
                  && var13.getType() == Type.BLOCK
                  && II1Il11l111II11IIl(var13.getBlockPos(), var0, var1)
                  && var2.squaredDistanceTo(var13.getPos()) <= var9) {
                  return var13;
               }
            }
         }

         return null;
      } else {
         return null;
      }
   }

   private l1lIll1I1llII() {
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public static BlockHitResult Ill111IlI11l(Vec3d var0, Vec3d var1) {
      if (__avt == 23070) {
         MinecraftClient var2 = MinecraftClient.getInstance();
         Vec3d var3 = var1.subtract(var0);
         double var4 = var3.length();
         if (var4 < 1.0E-4) {
            return null;
         }

         Vec3d var6 = var0.add(var3.multiply((var4 + 0.3) / var4));
         return var2.world.raycast(new RaycastContext(var0, var6, ShapeType.OUTLINE, FluidHandling.NONE, var2.player));
      } else {
         throw new IllegalStateException();
      }
   }

   private static boolean II1Il11l111II11IIl(BlockPos var0, BlockPos var1, BlockPos var2) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      } else {
         return var0.equals(var1) || var2 != null && var0.equals(var2);
      }
   }

   private static void II1Il11l111II11IIl(List<Vec3d> var0, Box var1, int var2, double var3) {
      for (double var8 : l1I11lI1IlI11lIl1llII1) {
         for (double var13 : l1I11lI1IlI11lIl1llII1) {
            switch (var2) {
               case 0:
                  var0.add(new Vec3d(var3, I1l11IIlIIIll1l1lI1II(var1.minY, var1.maxY, var8), I1l11IIlIIIll1l1lI1II(var1.minZ, var1.maxZ, var13)));
                  break;
               case 1:
                  var0.add(new Vec3d(I1l11IIlIIIll1l1lI1II(var1.minX, var1.maxX, var8), var3, I1l11IIlIIIll1l1lI1II(var1.minZ, var1.maxZ, var13)));
                  break;
               default:
                  var0.add(new Vec3d(I1l11IIlIIIll1l1lI1II(var1.minX, var1.maxX, var8), I1l11IIlIIIll1l1lI1II(var1.minY, var1.maxY, var13), var3));
            }
         }
      }
   }

   public static BlockHitResult II1Il11l111II11IIl(BlockPos var0, BlockPos var1, Vec3d var2, Rotation var3, double var4) {
      Vec3d var6 = var2.add(var3.Il1I1llIIIlIlIllllllIIIlI1().multiply(var4));
      BlockHitResult var7 = Ill111IlI11l(var2, var6);
      return var7 != null
            && var7.getType() == Type.BLOCK
            && II1Il11l111II11IIl(var7.getBlockPos(), var0, var1)
            && var2.squaredDistanceTo(var7.getPos()) <= var4 * var4
         ? var7
         : null;
   }

   private static List<Vec3d> IllI1l1l1(Box var0, Vec3d var1) {
      ArrayList var2 = new ArrayList(28);
      var2.add(var0.getCenter());
      double var3 = 0.02;
      if (var1.y > var0.maxY) {
         II1Il11l111II11IIl(var2, var0, 1, var0.maxY - var3);
      }

      if (var1.y < var0.minY) {
         II1Il11l111II11IIl(var2, var0, 1, var0.minY + var3);
      }

      if (var1.x > var0.maxX) {
         II1Il11l111II11IIl(var2, var0, 0, var0.maxX - var3);
      }

      if (var1.x < var0.minX) {
         II1Il11l111II11IIl(var2, var0, 0, var0.minX + var3);
      }

      if (var1.z > var0.maxZ) {
         II1Il11l111II11IIl(var2, var0, 2, var0.maxZ - var3);
      }

      if (var1.z < var0.minZ) {
         II1Il11l111II11IIl(var2, var0, 2, var0.minZ + var3);
      }

      return var2;
   }

   private static double I1l11IIlIIIll1l1lI1II(double var0, double var2, double var4) {
      return var0 + (var2 - var0) * var4;
   }
}
