package org.zenith;

import java.nio.ByteBuffer;
import java.util.Arrays;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.CampfireBlock;
import net.minecraft.fluid.FluidState;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.BlockPos.Mutable;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.BlockView;
import net.minecraft.world.LightType;
import net.minecraft.world.World;
import net.minecraft.world.Heightmap.Type;
import net.minecraft.world.chunk.WorldChunk;

public final class II1IIll1IlI1llII1lIlI1I1 {
   public static final double alI = Double.NEGATIVE_INFINITY;
   private static final int alJ = 12;
   private static final int alK = 30000000;
   private static final double alL = 1.0E-4;
   private static final double alM = 0.05;
   private static final float alN = 10.0F;
   private static final float alO = 13.0F;
   public static final double alP = -128.0;
   public static final double alQ = 64.0;
   private int alR;
   private int alS;
   private final int alT;
   private final int alU;
   private final double[] alV;
   private final double[] alW;
   private final double[] alX;
   private final boolean[] alY;
   private final boolean[] alZ;
   private final boolean[] ama;
   private final float[] amb;
   private final byte[] amc;
   private static long amd;
   private long llI1lIl111l1I1l1;
   private WorldChunk ame;
   private int Il1IIIIlll111llIIl1l1IlIl1;
   private int I1I1lllIlI11IIl111I11IIIll;
   private long amf;
   private double amg;
   private int[] amh;
   private static final int __avt = 23070;

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private static float WardrobeManager(int var0) {
      if (var0 <= 10.0F) {
         return 0.0F;
      }

      float var1 = Math.min(1.0F, (var0 - 10.0F) / 3.0F);
      return var1 * var1 * (3.0F - 2.0F * var1);
   }

   private static double l1Il1I1I1I1I1l1l1llI111I(int var0, int var1) {
      double var2 = 0.0;
      if (var1 <= -2) {
         var2++;
      }

      if (var1 <= -4 && Math.abs(var0) <= 3) {
         var2++;
      }

      if (var0 >= 3 && var1 >= 1) {
         var2++;
      }

      return var2;
   }

   public boolean I1IlII1l1l1lll(int var1, int var2) {
      return var1 >= -this.alT && var1 <= this.alT && var2 >= -this.alT && var2 <= this.alT ? this.alZ[this.IIIlI11l111Il1ll1I1l1I1lllll(var1, var2)] : false;
   }

   private void l1I1IlllIlI(int var1, int var2, int var3, int var4, int var5) {
      int var6 = var1 * this.alU + var2;
      int var7 = var3 * this.alU + var4;
      System.arraycopy(this.alV, var6, this.alV, var7, var5);
      System.arraycopy(this.alW, var6, this.alW, var7, var5);
      System.arraycopy(this.alX, var6, this.alX, var7, var5);
      System.arraycopy(this.alY, var6, this.alY, var7, var5);
      System.arraycopy(this.alZ, var6, this.alZ, var7, var5);
      System.arraycopy(this.ama, var6, this.ama, var7, var5);
      System.arraycopy(this.amb, var6, this.amb, var7, var5);
      System.arraycopy(this.amc, var6, this.amc, var7, var5);
   }

   public void l1I1IlllIlI(ByteBuffer var1) {
      for (int var2 = -this.alT; var2 <= this.alT; var2++) {
         for (int var3 = -this.alT; var3 <= this.alT; var3++) {
            int var4 = this.IIIlI11l111Il1ll1I1l1I1lllll(var3, var2);
            double var5 = this.alW[var4];
            int var7 = var5 == Double.NEGATIVE_INFINITY ? 0 : (int)Math.max(1L, Math.min(65535L, Math.round((var5 - -128.0) * 64.0)));
            var1.put((byte)(var7 >>> 8));
            var1.put((byte)var7);
            var1.put((byte)(this.ama[var4] ? 255 : 0));
            var1.put((byte)-1);
         }
      }
   }

   public double CloudPresence(double var1, double var3) {
      return this.lI1II1ll1IIlI1l1lIl1((int)Math.floor(var1) - this.alR, (int)Math.floor(var3) - this.alS);
   }

