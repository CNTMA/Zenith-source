package org.zenith.base.rotation.mods;

import java.util.Arrays;
import java.util.Random;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import org.zenith.I1I111ll;
import org.zenith.I1l1I1II1ll1ll1111;
import org.zenith.Rotation;
import org.zenith.l1I11III1lllIII1l;

public class Animation extends I1l1I1II1ll1ll1111 {
   private int llIIl1lI1111l1I11IlI1 = 1;
   private int I11I11Il1 = 4;
   private int II1I11llI11II1lIlI1Ill11l = 6;
   private int Il11IIllIl1lII1lIl11ll = 16;
   private int I11I1IlI = 25;
   private float lII1ll1l1I1lIlll1 = 0.12F;
   private int IlIIIIIl11lII1lIII11I1l11ll = 1;
   private int l1I1111IIlI111I1lIIl11ll1 = 4;
   private float I1I1l1I111lIl1ll1 = 0.18F;
   private float IlI111llI1l11Il11l1II11II = 0.22F;
   private float l1l1llllll1l1lI1 = 1.12F;
   private float IllllllI1ll1111l1 = 0.42F;
   float[] values = new float[]{0.0123967F, 0.053719F, 0.109504F, 0.17562F, 0.21281F, 0.272727F, 0.11157F, 0.0392562F, 0.0103306F, 0.00206612F};
   int index = 0;
   private final Random I111I1Il11I = new Random();
   private Animation.l1I1IlllIlI lII1I11l1lllIIlI1111Il1I;
   private int llII1Il1l1I = Integer.MIN_VALUE;
   private int l1l1III1IIlI111II = 0;
   private int l1lIlI1l1l1II11l111l1l1II = 1;
   private int I1111ll1Illll1llI1 = 0;
   private boolean lI1llllIl1I11IlI1I = true;
   private static final int __avt = 23070;

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private int I1l11IIlIIIll1l1lI1II(int var1, int var2) {
      if (var1 != 0 && var2 != 0) {
         if (Integer.signum(var1) != Integer.signum(var2)) {
            return Math.abs(var1) <= 1 ? 0 : var1;
         } else {
            return Math.abs(var1) > Math.abs(var2) ? var2 : var1;
         }
      } else {
         return 0;
      }
   }

   private int l111l11llII1Il11() {
      this.I11I11Il1 = 2;
      int var1 = Math.max(0, Math.min(this.llIIl1lI1111l1I11IlI1, this.I11I11Il1));
      int var2 = Math.max(var1, Math.max(this.llIIl1lI1111l1I11IlI1, this.I11I11Il1));
      return var1 + this.I111I1Il11I.nextInt(var2 - var1 + 1);
   }

   private void l1I1IlllIlI(int[] var1) {
      if (Math.abs(this.sum(var1)) >= var1.length) {
         for (int var2 = 0; var2 < var1.length; var2++) {
            if (var1[var2] == 0) {
               this.II1Il11l111II11IIl(var1, var2);
            }
         }
      }
   }

   private int lI1I1lIIllllll1II1l1Illll() {
      int var1 = Math.max(0, Math.min(this.IlIIIIIl11lII1lIII11I1l11ll, this.l1I1111IIlI111I1lIIl11ll1));
      int var2 = Math.max(var1, Math.max(this.IlIIIIIl11lII1lIII11I1l11ll, this.l1I1111IIlI111I1lIIl11ll1));
      return var1 + this.I111I1Il11I.nextInt(var2 - var1 + 1);
   }

   private boolean II1Il11l111II11IIl(int[] var1, int var2) {
      int var3 = -1;
      int var4 = 0;

      for (int var5 = 0; var5 < var1.length; var5++) {
         int var6 = Math.abs(var1[var5]);
         if (var5 != var2 && var6 > var4 && var6 > 1) {
            var3 = var5;
            var4 = var6;
         }
      }

      if (var3 < 0) {
         return false;
      }

      int var7 = var1[var3] > 0 ? 1 : -1;
      var1[var3] -= var7;
      var1[var2] += var7;
      return true;
   }

