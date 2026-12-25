package org.zenith;

import texture2.unimi.dsi.fastutil.doubles.DoubleListIterator;
import java.lang.runtime.ObjectMethods;
import java.util.ArrayList;
import java.util.List;
import java.util.TreeSet;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec2f;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Direction.Axis;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.World;

public final class I11II1lllIIlllII1I1 {
   private static final int __avt = 23070;

   public static I11II1lllIIlllII1I1.II1Il11l111II11IIl II1Il11l111II11IIl(ClientPlayerEntity var0, float var1) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      Box var2 = var0.getBoundingBox();
      Vec3d var3 = var0.getVelocity();
      Vec3d var4 = l1I1IlllIlI(var0, var1);
      boolean var5 = var0.isOnGround();
      boolean var6 = false;
      double var7 = var0.fallDistance;
      Box var9 = var2;
      double var10 = 0.0;

      for (int var12 = 0; var12 < 2; var12++) {
         var3 = new Vec3d(
            var3.horizontalLengthSquared() >= 9.0E-6 ? var3.x : 0.0,
            Math.abs(var3.y) >= 0.003 ? var3.y : 0.0,
            var3.horizontalLengthSquared() >= 9.0E-6 ? var3.z : 0.0
         );
         BlockPos var13 = var12 == 0 ? var0.getVelocityAffectingPos() : l1IIIIl1lII1IlIIIll1(var2);
         float var14 = var5 ? var0.getEntityWorld().getBlockState(var13).getBlock().getSlipperiness() : 1.0F;
         if (var5 && var0.input.playerInput.jump() && !var6) {
            var3 = new Vec3d(var3.x, Math.max(var3.y, l1I1IlllIlI(var0)), var3.z);
            if (var0.isSprinting()) {
               float var15 = var1 * (float) (Math.PI / 180.0);
               var3 = var3.add(-MathHelper.sin(var15) * 0.2, 0.0, MathHelper.cos(var15) * 0.2);
            }

            var6 = true;
         }

         float var28 = var5 ? var0.getMovementSpeed() * (0.21600002F / (var14 * var14 * var14)) : (var0.isSprinting() ? 0.025999999F : 0.02F);
         var3 = var3.add(var4.multiply(var28));
         Vec3d var16 = II1Il11l111II11IIl(var0, var2, var3, var5, var7);
         Vec3d var17 = II1Il11l111II11IIl(var0, var2, var16, var5);
         var5 = var16.y < 0.0 && var16.y != var17.y;
         var2 = var2.offset(var17);
         var7 = var5 ? 0.0 : var7 + Math.max(0.0, -var17.y);
         var3 = new Vec3d(
            MathHelper.approximatelyEquals(var16.x, var17.x) ? var3.x : 0.0,
            var16.y != var17.y ? 0.0 : var3.y,
            MathHelper.approximatelyEquals(var16.z, var17.z) ? var3.z : 0.0
         );
         float var18 = II1Il11l111II11IIl(var0, var2);
         var3 = var3.multiply(var18, 1.0, var18);
         double var19 = var3.y;
         StatusEffectInstance var21 = var0.getStatusEffect(StatusEffects.LEVITATION);
         if (var21 != null) {
            var19 += (0.05 * (var21.getAmplifier() + 1) - var19) * 0.2;
         } else {
            double var22 = var0.getFinalGravity();
            if (var19 <= 0.0 && var0.hasStatusEffect(StatusEffects.SLOW_FALLING)) {
               var22 = Math.min(var22, 0.01);
            }

            var19 -= var22;
         }

         var3 = var0.hasNoDrag() ? new Vec3d(var3.x, var19, var3.z) : new Vec3d(var3.x * (var14 * 0.91F), var19 * 0.98F, var3.z * (var14 * 0.91F));
         if (var12 == 0) {
            var9 = var2;
         } else {
            var10 = var17.y;
         }
      }

