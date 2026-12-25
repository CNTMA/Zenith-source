package org.zenith;

import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

public final class I111111I11l1IIlI11l1 {
   private static final int I1llII1ll1lI11111II1lIIl11 = 59;
   private static final int Il1l111ll1 = 0;
   private static final int Illl111Ill = 1;
   private static final int lII1l1lII1IlllI1l = 16;
   private static final float I1I1I11lI1I1l11IIlI1111 = 50.0F;
   private static final float Il1IIlIII1l = 176.0F;
   private static final float ll1ll1l1Ill1l = 8.0F;
   private static final float IlII11lI11IIII11I111II1lI = 8.0F;
   private float IIll1lIII1I11I1I1l;
   private float l1I1I1lI1lII1llIll1;
   private float l11I1II1l11lI1I1;
   private float lllllllI1Il111II1Ill1I1II;
   private boolean llI11IlII1IlllI1IIlIIl1IIllll;
   private float lllI1I1Ill1lI11llIIl;
   private float I1lI11lI1IllllIIl1IlI11II;
   private float IllI111lI11I1l11Il11I1;
   private float I1I1IIIIl1I1I1lI1I;
   private float I1lllllI1IlII1II;
   private float I11lII1lI1lllI11lI1l11IIIlI1I;
   private int l1l1lIIII111Il1II1Il1ll;
   private int ll111IIl111II1ll;
   private float IIlIllIllIll1IIl1l1l;
   private float I1Il1l1I111Il;
   private float lI1Il1lI1l1lIlIIIIl1l;
   private float l11Illl11l1IIIlIIll11;
   private I111111I11l1IIlI11l1.II1Il11l111II11IIl lIl11IIlIIlI1l1ll1IIIl1I1l111;
   private static final int __avt = 23070;

   private Vec3d II1Il11l111II11IIl(LivingEntity var1, Box var2) {
      if (this.lIl11IIlIIlI1l1ll1IIIl1I1l111 != null && this.lIl11IIlIIlI1l1ll1IIIl1I1l111.lI1IlI11I1llIl11II1llI != null) {
         Vec3d var3 = this.l1I1IlllIlI(var2).subtract(this.l1I1IlllIlI(this.lIl11IIlIIlI1l1ll1IIIl1I1l111.lI1IlI11I1llIl11II1llI));
         if (this.l1lll11l1l(var3) && var3.lengthSquared() > 1.0E-10) {
            return var3;
         }
      }

      Vec3d var4 = var1.getVelocity();
      return this.l1lll11l1l(var4) ? var4 : Vec3d.ZERO;
   }

   private float NbtItemFilter(float var1, float var2) {
      return var1 / var2;
   }

   private float PotionItemFilter(float var1, float var2) {
      return Math.round(var1 / var2);
   }

