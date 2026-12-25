package org.zenith;

import java.lang.ref.WeakReference;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

public class llI1llllIllIlll1l1lI11lIIIl extends l11I11lIII1I1 {
   private static final MinecraftClient Jk = MinecraftClient.getInstance();
   private double Jl;
   private double Jm;
   private double Jn;
   private WeakReference<Entity> Jo;
   private float Jp;
   private float Jq;
   private boolean Jr;
   private static final float Js = 0.3F;
   private static final float Jt = 0.2F;
   private static final int __avt = __aetherealVaultGate();

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private void IIl1Il1I1111lllIlI1llI1l1lIl() {
      float var1 = 1.0F - (float)this.l11lll1lllI1l1I / this.IW;
      Entity var2 = this.Jo != null ? this.Jo.get() : null;
      if (var2 != null && !var2.isRemoved()) {
         if (!(var1 > 0.5F) && !this.Jr) {
            this.Jl = this.Jl + this.Jp / 10.0;
            this.Jm = this.Jm + this.Jq / 100.0;
            double var3 = var2.getX();
            double var5 = var2.getZ();
            double var7 = var2.getY();
            double var9 = var3 + Math.cos(this.Jl) * this.Jm;
            double var11 = var5 + Math.sin(this.Jl) * this.Jm;
            double var13 = var7 + this.Jn + this.IX * 0.1;
            if (var1 < 0.3F) {
               this.lIl11lIIIlI1lI1llll = new Vec3d(var9, var13, var11);
            } else {
               float var15 = (var1 - 0.3F) / 0.2F;
               var15 = var15 * var15 * (3.0F - 2.0F * var15);
               if (this.lIlI1Il11.equals(Vec3d.ZERO)) {
                  this.IIII11l1l1II1lllIlI1l1I1lIl();
               }

               Vec3d var16 = this.lIl11lIIIlI1lI1llll.add(this.lIlI1Il11);
               this.lIlI1Il11 = new Vec3d(this.lIlI1Il11.x * 0.98, this.lIlI1Il11.y * 0.98 - 3.0E-4, this.lIlI1Il11.z * 0.98);
               this.lIl11lIIIlI1lI1llll = new Vec3d(
                  MathHelper.lerp(var15, var9, var16.x), MathHelper.lerp(var15, var13, var16.y), MathHelper.lerp(var15, var11, var16.z)
               );
            }
         } else {
            if (!this.Jr) {
               this.Jr = true;
               this.IIII11l1l1II1lllIlI1l1I1lIl();
            }

            this.I1lI1l11l1Il1IIl1111IlIllll111();
         }
      } else {
         if (!this.Jr) {
            this.Jr = true;
            this.IIII11l1l1II1lllIlI1l1I1lIl();
         }

         this.I1lI1l11l1Il1IIl1111IlIllll111();
      }
   }

   public void l1lll11l1l(Vec3d var1, int var2) {
      if (__avt == 23070) {
         this.IV = this.l11lll1lllI1l1I;
         this.I1IIIlll11l1llIl1ll(var1);
         if (this.l11lll1lllI1l1I > 0) {
            this.IlIl11IIlIl = this.lIl11lIIIlI1lI1llll;
            float var3 = 1.0F - (float)this.l11lll1lllI1l1I / this.IW;
            switch (var2) {
               case 1:
                  this.PlayerTickEvent(var3);
                  break;
               case 2:
                  this.IIl1Il1I1111lllIlI1llI1l1lIl();
                  break;
               default:
                  this.I1lI1l11l1Il1IIl1111IlIllll111();
            }

            this.I11lllIlI();
         }
      } else {
         throw new IllegalStateException();
      }
   }

   @Override
   public float getAlpha() {
      return this.IlllIl1IIII(1.0F);
   }

   public void II1Il11l111II11IIl(Entity var1, float var2, float var3) {
      if (__avt == 23070) {
         this.Jo = new WeakReference<>(var1);
         this.Jp = var2;
         this.Jq = var3;
         Vec3d var4 = var1.getEntityPos();
         this.Jl = Math.atan2(this.lIl11lIIIlI1lI1llll.z - var4.z, this.lIl11lIIIlI1lI1llll.x - var4.x);
         this.Jm = Math.sqrt(Math.pow(this.lIl11lIIIlI1lI1llll.x - var4.x, 2.0) + Math.pow(this.lIl11lIIIlI1lI1llll.z - var4.z, 2.0));
         this.Jn = this.lIl11lIIIlI1lI1llll.y - var4.y;
      } else {
         throw new IllegalStateException();
      }
   }

   private void PlayerTickEvent(float var1) {
      float var2 = (float)Math.sin(var1 * Math.PI);
      var2 = 0.3F + var2 * 1.2F;
      this.lIl11lIIIlI1lI1llll = this.lIl11lIIIlI1lI1llll.add(this.lIlI1Il11.multiply(var2));
      this.lIlI1Il11 = this.lIlI1Il11.multiply(0.96);
   }

   private void IIII11l1l1II1lllIlI1l1I1lIl() {
      double var1 = -Math.sin(this.Jl) * this.Jp * 0.02;
      double var3 = Math.cos(this.Jl) * this.Jp * 0.02;
      double var5 = Math.cos(this.Jl) * this.Jq * 0.005;
      double var7 = Math.sin(this.Jl) * this.Jq * 0.005;
      this.lIlI1Il11 = new Vec3d(var1 + var5 + (Math.random() - 0.5) * 0.02, 0.015 + Math.random() * 0.025, var3 + var7 + (Math.random() - 0.5) * 0.02);
   }

   @Override
   public float IlllIl1IIII(float var1) {
      float var2 = this.I1llIIIll1Il1l1lIlII1lIIl(var1);
      if (var2 < 0.1F) {
         return var2 / 0.1F;
      }

      float var3 = 0.5F;
      if (!this.Jr && !(var2 > var3)) {
         return 1.0F;
      }

      float var4 = (var2 - var3) / (1.0F - var3);
      return 1.0F - var4 * var4;
   }

   private void I1lI1l11l1Il1IIl1111IlIllll111() {
      this.lIl11lIIIlI1lI1llll = this.lIl11lIIIlI1lI1llll.add(this.lIlI1Il11);
      this.lIlI1Il11 = new Vec3d(this.lIlI1Il11.x * 0.98, this.lIlI1Il11.y * 0.98 - 3.0E-4, this.lIlI1Il11.z * 0.98);
      if (Jk.world != null) {
         BlockPos var1 = BlockPos.ofFloored(this.lIl11lIIIlI1lI1llll.x, this.lIl11lIIIlI1lI1llll.y - 0.1, this.lIl11lIIIlI1lI1llll.z);
         if (!Jk.world.getBlockState(var1).isAir()) {
            this.lIlI1Il11 = new Vec3d(this.lIlI1Il11.x / 1.1, -this.lIlI1Il11.y / 1.1, this.lIlI1Il11.z / 1.1);
         }
      }

      if (this.lIl11lIIIlI1lI1llll.y <= Jk.world.getBottomY()) {
         this.l11lll1lllI1l1I = 0;
      }
   }

   public llI1llllIllIlll1l1lI11lIIIl(Vec3d var1, Vec3d var2, int var3, float var4, Color var5, String var6, float var7, float var8) {
      super(var1, var2, var3, var4, var5, var6, var7, var8);
   }
}
