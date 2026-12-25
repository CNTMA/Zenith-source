package org.zenith.base.rotation.mods;

import java.lang.runtime.ObjectMethods;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import org.zenith.I1I111ll;
import org.zenith.I1l1I1II1ll1ll1111;
import org.zenith.Rotation;
import org.zenith.l1I11III1lllIII1l;

public final class I1I1lI111lII1 extends I1l1I1II1ll1ll1111 {
   private static final float I1llIllI1lll = 1.0E-4F;
   private static final float ll1lIllll111I1lIIl1lIl = 0.001F;
   private static final float lll1ll1l = 1.75F;
   private static final float II1l1Ill1III1I1l11Il11I = 1.25F;
   private static final float lIlll1llI1l11I1ll11llIll111I = 0.4F;
   private static final float l1ll11lIl = 0.75F;
   private static final float IIIIIl1I1l1Il1ll11 = 2.5F;
   private static final float Il1IIIllIIll111I1llIl11Il = 1.75F;
   private Rotation lllIll11l1I11Il1II11II1I11;
   private float Il1lII1I1l1ll1IlIllllll1Il1ll1;
   private float lII1I11lI;
   private int IlIIllllllIlII1IIllIlIIllIl = Integer.MIN_VALUE;
   private int l1llII1IIl1I1lIll1 = Integer.MIN_VALUE;
   private static final int __avt = 23070;

   private float I1l11IIlIIIll1l1lI1II(float var1, float var2, float var3) {
      boolean var4 = (var3 - var1) * (var3 - var2) < 0.0F;
      return var4 ? var3 : var2;
   }

   public I1I1lI111lII1.II1Il11l111II11IIl II1Il11l111II11IIl(Rotation var1, Vec3d var2, Box var3, float var4, boolean var5) {
      if (__avt == 23070) {
         l1I11III1lllIII1l var6 = this.II1Il11l111II11IIl(var1, var2, var3);
         if (var6 == null) {
            return new I1I1lI111lII1.II1Il11l111II11IIl(var1, false, false, false);
         } else {
            float var7 = var6.l1llI1lI1l1I1lIIl1lIll() * 1.1F;
            float var8 = var6.l1llIlI1Il();
            boolean var9 = Math.abs(var7) <= 1.0E-4F && Math.abs(var8) <= 1.0E-4F;
            float var10 = Float.isFinite(var4) ? Math.max(0.0F, var4) : 0.0F;
            boolean var11 = Math.abs(var7) <= var10 && Math.abs(var8) <= var10;
            if (!var9 && (var11 || var5)) {
               Rotation var12 = var1.IlII1lII1lIIIll(this.lI1IlIl1I11II111l11l(var7, var10), this.lI1IlIl1I11II111l11l(var8, var10));
               return new I1I1lI111lII1.II1Il11l111II11IIl(var12, true, false, var11);
            } else {
               return new I1I1lI111lII1.II1Il11l111II11IIl(var1, true, var9, var11);
            }
         }
      } else {
         throw new IllegalStateException();
      }
   }

   public void l11llI111I1Il() {
      this.lllIll11l1I11Il1II11II1I11 = null;
      this.Il1lII1I1l1ll1IlIllllll1Il1ll1 = 0.0F;
      this.lII1I11lI = 0.0F;
      this.IlIIllllllIlII1IIllIlIIllIl = Integer.MIN_VALUE;
      this.l1llII1IIl1I1lIll1 = Integer.MIN_VALUE;
   }

