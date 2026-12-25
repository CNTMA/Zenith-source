package org.zenith;

import java.lang.runtime.ObjectMethods;
import java.util.Comparator;
import java.util.List;
import java.util.Set;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

public final class IIl1III1I1IlllI1IlIllII1l1lIll {
   private static final IIl1III1I1IlllI1IlIllII1l1lIll.II1Il11l111II11IIl vo = new IIl1III1I1IlllI1IlIllII1l1lIll.II1Il11l111II11IIl(
      -173, -154, 52, 61, -188, -167
   );
   private static final IIl1III1I1IlllI1IlIllII1l1lIll.II1Il11l111II11IIl vp = new IIl1III1I1IlllI1IlIllII1l1lIll.II1Il11l111II11IIl(
      -147, -127, 51, 62, -161, -141
   );
   private static final Set<Block> vq = Set.of(
      Blocks.COAL_ORE,
      Blocks.DEEPSLATE_COAL_ORE,
      Blocks.IRON_ORE,
      Blocks.DEEPSLATE_IRON_ORE,
      Blocks.COPPER_ORE,
      Blocks.DEEPSLATE_COPPER_ORE,
      Blocks.GOLD_ORE,
      Blocks.DEEPSLATE_GOLD_ORE,
      Blocks.REDSTONE_ORE,
      Blocks.DEEPSLATE_REDSTONE_ORE,
      Blocks.EMERALD_ORE,
      Blocks.DEEPSLATE_EMERALD_ORE,
      Blocks.LAPIS_ORE,
      Blocks.DEEPSLATE_LAPIS_ORE,
      Blocks.DIAMOND_ORE,
      Blocks.DEEPSLATE_DIAMOND_ORE,
      Blocks.NETHER_GOLD_ORE,
      Blocks.NETHER_QUARTZ_ORE,
      Blocks.ANCIENT_DEBRIS,
      Blocks.CLAY
   );
   private static final int __avt = __aetherealVaultGate();

   static boolean IllI1l1l1(BlockPos var0, Vec3d var1, Vec3d var2, double var3) {
      Vec3d var5 = var0.toCenterPos().subtract(var1);
      double var6 = var5.x * var2.x + var5.z * var2.z;
      return var6 > -0.35 && var6 <= Math.min(var3 + 0.75, 4.25) && II1Il11l111II11IIl(var0, var1, var2) <= 2.25;
   }

   static double II1Il11l111II11IIl(BlockPos var0, Vec3d var1, Vec3d var2) {
      Vec3d var3 = var0.toCenterPos().subtract(var1);
      double var4 = var3.x * var2.x + var3.z * var2.z;
      double var6 = var1.x + var2.x * var4;
      double var8 = var1.z + var2.z * var4;
      double var10 = var0.getX() + 0.5 - var6;
      double var12 = var0.getZ() + 0.5 - var8;
      return var10 * var10 + var12 * var12;
   }

   public static boolean II1Il11l111II11IIl(IIl1III1I1IlllI1IlIllII1l1lIll.II1Il11l111II11IIl var0, BlockPos var1) {
      return var1.getX() >= var0.lIl1IllII111l111IIIllllll1l1()
         && var1.getX() <= var0.IIIl11Illl1l11III1()
         && var1.getY() >= var0.lI111Il1l1Il()
         && var1.getY() <= var0.l1ll11ll1III1l1llI()
         && var1.getZ() >= var0.l1llI11IIllII1l1IlII()
         && var1.getZ() <= var0.lllIIllllllIIlI1I1();
   }

   private IIl1III1I1IlllI1IlIllII1l1lIll() {
   }

   public static BlockHitResult II1Il11l111II11IIl(BlockPos var0, double var1, Vec3d var3) {
      Vec3d var4 = var0.toCenterPos();
      double var5 = 0.49;
      Vec3d[] var7 = new Vec3d[]{
         var4,
         var4.add(var5, 0.0, 0.0),
         var4.add(-var5, 0.0, 0.0),
         var4.add(0.0, var5, 0.0),
         var4.add(0.0, -var5, 0.0),
         var4.add(0.0, 0.0, var5),
         var4.add(0.0, 0.0, -var5)
      };

      for (Vec3d var11 : var7) {
         BlockHitResult var12 = lIIII11lIIl1.II1Il11l111II11IIl(var3, var1, Rotation.ItemFilter(var11, var3), false);
         if (var12 != null && var12.getType() != Type.MISS && var12.getBlockPos().equals(var0)) {
            return var12;
         }
      }

      return null;
   }

