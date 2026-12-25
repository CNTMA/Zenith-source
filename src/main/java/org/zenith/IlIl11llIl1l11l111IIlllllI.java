package org.zenith;

import texture2.unimi.dsi.fastutil.doubles.DoubleArrayList;
import texture2.unimi.dsi.fastutil.ints.IntArrays;
import texture2.unimi.dsi.fastutil.longs.Long2DoubleOpenHashMap;
import texture2.unimi.dsi.fastutil.longs.Long2IntOpenHashMap;
import texture2.unimi.dsi.fastutil.longs.Long2LongOpenHashMap;
import texture2.unimi.dsi.fastutil.longs.LongArrayList;
import texture2.unimi.dsi.fastutil.longs.LongIterator;
import texture2.unimi.dsi.fastutil.longs.LongOpenHashSet;
import java.lang.runtime.ObjectMethods;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;

public final class IlIl11llIl1l11l111IIlllllI implements Globals {
   private static final int Av = 0;
   private static final int Aw = 1;
   private static final int Ax = 2;
   private static final int Ay = 30000;
   private static final int Az = 12000;
   private static final double AA = 70.0;
   private static final double AB = 45.0;
   private static final int AC = 8000;
   private static final double AD = 60.0;
   private static final double AE = 0.15;
   private static final double AF = 0.3;
   private static final double AG = 48.0;
   private static final double AH = 20.0;
   private static final int AI = 40;
   private static final double AJ = 7.1;
   private static final double AK = 0.3;
   private static final double AL = 5.7;
   private static final double AM = 15.0;
   private static final double AN = 20.0;
   private static final double AO = -0.5;
   private static final int AP = 30;
   private static final double AQ = 9.0;
   private static final int AR = 3000;
   private final Il11lII1II1I AS = new Il11lII1II1I();
   private final IlIl11llIl1l11l111IIlllllI.IllI1l1l1 AT = new IlIl11llIl1l11l111IIlllllI.IllI1l1l1();
   private final IlIl11llIl1l11l111IIlllllI.IllI1l1l1 AU = new IlIl11llIl1l11l111IIlllllI.IllI1l1l1();
   private final IlIl11llIl1l11l111IIlllllI.IllI1l1l1 AV = new IlIl11llIl1l11l111IIlllllI.IllI1l1l1();
   private final long[] AW = new long[16];
   private final double[] AX = new double[16];
   private final Long2LongOpenHashMap AY = new Long2LongOpenHashMap();
   private IlIl11llIl1l11l111IIlllllI.II1Il11l111II11IIl AZ = new IlIl11llIl1l11l111IIlllllI.II1Il11l111II11IIl(
      List.of(), List.of(), false, 3, null, 5.6, false, null, null, 0.0, false
   );
   private List<IlIl11llIl1l11l111IIlllllI.l1lll11l1l> Ba = List.of();
   private double Bb = 7.1;
   private boolean Bc;
   private final List<Vec3d> Bd = new ArrayList<>();
   private final List<Vec3d> Be = new ArrayList<>();
   private int[] Bf = new int[0];
   private int Bg;
   private String Bh = "";
   private static final int __avt = 23070;

   private static double II1Il11l111II11IIl(IlIl11llIl1l11l111IIlllllI.IllI1l1l1 var0, List<Vec3d> var1, long var2, int var4, int var5) {
      if (var0.Bw.contains(var2)) {
         return var0.Bu.get(var2);
      }

      double var6 = Double.MAX_VALUE;

      for (Vec3d var9 : var1) {
         double var10 = var9.x - (var4 + 0.5);
         double var12 = var9.z - (var5 + 0.5);
         var6 = Math.min(var6, Math.sqrt(var10 * var10 + var12 * var12));
      }

      return Math.max(var0.Bz, var6);
   }

   private double l1I1lII1llI1Il1I11lII1lll(long var1) {
      Vec3d var3 = new Vec3d(BlockPos.unpackLongX(var1) + 0.5, BlockPos.unpackLongY(var1) + 1.6, BlockPos.unpackLongZ(var1) + 0.5);
      double var4 = 0.0;
      int var6 = 0;

      for (IlIl11llIl1l11l111IIlllllI.l1lll11l1l var8 : this.Ba) {
         if (!var8.I1lII1I1Illl11Il1Il11lI1ll11ll()) {
            var6++;
            Vec3d var9 = var8.Ill1l1lI11Ill().add(0.0, 1.6, 0.0);
            BlockHitResult var10 = GC.world.raycast(new RaycastContext(var9, var3, ShapeType.COLLIDER, FluidHandling.NONE, GC.player));
            if (var10.getType() != Type.MISS && var10.getPos().squaredDistanceTo(var3) > 1.0) {
               var4 += 6.0;
            }
         }
      }

      return var6 == 0 ? 0.0 : var4 / var6;
   }