   private float IIIlll111l111(float var1, float var2) {
      return var1 > 0.0F ? var1 : Math.min(var2, 0.0F);
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private l1I11III1lllIII1l II1Il11l111II11IIl(Rotation var1, Vec3d var2, Box var3) {
      Vec3d var4 = var3.getCenter();
      return var1.CosmeticsConfig(this.II1Il11l111II11IIl(var2, var4));
   }

   private boolean I1I1lI111lII1() {
      return false;
   }

   private float I1I1lI111lII1(float var1, float var2) {
      float var3 = var1 - var2;
      return !Float.isFinite(var3) ? var1 : var2 + MathHelper.wrapDegrees(var3);
   }

   private float II1Il11l111II11IIl(float var1, float var2, float var3, boolean var4) {
      if (Math.abs(var3) <= 0.001F) {
         return var1;
      }

      float var5 = var2 - var1;
      if (Math.abs(var5) <= 1.0E-4F) {
         return var2;
      }

      boolean var6 = Math.signum(var3) == Math.signum(var5);
      float var7 = var6 ? (var4 ? 1.25F : 1.75F) : (var4 ? 0.75F : 0.4F);
      float var8 = 100.0F;
      float var9 = MathHelper.clamp(var3 * (var7 - 1.0F), -var8, var8);
      return this.I1l11IIlIIIll1l1lI1II(var1, var1 + var9, var2);
   }

   private float lI1IlIl1I11II111l11l(float var1, float var2) {
      return MathHelper.clamp(var1, -var2, var2);
   }

   private Rotation II1Il11l111II11IIl(Vec3d var1, Vec3d var2) {
      return I1I111ll.IIIl1llll1lIIlI1lIlII1l1lI1III(var2.subtract(var1));
   }

   public I1I1lI111lII1.II1Il11l111II11IIl II1Il11l111II11IIl(
      Rotation var1, Rotation var2, Vec3d var3, Box var4, float var5, int var6, int var7
   ) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      l1I11III1lllIII1l var8 = this.II1Il11l111II11IIl(var1, var3, var4);
      if (var8 == null) {
         this.l11llI111I1Il();
         return new I1I1lI111lII1.II1Il11l111II11IIl(var1, false, false, false);
      }

      float var9 = Float.isFinite(var5) ? Math.max(0.0F, var5) : 0.0F;
      float var10 = this.lI1IlIl1I11II111l11l(var8.l1llI1lI1l1I1lIIl1lIll() * 1.1F, var9);
      float var11 = this.lI1IlIl1I11II111l11l(var8.l1llIlI1Il(), var9);
      boolean var12 = Math.abs(var8.l1llI1lI1l1I1lIIl1lIll() * 1.1F) <= var9 && Math.abs(var8.l1llIlI1Il()) <= var9;
      boolean var13 = this.IlIIllllllIlII1IIllIlIIllIl == var6
         && (this.l1llII1IIl1I1lIll1 == var7 || this.l1llII1IIl1I1lIll1 == var7 - 1)
         && this.lllIll11l1I11Il1II11II1I11 != null;
      if (!var13) {
         this.l1I1IlllIlI(var1, var2, var9);
      }

      l1I11III1lllIII1l var14 = this.lllIll11l1I11Il1II11II1I11.CosmeticsConfig(var1);
      this.Il1lII1I1l1ll1IlIllllll1Il1ll1 = this.II1Il11l111II11IIl(this.Il1lII1I1l1ll1IlIllllll1Il1ll1, var10, var14.l1llI1lI1l1I1lIIl1lIll(), false);
      this.lII1I11lI = 0.0F;
      this.Il1lII1I1l1ll1IlIllllll1Il1ll1 = this.lI1IlIl1I11II111l11l(this.Il1lII1I1l1ll1IlIllllll1Il1ll1, var9);
      this.lII1I11lI = this.lI1IlIl1I11II111l11l(this.lII1I11lI, var9);
      Rotation var15 = var1.IlII1lII1lIIIll(this.Il1lII1I1l1ll1IlIllllll1Il1ll1, this.lII1I11lI);
      l1I11III1lllIII1l var16 = this.II1Il11l111II11IIl(var15, var3, var4);
      boolean var17 = var16 != null && Math.abs(var16.l1llI1lI1l1I1lIIl1lIll()) <= 1.0E-4F && Math.abs(var16.l1llIlI1Il()) <= 1.0E-4F;
      this.lllIll11l1I11Il1II11II1I11 = var1;
      this.IlIIllllllIlII1IIllIlIIllIl = var6;
      this.l1llII1IIl1I1lIll1 = var7;
      return new I1I1lI111lII1.II1Il11l111II11IIl(var15, true, var17, var12);
   }

   private void l1I1IlllIlI(Rotation var1, Rotation var2, float var3) {
      l1I11III1lllIII1l var4 = var1.CosmeticsConfig(var2);
      if (Float.isFinite(var4.l1llI1lI1l1I1lIIl1lIll())
         && Float.isFinite(var4.l1llIlI1Il())
         && Math.abs(var4.l1llI1lI1l1I1lIIl1lIll()) <= var3
         && Math.abs(var4.l1llIlI1Il()) <= var3) {
         this.Il1lII1I1l1ll1IlIllllll1Il1ll1 = var4.l1llI1lI1l1I1lIIl1lIll();
         this.lII1I11lI = var4.l1llIlI1Il();
      } else {
         this.Il1lII1I1l1ll1IlIllllll1Il1ll1 = 0.0F;
         this.lII1I11lI = 0.0F;
      }

      this.lllIll11l1I11Il1II11II1I11 = var1;
   }

   public static final class II1Il11l111II11IIl {
      private final Rotation I1l1lllIlI1l1III;
      private final boolean l1lIllIIllI;
      private final boolean II11I1Il11Il111l11I1II11I;
      private final boolean Ill11lllIIlI1111I;
      private static final int __avt = 23070;

      public II1Il11l111II11IIl(Rotation var1, boolean var2, boolean var3, boolean var4) {
         this.I1l1lllIlI1l1III = var1;
         this.l1lIllIIllI = var2;
         this.II11I1Il11Il111l11I1II11I = var3;
         this.Ill11lllIIlI1111I = var4;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      @Override
      public final String toString() {
         return "II1Il11l111II11IIl[" + "rotation=" + this.I1l1lllIlI1l1III + ", " + "valid=" + this.l1lIllIIllI + ", " + "targetReached=" + this.II11I1Il11Il111l11I1II11I + ", " + "withinMaxAngle=" + this.Ill11lllIIlI1111I + "]";
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.I1l1lllIlI1l1III, this.l1lIllIIllI, this.II11I1Il11Il111l11I1II11I, this.Ill11lllIIlI1111I);
      }

      public boolean l11lIll1IlIII1II1I1I11lIII() {
         return this.II11I1Il11Il111l11I1II11I;
      }

      public boolean l1I1lIIIl1l1IlIIII11() {
         return this.Ill11lllIIlI1111I;
      }

      public Rotation rotation() {
         return this.I1l1lllIlI1l1III;
      }

      public boolean llllll1I1II1ll11I11l1l() {
         return this.l1lIllIIllI;
      }
   }
}
