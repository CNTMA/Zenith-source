package org.zenith;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.util.math.MatrixStack;
import org.joml.Matrix3x2f;
import org.joml.Matrix3x2fc;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;

public final class l11llIIll11l11I1IIllIll1 {
   private static final int __avt = 23070;

   public static void II1Il11l111II11IIl(Matrix3x2f var0, Matrix4fc var1) {
      var0.set(var1.m00(), var1.m01(), var1.m10(), var1.m11(), var1.m30(), var1.m31());
   }

   public static MatrixStack l1I1IlllIlI(Matrix3x2fc var0) {
      MatrixStack var1 = new MatrixStack();
      var1.multiplyPositionMatrix(II1Il11l111II11IIl(var0));
      return var1;
   }

   public static MatrixStack lIIl11l111lIIl1ll(DrawContext var0) {
      return l1I1IlllIlI(var0.getMatrices());
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private l11llIIll11l11I1IIllIll1() {
   }

   public static Matrix3x2f l1IIl11lI(Matrix4f var0) {
      return new Matrix3x2f(var0.m00(), var0.m01(), var0.m10(), var0.m11(), var0.m30(), var0.m31());
   }

   public static Matrix4f l1lll11l1l(DrawContext var0) {
      if (__avt == 23070) {
         return II1Il11l111II11IIl(var0.getMatrices());
      } else {
         throw new IllegalStateException();
      }
   }

   public static void II1Il11l111II11IIl() {
   }

   public static Matrix4f II1Il11l111II11IIl(Matrix3x2fc var0, Matrix4f var1) {
      var1.identity();
      var1.m00(var0.m00());
      var1.m01(var0.m01());
      var1.m10(var0.m10());
      var1.m11(var0.m11());
      var1.m30(var0.m20());
      var1.m31(var0.m21());
      return var1;
   }

   public static Matrix4f II1Il11l111II11IIl(Matrix3x2fc var0) {
      if (__avt == 23070) {
         return II1Il11l111II11IIl(var0, new Matrix4f());
      } else {
         throw new IllegalStateException();
      }
   }
}
