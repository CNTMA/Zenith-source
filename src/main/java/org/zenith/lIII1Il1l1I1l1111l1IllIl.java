package org.zenith;

import java.lang.ref.WeakReference;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.Vec3d;

public final class lIII1Il1l1I1l1111l1IllIl {
   public final int Lp;
   public final long Lq = System.currentTimeMillis();
   public final int Lr;
   public final int Ls;
   public final long Lt;
   public final float Lu;
   public final double Lv;
   public final double Lw;
   public final double Lx;
   public final double Ly;
   public final double Lz;
   public final double LA;
   public final double LD;
   public final double LG;
   public final double LH;
   public final double LI;
   public final double LJ;
   public final double LK;
   public final double LL;
   public final double LM;
   public final double LN;
   private WeakReference<LivingEntity> LO;
   private lll1llIl1lIIl11111l111lI1l1l LQ;
   private static final int __avt = 23070;

   public lIII1Il1l1I1l1111l1IllIl(int var1, Vec3d var2, Vec3d var3, double var4, double var6, double var8, int var10, int var11, long var12) {
      this.Lp = var1;
      this.Lr = Math.max(60, var10);
      this.Ls = var11;
      this.Lt = var12;
      this.Lu = (float)(var12 % 628L) / 100.0F;
      this.LL = var4;
      this.LM = var6;
      this.LN = var8;
      this.Lv = var2.x;
      this.Lw = var2.y;
      this.Lx = var2.z;
      Vec3d var14 = var3.lengthSquared() > 1.0E-6 ? var3.normalize() : new Vec3d(0.0, 0.0, 1.0);
      Vec3d var15 = var14.crossProduct(new Vec3d(0.0, 1.0, 0.0));
      if (var15.lengthSquared() < 1.0E-6) {
         var15 = new Vec3d(1.0, 0.0, 0.0);
      }

      var15 = var15.normalize();
      Vec3d var16 = var15.crossProduct(var14).normalize();
      this.Ly = var14.x;
      this.Lz = var14.y;
      this.LA = var14.z;
      this.LD = var15.x;
      this.LG = var15.y;
      this.LH = var15.z;
      this.LI = var16.x;
      this.LJ = var16.y;
      this.LK = var16.z;
   }

   public LivingEntity lII1I1I1lI11llllII1l1IIlI11l() {
      if (__avt == 23070) {
         return this.LO == null ? null : this.LO.get();
      } else {
         throw new IllegalStateException();
      }
   }

   public float It1iIs(long var1) {
      return 0.0F;
   }

   public boolean l11I11IIlIlI(long var1) {
      return var1 - this.Lq >= this.Lr;
   }

   public float lII1l1l11IllII1lIllIIlIlIIl111(long var1) {
      return (float)(var1 - this.Lq) / this.Lr;
   }

   public lIII1Il1l1I1l1111l1IllIl lI11II1lI11llI1I1lIIl(LivingEntity var1) {
      if (__avt == 23070) {
         this.LO = var1 == null ? null : new WeakReference<>(var1);
         return this;
      } else {
         throw new IllegalStateException();
      }
   }

   public lIII1Il1l1I1l1111l1IllIl(int var1, Vec3d var2, Vec3d var3, double var4, int var6, int var7, long var8) {
      this(var1, var2, var3, var4, 0.0, var2.y, var6, var7, var8);
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public lll1llIl1lIIl11111l111lI1l1l lIIl11l111lIIl1ll(int var1, int var2, float var3) {
      if (this.LQ == null || !this.LQ.l1IIl11lI(var1, var2, var3)) {
         this.LQ = lll1llIl1lIIl11111l111lI1l1l.II1Il11l111II11IIl(var1, this, var2, var3);
      }

      return this.LQ;
   }
}
