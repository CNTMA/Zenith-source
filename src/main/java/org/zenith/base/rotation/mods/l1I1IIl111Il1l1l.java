package org.zenith.base.rotation.mods;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import org.zenith.I1I111ll;
import org.zenith.I1l1I1II1ll1ll1111;
import org.zenith.SimulatedPlayerInput;
import org.zenith.Rotation;
import org.zenith.l1I11III1lllIII1l;
import org.zenith.l1lI1IIlI1lI1l11I11IlII111;
import org.zenith.lIlIl1I111ll111lI11l1l1;
import org.zenith.lIll1II1l111IIIIII1l;
import org.zenith.client.modules.impl.combat.Aura;
import project.weye.metadata.Allow2Generation;
import project.weye.metadata.Allow2Generation.GenerationLevel;

public final class l1I1IIl111Il1l1l extends I1l1I1II1ll1ll1111 {
   private static final int llIlIIIl1Il11 = Integer.MIN_VALUE;
   private static final float IIIII111lIIIIIIlIlII11 = 0.21217355F;
   private final l1lI1IIlI1lI1l11I11IlII111 Il1l1lII = IIII1lIllIIIIlI1l11lllIllI1lIl();
   private int lll1II1lI1II11IlIlI = Integer.MIN_VALUE;
   private boolean II1l11111IlI1I1lIIl11III = false;
   private float lI111llIlIlI1IIIlIl1l = 0.0F;
   private float Ill1Il1llI1IIl1IIl = 0.0F;
   private boolean Illlll1ll1lllI1l1 = false;
   private float I1I1llIIIl11 = 0.0F;
   private float IIII11IlII1lllIll1llIIll11lII = 0.0F;
   private Vec3d II1lll1IIll1I11ll = null;
   private Box lll1I11lIIlIlI11I1ll1lI1ll = null;
   private static final int __avt = 23070;

   private Box II1Il11l111II11IIl(LivingEntity var1, Box var2, Vec3d var3) {
      if (var1 instanceof PlayerEntity var4) {
         try {
            SimulatedPlayerInput var5 = SimulatedPlayerInput.II1Il11l111II11IIl(
               var4, SimulatedPlayerInput.II1Il11l111II11IIl.NetRegionManager(var4)
            );
            var5.tick();
            var5.tick();
            if (var5.zv != null && this.l1lll11l1l(var5.lIl11lIIIlI1lI1llll)) {
               return var5.zv;
            }
         } catch (Throwable var6) {
         }
      }

      Vec3d var7 = var3 == null ? Vec3d.ZERO : var3.multiply(2.0);
      return this.l1lll11l1l(var7) ? var2.offset(var7) : var2;
   }

   private Vec3d II1Il11l111II11IIl(LivingEntity var1, Box var2) {
      if (this.lll1I11lIIlIlI11I1ll1lI1ll != null && var2 != null) {
         Vec3d var3 = this.l1I1IlllIlI(var2).subtract(this.l1I1IlllIlI(this.lll1I11lIIlIlI11I1ll1lI1ll));
         if (this.l1lll11l1l(var3) && var3.lengthSquared() > 1.0E-10) {
            return var3;
         }
      }

      Vec3d var4 = var1 == null ? Vec3d.ZERO : var1.getVelocity();
      return this.l1lll11l1l(var4) ? var4 : Vec3d.ZERO;
   }

   private Vec3d[] IllI1l1l1(Box var1) {
      return new Vec3d[]{
         new Vec3d(var1.minX, var1.minY, var1.minZ),
         new Vec3d(var1.minX, var1.minY, var1.maxZ),
         new Vec3d(var1.minX, var1.maxY, var1.minZ),
         new Vec3d(var1.minX, var1.maxY, var1.maxZ),
         new Vec3d(var1.maxX, var1.minY, var1.minZ),
         new Vec3d(var1.maxX, var1.minY, var1.maxZ),
         new Vec3d(var1.maxX, var1.maxY, var1.minZ),
         new Vec3d(var1.maxX, var1.maxY, var1.maxZ)
      };
   }