      return new I11II1lllIIlllII1I1.II1Il11l111II11IIl(var9, var10);
   }

   private static Vec3d l1I1IlllIlI(ClientPlayerEntity var0, float var1) {
      Vec2f var2 = var0.input.getMovementInput().multiply(0.98F);
      if (var0.isUsingItem()) {
         var2 = var2.multiply(0.2F);
      }

      if (var0.shouldSlowDown()) {
         var2 = var2.multiply((float)var0.getAttributeValue(EntityAttributes.SNEAKING_SPEED));
      }

      float var3 = var2.length();
      if (var3 == 0.0F) {
         return Vec3d.ZERO;
      }

      float var4 = Math.abs(var2.x / var3);
      float var5 = Math.abs(var2.y / var3);
      float var6 = var5 > var4 ? var4 / var5 : var5 / var4;
      float var7 = Math.min(var3 * MathHelper.sqrt(1.0F + var6 * var6), 1.0F) / var3;
      var2 = var2.multiply(var7);
      float var8 = var1 * (float) (Math.PI / 180.0);
      float var9 = MathHelper.cos(var8);
      float var10 = MathHelper.sin(var8);
      return new Vec3d(var2.x * var9 - var2.y * var10, 0.0, var2.y * var9 + var2.x * var10);
   }

   private static float II1Il11l111II11IIl(ClientPlayerEntity var0, Box var1) {
      World var2 = var0.getEntityWorld();
      BlockState var3 = var2.getBlockState(BlockPos.ofFloored((var1.minX + var1.maxX) * 0.5, var1.minY, (var1.minZ + var1.maxZ) * 0.5));
      float var4 = var3.getBlock().getVelocityMultiplier();
      if (var4 == 1.0F && !var3.isOf(Blocks.WATER) && !var3.isOf(Blocks.BUBBLE_COLUMN)) {
         var4 = var2.getBlockState(l1IIIIl1lII1IlIIIll1(var1)).getBlock().getVelocityMultiplier();
      }

      return MathHelper.lerp((float)var0.getAttributeValue(EntityAttributes.MOVEMENT_EFFICIENCY), var4, 1.0F);
   }

   private static Vec3d II1Il11l111II11IIl(ClientPlayerEntity var0, Box var1, Vec3d var2, boolean var3, double var4) {
      float var6 = var0.getStepHeight();
      if (var0.isSneaking() && !(var2.y > 0.0)) {
         if (var3 || !(var4 >= var6) && !II1Il11l111II11IIl(var0, var1, 0.0, 0.0, var6 - var4)) {
            double var7 = var2.x;
            double var9 = var2.z;

            while (var7 != 0.0 && II1Il11l111II11IIl(var0, var1, var7, 0.0, var6)) {
               var7 = Il1II11Ill1Il11l1llIl11lIIIIl(var7);
            }

            while (var9 != 0.0 && II1Il11l111II11IIl(var0, var1, 0.0, var9, var6)) {
               var9 = Il1II11Ill1Il11l1llIl11lIIIIl(var9);
            }

            while (var7 != 0.0 && var9 != 0.0 && II1Il11l111II11IIl(var0, var1, var7, var9, var6)) {
               var7 = Il1II11Ill1Il11l1llIl11lIIIIl(var7);
               var9 = Il1II11Ill1Il11l1llIl11lIIIIl(var9);
            }

            return new Vec3d(var7, var2.y, var9);
         } else {
            return var2;
         }
      } else {
         return var2;
      }
   }

   private static double Il1II11Ill1Il11l1llIl11lIIIIl(double var0) {
      return Math.abs(var0) > 0.05 ? var0 - Math.copySign(0.05, var0) : 0.0;
   }

   private static boolean II1Il11l111II11IIl(ClientPlayerEntity var0, Box var1, double var2, double var4, double var6) {
      return var0.getEntityWorld()
         .isSpaceEmpty(
            var0,
            new Box(
               var1.minX + 1.0E-7 + var2, var1.minY - var6 - 1.0E-7, var1.minZ + 1.0E-7 + var4, var1.maxX - 1.0E-7 + var2, var1.minY, var1.maxZ - 1.0E-7 + var4
            )
         );
   }

   public static float l1I1IlllIlI(ClientPlayerEntity var0) {
      if (__avt == 23070) {
         World var1 = var0.getEntityWorld();
         float var2 = var1.getBlockState(var0.getBlockPos()).getBlock().getJumpVelocityMultiplier();
         if (var2 == 1.0F) {
            var2 = var1.getBlockState(var0.getVelocityAffectingPos()).getBlock().getJumpVelocityMultiplier();
         }

         return (float)var0.getAttributeValue(EntityAttributes.JUMP_STRENGTH) * var2 + var0.getJumpBoostVelocityModifier();
      } else {
         throw new IllegalStateException();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private static BlockPos l1IIIIl1lII1IlIIIll1(Box var0) {
      return BlockPos.ofFloored((var0.minX + var0.maxX) * 0.5, var0.minY - 0.500001F, (var0.minZ + var0.maxZ) * 0.5);
   }

   private static Vec3d II1Il11l111II11IIl(ClientPlayerEntity var0, Box var1, Vec3d var2, boolean var3) {
      float var4 = var0.getStepHeight();
      World var5 = var0.getEntityWorld();
      List var6 = var5.getEntityCollisions(var0, var1.stretch(var2).stretch(0.0, var4, 0.0));
      Vec3d var7 = Entity.adjustMovementForCollisions(var0, var2, var1, var5, var6);
      boolean var8 = var2.y < 0.0 && var2.y != var7.y;
      if (!(var4 <= 0.0F) && (var3 || var8) && (var2.x != var7.x || var2.z != var7.z)) {
         Box var9 = var8 ? var1.offset(0.0, var7.y, 0.0) : var1;
         Box var10 = var9.stretch(var2.x, var4, var2.z);
         if (!var8) {
            var10 = var10.stretch(0.0, -1.0E-5F, 0.0);
         }

         ArrayList var11 = new ArrayList(var6);
         var5.getBlockCollisions(var0, var10).forEach(var11::add);
         TreeSet var12 = new TreeSet();

         for (VoxelShape var14 : var11) {
            DoubleListIterator var15 = var14.getPointPositions(Axis.Y).iterator();

            while (var15.hasNext()) {
               double var16 = (Double)var15.next();
               float var18 = (float)(var16 - var9.minY);
               if (var18 >= 0.0F && var18 <= var4 && var18 != (float)var7.y) {
                  var12.add(var18);
               }
            }
         }

         for (float var20 : var12) {
            Vec3d var21 = Entity.adjustMovementForCollisions(var0, new Vec3d(var2.x, var20, var2.z), var9, var5, var6);
            if (var21.horizontalLengthSquared() > var7.horizontalLengthSquared()) {
               return var21.subtract(0.0, var1.minY - var9.minY, 0.0);
            }
         }

         return var7;
      } else {
         return var7;
      }
   }

   private I11II1lllIIlllII1I1() {
   }

   public static final class II1Il11l111II11IIl {
      private final Box l1IlIII11111Il11lI;
      private final double lII1l1lII1IllllI1II111l1lIl;
      private static final int __avt = 23070;

      public double l11lIIl11IIllll1Il() {
         return this.lII1l1lII1IllllI1II111l1lIl;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public II1Il11l111II11IIl(Box var1, double var2) {
         this.l1IlIII11111Il11lI = var1;
         this.lII1l1lII1IllllI1II111l1lIl = var2;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.l1IlIII11111Il11lI, this.lII1l1lII1IllllI1II111l1lIl);
      }

      public Box IIl1l1lI1I1I() {
         return this.l1IlIII11111Il11lI;
      }

      @Override
      public final String toString() {
         return "II1Il11l111II11IIl[" + "nextBox=" + this.l1IlIII11111Il11lI + ", " + "followingVerticalDelta=" + this.lII1l1lII1IllllI1II111l1lIl + "]";
      }
   }
}