   public boolean lIllllII11IIIll11I(int var1, int var2) {
      return var1 >= -this.alT && var1 <= this.alT && var2 >= -this.alT && var2 <= this.alT ? this.alY[this.IIIlI11l111Il1ll1I1l1I1lllll(var1, var2)] : false;
   }

   public void l1I1IlllIlI(World var1, int var2, int var3) {
      int var4 = var2 - this.alR;
      int var5 = var3 - this.alS;
      if (var4 != 0 || var5 != 0) {
         if (Math.abs(var4) < this.alU && Math.abs(var5) < this.alU) {
            this.alR = var2;
            this.alS = var3;
            int var6 = Math.max(0, -var4);
            int var7 = Math.min(this.alU - 1, this.alU - 1 - var4);
            int var8 = Math.max(0, -var5);
            int var9 = Math.min(this.alU - 1, this.alU - 1 - var5);
            int var10 = var9 - var8 + 1;
            int var11 = var8 + var5;
            if (var4 >= 0) {
               for (int var12 = var6; var12 <= var7; var12++) {
                  this.l1I1IlllIlI(var12 + var4, var11, var12, var8, var10);
               }
            } else {
               for (int var16 = var7; var16 >= var6; var16--) {
                  this.l1I1IlllIlI(var16 + var4, var11, var16, var8, var10);
               }
            }

            this.ame = null;
            Mutable var17 = new Mutable();

            for (int var13 = 0; var13 < this.alU; var13++) {
               boolean var14 = var13 >= var6 && var13 <= var7;

               for (int var15 = 0; var15 < this.alU; var15++) {
                  if (!var14 || var15 < var8 || var15 > var9) {
                     this.l1I1IlllIlI(var1, var17, var2 + var13 - this.alT, var3 + var15 - this.alT, var13 * this.alU + var15);
                  }
               }
            }

            this.ame = null;
         } else {
            this.II1Il11l111II11IIl(var1, var2, var3);
         }
      }
   }

   private II1IIll1IlI1llII1lIlI1I1(int var1, int var2, int var3) {
      this.llI1lIl111l1I1l1 = ++amd;
      this.amf = Long.MIN_VALUE;
      this.amg = Double.NEGATIVE_INFINITY;
      this.amh = new int[0];
      this.alR = var1;
      this.alS = var2;
      this.alT = var3;
      this.alU = var3 * 2 + 1;
      this.alV = new double[this.alU * this.alU];
      this.alW = new double[this.alU * this.alU];
      this.alX = new double[this.alU * this.alU];
      this.alY = new boolean[this.alU * this.alU];
      this.alZ = new boolean[this.alU * this.alU];
      this.ama = new boolean[this.alU * this.alU];
      this.amb = new float[this.alU * this.alU];
      this.amc = new byte[this.alU * this.alU];
   }

   private static double II1Il11l111II11IIl(World var0, BlockPos var1, BlockState var2, int var3) {
      FluidState var4 = var2.getFluidState();
      if (!var4.isEmpty()) {
         return var4.isIn(FluidTags.WATER) ? var3 + var4.getHeight(var0, var1) : Double.NEGATIVE_INFINITY;
      } else if (!var2.isIn(BlockTags.LEAVES) && !var2.isOf(Blocks.MAGMA_BLOCK) && !CampfireBlock.isLitCampfire(var2)) {
         double var5 = II1Il11l111II11IIl(var2, var0, var1);
         return var5 > 0.0 ? var3 + var5 : Double.NEGATIVE_INFINITY;
      } else {
         return Double.NEGATIVE_INFINITY;
      }
   }

   private static boolean CloudAvatarApi(BlockState var0) {
      return var0.isIn(BlockTags.PRESSURE_PLATES)
         || var0.isIn(BlockTags.RAILS)
         || var0.isIn(BlockTags.BUTTONS)
         || var0.isOf(Blocks.TRIPWIRE)
         || var0.isOf(Blocks.TRIPWIRE_HOOK)
         || var0.isOf(Blocks.REDSTONE_WIRE)
         || var0.isOf(Blocks.REPEATER)
         || var0.isOf(Blocks.COMPARATOR)
         || var0.isOf(Blocks.LEVER);
   }

