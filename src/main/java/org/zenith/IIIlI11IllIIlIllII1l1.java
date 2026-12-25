package org.zenith;

import java.lang.runtime.ObjectMethods;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.block.ShapeContext;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;
import org.zenith.client.modules.impl.combat.CrystalAura;

public final class IIIlI11IllIIlIllII1l1 implements IIIlIl1l1IlIl {
   public static final double yz = 0.99F;
   public static final double yA = 0.6F;
   public static final double yB = 0.99F;
   public static final double yC = 0.05;
   public static final int yD = 120;
   private static final int yE = 200;
   private static final double[] yF = new double[]{0.5, 0.8, 0.2};
   private static final double[] yG = new double[]{0.0, 0.7, -0.7};
   private static final double yH = 10.0;
   private static final int __avt = __aetherealVaultGate();

   private static Vec3d II1Il11l111II11IIl(Box var0, double var1, double var3, Vec3d var5) {
      Vec3d var6 = var0.getCenter();
      double var7 = var6.x - var5.x;
      double var9 = var6.z - var5.z;
      double var11 = Math.sqrt(var7 * var7 + var9 * var9);
      double var13 = var3 * var0.getLengthX() * 0.5;
      double var15 = var11 > 1.0E-6 ? -var9 / var11 * var13 : 0.0;
      double var17 = var11 > 1.0E-6 ? var7 / var11 * var13 : 0.0;
      return new Vec3d(var6.x + var15, var0.minY + var0.getLengthY() * var1, var6.z + var17);
   }

   private static double I111IIll11l(LivingEntity var0) {
      Rotation var1 = new Rotation(GC.player.getYaw(), GC.player.getPitch());
      return var1.IIIl1lIl1I1111llIlI1IIlIlI(Rotation.ItemFilter(var0.getBoundingBox().getCenter(), GC.player.getEyePos()));
   }

   public static boolean II1Il11l111II11IIl(IIIlI11IllIIlIllII1l1.IllI1l1l1 var0, IIIlI11IllIIlIllII1l1.I1lIIII1III1lIlIl1l var1, int var2) {
      int var3 = II1Il11l111II11IIl(var0, var1.II1ll11lIl1l1I1ll1lllI1l(var2));
      return var3 < 120
         && II1Il11l111II11IIl(var0, II1Il11l111II11IIl(var1.II1ll11lIl1l1I1ll1lllI1l(var2 + var3), 0.0, 0.0, var0.lI1IlII1llI111l111111II())) != null;
   }

   private static double l11IllI1I11(Vec3d var0, Vec3d var1) {
      double var2 = var1.x - var0.x;
      double var4 = var1.z - var0.z;
      return Math.sqrt(var2 * var2 + var4 * var4);
   }

   public static int II1Il11l111II11IIl(
      IIIlI11IllIIlIllII1l1.IllI1l1l1 var0, Rotation var1, IIIlI11IllIIlIllII1l1.I1lIIII1III1lIlIl1l var2, int var3
   ) {
      float var4 = var1.I1lIlI1lI11I1lIIII() * (float) (Math.PI / 180.0);
      float var5 = var1.lIl11l1I1lllI1I1l() * (float) (Math.PI / 180.0);
      Vec3d var6 = new Vec3d(-MathHelper.sin(var4) * MathHelper.cos(var5), -MathHelper.sin(var5), MathHelper.cos(var4) * MathHelper.cos(var5))
         .normalize()
         .multiply(var0.I11IlllI11Ill11I1IlII11())
         .add(var0.l1IlII1ll1l11lII111l11Illll());
      Vec3d var7 = var0.lI1IlII1llI111l111111II();
      Vec3d var8 = var7;
      boolean var9 = false;

      for (int var10 = 1; var10 <= 120; var10++) {
         Vec3d var11 = var8.add(var6);
         BlockHitResult var12 = GC.world.raycast(new RaycastContext(var8, var11, ShapeType.COLLIDER, FluidHandling.NONE, ShapeContext.absent()));
         boolean var13 = var12.getType() != Type.MISS;
         Vec3d var14 = var13 ? var12.getPos() : var11;
         Box var15 = var2.II1ll11lIl1l1I1ll1lllI1l(var3 + var10);
         double var16 = Math.max(0.0F, Math.min(0.3F, (var10 - 2) / 20.0F));
         if (var15.raycast(var8, var14).isPresent() || var16 > 0.0 && var15.expand(var16).raycast(var8, var14).isPresent()) {
            return var10;
         }

         if (var13) {
            return -1;
         }

         var6 = var6.multiply(var9 ? var0.l1l1lll1lIl11ll() : 0.99F).subtract(0.0, 0.05, 0.0);
         var9 = GC.world.getFluidState(BlockPos.ofFloored(var11)).isIn(FluidTags.WATER);
         var8 = var11;
         if (var8.y < var15.minY - 4.0 && var6.y < 0.0) {
            return -1;
         }

         double var18 = l11IllI1I11(var7, var15.getCenter()) + var15.getLengthX() + 2.0;
         if (l11IllI1I11(var7, var8) > var18) {
            return -1;
         }
      }

      return -1;
   }

