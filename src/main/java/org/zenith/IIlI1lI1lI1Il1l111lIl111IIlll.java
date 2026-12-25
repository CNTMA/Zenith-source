package org.zenith;

import java.util.concurrent.ThreadLocalRandom;
import lombok.Generated;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

public final class IIlI1lI1lI1Il1l111lIl111IIlll implements Globals {
   private static final IIlI1lI1lI1Il1l111lIl111IIlll.II1Il11l111II11IIl zJ = new IIlI1lI1lI1Il1l111lIl111IIlll.II1Il11l111II11IIl();
   private static final int __avt = __aetherealVaultGate();

   private static void l1I1IlllIlI(IIlI1lI1lI1Il1l111lIl111IIlll.II1Il11l111II11IIl var0) {
      if (var0.zP-- <= 0) {
         var0.zP = CosmeticsConfig(3, 9);
         var0.I111I1llI1I1l1lIIl1 = I1Il11IlI(0.86F, 1.18F);
         var0.smoothScale = I1Il11IlI(0.82F, 1.08F);
         var0.zL = l11llIlIl1(0.18F);
         var0.zM = l11llIlIl1(0.11F);
      }
   }

   public static Rotation II1Il11l111II11IIl(
      IIlI1lI1lI1Il1l111lIl111IIlll.II1Il11l111II11IIl var0, Rotation var1, Rotation var2, float var3, float var4, float var5
   ) {
      IIlI1lI1lI1Il1l111lIl111IIlll.II1Il11l111II11IIl var6 = var0 == null ? zJ : var0;
      l1I1IlllIlI(var6);
      float var7 = MathHelper.wrapDegrees(var2.I1lIlI1lI11I1lIIII() - var1.I1lIlI1lI11I1lIIII());
      float var8 = var2.lIl11l1I1lllI1I1l() - var1.lIl11l1I1lllI1I1l();
      float var9 = (float)Math.hypot(var7, var8);
      float var10 = MathHelper.clamp(var9 / 12.0F, 0.0F, 1.0F);
      float var11 = MathHelper.clamp(var9 / 45.0F, 0.18F, 1.0F);
      II1Il11l111II11IIl(var6, var10);
      float var12 = MathHelper.clamp(var5 * var6.smoothScale, 0.08F, 0.95F);
      float var13 = I1lIl1lIIl1l111lllIlIIlIIlI1(var7, var3 * var6.I111I1llI1I1l1lIIl1, var12, var11);
      float var14 = I1lIl1lIIl1l111lllIlIIlIIlI1(var8, var4 * var6.I111I1llI1I1l1lIIl1, var12, var11);
      float var15 = l11IllI1I11(var7, var6.zL + var6.zN, var10);
      float var16 = l11IllI1I11(var8, var6.zM + var6.zO, var10);
      float var17 = MathHelper.clamp(var7 + var15, -var13, var13);
      float var18 = MathHelper.clamp(var8 + var16, -var14, var14);
      var6.llllI1ll111I1l1lI1Ill11 = MathHelper.lerp(var12, var6.llllI1ll111I1l1lI1Ill11, var17);
      var6.l111l1l1llIl1ll1lIl111111l = MathHelper.lerp(var12, var6.l111l1l1llIl1ll1lIl111111l, var18);
      var6.llllI1ll111I1l1lI1Ill11 = ItemFilter(var6.llllI1ll111I1l1lI1Ill11, var7, var9);
      var6.l111l1l1llIl1ll1lIl111111l = ItemFilter(var6.l111l1l1llIl1ll1lIl111111l, var8, var9);
      Rotation var19 = var1.IlII1lII1lIIIll(var6.llllI1ll111I1l1lI1Ill11, var6.l111l1l1llIl1ll1lIl111111l);
      return var19.Ill1lI1III11I111IlIIl(var1);
   }

   public static void IlII1lII1lIIIll(Rotation var0) {
      if (GC.player != null && var0 != null) {
         GC.player.setYaw(var0.I1lIlI1lI11I1lIIII());
         GC.player.setPitch(var0.lIl11l1I1lllI1I1l());
      }
   }

   private static float l11IllI1I11(float var0, float var1, float var2) {
      float var3 = Math.signum(var0);
      float var4 = 0.0F;
      if (Math.abs(var0) > 8.0F) {
         var4 = MathHelper.clamp(var0 * I1Il11IlI(0.01F, 0.035F), -1.15F, 1.15F);
      }

      return var4 + var1 * var2 + var3 * I1Il11IlI(0.0F, 0.018F) * var2;
   }

   private static void II1Il11l111II11IIl(IIlI1lI1lI1Il1l111lIl111IIlll.II1Il11l111II11IIl var0, float var1) {
      float var2 = 0.025F + var1 * 0.08F;
      var0.zN = MathHelper.lerp(0.22F, var0.zN, l11llIlIl1(var2));
      var0.zO = MathHelper.lerp(0.22F, var0.zO, l11llIlIl1(var2 * 0.65F));
   }