   private boolean IllI1l1l1(int var1, int var2, int var3, int var4) {
      return var1 == 2 ? this.AS.IIl1IlII1III1IIl1IIl(var2, var3, var4) : this.AS.lIIIlI1III1(var2, var3, var4);
   }

   private double I1IIlll1lIlI11lll11l11lI1l(long var1) {
      if (this.Bg == 0) {
         return 0.0;
      }

      int var3 = BlockPos.unpackLongX(var1);
      int var4 = BlockPos.unpackLongY(var1);
      int var5 = BlockPos.unpackLongZ(var1);
      if (this.AS.l1I1IIl111Il1l1l(var3, var4, var5)) {
         return -0.1;
      }

      double var6 = 0.0;

      for (int var8 = 0; var8 < this.Bg; var8++) {
         int var9 = var8 * 4;
         int var10 = this.Bf[var9] - var3;
         int var11 = this.Bf[var9 + 1] - var4;
         int var12 = this.Bf[var9 + 2] - var5;
         int var13 = var10 * var10 + var11 * var11 + var12 * var12;
         int var14 = this.Bf[var9 + 3];
         if (var14 == 2) {
            if (var13 < 256) {
               var6 += 2.0;
            }
         } else if (var13 < 64) {
            var6 += var14 == 1 ? 3.0 : 0.5;
         }
      }

      return Math.min(var6, 6.0);
   }

   private static double II1Il11l111II11IIl(long var0, Vec3d var2, double var3) {
      double var5 = BlockPos.unpackLongX(var0) + 0.5 - var2.x;
      double var7 = BlockPos.unpackLongZ(var0) + 0.5 - var2.z;
      double var9 = Math.abs(BlockPos.unpackLongY(var0) - var2.y);
      double var11 = Math.sqrt(var5 * var5 + var7 * var7);
      boolean var13 = var11 >= 15.5 || var9 >= 20.0;
      return Math.min(var11, 20.0) + (var13 ? 20.0 : 0.0) - var3 * 0.3;
   }

   private int II1Il11l111II11IIl(int var1, long var2, int var4) {
      int var5 = BlockPos.unpackLongX(var2);
      int var6 = BlockPos.unpackLongY(var2);
      int var7 = BlockPos.unpackLongZ(var2);
      int var8 = 0;
      int var9 = var1 == 2 ? 3 : 2;

      for (int var10 = 0; var10 < 4; var10++) {
         int var11 = var5 + (var10 == 0 ? 1 : (var10 == 1 ? -1 : 0));
         int var12 = var7 + (var10 == 2 ? 1 : (var10 == 3 ? -1 : 0));
         if (this.IllI1l1l1(var1, var11, var6, var12)) {
            this.AW[var8] = BlockPos.asLong(var11, var6, var12);
            this.AX[var8++] = 1.0;
         } else if (this.IllI1l1l1(var1, var11, var6 + 1, var12) && this.AS.l11II1IIl1IIlIll1IIl(var5, var6 + var9, var7)) {
            this.AW[var8] = BlockPos.asLong(var11, var6 + 1, var12);
            this.AX[var8++] = var1 == 2 ? 1.3 : 1.6;
         } else if (this.AS.l11II1IIl1IIlIll1IIl(var11, var6, var12)
            && this.AS.l11II1IIl1IIlIll1IIl(var11, var6 + 1, var12)
            && (var1 != 2 || this.AS.l11II1IIl1IIlIll1IIl(var11, var6 + 2, var12))) {
            for (int var13 = 1; var13 <= var4; var13++) {
               if (this.IllI1l1l1(var1, var11, var6 - var13, var12)) {
                  this.AW[var8] = BlockPos.asLong(var11, var6 - var13, var12);
                  this.AX[var8++] = var1 == 2 ? 1.0 : 1.0 + var13 * 0.2;
                  break;
               }

               if (!this.AS.l11II1IIl1IIlIll1IIl(var11, var6 - var13, var12)) {
                  break;
               }
            }
         }
      }

      for (int var14 = 0; var14 < 4; var14++) {
         int var15 = var14 < 2 ? 1 : -1;
         int var16 = (var14 & 1) == 0 ? 1 : -1;
         if (this.IllI1l1l1(var1, var5 + var15, var6, var7 + var16)
            && this.IllI1l1l1(var1, var5 + var15, var6, var7)
            && this.IllI1l1l1(var1, var5, var6, var7 + var16)) {
            this.AW[var8] = BlockPos.asLong(var5 + var15, var6, var7 + var16);
            this.AX[var8++] = 1.414;
         }
      }

      return var8;
   }