   private int II1Il11l111II11IIl(int var1, float var2, float var3) {
      if (var1 != 0 && this.isFinite(var2) && this.isFinite(var3) && !(var3 <= 0.0F)) {
         boolean var4 = Math.signum(var1) == Math.signum(var2);
         float var5 = var4 ? 1.8F : 0.3F;
         int var6 = Math.round(var1 * var5);
         if (var6 == 0) {
            var6 = var1 > 0 ? 1 : -1;
         }

         int var7 = Math.round(var2 / var3);
         return this.I1l11IIlIIIll1l1lI1II(var6, var7);
      } else {
         return 0;
      }
   }

   private Animation.l1I1IlllIlI II1Il11l111II11IIl(Rotation var1, Rotation var2, float var3) {
      l1I11III1lllIII1l var4 = var1.CosmeticsConfig(var2);
      int var5 = Math.round(var4.l1llI1lI1l1I1lIIl1lIll() / var3);
      int var6 = Math.round(var4.l1llIlI1Il() / var3);
      int var7 = Math.abs(var5) + Math.abs(var6);
      if (var7 <= 0) {
         return null;
      }

      int var8 = this.l1II1ll1lIlllIl11IIl11l11lIlI();
      int var9 = Math.max(1, Math.min(var8, var7));
      float var10 = (this.I111I1Il11I.nextFloat() * 2.0F - 1.0F) * 0.1F;
      int[] var11 = this.II1Il11l111II11IIl(var5, this.l1I1IlllIlI(var9, var10));
      int[] var12 = this.II1Il11l111II11IIl(var6, this.l1I1IlllIlI(var9, -var10 * 0.75F));
      this.l1I1IlllIlI(var11);
      this.l1I1IlllIlI(var12);
      this.II1Il11l111II11IIl(var11, var12);
      return new Animation.l1I1IlllIlI(var11, var12, var3);
   }

   private int sum(int[] var1) {
      int var2 = 0;

      for (int var6 : var1) {
         var2 += var6;
      }

      return var2;
   }

   private boolean isFinite(float var1) {
      return !Float.isNaN(var1) && !Float.isInfinite(var1);
   }

   private void II1IllII1l() {
      if (!this.lI1llllIl1I11IlI1I && this.l1l1III1IIlI111II > 0) {
         this.l1l1III1IIlI111II++;
      } else {
         this.l1l1III1IIlI111II = 1;
         this.l1lIlI1l1l1II11l111l1l1II = this.l111l11llII1Il11();
      }
   }

   private float[] l1I1IlllIlI(int var1, float var2) {
      float[] var3 = new float[var1];
      float var4 = MathHelper.clamp(0.46F + var2 + (this.I111I1Il11I.nextFloat() - 0.5F) * this.IlI111llI1l11Il11l1II11II, 0.28F, 0.7F);
      float var5 = 0.18F + this.I111I1Il11I.nextFloat() * 0.12F;
      float var6 = (this.I111I1Il11I.nextFloat() * 2.0F - 1.0F) * this.I1I1l1I111lIl1ll1;
      float var7 = 2.2F + this.I111I1Il11I.nextFloat() * 0.6F;
      float var8 = 2.1F + this.I111I1Il11I.nextFloat() * 0.7F;
      float var9 = 0.0F;

      for (int var10 = 0; var10 < var1; var10++) {
         float var11 = (var10 + 0.5F) / var1;
         float var12 = (var11 - var4) / var5;
         float var13 = (float)Math.exp(-0.5F * var12 * var12);
         float var14 = 30.0F * var11 * var11 * (1.0F - var11) * (1.0F - var11);
         float var15 = MathHelper.clamp(var11 * var7, 0.0F, 1.0F);
         float var16 = MathHelper.clamp((1.0F - var11) * var8, 0.0F, 1.0F);
         var6 = var6 * 0.72F + (this.I111I1Il11I.nextFloat() * 2.0F - 1.0F) * this.I1I1l1I111lIl1ll1 * 0.28F;
         float var17 = MathHelper.clamp(1.0F + var6, 0.58F, 1.48F);
         float var18 = Math.max(0.001F, (var13 * 0.62F + var14 * 0.38F) * var15 * var16 * var17);
         var3[var10] = var18;
         var9 += var18;
      }

      if (!(var9 <= 0.0F) && this.isFinite(var9)) {
         for (int var19 = 0; var19 < var1; var19++) {
            var3[var19] /= var9;
         }

         return var3;
      } else {
         Arrays.fill(var3, 1.0F / Math.max(1, var1));
         return var3;
      }
   }