   public static Rotation II1Il11l111II11IIl(
      IIlI1lI1lI1Il1l111lIl111IIlll.II1Il11l111II11IIl var0, Rotation var1, float var2, float var3, float var4
   ) {
      IIlI1lI1lI1Il1l111lIl111IIlll.II1Il11l111II11IIl var5 = var0 == null ? zJ : var0;
      Rotation var6 = var5.zK == null ? I1I111ll.IIlI1I1IIl1IllllllI1IIIl() : var5.zK;
      Rotation var7 = II1Il11l111II11IIl(var5, var6, var1, var2, var3, var4);
      return var1;
   }

   private static float I1lIl1lIIl1l111lllIlIIlIIlI1(float var0, float var1, float var2, float var3) {
      float var4 = Math.abs(var0);
      float var5 = Math.max(0.1F, var1);
      float var6 = MathHelper.clamp(var4 / 35.0F, 0.22F, 1.0F);
      float var7 = 0.72F + var3 * I1Il11IlI(0.22F, 0.38F);
      return Math.max(Rotation.IllI11l1III(), var5 * var6 * var2 * var7);
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private static float ItemFilter(float var0, float var1, float var2) {
      return !(var2 > 2.0F) && Math.signum(var0) != Math.signum(var1) ? var0 * I1Il11IlI(0.35F, 0.7F) : var0;
   }

   public static Rotation II1Il11l111II11IIl(Rotation var0, float var1, float var2, float var3) {
      return II1Il11l111II11IIl(zJ, var0, var1, var2, var3);
   }

   private static float l11llIlIl1(float var0) {
      return I1Il11IlI(-var0, var0);
   }

   public static Rotation llI1l111111I1lll1IIl11lllIIl1(Vec3d var0) {
      if (__avt == 23070) {
         return II1Il11l111II11IIl(zJ, var0);
      } else {
         throw new IllegalStateException();
      }
   }

   @Generated
   private IIlI1lI1lI1Il1l111lIl111IIlll() {
      throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
   }

   public static Rotation lllI1IIllI1II1(Rotation var0) {
      return II1Il11l111II11IIl(zJ, var0);
   }

   public static void reset() {
      II1Il11l111II11IIl(zJ);
   }

   public static Rotation II1Il11l111II11IIl(IIlI1lI1lI1Il1l111lIl111IIlll.II1Il11l111II11IIl var0, Rotation var1) {
      return II1Il11l111II11IIl(var0, var1, 34.0F, 18.0F, 0.55F);
   }

   private static int CosmeticsConfig(int var0, int var1) {
      return ThreadLocalRandom.current().nextInt(var0, var1 + 1);
   }

   public static Rotation II1Il11l111II11IIl(IIlI1lI1lI1Il1l111lIl111IIlll.II1Il11l111II11IIl var0, Vec3d var1) {
      if (__avt == 23070) {
         return II1Il11l111II11IIl(var0, I1I111ll.lI1lIIlIIll1(var1));
      } else {
         throw new IllegalStateException();
      }
   }

   public static void II1Il11l111II11IIl(IIlI1lI1lI1Il1l111lIl111IIlll.II1Il11l111II11IIl var0) {
      IIlI1lI1lI1Il1l111lIl111IIlll.II1Il11l111II11IIl var1 = var0 == null ? zJ : var0;
      var1.reset();
   }

   private static float I1Il11IlI(float var0, float var1) {
      return (float)ThreadLocalRandom.current().nextDouble(var0, var1);
   }

   public static Rotation II1Il11l111II11IIl(Rotation var0, Rotation var1, float var2, float var3, float var4) {
      return II1Il11l111II11IIl(zJ, var0, var1, var2, var3, var4);
   }

   public static final class II1Il11l111II11IIl {
      private Rotation zK;
      private float llllI1ll111I1l1lI1Ill11;
      private float l111l1l1llIl1ll1lIl111111l;
      private float I111I1llI1I1l1lIIl1 = 1.0F;
      private float smoothScale = 1.0F;
      private float zL;
      private float zM;
      private float zN;
      private float zO;
      private int zP;
      private static final int __avt = 23070;

      private static int __aetherealVaultGate() {
         return 23070;
      }

      private void reset() {
         if (__avt == 23070) {
            this.zK = null;
            this.llllI1ll111I1l1lI1Ill11 = 0.0F;
            this.l111l1l1llIl1ll1lIl111111l = 0.0F;
            this.I111I1llI1I1l1lIIl1 = 1.0F;
            this.smoothScale = 1.0F;
            this.zL = 0.0F;
            this.zM = 0.0F;
            this.zN = 0.0F;
            this.zO = 0.0F;
            this.zP = 0;
         } else {
            throw new IllegalStateException();
         }
      }
   }
}