   public static boolean II1Il11l111II11IIl(IIl1III1I1IlllI1IlIllII1l1lIll.II1Il11l111II11IIl var0, Vec3d var1) {
      return var1.x >= var0.lIl1IllII111l111IIIllllll1l1()
         && var1.x <= var0.IIIl11Illl1l11III1() + 1.0
         && var1.z >= var0.l1llI11IIllII1l1IlII()
         && var1.z <= var0.lllIIllllllIIlI1I1() + 1.0;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public static IIl1III1I1IlllI1IlIllII1l1lIll.II1Il11l111II11IIl llI1lIII(boolean var0) {
      if (__avt == 23070) {
         return var0 ? vp : vo;
      } else {
         throw new IllegalStateException();
      }
   }

   public static boolean l1I1IlllIlI(IIl1III1I1IlllI1IlIllII1l1lIll.II1Il11l111II11IIl var0, BlockPos var1) {
      return var1.getX() >= var0.lIl1IllII111l111IIIllllll1l1()
         && var1.getX() <= var0.IIIl11Illl1l11III1()
         && var1.getY() >= var0.lI111Il1l1Il() - 3
         && var1.getY() <= var0.l1ll11ll1III1l1llI() + 3
         && var1.getZ() >= var0.l1llI11IIllII1l1IlII()
         && var1.getZ() <= var0.lllIIllllllIIlI1I1();
   }

   public static BlockPos II1Il11l111II11IIl(BlockPos var0, List<BlockPos> var1, Vec3d var2, Vec3d var3) {
      Vec3d var4 = var0.toCenterPos();
      Vec3d var5 = new Vec3d(var4.x - var3.x, 0.0, var4.z - var3.z);
      double var6 = var5.lengthSquared();
      if (var6 < 0.01) {
         return null;
      }

      double var8 = Math.sqrt(var6);
      Vec3d var10 = var5.multiply(1.0 / var8);
      return var1.stream()
         .filter(var1x -> !var1x.equals(var0))
         .filter(var4x -> IllI1l1l1(var4x, var3, var10, var8))
         .min(Comparator.<BlockPos>comparingDouble(var1x -> l1lll11l1l(var2, var1x)).thenComparingDouble(var2x -> II1Il11l111II11IIl(var2x, var3, var10)))
         .orElse(null);
   }

   public static boolean I1lIIII1III1lIlIl1l(Block var0) {
      if (__avt == 23070) {
         return vq.contains(var0);
      } else {
         throw new IllegalStateException();
      }
   }

   static boolean l1I1IlllIlI(BlockPos var0, Vec3d var1, Vec3d var2, double var3) {
      Vec3d var5 = var0.toCenterPos().subtract(var1);
      double var6 = var5.x * var2.x + var5.z * var2.z;
      return var6 > 0.0 && var6 <= var3 + 0.75 && II1Il11l111II11IIl(var0, var1, var2) <= 1.2;
   }

   public static boolean II1Il11l111II11IIl(IIl1III1I1IlllI1IlIllII1l1lIll.II1Il11l111II11IIl var0, World var1) {
      int var2 = var0.lIl1IllII111l111IIIllllll1l1() - 4;
      int var3 = var0.IIIl11Illl1l11III1() + 4;
      int var4 = var0.l1llI11IIllII1l1IlII() - 4;
      int var5 = var0.lllIIllllllIIlI1I1() + 4;
      int var6 = (var0.lIl1IllII111l111IIIllllll1l1() + var0.IIIl11Illl1l11III1()) / 2;
      int var7 = (var0.l1llI11IIllII1l1IlII() + var0.lllIIllllllIIlI1I1()) / 2;
      return var1.isChunkLoaded(new BlockPos(var2, var0.lI111Il1l1Il(), var4))
         && var1.isChunkLoaded(new BlockPos(var2, var0.lI111Il1l1Il(), var5))
         && var1.isChunkLoaded(new BlockPos(var3, var0.lI111Il1l1Il(), var4))
         && var1.isChunkLoaded(new BlockPos(var3, var0.lI111Il1l1Il(), var5))
         && var1.isChunkLoaded(new BlockPos(var6, var0.lI111Il1l1Il(), var7));
   }

   public static double l1lll11l1l(Vec3d var0, BlockPos var1) {
      double var2 = Math.max(var1.getX(), Math.min(var1.getX() + 1.0, var0.x));
      double var4 = Math.max(var1.getY(), Math.min(var1.getY() + 1.0, var0.y));
      double var6 = Math.max(var1.getZ(), Math.min(var1.getZ() + 1.0, var0.z));
      return var0.squaredDistanceTo(var2, var4, var6);
   }

   public static BlockPos II1Il11l111II11IIl(BlockPos var0, List<BlockPos> var1, Vec3d var2, Vec3d var3, int var4) {
      if (var0.getY() != var4) {
         return null;
      }

      Vec3d var5 = var0.toCenterPos();
      Vec3d var6 = new Vec3d(var5.x - var3.x, 0.0, var5.z - var3.z);
      double var7 = var6.lengthSquared();
      if (var7 < 0.01) {
         return null;
      }

      double var9 = Math.sqrt(var7);
      Vec3d var11 = var6.multiply(1.0 / var9);
      return var1.stream()
         .filter(var1x -> var1x.getY() == var0.getY())
         .filter(var4x -> l1I1IlllIlI(var4x, var3, var11, var9))
         .min(Comparator.<BlockPos>comparingDouble(var2x -> II1Il11l111II11IIl(var2x, var3, var11)).thenComparingDouble(var1x -> l1lll11l1l(var2, var1x)))
         .orElse(null);
   }

   public static final class II1Il11l111II11IIl {
      private final int vr;
      private final int vs;
      private final int vt;
      private final int vu;
      private final int vv;
      private final int vw;
      private static final int __avt = 23070;

      @Override
      public final String toString() {
         return "II1Il11l111II11IIl[" + "minX=" + this.vr + ", " + "maxX=" + this.vs + ", " + "minY=" + this.vt + ", " + "maxY=" + this.vu + ", " + "minZ=" + this.vv + ", " + "maxZ=" + this.vw + "]";
      }

      public int lIl1IllII111l111IIIllllll1l1() {
         return this.vr;
      }

      public int IIIl11Illl1l11III1() {
         return this.vs;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.vr, this.vs, this.vt, this.vu, this.vv, this.vw);
      }

      public int lI111Il1l1Il() {
         return this.vt;
      }

      public int l1llI11IIllII1l1IlII() {
         return this.vv;
      }

      public II1Il11l111II11IIl(int var1, int var2, int var3, int var4, int var5, int var6) {
         this.vr = var1;
         this.vs = var2;
         this.vt = var3;
         this.vu = var4;
         this.vv = var5;
         this.vw = var6;
      }

      public int lllIIllllllIIlI1I1() {
         return this.vw;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public int l1ll11ll1III1l1llI() {
         return this.vu;
      }
   }
}