   private double II1Il11l111II11IIl(long var1, double var3) {
      if (!this.AU.active && !this.AV.active) {
         return Double.MAX_VALUE;
      }

      int var5 = BlockPos.unpackLongX(var1);
      int var6 = BlockPos.unpackLongZ(var1);
      double var7 = var3 / Math.max(1.0, this.AZ.lI11ll111l());
      double var9 = Double.MAX_VALUE;
      if (this.AU.active) {
         var9 = Math.min(var9, Math.max(0.0, II1Il11l111II11IIl(this.AU, this.Bd, var1, var5, var6)) / this.Bb + 0.3 - var7);
      }

      if (this.AV.active) {
         var9 = Math.min(var9, Math.max(0.0, II1Il11l111II11IIl(this.AV, this.Be, var1, var5, var6)) / 5.7 - var7);
      }

      return var9;
   }

   private double II1Il11l111II11IIl(long var1, double var3, double var5) {
      double var7 = BlockPos.unpackLongX(var1) + 0.5;
      double var9 = BlockPos.unpackLongY(var1);
      double var11 = BlockPos.unpackLongZ(var1) + 0.5;
      double var13 = this.Ba.isEmpty() ? 40.0 : Double.MAX_VALUE;
      boolean var15 = true;
      boolean var16 = true;

      for (IlIl11llIl1l11l111IIlllllI.l1lll11l1l var18 : this.Ba) {
         double var19 = var18.Ill1l1lI11Ill().x - var7;
         double var21 = var18.Ill1l1lI11Ill().z - var11;
         double var23 = Math.abs(var18.Ill1l1lI11Ill().y - var9);
         double var25 = Math.max(0.0, Math.sqrt(var19 * var19 + var21 * var21) - var18.I1llII1ll1lI11111II1lIIl11());
         double var27 = Math.min(var25, 40.0);
         if (var18.I1lII1I1Illl11Il1Il11lI1ll11ll()) {
            boolean var29 = var25 >= 15.0 || var23 >= 20.0;
            var27 += var29 ? 6.0 + 1.5 * Math.clamp(var25 - 15.0, 0.0, 15.0) : 1.5 * Math.max(-10.0, var25 - 15.0);
            if (!var29 && var18.l1IIllII1IlI1l111IIlllIlI1lI()) {
               var16 = false;
            }
         } else if (var25 < 48.0) {
            var15 = false;
         }

         var13 = Math.min(var13, var27);
      }

      double var30 = 0.0;
      if (var15 && this.Bc) {
         var30 += 8.0;
      }

      if (var5 != Double.MAX_VALUE) {
         var30 += var5 < 0.0 ? var5 * 8.0 : Math.min(var5, 4.0) * 1.5;
      }

      if (this.AV.active && this.AV.exhausted && !this.AV.Bw.contains(var1)) {
         var30 += var16 ? 10.0 : 3.0;
      }

      double var31 = Double.MAX_VALUE;

      for (Vec3d var22 : this.AZ.I1II11llII1Illl1IlIII111IIl()) {
         double var35 = var22.squaredDistanceTo(var7, var9, var11);
         var31 = Math.min(var31, var35);
         if (var35 < 36.0) {
            var30 -= 4.0;
            break;
         }

         if (var35 < 100.0) {
            var30 -= 2.0;
         }
      }

      if (this.AZ.I1lIII1l1() > 0.0 && !this.AZ.I1II11llII1Illl1IlIII111IIl().isEmpty()) {
         var30 += this.AZ.I1lIII1l1() * Math.min(30.0, Math.sqrt(var31));
      }

      if (this.AZ.IlllIlI1lIl()) {
         double var33 = 20.0;

         for (Vec3d var24 : this.AZ.l1l11111lllIll1II()) {
            var33 = Math.min(var33, Math.sqrt(var24.squaredDistanceTo(var7, var9, var11)));
         }

         var30 += var33 * 0.3;
      }

      if (this.AZ.lI1IlII1llI111l111111II() != null) {
         double var34 = var7 - this.AZ.lI1IlII1llI111l111111II().x;
         double var37 = var11 - this.AZ.lI1IlII1llI111l111111II().z;
         var30 += 0.35 * Math.min(50.0, Math.sqrt(var34 * var34 + var37 * var37));
      }

      return var13 + var30 - var3 * 0.15;
   }

   public void reset() {
      this.AS.reset();
      this.AY.clear();
   }