   private void IllI1l1l1(World var1, Mutable var2, int var3, int var4, int var5) {
      this.alY[var5] = false;
      this.alZ[var5] = false;
      this.ama[var5] = false;
      this.amb[var5] = 0.0F;
      this.amc[var5] = 0;
      this.alX[var5] = Double.NEGATIVE_INFINITY;
      int var6 = var3 >> 4;
      int var7 = var4 >> 4;
      if (!var1.isChunkLoaded(var6, var7)) {
         this.alV[var5] = Double.NEGATIVE_INFINITY;
         this.alW[var5] = Double.NEGATIVE_INFINITY;
      } else {
         WorldChunk var8 = null;
         int var9;
         if (var3 >= -30000000 && var4 >= -30000000 && var3 < 30000000 && var4 < 30000000) {
            if (this.ame == null || this.Il1IIIIlll111llIIl1l1IlIl1 != var6 || this.I1I1lllIlI11IIl111I11IIIll != var7) {
               this.ame = var1.getChunk(var6, var7);
               this.Il1IIIIlll111llIIl1l1IlIl1 = var6;
               this.I1I1lllIlI11IIl111I11IIIll = var7;
            }

            var8 = this.ame;
            var9 = var8.sampleHeightmap(Type.MOTION_BLOCKING, var3 & 15, var4 & 15) + 1;
         } else {
            var9 = var1.getTopY(Type.MOTION_BLOCKING, var3, var4);
         }

         int var10 = var1.getBottomY();
         if (var9 <= var10) {
            this.alV[var5] = Double.NEGATIVE_INFINITY;
            this.alW[var5] = Double.NEGATIVE_INFINITY;
         } else {
            this.alW[var5] = var9;
            var2.set(var3, var9 - 1, var4);
            BlockState var11 = II1Il11l111II11IIl(var1, var8, var2);
            this.ama[var5] = var11.isIn(BlockTags.LEAVES);
            this.alX[var5] = II1Il11l111II11IIl(var1, var2, var11, var9 - 1);
            var2.set(var3, var9, var4);
            BlockState var12 = II1Il11l111II11IIl(var1, var8, var2);
            if (!var12.isAir() && var12.getFluidState().isEmpty()) {
               double var13 = II1Il11l111II11IIl(var12, var1, var2);
               if (var13 > 0.0) {
                  this.alV[var5] = var9 + var13;
                  this.alY[var5] = !CloudAvatarApi(var12);
                  this.II1Il11l111II11IIl(var1, var2, var5, true);
                  return;
               }
            }

            this.alV[var5] = Double.NEGATIVE_INFINITY;
            int var23 = Math.max(var10, var9 - 12);
            boolean var14 = false;
            boolean var15 = false;

            for (int var16 = var9 - 1; var16 >= var23; var16--) {
               var2.set(var3, var16, var4);
               BlockState var17 = II1Il11l111II11IIl(var1, var8, var2);
               if (!var17.getFluidState().isEmpty()) {
                  this.alV[var5] = var16 + 1;
                  this.II1Il11l111II11IIl(var1, var2.set(var3, var16 + 1, var4), var5, false);
                  return;
               }

               if (var17.isIn(BlockTags.LEAVES)) {
                  this.alV[var5] = var16 + 1;
                  this.alY[var5] = true;
                  this.alZ[var5] = true;
                  this.II1Il11l111II11IIl(var1, var2.set(var3, var16 + 1, var4), var5, true);
                  return;
               }

               double var18 = II1Il11l111II11IIl(var17, var1, var2);
               if (var18 > 0.0) {
                  double var20 = var16 + var18;
                  this.alV[var5] = var20;
                  var2.set(var3, (int)Math.floor(var20 + 0.001), var4);
                  BlockState var22 = II1Il11l111II11IIl(var1, var8, var2);
                  this.alY[var5] = !CloudAvatarApi(var17) && !CloudAvatarApi(var22) && (!var14 || !var15);
                  this.II1Il11l111II11IIl(var1, var2, var5, true);
                  return;
               }

               if (var17.blocksMovement()) {
                  var14 = true;
               } else if (var14) {
                  var15 = true;
               }
            }
         }
      }
   }

   public float ll1lI11I11l1Il1II(int var1, int var2) {
      return this.lIllll1l1II1Il1Il(var1 - this.alR, var2 - this.alS) / 15.0F;
   }