   private void II1Il11l111II11IIl(int[] var1) {
      int var2 = Integer.compare(this.sum(var1), 0);
      if (var2 != 0 && var1.length >= 3) {
         for (int var3 = 0; var3 < 2; var3++) {
            for (int var4 = 1; var4 < var1.length - 1; var4++) {
               int var5 = Math.abs(var1[var4]);
               int var6 = Math.abs(var1[var4 - 1]);
               int var7 = Math.abs(var1[var4 + 1]);
               int var8 = Math.max(var6, var7);
               if (var5 > var8 + 4 && var5 > 2) {
                  int var9 = Math.min((var5 - var8) / 2, var5 - 1);
                  int var10 = var6 <= var7 ? var4 - 1 : var4 + 1;
                  var1[var4] -= var2 * var9;
                  var1[var10] += var2 * var9;
               }
            }
         }
      }
   }

   public Rotation l1lll11l1l(Rotation var1) {
      if (__avt == 23070) {
         return var1;
      } else {
         throw new IllegalStateException();
      }
   }

   private Animation.II1Il11l111II11IIl l1I1IlllIlI(Rotation var1, LivingEntity var2) {
      if (var1 != null && var2 != null && GC.player != null) {
         Box var3 = var2.getBoundingBox();
         Vec3d var4 = GC.player.getEyePos();
         Vec3d var5 = var3.getCenter();
         Rotation var6 = I1I111ll.IIIl1llll1lIIlI1lIlII1l1lI1III(var5.subtract(var4));
         l1I11III1lllIII1l var7 = var1.CosmeticsConfig(var6);
         float var8 = var7.l1llI1lI1l1I1lIIl1lIll();
         float var9 = var7.l1llIlI1Il();
         if (this.isFinite(var8) && this.isFinite(var9)) {
            float var10 = Float.MAX_VALUE;
            float var11 = -Float.MAX_VALUE;
            float var12 = Float.MAX_VALUE;
            float var13 = -Float.MAX_VALUE;
            Vec3d[] var14 = new Vec3d[]{
               new Vec3d(var3.minX, var3.minY, var3.minZ),
               new Vec3d(var3.minX, var3.minY, var3.maxZ),
               new Vec3d(var3.minX, var3.maxY, var3.minZ),
               new Vec3d(var3.minX, var3.maxY, var3.maxZ),
               new Vec3d(var3.maxX, var3.minY, var3.minZ),
               new Vec3d(var3.maxX, var3.minY, var3.maxZ),
               new Vec3d(var3.maxX, var3.maxY, var3.minZ),
               new Vec3d(var3.maxX, var3.maxY, var3.maxZ)
            };

            for (Vec3d var18 : var14) {
               Rotation var19 = I1I111ll.IIIl1llll1lIIlI1lIlII1l1lI1III(var18.subtract(var4));
               l1I11III1lllIII1l var20 = var1.CosmeticsConfig(var19);
               float var21 = var20.l1llIlI1Il();
               if (this.isFinite(var20.l1llI1lI1l1I1lIIl1lIll()) && this.isFinite(var21)) {
                  float var22 = this.I1I1lI111lII1(var20.l1llI1lI1l1I1lIIl1lIll(), var8);
                  var10 = Math.min(var10, var22);
                  var11 = Math.max(var11, var22);
                  var12 = Math.min(var12, var21);
                  var13 = Math.max(var13, var21);
               }
            }

            if (var10 == Float.MAX_VALUE) {
               var10 = var8;
               var11 = var8;
               var12 = var9;
               var13 = var9;
            }

            boolean var23 = var10 <= 0.0F && var11 >= 0.0F;
            boolean var24 = var12 <= 0.0F && var13 >= 0.0F;
            return new Animation.II1Il11l111II11IIl(var23, var24);
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   private int l1II1ll1lIlllIl11IIl11l11lIlI() {
      int var1 = Math.max(1, Math.min(this.II1I11llI11II1lIlI1Ill11l, this.Il11IIllIl1lII1lIl11ll));
      int var2 = Math.max(var1, Math.max(this.II1I11llI11II1lIlI1Ill11l, this.Il11IIllIl1lII1lIl11ll));
      if (this.I111I1Il11I.nextFloat() < this.lII1ll1l1I1lIlll1) {
         var2 = Math.max(var2, this.I11I1IlI);
      }

      return var1 + this.I111I1Il11I.nextInt(var2 - var1 + 1);
   }

   private int[] II1Il11l111II11IIl(int var1, float[] var2) {
      int var3 = var2.length;
      int[] var4 = new int[var3];
      int var5 = Integer.compare(var1, 0);
      int var6 = Math.abs(var1);
      if (var6 == 0) {
         return var4;
      }

      float var7 = 0.0F;
      int var8 = 0;

      for (int var9 = 0; var9 < var3; var9++) {
         var7 += var2[var9];
         int var10 = var9 == var3 - 1 ? var6 : Math.round(var7 * var6);
         var4[var9] = var10 - var8;
         var8 = var10;
      }

      if (var5 < 0) {
         for (int var11 = 0; var11 < var3; var11++) {
            var4[var11] = -var4[var11];
         }
      }

      this.II1Il11l111II11IIl(var4);
      return var4;
   }

   private void I1l1II1II1Ill11IIIl() {
      this.lII1I11l1lllIIlI1111Il1I = null;
      this.l1l1III1IIlI111II = 0;
      this.I1111ll1Illll1llI1 = this.lI1I1lIIllllll1II1l1Illll();
      this.l1lIlI1l1l1II11l111l1l1II = this.l111l11llII1Il11();
   }

   private void lllll111llI1l1111I11lI1Il1() {
      this.lII1I11l1lllIIlI1111Il1I = null;
      this.l1l1III1IIlI111II = 0;
      this.I1111ll1Illll1llI1 = 0;
      this.l1lIlI1l1l1II11l111l1l1II = this.l111l11llII1Il11();
      this.lI1llllIl1I11IlI1I = true;
      this.llII1Il1l1I = Integer.MIN_VALUE;
   }

   private Rotation IllI1l1l1(Rotation var1, Rotation var2) {
      if (__avt == 23070) {
         if (this.values == null) {
            this.values = new float[]{0.0123967F, 0.053719F, 0.109504F, 0.17562F, 0.21281F, 0.272727F, 0.11157F, 0.0392562F, 0.0103306F, 0.00206612F};
         }

         float var3 = this.values[this.index] * 2.0F;
         this.index++;
         if (this.index >= this.values.length) {
            this.index = 0;
         }

         l1I11III1lllIII1l var4 = new l1I11III1lllIII1l(
            MathHelper.wrapDegrees(var2.I1lIlI1lI11I1lIIII() - var1.I1lIlI1lI11I1lIIII()) * var3, (var2.lIl11l1I1lllI1I1l() - var1.lIl11l1I1lllI1I1l()) * var3
         );
         return var1.II1Il11l111II11IIl(var4);
      } else {
         throw new IllegalStateException();
      }
   }

   private void II1Il11l111II11IIl(int[] var1, int[] var2) {
      for (int var3 = 0; var3 < var1.length; var3++) {
         if (var1[var3] == 0 && var2[var3] == 0 && !this.II1Il11l111II11IIl(var1, var3) && !this.II1Il11l111II11IIl(var2, var3)) {
            this.II1Il11l111II11IIl(Math.abs(this.sum(var1)) >= Math.abs(this.sum(var2)) ? var1 : var2, var3);
         }
      }
   }

   private float I1I1lI111lII1(float var1, float var2) {
      float var3 = var1 - var2;
      return !Float.isFinite(var3) ? var1 : var2 + MathHelper.wrapDegrees(var3);
   }

   private Rotation l1lll11l1l(Rotation var1, Rotation var2) {
      if (this.lII1I11l1lllIIlI1111Il1I != null && !this.lII1I11l1lllIIlI1111Il1I.isDone()) {
         Animation.IllI1l1l1 var3 = this.lII1I11l1lllIIlI1111Il1I.l11I1Il11I11l1I1();
         l1I11III1lllIII1l var4 = var1.CosmeticsConfig(var2);
         int var5 = this.II1Il11l111II11IIl(
            var3.l1l1l1l1l11IIll1I1l1IllIl, var4.l1llI1lI1l1I1lIIl1lIll(), this.lII1I11l1lllIIlI1111Il1I.lIIlIIII11l1II1I11Il1llIIII1
         );
         int var6 = this.II1Il11l111II11IIl(var3.Illlll1IlI1ll11lIl, var4.l1llIlI1Il(), this.lII1I11l1lllIIlI1111Il1I.lIIlIIII11l1II1I11Il1llIIII1);
         Rotation var7 = var1.IlII1lII1lIIIll(
            var5 * this.lII1I11l1lllIIlI1111Il1I.lIIlIIII11l1II1I11Il1llIIII1, var6 * this.lII1I11l1lllIIlI1111Il1I.lIIlIIII11l1II1I11Il1llIIII1
         );
         if (this.lII1I11l1lllIIlI1111Il1I.isDone()) {
            this.I1l1II1II1Ill11IIIl();
         }

         return var7;
      } else {
         this.I1l1II1II1Ill11IIIl();
         return var1;
      }
   }

   private void II1Il11l111II11IIl() {
   }

   public static final class II1Il11l111II11IIl {
      final boolean I11I11IlIl1;
      private static final int __avt = 0;

      private static int __aetherealVaultGate() {
         return 0;
      }

      II1Il11l111II11IIl(boolean var1, boolean var2) {
         this.I11I11IlIl1 = var1 && var2;
      }
   }

   public static final class IllI1l1l1 {
      final int l1l1l1l1l11IIll1I1l1IllIl;
      final int Illlll1IlI1ll11lIl;
      private static final int __avt = 0;

      private static int __aetherealVaultGate() {
         return 0;
      }

      IllI1l1l1(int var1, int var2) {
         this.l1l1l1l1l11IIll1I1l1IllIl = var1;
         this.Illlll1IlI1ll11lIl = var2;
      }
   }

   public static final class l1I1IlllIlI {
      private final int[] lIlIIIIlI1I1II11lIlI1I;
      private final int[] IIIlIllIlll1llll1III;
      private final float lIIlIIII11l1II1I11Il1llIIII1;
      private int index;
      private static final int __avt = 23070;

      boolean isDone() {
         if (__avt == 23070) {
            return this.index >= this.lIlIIIIlI1I1II11lIlI1I.length;
         } else {
            throw new IllegalStateException();
         }
      }

      l1I1IlllIlI(int[] var1, int[] var2, float var3) {
         this.lIlIIIIlI1I1II11lIlI1I = var1;
         this.IIIlIllIlll1llll1III = var2;
         this.lIIlIIII11l1II1I11Il1llIIII1 = var3;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      Animation.IllI1l1l1 l11I1Il11I11l1I1() {
         if (__avt == 23070) {
            Animation.IllI1l1l1 var1 = new Animation.IllI1l1l1(
               this.lIlIIIIlI1I1II11lIlI1I[this.index], this.IIIlIllIlll1llll1III[this.index]
            );
            this.index++;
            return var1;
         } else {
            throw new IllegalStateException();
         }
      }
   }
}