   private List<BlockPos> II1Il11l111II11IIl(long var1, DoubleArrayList var3) {
      int var4 = this.AT.Bx.size();
      if (var4 == 0) {
         return Collections.emptyList();
      }

      Long2IntOpenHashMap var5 = new Long2IntOpenHashMap(var4 * 2);

      for (int var6 = var4 - 1; var6 >= 0; var6--) {
         long var7 = this.AT.Bx.getLong(var6);
         int var9 = var5.addTo(var7, 1) + 1;
         if (this.AT.Bv.containsKey(var7)) {
            var5.addTo(this.AT.Bv.get(var7), var9);
         }
      }

      double[] var20 = new double[var4];
      int var21 = -1;
      long var8 = this.AZ.IlIl1I1I1l1lI11I1llI() == null ? Long.MIN_VALUE : this.AZ.IlIl1I1I1l1lI11I1llI().asLong();

      for (int var10 = 0; var10 < var4; var10++) {
         long var11 = this.AT.Bx.getLong(var10);
         int var13 = var5.get(var11);
         double var14 = Math.log(1.0 + var13 / 50.0) / Math.log(2.0);
         double var16 = this.AZ.l1Il1llI1l1II1ll11llI11I()
            ? 5.0 * var14 - (var13 < 30 ? 20.0 : 0.0)
            : (this.AZ.I1lIII1l1() >= 0.5 ? 2.0 * var14 - (var13 < 30 ? 3.0 : 0.0) : 4.0 * var14 - (var13 < 30 ? 12.0 : 0.0));
         var20[var10] = this.II1Il11l111II11IIl(var11, this.AT.Bu.get(var11), var3.getDouble(var10)) + var16;
         if (var11 == var8) {
            var21 = var10;
         }
      }

      double var22 = var20[0];
      int[] var12 = new int[var4];
      int var23 = 0;

      while (var23 < var4) {
         var12[var23] = var23++;
      }

      IntArrays.quickSort(var12, (var1x, var2) -> Double.compare(var20[var2], var20[var1x]));
      var23 = -1;
      double var25 = -Double.MAX_VALUE;

      for (int var26 = 0; var26 < Math.min(40, var4); var26++) {
         int var17 = var12[var26];
         double var18 = var20[var17] + this.l1I1lII1llI1Il1I11lII1lll(this.AT.Bx.getLong(var17));
         if (var18 > var25) {
            var25 = var18;
            var23 = var17;
         }
      }

      if (var21 > 0 && var23 != var21) {
         double var27 = var20[var21] + this.l1I1lII1llI1Il1I11lII1lll(var8);
         if (var25 < var27 + 3.0 && var27 > var22 && var3.getDouble(var21) >= -0.5) {
            var23 = var21;
            var25 = var27;
         }
      }

      if (!this.AZ.IlllIlI1lIl() || var23 > 0 && !(this.AT.Bu.get(this.AT.Bx.getLong(var23)) < 20.0) && !(var25 <= var22 + 1.0)) {
         if (var23 <= 0 || var25 <= var22 + 1.0) {
            return Collections.emptyList();
         }
      } else {
         var23 = -1;

         for (int var28 = 0; var28 < Math.min(120, var4); var28++) {
            int var29 = var12[var28];
            if (this.AT.Bu.get(this.AT.Bx.getLong(var29)) >= 20.0) {
               var23 = var29;
               break;
            }
         }

         if (var23 < 0) {
            return Collections.emptyList();
         }
      }

      return this.Ill111IlI11l(var1, this.AT.Bx.getLong(var23));
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public void l11Il1Il1IIl(BlockPos var1) {
      this.AY.put(var1.asLong(), System.currentTimeMillis() + 5000L);
   }

   private List<BlockPos> II1Il11l111II11IIl(long var1, Vec3d var3) {
      this.AT.clear();
      this.AT.l1I1IlllIlI(var1, 0.0);

      while (!this.AT.By.isEmpty() && this.AT.Bx.size() < 3000) {
         double var4 = this.AT.By.IIll1llIlllI11llIllII1ll1l();
         long var6 = this.AT.By.I1lI1ll111I();
         this.AT.By.pop();
         if (!(var4 > this.AT.Bu.get(var6)) && this.AT.Bw.add(var6)) {
            this.AT.Bx.add(var6);
            int var8 = this.II1Il11l111II11IIl(0, var6, this.AZ.l1ll11lIl());

            for (int var9 = 0; var9 < var8; var9++) {
               double var10 = var4 + this.AX[var9];
               if (var10 <= 9.0 && var10 < this.AT.Bu.get(this.AW[var9])) {
                  this.AT.Bu.put(this.AW[var9], var10);
                  this.AT.Bv.put(this.AW[var9], var6);
                  this.AT.By.II1Il11l111II11IIl(var10, this.AW[var9]);
               }
            }
         }
      }

      long var13 = var1;
      double var14 = II1Il11l111II11IIl(var1, var3, 0.0);

      for (int var15 = 1; var15 < this.AT.Bx.size(); var15++) {
         long var16 = this.AT.Bx.getLong(var15);
         double var11 = II1Il11l111II11IIl(var16, var3, this.AT.Bu.get(var16));
         if (var11 > var14) {
            var14 = var11;
            var13 = var16;
         }
      }

      return var13 == var1 ? Collections.emptyList() : this.Ill111IlI11l(var1, var13);
   }

   private int[] II1Il11l111II11IIl(int[] var1, int var2, int var3, int var4, int var5) {
      if ((this.Bg + 1) * 4 > var1.length) {
         var1 = Arrays.copyOf(var1, Math.max(64, var1.length * 2));
      }

      int var6 = this.Bg * 4;
      var1[var6] = var2;
      var1[var6 + 1] = var3;
      var1[var6 + 2] = var4;
      var1[var6 + 3] = var5;
      this.Bg++;
      return var1;
   }

   private void II1Il11l111II11IIl(IlIl11llIl1l11l111IIlllllI.IllI1l1l1 var1, int var2, int var3, double var4, int var6) {
      int var7 = 0;

      while (!var1.By.isEmpty()) {
         if (var7 >= var3) {
            var1.Bz = var1.By.IIll1llIlllI11llIllII1ll1l();
            return;
         }

         double var8 = var1.By.IIll1llIlllI11llIllII1ll1l();
         long var10 = var1.By.I1lI1ll111I();
         var1.By.pop();
         if (!(var8 > var1.Bu.get(var10)) && var1.Bw.add(var10)) {
            var7++;
            int var12 = this.II1Il11l111II11IIl(var2, var10, var6);

            for (int var13 = 0; var13 < var12; var13++) {
               double var14 = var8 + this.AX[var13];
               if (var14 <= var4 && var14 < var1.Bu.get(this.AW[var13])) {
                  var1.Bu.put(this.AW[var13], var14);
                  var1.By.II1Il11l111II11IIl(var14, this.AW[var13]);
               }
            }
         }
      }

      var1.Bz = var4;
      var1.exhausted = true;
   }

   private long l1lll11l1l(int var1, int var2, int var3, int var4) {
      int[] var5 = new int[]{0, -1, 1, -2, -3};

      for (int var9 : var5) {
         if (this.IllI1l1l1(var4, var1, var2 + var9, var3)) {
            return BlockPos.asLong(var1, var2 + var9, var3);
         }
      }

      return Long.MIN_VALUE;
   }

   public List<BlockPos> II1Il11l111II11IIl(BlockPos var1, List<IlIl11llIl1l11l111IIlllllI.l1lll11l1l> var2, IlIl11llIl1l11l111IIlllllI.II1Il11l111II11IIl var3) {
      long var4 = System.nanoTime();
      this.AZ = var3;
      this.Ba = var2;
      if (GC.world != null && (!var2.isEmpty() || var3.IlllIlI1lIl() || var3.II1l11II1I1l() != null || !(var3.I1lIII1l1() <= 0.0))) {
         long var6 = this.l1lll11l1l(var1.getX(), var1.getY(), var1.getZ(), 0);
         if (var6 == Long.MIN_VALUE) {
            this.Bh = "старт непроходим";
            return Collections.emptyList();
         } else {
            long var8 = System.currentTimeMillis();
            this.AY.long2LongEntrySet().removeIf(var2x -> var2x.getLongValue() < var8);
            if (var3.II1l11II1I1l() != null) {
               List var15 = this.II1Il11l111II11IIl(var6, var3.II1l11II1I1l());
               this.Bh = "уклонение: " + this.AT.Bx.size() + " узлов, " + (System.nanoTime() - var4) / 1000L / 1000.0 + " мс";
               return var15;
            } else {
               this.Bc = var2.stream().anyMatch(var0 -> !var0.I1lII1I1Illl11Il1Il11lI1ll11ll());
               this.PacketEvent(var1);
               this.I1llIIlll11lIllIll();
               int var10 = var3.llIlllll11IIII1llIIII1llI() ? 12000 : 30000;
               double var11 = var3.llIlllll11IIII1llIIII1llI() ? 45.0 : 70.0;
               DoubleArrayList var13 = new DoubleArrayList();
               this.II1Il11l111II11IIl(var6, var10, var11, var13);
               List var14 = this.II1Il11l111II11IIl(var6, var13);
               this.Bh = "узлов "
                  + this.AT.Bx.size()
                  + (this.AU.active ? ", игроки " + this.AU.Bw.size() : "")
                  + (this.AV.active ? ", вардены " + this.AV.Bw.size() : "")
                  + ", "
                  + (System.nanoTime() - var4) / 1000L / 1000.0
                  + " мс";
               return var14;
            }
         }
      } else {
         return Collections.emptyList();
      }
   }

   private void II1Il11l111II11IIl(long var1, int var3, double var4, DoubleArrayList var6) {
      this.AT.clear();
      this.AT.l1I1IlllIlI(var1, 0.0);
      long var7 = System.currentTimeMillis();

      while (!this.AT.By.isEmpty() && this.AT.Bx.size() < var3) {
         double var9 = this.AT.By.IIll1llIlllI11llIllII1ll1l();
         long var11 = this.AT.By.I1lI1ll111I();
         this.AT.By.pop();
         if (!(var9 > this.AT.Bu.get(var11)) && this.AT.Bw.add(var11)) {
            double var13 = this.II1Il11l111II11IIl(var11, var9);
            this.AT.Bx.add(var11);
            var6.add(var13);
            if (!(var13 < -0.5) || !(var9 > 3.0)) {
               boolean var15 = this.AT.Bv.containsKey(var11);
               long var16 = this.AT.Bv.get(var11);
               int var18 = this.II1Il11l111II11IIl(0, var11, this.AZ.l1ll11lIl());

               for (int var19 = 0; var19 < var18; var19++) {
                  long var20 = this.AW[var19];
                  if (this.AY.get(var20) <= var7) {
                     double var22 = var9 + this.AX[var19] + this.I1IIlll1lIlI11lll11l11lI1l(var20);
                     if (var15 && II1Il11l111II11IIl(var16, var11, var20)) {
                        var22 += 0.3;
                     }

                     if (var22 <= var4 && var22 < this.AT.Bu.get(var20)) {
                        this.AT.Bu.put(var20, var22);
                        this.AT.Bv.put(var20, var11);
                        this.AT.By.II1Il11l111II11IIl(var22, var20);
                     }
                  }
               }
            }
         }
      }
   }

   private double l1lll11l1l(IlIl11llIl1l11l111IIlllllI.IllI1l1l1 var1, List var2, long var3, int var5, int var6) {
      return 0.0;
   }

   private List<BlockPos> Ill111IlI11l(long var1, long var3) {
      ArrayList var5 = new ArrayList();
      long var6 = var3;

      while (var6 != var1 && this.AT.Bv.containsKey(var6)) {
         var5.add(BlockPos.fromLong(var6));
         var6 = this.AT.Bv.get(var6);
      }

      Collections.reverse(var5);
      return var5;
   }

   public String lllI1l1111IIIl1lII1IIlIIl() {
      if (__avt == 23070) {
         return this.Bh;
      } else {
         throw new IllegalStateException();
      }
   }

   private static boolean II1Il11l111II11IIl(long var0, long var2, long var4) {
      return Integer.signum(BlockPos.unpackLongX(var2) - BlockPos.unpackLongX(var0)) != Integer.signum(BlockPos.unpackLongX(var4) - BlockPos.unpackLongX(var2))
         || Integer.signum(BlockPos.unpackLongZ(var2) - BlockPos.unpackLongZ(var0)) != Integer.signum(BlockPos.unpackLongZ(var4) - BlockPos.unpackLongZ(var2));
   }

   public Il11lII1II1I lllIlIIllIl1lI1l1lI1lll1IIl() {
      if (__avt == 23070) {
         return this.AS;
      } else {
         throw new IllegalStateException();
      }
   }

   private void PacketEvent(BlockPos var1) {
      int[] var2 = this.Bf;
      this.Bg = 0;
      LongOpenHashSet[] var3 = new LongOpenHashSet[]{this.AS.l11Illl11l1IIIlIIll11(), this.AS.lIl11IIlIIlI1l1ll1IIIl1I1l111()};

      for (int var4 = 0; var4 < var3.length; var4++) {
         LongIterator var5 = var3[var4].iterator();

         while (var5.hasNext() && this.Bg < 192) {
            long var6 = var5.nextLong();
            int var8 = BlockPos.unpackLongX(var6);
            int var9 = BlockPos.unpackLongY(var6);
            int var10 = BlockPos.unpackLongZ(var6);
            if (Math.abs(var8 - var1.getX()) < 64 && Math.abs(var10 - var1.getZ()) < 64) {
               var2 = this.II1Il11l111II11IIl(var2, var8, var9, var10, var4);
            }
         }
      }

      for (IlIl11llIl1l11l111IIlllllI.l1lll11l1l var12 : this.Ba) {
         if (var12.I1lII1I1Illl11Il1Il11lI1ll11ll() && !var12.l1IIllII1IlI1l111IIlllIlI1lI() && this.Bg < 224) {
            var2 = this.II1Il11l111II11IIl(
               var2, (int)Math.floor(var12.Ill1l1lI11Ill().x), (int)Math.floor(var12.Ill1l1lI11Ill().y), (int)Math.floor(var12.Ill1l1lI11Ill().z), 2
            );
         }
      }

      this.Bf = var2;
   }

   private void I1llIIlll11lIllIll() {
      this.AU.clear();
      this.AV.clear();
      this.Bd.clear();
      this.Be.clear();
      this.Bb = 7.1;

      for (IlIl11llIl1l11l111IIlllllI.l1lll11l1l var2 : this.Ba) {
         if (var2.l1IIllII1IlI1l111IIlllIlI1lI()) {
            int var3 = (int)Math.floor(var2.Ill1l1lI11Ill().x);
            int var4 = (int)Math.floor(var2.Ill1l1lI11Ill().y);
            int var5 = (int)Math.floor(var2.Ill1l1lI11Ill().z);
            if (var2.I1lII1I1Illl11Il1Il11lI1ll11ll()) {
               this.Be.add(var2.Ill1l1lI11Ill());
               long var6 = this.l1lll11l1l(var3, var4, var5, 2);
               if (var6 == Long.MIN_VALUE) {
                  var6 = this.l1lll11l1l(var3, var4, var5, 1);
               }

               if (var6 != Long.MIN_VALUE) {
                  this.AV.l1I1IlllIlI(var6, -var2.I1llII1ll1lI11111II1lIIl11());
               }
            } else {
               this.Bd.add(var2.Ill1l1lI11Ill());
               this.Bb = Math.max(this.Bb, var2.I11IlllI11Ill11I1IlII11());
               long var8 = this.l1lll11l1l(var3, var4, var5, 1);
               if (var8 != Long.MIN_VALUE) {
                  this.AU.l1I1IlllIlI(var8, -var2.I1llII1ll1lI11111II1lIIl11());
               }
            }
         }
      }

      if (this.AU.active) {
         this.II1Il11l111II11IIl(this.AU, 1, 8000, 60.0, 6);
      }

      if (this.AV.active) {
         this.II1Il11l111II11IIl(this.AV, 2, 8000, 60.0, 24);
      }
   }

   public static final class II1Il11l111II11IIl {
      private final List<Vec3d> Bi;
      private final List<Vec3d> Bj;
      private final boolean Bk;
      private final int Bl;
      private final BlockPos Bm;
      private final double Bn;
      private final boolean Bo;
      private final Vec3d Bp;
      private final Vec3d Bq;
      private final double Br;
      private final boolean Bs;
      private static final int __avt = 23070;

      public double lI11ll111l() {
         return this.Bn;
      }

      public double I1lIII1l1() {
         return this.Br;
      }

      public Vec3d II1l11II1I1l() {
         return this.Bp;
      }

      public List<Vec3d> l1l11111lllIll1II() {
         return this.Bj;
      }

      public boolean IlllIlI1lIl() {
         return this.Bk;
      }

      public boolean I1II11llII1Illl1IlIII111IIl(long var1, long var3, long var5) {
         return false;
      }

      @Override
      public final String toString() {
         return "II1Il11l111II11IIl[" + "crowded=" + this.Bi + ", " + "recent=" + this.Bj + ", " + "keepMoving=" + this.Bk + ", " + "maxDrop=" + this.Bl + ", " + "previousGoal=" + this.Bm + ", " + "ourSpeed=" + this.Bn + ", " + "panic=" + this.Bo + ", " + "dodgeFrom=" + this.Bp + ", " + "origin=" + this.Bq + ", " + "quiet=" + this.Br + ", " + "chased=" + this.Bs + "]";
      }

      public boolean llIlllll11IIII1llIIII1llI() {
         return this.Bo;
      }

      public List<Vec3d> I1II11llII1Illl1IlIII111IIl() {
         return this.Bi;
      }

      public boolean l1Il1llI1l1II1ll11llI11I() {
         return this.Bs;
      }

      public BlockPos IlIl1I1I1l1lI11I1llI() {
         return this.Bm;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.Bi, this.Bj, this.Bk, this.Bl, this.Bm, this.Bn, this.Bo, this.Bp, this.Bq, this.Br, this.Bs);
      }

      public II1Il11l111II11IIl(
         List<Vec3d> var1,
         List<Vec3d> var2,
         boolean var3,
         int var4,
         BlockPos var5,
         double var6,
         boolean var8,
         Vec3d var9,
         Vec3d var10,
         double var11,
         boolean var13
      ) {
         this.Bi = var1;
         this.Bj = var2;
         this.Bk = var3;
         this.Bl = var4;
         this.Bm = var5;
         this.Bn = var6;
         this.Bo = var8;
         this.Bp = var9;
         this.Bq = var10;
         this.Br = var11;
         this.Bs = var13;
      }

      public Vec3d lI1IlII1llI111l111111II() {
         return this.Bq;
      }

      public int l1ll11lIl() {
         return this.Bl;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }

   public static final class IllI1l1l1 {
      private final Long2DoubleOpenHashMap Bu = new Long2DoubleOpenHashMap(16384);
      private final Long2LongOpenHashMap Bv = new Long2LongOpenHashMap(16384);
      private final LongOpenHashSet Bw = new LongOpenHashSet(16384);
      private final LongArrayList Bx = new LongArrayList();
      private final IlIl11llIl1l11l111IIlllllI.l1I1IlllIlI By = new IlIl11llIl1l11l111IIlllllI.l1I1IlllIlI();
      private double Bz;
      private boolean exhausted;
      private boolean active;
      private static final int __avt = 23070;

      private static int __aetherealVaultGate() {
         return 23070;
      }

      private IllI1l1l1() {
         this.Bu.defaultReturnValue(Double.POSITIVE_INFINITY);
      }

      private void clear() {
         if (__avt == 23070) {
            this.Bu.clear();
            this.Bv.clear();
            this.Bw.clear();
            this.Bx.clear();
            this.By.clear();
            this.Bz = 0.0;
            this.exhausted = false;
            this.active = false;
         } else {
            throw new IllegalStateException();
         }
      }

      private void l1I1IlllIlI(long var1, double var3) {
         if (__avt == 23070) {
            this.active = true;
            if (var3 < this.Bu.get(var1)) {
               this.Bu.put(var1, var3);
               this.By.II1Il11l111II11IIl(var3, var1);
            }
         } else {
            throw new IllegalStateException();
         }
      }
   }

   public static final class l1I1IlllIlI {
      private double[] Bt = new double[4096];
      private long[] values = new long[4096];
      private int size;
      private static final int __avt = 23070;

      private void II1Il11l111II11IIl(double var1, long var3) {
         if (this.size == this.Bt.length) {
            this.Bt = Arrays.copyOf(this.Bt, this.size * 2);
            this.values = Arrays.copyOf(this.values, this.size * 2);
         }

         int var5 = this.size++;

         while (var5 > 0) {
            int var6 = var5 - 1 >>> 1;
            if (this.Bt[var6] <= var1) {
               break;
            }

            this.Bt[var5] = this.Bt[var6];
            this.values[var5] = this.values[var6];
            var5 = var6;
         }

         this.Bt[var5] = var1;
         this.values[var5] = var3;
      }

      private double IIll1llIlllI11llIllII1ll1l() {
         return this.Bt[0];
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      private long I1lI1ll111I() {
         return this.values[0];
      }

      private boolean isEmpty() {
         if (__avt == 23070) {
            return this.size == 0;
         } else {
            throw new IllegalStateException();
         }
      }

      private void clear() {
         if (__avt == 23070) {
            this.size = 0;
         } else {
            throw new IllegalStateException();
         }
      }

      private void pop() {
         this.size--;
         if (this.size != 0) {
            double var1 = this.Bt[this.size];
            long var3 = this.values[this.size];
            int var5 = 0;

            while (true) {
               int var6 = 2 * var5 + 1;
               if (var6 >= this.size) {
                  break;
               }

               if (var6 + 1 < this.size && this.Bt[var6 + 1] < this.Bt[var6]) {
                  var6++;
               }

               if (this.Bt[var6] >= var1) {
                  break;
               }

               this.Bt[var5] = this.Bt[var6];
               this.values[var5] = this.values[var6];
               var5 = var6;
            }

            this.Bt[var5] = var1;
            this.values[var5] = var3;
         }
      }
   }

   public static final class l1lll11l1l {
      private final Vec3d BA;
      private final boolean BB;
      private final boolean BC;
      private final double BD;
      private final double BE;
      private static final int __avt = 23070;

      public double I1llII1ll1lI11111II1lIIl11() {
         return this.BD;
      }

      public double I11IlllI11Ill11I1IlII11() {
         return this.BE;
      }

      public boolean I1lII1I1Illl11Il1Il11lI1ll11ll() {
         return this.BB;
      }

      public boolean l1IIllII1IlI1l111IIlllIlI1lI() {
         return this.BC;
      }

      @Override
      public final String toString() {
         return "l1lll11l1l[" + "pos=" + this.BA + ", " + "warden=" + this.BB + ", " + "chasing=" + this.BC + ", " + "spread=" + this.BD + ", " + "speed=" + this.BE + "]";
      }

      public l1lll11l1l(Vec3d var1, boolean var2, boolean var3) {
         this(var1, var2, var3, 0.0, 0.0);
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.BA, this.BB, this.BC, this.BD, this.BE);
      }

      public l1lll11l1l(Vec3d var1, boolean var2, boolean var3, double var4, double var6) {
         this.BA = var1;
         this.BB = var2;
         this.BC = var3;
         this.BD = var4;
         this.BE = var6;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public Vec3d Ill1l1lI11Ill() {
         return this.BA;
      }
   }
}