   private float[] II1Il11l111II11IIl(
      MinecraftClient var1, Rotation var2, Vec3d var3, LivingEntity var4, Box var5, float var6, float var7, Vec3d var8, Vec3d var9, float var10
   ) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      Vec3d var11 = this.l1I1IlllIlI(var5);
      l1I11III1lllIII1l var12 = var2.CosmeticsConfig(this.II1Il11l111II11IIl(var3, var11));
      float var13 = var12.l1llI1lI1l1I1lIIl1lIll();
      float var14 = var12.l1llIlI1Il();
      if (this.isFinite(var13) && this.isFinite(var14)) {
         Vec3d var15 = this.II1Il11l111II11IIl(var1, var2, var3);
         Box var16 = this.II1Il11l111II11IIl(var4, var5, var8);
         l1I11III1lllIII1l var17 = var2.CosmeticsConfig(this.II1Il11l111II11IIl(var15, this.l1I1IlllIlI(var16)));
         float var18 = var17.l1llI1lI1l1I1lIIl1lIll();
         float var19 = var17.l1llIlI1Il();
         if (this.isFinite(var18) && this.isFinite(var19)) {
            float var20 = Float.MAX_VALUE;
            float var21 = -Float.MAX_VALUE;
            float var22 = Float.MAX_VALUE;
            float var23 = -Float.MAX_VALUE;

            for (Vec3d var27 : this.IllI1l1l1(var5)) {
               l1I11III1lllIII1l var28 = var2.CosmeticsConfig(this.II1Il11l111II11IIl(var3, var27));
               float var29 = var28.l1llI1lI1l1I1lIIl1lIll();
               float var30 = var28.l1llIlI1Il();
               if (this.isFinite(var29) && this.isFinite(var30)) {
                  var29 = this.I1I1lI111lII1(var29, var13);
                  var20 = Math.min(var20, var29);
                  var21 = Math.max(var21, var29);
                  var22 = Math.min(var22, var30);
                  var23 = Math.max(var23, var30);
               }
            }

            if (var20 == Float.MAX_VALUE) {
               var21 = var13;
               var20 = var13;
               var23 = var14;
               var22 = var14;
            }

            float var65 = var21 - var20;
            float var66 = var23 - var22;
            float var67 = (float)(var11.x - var3.x);
            float var68 = Math.abs((float)(var11.y - var3.y));
            float var69 = (float)(var11.z - var3.z);
            float var71 = (float)var3.distanceTo(var11);
            float var72 = this.hypot(var67, var69);
            boolean var31 = var20 <= 0.0F && var21 >= 0.0F;
            boolean var32 = var22 <= 0.0F && var23 >= 0.0F;
            float var33 = var31 && Math.abs(var65) > 1.0E-6F ? MathHelper.clamp(-var20 / var65, 0.0F, 1.0F) : 0.0F;
            float var34 = var32 && Math.abs(var66) > 1.0E-6F ? MathHelper.clamp(-var22 / var66, 0.0F, 1.0F) : 0.0F;
            boolean var35 = var31 && var32;
            this.lllI1I1Ill1lI11llIIl = var35 ? MathHelper.clamp(this.lllI1I1Ill1lI11llIIl + 1.0F, 0.0F, 50.0F) : 0.0F;
            this.I1lI11lI1IllllIIl1IlI11II = var35 ? 0.0F : Math.min(this.I1lI11lI1IllllIIl1IlI11II + 1.0F, 8.0F);
            float var36 = var6;
            float var37 = var7;
            float var38 = var36 - this.IIll1lIII1I11I1I1l;
            float var39 = var37 - this.l1I1I1lI1lII1llIll1;
            float var40 = var38 - this.l11I1II1l11lI1I1;
            float var41 = var39 - this.lllllllI1Il111II1Ill1I1II;
            float var42 = this.lIl11IIlIIlI1l1ll1IIIl1I1l111 == null
               ? var13
               : this.SkullItemFilter(this.lIl11IIlIIlI1l1ll1IIIl1I1l111.Ill111llII1ll[0], this.lIl11IIlIIlI1l1ll1IIIl1I1l111.I1ll11Il1lllI1IlllI);
            float var43 = this.lIl11IIlIIlI1l1ll1IIIl1I1l111 == null
               ? var14
               : this.SkullItemFilter(this.lIl11IIlIIlI1l1ll1IIIl1I1l111.Ill111llII1ll[1], this.lIl11IIlIIlI1l1ll1IIIl1I1l111.I1ll11Il1lllI1IlllI);
            float var44 = this.lIl11IIlIIlI1l1ll1IIIl1I1l111 == null ? var71 : this.lIl11IIlIIlI1l1ll1IIIl1I1l111.Ill111llII1ll[16];
            float var45 = MathHelper.wrapDegrees(var13 - var42);
            float var46 = var14 - var43;
            float var47 = var71 - var44;
            float var48 = var13 / Math.max(Math.abs(var65), 0.1F);
            float var49 = var14 / Math.max(Math.abs(var66), 0.1F);
            float var50 = this.hypot(var13, var14);
            float var51 = (float)Math.atan2(var14, var13);
            float var52 = this.PotionItemFilter(var36, var10);
            float var53 = this.PotionItemFilter(var37, var10);
            float var54 = this.NbtItemFilter(var13, var10);
            float var55 = this.NbtItemFilter(var14, var10);
            float var56 = 0.0F;
            float var57 = 0.0F;
            float var58 = 0.0F;
            float var59 = 0.0F;
            if (this.lIl11IIlIIlI1l1ll1IIIl1I1l111 != null) {
               float var60 = this.lIl11IIlIIlI1l1ll1IIIl1I1l111.Ill111llII1ll[0];
               float var61 = this.lIl11IIlIIlI1l1ll1IIIl1I1l111.Ill111llII1ll[1];
               float var62 = var60 - var52;
               float var63 = var61 - var53;
               var56 = Math.abs(var60) - Math.abs(var62);
               var57 = Math.abs(var61) - Math.abs(var63);
               var58 = this.IlIlII1l1lI1I1l1III1llllI1111(var54 - var62, var10);
               var59 = var55 - var63;
            }

            this.I1lllllI1IlII1II = var52 != 0.0F ? this.I1lllllI1IlII1II + 1.0F : 0.0F;
            this.I11lII1lI1lllI11lI1l11IIIlI1I = var53 != 0.0F ? this.I11lII1lI1lllI11lI1l11IIIlI1I + 1.0F : 0.0F;
            int var73 = this.l11Il1Il1IIl(var52);
            int var74 = this.l11Il1Il1IIl(var53);
            this.lI1Il1lI1l1lIlIIIIl1l = this.l1I1IlllIlI(var52, var73, this.l1l1lIIII111Il1II1Il1ll, this.lI1Il1lI1l1lIlIIIIl1l);
            this.l11Illl11l1IIIlIIll11 = this.l1I1IlllIlI(var53, var74, this.ll111IIl111II1ll, this.l11Illl11l1IIIlIIll11);
            float var75 = this.I1l1llll1llIlIl1II11II(var52, this.lI1Il1lI1l1lIlIIIIl1l);
            float var76 = this.I1l1llll1llIlIl1II11II(var53, this.l11Illl11l1IIIlIIll11);
            this.IIlIllIllIll1IIl1l1l = this.l1I1IlllIlI(var73, this.l1l1lIIII111Il1II1Il1ll, this.IIlIllIllIll1IIl1l1l);
            this.I1Il1l1I111Il = this.l1I1IlllIlI(var74, this.ll111IIl111II1ll, this.I1Il1l1I111Il);
            if (var73 != 0) {
               this.l1l1lIIII111Il1II1Il1ll = var73;
            }

            if (var74 != 0) {
               this.ll111IIl111II1ll = var74;
            }

            if (var35) {
               this.IllI111lI11I1l11Il11I1 = MathHelper.clamp(this.llI11IlII1IlllI1IIlIIl1IIllll ? this.IllI111lI11I1l11Il11I1 + 1.0F : 1.0F, 0.0F, 176.0F);
               this.I1I1IIIIl1I1I1lI1I = 0.0F;
            } else {
               this.IllI111lI11I1l11Il11I1 = 0.0F;
               this.I1I1IIIIl1I1I1lI1I = MathHelper.clamp(this.llI11IlII1IlllI1IIlIIl1IIllll ? 1.0F : this.I1I1IIIIl1I1I1lI1I + 1.0F, 0.0F, 8.0F);
            }

            float[] var64 = new float[]{
               var54,
               var55,
               this.NbtItemFilter(var20, var10),
               this.NbtItemFilter(var21, var10),
               this.NbtItemFilter(var22, var10),
               this.NbtItemFilter(var23, var10),
               this.NbtItemFilter(var65, var10),
               this.NbtItemFilter(var66, var10),
               var48,
               var49,
               this.NbtItemFilter(var50, var10),
               (float)Math.sin(var51),
               (float)Math.cos(var51),
               var33,
               var34,
               var35 ? 1.0F : 0.0F,
               var71,
               var72,
               var68,
               this.lllI1I1Ill1lI11llIIl,
               this.I1lI11lI1IllllIIl1IlI11II,
               this.IllI111lI11I1l11Il11I1,
               this.I1I1IIIIl1I1I1lI1I,
               this.NbtItemFilter(var45, var10),
               this.NbtItemFilter(var46, var10),
               var47,
               var58,
               var59,
               this.NbtItemFilter(var18, var10),
               this.NbtItemFilter(var19, var10),
               (float)var8.x,
               (float)var8.y,
               (float)var8.z,
               var52,
               var53,
               var52,
               var53,
               this.PotionItemFilter(var38, var10),
               this.PotionItemFilter(var39, var10),
               this.PotionItemFilter(var40, var10),
               this.PotionItemFilter(var41, var10),
               this.I1lllllI1IlII1II,
               this.I11lII1lI1lllI11lI1l11IIIlI1I,
               this.IIlIllIllIll1IIl1l1l,
               this.I1Il1l1I111Il,
               var56,
               var57,
               var75,
               var76,
               this.lI1Il1lI1l1lIlIIIIl1l,
               this.l11Illl11l1IIIlIIll11,
               var1.player.input.playerInput.forward() ? 1.0F : 0.0F,
               var1.player.input.playerInput.backward() ? 1.0F : 0.0F,
               var1.player.input.playerInput.left() ? 1.0F : 0.0F,
               var1.player.input.playerInput.right() ? 1.0F : 0.0F,
               var1.player.input.playerInput.jump() ? 1.0F : 0.0F,
               (float)var9.x,
               (float)var9.y,
               (float)var9.z
            };
            if (var64.length == 59 && this.NbtItemFilter(var64)) {
               this.IIll1lIII1I11I1I1l = var36;
               this.l1I1I1lI1lII1llIll1 = var37;
               this.l11I1II1l11lI1I1 = var38;
               this.lllllllI1Il111II1Ill1I1II = var39;
               this.llI11IlII1IlllI1IIlIIl1IIllll = var35;
               return var64;
            } else {
               return null;
            }
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   public float[] II1Il11l111II11IIl(MinecraftClient var1, Rotation var2, LivingEntity var3, float var4, float var5, float var6) {
      if (__avt == 23070) {
         if (var1.player != null && var3 != null && var3.getBoundingBox() != null && this.isFinite(var6) && !(var6 <= 0.0F)) {
            Vec3d var7 = var1.player.getEntityPos();
            Box var8 = var3.getBoundingBox();
            Vec3d var9 = this.II1Il11l111II11IIl(var3, var8);
            Vec3d var10 = this.II1Il11l111II11IIl(var1, var7);
            float[] var11 = this.II1Il11l111II11IIl(var1, var2, var1.player.getEyePos(), var3, var8, var4, var5, var9, var10, var6);
            if (var11 != null) {
               this.lIl11IIlIIlI1l1ll1IIIl1I1l111 = new I111111I11l1IIlI11l1.II1Il11l111II11IIl(var11, var7, var8, var6);
            }

            return var11;
         } else {
            return null;
         }
      } else {
         throw new IllegalStateException();
      }
   }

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

   private int l11Il1Il1IIl(float var1) {
      return var1 > 0.0F ? 1 : (var1 < 0.0F ? -1 : 0);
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

   private float l1I1IlllIlI(float var1, int var2, int var3, float var4) {
      if (var2 == 0) {
         return 0.0F;
      } else {
         return var3 != 0 && var2 == var3 ? Math.max(var4, Math.abs(var1)) : Math.abs(var1);
      }
   }

   private Rotation II1Il11l111II11IIl(Vec3d var1, Vec3d var2) {
      return I1I111ll.IIIl1llll1lIIlI1lIlII1l1lI1III(var2.subtract(var1));
   }

   private Vec3d II1Il11l111II11IIl(MinecraftClient var1, Rotation var2, Vec3d var3) {
      Vec3d var4 = var1.player.getEntityPos();
      Vec3d var5 = var3.subtract(var4);

      try {
         SimulatedPlayerInput var6 = SimulatedPlayerInput.II1Il11l111II11IIl(
            SimulatedPlayerInput.II1Il11l111II11IIl.lIIl11l111lIIl1ll(var1.player.input.playerInput)
         );
         var6.Il11l1Il11 = var2.I1lIlI1lI11I1lIIII();
         var6.lllI1l1111l1IlIIl1I1lI = var2.lIl11l1I1lllI1I1l();
         var6.tick();
         var6.tick();
         Vec3d var7 = var6.lIl11lIIIlI1lI1llll.add(var5);
         return this.l1lll11l1l(var7) ? var7 : var3;
      } catch (Throwable var8) {
         return var3;
      }
   }

   public boolean I1I1lI111lII1(Rotation var1, Vec3d var2, Box var3, double var4, boolean var6) {
      return false;
   }

   private boolean isFinite(float var1) {
      return Float.isFinite(var1);
   }

   private Vec3d II1Il11l111II11IIl(MinecraftClient var1, Vec3d var2) {
      if (this.lIl11IIlIIlI1l1ll1IIIl1I1l111 != null) {
         Vec3d var3 = var2.subtract(this.lIl11IIlIIlI1l1ll1IIIl1I1l111.l1l1I11l11lIlIlIl1I1ll);
         if (this.l1lll11l1l(var3) && var3.lengthSquared() > 1.0E-10) {
            return var3;
         }
      }

      Vec3d var4 = var1.player.getVelocity();
      return this.l1lll11l1l(var4) ? var4 : Vec3d.ZERO;
   }

   private float SkullItemFilter(float var1, float var2) {
      return var1 * var2;
   }

   private float I1I1lI111lII1(float var1, float var2) {
      float var3 = var1 - var2;
      return !Float.isFinite(var3) ? var1 : var2 + MathHelper.wrapDegrees(var3);
   }

   private float IlIlII1l1lI1I1l1III1llllI1111(float var1, float var2) {
      float var3 = 360.0F / var2;
      float var4 = var1 % var3;
      if (var4 >= var3 * 0.5F) {
         var4 -= var3;
      } else if (var4 < -var3 * 0.5F) {
         var4 += var3;
      }

      return var4;
   }

   private Vec3d l1I1IlllIlI(Box var1) {
      return new Vec3d((var1.minX + var1.maxX) * 0.5, (var1.minY + var1.maxY) * 0.5, (var1.minZ + var1.maxZ) * 0.5);
   }

   private boolean NbtItemFilter(float[] var1) {
      for (float var5 : var1) {
         if (!this.isFinite(var5)) {
            return false;
         }
      }

      return true;
   }

   private boolean l1lll11l1l(Vec3d var1) {
      return var1 != null && Double.isFinite(var1.x) && Double.isFinite(var1.y) && Double.isFinite(var1.z);
   }

   private float hypot(float var1, float var2) {
      return (float)Math.sqrt(var1 * var1 + var2 * var2);
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private float I1l1llll1llIlIl1II11II(float var1, float var2) {
      return var2 > 0.0F ? Math.abs(var1) / var2 : 0.0F;
   }

   public void reset() {
      this.IIll1lIII1I11I1I1l = 0.0F;
      this.l1I1I1lI1lII1llIll1 = 0.0F;
      this.l11I1II1l11lI1I1 = 0.0F;
      this.lllllllI1Il111II1Ill1I1II = 0.0F;
      this.llI11IlII1IlllI1IIlIIl1IIllll = false;
      this.lllI1I1Ill1lI11llIIl = 0.0F;
      this.I1lI11lI1IllllIIl1IlI11II = 0.0F;
      this.IllI111lI11I1l11Il11I1 = 0.0F;
      this.I1I1IIIIl1I1I1lI1I = 0.0F;
      this.I1lllllI1IlII1II = 0.0F;
      this.I11lII1lI1lllI11lI1l11IIIlI1I = 0.0F;
      this.l1l1lIIII111Il1II1Il1ll = 0;
      this.ll111IIl111II1ll = 0;
      this.IIlIllIllIll1IIl1l1l = 0.0F;
      this.I1Il1l1I111Il = 0.0F;
      this.lI1Il1lI1l1lIlIIIIl1l = 0.0F;
      this.l11Illl11l1IIIlIIll11 = 0.0F;
      this.lIl11IIlIIlI1l1ll1IIIl1I1l111 = null;
   }

   private float l1I1IlllIlI(int var1, int var2, float var3) {
      return var1 != 0 && var2 != 0 && var1 != var2 ? 0.0F : var3 + 1.0F;
   }

   public static final class II1Il11l111II11IIl {
      private final float[] Ill111llII1ll;
      private final Vec3d l1l1I11l11lIlIlIl1I1ll;
      private final Box lI1IlI11I1llIl11II1llI;
      private final float I1ll11Il1lllI1IlllI;
      private static final int __avt = 0;

      private II1Il11l111II11IIl(float[] var1, Vec3d var2, Box var3, float var4) {
         this.Ill111llII1ll = (float[])var1.clone();
         this.l1l1I11l11lIlIlIl1I1ll = var2;
         this.lI1IlI11I1llIl11II1llI = var3;
         this.I1ll11Il1lllI1IlllI = var4;
      }

      private static int __aetherealVaultGate() {
         return 0;
      }
   }
}