   private IIIlI11IllIIlIllII1l1() {
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public static int I1111llIIIl1I11lII() {
      if (GC.getNetworkHandler() == null) {
         return 0;
      }

      PlayerListEntry var0 = GC.getNetworkHandler().getPlayerListEntry(GC.player.getUuid());
      return var0 == null ? 0 : MathHelper.clamp(Math.round(var0.getLatency() / 50.0F), 0, 20);
   }

   private static IIIlI11IllIIlIllII1l1.II1Il11l111II11IIl II1Il11l111II11IIl(IIIlI11IllIIlIllII1l1.IllI1l1l1 var0, Vec3d var1) {
      Vec3d var2 = var0.lI1IlII1llI111l111111II();
      double var3 = var1.x - var2.x;
      double var5 = var1.y - var2.y;
      double var7 = var1.z - var2.z;
      double var9 = Math.sqrt(var3 * var3 + var7 * var7);
      if (var9 < 1.0E-4) {
         return null;
      }

      IIIlI11IllIIlIllII1l1.l1I1IlllIlI var11 = new IIIlI11IllIIlIllII1l1.l1I1IlllIlI(var0, var3 / var9, var7 / var9, var9);
      double var12 = var9 * 0.00999999F / (1.0 - Math.pow(0.99F, 120.0));
      double var14 = Math.max(var12 - var11.yP, 0.0);
      double var16 = Math.sqrt(var14 * var14 + var11.yS * var11.yS) / var11.yL;
      if (var16 >= 1.0) {
         return null;
      }

      double var18 = Math.toDegrees(Math.acos(var16)) - 1.0E-6;
      double var20 = (Math.sqrt(5.0) - 1.0) / 2.0;
      double var22 = -var18;
      double var24 = var18;
      double var26 = var24 - var20 * (var24 - var22);
      double var28 = var22 + var20 * (var24 - var22);
      double var30 = IlI11II1l1Ill1lllIl1(var11.Il11lIIlI111Il(var26));
      double var32 = IlI11II1l1Ill1lllIl1(var11.Il11lIIlI111Il(var28));

      for (int var34 = 0; var34 < 48; var34++) {
         if (var30 < var32) {
            var22 = var26;
            var26 = var28;
            var30 = var32;
            var28 = var22 + var20 * (var24 - var22);
            var32 = IlI11II1l1Ill1lllIl1(var11.Il11lIIlI111Il(var28));
         } else {
            var24 = var28;
            var28 = var26;
            var32 = var30;
            var26 = var24 - var20 * (var24 - var22);
            var30 = IlI11II1l1Ill1lllIl1(var11.Il11lIIlI111Il(var26));
         }
      }

      double var43 = (var22 + var24) * 0.5;
      if (!(var11.Il11lIIlI111Il(var43) >= var5)) {
         return null;
      }

      if (!(IlI11II1l1Ill1lllIl1(var11.Il11lIIlI111Il(var18)) < var5)) {
         return null;
      }

      double var36 = var43;
      double var38 = var18;

      for (int var40 = 0; var40 < 50; var40++) {
         double var41 = (var36 + var38) * 0.5;
         if (IlI11II1l1Ill1lllIl1(var11.Il11lIIlI111Il(var41)) >= var5) {
            var36 = var41;
         } else {
            var38 = var41;
         }
      }

      return var11.llI1lIII((var36 + var38) * 0.5);
   }

   private static IIIlI11IllIIlIllII1l1.l1IIl11lI II1Il11l111II11IIl(
      IIIlI11IllIIlIllII1l1.IllI1l1l1 var0, IIIlI11IllIIlIllII1l1.I1lIIII1III1lIlIl1l var1, int var2, double var3, double var5
   ) {
      int var7 = II1Il11l111II11IIl(var0, var1.II1ll11lIl1l1I1ll1lllI1l(var2));
      IIIlI11IllIIlIllII1l1.II1Il11l111II11IIl var8 = null;

      for (int var9 = 0; var9 < 4; var9++) {
         var8 = II1Il11l111II11IIl(var0, II1Il11l111II11IIl(var1.II1ll11lIl1l1I1ll1lllI1l(var2 + var7), var3, var5, var0.lI1IlII1llI111l111111II()));
         if (var8 == null || Double.isNaN(var8.IlIlIIlIlIl1ll1lllllIll1I())) {
            return null;
         }

         int var10 = MathHelper.clamp(MathHelper.ceil(var8.IlIlIIlIlIl1ll1lllllIll1I()), 1, 120);
         if (var10 == var7) {
            break;
         }

         var7 = var10;
      }

      Rotation var11 = new Rotation((float)var8.II1I1lllIIl1(), (float)var8.lll1Il1Il_R1());
      int var12 = II1Il11l111II11IIl(var0, var11, var1, var2);
      return var12 > 0 ? new IIIlI11IllIIlIllII1l1.l1IIl11lI(var11, var12) : null;
   }

   public static LivingEntity II1Il11l111II11IIl(LivingEntity var0, List<String> var1, double var2, double var4) {
      if (__avt == 23070) {
         LivingEntity var6 = null;
         double var7 = Double.MAX_VALUE;

         for (Entity var10 : GC.world.getEntities()) {
            if (var10 instanceof LivingEntity var11 && l1I1IlllIlI(var11, var1, var2, var4)) {
               double var12 = I111IIll11l(var11);
               if (var12 < var7) {
                  var7 = var12;
                  var6 = var11;
               }
            }
         }

         return var0 != null && var0 != var6 && l1I1IlllIlI(var0, var1, var2, var4) && I111IIll11l(var0) <= var7 + 10.0 ? var0 : var6;
      } else {
         throw new IllegalStateException();
      }
   }

   public static IIIlI11IllIIlIllII1l1.l1IIl11lI l1I1IlllIlI(IIIlI11IllIIlIllII1l1.IllI1l1l1 var0, IIIlI11IllIIlIllII1l1.I1lIIII1III1lIlIl1l var1, int var2) {
      if (!II1Il11l111II11IIl(var0, var1, var2)) {
         return null;
      }

      for (double var6 : yF) {
         for (double var11 : yG) {
            IIIlI11IllIIlIllII1l1.l1IIl11lI var13 = II1Il11l111II11IIl(var0, var1, var2, var6, var11);
            if (var13 != null) {
               return var13;
            }
         }
      }

      return null;
   }

   private static int II1Il11l111II11IIl(IIIlI11IllIIlIllII1l1.IllI1l1l1 var0, Box var1) {
      Vec3d var2 = var1.getCenter();
      double var3 = var2.x - var0.lI1IlII1llI111l111111II().x;
      double var5 = var2.z - var0.lI1IlII1llI111l111111II().z;
      double var7 = Math.sqrt(var3 * var3 + var5 * var5) * 0.00999999F / Math.max(var0.I11IlllI11Ill11I1IlII11(), 0.001);
      return var7 >= 1.0 ? 120 : MathHelper.clamp(MathHelper.ceil(Math.log(1.0 - var7) / Math.log(0.99F)), 1, 120);
   }

   private static double IIIl1llll1lIIlI1lIlII1l1lI1III(double var0) {
      return (1.0 - Math.pow(0.99F, var0)) / 0.00999999F;
   }

   private static boolean l1I1IlllIlI(LivingEntity var0, List<String> var1, double var2, double var4) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      } else {
         return !var0.isRemoved() && !var0.isSpectator() && I1l1I1IIIIl111I1Ill1ll1lI111I.II1Il11l111II11IIl(var1, var0)
            ? GC.player.squaredDistanceTo(var0) <= var2 * var2 && I111IIll11l(var0) <= var4
            : false;
      }
   }

   private static double IlI11II1l1Ill1lllIl1(double var0) {
      return Double.isNaN(var0) ? Double.NEGATIVE_INFINITY : var0;
   }

   public static final class I1lIIII1III1lIlIl1l {
      private final List<Box> zg = new ArrayList<>();
      private final SimulatedPlayerInput zh;
      private final Vec3d zi;
      private static final int __avt = 23070;

      public Box II1ll11lIl1l1I1ll1lllI1l(int var1) {
         if (__avt == 23070) {
            int var2 = MathHelper.clamp(var1, 0, 200);

            while (this.zg.size() <= var2) {
               if (this.zh != null) {
                  this.zh.tick();
                  this.zg.add(this.zh.zv);
               } else {
                  this.zg.add(this.zg.getLast().offset(this.zi));
               }
            }

            return this.zg.get(var2);
         } else {
            throw new IllegalStateException();
         }
      }

      public I1lIIII1III1lIlIl1l(LivingEntity var1) {
         Vec3d var2 = var1.getTrackedPosition().getPos();
         if (var1 instanceof PlayerEntity var3) {
            this.zh = SimulatedPlayerInput.II1Il11l111II11IIl(var3, SimulatedPlayerInput.II1Il11l111II11IIl.NetRegionManager(var3));
            this.zi = Vec3d.ZERO;
            this.zg.add(this.zh.zv);
         } else {
            this.zh = null;
            Vec3d var4 = var1.getEntityPos().subtract(var1.lastX, var1.lastY, var1.lastZ);
            this.zi = var1.isOnGround() ? new Vec3d(var4.x, 0.0, var4.z) : var4;
            this.zg.add(var1.getBoundingBox().offset(var2.subtract(var1.getEntityPos())));
         }
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }

   public static final class II1Il11l111II11IIl {
      private final double yI;
      private final double yJ;
      private final double yK;
      private static final int __avt = 23070;

      public double II1I1lllIIl1() {
         return this.yJ;
      }

      private II1Il11l111II11IIl(double var1, double var3, double var5) {
         this.yI = var1;
         this.yJ = var3;
         this.yK = var5;
      }

      private String lll1Il1Il() {
         return null;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.yI, this.yJ, this.yK);
      }

      public double IlIlIIlIlIl1ll1lllllIll1I() {
         return this.yK;
      }

      @Override
      public final String toString() {
         return "II1Il11l111II11IIl[" + "pitch=" + this.yI + ", " + "yaw=" + this.yJ + ", " + "ticks=" + this.yK + "]";
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public double lll1Il1Il_R1() {
         return this.yI;
      }
   }

   public static final class IllI1l1l1 {
      private final Vec3d yU;
      private final double yV;
      private final Vec3d yW;
      private final double yX;
      private static final int __avt = 23070;

      public double l1l1lll1lIl11ll() {
         return this.yX;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.yU, this.yV, this.yW, this.yX);
      }

      public Vec3d lI1IlII1llI111l111111II() {
         return this.yU;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      @Override
      public final String toString() {
         return "IllI1l1l1[" + "origin=" + this.yU + ", " + "speed=" + this.yV + ", " + "inherited=" + this.yW + ", " + "waterDrag=" + this.yX + "]";
      }

      public IllI1l1l1(Vec3d var1, double var2, Vec3d var4, double var5) {
         this.yU = var1;
         this.yV = var2;
         this.yW = var4;
         this.yX = var5;
      }

      public double I11IlllI11Ill11I1IlII11() {
         return this.yV;
      }

      public Vec3d l1IlII1ll1l11lII111l11Illll() {
         return this.yW;
      }
   }

   public static final class l1I1IlllIlI {
      private final double yL;
      private final double yM;
      private final double yN;
      private final double yO;
      private final double yP;
      private final double yQ;
      private final double yR;
      private final double yS;
      private final double yT;
      private static final int __avt = 23070;

      private IIIlI11IllIIlIllII1l1.II1Il11l111II11IIl llI1lIII(double var1) {
         double var3 = Math.toRadians(var1);
         double var5 = this.yL * Math.cos(var3);
         double var7 = Math.sqrt(Math.max(var5 * var5 - this.yS * this.yS, 0.0));
         double var9 = (var7 * this.yM - this.yQ) / var5;
         double var11 = (var7 * this.yN - this.yR) / var5;
         double var13 = Math.toDegrees(Math.atan2(-var9, var11));
         return new IIIlI11IllIIlIllII1l1.II1Il11l111II11IIl(var1, var13, this.ll1lII1l1I1IlIl1II1(var7 + this.yP));
      }

      private double lI1lIIlIIll1(double var1) {
         if (__avt == 23070) {
            double var3 = var1 * var1 - this.yS * this.yS;
            return var3 <= 0.0 ? Double.NaN : Math.sqrt(var3) + this.yP;
         } else {
            throw new IllegalStateException();
         }
      }

      private l1I1IlllIlI(IIIlI11IllIIlIllII1l1.IllI1l1l1 var1, double var2, double var4, double var6) {
         this.yL = var1.I11IlllI11Ill11I1IlII11();
         this.yM = var2;
         this.yN = var4;
         this.yO = var6;
         Vec3d var8 = var1.l1IlII1ll1l11lII111l11Illll();
         this.yP = var8.x * var2 + var8.z * var4;
         this.yQ = var8.x - this.yP * var2;
         this.yR = var8.z - this.yP * var4;
         this.yS = Math.sqrt(this.yQ * this.yQ + this.yR * this.yR);
         this.yT = var8.y;
      }

      private double Il11lIIlI111Il(double var1) {
         if (__avt == 23070) {
            double var3 = Math.toRadians(var1);
            double var5 = this.lI1lIIlIIll1(this.yL * Math.cos(var3));
            if (!(var5 > 1.0E-9)) {
               return Double.NaN;
            }

            double var7 = this.ll1lII1l1I1IlIl1II1(var5);
            if (Double.isNaN(var7)) {
               return Double.NaN;
            }

            int var9 = (int)var7;
            double var10 = -this.yL * Math.sin(var3) + this.yT;
            double var12 = IIIlI11IllIIlIllII1l1.IIIl1llll1lIIlI1lIlII1l1lI1III(var9);
            double var14 = IIIlI11IllIIlIllII1l1.IIIl1llll1lIIlI1lIlII1l1lI1III(var9 + 1);
            double var16 = (this.yO / var5 - var12) / (var14 - var12);
            double var18 = var10 * var12 - 0.05 * (var9 - var12) / 0.00999999F;
            double var20 = var10 * var14 - 0.05 * (var9 + 1 - var14) / 0.00999999F;
            return var18 + (var20 - var18) * var16;
         } else {
            throw new IllegalStateException();
         }
      }

      private double ll1lII1l1I1IlIl1II1(double var1) {
         double var3 = this.yO * 0.00999999F / var1;
         if (var3 >= 1.0) {
            return Double.NaN;
         }

         double var5 = Math.log(1.0 - var3) / Math.log(0.99F);
         return var5 > 120.0 ? Double.NaN : var5;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }

   public static final class l1IIl11lI {
      private final Rotation ze;
      private final int zf;
      private static final int __avt = 23070;

      public int I1ll11lI11I1II1I1I1l111lIIlll() {
         return this.zf;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.ze, this.zf);
      }

      public final void rotation(CrystalAura.l1IIl11lI var1, CrystalAura.l11II1IIl1IIlIll1IIl var2, float var3) {
      }

      @Override
      public final String toString() {
         return "l1IIl11lI[" + "rotation=" + this.ze + ", " + "ticks=" + this.zf + "]";
      }

      public l1IIl11lI(Rotation var1, int var2) {
         this.ze = var1;
         this.zf = var2;
      }

      public Rotation rotation() {
         return this.ze;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }

   public static final class l1lll11l1l {
      private final Vec3d yY;
      private final Vec3d yZ;
      private final boolean za;
      private final float zb;
      private static final int __avt = 23070;

      public boolean IIl1lIllIll1IlIlI1IlI1l() {
         return this.za;
      }

      public Vec3d lIIII1111I1IlI1II1lllI() {
         return this.yZ;
      }

      public Vec3d Ill1l1lI11Ill() {
         return this.yY;
      }

      private l1lll11l1l(Vec3d var1, Vec3d var2, boolean var3, float var4) {
         this.yY = var1;
         this.yZ = var2;
         this.za = var3;
         this.zb = var4;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.yY, this.yZ, this.za, this.zb);
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      @Override
      public final String toString() {
         return "l1lll11l1l[" + "pos=" + this.yY + ", " + "movement=" + this.yZ + ", " + "onGround=" + this.za + ", " + "eyeHeight=" + this.zb + "]";
      }

      public float lII1IlIIl1lIl11l1I11lIlI1111l() {
         return this.zb;
      }
   }

   public static final class lIIl11l111lIIl1ll {
      private final List<IIIlI11IllIIlIllII1l1.l1lll11l1l> zc = new ArrayList<>();
      private SimulatedPlayerInput zd;
      private static final int __avt = 23070;

      public Vec3d BcTestNerv2RotationConfig(int var1) {
         if (__avt == 23070) {
            IIIlI11IllIIlIllII1l1.l1lll11l1l var2 = this.BcHandRotationConfig(var1);
            return var2.Ill1l1lI11Ill().add(0.0, var2.lII1IlIIl1lIl11l1I11lIlI1111l() - 0.1F, 0.0);
         } else {
            throw new IllegalStateException();
         }
      }

      public IIIlI11IllIIlIllII1l1.IllI1l1l1 II1Il11l111II11IIl(int var1, double var2, double var4, boolean var6) {
         IIIlI11IllIIlIllII1l1.l1lll11l1l var7 = this.BcHandRotationConfig(var1);
         Vec3d var8 = var6 && !Globals.GC.player.hasVehicle()
            ? new Vec3d(
               var7.lIIII1111I1IlI1II1lllI().x, var7.IIl1lIllIll1IlIlI1IlI1l() ? 0.0 : var7.lIIII1111I1IlI1II1lllI().y, var7.lIIII1111I1IlI1II1lllI().z
            )
            : Vec3d.ZERO;
         return new IIIlI11IllIIlIllII1l1.IllI1l1l1(this.BcTestNerv2RotationConfig(var1), var2, var8, var4);
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public lIIl11l111lIIl1ll() {
         Vec3d var1 = Globals.GC.player.getEntityPos();
         Vec3d var2 = var1.subtract(
            Globals.GC.player.lastX, Globals.GC.player.lastY, Globals.GC.player.lastZ
         );
         this.zc
            .add(
               new IIIlI11IllIIlIllII1l1.l1lll11l1l(
                  var1, var2, Globals.GC.player.isOnGround(), Globals.GC.player.getStandingEyeHeight()
               )
            );
      }

      private IIIlI11IllIIlIllII1l1.l1lll11l1l BcHandRotationConfig(int var1) {
         if (__avt == 23070) {
            int var2 = MathHelper.clamp(var1, 0, 200);

            while (this.zc.size() <= var2) {
               IIIlI11IllIIlIllII1l1.l1lll11l1l var3 = this.zc.getLast();
               if (Globals.GC.player.hasVehicle()) {
                  this.zc
                     .add(
                        new IIIlI11IllIIlIllII1l1.l1lll11l1l(
                           var3.Ill1l1lI11Ill().add(var3.lIIII1111I1IlI1II1lllI()), var3.lIIII1111I1IlI1II1lllI(), false, var3.lII1IlIIl1lIl11l1I11lIlI1111l()
                        )
                     );
               } else {
                  if (this.zd == null) {
                     this.zd = SimulatedPlayerInput.II1Il11l111II11IIl(
                        SimulatedPlayerInput.II1Il11l111II11IIl.lIIl11l111lIIl1ll(Globals.GC.player.input.playerInput)
                     );
                  }

                  this.zd.tick();
                  this.zc
                     .add(
                        new IIIlI11IllIIlIllII1l1.l1lll11l1l(
                           this.zd.lIl11lIIIlI1lI1llll,
                           this.zd.lIl11lIIIlI1lI1llll.subtract(var3.Ill1l1lI11Ill()),
                           this.zd.IIIlIIllI1I1lI111I11lIl1lIIl,
                           Globals.GC.player.getEyeHeight(this.zd.IlIIl1llll1II1l1IIIIlIlIlIIll)
                        )
                     );
               }
            }

            return this.zc.get(var2);
         } else {
            throw new IllegalStateException();
         }
      }
   }
}