   public int l1I1I1I1l11() {
      return this.alR;
   }

   private int IIIlI11l111Il1ll1I1l1I1lllll(int var1, int var2) {
      return (var1 + this.alT) * this.alU + var2 + this.alT;
   }

   public boolean l1I1lI1I11(double var1, double var3, double var5) {
      double var7 = this.I1lll11Il1l1lIllIll(var1, var5);
      return var7 == Double.NEGATIVE_INFINITY || var3 >= var7 - 0.95;
   }

   public double I1lll11Il1l1lIllIll(double var1, double var3) {
      return this.ll1l1II1ll1lI1Il((int)Math.floor(var1), (int)Math.floor(var3));
   }

   public double ll1l1II1ll1lI1Il(int var1, int var2) {
      int var3 = var1 - this.alR;
      int var4 = var2 - this.alS;
      return var3 >= -this.alT && var3 <= this.alT && var4 >= -this.alT && var4 <= this.alT
         ? this.alW[this.IIIlI11l111Il1ll1I1l1I1lllll(var3, var4)]
         : Double.NEGATIVE_INFINITY;
   }

   public int lIllll1l1II1Il1Il(int var1, int var2) {
      return var1 >= -this.alT && var1 <= this.alT && var2 >= -this.alT && var2 <= this.alT ? this.amc[this.IIIlI11l111Il1ll1I1l1I1lllll(var1, var2)] : 0;
   }

   public double lI1II1ll1IIlI1l1lIl1(int var1, int var2) {
      return var1 >= -this.alT && var1 <= this.alT && var2 >= -this.alT && var2 <= this.alT
         ? this.alV[this.IIIlI11l111Il1ll1I1l1I1lllll(var1, var2)]
         : Double.NEGATIVE_INFINITY;
   }

   public double II1IIIII1ll1IIIl1lI1l1IIlI1I(int var1, int var2) {
      int var3 = var1 - this.alR;
      int var4 = var2 - this.alS;
      return var3 >= -this.alT && var3 <= this.alT && var4 >= -this.alT && var4 <= this.alT
         ? this.alX[this.IIIlI11l111Il1ll1I1l1I1lllll(var3, var4)]
         : Double.NEGATIVE_INFINITY;
   }

   public int I1l1l1l1llI() {
      return this.alS;
   }

   public void IllI1l1l1(World var1, int var2, int var3) {
      int var4 = var2 - this.alR;
      int var5 = var3 - this.alS;
      if (var4 >= -this.alT && var4 <= this.alT && var5 >= -this.alT && var5 <= this.alT) {
         this.ame = null;
         boolean var6 = this.l1I1IlllIlI(var1, new Mutable(), var2, var3, this.IIIlI11l111Il1ll1I1l1I1lllll(var4, var5));
         this.ame = null;
         if (var6) {
            this.llI1lIl111l1I1l1 = ++amd;
         }
      }
   }

   public static double II1Il11l111II11IIl(BlockState var0, BlockView var1, BlockPos var2) {
      if (var0.isAir()) {
         return -1.0;
      }

      if (var0.isSolidBlock(var1, var2)) {
         return 1.0;
      }

      VoxelShape var3 = var0.getOutlineShape(var1, var2);
      if (var3.isEmpty()) {
         return -1.0;
      }

      double var4 = -1.0;

      for (Box var7 : var3.getBoundingBoxes()) {
         if (var7.minX <= 1.0E-4 && var7.minZ <= 1.0E-4 && var7.maxX >= 0.9999 && var7.maxZ >= 0.9999 && var7.maxY > var4) {
            var4 = var7.maxY;
         }
      }

      return var4 >= 0.05 ? Math.min(var4, 1.0) : -1.0;
   }

   public long lI11lIlllIIlIIl1IlIll1II1() {
      return this.llI1lIl111l1I1l1;
   }

