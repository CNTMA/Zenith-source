package org.zenith;

import lombok.Generated;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.Frustum;
import net.minecraft.client.util.Window;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import org.jetbrains.annotations.NotNull;
import org.joml.Vector3f;
import org.joml.Vector4d;
import org.joml.Vector4f;

public final class ll1IIIII1I11l11 implements Globals {
   private static final int[] GM = new int[]{0, 0, 1, 1};
   private static boolean GN = false;
   private static final Vector3f GP = new Vector3f();
   private static final Vector4f GQ = new Vector4f();
   private static final int __avt = __aetherealVaultGate();

   public static boolean lllIlIIIII1l(Vec3d var0) {
      Camera var1 = GC.getEntityRenderDispatcher().camera;
      Rotation var2 = I1I111ll.lI1lIIlIIll1(var0);
      return Math.abs(MathHelper.wrapDegrees(var2.I1lIlI1lI11I1lIIII() - var1.getYaw())) < 90.0F
            && Math.abs(MathHelper.wrapDegrees(var2.lIl11l1I1lllI1I1l() - var1.getPitch())) < 60.0F
         || NbtItemFilter(new Box(BlockPos.ofFloored(var0)));
   }

   public static boolean NbtItemFilter(Box var0) {
      Frustum var1 = IlIlllI1I1lI1lI1.Il11lIl1111lI();
      return var0 != null && var1 != null && var1.isVisible(var0);
   }

   public static boolean II1Il11l111II11IIl(Vector4d var0) {
      return var0 == null || var0.x < 0.0 && var0.z < 1.0 || var0.y < 0.0 && var0.w < 1.0;
   }

   @NotNull
   public static Vec3d lllI1l1lllIl1l1(Vec3d var0) {
      if (!GN) {
         II11ll1lIll1llllIlIlll1Illl();
      }

      Vec3d var1 = GC.getEntityRenderDispatcher().camera.getCameraPos();
      float var2 = (float)(var0.x - var1.x);
      float var3 = (float)(var0.y - var1.y);
      float var4 = (float)(var0.z - var1.z);
      boolean var5 = GC.isOnThread();
      Vector3f var6 = var5 ? GP : new Vector3f();
      Vector4f var7 = var5 ? GQ : new Vector4f();
      Vector4f var8 = var7.set(var2, var3, var4, 1.0F).mul(l1l1IIlI11l11I1l1l.IlllI1llI());
      l1l1IIlI11l11I1l1l.II1I111I1().project(var8.x(), var8.y(), var8.z(), GM, var6);
      double var9 = GC.getWindow().getScaleFactor();
      return new Vec3d(var6.x / var9, (GC.getWindow().getFramebufferHeight() - var6.y) / var9, var6.z);
   }

   public static void II11ll1lIll1llllIlIlll1Illl() {
      if (__avt == 23070) {
         Window var0 = GC.getWindow();
         GM[0] = 0;
         GM[1] = 0;
         GM[2] = Math.max(1, var0.getFramebufferWidth());
         GM[3] = Math.max(1, var0.getFramebufferHeight());
         GN = true;
      } else {
         throw new IllegalStateException();
      }
   }

   public static Vector4d lI11II1lI11llI1I1lIIl(Entity var0) {
      Vector4d var1 = null;

      for (Vec3d var5 : II1Il11l111II11IIl(var0, lIlIIlI1IlllI11.StoreManager(var0))) {
         var5 = lllI1l1lllIl1l1(var5);
         if (var5.z > 0.0 && var5.z < 1.0) {
            if (var1 == null) {
               var1 = new Vector4d(var5.x, var5.y, var5.z, 0.0);
            }

            var1.x = Math.min(var5.x, var1.x);
            var1.y = Math.min(var5.y, var1.y);
            var1.z = Math.max(var5.x, var1.z);
            var1.w = Math.max(var5.y, var1.w);
         }
      }

      return var1;
   }

   @Generated
   private ll1IIIII1I11l11() {
      throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
   }

   public static double l1I1IlllIlI(Vector4d var0) {
      return var0.x + (var0.z - var0.x) / 2.0;
   }

   public static void Il1lIl1llIl1() {
      if (__avt == 23070) {
         GN = false;
      } else {
         throw new IllegalStateException();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   @NotNull
   public static Vec3d[] II1Il11l111II11IIl(Entity var0, Vec3d var1) {
      Box var2 = var0.getBoundingBox();
      Box var3 = new Box(
         var2.minX - var0.getX() + var1.x - 0.1F,
         var2.minY - var0.getY() + var1.y - 0.1F,
         var2.minZ - var0.getZ() + var1.z - 0.1F,
         var2.maxX - var0.getX() + var1.x + 0.1F,
         var2.maxY - var0.getY() + var1.y + 0.1F,
         var2.maxZ - var0.getZ() + var1.z + 0.1F
      );
      return new Vec3d[]{
         new Vec3d(var3.minX, var3.minY, var3.minZ),
         new Vec3d(var3.minX, var3.maxY, var3.minZ),
         new Vec3d(var3.maxX, var3.minY, var3.minZ),
         new Vec3d(var3.maxX, var3.maxY, var3.minZ),
         new Vec3d(var3.minX, var3.minY, var3.maxZ),
         new Vec3d(var3.minX, var3.maxY, var3.maxZ),
         new Vec3d(var3.maxX, var3.minY, var3.maxZ),
         new Vec3d(var3.maxX, var3.maxY, var3.maxZ)
      };
   }
}