   private void IlIII1lII1Il111IlI11llllIl111() {
      this.lll1II1lI1II11IlIlI = Integer.MIN_VALUE;
      this.II1l11111IlI1I1lIIl11III = false;
      this.lI111llIlIlI1IIIlIl1l = 0.0F;
      this.Ill1Il1llI1IIl1IIl = 0.0F;
      this.Illlll1ll1lllI1l1 = false;
      this.I1I1llIIIl11 = 0.0F;
      this.IIII11IlII1lllIll1llIIll11lII = 0.0F;
      this.II1lll1IIll1I11ll = null;
      this.lll1I11lIIlIlI11I1ll1lI1ll = null;
      if (this.Il1l1lII != null) {
         this.Il1l1lII.reset();
      }
   }

   private float I1I1lI111lII1(float var1, float var2) {
      float var3 = var1 - var2;
      return !Float.isFinite(var3) ? var1 : var2 + MathHelper.wrapDegrees(var3);
   }

   private static l1lI1IIlI1lI1l11I11IlII111 IIII1lIllIIIIlI1l11lllIllI1lIl() {
      if (__avt == 23070) {
         lIlIl1I111ll111lI11l1l1 var0 = lIlIl1I111ll111lI11l1l1.IIllIlII1I1();
         lIll1II1l111IIIIII1l var1 = lIll1II1l111IIIIII1l.Il1ll1llllIl();
         if (var0 != null && var1 != null) {
            return new l1lI1IIlI1lI1l11I11IlII111(var0, var1);
         }

         System.err.println("[MotorIntent] artifacts not found; TestRotationModeV2 disabled");
         return null;
      } else {
         throw new IllegalStateException();
      }
   }

   private Vec3d II1Il11l111II11IIl(Rotation var1, Vec3d var2) {
      Vec3d var3 = GC.player.getEntityPos();
      Vec3d var4 = var2.subtract(var3);

      try {
         SimulatedPlayerInput var5 = SimulatedPlayerInput.II1Il11l111II11IIl(
            SimulatedPlayerInput.II1Il11l111II11IIl.lIIl11l111lIIl1ll(GC.player.input.playerInput)
         );
         var5.Il11l1Il11 = var1.I1lIlI1lI11I1lIIII();
         var5.lllI1l1111l1IlIIl1I1lI = var1.lIl11l1I1lllI1I1l();
         var5.tick();
         var5.tick();
         Vec3d var6 = var5.lIl11lIIIlI1lI1llll.add(var4);
         return this.l1lll11l1l(var6) ? var6 : var2;
      } catch (Throwable var7) {
         return var2;
      }
   }

   public String Il1II111I1I11lI() {
      return this.Il1l1lII == null ? "unavailable" : this.Il1l1lII.lIl1I11IlI1I();
   }

   private Rotation II1Il11l111II11IIl(Vec3d var1, Vec3d var2) {
      return I1I111ll.IIIl1llll1lIIlI1lIlII1l1lI1III(var2.subtract(var1));
   }