   public double SkullItemFilter(int var1, int var2, int var3) {
      long var4 = this.llI1lIl111l1I1l1 * 1000003L + this.alR * 31L + this.alS * 961L + var1;
      if (var4 == this.amf) {
         return this.amg;
      }

      this.amf = var4;
      int var6 = Math.max(1, var3 - var2 + 2);
      if (this.amh.length < var6) {
         this.amh = new int[var6];
      } else {
         Arrays.fill(this.amh, 0, var6, 0);
      }

      int var7 = Math.min(var1, this.alT);
      int var8 = var7 * var7;
      int var9 = 0;

      for (int var10 = -var7; var10 <= var7; var10++) {
         for (int var11 = -var7; var11 <= var7; var11++) {
            if (var10 * var10 + var11 * var11 <= var8) {
               int var12 = this.IIIlI11l111Il1ll1I1l1I1lllll(var10, var11);
               double var13 = this.alV[var12];
               if (var13 != Double.NEGATIVE_INFINITY && !this.alZ[var12]) {
                  int var15 = Math.clamp((int)Math.floor(var13) - var2, 0, var6 - 1);
                  this.amh[var15]++;
                  var9++;
               }
            }
         }
      }

      if (var9 < 16) {
         this.amg = Double.NEGATIVE_INFINITY;
         return this.amg;
      }

      int var16 = Math.max(1, var9 * 3 / 10);
      int var17 = 0;

      for (int var18 = 0; var18 < var6; var18++) {
         var17 += this.amh[var18];
         if (var17 >= var16) {
            this.amg = var2 + var18;
            return this.amg;
         }
      }

      this.amg = Double.NEGATIVE_INFINITY;
      return this.amg;
   }

   private boolean l1I1IlllIlI(World var1, Mutable var2, int var3, int var4, int var5) {
      double var6 = this.alV[var5];
      double var8 = this.alW[var5];
      double var10 = this.alX[var5];
      boolean var12 = this.alY[var5];
      boolean var13 = this.alZ[var5];
      boolean var14 = this.ama[var5];
      float var15 = this.amb[var5];
      byte var16 = this.amc[var5];
      this.IllI1l1l1(var1, var2, var3, var4, var5);
      return this.alV[var5] != var6
         || this.alW[var5] != var8
         || this.alX[var5] != var10
         || this.alY[var5] != var12
         || this.alZ[var5] != var13
         || this.ama[var5] != var14
         || this.amb[var5] != var15
         || this.amc[var5] != var16;
   }

   public int llI1lIllIl1Il1l1I1lIIl1Il() {
      return this.alT;
   }

   public static II1IIll1IlI1llII1lIlI1I1 II1Il11l111II11IIl(World var0, int var1, int var2, int var3) {
      if (__avt == 23070) {
         II1IIll1IlI1llII1lIlI1I1 var4 = new II1IIll1IlI1llII1lIlI1I1(var1, var2, var3);
         var4.II1Il11l111II11IIl(var0, var1, var2);
         return var4;
      } else {
         throw new IllegalStateException();
      }
   }

   private static BlockState II1Il11l111II11IIl(World var0, WorldChunk var1, BlockPos var2) {
      return var1 != null ? var1.getBlockState(var2) : var0.getBlockState(var2);
   }

   private void II1Il11l111II11IIl(World var1, BlockPos var2, int var3, boolean var4) {
      int var5 = var1.getLightLevel(LightType.BLOCK, var2);
      this.amc[var3] = (byte)var5;
      this.amb[var3] = var4 ? WardrobeManager(var5) : 0.0F;
   }

   public float I1Il11lI11lIIll1l(int var1, int var2) {
      return var1 >= -this.alT && var1 <= this.alT && var2 >= -this.alT && var2 <= this.alT ? this.amb[this.IIIlI11l111Il1ll1I1l1I1lllll(var1, var2)] : 0.0F;
   }

   public void II1Il11l111II11IIl(World var1, int var2, int var3) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      boolean var4 = this.alR != var2 || this.alS != var3;
      this.alR = var2;
      this.alS = var3;
      this.ame = null;
      Mutable var5 = new Mutable();

      for (int var6 = -this.alT; var6 <= this.alT; var6++) {
         for (int var7 = -this.alT; var7 <= this.alT; var7++) {
            var4 |= this.l1I1IlllIlI(var1, var5, var2 + var6, var3 + var7, this.IIIlI11l111Il1ll1I1l1I1lllll(var6, var7));
         }
      }

      this.ame = null;
      if (var4) {
         this.llI1lIl111l1I1l1 = ++amd;
      }
   }
}
