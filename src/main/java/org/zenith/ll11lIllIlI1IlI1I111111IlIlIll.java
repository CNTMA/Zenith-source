package org.zenith;

import java.lang.runtime.ObjectMethods;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Optional;
import java.util.PriorityQueue;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.fluid.FluidState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Direction.Axis;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

public final class ll11lIllIlI1IlI1I111111IlIlIll implements Globals {
   private static final double wQ = Math.sqrt(2.0);
   private static final int[][] wR = new int[][]{{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
   private static final int[][] wS = new int[][]{{1, 1}, {1, -1}, {-1, 1}, {-1, -1}};
   private static final int __avt = __aetherealVaultGate();

   public static Vec3d hlI11I(BlockPos var0) {
      return null;
   }

   public static Optional<ll11lIllIlI1IlI1I111111IlIlIll.lIIl11l111lIIl1ll> II1Il11l111II11IIl(
      BlockPos var0, BlockPos var1, ll11lIllIlI1IlI1I111111IlIlIll.IllI1l1l1 var2
   ) {
      if (__avt == 23070) {
         return GC.world == null ? Optional.empty() : II1Il11l111II11IIl(GC.world, var0, var1, var2);
      } else {
         throw new IllegalStateException();
      }
   }

   public static Vec3d II1l11Il1I1I(BlockPos var0) {
      return new Vec3d(var0.getX() + 0.5, var0.getY() + 0.15, var0.getZ() + 0.5);
   }

   public static Optional<ll11lIllIlI1IlI1I111111IlIlIll.lIIl11l111lIIl1ll> II1Il11l111II11IIl(
      World var0, BlockPos var1, BlockPos var2, ll11lIllIlI1IlI1I111111IlIlIll.IllI1l1l1 var3
   ) {
      if (var0 != null && var1 != null && var2 != null && var3 != null) {
         BlockPos var4 = var1.toImmutable();
         BlockPos var5 = var2.toImmutable();
         boolean var6 = var0.isChunkLoaded(var5.getX() >> 4, var5.getZ() >> 4);
         if (!IllI1l1l1(var0, var4)
            && !IllI1l1l1(var0, var5)
            && var0.isChunkLoaded(var4.getX() >> 4, var4.getZ() >> 4)
            && (var3.IlIlIl1I1lIlIII1111I() != ll11lIllIlI1IlI1I111111IlIlIll.l1I1IlllIlI.wY || var6)) {
            BlockPos var7 = IllI1l1l1(var0, var4, var3.llIIllI1I1lI1IllII1I());
            BlockPos var8 = var3.l11llll1II1IIl111l11I() == 0 && var6 ? IllI1l1l1(var0, var5, var3.llIIllI1I1lI1IllII1I()) : var5;
            if (var8 == null && var3.IlIlIl1I1lIlIII1111I() == ll11lIllIlI1IlI1I111111IlIlIll.l1I1IlllIlI.wZ) {
               var8 = var5;
            }

            if (var7 == null || var8 == null) {
               return Optional.empty();
            }

            if (IllI1l1l1(var7, var8, var3.l11llll1II1IIl111l11I())) {
               return Optional.of(new ll11lIllIlI1IlI1I111111IlIlIll.lIIl11l111lIIl1ll(List.of(var7)));
            }

            HashMap var9 = new HashMap();
            PriorityQueue var10 = new PriorityQueue<>(
               Comparator.comparingDouble(ll11lIllIlI1IlI1I111111IlIlIll.l1lll11l1l::I1l1lI1lIl11II1Il)
                  .thenComparingLong(ll11lIllIlI1IlI1I111111IlIlIll.l1lll11l1l::ll111111lI1IllllIll1)
            );
            ll11lIllIlI1IlI1I111111IlIlIll.II1Il11l111II11IIl var11 = new ll11lIllIlI1IlI1I111111IlIlIll.II1Il11l111II11IIl(
               var7, null, 0.0, l1lll11l1l(var7, var8, var3.l11llll1II1IIl111l11I())
            );
            ll11lIllIlI1IlI1I111111IlIlIll.II1Il11l111II11IIl var12 = var11;
            var9.put(var7, var11);
            long var13 = 0L;
            var10.add(new ll11lIllIlI1IlI1I111111IlIlIll.l1lll11l1l(var11, var11.wX, var13++));
            int var15 = 0;

            while (!var10.isEmpty() && var15 < var3.l1ll1IllIIIIIl()) {
               ll11lIllIlI1IlI1I111111IlIlIll.l1lll11l1l var16 = (ll11lIllIlI1IlI1I111111IlIlIll.l1lll11l1l)var10.poll();
               ll11lIllIlI1IlI1I111111IlIlIll.II1Il11l111II11IIl var17 = var16.l1IllI111l1ll1l();
               if (!var17.closed && var16.I1l1lI1lIl11II1Il() == var17.wX) {
                  var17.closed = true;
                  var15++;
                  if (II1Il11l111II11IIl(var17, var12)) {
                     var12 = var17;
                  }

                  if (IllI1l1l1(var17.wT, var8, var3.l11llll1II1IIl111l11I())) {
                     return Optional.of(new ll11lIllIlI1IlI1I111111IlIlIll.lIIl11l111lIIl1ll(II1Il11l111II11IIl(var17)));
                  }

                  for (ll11lIllIlI1IlI1I111111IlIlIll.l1IIl11lI var19 : l1I1IlllIlI(var0, var17.wT, var7, var3)) {
                     ll11lIllIlI1IlI1I111111IlIlIll.II1Il11l111II11IIl var20 = (ll11lIllIlI1IlI1I111111IlIlIll.II1Il11l111II11IIl)var9.get(
                        var19.llIllI1IIIIlll1lIlI1l11I()
                     );
                     double var21 = var17.wW + var19.l1ll1IlIl1I1ll1lII11I1();
                     if (var20 == null || !(var21 >= var20.wW)) {
                        if (var20 == null) {
                           var20 = new ll11lIllIlI1IlI1I111111IlIlIll.II1Il11l111II11IIl(
                              var19.llIllI1IIIIlll1lIlI1l11I(), var17, var21, l1lll11l1l(var19.llIllI1IIIIlll1lIlI1l11I(), var8, var3.l11llll1II1IIl111l11I())
                           );
                           var9.put(var19.llIllI1IIIIlll1lIlI1l11I(), var20);
                        } else {
                           var20.wV = var17;
                           var20.wW = var21;
                           var20.wX = var21 + var20.wU;
                           var20.closed = false;
                        }

                        if (II1Il11l111II11IIl(var20, var12)) {
                           var12 = var20;
                        }

                        var10.add(new ll11lIllIlI1IlI1I111111IlIlIll.l1lll11l1l(var20, var20.wX, var13++));
                     }
                  }
               }
            }

            return var3.IlIlIl1I1lIlIII1111I() == ll11lIllIlI1IlI1I111111IlIlIll.l1I1IlllIlI.wZ
               ? Optional.of(new ll11lIllIlI1IlI1I111111IlIlIll.lIIl11l111lIIl1ll(II1Il11l111II11IIl(var12)))
               : Optional.empty();
         } else {
            return Optional.empty();
         }
      } else {
         return Optional.empty();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private static double l1lll11l1l(BlockPos var0, BlockPos var1, int var2) {
      int var3 = Math.abs(var0.getX() - var1.getX());
      int var4 = Math.abs(var0.getZ() - var1.getZ());
      int var5 = Math.min(var3, var4);
      int var6 = Math.max(var3, var4) - var5;
      int var7 = var1.getY() - var0.getY();
      int var8 = Math.max(0, Math.abs(var7) - var2);
      double var9 = var7 > 0 ? var8 * 0.65 : var8 * 0.15;
      return var5 * wQ + var6 + var9;
   }

   public static Optional<ll11lIllIlI1IlI1I111111IlIlIll.lIIl11l111lIIl1ll> MojangApi(BlockPos var0, BlockPos var1) {
      if (__avt == 23070) {
         return GC.world == null ? Optional.empty() : II1Il11l111II11IIl(GC.world, var0, var1, ll11lIllIlI1IlI1I111111IlIlIll.IllI1l1l1.xi);
      } else {
         throw new IllegalStateException();
      }
   }

   @Nullable
   public static BlockPos Animation(BlockPos var0, BlockPos var1) {
      return MojangApi(var0, var1).map(var1x -> var1x.Render2DEvent(var0)).orElse(null);
   }

   private static boolean IllI1l1l1(World var0, BlockPos var1) {
      return var1.getY() < var0.getBottomY() || var1.getY() > var0.getTopYInclusive() - 1;
   }

   public static boolean II1Il11l111II11IIl(World var0, BlockPos var1, boolean var2) {
      return var0 != null && var1 != null && !IllI1l1l1(var0, var1) && var0.isChunkLoaded(var1.getX() >> 4, var1.getZ() >> 4) && l1I1IlllIlI(var0, var1, var2);
   }

   private ll11lIllIlI1IlI1I111111IlIlIll() {
   }

   private static boolean IllI1l1l1(World var0, BlockPos var1, BlockPos var2, ll11lIllIlI1IlI1I111111IlIlIll.IllI1l1l1 var3) {
      if (!IllI1l1l1(var0, var1) && var0.isChunkLoaded(var1.getX() >> 4, var1.getZ() >> 4)) {
         int var4 = var1.getX() - var2.getX();
         int var5 = var1.getZ() - var2.getZ();
         return Math.max(Math.abs(var4), Math.abs(var5)) <= var3.lIlIlll1I1IIl1III1();
      } else {
         return false;
      }
   }

   private static boolean IllI1l1l1(BlockPos var0, BlockPos var1, int var2) {
      return var0.getX() == var1.getX() && var0.getZ() == var1.getZ() && Math.abs(var0.getY() - var1.getY()) <= var2;
   }

   private static boolean II1Il11l111II11IIl(World var0, BlockPos var1, int var2, int var3, boolean var4) {
      BlockPos var5 = var1.add(var2, 0, 0);
      BlockPos var6 = var1.add(0, 0, var3);
      return l1lll11l1l(var0, var5, var4) && l1lll11l1l(var0, var5.up(), var4) && l1lll11l1l(var0, var6, var4) && l1lll11l1l(var0, var6.up(), var4);
   }

   private static boolean NbtItemFilter(BlockState var0) {
      return var0.isOf(Blocks.LAVA)
         || var0.isOf(Blocks.FIRE)
         || var0.isOf(Blocks.SOUL_FIRE)
         || var0.isOf(Blocks.CACTUS)
         || var0.isOf(Blocks.MAGMA_BLOCK)
         || var0.isOf(Blocks.CAMPFIRE)
         || var0.isOf(Blocks.SOUL_CAMPFIRE)
         || var0.isOf(Blocks.SWEET_BERRY_BUSH)
         || var0.isOf(Blocks.COBWEB)
         || var0.isOf(Blocks.POWDER_SNOW);
   }

   private static boolean l1I1IlllIlI(World var0, BlockPos var1, boolean var2) {
      if (!l1lll11l1l(var0, var1, var2) || !l1lll11l1l(var0, var1.up(), var2)) {
         return false;
      }

      if (var2 && !var0.getFluidState(var1).isEmpty()) {
         return true;
      }

      BlockPos var3 = var1.down();
      BlockState var4 = var0.getBlockState(var3);
      if (NbtItemFilter(var4)) {
         return false;
      }

      VoxelShape var5 = var4.getCollisionShape(var0, var3);
      if (var5.isEmpty()) {
         return false;
      }

      double var6 = var5.getMax(Axis.Y);
      return var6 >= 0.499 && var6 <= 1.001;
   }

   @Nullable
   private static BlockPos IllI1l1l1(World var0, BlockPos var1, boolean var2) {
      if (l1I1IlllIlI(var0, var1, var2)) {
         return var1.toImmutable();
      }

      BlockPos var3 = var1.up();
      return !IllI1l1l1(var0, var3) && l1I1IlllIlI(var0, var3, var2) ? var3.toImmutable() : null;
   }

   private static boolean II1Il11l111II11IIl(ll11lIllIlI1IlI1I111111IlIlIll.II1Il11l111II11IIl var0, ll11lIllIlI1IlI1I111111IlIlIll.II1Il11l111II11IIl var1) {
      int var2 = Double.compare(var0.wU, var1.wU);
      return var2 < 0 || var2 == 0 && var0.wW < var1.wW;
   }

   private static List<BlockPos> II1Il11l111II11IIl(ll11lIllIlI1IlI1I111111IlIlIll.II1Il11l111II11IIl var0) {
      ArrayList var1 = new ArrayList();

      for (ll11lIllIlI1IlI1I111111IlIlIll.II1Il11l111II11IIl var2 = var0; var2 != null; var2 = var2.wV) {
         var1.add(var2.wT);
      }

      Collections.reverse(var1);
      return var1;
   }

   private static List<ll11lIllIlI1IlI1I111111IlIlIll.l1IIl11lI> l1I1IlllIlI(
      World var0, BlockPos var1, BlockPos var2, ll11lIllIlI1IlI1I111111IlIlIll.IllI1l1l1 var3
   ) {
      ArrayList var4 = new ArrayList(var3.IIIIllll11II1l1l1l11l1() ? 8 : 4);
      II1Il11l111II11IIl(var0, var1, var2, var3, wR, var4);
      if (var3.IIIIllll11II1l1l1l11l1()) {
         II1Il11l111II11IIl(var0, var1, var2, var3, wS, var4);
      }

      return var4;
   }

   private static boolean l1lll11l1l(World var0, BlockPos var1, boolean var2) {
      BlockState var3 = var0.getBlockState(var1);
      if (!NbtItemFilter(var3) && var3.getCollisionShape(var0, var1).isEmpty()) {
         FluidState var4 = var3.getFluidState();
         return var4.isEmpty() || var2;
      } else {
         return false;
      }
   }

   private static void II1Il11l111II11IIl(
      World var0,
      BlockPos var1,
      BlockPos var2,
      ll11lIllIlI1IlI1I111111IlIlIll.IllI1l1l1 var3,
      int[][] var4,
      List<ll11lIllIlI1IlI1I111111IlIlIll.l1IIl11lI> var5
   ) {
      for (int[] var9 : var4) {
         int var10 = var9[0];
         int var11 = var9[1];
         boolean var12 = var10 != 0 && var11 != 0;
         double var13 = var12 ? wQ : 1.0;
         if (!var12 || II1Il11l111II11IIl(var0, var1, var10, var11, var3.llIIllI1I1lI1IllII1I())) {
            BlockPos var15 = var1.add(var10, 0, var11);
            if (IllI1l1l1(var0, var15, var2, var3) && l1I1IlllIlI(var0, var15, var3.llIIllI1I1lI1IllII1I())) {
               var5.add(new ll11lIllIlI1IlI1I111111IlIlIll.l1IIl11lI(var15.toImmutable(), var13));
            } else {
               BlockPos var16 = var1.add(var10, 1, var11);
               if (IllI1l1l1(var0, var16, var2, var3)
                  && l1lll11l1l(var0, var1.up(2), var3.llIIllI1I1lI1IllII1I())
                  && l1I1IlllIlI(var0, var16, var3.llIIllI1I1lI1IllII1I())) {
                  var5.add(new ll11lIllIlI1IlI1I111111IlIlIll.l1IIl11lI(var16.toImmutable(), var13 + 0.65));
               } else if (l1lll11l1l(var0, var15, var3.llIIllI1I1lI1IllII1I()) && l1lll11l1l(var0, var15.up(), var3.llIIllI1I1lI1IllII1I())) {
                  for (int var17 = 1; var17 <= var3.llIIll111IllII1I(); var17++) {
                     BlockPos var18 = var1.add(var10, -var17, var11);
                     if (!IllI1l1l1(var0, var18, var2, var3)) {
                        break;
                     }

                     if (l1I1IlllIlI(var0, var18, var3.llIIllI1I1lI1IllII1I())) {
                        var5.add(new ll11lIllIlI1IlI1I111111IlIlIll.l1IIl11lI(var18.toImmutable(), var13 + 0.2 + var17 * 0.15));
                        break;
                     }

                     if (!l1lll11l1l(var0, var18, var3.llIIllI1I1lI1IllII1I())) {
                        break;
                     }
                  }
               }
            }
         }
      }
   }

   public static final class II1Il11l111II11IIl {
      private final BlockPos wT;
      private final double wU;
      private ll11lIllIlI1IlI1I111111IlIlIll.II1Il11l111II11IIl wV;
      private double wW;
      private double wX;
      private boolean closed;
      private static final int __avt = 0;

      private II1Il11l111II11IIl(BlockPos var1, ll11lIllIlI1IlI1I111111IlIlIll.II1Il11l111II11IIl var2, double var3, double var5) {
         this.wT = var1;
         this.wV = var2;
         this.wW = var3;
         this.wU = var5;
         this.wX = var3 + var5;
      }

      private static int __aetherealVaultGate() {
         return 0;
      }
   }

   public static final class IllI1l1l1 {
      private final int xb;
      private final int xc;
      private final int xd;
      private final int xe;
      private final boolean xf;
      private final boolean xg;
      private final ll11lIllIlI1IlI1I111111IlIlIll.l1I1IlllIlI xh;
      public static final ll11lIllIlI1IlI1I111111IlIlIll.IllI1l1l1 xi = new ll11lIllIlI1IlI1I111111IlIlIll.IllI1l1l1(
         50000, 192, 3, 0, false, true, ll11lIllIlI1IlI1I111111IlIlIll.l1I1IlllIlI.wY
      );
      private static final int __avt = __aetherealVaultGate();

      public int lIlIlll1I1IIl1III1() {
         return this.xc;
      }

      public boolean llIIllI1I1lI1IllII1I() {
         return this.xf;
      }

      public int l1ll1IllIIIIIl() {
         return this.xb;
      }

      public IllI1l1l1(int var1, int var2, int var3, int var4, boolean var5, boolean var6) {
         this(var1, var2, var3, var4, var5, var6, ll11lIllIlI1IlI1I111111IlIlIll.l1I1IlllIlI.wY);
      }

      public boolean IIIIllll11II1l1l1l11l1() {
         return this.xg;
      }

      public IllI1l1l1(int var1, int var2, int var3, boolean var4, boolean var5) {
         this(var1, var2, var3, 0, var4, var5, ll11lIllIlI1IlI1I111111IlIlIll.l1I1IlllIlI.wY);
      }

      public IllI1l1l1(int var1, int var2, int var3, int var4, boolean var5, boolean var6, ll11lIllIlI1IlI1I111111IlIlIll.l1I1IlllIlI var7) {
         if (var1 <= 0) {
            throw new IllegalArgumentException("maxVisitedNodes must be positive");
         }

         if (var2 <= 0) {
            throw new IllegalArgumentException("maxRange must be positive");
         }

         if (var3 < 0) {
            throw new IllegalArgumentException("maxFallDistance cannot be negative");
         }

         if (var4 < 0) {
            throw new IllegalArgumentException("goalYTolerance cannot be negative");
         }

         if (var7 == null) {
            throw new IllegalArgumentException("pathMode cannot be null");
         }

         this.xb = var1;
         this.xc = var2;
         this.xd = var3;
         this.xe = var4;
         this.xf = var5;
         this.xg = var6;
         this.xh = var7;
      }

      public int l11llll1II1IIl111l11I() {
         return this.xe;
      }

      public ll11lIllIlI1IlI1I111111IlIlIll.l1I1IlllIlI IlIlIl1I1lIlIII1111I() {
         return this.xh;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      @Override
      public final String toString() {
         return "IllI1l1l1[" + "maxVisitedNodes=" + this.xb + ", " + "maxRange=" + this.xc + ", " + "maxFallDistance=" + this.xd + ", " + "goalYTolerance=" + this.xe + ", " + "allowWater=" + this.xf + ", " + "allowDiagonal=" + this.xg + ", " + "pathMode=" + this.xh + "]";
      }

      public int llIIll111IllII1I() {
         return this.xd;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.xb, this.xc, this.xd, this.xe, this.xf, this.xg, this.xh);
      }
   }

   public enum l1I1IlllIlI {
      wY,
      wZ;

      private static final int __avt = __aetherealVaultGate();

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }

   public static final class l1IIl11lI {
      private final BlockPos xo;
      private final double xp;
      private static final int __avt = 23070;

      @Override
      public final String toString() {
         return "l1IIl11lI[" + "position=" + this.xo + ", " + "cost=" + this.xp + "]";
      }

      public BlockPos llIllI1IIIIlll1lIlI1l11I() {
         return this.xo;
      }

      private l1IIl11lI(BlockPos var1, double var2) {
         this.xo = var1;
         this.xp = var2;
      }

      public double l1ll1IlIl1I1ll1lII11I1() {
         return this.xp;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.xo, this.xp);
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }

   public static final class l1lll11l1l {
      private final ll11lIllIlI1IlI1I111111IlIlIll.II1Il11l111II11IIl xj;
      private final double xk;
      private final long xl;
      private static final int __avt = 23070;

      private l1lll11l1l(ll11lIllIlI1IlI1I111111IlIlIll.II1Il11l111II11IIl var1, double var2, long var4) {
         this.xj = var1;
         this.xk = var2;
         this.xl = var4;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.xj, this.xk, this.xl);
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public double I1l1lI1lIl11II1Il() {
         return this.xk;
      }

      public long ll111111lI1IllllIll1() {
         return this.xl;
      }

      @Override
      public final String toString() {
         return "l1lll11l1l[" + "node=" + this.xj + ", " + "estimatedTotalCost=" + this.xk + ", " + "order=" + this.xl + "]";
      }

      public ll11lIllIlI1IlI1I111111IlIlIll.II1Il11l111II11IIl l1IllI111l1ll1l() {
         return this.xj;
      }
   }

   public static final class lIIl11l111lIIl1ll {
      private final List<BlockPos> xm;
      private int xn;
      private static final int __avt = 23070;

      public boolean lllIllllI() {
         return this.xn >= this.xm.size();
      }

      @Nullable
      public BlockPos I1lll11Il1l1lIllIll(Vec3d var1) {
         while (!this.lllIllllI()) {
            BlockPos var2 = this.xm.get(this.xn);
            double var3 = var1.x - (var2.getX() + 0.5);
            double var5 = var1.z - (var2.getZ() + 0.5);
            if (!(var3 * var3 + var5 * var5 > 0.2025) && !(Math.abs(var1.y - var2.getY()) > 0.75)) {
               this.xn++;
               continue;
            }
            break;
         }

         return this.lllIllllI() ? null : this.xm.get(this.xn);
      }

      @Nullable
      public Vec3d II1Il11I11lIlII1I1l11lIlIIl1l(Vec3d var1) {
         BlockPos var2 = this.I1lll11Il1l1lIllIll(var1);
         return var2 == null ? null : ll11lIllIlI1IlI1I111111IlIlIll.II1l11Il1I1I(var2);
      }

      @Nullable
      public BlockPos Render2DEvent(BlockPos var1) {
         for (int var2 = this.xn; var2 < this.xm.size(); var2++) {
            if (this.xm.get(var2).equals(var1)) {
               this.xn = var2 + 1;
               break;
            }
         }

         return this.lllIllllI() ? null : this.xm.get(this.xn);
      }

      public BlockPos I1IllI1lllIlIIIIllI11II111l() {
         if (__avt == 23070) {
            return this.xm.getLast();
         } else {
            throw new IllegalStateException();
         }
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      private lIIl11l111lIIl1ll(List<BlockPos> var1) {
         this.xm = List.copyOf(var1);
         this.xn = Math.min(1, var1.size());
      }

      @Nullable
      public Vec3d Render3DEvent(BlockPos var1) {
         BlockPos var2 = this.Render2DEvent(var1);
         return var2 == null ? null : ll11lIllIlI1IlI1I111111IlIlIll.II1l11Il1I1I(var2);
      }

      public List<BlockPos> I1l1lll1llll1IlI() {
         if (__avt == 23070) {
            return this.xm;
         } else {
            throw new IllegalStateException();
         }
      }

      public void reset() {
         this.xn = Math.min(1, this.xm.size());
      }
   }
}