   @Allow2Generation(level = GenerationLevel.FAST)
   public Rotation l1lll11l1l(Rotation var1) {
      if (__avt == 23070) {
         Rotation var2 = GA.I1IIIII1IIlIIllIlI1I1l1l1lIII();
         if (this.Il1l1lII == null) {
            return var2;
         }

         if (var1 != null && !var1.IIIIl11lII1I1lIllIl()) {
            LivingEntity var3 = this.l1IIl1llllIII();
            if (var3 != null && var3.isAlive()) {
               Box var4 = var3.getBoundingBox();
               if (var4 == null) {
                  this.IlIII1lII1Il111IlI11llllIl111();
                  return var2;
               }

               int var5 = var3.getId();
               if (this.lll1II1lI1II11IlIlI != var5) {
                  this.IlIII1lII1Il111IlI11llllIl111();
                  this.lll1II1lI1II11IlIlI = var5;
               }

               float var6 = var2.I1lIlI1lI11I1lIIII();
               float var7 = var2.lIl11l1I1lllI1I1l();
               if (!this.II1l11111IlI1I1lIIl11III) {
                  this.lI111llIlIlI1IIIlIl1l = var6;
                  this.Ill1Il1llI1IIl1IIl = var7;
                  this.II1l11111IlI1I1lIIl11III = true;
                  return var2;
               } else {
                  float var8 = MathHelper.wrapDegrees(var6 - this.lI111llIlIlI1IIIlIl1l);
                  float var9 = var7 - this.Ill1Il1llI1IIl1IIl;
                  int var10 = Math.round(var8 / 0.21217355F);
                  int var11 = Math.round(var9 / 0.21217355F);
                  this.lI111llIlIlI1IIIlIl1l = var6;
                  this.Ill1Il1llI1IIl1IIl = var7;
                  Vec3d var12 = GC.player.getEyePos();
                  Vec3d var13 = GC.player.getEntityPos();
                  Vec3d var14 = this.II1Il11l111II11IIl(var3, var4);
                  Vec3d var15 = this.I1lIIII1III1lIlIl1l(var13);
                  l1lI1IIlI1lI1l11I11IlII111.II1Il11l111II11IIl var16 = this.II1Il11l111II11IIl(var2, var12, var3, var4, var14, var15, var10, var11);
                  this.II1lll1IIll1I11ll = var13;
                  this.lll1I11lIIlIlI11I1ll1lI1ll = var4;
                  if (var16 == null) {
                     this.Illlll1ll1lllI1l1 = false;
                     this.Il1l1lII.reset();
                     return var2;
                  } else {
                     this.Illlll1ll1lllI1l1 = true;
                     this.I1I1llIIIl11 = (float)var16.llllIIlIlI1llIlIlIlIIllII1;
                     this.IIII11IlII1lllIll1llIIll11lII = (float)var16.llll111IIIIlI111IlI1llIl;
                     int[] var17 = this.Il1l1lII.II1Il11l111II11IIl(var16);
                     return var17[0] == 0 && var17[1] == 0 ? var2 : var2.IlII1lII1lIIIll(var17[0] * 0.21217355F, var17[1] * 0.21217355F);
                  }
               }
            } else {
               GC.player.setYaw(GA.I1IIIII1IIlIIllIlI1I1l1l1lIII().I1lIlI1lI11I1lIIII());
               GC.player.setPitch(GA.I1IIIII1IIlIIllIlI1I1l1l1lIII().lIl11l1I1lllI1I1l());
               this.IlIII1lII1Il111IlI11llllIl111();
               return var2;
            }
         } else {
            this.IlIII1lII1Il111IlI11llllIl111();
            return var2;
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private boolean isFinite(float var1) {
      return !Float.isNaN(var1) && !Float.isInfinite(var1);
   }

   private Vec3d l1I1IlllIlI(Box var1) {
      return new Vec3d((var1.minX + var1.maxX) * 0.5, (var1.minY + var1.maxY) * 0.5, (var1.minZ + var1.maxZ) * 0.5);
   }

   private LivingEntity l1IIl1llllIII() {
      LivingEntity var1 = Aura.lIII11IlIIIlIIl1llllI11I.l1IlI11ll1l11II11();
      return var1 != null && var1.isAlive() ? var1 : null;
   }

   private Vec3d I1lIIII1III1lIlIl1l(Vec3d var1) {
      if (this.II1lll1IIll1I11ll != null && var1 != null) {
         Vec3d var2 = var1.subtract(this.II1lll1IIll1I11ll);
         if (this.l1lll11l1l(var2) && var2.lengthSquared() > 1.0E-10) {
            return var2;
         }
      }

      Vec3d var3 = GC.player.getVelocity();
      return this.l1lll11l1l(var3) ? var3 : Vec3d.ZERO;
   }

   @Allow2Generation(level = GenerationLevel.FAST)
   private l1lI1IIlI1lI1l11I11IlII111.II1Il11l111II11IIl II1Il11l111II11IIl(
      Rotation var1, Vec3d var2, LivingEntity var3, Box var4, Vec3d var5, Vec3d var6, int var7, int var8
   ) {
      Vec3d var9 = this.l1I1IlllIlI(var4);
      l1I11III1lllIII1l var10 = var1.CosmeticsConfig(this.II1Il11l111II11IIl(var2, var9));
      float var11 = var10.l1llI1lI1l1I1lIIl1lIll();
      float var12 = var10.l1llIlI1Il();
      if (this.isFinite(var11) && this.isFinite(var12)) {
         float var13 = Float.MAX_VALUE;
         float var14 = -Float.MAX_VALUE;
         float var15 = Float.MAX_VALUE;
         float var16 = -Float.MAX_VALUE;

         for (Vec3d var20 : this.IllI1l1l1(var4)) {
            l1I11III1lllIII1l var21 = var1.CosmeticsConfig(this.II1Il11l111II11IIl(var2, var20));
            float var22 = var21.l1llI1lI1l1I1lIIl1lIll();
            float var23 = var21.l1llIlI1Il();
            if (this.isFinite(var22) && this.isFinite(var23)) {
               var22 = this.I1I1lI111lII1(var22, var11);
               var13 = Math.min(var13, var22);
               var14 = Math.max(var14, var22);
               var15 = Math.min(var15, var23);
               var16 = Math.max(var16, var23);
            }
         }

         if (var13 == Float.MAX_VALUE) {
            var13 = var11;
            var14 = var11;
            var15 = var12;
            var16 = var12;
         }

         Vec3d var26 = this.II1Il11l111II11IIl(var1, var2);
         Box var27 = this.II1Il11l111II11IIl(var3, var4, var5);
         l1I11III1lllIII1l var28 = var1.CosmeticsConfig(this.II1Il11l111II11IIl(var26, this.l1I1IlllIlI(var27)));
         float var29 = var28.l1llI1lI1l1I1lIIl1lIll();
         float var30 = var28.l1llIlI1Il();
         if (!this.isFinite(var29) || !this.isFinite(var30)) {
            var29 = var11;
            var30 = var12;
         }

         float var32 = var11 / 0.21217355F;
         float var33 = var12 / 0.21217355F;
         boolean var24 = var13 <= 0.0F && var14 >= 0.0F && var15 <= 0.0F && var16 >= 0.0F;
         l1lI1IIlI1lI1l11I11IlII111.II1Il11l111II11IIl var25 = new l1lI1IIlI1lI1l11I11IlII111.II1Il11l111II11IIl();
         var25.llllIIlIlI1llIlIlIlIIllII1 = var32;
         var25.llll111IIIIlI111IlI1llIl = var33;
         var25.lI1I111lII1lI1Il = var13 / 0.21217355F;
         var25.I1lI1Ill11llIlI111l = var14 / 0.21217355F;
         var25.lIII11I1lI1ll1llI1111l1ll = var15 / 0.21217355F;
         var25.I1I1II1I1II11lII1ll = var16 / 0.21217355F;
         if (this.Illlll1ll1lllI1l1) {
            var25.ll1ll1llIlIlI1I1 = var32 - this.I1I1llIIIl11;
            var25.IlllII1IlIl1lI1lIIIl11IIlI = var33 - this.IIII11IlII1lllIll1llIIll11lII;
            var25.llIII1lll1l1111 = var32 - (this.I1I1llIIIl11 - var7);
            var25.lI1lIll111l1llI1111IIl1II1 = var33 - (this.IIII11IlII1lllIll1llIIll11lII - var8);
         }

         var25.I11lII1Il1I1IlIIIl1IlIl = var29 / 0.21217355F;
         var25.l11I1lll111IIIll1IIIIl1llI11l = var30 / 0.21217355F;
         var25.I1lIIlI1lIllIII111lIIIII = var24 ? 1.0 : 0.0;
         var25.IllI1IIllIII1lIlIIII11l11 = var2.distanceTo(var9);
         var25.II111l1ll = var5.x;
         var25.IIIl11lI = var5.y;
         var25.III1I1Il1l = var5.z;
         var25.I11llllIlllIlIll1l11 = var6.x;
         var25.lI1lllllII11II1llIIIl1I1 = var6.y;
         var25.I1l1I1111I = var6.z;
         return var25;
      } else {
         return null;
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private boolean l1lll11l1l(Vec3d var1) {
      return var1 != null && this.isFinite((float)var1.x) && this.isFinite((float)var1.y) && this.isFinite((float)var1.z);
   }
}
