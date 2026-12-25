package org.zenith.base.rotation.mods;

import java.security.SecureRandom;
import java.util.Optional;
import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import org.zenith.I1l1I1II1ll1ll1111;
import org.zenith.Rotation;
import org.zenith.l1I11III1lllIII1l;
import org.zenith.lIIII11lIIl1;
import org.zenith.client.modules.impl.combat.Aura;

public class l1IIl11lI extends I1l1I1II1ll1ll1111 {
   private Random random = new Random();
   private boolean llIl1Illlll1IIll;
   private boolean I1IIllIIIll111III1IllIIl1I1Ill;
   private float ll1lI1IIllIlIl = 1.0F;
   private long lIllllllIIl1IIIIIll1lIl1l;
   private int IlIIl11II11l1;
   private l1IIl11lI.IllI1l1l1 lIllI1I1I1l = new l1IIl11lI.IllI1l1l1();
   private float lI1lIIl1ll1I1I1lII111IIIIll1I = 1.0F;
   private long I1lIllII1lllI1l1II11I11 = System.currentTimeMillis();
   private long lIl11Ill1111111l1llII11lllI = System.currentTimeMillis();
   private int IIl1Il1llI11l11I = Integer.MIN_VALUE;
   private boolean I1IIIlIIl1IllIlll1lIlllIII1I1;
   private boolean l11l11lIlII1l;
   private int Il1lIIIl1IlI = Integer.MIN_VALUE;
   private float IllIIl111lllIIIll1IIl11I1I1;
   private float Ill1IlllIIIl1Ill1l1l1;
   private float I1IIIlII11;
   private float ll1llI1l1;
   private float I11IlIlIlIllI11lIIlll;
   private float Il11IIlllIIII11ll1lI1I1II;
   private float II1IIIIIII1lIlIl1;
   private float lIlI1Il11lIl;
   private double ll1l1II1II1Il;
   private double lI1IlI1I111;
   private double IIIlll1lIl1l1I1II1l1l1Il1I;
   private float ll11l1ll1;
   private float I1I11IIlIl;
   private long I11l1IlI11l1llIll1llIl1IlI;
   private int l1l1lll1111Il1lI11l1Ill;
   private boolean l11I1I11llI;
   private int llIIII1llIIIlll1;
   private int III1lII1lIllI1IlIIlIIIIIll;
   private int lIII11ll;
   private float lII1l1I1IlIlll1ll1l1I;
   private float Ill1I111II1I11I1lI1111lII1;
   private float IlI1I1IIIl111l1I11I;
   private SecureRandom II1l111II1Il11II111llllIl1 = new SecureRandom();
   private boolean I1llIIIII11llIIl;
   private float II1ll1II1l11lI;
   private float llI1lIIIlII111I11l1lIIl11;
   private float l11I1I1ll1Illll1I1l1111l1II;
   private int lI1I1l1IlIlIIIIlIIllIIII = Integer.MIN_VALUE;
   private int ll1ll1l11IlIlIlIIIl = Integer.MIN_VALUE;
   private long lIlIlIIlll1IlIlI1II11llI1111;
   private long I1llIllI1IIlI1l11IIlI1llIIlI;
   private long l1lIIIllIlI1lI11I1IIIl111I;
   private float Il11I11IIIl11l1I1;
   private float llllI11l1lI1IlIIllI11I;
   private float I11llIllllIlI1Ill1lI1IlIl1l = 1.0F;
   private float I11I1111lIlllI1111ll11I = 1.0F;
   private float IIIllIll11Ill1I1l;
   private float IlI1IIII111I1I1IlllII11111I;
   private int lI1lI11Ill = Integer.MIN_VALUE;
   private Vec3d I11llllIII1lIllIl1Il11 = Vec3d.ZERO;
   private long lll1I1l1l111ll;
   private float ll1IIIllIlI1ll;
   private float lIlIIIIIl1;
   private int I1lI111IIlIl = Integer.MIN_VALUE;
   private Vec3d IIIII1I1II1llII = Vec3d.ZERO;
   private long I11lI1l1llIIlIIIl1ll;
   private float lI11lI11I111I;
   private float Ill1II1lI1Il11IIIIIl1I1lllI;
   private int llll11IIII = 1;
   private int ll1IllllIl111lI1l1II1IlIII = Integer.MIN_VALUE;
   private long l11IIllIIl1l;
   private long I11111lI1IlIllll11l11l11I11I;
   private long lI1llI1llll111IIIIlll1;
   private Rotation ll111lI1III11 = Rotation.zT;
   private Rotation I1ll11Ill1l = Rotation.zT;
   private float I11I11111lIl1;
   private int Il1lIl1lIIlllIlIl11 = Integer.MIN_VALUE;
   private Rotation II1l1l1lI1111 = Rotation.zT;
   private boolean l1lIIIlIllIlII1IIIlII1l1l1;
   private float I1lII1l11l1lII1l1lIIl11111I11;
   private int IIllII1lII1l11IIlI1111 = Integer.MIN_VALUE;
   private float lI111ll1llIIlI11lllI;
   private float lI1llIlllIIlIl1II;
   private float lI1IlIIIII1Il1lI11IIllllI;
   private float I111I1l1I1lI111;
   private int lI1l1111III1Il11IIIIl = Integer.MIN_VALUE;
   private int llI1llII11lI1IllllllIIl1;
   private int l11IlIIIlIlIl1llIIl1lll1l1I;
   private float lll11lIll1I1I;
   private float lll1l1l1lI1II1l1l1;
   private int I1lIIIlI1l1l1l1Il1 = Integer.MIN_VALUE;
   private long lIlII1IIIII11Il1Il1111III;
   private float Il1II1lI11lIl1lI1lllIIl1;
   private float IlII1l1I11l1II11l1Il11;
   private int l1IIIl1I1I1lI111lI = Integer.MIN_VALUE;
   private float IlIIl11l11111Ill11l;
   private float llI111IIIIlI1;
   private float III1ll1llI;
   private float l1IlIll1lllIIl1IllII;
   private float Il1llI1lIl11l1III;
   private float III11II1I1II11lIlI1lIl111I1IIl;
   private float lll1IllI1Il1lI1IIIIl1;
   private float l1ll111lIlII;
   private double lll1IlI1lllIl1I111l1l1IIII;
   private double llII1IlI1lIII111lIl11ll;
   private double I11IlIl1111l11I1II11lIl11I11l;
   private float IIllII1lII1l1lI11lIl1ll;
   private float l1lllII1lll1l1lI1;
   private long Il1II1IlII1I1II;
   private int I11lIIlIl;
   private boolean llIllIl11lIllIl1lI1;
   private int ll1lI1llI1l;
   private int lIl1IIlIIIl11IIl;
   private int I11l1IIl1I1lI1I;
   private float ll11l11Ill1lI1III1;
   private l1IIl11lI.l1I1IlllIlI[] llIIlI11lI = new l1IIl11lI.l1I1IlllIlI[12];
   private l1IIl11lI.II1Il11l111II11IIl[] I1111Il1I1I1ll1l11lIIIlII1Il = new l1IIl11lI.II1Il11l111II11IIl[10];
   int llI1IlI1I1II1I111l1I = 0;
   private static final int __avt = 23070;

   private void II1Il11l111II11IIl(l1IIl11lI.II1Il11l111II11IIl var1, int var2, LivingEntity var3, Rotation var4) {
      var1.lI11llllI11l11IlI1ll1111l = var3.getId();
      var1.l1lIlI1l1l1II11l111l1l1II = this.random.nextFloat() < 0.7F ? this.random.nextInt(3) : 3 + this.random.nextInt(4);
      var1.IIIl1II1I1I1I = 0;
      var1.I11l1l1lIlIll1l = 0;
      var1.lll1lIl1I1II11llllIl1llllllI = 0;
      var1.Il11IIlll1111Il1 = 0;
      var1.l11lll1lllI1l1I = 0;
      var1.lIlIllIIlII11l1ll1 = this.random.nextFloat() < 0.28F ? 0 : (this.random.nextFloat() < 0.78F ? 1 : 2);
      var1.llllI1ll111I1l1lI1Ill11 = var1.l111l1l1llIl1ll1lIl111111l = 0.0F;
      var1.ll1l1II1Illl = var1.IIIl1IIll = 0.0F;
      var1.I1II1l1l1ll1I1II1l = var1.lIll111I1111l1IlII1llIII = 0.0F;
      var1.lIII111lllI1lI = 0.52F;
      var1.IlIlI1III1I1I11Il1l111 = 0.48F;
      var1.ll11lIIlII = var4;
      var1.IIlllIIIlI1l = var4;
      var1.lI1II11lIlI = Vec3d.ZERO;
      var1.l11lll11I1llIl = false;
      var1.Il1IlIIl1lI111lll1l1IlIll = false;
      var1.IlII11I1lI1Ill1Ill1l1l = var2 != 4;
      var1.l11l11IIllIl11 = var2 != 4;
      var1.I11IlllIIlII1Il1I1I1II1lIIl = 0;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private Rotation l1IIl11lI(LivingEntity var1) {
      Vec3d var2 = this.lIIIlI1III1(var1);
      if (GC.player.getEyePos().distanceTo(var1.getEyePos()) > 3.0) {
         var2 = var1.getEntityPos().add(0.0, var1.getEyeHeight(var1.getPose()), 0.0);
      }

      return this.l1IIl11lI(var2);
   }

   private Vec3d II1Il11l111II11IIl(int var1, LivingEntity var2, l1IIl11lI.II1Il11l111II11IIl var3) {
      float var4;
      float var5;
      switch (var1) {
         case 0:
            var4 = this.l1I1IIl111Il1l1l(0.28F, 0.76F);
            var5 = this.l1I1IIl111Il1l1l(0.25F, 0.7F);
            break;
         case 1:
            var4 = MathHelper.clamp(0.52F + (float)this.random.nextGaussian() * 0.17F, 0.05F, 0.98F);
            var5 = MathHelper.clamp(0.48F + (float)this.random.nextGaussian() * 0.15F, 0.05F, 0.95F);
            break;
         case 2:
            var4 = this.l1I1IIl111Il1l1l(0.12F, 0.92F);
            var5 = this.l1I1IIl111Il1l1l(0.18F, 0.82F);
            break;
         case 3:
            var4 = MathHelper.clamp(var3.lIII111lllI1lI + this.l1I1IIl111Il1l1l(-0.1F, 0.1F), 0.12F, 0.9F);
            var5 = MathHelper.clamp(var3.IlIlI1III1I1I11Il1l111 + this.l1I1IIl111Il1l1l(-0.08F, 0.08F), 0.12F, 0.86F);
            break;
         case 4:
            var4 = this.l1I1IIl111Il1l1l(0.18F, 0.86F);
            var5 = this.l1I1IIl111Il1l1l(0.16F, 0.8F);
            break;
         case 5:
            var4 = this.l1I1IIl111Il1l1l(0.03F, 0.99F);
            var5 = this.l1I1IIl111Il1l1l(0.05F, 0.95F);
            break;
         case 6:
            var4 = var3.lIII111lllI1lI < 0.5F ? this.l1I1IIl111Il1l1l(0.5F, 0.88F) : this.l1I1IIl111Il1l1l(0.15F, 0.5F);
            var5 = this.l1I1IIl111Il1l1l(0.22F, 0.78F);
            break;
         case 7:
            var4 = MathHelper.clamp(0.52F + (float)this.random.nextGaussian() * 0.22F, 0.04F, 0.98F);
            var5 = MathHelper.clamp(0.48F + (float)this.random.nextGaussian() * 0.19F, 0.04F, 0.95F);
            break;
         case 8:
            Vec3d var8 = this.lIIIlI1III1(var2);
            Box var7 = var2.getBoundingBox();
            var4 = (float)MathHelper.clamp((var8.x - var7.minX) / Math.max(var7.getLengthX(), 1.0E-5), 0.08, 0.94);
            var5 = (float)MathHelper.clamp((var8.y - var7.minY) / Math.max(var7.getLengthY(), 1.0E-5), 0.08, 0.92);
            break;
         default:
            float var6 = var3.lIlIllIIlII11l1ll1 == 0 ? 0.22F : (var3.lIlIllIIlII11l1ll1 == 1 ? 0.34F : 0.46F);
            var4 = MathHelper.clamp(0.52F + this.l1I1IIl111Il1l1l(-var6, var6), 0.03F, 0.99F);
            var5 = MathHelper.clamp(0.48F + this.l1I1IIl111Il1l1l(-var6 * 0.86F, var6 * 0.86F), 0.04F, 0.95F);
      }

      var3.lIII111lllI1lI = var4;
      var3.IlIlI1III1I1I11Il1l111 = var5;
      return this.II1Il11l111II11IIl(var2, var4, var5, this.l1I1IIl111Il1l1l(0.22F, 0.78F));
   }

   private Rotation IIIlll111l111(LivingEntity var1, Rotation var2) {
      Rotation var3 = this.l1IIl11lI(this.II1Il11l111II11IIl(var1, 0.56, 0.04));
      if (this.Il1lIl1lIIlllIlIl11 != var1.getId()) {
         this.Il1lIl1lIIlllIlIl11 = var1.getId();
         this.II1Il11l111II11IIl(var2, var3);
      }

      Rotation var4 = this.l1lIIIlIllIlII1IIIlII1l1l1 ? var3 : this.II1l1l1lI1111;
      l1I11III1lllIII1l var5 = var2.CosmeticsConfig(var4);
      float var6 = var5.lll1lI1llll1IIllIIIII1lll();
      if (!this.l1lIIIlIllIlII1IIIlII1l1l1 && var6 < 1.2F) {
         this.l1lIIIlIllIlII1IIIlII1l1l1 = true;
         var4 = var3;
         var5 = var2.CosmeticsConfig(var4);
         this.I1lII1l11l1lII1l1lIIl11111I11 *= 0.48F;
      } else if (this.l1lIIIlIllIlII1IIIlII1l1l1 && var2.IIIl1lIl1I1111llIlI1IIlIlI(var3) > 12.0F) {
         this.II1Il11l111II11IIl(var2, var3);
         var4 = this.II1l1l1lI1111;
         var5 = var2.CosmeticsConfig(var4);
      }

      float var7 = MathHelper.clamp(
         var5.lll1lI1llll1IIllIIIII1lll() * (this.l1lIIIlIllIlII1IIIlII1l1l1 ? 0.18F : 0.32F), 0.18F, this.l1lIIIlIllIlII1IIIlII1l1l1 ? 2.8F : 8.5F
      );
      this.I1lII1l11l1lII1l1lIIl11111I11 = this.I1lII1l11l1lII1l1lIIl11111I11 + MathHelper.clamp(var7 - this.I1lII1l11l1lII1l1lIIl11111I11, -0.65F, 0.85F);
      float var8 = Math.max(var5.lll1lI1llll1IIllIIIII1lll(), 1.0E-4F);
      float var9 = var5.l1llI1lI1l1I1lIIl1lIll() / var8 * Math.min(var8, this.I1lII1l11l1lII1l1lIIl11111I11);
      float var10 = var5.l1llIlI1Il() / var8 * Math.min(var8, this.I1lII1l11l1lII1l1lIIl11111I11 * 0.72F);
      return this.II1Il11l111II11IIl(var2, var2.I1lIlI1lI11I1lIIII() + var9, var2.lIl11l1I1lllI1I1l() + var10);
   }

   private int Il1lI1l1I1II1I1IIIllI(int var1) {
      if (var1 == 3) {
         return 4 + this.random.nextInt(9);
      } else {
         return var1 == 5 ? 6 + this.random.nextInt(24) : 8 + this.random.nextInt(22);
      }
   }

   private Rotation l1lll11l1l(LivingEntity var1) {
      return this.l1IIl11lI(var1.getBoundingBox().getCenter());
   }

   private Rotation II1Il11l111II11IIl(int var1, LivingEntity var2, Rotation var3) {
      l1IIl11lI.l1I1IlllIlI var4 = this.StoreManager(var1);
      long var5 = System.currentTimeMillis();
      if (var4.lI11llllI11l11IlI1ll1111l != var2.getId()) {
         this.II1Il11l111II11IIl(var4, var1, var2, var3, var5);
      }

      if (var5 < var4.Illl1IllIIlI1ll1lIIlI1Ill11I) {
         return var1 % 3 == 0
            ? this.II1Il11l111II11IIl(
               var3, var3.I1lIlI1lI11I1lIIII() + this.l1I1IIl111Il1l1l(-0.035F, 0.035F), var3.lIl11l1I1lllI1I1l() + this.l1I1IIl111Il1l1l(-0.025F, 0.025F)
            )
            : var3;
      }

      if (var5 < var4.IlIlllII1l1Ill1I1Il1ll) {
         var4.llllI1ll111I1l1lI1Ill11 *= 0.35F;
         var4.l111l1l1llIl1ll1lIl111111l *= 0.35F;
         return var3;
      }

      if (var5 >= var4.Ill1III1IIll1l111I1I) {
         var4.IlIlllII1l1Ill1I1Il1ll = var5 + 65L + this.random.nextInt(240);
         var4.Ill1III1IIll1l111I1I = var4.IlIlllII1l1Ill1I1Il1ll + 550L + this.random.nextInt(1900);
         var4.I1lllII11Ill1Il11llIlIll1I1lI = 0;
         return var3;
      }

      if (var5 >= var4.IIlllI || var4.lI1II11lIlI.equals(Vec3d.ZERO)) {
         var4.lI1II11lIlI = this.II1Il11l111II11IIl(var1, var2, var4, var5);
         var4.IIlllI = var5 + this.lI11II1lI11llI1I1lIIl(var1);
      }

      Rotation var7 = this.l1IIl11lI(var4.lI1II11lIlI);
      boolean var8 = lIIII11lIIl1.II1Il11l111II11IIl(16.0, var3, var2);
      if (var8 && var4.I1lllII11Ill1Il11llIlIll1I1lI <= 0) {
         if (var4.IIllll1lll1 == 0L) {
            var4.IIllll1lll1 = var5 + 130L + this.random.nextInt(520);
         }

         if (var5 < var4.IIllll1lll1) {
            var4.llllI1ll111I1l1lI1Ill11 *= 0.45F;
            var4.l111l1l1llIl1ll1lIl111111l *= 0.45F;
            if (var1 != 4 && var1 != 10) {
               return var3;
            }

            return this.II1Il11l111II11IIl(
               var3, var3.I1lIlI1lI11I1lIIII() + var4.I1II1l1l1ll1I1II1l * 0.08F, var3.lIl11l1I1lllI1I1l() + var4.lIll111I1111l1IlII1llIII * 0.06F
            );
         }

         var4.I1lllII11Ill1Il11llIlIll1I1lI = 1 + this.random.nextInt(var1 % 4 == 0 ? 3 : 2);
         var4.IIllll1lll1 = var5 + 180L + this.random.nextInt(650);
      } else if (!var8) {
         var4.IIllll1lll1 = 0L;
         var4.I1lllII11Ill1Il11llIlIll1I1lI = Math.max(var4.I1lllII11Ill1Il11llIlIll1I1lI, 1);
      }

      Rotation var9 = this.II1Il11l111II11IIl(var1, var2, var3, var7, var4, var5);
      if (var4.I1lllII11Ill1Il11llIlIll1I1lI > 0) {
         var4.I1lllII11Ill1Il11llIlIll1I1lI--;
      }

      return var9;
   }

   private Rotation MojangApi(float var1, float var2, float var3) {
      var2 = MathHelper.clamp(var2, -89.0F, 89.0F);
      var1 -= (var1 - this.II1IIIIIII1lIlIl1) % var3;
      var2 -= (var2 - this.lIlI1Il11lIl) % var3;
      this.II1IIIIIII1lIlIl1 = var1;
      this.lIlI1Il11lIl = var2;
      return new Rotation(var1, var2);
   }

   public Rotation I1I1lI111lII1(float var1, float var2, float var3) {
      return null;
   }

   private Rotation Ill111IlI11l(LivingEntity var1, Rotation var2) {
      Box var3 = this.lIll1Il1lll111l11l1I1llllI(var1);
      Vec3d var4 = GC.player.getEyePos();
      Vec3d var5 = var4.add(var2.Il1I1llIIIlIlIllllllIIIlI1().multiply(999.0));
      Optional var6 = var3.raycast(var4, var5);
      boolean var7 = var6.isPresent() || var3.contains(var4);
      ThreadLocalRandom var8 = ThreadLocalRandom.current();
      if (var7) {
         this.Ill1I111II1I11I1lI1111lII1 = MathHelper.clamp(this.Ill1I111II1I11I1lI1111lII1 - var8.nextFloat(0.005F, 0.02F), 0.0F, 1.0F);
         this.IlI1I1IIIl111l1I11I = MathHelper.clamp(this.IlI1I1IIIl111l1I11I - var8.nextFloat(0.005F, 0.02F), 0.0F, 1.0F);
      } else if (GC.player.isGliding()) {
         this.Ill1I111II1I11I1lI1111lII1 = MathHelper.clamp(this.Ill1I111II1I11I1lI1111lII1 + var8.nextFloat(9.0E-5F, 0.009F), 0.0F, 1.0F);
         this.IlI1I1IIIl111l1I11I = MathHelper.clamp(this.IlI1I1IIIl111l1I11I + var8.nextFloat(9.0E-4F, 0.009F), 0.0F, 1.0F);
      } else if (var1.isInSwimmingPose()) {
         this.Ill1I111II1I11I1lI1111lII1 = MathHelper.clamp(this.Ill1I111II1I11I1lI1111lII1 + var8.nextFloat(9.0E-5F, 0.009F), 0.0F, 1.0F);
         this.IlI1I1IIIl111l1I11I = MathHelper.clamp(this.IlI1I1IIIl111l1I11I + var8.nextFloat(9.0E-5F, 9.0E-4F), 0.0F, 1.0F);
      } else {
         this.Ill1I111II1I11I1lI1111lII1 = MathHelper.clamp(this.Ill1I111II1I11I1lI1111lII1 + var8.nextFloat(9.0E-5F, 0.009F), 0.0F, 1.0F);
         this.IlI1I1IIIl111l1I11I = MathHelper.clamp(this.IlI1I1IIIl111l1I11I + var8.nextFloat(9.0E-4F, 0.009F), 0.0F, 1.0F);
      }

      Rotation var9 = this.l1IIl11lI(var1.getBoundingBox().getCenter());
      l1I11III1lllIII1l var10 = var2.CosmeticsConfig(var9);
      return new Rotation(
         var2.I1lIlI1lI11I1lIIII() + var10.l1llI1lI1l1I1lIIl1lIll() * this.Ill1I111II1I11I1lI1111lII1,
         var2.lIl11l1I1lllI1I1l() + var10.l1llIlI1Il() * this.IlI1I1IIIl111l1I11I
      );
   }

   private float Ill111IlI11l(LivingEntity var1) {
      double var2 = Math.max(GC.player.getEyePos().distanceTo(var1.getBoundingBox().getCenter()), 0.1);
      return (float)Math.toDegrees(Math.atan2(var1.getWidth() * 0.5, var2));
   }

   private Vec3d II1Il11l111II11IIl(Box var1) {
      Vec3d var2 = GC.player.getEyePos();
      double var3 = Math.abs(var2.x - var1.minX) < Math.abs(var2.x - var1.maxX) ? var1.minX : var1.maxX;
      double var5 = Math.abs(var2.z - var1.minZ) < Math.abs(var2.z - var1.maxZ) ? var1.minZ : var1.maxZ;
      return new Vec3d(
         MathHelper.lerp(0.72, var1.getCenter().x, var3),
         var1.minY + var1.getLengthY() * this.l1I1IIl111Il1l1l(0.44F, 0.68F),
         MathHelper.lerp(0.72, var1.getCenter().z, var5)
      );
   }

   private Rotation IllI1l1l1(LivingEntity var1) {
      return this.l1IIl11lI(var1.getEntityPos().add(0.0, var1.getHeight() / 2.0F, 0.0));
   }

   private l1IIl11lI.l1I1IlllIlI StoreManager(int var1) {
      if (this.llIIlI11lI == null || this.llIIlI11lI.length != 12) {
         this.llIIlI11lI = new l1IIl11lI.l1I1IlllIlI[12];
      }

      if (this.llIIlI11lI[var1] == null) {
         this.llIIlI11lI[var1] = new l1IIl11lI.l1I1IlllIlI();
      }

      return this.llIIlI11lI[var1];
   }

   private Rotation lIIl11l111lIIl1ll(Vec3d var1) {
      return Rotation.ItemFilter(var1, GC.player.getEntityPos());
   }

   private l1IIl11lI.II1Il11l111II11IIl l1l1I1I1II1Il1l1lI(int var1) {
      if (this.I1111Il1I1I1ll1l11lIIIlII1Il == null || this.I1111Il1I1I1ll1l11lIIIlII1Il.length != 10) {
         this.I1111Il1I1I1ll1l11lIIIlII1Il = new l1IIl11lI.II1Il11l111II11IIl[10];
      }

      if (this.I1111Il1I1I1ll1l11lIIIlII1Il[var1] == null) {
         this.I1111Il1I1I1ll1l11lIIIlII1Il[var1] = new l1IIl11lI.II1Il11l111II11IIl();
      }

      return this.I1111Il1I1I1ll1l11lIIIlII1Il[var1];
   }

   private Rotation II1Il11l111II11IIl(
      int var1, LivingEntity var2, Rotation var3, Rotation var4, boolean var5, l1IIl11lI.II1Il11l111II11IIl var6
   ) {
      l1I11III1lllIII1l var7 = var3.CosmeticsConfig(var4);
      float var8 = var7.l1llI1lI1l1I1lIIl1lIll();
      float var9 = var7.l1llIlI1Il();
      float var10 = Math.max(Rotation.IllI11l1III(), 1.0E-4F);
      float var11 = MathHelper.clamp((var6.Il11IIlll1111Il1 + 1.0F) / Math.max(var6.lll1lIl1I1II11llllIl1llllllI, 1), 0.0F, 1.0F);
      float var12;
      float var13;
      switch (var1) {
         case 0:
            float var38 = this.FriendPreferences(MathHelper.clamp((float)var6.Il11IIlll1111Il1 / Math.max(var6.lll1lIl1I1II11llllIl1llllllI, 1), 0.0F, 1.0F));
            float var47 = this.FriendPreferences(var11);
            l1I11III1lllIII1l var52 = var6.ll11lIIlII.CosmeticsConfig(var6.IIlllIIIlI1l);
            var12 = var52.l1llI1lI1l1I1lIIl1lIll() * (var47 - var38);
            var13 = var52.l1llIlI1Il() * (var47 - var38);
            var12 = MathHelper.clamp(var12, -19.65F, 19.65F);
            var13 = MathHelper.clamp(var13, -10.5F, 10.5F);
            break;
         case 1:
            float var37 = MathHelper.clamp(var6.Il1lIIIIlI1I1IllI1, 0.18F, 0.84F);
            float var45 = var11 < var37 ? (float)Math.pow(var11 / var37, 1.35) : (float)Math.pow((1.0F - var11) / (1.0F - var37), 0.72);
            var45 = MathHelper.clamp(var45, 0.12F, 1.0F);
            float var51 = Math.max(var6.lll1lIl1I1II11llllIl1llllllI - var6.Il11IIlll1111Il1, 1);
            var12 = var8 / var51 * (0.65F + var45 * 0.72F);
            var13 = var9 / var51 * (0.58F + var45 * 0.68F);
            var12 = MathHelper.clamp(var12, -12.6F, 12.6F);
            var13 = MathHelper.clamp(var13, -7.5F, 7.5F);
            break;
         case 2:
            l1I11III1lllIII1l var36 = var3.CosmeticsConfig(var6.IIlllIIIlI1l);
            float var44 = Math.max(var36.lll1lI1llll1IIllIIIII1lll(), 1.0E-4F);
            float var50 = MathHelper.clamp(var44 * 0.74F, 1.35F, 41.7F);
            var12 = var36.l1llI1lI1l1I1lIIl1lIll() / var44 * Math.min(var44, var50);
            var13 = var36.l1llIlI1Il() / var44 * Math.min(var44, Math.min(var50 * 0.55F, 17.8F));
            if (var6.Il11IIlll1111Il1 > var6.lll1lIl1I1II11llllIl1llllllI * 0.58F) {
               var12 = MathHelper.clamp(var8 * 0.42F, -19.65F, 19.65F);
               var13 = MathHelper.clamp(var9 * 0.36F, -10.5F, 10.5F);
            }
            break;
         case 3:
            float var35 = Math.max(this.Ill111IlI11l(var2), 0.25F);
            if (var5 && var7.lll1lI1llll1IIllIIIII1lll() < var35 * 0.65F) {
               var6.I1II1l1l1ll1I1II1l = var6.I1II1l1l1ll1I1II1l * 0.72F + this.l1I1IIl111Il1l1l(-0.16F, 0.16F);
               var6.lIll111I1111l1IlII1llIII = var6.lIll111I1111l1IlII1llIII * 0.68F + this.l1I1IIl111Il1l1l(-0.11F, 0.11F);
               var12 = var8 * 0.14F + var6.I1II1l1l1ll1I1II1l;
               var13 = var9 * 0.11F + var6.lIll111I1111l1IlII1llIII;
            } else {
               var12 = var8 * 0.38F;
               var13 = var9 * 0.31F;
            }

            var12 = MathHelper.clamp(var12, -15.9F, 15.9F);
            var13 = MathHelper.clamp(var13, -9.9F, 9.9F);
            break;
         case 4:
            if (var6.I11IlllIIlII1Il1I1I1II1lIIl > 0) {
               var6.I11IlllIIlII1Il1I1I1II1lIIl--;
            }

            if (!var6.IlII11I1lI1Ill1Ill1l1l && this.random.nextFloat() < 0.48F) {
               var6.IlII11I1lI1Ill1Ill1l1l = true;
            }

            if (!var6.l11l11IIllIl11 && var6.I11IlllIIlII1Il1I1I1II1lIIl <= 0 && this.random.nextFloat() < 0.42F) {
               var6.l11l11IIllIl11 = true;
            }

            var12 = var6.IlII11I1lI1Ill1Ill1l1l ? var8 * this.l1I1IIl111Il1l1l(0.28F, 0.62F) : 0.0F;
            var13 = var6.l11l11IIllIl11 ? var9 * this.l1I1IIl111Il1l1l(0.22F, 0.51F) : 0.0F;
            if (this.random.nextFloat() < 0.067F) {
               var13 = 0.0F;
            }

            var12 = MathHelper.clamp(var12, -30.0F, 30.0F);
            var13 = MathHelper.clamp(var13, -14.0F, 14.0F);
            break;
         case 5:
            float var34 = (float)Math.sin(var11 * Math.PI);
            float var43 = Math.max(var6.lll1lIl1I1II11llllIl1llllllI - var6.Il11IIlll1111Il1, 1);
            var12 = var8 / var43 * (0.72F + var34 * 0.7F);
            var13 = var9 / var43 * (0.66F + var34 * 0.62F);
            var6.I1II1l1l1ll1I1II1l = var6.I1II1l1l1ll1I1II1l * 0.8F + this.l1I1IIl111Il1l1l(-0.18F, 0.18F);
            var6.lIll111I1111l1IlII1llIII = var6.lIll111I1111l1IlII1llIII * 0.76F + this.l1I1IIl111Il1l1l(-0.12F, 0.12F);
            var12 = MathHelper.clamp(var12 + var6.I1II1l1l1ll1I1II1l, -19.65F, 19.65F);
            var13 = MathHelper.clamp(var13 + var6.lIll111I1111l1IlII1llIII, -10.5F, 10.5F);
            break;
         case 6:
            float var33 = var6.Il1IlIIl1lI111lll1l1IlIll ? 0.24F : 0.42F;
            float var42 = var6.Il1IlIIl1lI111lll1l1IlIll ? 0.43F : 0.62F;
            var6.llllI1ll111I1l1lI1Ill11 = var6.llllI1ll111I1l1lI1Ill11 * var42 + var8 * var33;
            var6.l111l1l1llIl1ll1lIl111111l = var6.l111l1l1llIl1ll1lIl111111l * (var42 + 0.05F) + var9 * var33 * 0.72F;
            if (!var6.Il1IlIIl1lI111lll1l1IlIll && var11 > var6.Il1lIIIIlI1I1IllI1) {
               var6.Il1IlIIl1lI111lll1l1IlIll = true;
               var6.llllI1ll111I1l1lI1Ill11 = var6.llllI1ll111I1l1lI1Ill11 * this.l1I1IIl111Il1l1l(0.28F, 0.52F);
               var6.l111l1l1llIl1ll1lIl111111l = var6.l111l1l1llIl1ll1lIl111111l * this.l1I1IIl111Il1l1l(0.3F, 0.58F);
            }

            var12 = MathHelper.clamp(var6.llllI1ll111I1l1lI1Ill11, -24.0F, 24.0F);
            var13 = MathHelper.clamp(var6.l111l1l1llIl1ll1lIl111111l, -12.0F, 12.0F);
            break;
         case 7:
            float var32 = MathHelper.clamp(var8 * 0.46F, -41.7F, 41.7F);
            float var41 = MathHelper.clamp(var9 * 0.39F, -17.8F, 17.8F);
            float var49 = MathHelper.clamp(var32 - var6.llllI1ll111I1l1lI1Ill11, -11.0F * var10, 11.0F * var10);
            float var53 = MathHelper.clamp(var41 - var6.l111l1l1llIl1ll1lIl111111l, -8.0F * var10, 8.0F * var10);
            var6.ll1l1II1Illl = var6.ll1l1II1Illl + MathHelper.clamp(var49 - var6.ll1l1II1Illl, -17.0F * var10, 17.0F * var10);
            var6.IIIl1IIll = var6.IIIl1IIll + MathHelper.clamp(var53 - var6.IIIl1IIll, -11.0F * var10, 11.0F * var10);
            var6.llllI1ll111I1l1lI1Ill11 = var6.llllI1ll111I1l1lI1Ill11 + var6.ll1l1II1Illl;
            var6.l111l1l1llIl1ll1lIl111111l = var6.l111l1l1llIl1ll1lIl111111l + var6.IIIl1IIll;
            var12 = MathHelper.clamp(var6.llllI1ll111I1l1lI1Ill11, -41.7F, 41.7F);
            var13 = MathHelper.clamp(var6.l111l1l1llIl1ll1lIl111111l, -17.8F, 17.8F);
            break;
         case 8:
            float var31 = var5 ? 15.9F : 24.9F;
            float var40 = var5 ? 9.9F : 11.45F;
            float var48 = var5 ? 0.26F : 0.47F;
            if (var5 != var6.l11lll11I1llIl) {
               var6.llllI1ll111I1l1lI1Ill11 *= var5 ? 0.56F : 0.82F;
               var6.l111l1l1llIl1ll1lIl111111l *= var5 ? 0.52F : 0.8F;
            }

            var6.llllI1ll111I1l1lI1Ill11 = var6.llllI1ll111I1l1lI1Ill11 * (var5 ? 0.38F : 0.56F) + var8 * var48;
            var6.l111l1l1llIl1ll1lIl111111l = var6.l111l1l1llIl1ll1lIl111111l * (var5 ? 0.42F : 0.6F) + var9 * var48 * 0.72F;
            var12 = MathHelper.clamp(var6.llllI1ll111I1l1lI1Ill11, -var31, var31);
            var13 = MathHelper.clamp(var6.l111l1l1llIl1ll1lIl111111l, -var40, var40);
            break;
         default:
            float[] var14 = new float[]{5.4F, 12.6F, 19.65F};
            float[] var15 = new float[]{3.6F, 7.5F, 10.5F};
            float[] var16 = new float[]{0.23F, 0.38F, 0.55F};
            int var17 = MathHelper.clamp(var6.lIlIllIIlII11l1ll1, 0, 2);
            float var18 = MathHelper.clamp(1.0F - var6.l11lll1lllI1l1I / 900.0F, 0.72F, 1.0F);
            var6.llllI1ll111I1l1lI1Ill11 = var6.llllI1ll111I1l1lI1Ill11 * (0.46F + var17 * 0.07F) + var8 * var16[var17];
            var6.l111l1l1llIl1ll1lIl111111l = var6.l111l1l1llIl1ll1lIl111111l * (0.5F + var17 * 0.06F) + var9 * var16[var17] * 0.7F;
            var12 = MathHelper.clamp(var6.llllI1ll111I1l1lI1Ill11 * var18, -var14[var17], var14[var17]);
            var13 = MathHelper.clamp(var6.l111l1l1llIl1ll1lIl111111l * var18, -var15[var17], var15[var17]);
      }

      var12 = MathHelper.clamp(var12, -60.0F, 60.0F);
      var13 = MathHelper.clamp(var13, -40.0F, 40.0F);
      boolean var39 = var1 == 2 && var6.Il11IIlll1111Il1 <= var6.lll1lIl1I1II11llllIl1llllllI * 0.58F || var1 == 6 && !var6.Il1IlIIl1lI111lll1l1IlIll;
      if (!var39) {
         if (Math.signum(var12) == Math.signum(var8) && Math.abs(var12) > Math.abs(var8)) {
            var12 = var8;
         }

         if (Math.signum(var13) == Math.signum(var9) && Math.abs(var13) > Math.abs(var9)) {
            var13 = var9;
         }
      }

      return this.II1Il11l111II11IIl(var3, var3.I1lIlI1lI11I1lIIII() + var12, var3.lIl11l1I1lllI1I1l() + var13);
   }

   private Rotation MojangApi(LivingEntity var1, Rotation var2) {
      Rotation var3 = this.lIIl11l111lIIl1ll(var1.getEntityPos().add(0.0, var1.getHeight() - 0.2, 0.0));
      l1I11III1lllIII1l var4 = var2.CosmeticsConfig(var3);
      float var5 = GC.player.ticksSinceLastAttack;
      boolean var6 = var5 > 0.0F && var5 < 0.7F;
      boolean var7 = var5 >= 0.7F && var5 < 1.0F;
      if ((var6 || var7) && !this.I1IIIlIIl1IllIlll1lIlllIII1I1) {
         this.I1IIIlIIl1IllIlll1lIlllIII1I1 = true;
      } else if (!var6 && !var7 && this.I1IIIlIIl1IllIlll1lIlllIII1I1) {
         this.l11l11lIlII1l = true;
         this.I1IIIlIIl1IllIlll1lIlllIII1I1 = false;
      }

      if (this.l11l11lIlII1l) {
         this.l11l11lIlII1l = false;
      }

      float var8;
      float var9;
      float var10;
      float var11;
      if (var7) {
         var8 = 0.4F;
         var9 = 175.0F;
         var10 = 8.0F;
         var11 = 0.01F;
      } else if (var6) {
         var8 = 0.5F;
         var9 = 70.0F;
         var10 = 65.0F;
         var11 = 0.09F;
      } else {
         var8 = 0.8F;
         var9 = 45.0F;
         var10 = 40.0F;
         var11 = 0.15F;
      }

      float var12 = MathHelper.clamp(Math.abs(var4.l1llI1lI1l1I1lIIl1lIll()), 0.3F, var9);
      float var13 = MathHelper.clamp(Math.abs(var4.l1llIlI1Il()), 0.25F, var10);
      if (Math.abs(var4.l1llI1lI1l1I1lIIl1lIll()) < 5.0F && !var7) {
         var12 *= 0.8F + 0.05F * (float)Math.sin(0.0);
      }

      if (var7 || var6) {
         float var14 = 2.0F - var5 * var5;
         var12 *= var14;
         var13 *= var14;
      }

      float var15;
      float var17;
      if (var7) {
         var17 = var2.I1lIlI1lI11I1lIIII();
         var15 = MathHelper.clamp(var2.lIl11l1I1lllI1I1l() + (int)var4.l1llI1lI1l1I1lIIl1lIll(), -60.0F, 60.0F);
      } else {
         var17 = var2.I1lIlI1lI11I1lIIII() + (var4.l1llI1lI1l1I1lIIl1lIll() > 0.0F ? var12 : -var12) * (1.0F - var11 * (float)Math.abs(Math.sin(0.0)));
         var15 = MathHelper.clamp(var2.lIl11l1I1lllI1I1l() + (var4.l1llIlI1Il() > 0.0F ? var13 : -var13) - 12.0F, -85.0F, 85.0F + var13);
      }

      if (!var7 && !var6 && !this.l11l11lIlII1l) {
         var17 = (float)(var17 + (Math.random() - 0.5) * 0.2);
         var15 = (float)(var15 + (Math.random() - 0.5) * 0.1);
      }

      float var16 = Rotation.IllI11l1III() * (!var7 && !var6 ? 1.0F : 0.7F);
      var17 -= (var17 - var2.I1lIlI1lI11I1lIIII()) % var16;
      var15 -= (var15 - var2.lIl11l1I1lllI1I1l()) % var16;
      return new Rotation(var17 * var8 + var2.I1lIlI1lI11I1lIIII() * (1.0F - var8), var15 * var8 + var2.lIl11l1I1lllI1I1l() * (1.0F - var8));
   }

   private float I111IIll11l(float var1) {
      return MathHelper.clamp(var1 / 45.0F, 0.2F, 1.0F);
   }

   private Rotation I1lIIII1III1lIlIl1l(LivingEntity var1, Rotation var2) {
      Rotation var3 = this.lIIl11l111lIIl1ll(var1.getEntityPos().add(0.0, var1.getHeight() - 0.2, 0.0));
      l1I11III1lllIII1l var4 = var2.CosmeticsConfig(var3);
      float var5 = Math.min(Math.max(Math.abs(var4.l1llI1lI1l1I1lIIl1lIll()), 0.0F), 150.0F);
      float var6 = Math.max(Math.abs(var4.l1llIlI1Il()), 0.0F);
      float var7 = var2.I1lIlI1lI11I1lIIII() + (var4.l1llI1lI1l1I1lIIl1lIll() > 0.0F ? var5 : -var5);
      float var8 = MathHelper.clamp(var2.lIl11l1I1lllI1I1l() + (var4.l1llIlI1Il() > 0.0F ? var6 : -var6), -89.0F, 89.0F);
      float var9 = Rotation.IllI11l1III();
      var7 -= (var7 - var2.I1lIlI1lI11I1lIIII()) % var9;
      var8 -= (var8 - var2.lIl11l1I1lllI1I1l()) % var9;
      return new Rotation(var7, var8);
   }

   private Rotation lIll1Il1lll111l11l1I1llllI(LivingEntity var1, Rotation var2) {
      if (this.ll1ll1l11IlIlIlIIIl != var1.getId()) {
         this.ll1ll1l11IlIlIlIIIl = var1.getId();
         this.lIlIlIIlll1IlIlI1II11llI1111 = 0L;
         this.Il11I11IIIl11l1I1 = this.llllI11l1lI1IlIIllI11I = 0.0F;
         this.I11llIllllIlI1Ill1lI1IlIl1l = this.I11I1111lIlllI1111ll11I = MathHelper.lerp(0.80275816F, 0.75F, 1.2F);
         this.IIIllIll11Ill1I1l = this.l1I1IIl111Il1l1l(0.0F, (float) (Math.PI * 2));
         this.IlI1IIII111I1I1IlllII11111I = this.l1I1IIl111Il1l1l(0.0F, (float) (Math.PI * 2));
         this.l1lIIIllIlI1lI11I1IIIl111I = System.currentTimeMillis() + 120L + this.random.nextInt(160);
      }

      long var3 = System.nanoTime();
      float var5 = this.lIlIlIIlll1IlIlI1II11llI1111 == 0L ? 0.016666668F : (float)(var3 - this.lIlIlIIlll1IlIlI1II11llI1111) / 1.0E9F;
      this.lIlIlIIlll1IlIlI1II11llI1111 = var3;
      var5 = MathHelper.clamp(var5, 0.001F, 0.1F);
      long var6 = System.currentTimeMillis();
      if (var6 >= this.I1llIllI1IIlI1l11IIlI1llIIlI) {
         this.I11I1111lIlllI1111ll11I = Math.random() < 0.12 ? MathHelper.lerp(0.80275816F, 0.1F, 0.3F) : MathHelper.lerp(0.80275816F, 0.75F, 1.2F);
         this.I1llIllI1IIlI1l11IIlI1llIIlI = var6 + 250L + this.random.nextInt(550);
      }

      this.I11llIllllIlI1Ill1lI1IlIl1l = this.I11llIllllIlI1Ill1lI1IlIl1l
         + (this.I11I1111lIlllI1111ll11I - this.I11llIllllIlI1Ill1lI1IlIl1l) * MathHelper.clamp(4.0F * var5, 0.0F, 1.0F);
      if (var6 < this.l1lIIIllIlI1lI11I1IIIl111I) {
         this.Il11I11IIIl11l1I1 = this.Il11I11IIIl11l1I1 * Math.max(0.0F, 1.0F - 6.0F * var5);
         this.llllI11l1lI1IlIIllI11I = this.llllI11l1lI1IlIIllI11I * Math.max(0.0F, 1.0F - 6.0F * var5);
         return this.l1I1IlllIlI(var2, var2.I1lIlI1lI11I1lIIII() + this.Il11I11IIIl11l1I1 * var5, var2.lIl11l1I1lllI1I1l() + this.llllI11l1lI1IlIIllI11I * var5);
      }

      Vec3d var8 = this.II1Il11l111II11IIl(var1, var2.I1lIlI1lI11I1lIIII());
      this.IIIllIll11Ill1I1l += var5 * 1.5F;
      this.IlI1IIII111I1I1IlllII11111I += var5 * 1.1F;
      float var9 = (float)MathHelper.wrapDegrees(Math.toDegrees(Math.atan2(var8.z, var8.x)) - 90.0) + (float)Math.sin(this.IIIllIll11Ill1I1l) * 0.18F;
      float var10 = MathHelper.clamp(
         (float)(-Math.toDegrees(Math.atan2(var8.y, Math.hypot(var8.x, var8.z)))) + (float)Math.sin(this.IlI1IIII111I1I1IlllII11111I) * 0.09F, -89.0F, 89.0F
      );
      float var11 = MathHelper.wrapDegrees(var9 - var2.I1lIlI1lI11I1lIIII());
      float var12 = var10 - var2.lIl11l1I1lllI1I1l();
      float var13 = (float)Math.sqrt(var11 * var11 + var12 * var12);
      if (var13 > 1.0E-4F) {
         float var14 = Math.min(140.0F * this.I11llIllllIlI1Ill1lI1IlIl1l, var13 * 5.5F);
         float var15 = var11 * var13 * var14;
         float var16 = var12 * var13 * var14 * 0.78F;
         float var17 = MathHelper.clamp(10.0F * var5, 0.0F, 1.0F);
         this.Il11I11IIIl11l1I1 = this.Il11I11IIIl11l1I1 + (var15 - this.Il11I11IIIl11l1I1) * var17;
         this.llllI11l1lI1IlIIllI11I = this.llllI11l1lI1IlIIllI11I + (var16 - this.llllI11l1lI1IlIIllI11I) * var17 * 0.85F;
      } else {
         this.Il11I11IIIl11l1I1 = this.Il11I11IIIl11l1I1 * Math.max(0.0F, 1.0F - 8.0F * var5);
         this.llllI11l1lI1IlIIllI11I = this.llllI11l1lI1IlIIllI11I * Math.max(0.0F, 1.0F - 8.0F * var5);
      }

      return this.l1I1IlllIlI(var2, var2.I1lIlI1lI11I1lIIII() + this.Il11I11IIIl11l1I1 * var5, var2.lIl11l1I1lllI1I1l() + this.llllI11l1lI1IlIIllI11I * var5);
   }

   private Rotation I1lIIII1III1lIlIl1l(LivingEntity var1) {
      return this.l1IIl11lI(var1.getBoundingBox().getCenter());
   }

   private void II1Il11l111II11IIl(l1IIl11lI.l1I1IlllIlI var1, int var2, LivingEntity var3, Rotation var4, long var5) {
      var1.lI11llllI11l11IlI1ll1111l = var3.getId();
      var1.Illl1IllIIlI1ll1lIIlI1Ill11I = var5 + 25L + this.random.nextInt(65 + var2 * 7);
      var1.Ill1III1IIll1l111I1I = var5 + 650L + this.random.nextInt(1150 + var2 * 65);
      var1.IlIlllII1l1Ill1I1Il1ll = 0L;
      var1.IIllll1lll1 = 0L;
      var1.IIlllI = 0L;
      var1.I1lllII11Ill1Il11llIlIll1I1lI = 0;
      var1.llllI1ll111I1l1lI1Ill11 = var1.l111l1l1llIl1ll1lIl111111l = 0.0F;
      var1.I1II1l1l1ll1I1II1l = var1.lIll111I1111l1IlII1llIII = 0.0F;
      var1.II1II1ll1I1II11l1lll1 = this.l1I1IIl111Il1l1l(0.0F, (float) (Math.PI * 2));
      var1.I1II11l1l1IIIII1I = 0.0F;
      var1.IlIII1lIllIl11I1II11l1I = 0L;
      var1.ll1l11I11l111IlIIIIll1IIl1lI = 0;
      var1.lllIlIIlIl = var5;
      var1.lI1II11lIlI = Vec3d.ZERO;
   }

   private Rotation lI1IlIl1I11II111l11l(LivingEntity var1, Rotation var2) {
      if (this.IIllII1lII1l11IIlI1111 != var1.getId()) {
         this.IIllII1lII1l11IIlI1111 = var1.getId();
         this.lI111ll1llIIlI11lllI = this.lI1llIlllIIlIl1II = 0.0F;
         this.lI1IlIIIII1Il1lI11IIllllI = this.I111I1l1I1lI111 = 0.0F;
      }

      Rotation var3 = this.l1IIl11lI(this.II1Il11l111II11IIl(var1, 0.48, 0.025));
      l1I11III1lllIII1l var4 = var2.CosmeticsConfig(var3);
      float var5 = var4.lll1lI1llll1IIllIIIII1lll();
      float var6 = MathHelper.lerp(MathHelper.clamp(var5 / 35.0F, 0.0F, 1.0F), 0.1F, 0.24F);
      float var7 = var5 < 2.0F ? 0.82F : 0.68F;
      this.lI111ll1llIIlI11lllI = this.lI111ll1llIIlI11lllI * var7 + var4.l1llI1lI1l1I1lIIl1lIll() * var6;
      this.lI1llIlllIIlIl1II = this.lI1llIlllIIlIl1II * (var7 + 0.04F) + var4.l1llIlI1Il() * var6 * 0.78F;
      this.lI111ll1llIIlI11lllI = MathHelper.clamp(this.lI111ll1llIIlI11lllI, -7.2F, 7.2F);
      this.lI1llIlllIIlIl1II = MathHelper.clamp(this.lI1llIlllIIlIl1II, -4.6F, 4.6F);
      this.lI1IlIIIII1Il1lI11IIllllI = this.lI1IlIIIII1Il1lI11IIllllI * 0.86F + this.l1I1IIl111Il1l1l(-0.075F, 0.075F);
      this.I111I1l1I1lI111 = this.I111I1l1I1lI111 * 0.81F + this.l1I1IIl111Il1l1l(-0.045F, 0.045F);
      float var8 = MathHelper.clamp(1.0F - var5 / 18.0F, 0.12F, 1.0F);
      return this.II1Il11l111II11IIl(
         var2,
         var2.I1lIlI1lI11I1lIIII() + this.lI111ll1llIIlI11lllI + this.lI1IlIIIII1Il1lI11IIllllI * var8,
         var2.lIl11l1I1lllI1I1l() + this.lI1llIlllIIlIl1II + this.I111I1l1I1lI111 * var8
      );
   }

   private long lI11II1lI11llI1I1lIIl(int var1) {
      short var2 = switch (var1) {
         case 1, 8 -> 90;
         default -> 150;
         case 3, 5, 11 -> 240;
         case 4, 10 -> 70;
         case 6 -> 45;
      };
      return var2 + this.random.nextInt(var2 + 90);
   }

   private float I1lIl1lIIl1l111lllIlIIlIIlI1(float var1) {
      float var2 = Rotation.IllI11l1III();
      return Math.round(var1 / var2) * var2;
   }

   private Rotation MojangApi(LivingEntity var1) {
      Vec3d var2 = this.lIIIlI1III1(var1).subtract(GC.player.getEyePos());
      float var3 = (float)MathHelper.wrapDegrees(Math.toDegrees(Math.atan2(var2.z, var2.x)) - 90.0);
      float var4 = (float)(-Math.toDegrees(Math.atan2(var2.y, Math.hypot(var2.x, var2.z))));
      float var5 = this.l1I1IIl111Il1l1l(0.0F, 3.0F);
      return new Rotation(var3 + this.l1I1IIl111Il1l1l(-var5, var5), var4 + 0.2958859F);
   }

   private Rotation lIIIlI1III1(LivingEntity var1, Rotation var2) {
      if (this.lI1lI11Ill != var1.getId()) {
         this.lI1lI11Ill = var1.getId();
         this.I11llllIII1lIllIl1Il11 = Vec3d.ZERO;
         this.lll1I1l1l111ll = 0L;
         this.ll1IIIllIlI1ll = this.lIlIIIIIl1 = 0.0F;
      }

      Box var3 = var1.getBoundingBox();
      long var4 = System.currentTimeMillis();
      if (var4 >= this.lll1I1l1l111ll || this.I11llllIII1lIllIl1Il11.equals(Vec3d.ZERO)) {
         Vec3d var6 = new Vec3d(
            ThreadLocalRandom.current().nextDouble(-var3.getLengthX() * 0.035, var3.getLengthX() * 0.035),
            var3.getLengthY() * ThreadLocalRandom.current().nextDouble(0.7, 0.79),
            ThreadLocalRandom.current().nextDouble(-var3.getLengthZ() * 0.045, var3.getLengthZ() * 0.045)
         );
         this.I11llllIII1lIllIl1Il11 = this.I11llllIII1lIllIl1Il11.equals(Vec3d.ZERO)
            ? var6
            : new Vec3d(
               MathHelper.lerp(this.l1I1IIl111Il1l1l(0.16F, 0.3F), this.I11llllIII1lIllIl1Il11.x, var6.x),
               MathHelper.lerp(this.l1I1IIl111Il1l1l(0.08F, 0.18F), this.I11llllIII1lIllIl1Il11.y, var6.y),
               MathHelper.lerp(this.l1I1IIl111Il1l1l(0.16F, 0.3F), this.I11llllIII1lIllIl1Il11.z, var6.z)
            );
         this.lll1I1l1l111ll = var4 + ThreadLocalRandom.current().nextLong(170L, 420L);
      }

      Vec3d var24 = GC.player.getEyePos().subtract(var1.getEntityPos()).multiply(1.0, 0.0, 1.0);
      if (var24.lengthSquared() < 1.0E-6) {
         var24 = new Vec3d(0.0, 0.0, 1.0);
      }

      Vec3d var7 = var24.normalize();
      Vec3d var8 = new Vec3d(var7.z, 0.0, -var7.x);
      Vec3d var9 = var1.getEntityPos()
         .add(var8.multiply(Math.max(0.1, var3.getLengthX() * 0.3)))
         .add(var8.multiply(this.I11llllIII1lIllIl1Il11.x))
         .add(var7.multiply(this.I11llllIII1lIllIl1Il11.z))
         .add(0.0, this.I11llllIII1lIllIl1Il11.y, 0.0);
      Rotation var10 = this.l1IIl11lI(var9);
      l1I11III1lllIII1l var11 = var2.CosmeticsConfig(var10);
      boolean var12 = lIIII11lIIl1.II1Il11l111II11IIl(16.0, var2, var1);
      float var13 = MathHelper.clamp((Math.abs(var11.l1llIlI1Il()) - this.l1I1IIl111Il1l1l(var12 ? 0.55F : 0.45F, var12 ? 1.1F : 0.95F)) / 5.5F, 0.0F, 1.0F);
      float var14 = this.l1I1IIl111Il1l1l(var12 ? 0.24F : 0.37F, var12 ? 0.43F : 0.68F);
      float var15 = this.l1I1IIl111Il1l1l(var12 ? 0.16F : 0.24F, var12 ? 0.3F : 0.44F) * var13;
      float var16 = (float)GC.player.getEyePos().distanceTo(var9);
      float var17 = var16 < 2.4F ? this.l1I1IIl111Il1l1l(1.9F, 3.9F) : (var16 < 4.6F ? this.l1I1IIl111Il1l1l(2.5F, 5.2F) : this.l1I1IIl111Il1l1l(3.4F, 6.9F));
      float var18 = var16 < 2.4F ? this.l1I1IIl111Il1l1l(0.55F, 1.8F) : (var16 < 4.6F ? this.l1I1IIl111Il1l1l(0.8F, 2.7F) : this.l1I1IIl111Il1l1l(1.1F, 3.6F));
      float var19 = MathHelper.clamp(var11.l1llI1lI1l1I1lIIl1lIll() * var14, -var17, var17);
      float var20 = var13 < 0.08F ? 0.0F : MathHelper.clamp(var11.l1llIlI1Il() * var15, -var18, var18);
      this.ll1IIIllIlI1ll = this.ll1IIIllIlI1ll
         + MathHelper.clamp(var19 - this.ll1IIIllIlI1ll, -this.l1I1IIl111Il1l1l(0.1F, 0.29F), this.l1I1IIl111Il1l1l(0.1F, 0.29F));
      this.lIlIIIIIl1 = this.lIlIIIIIl1 + MathHelper.clamp(var20 - this.lIlIIIIIl1, -this.l1I1IIl111Il1l1l(0.05F, 0.37F), this.l1I1IIl111Il1l1l(0.05F, 0.37F));
      float var21 = Rotation.IllI11l1III();
      float var22 = this.I1lIIII1III1lIlIl1l(this.ll1IIIllIlI1ll, var11.l1llI1lI1l1I1lIIl1lIll(), var21);
      float var23 = this.I1lIIII1III1lIlIl1l(this.lIlIIIIIl1, var11.l1llIlI1Il(), var21);
      return new Rotation(var2.I1lIlI1lI11I1lIIII() + var22, var2.lIl11l1I1lllI1I1l() + var23);
   }

   private float lIIIlI1III1(float var1, float var2) {
      return (float)(var2 * Math.tanh(var1 / var2));
   }

   private Rotation l11IllI1I11(LivingEntity var1, Rotation var2) {
      Rotation var3 = this.l1IIl11lI(var1.getBoundingBox().getCenter());
      long var4 = System.currentTimeMillis();
      if (this.I1lIIIlI1l1l1l1Il1 != var1.getId()) {
         this.I1lIIIlI1l1l1l1Il1 = var1.getId();
         this.lIlII1IIIII11Il1Il1111III = var4 + 70L + this.random.nextInt(140);
         this.Il1II1lI11lIl1lI1lllIIl1 = this.IlII1l1I11l1II11l1Il11 = 0.0F;
      }

      if (var4 < this.lIlII1IIIII11Il1Il1111III) {
         return var2;
      }

      l1I11III1lllIII1l var6 = var2.CosmeticsConfig(var3);
      float var7 = Math.max(var6.lll1lI1llll1IIllIIIII1lll(), 0.001F);
      double var8 = Math.max(GC.player.getEyePos().distanceTo(var1.getBoundingBox().getCenter()), 0.1);
      double var10 = Math.max(var1.getWidth(), 0.1);
      float var12 = (float)Math.toDegrees(2.0 * Math.atan(var10 / (2.0 * var8)));
      float var13 = (float)(Math.log(var7 / Math.max(var12, 0.05F) + 1.0) / Math.log(2.0));
      float var14 = 85.0F + 92.0F * var13;
      float var15 = Math.max(var14 / 50.0F, 1.0F);
      float var16 = var6.l1llI1lI1l1I1lIIl1lIll() / var15;
      float var17 = var6.l1llIlI1Il() / var15;
      float var18 = var7 > var12 ? 0.42F : 0.2F;
      this.Il1II1lI11lIl1lI1lllIIl1 = this.Il1II1lI11lIl1lI1lllIIl1 + MathHelper.clamp(var16 - this.Il1II1lI11lIl1lI1lllIIl1, -var18 * 1.25F, var18 * 1.25F);
      this.IlII1l1I11l1II11l1Il11 = this.IlII1l1I11l1II11l1Il11 + MathHelper.clamp(var17 - this.IlII1l1I11l1II11l1Il11, -var18 * 0.8F, var18 * 0.8F);
      if (var7 < var12 * 0.45F) {
         this.Il1II1lI11lIl1lI1lllIIl1 *= 0.55F;
         this.IlII1l1I11l1II11l1Il11 *= 0.5F;
      }

      return this.II1Il11l111II11IIl(
         var2,
         var2.I1lIlI1lI11I1lIIII() + this.Il1II1lI11lIl1lI1lllIIl1 + this.l1I1IIl111Il1l1l(-0.025F, 0.025F),
         var2.lIl11l1I1lllI1I1l() + this.IlII1l1I11l1II11l1Il11 + this.l1I1IIl111Il1l1l(-0.018F, 0.018F)
      );
   }

   private Rotation IllI1l1l1(LivingEntity var1, Rotation var2) {
      Box var3 = var1.getBoundingBox();
      double var4 = this.I1lIl1lIIl1l111lllIlIIlIIlI1((float)Math.cos(System.currentTimeMillis() / 1000.0)) * 0.15;
      double var6 = this.I1lIl1lIIl1l111lllIlIIlIIlI1((float)Math.cos(System.currentTimeMillis() / 10000.0)) * 0.15;
      double var8 = this.I1lIl1lIIl1l111lllIlIIlIIlI1((float)Math.cos(System.currentTimeMillis() / 1000.0)) * 0.15;
      Vec3d var10 = this.IIl1IlII1III1IIl1IIl(var1);
      Rotation var11 = this.l1IIl11lI(
         new Vec3d(
            MathHelper.clamp(var10.x + var4, var3.minX, var3.maxX),
            var10.y + var1.getHeight() / 2.0F + var6,
            MathHelper.clamp(var10.z + var8, var3.minZ, var3.maxZ)
         )
      );
      float var12 = var2.lIl11l1I1lllI1I1l();
      if (!lIIII11lIIl1.II1Il11l111II11IIl(16.0, new Rotation(var11.I1lIlI1lI11I1lIIII(), var12), var1)) {
         var12 = this.l1IIl11lI(var10).lIl11l1I1lllI1I1l();
      }

      return new Rotation(var11.I1lIlI1lI11I1lIIII(), var12);
   }

   private Rotation lIIl11l111lIIl1ll(LivingEntity var1, Rotation var2) {
      this.lI11l11I1II11II1IIl11();
      Rotation var3 = this.l1IIl11lI(this.IIl1IlII1III1IIl1IIl(var1));
      boolean var4 = System.currentTimeMillis() - this.lIl11Ill1111111l1llII11lllI >= 300L;
      float var5 = var3.I1lIlI1lI11I1lIIII();
      float var6 = var3.lIl11l1I1lllI1I1l();
      l1I11III1lllIII1l var7 = var2.CosmeticsConfig(var3);
      if (var4) {
         if (GC.player.isSprinting()) {
            var5 += 5.0F;
            var6 -= 10.0F;
         } else {
            var5 -= 5.0F;
         }
      }

      float var8 = Math.max(
            (90.0F - Math.abs(var7.l1llI1lI1l1I1lIIl1lIll())) / (var4 ? (GC.player.fallDistance > 0.0 ? 20.0F : 60.0F) : 40.0F),
            this.l1I1IIl111Il1l1l(1.0F, 5.0F)
         )
         * this.l1I1IIl111Il1l1l(0.9F, 1.1F);
      float var9 = Math.abs(var7.l1llIlI1Il()) / (var4 ? (GC.player.fallDistance > 0.0 ? 60.0F : 100.0F) : 30.0F) * this.l1I1IIl111Il1l1l(0.9F, 1.1F);
      return this.II1Il11l111II11IIl(var2, new Rotation(var5, var6), var8 * 25.0F, var9 * 25.0F);
   }

   private Rotation I1I1lI111lII1(LivingEntity var1, Rotation var2) {
      if (this.lI1I1l1IlIlIIIIlIIllIIII != var1.getId()) {
         this.lI1I1l1IlIlIIIIlIIllIIII = var1.getId();
         this.I1llIIIII11llIIl = false;
         this.II1ll1II1l11lI = 0.0F;
         this.llI1lIIIlII111I11l1lIIl11 = var2.I1lIlI1lI11I1lIIII();
         this.l11I1I1ll1Illll1I1l1111l1II = MathHelper.clamp(var2.lIl11l1I1lllI1I1l(), -40.0F, 40.0F);
      }

      Rotation var3 = this.l1IIl11lI(var1.getBoundingBox().getCenter());
      Vec3d var4 = GC.player.getEyePos();
      boolean var5 = var1.getBoundingBox().expand(-0.5).raycast(var4, var4.add(var2.Il1I1llIIIlIlIllllllIIIlI1().multiply(999.0))).isPresent();
      if (this.I1llIIIII11llIIl) {
         if (this.II1ll1II1l11lI >= -0.01F) {
            this.II1ll1II1l11lI = this.II1ll1II1l11lI
               - (Math.abs(MathHelper.wrapDegrees(var3.I1lIlI1lI11I1lIIII() - this.llI1lIIIlII111I11l1lIIl11)) > 80.0F ? 0.055F : 0.0055F);
         }

         if (this.II1ll1II1l11lI <= -0.01F) {
            this.I1llIIIII11llIIl = false;
         }
      } else {
         this.II1ll1II1l11lI += 0.0034F;
         if (this.II1ll1II1l11lI >= 0.36F || var5) {
            this.I1llIIIII11llIIl = true;
         }
      }

      float var6 = MathHelper.wrapDegrees(var3.I1lIlI1lI11I1lIIII() - this.llI1lIIIlII111I11l1lIIl11);
      float var7 = MathHelper.clamp(var3.lIl11l1I1lllI1I1l(), -40.0F, 40.0F) - this.l11I1I1ll1Illll1I1l1111l1II;
      float var8 = Math.max(this.II1ll1II1l11lI, 0.0F);
      float var9 = this.llI1lIIIlII111I11l1lIIl11 + var6 * MathHelper.clamp(var8 * 1.3F, 0.0F, 1.0F);
      float var10 = this.l11I1I1ll1Illll1I1l1111l1II + var7 * MathHelper.clamp(var8 / 1.7F, 0.0F, 1.0F);
      float var11 = Rotation.IllI11l1III();
      var9 -= (var9 - this.llI1lIIIlII111I11l1lIIl11) % var11;
      var10 -= (var10 - this.l11I1I1ll1Illll1I1l1111l1II) % var11;
      this.llI1lIIIlII111I11l1lIIl11 = var9;
      this.l11I1I1ll1Illll1I1l1111l1II = MathHelper.clamp(var10, -40.0F, 40.0F);
      return new Rotation(this.llI1lIIIlII111I11l1lIIl11, this.l11I1I1ll1Illll1I1l1111l1II);
   }

   private int I1l11IIlIIIll1l1lI1II(boolean var1) {
      return 0;
   }

   private float lIIll1llIll11I11Il(float var1) {
      var1 = MathHelper.clamp(var1, 0.0F, 1.0F);
      return var1 * var1 * (3.0F - 2.0F * var1);
   }

   private Vec3d II1Il11l111II11IIl(LivingEntity var1, float var2) {
      Vec3d var3 = GC.player.getEyePos();
      Vec3d var4 = var1.getEntityPos();
      Vec3d var5 = var4.add(0.0, var1.getHeight() * 0.52, 0.0);
      Vec3d var6 = var5.subtract(var3);
      float var7 = (float)MathHelper.wrapDegrees(Math.toDegrees(Math.atan2(var6.z, var6.x)) - 90.0);
      float var8 = MathHelper.wrapDegrees(var7 - var2);
      float var9 = MathHelper.clamp(Math.abs(var8) / 40.0F, 0.0F, 1.0F);
      if (var9 <= 0.01F) {
         return var6;
      }

      Vec3d var10 = new Vec3d(var6.x, 0.0, var6.z);
      if (var10.lengthSquared() > 1.0E-6) {
         var10 = var10.normalize();
      }

      Vec3d var11 = new Vec3d(-var10.z, 0.0, var10.x);
      double var12 = var8 > 0.0F ? -1.0 : 1.0;
      Vec3d var14 = new Vec3d(
            var5.x + var11.x * var1.getWidth() * 0.32 * var12, var4.y + var1.getHeight() * 0.78, var5.z + var11.z * var1.getWidth() * 0.32 * var12
         )
         .subtract(var3);
      return new Vec3d(MathHelper.lerp(var9, var6.x, var14.x), MathHelper.lerp(var9, var6.y, var14.y), MathHelper.lerp(var9, var6.z, var14.z));
   }

   private Rotation II1Il11l111II11IIl(Rotation var1, float var2, float var3) {
      float var4 = Rotation.IllI11l1III();
      float var5 = var1.I1lIlI1lI11I1lIIII() + Math.round(MathHelper.wrapDegrees(var2 - var1.I1lIlI1lI11I1lIIII()) / var4) * var4;
      float var6 = var1.lIl11l1I1lllI1I1l() + Math.round((var3 - var1.lIl11l1I1lllI1I1l()) / var4) * var4;
      return new Rotation(var5, MathHelper.clamp(var6, -89.0F, 89.0F));
   }

   private Rotation l1I1IlllIlI(LivingEntity var1) {
      return this.l1IIl11lI(this.lIIIlI1III1(var1));
   }

   private int l1I1IIl111Il1l1l(boolean var1) {
      float var2 = var1 ? 0.34F : 0.28F;
      if (this.random.nextFloat() < var2) {
         return 0;
      } else {
         float var3 = this.random.nextFloat();
         if (var3 < 0.7F) {
            return 1;
         } else if (var3 < 0.9F) {
            return 2 + this.random.nextInt(3);
         } else {
            return var3 < 0.98F ? 5 + this.random.nextInt(3) : 8 + this.random.nextInt(10);
         }
      }
   }

   private Vec3d II1Il11l111II11IIl(LivingEntity var1, float var2, float var3, float var4) {
      Box var5 = var1.getBoundingBox();
      Vec3d var6 = GC.player.getEyePos().subtract(var5.getCenter()).multiply(1.0, 0.0, 1.0);
      if (var6.lengthSquared() < 1.0E-6) {
         var6 = new Vec3d(0.0, 0.0, 1.0);
      }

      var6 = var6.normalize();
      Vec3d var7 = new Vec3d(var6.z, 0.0, -var6.x);
      double var8 = Math.max(var5.getLengthX(), var5.getLengthZ()) * 0.5;
      Vec3d var10 = var5.getCenter().add(var7.multiply((var2 - 0.5F) * var8 * 1.86)).add(var6.multiply((var4 - 0.5F) * var8 * 1.2));
      return this.II1Il11l111II11IIl(var5, new Vec3d(var10.x, var5.minY + var5.getLengthY() * var3, var10.z));
   }

   private float JsonFileUtils(float var1) {
      var1 = MathHelper.clamp(var1, 0.0F, 1.0F);
      float var2 = 1.0F - var1;
      return 1.0F - var2 * var2 * var2;
   }

   private float lIIlI1IIlI1III1IIll1lI1I1ll() {
      double var1 = (Double)GC.options.getMouseSensitivity().getValue() * 0.6 + 0.2;
      return (float)(var1 * var1 * var1 * 1.2);
   }

   private Rotation l1I1IlllIlI(Rotation var1, float var2, float var3) {
      float var4 = Rotation.IllI11l1III();
      var2 = var1.I1lIlI1lI11I1lIIII() + Math.round((var2 - var1.I1lIlI1lI11I1lIIII()) / var4) * var4;
      var3 = var1.lIl11l1I1lllI1I1l() + Math.round((var3 - var1.lIl11l1I1lllI1I1l()) / var4) * var4;
      return new Rotation(var2, MathHelper.clamp(var3, -89.0F, 89.0F));
   }

   private float UserSearchApi(float var1) {
      var1 = MathHelper.clamp(var1, 0.0F, 1.0F);
      return 1.0F - (1.0F - var1) * (1.0F - var1);
   }

   private void l1I1IlllIlI(Rotation var1, Rotation var2) {
      l1I11III1lllIII1l var3 = var1.CosmeticsConfig(var2);
      if (Math.abs(var3.l1llI1lI1l1I1lIIl1lIll()) + Math.abs(var3.l1llIlI1Il()) < 10.0F) {
         this.lI1lIIl1ll1I1I1lII111IIIIll1I = Math.max(0.0F, this.lI1lIIl1ll1I1I1lII111IIIIll1I - 0.05F);
      }
   }

   private Rotation l1IIl11lI(float var1, float var2, float var3) {
      var2 = MathHelper.clamp(var2, -89.0F, 89.0F);
      var1 -= (var1 - this.lll1IllI1Il1lI1IIIIl1) % var3;
      var2 -= (var2 - this.l1ll111lIlII) % var3;
      this.lll1IllI1Il1lI1IIIIl1 = var1;
      this.l1ll111lIlII = var2;
      return new Rotation(var1, var2);
   }

   private float I1lIIII1III1lIlIl1l(float var1, float var2, float var3) {
      float var4 = Math.round(var1 / var3) * var3;
      if (var4 == 0.0F && Math.abs(var2) > var3 * 0.6F) {
         var4 = Math.copySign(var3, var2);
      }

      if (Math.signum(var4) == Math.signum(var2) && Math.abs(var4) > Math.abs(var2)) {
         var4 = var2;
      }

      return var4;
   }

   private Rotation II1Il11l111II11IIl(LivingEntity var1, Rotation var2) {
      if (__avt == 23070) {
         Vec3d var3 = var1.getEntityPos().add(0.0, var1.getHeight() * 0.9, 0.0).subtract(GC.player.getEyePos());
         float var4 = (float)MathHelper.wrapDegrees(Math.toDegrees(Math.atan2(var3.z, var3.x)) - 90.0);
         float var5 = (float)(-Math.toDegrees(Math.atan2(var3.y, Math.sqrt(var3.x * var3.x + var3.z * var3.z))));
         boolean var6 = this.llIl1Illlll1IIll;
         this.llIl1Illlll1IIll = lIIII11lIIl1.II1Il11l111II11IIl(16.0, new Rotation(var4, var5), var1);
         if (this.llIl1Illlll1IIll != var6) {
            if (this.llIl1Illlll1IIll) {
               this.ll1lI1IIllIlIl = 0.2F;
               this.I1IIllIIIll111III1IllIIl1I1Ill = false;
            } else {
               this.I1IIllIIIll111III1IllIIl1I1Ill = true;
               this.lIllllllIIl1IIIIIll1lIl1l = System.currentTimeMillis();
               this.IlIIl11II11l1 = 100 + this.random.nextInt(21);
            }
         }

         if (this.I1IIllIIIll111III1IllIIl1I1Ill && System.currentTimeMillis() - this.lIllllllIIl1IIIIIll1lIl1l >= this.IlIIl11II11l1) {
            float var7 = Math.min((float)(System.currentTimeMillis() - this.lIllllllIIl1IIIIIll1lIl1l - this.IlIIl11II11l1) / 200.0F, 1.0F);
            this.ll1lI1IIllIlIl = 0.2F + var7;
            if (var7 >= 1.0F) {
               this.I1IIllIIIll111III1IllIIl1I1Ill = false;
               this.ll1lI1IIllIlIl = 1.0F;
            }
         }

         float var21 = MathHelper.wrapDegrees(var4 - var2.I1lIlI1lI11I1lIIII());
         float var8 = MathHelper.wrapDegrees(var5 - var2.lIl11l1I1lllI1I1l());
         float var9 = Math.min(Math.max(Math.abs(var21), 1.0F), this.l11II1IIl1IIlIll1IIl(Math.abs(var21), 120.0F * this.ll1lI1IIllIlIl));
         float var10 = Math.min(Math.max(Math.abs(var8), 1.0F), this.l11II1IIl1IIlIll1IIl(Math.abs(var8), 52.5F * this.ll1lI1IIllIlIl));
         float var11 = this.I111IIll11l(Math.abs(var21));
         var9 *= var11;
         var10 *= var11;
         float var12 = var2.I1lIlI1lI11I1lIIII() + (var21 > 0.0F ? var9 : -var9);
         float var13 = MathHelper.clamp(var2.lIl11l1I1lllI1I1l() + (var8 > 0.0F ? var10 : -var10), -89.0F, 89.0F);
         float var14 = GC.player.age * 0.8F;
         float var15 = 1.8F + (float)Math.sin(var14 * 0.4F) * 2.2F;
         var12 += (float)Math.sin(var14 * 1.3F) * var15 * 0.9F;
         var13 += (float)Math.cos(var14 * 1.1F) * var15 * 0.7F;
         float var16 = this.llIl1Illlll1IIll ? 0.1F : 0.3F;
         if (GC.player.age % 2 == 0) {
            var12 += (this.random.nextFloat() - 0.5F) * var16;
            var13 += (this.random.nextFloat() - 0.5F) * var16 * 0.6F;
         }

         var12 += (float)Math.sin(var14 * 2.1F) * 0.008F;
         var13 += (float)Math.cos(var14 * 1.8F) * 0.015F;
         float var17 = Rotation.IllI11l1III();
         float var18 = 1.85F + this.random.nextFloat() * 0.45F;
         var12 -= (var12 - var2.I1lIlI1lI11I1lIIII()) % (var17 * var18);
         var13 -= (var13 - var2.lIl11l1I1lllI1I1l()) % (var17 * var18);
         float var19 = 32.0F + (float)Math.sin(var14 * 0.7F) * 6.0F;
         float var20 = 25.0F + (float)Math.cos(var14 * 0.8F) * 5.0F;
         var12 = var2.I1lIlI1lI11I1lIIII() + MathHelper.clamp(var12 - var2.I1lIlI1lI11I1lIIII(), -var19, var19);
         var13 = MathHelper.clamp(var2.lIl11l1I1lllI1I1l() + MathHelper.clamp(var13 - var2.lIl11l1I1lllI1I1l(), -var20, var20), -89.0F, 89.0F);
         return new Rotation(var12, var13);
      } else {
         throw new IllegalStateException();
      }
   }

   private void lI11l11I1II11II1IIl11() {
      if (GC.player.age % 500 == 0) {
         this.lIllI1I1I1l = new l1IIl11lI.IllI1l1l1();
         this.lI1lIIl1ll1I1I1lII111IIIIll1I = 1.0F;
         this.I1lIllII1lllI1l1II11I11 = System.currentTimeMillis();
      }
   }

   private float FriendPreferences(float var1) {
      var1 = MathHelper.clamp(var1, 0.0F, 1.0F);
      return var1 * var1 * var1 * (10.0F + var1 * (-15.0F + 6.0F * var1));
   }

   private float l11II1IIl1IIlIll1IIl(float var1, float var2) {
      return MathHelper.clamp(var1 / 90.0F, 0.2F, 1.0F) * var2;
   }

   private Rotation l1IIIIl1lII1IlIIIll1(LivingEntity var1, Rotation var2) {
      if (this.lI1l1111III1Il11IIIIl != var1.getId()) {
         this.lI1l1111III1Il11IIIIl = var1.getId();
         this.llI1llII11lI1IllllllIIl1 = 0;
         this.l11IlIIIlIlIl1llIIl1lll1l1I = 1 + this.random.nextInt(3);
      }

      Rotation var3 = this.l1IIl11lI(this.II1Il11l111II11IIl(var1, 0.52, 0.065));
      l1I11III1lllIII1l var4 = var2.CosmeticsConfig(var3);
      if (this.l11IlIIIlIlIl1llIIl1lll1l1I > 0) {
         this.l11IlIIIlIlIl1llIIl1lll1l1I--;
         return var2;
      }

      if (this.llI1llII11lI1IllllllIIl1 <= 0) {
         float var5 = Math.max(var4.lll1lI1llll1IIllIIIII1lll(), 0.01F);
         this.llI1llII11lI1IllllllIIl1 = MathHelper.clamp(2 + Math.round(var5 / this.l1I1IIl111Il1l1l(3.5F, 7.5F)), 2, 9);
         float var6 = var5 < 4.0F ? this.l1I1IIl111Il1l1l(0.35F, 0.7F) : this.l1I1IIl111Il1l1l(0.68F, 1.05F);
         this.lll11lIll1I1I = var4.l1llI1lI1l1I1lIIl1lIll() * var6 / this.llI1llII11lI1IllllllIIl1;
         this.lll1l1l1lI1II1l1l1 = var4.l1llIlI1Il() * var6 / this.llI1llII11lI1IllllllIIl1;
      }

      float var7 = 1.0F - (float)(this.llI1llII11lI1IllllllIIl1 - 1) / Math.max(this.llI1llII11lI1IllllllIIl1 + 1, 2);
      float var8 = 0.65F + 0.55F * (float)Math.sin(Math.PI * var7);
      this.llI1llII11lI1IllllllIIl1--;
      if (this.llI1llII11lI1IllllllIIl1 <= 0) {
         this.l11IlIIIlIlIl1llIIl1lll1l1I = this.random.nextFloat() < 0.22F ? 1 + this.random.nextInt(3) : 0;
      }

      return this.II1Il11l111II11IIl(var2, var2.I1lIlI1lI11I1lIIII() + this.lll11lIll1I1I * var8, var2.lIl11l1I1lllI1I1l() + this.lll1l1l1lI1II1l1l1 * var8);
   }

   private Box lIll1Il1lll111l11l1I1llllI(LivingEntity var1) {
      Box var2 = var1.getBoundingBox();
      double var3 = var1.isGliding() ? -0.5 : 0.1;
      double var5 = var1.isGliding() ? -0.5 : 0.1;
      return new Box(
         var2.minX + var2.getLengthX() * var3 / 2.0,
         var2.minY,
         var2.minZ + var2.getLengthZ() * var3 / 2.0,
         var2.maxX - var2.getLengthX() * var3 / 2.0,
         var2.maxY - var2.getLengthY() * var5,
         var2.maxZ - var2.getLengthZ() * var3 / 2.0
      );
   }

   private Rotation l11II1IIl1IIlIll1IIl(LivingEntity var1, Rotation var2) {
      Rotation var3 = this.l1IIl11lI(this.lIIIlI1III1(var1));
      l1I11III1lllIII1l var4 = var2.CosmeticsConfig(var3);
      float var5 = var4.l1llI1lI1l1I1lIIl1lIll();
      float var6 = var4.l1llIlI1Il();
      float var7 = (float)Math.hypot(var5, var6);
      boolean var8 = this.l1III1I1I11111lIl111IIl111();
      float var9 = var8 ? 0.4F : 1.0F;
      float var10 = Math.min(Math.abs(var5), (45.0F + this.IIl1IlII1III1IIl1IIl(0.0F, 0.5F)) * var9);
      float var11 = Math.min(Math.abs(var6), 20.0F * var9);
      float var12 = var2.I1lIlI1lI11I1lIIII();
      float var13 = var2.lIl11l1I1lllI1I1l();
      if (var7 > 0.5F) {
         boolean var14 = Math.abs(var6) >= var11;
         float var15 = var8 ? this.IIl1IlII1III1IIl1IIl(3.0F, 5.0F) : this.IIl1IlII1III1IIl1IIl(6.0F, 9.0F);
         float var16 = var8 ? this.IIl1IlII1III1IIl1IIl(12.0F, 18.0F) : this.IIl1IlII1III1IIl1IIl(25.0F, 35.0F);
         float var17 = Math.min(var7, var14 ? var16 : var15) / var7;
         if (!var14) {
            var17 = this.NetRegionManager(var17);
         }

         float var18 = var8 ? 3.0F : 15.0F;
         var13 = MathHelper.clamp(var2.lIl11l1I1lllI1I1l() + MathHelper.clamp(var6 * var17, -var18, var18), -89.0F, 90.0F);
         boolean var19 = Math.abs(var5) >= var10;
         var15 = var8 ? this.IIl1IlII1III1IIl1IIl(3.0F, 5.0F) : this.IIl1IlII1III1IIl1IIl(6.0F, 9.0F);
         var16 = var8 ? this.IIl1IlII1III1IIl1IIl(12.0F, 18.0F) : this.IIl1IlII1III1IIl1IIl(25.0F, 35.0F);
         float var20 = Math.min(var7, var19 ? var16 : var15) / var7;
         if (!var19) {
            var20 = this.NetRegionManager(var20);
         }

         var12 = var2.I1lIlI1lI11I1lIIII() + var5 * var20;
      }

      if (var7 < 5.0F) {
         float var21 = (float)(System.currentTimeMillis() % 12000L) / 1200.0F;
         float var23 = var8 ? 0.3F : 1.0F;
         var12 += MathHelper.sin(var21 * 2.0F * (float) (Math.PI * 2)) * 0.5F * var23 * (0.5F + this.random.nextFloat() * 0.5F);
      }

      return this.II1Il11l111II11IIl(var2, var12, var13);
   }

   private Rotation l1lll11l1l(LivingEntity var1, Rotation var2) {
      float var3 = Rotation.IllI11l1III();
      double var4 = Math.sin(System.currentTimeMillis() / 150.0) * 0.15;
      double var6 = Math.cos(System.currentTimeMillis() / 150.0) * 0.15;
      Vec3d var8 = var1.getEntityPos().add(0.0, MathHelper.clamp(GC.player.getEyeY() - var1.getY(), 0.0, var1.getHeight() * 0.8), 0.0).add(var4, var6, var4);
      l1I11III1lllIII1l var9 = var2.CosmeticsConfig(this.l1IIl11lI(var8));
      float var10 = (float)Math.hypot(var9.l1llI1lI1l1I1lIIl1lIll(), var9.l1llIlI1Il());
      float var11 = MathHelper.clamp(var10 / 18.0F, 0.2F, 0.95F);
      float var12 = var2.I1lIlI1lI11I1lIIII() + Math.round(var9.l1llI1lI1l1I1lIIl1lIll() * var11 / var3) * var3;
      float var13 = var2.lIl11l1I1lllI1I1l() + Math.round(var9.l1llIlI1Il() * var11 / var3) * var3;
      return new Rotation(var12, var13);
   }

   private float Animation(float var1, float var2, float var3) {
      return var1 + MathHelper.wrapDegrees(var2 - var1) * MathHelper.clamp(var3, 0.0F, 1.0F);
   }

   private Rotation lIIl11l111lIIl1ll(LivingEntity var1) {
      Box var2 = var1.getBoundingBox();
      Vec3d var3 = new Vec3d(
         MathHelper.lerp(this.random.nextDouble(), var2.minX, var2.maxX),
         MathHelper.lerp(this.random.nextDouble(), var2.minY, var2.maxY),
         MathHelper.lerp(this.random.nextDouble(), var2.minZ, var2.maxZ)
      );
      double var4 = System.currentTimeMillis() / 500.0;
      return this.l1IIl11lI(var3.add(Math.sin(var4) * 0.15, Math.cos(var4 * 1.2) * 0.2, Math.cos(var4 * 0.8) * 0.15));
   }

   private Vec3d II1Il11l111II11IIl(LivingEntity var1, double var2, double var4) {
      Box var6 = var1.getBoundingBox();
      double var7 = MathHelper.clamp(var1.getX() + this.l1I1IIl111Il1l1l((float)(-var4), (float)var4) * var6.getLengthX(), var6.minX, var6.maxX);
      double var9 = MathHelper.clamp(
         var6.minY + var6.getLengthY() * var2 + this.l1I1IIl111Il1l1l((float)(-var4), (float)var4) * var6.getLengthY(), var6.minY, var6.maxY
      );
      double var11 = MathHelper.clamp(var1.getZ() + this.l1I1IIl111Il1l1l((float)(-var4), (float)var4) * var6.getLengthZ(), var6.minZ, var6.maxZ);
      return new Vec3d(var7, var9, var11);
   }

   private boolean l1III1I1I11111lIl111IIl111() {
      return !GC.world.isAir(GC.player.getBlockPos().up())
         || !GC.world.isAir(GC.player.getBlockPos().west())
         || !GC.world.isAir(GC.player.getBlockPos().east())
         || !GC.world.isAir(GC.player.getBlockPos().north())
         || !GC.world.isAir(GC.player.getBlockPos().south());
   }

   private void ll1l11llIIlIlIlIl1() {
      this.llIl1Illlll1IIll = false;
      this.I1IIllIIIll111III1IllIIl1I1Ill = false;
      this.ll1lI1IIllIlIl = 1.0F;
      this.lIllI1I1I1l = new l1IIl11lI.IllI1l1l1();
      this.lI1lIIl1ll1I1I1lII111IIIIll1I = 1.0F;
      this.I1lIllII1lllI1l1II11I11 = System.currentTimeMillis();
      this.lIl11Ill1111111l1llII11lllI = this.I1lIllII1lllI1l1II11I11;
      this.IIl1Il1llI11l11I = Integer.MIN_VALUE;
      this.I1IIIlIIl1IllIlll1lIlllIII1I1 = false;
      this.l11l11lIlII1l = false;
      this.Il1lIIIl1IlI = Integer.MIN_VALUE;
      this.Ill1I111II1I11I1lI1111lII1 = 0.0F;
      this.IlI1I1IIIl111l1I11I = 0.0F;
      this.lI1I1l1IlIlIIIIlIIllIIII = Integer.MIN_VALUE;
      this.ll1ll1l11IlIlIlIIIl = Integer.MIN_VALUE;
      this.lI1lI11Ill = Integer.MIN_VALUE;
      this.I1lI111IIlIl = Integer.MIN_VALUE;
      this.ll1IllllIl111lI1l1II1IlIII = Integer.MIN_VALUE;
      this.Il1lIl1lIIlllIlIl11 = Integer.MIN_VALUE;
      this.IIllII1lII1l11IIlI1111 = Integer.MIN_VALUE;
      this.lI1l1111III1Il11IIIIl = Integer.MIN_VALUE;
      this.I1lIIIlI1l1l1l1Il1 = Integer.MIN_VALUE;
      this.l1IIIl1I1I1lI111lI = Integer.MIN_VALUE;
      this.llIIlI11lI = new l1IIl11lI.l1I1IlllIlI[12];
      this.I1111Il1I1I1ll1l11lIIIlII1Il = new l1IIl11lI.II1Il11l111II11IIl[10];
   }

   private float NetRegionManager(float var1) {
      return var1 * (0.5F + 0.5F * var1);
   }

   private float[] IlllIlllllllIIlI1lI11I11lIll(float var1) {
      this.ll11l1ll1 = this.ll11l1ll1 + (0.031F + this.random.nextFloat() * 0.021F);
      this.I1I11IIlIl = this.I1I11IIlIl + (0.057F + this.random.nextFloat() * 0.014F);
      float var2 = 1.35F * MathHelper.clamp(var1 / 5.0F, 0.2F, 1.0F);
      float var3 = ((float)Math.sin(this.ll11l1ll1 * 1.05) * 0.33F + (float)Math.sin(this.I1I11IIlIl * 1.31 + 0.48) * 0.29F) * var2;
      float var4 = ((float)Math.cos(this.ll11l1ll1 * 0.62 + 1.1) * 0.24F + (float)Math.cos(this.I1I11IIlIl * 1.87 + 2.05) * 0.2F) * var2 * 0.46F;
      var3 += (this.random.nextFloat() - 0.5F) * var2 * 0.1F;
      var4 += (this.random.nextFloat() - 0.5F) * var2 * 0.07F;
      return new float[]{var3, var4};
   }

   private void I1l11IIlIIIll1l1lI1II(LivingEntity var1) {
      Box var2 = var1.getBoundingBox();
      this.ll1l1II1II1Il = (Math.random() - 0.5) * var2.getLengthX() * 0.15;
      this.lI1IlI1I111 = (Math.random() - 0.5) * var2.getLengthY() * 0.09;
      this.IIIlll1lIl1l1I1II1l1l1Il1I = (Math.random() - 0.5) * var2.getLengthZ() * 0.15;
   }

   private Rotation l1I1IIl111Il1l1l(LivingEntity var1, Rotation var2) {
      Rotation var3 = this.l1IIl11lI(this.II1Il11l111II11IIl(var1, 0.5, 0.05));
      long var4 = System.currentTimeMillis();
      if (this.ll1IllllIl111lI1l1II1IlIII != var1.getId()) {
         this.ll1IllllIl111lI1l1II1IlIII = var1.getId();
         this.l11IIllIIl1l = var4 + 55L + this.random.nextInt(115);
         this.lI1llI1llll111IIIIlll1 = 0L;
         this.I11I11111lIl1 = 0.0F;
      }

      if (var4 < this.l11IIllIIl1l) {
         return this.II1Il11l111II11IIl(
            var2, var2.I1lIlI1lI11I1lIIII() + this.l1I1IIl111Il1l1l(-0.08F, 0.08F), var2.lIl11l1I1lllI1I1l() + this.l1I1IIl111Il1l1l(-0.05F, 0.05F)
         );
      }

      if (this.lI1llI1llll111IIIIlll1 <= 0L
         || var4 >= this.I11111lI1IlIllll11l11l11I11I + this.lI1llI1llll111IIIIlll1
         || this.I1ll11Ill1l.IIIl1lIl1I1111llIlI1IIlIlI(var3) > 2.5F) {
         float var6 = Math.max(var2.IIIl1lIl1I1111llIlI1IIlIlI(var3), 0.01F);
         this.ll111lI1III11 = var2;
         this.I1ll11Ill1l = var3;
         this.I11111lI1IlIllll11l11l11I11I = var4;
         this.lI1llI1llll111IIIIlll1 = (long)MathHelper.clamp(75.0F + var6 * 4.2F + this.l1I1IIl111Il1l1l(-20.0F, 35.0F), 90.0F, 520.0F);
      }

      float var12 = MathHelper.clamp((float)(var4 - this.I11111lI1IlIllll11l11l11I11I) / (float)Math.max(this.lI1llI1llll111IIIIlll1, 1L), 0.0F, 1.0F);
      float var7 = var12 * var12 * var12 * (10.0F + var12 * (-15.0F + 6.0F * var12));
      l1I11III1lllIII1l var8 = this.ll111lI1III11.CosmeticsConfig(this.I1ll11Ill1l);
      this.I11I11111lIl1 = this.I11I11111lIl1 * 0.72F + this.l1I1IIl111Il1l1l(-0.12F, 0.12F);
      float var9 = (float)Math.sin(Math.PI * var12);
      float var10 = this.ll111lI1III11.I1lIlI1lI11I1lIIII() + var8.l1llI1lI1l1I1lIIl1lIll() * var7 + this.I11I11111lIl1 * var9;
      float var11 = this.ll111lI1III11.lIl11l1I1lllI1I1l() + var8.l1llIlI1Il() * var7 + this.I11I11111lIl1 * 0.45F * var9;
      return this.II1Il11l111II11IIl(var2, var10, var11);
   }

   private void II1Il11l111II11IIl(int var1, l1IIl11lI.II1Il11l111II11IIl var2, Rotation var3, Rotation var4, float var5) {
      var2.lll1lIl1I1II11llllIl1llllllI = this.II1Il11l111II11IIl(var1, var5);
      var2.Il11IIlll1111Il1 = 0;
      var2.ll11lIIlII = var3;
      var2.IIlllIIIlI1l = var4;
      var2.Il1lIIIIlI1I1IllI1 = this.l1I1IIl111Il1l1l(0.18F, 0.84F);
      var2.Il1IlIIl1lI111lll1l1IlIll = false;
      var2.IlII11I1lI1Ill1Ill1l1l = var1 != 4 || this.random.nextFloat() < 0.72F;
      var2.l11l11IIllIl11 = var1 != 4 || this.random.nextFloat() < 0.61F;
      var2.I11IlllIIlII1Il1I1I1II1lIIl = var1 == 4 ? this.random.nextInt(4) : 0;
      if (var1 == 2 || var1 == 6) {
         l1I11III1lllIII1l var6 = var3.CosmeticsConfig(var4);
         float var7 = MathHelper.clamp(var5 / 70.0F, 0.2F, 1.0F);
         float var8 = Math.copySign(
            this.l1I1IIl111Il1l1l(0.45F, 3.2F) * var7,
            var6.l1llI1lI1l1I1lIIl1lIll() == 0.0F ? (this.random.nextBoolean() ? 1.0F : -1.0F) : var6.l1llI1lI1l1I1lIIl1lIll()
         );
         float var9 = Math.copySign(
            this.l1I1IIl111Il1l1l(0.2F, 1.35F) * var7, var6.l1llIlI1Il() == 0.0F ? (this.random.nextBoolean() ? 1.0F : -1.0F) : var6.l1llIlI1Il()
         );
         var2.IIlllIIIlI1l = new Rotation(var4.I1lIlI1lI11I1lIIII() + var8, var4.lIl11l1I1lllI1I1l() + var9);
      }
   }

   private Vec3d II1Il11l111II11IIl(Box var1, Vec3d var2) {
      return new Vec3d(
         MathHelper.clamp(var2.x, var1.minX, var1.maxX), MathHelper.clamp(var2.y, var1.minY, var1.maxY), MathHelper.clamp(var2.z, var1.minZ, var1.maxZ)
      );
   }

   private Rotation II1Il11l111II11IIl(
      int var1, LivingEntity var2, Rotation var3, Rotation var4, l1IIl11lI.l1I1IlllIlI var5, long var6
   ) {
      l1I11III1lllIII1l var8 = var3.CosmeticsConfig(var4);
      float var9 = var8.l1llI1lI1l1I1lIIl1lIll();
      float var10 = var8.l1llIlI1Il();
      float var11 = Math.max(var8.lll1lI1llll1IIllIIIII1lll(), 1.0E-4F);
      var5.I1II1l1l1ll1I1II1l = var5.I1II1l1l1ll1I1II1l * (0.72F + var1 % 3 * 0.06F) + this.l1I1IIl111Il1l1l(-0.055F, 0.055F);
      var5.lIll111I1111l1IlII1llIII = var5.lIll111I1111l1IlII1llIII * (0.68F + var1 % 4 * 0.05F) + this.l1I1IIl111Il1l1l(-0.035F, 0.035F);
      float var12;
      float var13;
      switch (var1) {
         case 0:
            float var32 = (float)Math.sin(MathHelper.clamp(var11 / 75.0F, 0.0F, 1.0F) * Math.PI * 0.5);
            float var40 = MathHelper.lerp(var32, 0.45F, 60.0F);
            var12 = var9 / var11 * Math.min(var11, var40);
            var13 = var10 / var11 * Math.min(var11, var40 * 0.67F);
            break;
         case 1:
            float var31 = 1.0F - (float)Math.exp(-0.085F * var11);
            float var39 = 0.35F + var31 * 59.65F;
            var12 = Math.copySign(Math.min(Math.abs(var9), var39), var9);
            var13 = Math.copySign(Math.min(Math.abs(var10), var39 * 0.67F), var10);
            break;
         case 2:
            float var30 = 1.0F / (1.0F + (float)Math.exp(-0.13F * (var11 - 17.0F)));
            float var38 = 0.5F + var30 * 59.5F;
            var12 = var9 / var11 * Math.min(var11, var38);
            var13 = var10 / var11 * Math.min(var11, var38 * 0.67F);
            break;
         case 3:
            float var29 = 0.17F + MathHelper.clamp(var11 / 100.0F, 0.0F, 0.11F);
            var5.llllI1ll111I1l1lI1Ill11 = var5.llllI1ll111I1l1lI1Ill11 * 0.31F + var9 * var29;
            var5.l111l1l1llIl1ll1lIl111111l = var5.l111l1l1llIl1ll1lIl111111l * 0.36F + var10 * var29 * 0.76F;
            var12 = MathHelper.clamp(var5.llllI1ll111I1l1lI1Ill11, -60.0F, 60.0F);
            var13 = MathHelper.clamp(var5.l111l1l1llIl1ll1lIl111111l, -40.0F, 40.0F);
            break;
         case 4:
            float var28 = var11 > 35.0F ? 0.24F : 0.12F;
            var5.llllI1ll111I1l1lI1Ill11 = var5.llllI1ll111I1l1lI1Ill11 * 0.58F + var9 * var28;
            var5.l111l1l1llIl1ll1lIl111111l = var5.l111l1l1llIl1ll1lIl111111l * 0.62F + var10 * var28 * 0.68F;
            var12 = MathHelper.clamp(var5.llllI1ll111I1l1lI1Ill11, -60.0F, 60.0F);
            var13 = MathHelper.clamp(var5.l111l1l1llIl1ll1lIl111111l, -40.0F, 40.0F);
            break;
         case 5:
            if (var5.IlIII1lIllIl11I1II11l1I <= 0L
               || var6 >= var5.Il1Il1llIllIIl11lI1ll1I1 + var5.IlIII1lIllIl11I1II11l1I
               || var5.IIlllIIIlI1l.IIIl1lIl1I1111llIlI1IIlIlI(var4) > 3.5F) {
               var5.ll11lIIlII = var3;
               var5.IIlllIIIlI1l = var4;
               var5.Il1Il1llIllIIl11lI1ll1I1 = var6;
               var5.IlIII1lIllIl11I1II11l1I = (long)MathHelper.clamp(95.0F + var11 * 5.0F + this.l1I1IIl111Il1l1l(-25.0F, 55.0F), 110.0F, 650.0F);
            }

            float var27 = MathHelper.clamp((float)(var6 - var5.Il1Il1llIllIIl11lI1ll1I1) / (float)var5.IlIII1lIllIl11I1II11l1I, 0.0F, 1.0F);
            float var37 = var27 * var27 * (3.0F - 2.0F * var27);
            l1I11III1lllIII1l var41 = var5.ll11lIIlII.CosmeticsConfig(var5.IIlllIIIlI1l);
            float var17 = var5.ll11lIIlII.I1lIlI1lI11I1lIIII() + var41.l1llI1lI1l1I1lIIl1lIll() * var37;
            float var18 = var5.ll11lIIlII.lIl11l1I1lllI1I1l() + var41.l1llIlI1Il() * var37;
            var12 = MathHelper.wrapDegrees(var17 - var3.I1lIlI1lI11I1lIIII());
            var13 = var18 - var3.lIl11l1I1lllI1I1l();
            break;
         case 6:
            var5.II1II1ll1I1II11l1lll1 = var5.II1II1ll1I1II11l1lll1 + (0.28F + MathHelper.clamp(var11 / 180.0F, 0.0F, 0.22F));
            float var26 = 0.35F + (0.5F - 0.5F * (float)Math.cos(var5.II1II1ll1I1II11l1lll1)) * 0.95F;
            float var36 = Math.min(var11, 46.0F * var26);
            var12 = var9 / var11 * var36;
            var13 = var10 / var11 * var36 * 0.67F;
            break;
         case 7:
            float var25 = MathHelper.clamp((float)Math.pow(var11, 0.67) * 3.9F, 0.35F, 60.0F);
            var12 = var9 / var11 * Math.min(var11, var25);
            var13 = var10 / var11 * Math.min(var11, var25 * 0.67F);
            break;
         case 8:
            float var24 = this.Ill111IlI11l(var2) * 0.38F;
            if (var11 <= Math.max(var24, 0.35F)) {
               var5.llllI1ll111I1l1lI1Ill11 *= 0.25F;
               var5.l111l1l1llIl1ll1lIl111111l *= 0.25F;
               return var3;
            }

            float var35 = MathHelper.clamp((var11 - var24) * 1.8F, 0.35F, 60.0F);
            var12 = var9 / var11 * Math.min(var11, var35);
            var13 = var10 / var11 * Math.min(var11, var35 * 0.67F);
            break;
         case 9:
            float var23 = 1.0F - (float)Math.exp(-0.11F * Math.abs(var9));
            float var34 = 1.0F - (float)Math.exp(-0.065F * Math.abs(var10));
            var12 = Math.copySign(Math.min(Math.abs(var9), 0.4F + var23 * 59.6F), var9);
            var13 = Math.copySign(Math.min(Math.abs(var10), 0.3F + var34 * 39.7F), var10);
            break;
         case 10:
            float var22 = (float)(var6 - var5.lllIlIIlIl) / 1000.0F;
            float var15 = MathHelper.clamp(1.0F - var22 / 14.0F, 0.58F, 1.0F);
            float var16 = MathHelper.clamp(var11 * 1.45F, 0.4F, 60.0F) * var15;
            var5.I1II11l1l1IIIII1I = var5.I1II11l1l1IIIII1I + this.l1I1IIl111Il1l1l(-0.012F, 0.012F);
            var5.I1II11l1l1IIIII1I *= 0.985F;
            var12 = var9 / var11 * Math.min(var11, var16) + var5.I1II11l1l1IIIII1I;
            var13 = var10 / var11 * Math.min(var11, var16 * 0.68F) + var5.I1II11l1l1IIIII1I * 0.32F;
            break;
         default:
            if (var5.ll1l11I11l111IlIIIIll1IIl1lI <= 0) {
               var5.ll1l11I11l111IlIIIIll1IIl1lI = 2 + this.random.nextInt(7);
               float var14 = var11 < 5.0F ? this.l1I1IIl111Il1l1l(0.35F, 0.75F) : this.l1I1IIl111Il1l1l(0.72F, 1.08F);
               var5.Il1l11l1llll1IIIIIl1lI = var9 * var14 / var5.ll1l11I11l111IlIIIIll1IIl1lI;
               var5.llII1lI1Ill11Il1lI = var10 * var14 / var5.ll1l11I11l111IlIIIIll1IIl1lI;
            }

            float var21 = 0.72F + 0.38F * (float)Math.sin(Math.PI / Math.max(var5.ll1l11I11l111IlIIIIll1IIl1lI, 2));
            var12 = var5.Il1l11l1llll1IIIIIl1lI * var21;
            var13 = var5.llII1lI1Ill11Il1lI * var21;
            var5.ll1l11I11l111IlIIIIll1IIl1lI--;
      }

      float var33 = MathHelper.clamp(1.0F - var11 / 35.0F, 0.18F, 1.0F);
      var12 = MathHelper.clamp(var12 + var5.I1II1l1l1ll1I1II1l * var33, -60.0F, 60.0F);
      var13 = MathHelper.clamp(var13 + var5.lIll111I1111l1IlII1llIII * var33, -40.0F, 40.0F);
      return this.II1Il11l111II11IIl(var3, var3.I1lIlI1lI11I1lIIII() + var12, var3.lIl11l1I1lllI1I1l() + var13);
   }

   private void Animation(LivingEntity var1) {
      Box var2 = var1.getBoundingBox();
      this.lll1IlI1lllIl1I111l1l1IIII = MathHelper.clamp(this.random.nextGaussian() * 0.15, -0.5, 0.5) * var2.getLengthX() * 0.4;
      this.llII1IlI1lIII111lIl11ll = MathHelper.clamp(this.random.nextGaussian() * 0.15, -0.5, 0.5) * var2.getLengthY() * 0.4;
      this.I11IlIl1111l11I1II11lIl11I11l = MathHelper.clamp(this.random.nextGaussian() * 0.15, -0.5, 0.5) * var2.getLengthZ() * 0.4;
   }

   private Rotation ItemFilter(LivingEntity var1, Rotation var2) {
      if (this.l1IIIl1I1I1lI111lI != var1.getId()) {
         this.l1IIIl1I1I1lI111lI = var1.getId();
         this.IlIIl11l11111Ill11l = var2.I1lIlI1lI11I1lIIII();
         this.llI111IIIIlI1 = var2.lIl11l1I1lllI1I1l();
         this.lll1IllI1Il1lI1IIIIl1 = this.Il1llI1lIl11l1III = this.IlIIl11l11111Ill11l;
         this.l1ll111lIlII = this.III11II1I1II11lIlI1lIl111I1IIl = this.llI111IIIIlI1;
         this.III1ll1llI = this.l1IlIll1lllIIl1IllII = 0.0F;
         this.IIllII1lII1l1lI11lIl1ll = this.l1lllII1lll1l1lI1 = 0.0F;
         this.Animation(var1);
         float var3 = var2.IIIl1lIl1I1111llIlI1IIlIlI(this.l1IIl11lI(var1.getBoundingBox().getCenter()));
         int var4 = var3 > 130.0F ? 140 : (var3 > 70.0F ? 90 : (var3 > 30.0F ? 45 : 12));
         int var5 = var3 > 130.0F ? 30 : (var3 > 70.0F ? 20 : (var3 > 30.0F ? 15 : 5));
         this.I11lIIlIl = Math.max(5, Math.round((var4 + (float)this.random.nextGaussian() * var5) * 0.275F));
         this.Il1II1IlII1I1II = System.currentTimeMillis();
         this.llIllIl11lIllIl1lI1 = false;
         this.ll1lI1llI1l = this.lIl1IIlIIIl11IIl = 0;
         this.I11l1IIl1I1lI1I = var1.hurtTime;
      }

      float var19 = this.lIIlI1IIlI1III1IIll1lI1I1ll();
      if (!this.llIllIl11lIllIl1lI1) {
         if (System.currentTimeMillis() - this.Il1II1IlII1I1II < this.I11lIIlIl) {
            float var21 = this.lll1IllI1Il1lI1IIIIl1 + (float)this.random.nextGaussian() * 0.15F;
            float var23 = MathHelper.clamp(this.l1ll111lIlII + (float)this.random.nextGaussian() * 0.1F, -89.0F, 89.0F);
            return this.l1IIl11lI(var21, var23, var19);
         }

         this.llIllIl11lIllIl1lI1 = true;
      }

      Vec3d var20 = GC.player.getEyePos();
      Vec3d var22 = var1.getBoundingBox().getCenter();
      float var6 = (float)var20.distanceTo(var22);
      float var7 = MathHelper.clamp(var6 / 4.5F, 0.25F, 1.0F);
      this.IIllII1lII1l1lI11lIl1ll = (this.IIllII1lII1l1lI11lIl1ll + (float)this.random.nextGaussian() * 0.4F * var7) * 0.85F;
      this.l1lllII1lll1l1lI1 = (this.l1lllII1lll1l1lI1 + (float)this.random.nextGaussian() * 0.3F * var7) * 0.85F;
      if (var1.hurtTime > this.I11l1IIl1I1lI1I && var1.hurtTime > 0) {
         this.ll1lI1llI1l = 1;
         this.lIl1IIlIIIl11IIl = 0;
         this.ll11l11Ill1lI1III1 = this.llI111IIIIlI1;
      }

      this.I11l1IIl1I1lI1I = var1.hurtTime;
      if (this.ll1lI1llI1l > 0) {
         this.lIl1IIlIIIl11IIl++;
         if (this.ll1lI1llI1l == 1) {
            float var24 = this.UserSearchApi(MathHelper.clamp(this.lIl1IIlIIIl11IIl / 25.0F, 0.0F, 1.0F));
            this.llI111IIIIlI1 = MathHelper.lerp(var24, this.ll11l11Ill1lI1III1, -89.0F);
            if (this.lIl1IIlIIIl11IIl >= 25) {
               this.ll1lI1llI1l = 2;
               this.lIl1IIlIIIl11IIl = 0;
            }
         } else {
            float var25 = this.lIIll1llIll11I11Il(MathHelper.clamp(this.lIl1IIlIIIl11IIl / 20.0F, 0.0F, 1.0F));
            this.llI111IIIIlI1 = MathHelper.lerp(var25, -89.0F, this.ll11l11Ill1lI1III1);
            if (this.lIl1IIlIIIl11IIl >= 20) {
               this.ll1lI1llI1l = this.lIl1IIlIIIl11IIl = 0;
            }
         }

         return this.l1IIl11lI(this.IlIIl11l11111Ill11l + this.IIllII1lII1l1lI11lIl1ll, this.llI111IIIIlI1 + this.l1lllII1lll1l1lI1, var19);
      } else {
         if (this.random.nextDouble() < 0.015) {
            this.Animation(var1);
         }

         Vec3d var8 = new Vec3d(var1.getX() - var1.lastX, var1.getY() - var1.lastY, var1.getZ() - var1.lastZ);
         int var9 = !GC.player.isGliding() && !var1.isGliding() ? 2 : 0;
         Vec3d var10 = var22.add(var8.multiply(var9)).add(this.lll1IlI1lllIl1I111l1l1IIII, this.llII1IlI1lIII111lIl11ll, this.I11IlIl1111l11I1II11lIl11I11l);
         Rotation var11 = this.l1IIl11lI(var10);
         float var12 = MathHelper.wrapDegrees(var11.I1lIlI1lI11I1lIIII() - this.IlIIl11l11111Ill11l);
         float var13 = var11.lIl11l1I1lllI1I1l() - this.llI111IIIIlI1;
         float var14 = 1.0F;
         if (GC.player.isGliding()) {
            float var15 = Math.abs(var12) + Math.abs(var13);
            if (var15 > 120.0F) {
               var14 = 0.18F;
            } else if (var15 > 80.0F) {
               var14 = MathHelper.lerp(this.lIIll1llIll11I11Il((var15 - 80.0F) / 40.0F), 0.35F, 0.18F);
            } else if (var15 > 25.0F) {
               var14 = MathHelper.lerp(this.lIIll1llIll11I11Il((var15 - 25.0F) / 55.0F), 0.65F, 0.35F);
            } else {
               var14 = 0.65F + 0.35F * (1.0F - var15 / 25.0F);
            }
         } else if (GC.options.forwardKey.isPressed() || this.I1I1lI111lII1(var1)) {
            var14 = 0.78F;
         }

         float var26 = (0.13F + (float)Math.abs(this.random.nextGaussian()) * 0.024F) * var14;
         float var16 = 0.62F + 0.1F * (1.0F - var14);
         float var17 = (float)Math.sqrt(var12 * var12 + var13 * var13);
         if (var17 > 32.0F) {
            var26 += 0.064F * var14;
         } else if (var17 < 4.2F) {
            var26 *= 0.48F;
         }

         var26 += MathHelper.clamp((var6 - 1.6F) / 7.5F, 0.0F, 0.045F) * var14;
         this.III1ll1llI = this.l1I1IlllIlI(var12, this.III1ll1llI, var26, var16, true);
         this.l1IlIll1lllIIl1IllII = this.l1I1IlllIlI(var13, this.l1IlIll1lllIIl1IllII, var26 * 0.87F, var16, false);
         this.III1ll1llI = this.lIIIlI1III1(this.III1ll1llI, 55.0F);
         this.l1IlIll1lllIIl1IllII = this.lIIIlI1III1(this.l1IlIll1lllIIl1IllII, 40.0F);
         this.IlIIl11l11111Ill11l = this.IlIIl11l11111Ill11l + this.III1ll1llI;
         this.llI111IIIIlI1 = MathHelper.clamp(this.llI111IIIIlI1 + this.l1IlIll1lllIIl1IllII, -89.0F, 89.0F);
         float var18 = GC.player.isGliding() ? 0.6F + var14 * 0.38F : 0.98F;
         this.Il1llI1lIl11l1III = this.Animation(this.Il1llI1lIl11l1III, this.IlIIl11l11111Ill11l, var18);
         this.III11II1I1II11lIlI1lIl111I1IIl = this.Animation(this.III11II1I1II11lIlI1lIl111I1IIl, this.llI111IIIIlI1, var18 * 0.95F);
         return this.l1IIl11lI(this.Il1llI1lIl11l1III + this.IIllII1lII1l1lI11lIl1ll, this.III11II1I1II11lIlI1lIl111I1IIl + this.l1lllII1lll1l1lI1, var19);
      }
   }

   private Vec3d IIl1IlII1III1IIl1IIl(LivingEntity var1) {
      Vec3d var2 = this.lIIIlI1III1(var1);
      Box var3 = var1.getBoundingBox();
      return new Vec3d(var2.x, MathHelper.clamp(MathHelper.lerp(0.5, GC.player.getY(), var1.getEyeY()), var3.minY, var3.maxY), var2.z);
   }

   private Vec3d II1Il11l111II11IIl(Box var1, double var2, double var4) {
      return this.II1Il11l111II11IIl(
         var1,
         new Vec3d(
            var1.getCenter().x + this.random.nextGaussian() * var1.getLengthX() * var4,
            var1.minY + var1.getLengthY() * var2 + this.random.nextGaussian() * var1.getLengthY() * var4 * 0.45,
            var1.getCenter().z + this.random.nextGaussian() * var1.getLengthZ() * var4
         )
      );
   }

   private float IIl1IlII1III1IIl1IIl(float var1, float var2) {
      return MathHelper.lerp(this.II1l111II1Il11II111llllIl1.nextFloat(), var1, var2);
   }

   private Rotation II1Il11l111II11IIl(Rotation var1, Rotation var2, float var3, float var4) {
      l1I11III1lllIII1l var5 = var1.CosmeticsConfig(var2);
      return new Rotation(
         var1.I1lIlI1lI11I1lIIII() + MathHelper.clamp(var5.l1llI1lI1l1I1lIIl1lIll(), -var3, var3),
         var1.lIl11l1I1lllI1I1l() + MathHelper.clamp(var5.l1llIlI1Il(), -var4, var4)
      );
   }

   private float l1I1IlllIlI(float var1, float var2, float var3, float var4, boolean var5) {
      if (var5 && Math.abs(var1) > 45.0F) {
         var3 *= 1.2F;
         var4 *= 0.8F;
      }

      return var2 + var1 * var3 - var2 * var4;
   }

   private Rotation l1I1IlllIlI(LivingEntity var1, Rotation var2) {
      this.lI11l11I1II11II1IIl11();
      Rotation var3 = this.l1IIl11lI(this.IIl1IlII1III1IIl1IIl(var1));
      boolean var4 = System.currentTimeMillis() - this.lIl11Ill1111111l1llII11lllI >= 300L;
      float var5 = var3.I1lIlI1lI11I1lIIII();
      float var6 = var3.lIl11l1I1lllI1I1l();
      if (var4) {
         if (GC.player.isSprinting()) {
            var5 += 5.0F;
            var6 -= 10.0F;
         } else {
            var5 -= 5.0F;
         }
      }

      long var7 = System.currentTimeMillis() - this.I1lIllII1lllI1l1II11I11;
      var5 += (float)this.lIllI1I1I1l.l1IIIIl1lII1IlIIIll1(var7 * 5.0E-4) * 25.0F * this.lI1lIIl1ll1I1I1lII111IIIIll1I;
      var6 += (float)this.lIllI1I1I1l.l1lll11l1l(var7 * 5.0E-4, 10.0) * 25.0F * this.lI1lIIl1ll1I1I1lII111IIIIll1I;
      this.l1I1IlllIlI(var2, var3);
      return new Rotation(var5, var6);
   }

   private float CloudManager(float var1) {
      var1 = MathHelper.clamp(var1, 0.0F, 1.0F);
      return var1 < 0.5F ? 2.0F * var1 * var1 : 1.0F - (float)Math.pow(-2.0F * var1 + 2.0F, 2.0) / 2.0F;
   }

   private Rotation l1IIl11lI(LivingEntity var1, Rotation var2) {
      this.lI11l11I1II11II1IIl11();
      boolean var3 = var1.getBoundingBox().expand(1.0).intersects(GC.player.getBoundingBox());
      Vec3d var4 = this.lIIIlI1III1(var1);
      Rotation var5 = this.l1IIl11lI(this.IIl1IlII1III1IIl1IIl(var1));
      Rotation var6 = this.l1IIl11lI(var4);
      if (var3) {
         var5 = this.l1IIl11lI(var1.getEntityPos().add(0.0, 0.5, 0.0));
      }

      if (!lIIII11lIIl1.II1Il11l111II11IIl(16.0, var5, var1) && GC.player.getEyePos().distanceTo(var1.getEyePos()) > 3.0) {
         var5 = new Rotation(var5.I1lIlI1lI11I1lIIII(), var6.lIl11l1I1lllI1I1l() + 10.0F);
      }

      boolean var7 = System.currentTimeMillis() - this.lIl11Ill1111111l1llII11lllI >= (var3 ? 500L : 200L);
      float var8 = var5.I1lIlI1lI11I1lIIII();
      float var9 = var5.lIl11l1I1lllI1I1l();
      l1I11III1lllIII1l var10 = var2.CosmeticsConfig(var5);
      boolean var11 = GC.world.getBlockState(GC.player.getBlockPos().up(2)).isAir();
      if (!GC.player.isSprinting() && var7 && var11) {
         var8 += 10.0F;
         var9 -= 20.0F;
      }

      float var12 = Math.max(
            (90.0F - Math.abs(var10.l1llI1lI1l1I1lIIl1lIll()))
               / (!GC.player.isSprinting() && var7 ? 5.0F : (var7 ? (GC.player.fallDistance > 0.0 ? 25.0F : 10.0F) : 60.0F)),
            this.l1I1IIl111Il1l1l(1.0F, 5.0F)
         )
         * this.l1I1IIl111Il1l1l(0.9F, 1.1F);
      float var13 = Math.abs(var10.l1llIlI1Il())
         / (!GC.player.isSprinting() && var7 ? 5.0F : (var7 ? (GC.player.fallDistance > 0.0 ? 25.0F : 10.0F) : 40.0F))
         * this.l1I1IIl111Il1l1l(0.9F, 1.1F);
      long var14 = System.currentTimeMillis() - this.I1lIllII1lllI1l1II11I11;
      var8 += (float)this.lIllI1I1I1l.l1IIIIl1lII1IlIIIll1(var14 * 5.0E-4) * 25.0F * this.lI1lIIl1ll1I1I1lII111IIIIll1I;
      var9 += (float)this.lIllI1I1I1l.l1lll11l1l(var14 * 5.0E-4, 10.0) * 25.0F * this.lI1lIIl1ll1I1I1lII111IIIIll1I;
      this.l1I1IlllIlI(var2, var5);
      return this.II1Il11l111II11IIl(var2, new Rotation(var8, var9), var12 * 25.0F, var13 * 25.0F);
   }

   private Rotation IIl1IlII1III1IIl1IIl(LivingEntity var1, Rotation var2) {
      if (this.I1lI111IIlIl != var1.getId()) {
         this.I1lI111IIlIl = var1.getId();
         this.IIIII1I1II1llII = Vec3d.ZERO;
         this.I11lI1l1llIIlIIIl1ll = 0L;
         this.lI11lI11I111I = this.Ill1II1lI1Il11IIIIIl1I1lllI = 0.0F;
         this.llll11IIII = 1;
      }

      Box var3 = var1.getBoundingBox();
      long var4 = System.currentTimeMillis();
      if (var4 >= this.I11lI1l1llIIlIIIl1ll || this.IIIII1I1II1llII.equals(Vec3d.ZERO)) {
         Vec3d var6 = new Vec3d(
            ThreadLocalRandom.current().nextDouble(-var3.getLengthX() * 0.19, var3.getLengthX() * 0.19),
            var3.getLengthY() * 0.72,
            ThreadLocalRandom.current().nextDouble(-var3.getLengthZ() * 0.21, var3.getLengthZ() * 0.21)
         );
         this.IIIII1I1II1llII = this.IIIII1I1II1llII.equals(Vec3d.ZERO)
            ? var6
            : new Vec3d(
               MathHelper.lerp(0.22, this.IIIII1I1II1llII.x, var6.x),
               MathHelper.lerp(0.16, this.IIIII1I1II1llII.y, var6.y),
               MathHelper.lerp(0.22, this.IIIII1I1II1llII.z, var6.z)
            );
         this.I11lI1l1llIIlIIIl1ll = var4 + ThreadLocalRandom.current().nextLong(140L, 380L);
         if (this.random.nextBoolean()) {
            this.llll11IIII = -this.llll11IIII;
         }
      }

      Vec3d var13 = GC.player.getEntityPos().subtract(var1.getEntityPos()).multiply(1.0, 0.0, 1.0);
      if (var13.lengthSquared() < 1.0E-6) {
         var13 = new Vec3d(0.0, 0.0, 1.0);
      }

      var13 = var13.normalize();
      Vec3d var7 = new Vec3d(var13.z, 0.0, -var13.x);
      Vec3d var8 = var1.getEntityPos()
         .add(var7.multiply(var3.getLengthX() * 0.15 * this.llll11IIII))
         .add(var7.multiply(this.IIIII1I1II1llII.x))
         .add(var13.multiply(this.IIIII1I1II1llII.z))
         .add(0.0, this.IIIII1I1II1llII.y, 0.0);
      l1I11III1lllIII1l var9 = var2.CosmeticsConfig(this.l1IIl11lI(var8));
      float var10 = MathHelper.clamp(var9.l1llI1lI1l1I1lIIl1lIll() * 0.38F, -6.0F, 6.0F);
      float var11 = Math.abs(var9.l1llIlI1Il()) < 0.65F ? 0.0F : MathHelper.clamp(var9.l1llIlI1Il() * 0.3F, -2.9F, 2.9F);
      this.lI11lI11I111I = this.lI11lI11I111I + MathHelper.clamp(var10 - this.lI11lI11I111I, -0.42F, 0.42F);
      this.Ill1II1lI1Il11IIIIIl1I1lllI = this.Ill1II1lI1Il11IIIIIl1I1lllI + MathHelper.clamp(var11 - this.Ill1II1lI1Il11IIIIIl1I1lllI, -0.28F, 0.28F);
      this.lI11lI11I111I = MathHelper.lerp(0.22F, this.lI11lI11I111I, this.lI11lI11I111I + this.l1I1IIl111Il1l1l(-0.14F, 0.14F));
      this.Ill1II1lI1Il11IIIIIl1I1lllI = MathHelper.lerp(
         0.14F, this.Ill1II1lI1Il11IIIIIl1I1lllI, this.Ill1II1lI1Il11IIIIIl1I1lllI + this.l1I1IIl111Il1l1l(-0.11F, 0.11F)
      );
      float var12 = Rotation.IllI11l1III();
      return new Rotation(
         var2.I1lIlI1lI11I1lIIII() + this.I1lIIII1III1lIlIl1l(this.lI11lI11I111I, var9.l1llI1lI1l1I1lIIl1lIll(), var12),
         var2.lIl11l1I1lllI1I1l() + this.I1lIIII1III1lIlIl1l(this.Ill1II1lI1Il11IIIIIl1I1lllI, var9.l1llIlI1Il(), var12)
      );
   }

   private Rotation I1l11IIlIIIll1l1lI1II(LivingEntity var1, Rotation var2) {
      Rotation var3 = this.l1IIl11lI(this.lIIIlI1III1(var1));
      l1I11III1lllIII1l var4 = var2.CosmeticsConfig(var3);
      float var5 = (float)Math.hypot(Math.abs(var4.l1llI1lI1l1I1lIIl1lIll()), Math.abs(var4.l1llIlI1Il()));
      if (var5 <= 1.0E-4F) {
         return var2;
      }

      double var6 = System.currentTimeMillis() - this.lIl11Ill1111111l1llII11lllI;
      float var8 = Aura.lIII11IlIIIlIIl1llllI11I.IlllI111lllIII1Il1IllIll1Ill() ? 0.3F : 1.0F;
      float var9 = (float)(this.IIl1IlII1III1IIl1IIl(3.0F, 6.0F) * Math.cos(var6 / 60.0)) * var8;
      float var10 = (float)(this.IIl1IlII1III1IIl1IIl(2.0F, 4.0F) * Math.sin(var6 / 40.0)) * var8;
      boolean var11 = lIIII11lIIl1.II1Il11l111II11IIl(16.0, var2, var1);
      float var12 = Math.abs(var4.l1llI1lI1l1I1lIIl1lIll() / var5) * 180.0F;
      float var13 = Math.abs(var4.l1llIlI1Il() / var5) * 180.0F;
      float var14 = MathHelper.clamp(var4.l1llI1lI1l1I1lIIl1lIll(), -var12, var12);
      float var15 = MathHelper.clamp(var4.l1llIlI1Il(), -var13, var13);
      boolean var16 = var6 < 250.0;
      float var17 = var11 ? this.IIl1IlII1III1IIl1IIl(0.25F, 0.35F) : this.IIl1IlII1III1IIl1IIl(0.5F, 0.7F);
      if (var16) {
         var17 = this.II1l111II1Il11II111llllIl1.nextFloat() < 0.1F ? this.IIl1IlII1III1IIl1IIl(0.5F, 0.8F) : this.IIl1IlII1III1IIl1IIl(0.3F, 0.45F);
      }

      return new Rotation(
         MathHelper.lerp(var17, var2.I1lIlI1lI11I1lIIII(), var2.I1lIlI1lI11I1lIIII() + var14) + var9,
         MathHelper.lerp(var17, var2.lIl11l1I1lllI1I1l(), var2.lIl11l1I1lllI1I1l() + var15) + var10
      );
   }

   private void II1Il11l111II11IIl(Rotation var1, Rotation var2) {
      l1I11III1lllIII1l var3 = var1.CosmeticsConfig(var2);
      float var4 = var3.l1llI1lI1l1I1lIIl1lIll() == 0.0F ? (this.random.nextBoolean() ? 1.0F : -1.0F) : Math.signum(var3.l1llI1lI1l1I1lIIl1lIll());
      float var5 = var3.l1llIlI1Il() == 0.0F ? (this.random.nextBoolean() ? 1.0F : -1.0F) : Math.signum(var3.l1llIlI1Il());
      float var6 = MathHelper.clamp(var3.lll1lI1llll1IIllIIIII1lll() / 70.0F, 0.25F, 1.0F);
      this.II1l1l1lI1111 = new Rotation(
         var2.I1lIlI1lI11I1lIIII() + var4 * this.l1I1IIl111Il1l1l(0.8F, 3.8F) * var6,
         var2.lIl11l1I1lllI1I1l() + var5 * this.l1I1IIl111Il1l1l(0.25F, 1.35F) * var6
      );
      this.l1lIIIlIllIlII1IIIlII1l1l1 = false;
      this.I1lII1l11l1lII1l1lIIl11111I11 = this.l1I1IIl111Il1l1l(0.25F, 0.65F);
   }

   private int II1Il11l111II11IIl(int var1, float var2) {
      if (var1 == 2) {
         return 2 + this.random.nextInt(5);
      }

      float var3 = this.random.nextFloat();
      int var4;
      if (var3 < 0.5F) {
         var4 = 3 + this.random.nextInt(7);
      } else if (var3 < 0.75F) {
         var4 = 10 + this.random.nextInt(8);
      } else if (var3 < 0.9F) {
         var4 = 18 + this.random.nextInt(13);
      } else if (var3 < 0.95F) {
         var4 = 31 + this.random.nextInt(11);
      } else {
         var4 = 42 + this.random.nextInt(30);
      }

      if (var1 == 1) {
         var4 = Math.max(var4, 10 + this.random.nextInt(12));
      }

      if (var2 > 80.0F) {
         var4 = Math.max(3, Math.round(var4 * 0.72F));
      }

      return var4;
   }

   private Vec3d lIIIlI1III1(LivingEntity var1) {
      Box var2 = var1.getBoundingBox();
      Vec3d var3 = GC.player.getEyePos();
      return new Vec3d(
         MathHelper.clamp(var3.x, var2.minX, var2.maxX), MathHelper.clamp(var3.y, var2.minY, var2.maxY), MathHelper.clamp(var3.z, var2.minZ, var2.maxZ)
      );
   }

   private Vec3d II1Il11l111II11IIl(LivingEntity var1, int var2, double var3) {
      Box var5 = var1.getBoundingBox();
      Vec3d var6 = GC.player.getEntityPos().subtract(var1.getEntityPos()).multiply(1.0, 0.0, 1.0);
      if (var6.lengthSquared() < 1.0E-6) {
         var6 = new Vec3d(0.0, 0.0, 1.0);
      }

      var6 = var6.normalize();
      Vec3d var7 = new Vec3d(var6.z, 0.0, -var6.x);
      return this.II1Il11l111II11IIl(
         var5,
         new Vec3d(
            var1.getX() + var7.x * var5.getLengthX() * 0.28 * var2,
            var5.minY + var5.getLengthY() * var3,
            var1.getZ() + var7.z * var5.getLengthZ() * 0.28 * var2
         )
      );
   }

   private Vec3d II1Il11l111II11IIl(int var1, LivingEntity var2, l1IIl11lI.l1I1IlllIlI var3, long var4) {
      Box var6 = var2.getBoundingBox();
      Vec3d var7 = new Vec3d(var2.getX() - var2.lastX, var2.getY() - var2.lastY, var2.getZ() - var2.lastZ);

      return switch (var1) {
         case 0 -> var6.getCenter();
         case 1 -> this.lIIIlI1III1(var2);
         case 2 -> this.II1Il11l111II11IIl(var2, var3.IIll11I111lIl11l1lIII1l1I1IIl1, 0.7);
         case 3 -> this.II1Il11l111II11IIl(var6, 0.52, 0.16);
         case 4 -> this.II1Il11l111II11IIl(var6, var6.getCenter().add(var7.multiply(2.0)));
         case 5 -> this.II1Il11l111II11IIl(var6);
         case 6 -> {
            double var8 = var4 / 700.0;
            yield this.II1Il11l111II11IIl(
               var6,
               var6.getCenter()
                  .add(
                     Math.sin(var8) * var6.getLengthX() * 0.16,
                     Math.cos(var8 * 0.73) * var6.getLengthY() * 0.08,
                     Math.cos(var8 * 0.87) * var6.getLengthZ() * 0.16
                  )
            );
         }
         case 7 -> new Vec3d(var2.getX(), var6.minY + var6.getLengthY() * 0.38, var2.getZ());
         case 8 -> new Vec3d(var2.getX(), var6.minY + var6.getLengthY() * 0.78, var2.getZ());
         case 9 -> {
            var3.IIll11I111lIl11l1lIII1l1I1IIl1 = -var3.IIll11I111lIl11l1lIII1l1I1IIl1;
            yield this.II1Il11l111II11IIl(var2, var3.IIll11I111lIl11l1lIII1l1I1IIl1, 0.58);
         }
         case 10 -> this.II1Il11l111II11IIl(var6, this.lIIIlI1III1(var2).add(var7.multiply(1.4)));
         default -> this.II1Il11l111II11IIl(var6, this.l1I1IIl111Il1l1l(0.42F, 0.72F), 0.26);
      };
   }

   private Rotation Animation(LivingEntity var1, Rotation var2) {
      if (this.Il1lIIIl1IlI != var1.getId()) {
         this.Il1lIIIl1IlI = var1.getId();
         this.IllIIl111lllIIIll1IIl11I1I1 = var2.I1lIlI1lI11I1lIIII();
         this.Ill1IlllIIIl1Ill1l1l1 = var2.lIl11l1I1lllI1I1l();
         this.II1IIIIIII1lIlIl1 = this.I11IlIlIlIllI11lIIlll = this.IllIIl111lllIIIll1IIl11I1I1;
         this.lIlI1Il11lIl = this.Il11IIlllIIII11ll1lI1I1II = this.Ill1IlllIIIl1Ill1l1l1;
         this.I1IIIlII11 = this.ll1llI1l1 = 0.0F;
         this.I1l11IIlIIIll1l1lI1II(var1);
         this.ll11l1ll1 = (float)(Math.random() * Math.PI * 2.0);
         this.I1I11IIlIl = (float)(Math.random() * Math.PI * 2.0);
         float var3 = var2.IIIl1lIl1I1111llIlI1IIlIlI(this.l1IIl11lI(var1.getBoundingBox().getCenter()));
         this.l1l1lll1111Il1lI11l1Ill = var3 > 130.0F
            ? 160 + this.random.nextInt(70)
            : (var3 > 70.0F ? 100 + this.random.nextInt(55) : (var3 > 30.0F ? 55 + this.random.nextInt(30) : 18 + this.random.nextInt(16)));
         this.I11l1IlI11l1llIll1llIl1IlI = System.currentTimeMillis();
         this.l11I1I11llI = false;
         this.llIIII1llIIIlll1 = this.III1lII1lIllI1IlIIlIIIIIll = 0;
         this.lIII11ll = var1.hurtTime;
      }

      float var19 = this.lIIlI1IIlI1III1IIll1lI1I1ll();
      if (!this.l11I1I11llI) {
         long var4 = System.currentTimeMillis() - this.I11l1IlI11l1llIll1llIl1IlI;
         if (var4 < this.l1l1lll1111Il1lI11l1Ill) {
            float var21 = (float)var4 / Math.max(this.l1l1lll1111Il1lI11l1Ill, 1);
            float var22 = 1.0F - this.CloudManager(var21) * 0.4F;
            float var25 = this.II1IIIIIII1lIlIl1 + (this.random.nextFloat() - 0.5F) * 0.3F * var22;
            float var27 = MathHelper.clamp(this.lIlI1Il11lIl + (this.random.nextFloat() - 0.5F) * 0.19F * var22, -89.0F, 89.0F);
            var25 -= (var25 - this.II1IIIIIII1lIlIl1) % var19;
            var27 -= (var27 - this.lIlI1Il11lIl) % var19;
            this.II1IIIIIII1lIlIl1 = var25;
            this.lIlI1Il11lIl = var27;
            return new Rotation(var25, var27);
         }

         this.l11I1I11llI = true;
      }

      Vec3d var20 = GC.player.getEyePos();
      Vec3d var5 = var1.getBoundingBox().getCenter();
      float var6 = (float)var20.distanceTo(var5);
      float[] var7 = this.IlllIlllllllIIlI1lI11I11lIll(var6);
      if (var1.hurtTime > this.lIII11ll && var1.hurtTime > 0) {
         this.llIIII1llIIIlll1 = 1;
         this.III1lII1lIllI1IlIIlIIIIIll = 0;
         this.lII1l1I1IlIlll1ll1l1I = this.Ill1IlllIIIl1Ill1l1l1;
      }

      this.lIII11ll = var1.hurtTime;
      if (this.llIIII1llIIIlll1 > 0) {
         this.III1lII1lIllI1IlIIlIIIIIll++;
         if (this.llIIII1llIIIlll1 == 1) {
            float var23 = this.JsonFileUtils(MathHelper.clamp(this.III1lII1lIllI1IlIIlIIIIIll / 18.0F, 0.0F, 1.0F));
            this.Ill1IlllIIIl1Ill1l1l1 = MathHelper.lerp(var23, this.lII1l1I1IlIlll1ll1l1I, -88.0F);
            if (this.III1lII1lIllI1IlIIlIIIIIll >= 18) {
               this.llIIII1llIIIlll1 = 2;
               this.III1lII1lIllI1IlIIlIIIIIll = 0;
            }
         } else {
            float var24 = this.CloudManager(MathHelper.clamp(this.III1lII1lIllI1IlIIlIIIIIll / 26.0F, 0.0F, 1.0F));
            this.Ill1IlllIIIl1Ill1l1l1 = MathHelper.lerp(var24, -88.0F, this.lII1l1I1IlIlll1ll1l1I);
            if (this.III1lII1lIllI1IlIIlIIIIIll >= 26) {
               this.llIIII1llIIIlll1 = this.III1lII1lIllI1IlIIlIIIIIll = 0;
            }
         }

         return this.MojangApi(this.IllIIl111lllIIIll1IIl11I1I1 + var7[0], this.Ill1IlllIIIl1Ill1l1l1 + var7[1], var19);
      } else {
         if (Math.random() < 0.018) {
            this.I1l11IIlIIIll1l1lI1II(var1);
         }

         Vec3d var8 = new Vec3d(var1.getX() - var1.lastX, var1.getY() - var1.lastY, var1.getZ() - var1.lastZ);
         int var9 = !GC.player.isGliding() && !var1.isGliding() ? 2 : 0;
         Vec3d var10 = var5.add(var8.multiply(var9)).add(this.ll1l1II1II1Il, this.lI1IlI1I111, this.IIIlll1lIl1l1I1II1l1l1Il1I);
         Rotation var11 = this.l1IIl11lI(var10);
         float var12 = MathHelper.wrapDegrees(var11.I1lIlI1lI11I1lIIII() - this.IllIIl111lllIIIll1IIl11I1I1);
         float var13 = var11.lIl11l1I1lllI1I1l() - this.Ill1IlllIIIl1Ill1l1l1;
         float var14 = 1.0F;
         if (GC.player.isGliding()) {
            float var15 = Math.abs(var12) + Math.abs(var13);
            if (var15 > 120.0F) {
               var14 = 0.22F;
            } else if (var15 > 80.0F) {
               var14 = MathHelper.lerp(this.CloudManager((var15 - 80.0F) / 40.0F), 0.4F, 0.22F);
            } else if (var15 > 25.0F) {
               var14 = MathHelper.lerp(this.CloudManager((var15 - 25.0F) / 55.0F), 0.7F, 0.4F);
            } else {
               var14 = 0.7F + 0.3F * (1.0F - var15 / 25.0F);
            }
         } else if (GC.options.forwardKey.isPressed() || this.I1I1lI111lII1(var1)) {
            var14 = 0.55F;
         }

         float var29 = (0.045F + this.random.nextFloat() * 0.011F) * var14;
         float var16 = 0.72F + 0.1F * (1.0F - var14);
         float var17 = (float)Math.sqrt(var12 * var12 + var13 * var13);
         if (var17 > 34.0F) {
            var29 += 0.021F * var14;
         } else if (var17 < 3.8F) {
            var29 *= 0.42F;
         }

         var29 += MathHelper.clamp((var6 - 1.5F) / 8.0F, 0.0F, 0.05F) * var14;
         this.I1IIIlII11 = this.I1IIIlII11 + (var12 * var29 - this.I1IIIlII11 * var16);
         this.ll1llI1l1 = this.ll1llI1l1 + (var13 * var29 * 0.92F - this.ll1llI1l1 * var16);
         this.I1IIIlII11 = MathHelper.clamp(this.I1IIIlII11, -8.2F * var14, 8.2F * var14);
         this.ll1llI1l1 = MathHelper.clamp(this.ll1llI1l1, -6.3F * var14, 6.3F * var14);
         this.IllIIl111lllIIIll1IIl11I1I1 = this.IllIIl111lllIIIll1IIl11I1I1 + this.I1IIIlII11;
         this.Ill1IlllIIIl1Ill1l1l1 = MathHelper.clamp(this.Ill1IlllIIIl1Ill1l1l1 + this.ll1llI1l1, -89.0F, 89.0F);
         float var18 = GC.player.isGliding() ? 0.25F + var14 * 0.45F : 0.8F;
         this.I11IlIlIlIllI11lIIlll = this.Animation(this.I11IlIlIlIllI11lIIlll, this.IllIIl111lllIIIll1IIl11I1I1, var18);
         this.Il11IIlllIIII11ll1lI1I1II = this.Animation(this.Il11IIlllIIII11ll1lI1I1II, this.Ill1IlllIIIl1Ill1l1l1, var18 * 0.9F);
         return this.MojangApi(this.I11IlIlIlIllI11lIIlll + var7[0], this.Il11IIlllIIII11ll1lI1I1II + var7[1], var19);
      }
   }

   private float l1I1IIl111Il1l1l(float var1, float var2) {
      return var1 + this.random.nextFloat() * (var2 - var1);
   }

   private Rotation l1IIl11lI(Vec3d var1) {
      return Rotation.ItemFilter(var1, GC.player.getEyePos());
   }

   public Rotation l1lll11l1l(Rotation var1) {
      if (__avt == 23070) {
         if (this.II1l111II1Il11II111llllIl1 == null) {
            this.II1l111II1Il11II111llllIl1 = new SecureRandom();
            this.random = new Random();
            this.lIllI1I1I1l = new l1IIl11lI.IllI1l1l1();
         }

         Rotation var2 = GA.I1IIIII1IIlIIllIlI1I1l1l1lIII();
         LivingEntity var3 = Aura.lIII11IlIIIlIIl1llllI11I.l1IlI11ll1l11II11();
         if (GC.player != null && var3 != null && var3.isAlive()) {
            if (var3.getId() != this.IIl1Il1llI11l11I) {
               this.ll1l11llIIlIlIlIl1();
               this.IIl1Il1llI11l11I = var3.getId();
            }

            if (Aura.lIII11IlIIIlIIl1llllI11I.IlllI111lllIII1Il1IllIll1Ill() || Aura.lIII11IlIIIlIIl1llllI11I.l1111lll1l1IlI111()) {
               this.lIl11Ill1111111l1llII11lllI = System.currentTimeMillis();
            }

            if (GC.player.age % 100 == 0) {
               this.llI1IlI1I1II1I111l1I++;
               if (this.llI1IlI1I1II1I111l1I > 50) {
                  this.llI1IlI1I1II1I111l1I = 41;
               }
            }

            int var4 = this.llI1IlI1I1II1I111l1I;

            return switch (var4) {
               case 0 -> this.II1Il11l111II11IIl(var3, var2);
               case 1 -> this.l1I1IlllIlI(var3);
               case 2 -> this.IllI1l1l1(var3);
               case 3 -> this.l1I1IlllIlI(var3, var2);
               case 4 -> this.IllI1l1l1(var3, var2);
               case 5 -> this.l1lll11l1l(var3);
               case 6 -> this.lIIl11l111lIIl1ll(var3);
               case 7 -> this.l1IIl11lI(var3);
               case 8 -> this.l1lll11l1l(var3, var2);
               case 9 -> this.lIIl11l111lIIl1ll(var3, var2);
               case 10 -> this.l1IIl11lI(var3, var2);
               case 11 -> this.I1lIIII1III1lIlIl1l(var3, var2);
               case 12 -> this.MojangApi(var3, var2);
               case 13 -> this.Animation(var3, var2);
               case 14 -> this.Ill111IlI11l(var3, var2);
               case 15 -> this.I1l11IIlIIIll1l1lI1II(var3, var2);
               case 16 -> this.I1lIIII1III1lIlIl1l(var3);
               case 17 -> this.I1I1lI111lII1(var3, var2);
               case 18 -> this.MojangApi(var3);
               case 19 -> this.lIll1Il1lll111l11l1I1llllI(var3, var2);
               case 20 -> this.lIIIlI1III1(var3, var2);
               case 21 -> this.IIl1IlII1III1IIl1IIl(var3, var2);
               case 22 -> this.l11II1IIl1IIlIll1IIl(var3, var2);
               case 23 -> this.l1I1IIl111Il1l1l(var3, var2);
               case 24 -> this.IIIlll111l111(var3, var2);
               case 25 -> this.lI1IlIl1I11II111l11l(var3, var2);
               case 26 -> this.l1IIIIl1lII1IlIIIll1(var3, var2);
               case 27 -> this.l11IllI1I11(var3, var2);
               case 28 -> this.ItemFilter(var3, var2);
               case 29 -> this.II1Il11l111II11IIl(0, var3, var2);
               case 30 -> this.II1Il11l111II11IIl(1, var3, var2);
               case 31 -> this.II1Il11l111II11IIl(2, var3, var2);
               case 32 -> this.II1Il11l111II11IIl(3, var3, var2);
               case 33 -> this.II1Il11l111II11IIl(4, var3, var2);
               case 34 -> this.II1Il11l111II11IIl(5, var3, var2);
               case 35 -> this.II1Il11l111II11IIl(6, var3, var2);
               case 36 -> this.II1Il11l111II11IIl(7, var3, var2);
               case 37 -> this.II1Il11l111II11IIl(8, var3, var2);
               case 38 -> this.II1Il11l111II11IIl(9, var3, var2);
               case 39 -> this.II1Il11l111II11IIl(10, var3, var2);
               case 40 -> this.II1Il11l111II11IIl(11, var3, var2);
               case 41 -> this.l1I1IlllIlI(0, var3, var2);
               case 42 -> this.l1I1IlllIlI(1, var3, var2);
               case 43 -> this.l1I1IlllIlI(2, var3, var2);
               case 44 -> this.l1I1IlllIlI(3, var3, var2);
               case 45 -> this.l1I1IlllIlI(4, var3, var2);
               case 46 -> this.l1I1IlllIlI(5, var3, var2);
               case 47 -> this.l1I1IlllIlI(6, var3, var2);
               case 48 -> this.l1I1IlllIlI(7, var3, var2);
               case 49 -> this.l1I1IlllIlI(8, var3, var2);
               case 50 -> this.l1I1IlllIlI(9, var3, var2);
               default -> var1 != null && !var1.IIIIl11lII1I1lIllIl() ? var1 : var2;
            };
         } else {
            this.ll1l11llIIlIlIlIl1();
            return var2;
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private Rotation l1I1IlllIlI(int var1, LivingEntity var2, Rotation var3) {
      l1IIl11lI.II1Il11l111II11IIl var4 = this.l1l1I1I1II1Il1l1lI(var1);
      if (var4.lI11llllI11l11IlI1ll1111l != var2.getId()) {
         this.II1Il11l111II11IIl(var4, var1, var2, var3);
      }

      var4.l11lll1lllI1l1I++;
      boolean var5 = lIIII11lIIl1.II1Il11l111II11IIl(16.0, var3, var2);
      if (var4.l1lIlI1l1l1II11l111l1l1II > 0) {
         var4.l1lIlI1l1l1II11l111l1l1II--;
         return var3;
      }

      if (var4.IIIl1II1I1I1I > 0) {
         var4.IIIl1II1I1I1I--;
         var4.llllI1ll111I1l1lI1Ill11 *= 0.35F;
         var4.l111l1l1llIl1ll1lIl111111l *= 0.35F;
         var4.ll1l1II1Illl *= 0.25F;
         var4.IIIl1IIll *= 0.25F;
         return var3;
      }

      if (var4.I11l1l1lIlIll1l <= 0 || var4.lI1II11lIlI.equals(Vec3d.ZERO)) {
         var4.lI1II11lIlI = this.II1Il11l111II11IIl(var1, var2, var4);
         var4.I11l1l1lIlIll1l = this.Il1lI1l1I1II1I1IIIllI(var1);
         var4.lll1lIl1I1II11llllIl1llllllI = 0;
      }

      var4.I11l1l1lIlIll1l--;
      Rotation var6 = this.l1IIl11lI(var4.lI1II11lIlI);
      l1I11III1lllIII1l var7 = var3.CosmeticsConfig(var6);
      if (var4.lll1lIl1I1II11llllIl1llllllI <= 0
         || var4.Il11IIlll1111Il1 >= var4.lll1lIl1I1II11llllIl1llllllI
         || var4.IIlllIIIlI1l.IIIl1lIl1I1111llIlI1IIlIlI(var6) > (var5 ? 4.0F : 7.0F)) {
         if (var4.lll1lIl1I1II11llllIl1llllllI > 0 && var4.Il11IIlll1111Il1 >= var4.lll1lIl1I1II11llllIl1llllllI) {
            var4.IIIl1II1I1I1I = this.l1I1IIl111Il1l1l(var5);
            if (var4.IIIl1II1I1I1I > 0) {
               var4.lll1lIl1I1II11llllIl1llllllI = 0;
               return var3;
            }
         }

         this.II1Il11l111II11IIl(var1, var4, var3, var6, var7.lll1lI1llll1IIllIIIII1lll());
      }

      Rotation var8 = this.II1Il11l111II11IIl(var1, var2, var3, var6, var5, var4);
      var4.Il11IIlll1111Il1++;
      var4.l11lll11I1llIl = var5;
      return var8;
   }

   private boolean I1I1lI111lII1(LivingEntity var1) {
      Vec3d var2 = new Vec3d(GC.player.getX() - GC.player.lastX, GC.player.getY() - GC.player.lastY, GC.player.getZ() - GC.player.lastZ);
      Vec3d var3 = new Vec3d(var1.getX() - var1.lastX, var1.getY() - var1.lastY, var1.getZ() - var1.lastZ);
      Vec3d var4 = var1.getEntityPos().subtract(GC.player.getEntityPos()).normalize();
      double var5 = var2.dotProduct(var4) + var3.dotProduct(var4.multiply(-1.0));
      double var7 = Math.hypot(GC.player.getX() - var1.getX(), GC.player.getZ() - var1.getZ());
      return var5 > 0.05 && var7 < 4.0;
   }

   public static final class II1Il11l111II11IIl {
      private int lI11llllI11l11IlI1ll1111l = Integer.MIN_VALUE;
      private int l1lIlI1l1l1II11l111l1l1II;
      private int IIIl1II1I1I1I;
      private int I11l1l1lIlIll1l;
      private int lll1lIl1I1II11llllIl1llllllI;
      private int Il11IIlll1111Il1;
      private int I11IlllIIlII1Il1I1I1II1lIIl;
      private int lIlIllIIlII11l1ll1;
      private int l11lll1lllI1l1I;
      private float llllI1ll111I1l1lI1Ill11;
      private float l111l1l1llIl1ll1lIl111111l;
      private float ll1l1II1Illl;
      private float IIIl1IIll;
      private float I1II1l1l1ll1I1II1l;
      private float lIll111I1111l1IlII1llIII;
      private float Il1lIIIIlI1I1IllI1;
      private float lIII111lllI1lI = 0.52F;
      private float IlIlI1III1I1I11Il1l111 = 0.48F;
      private boolean l11lll11I1llIl;
      private boolean Il1IlIIl1lI111lll1l1IlIll;
      private boolean IlII11I1lI1Ill1Ill1l1l;
      private boolean l11l11IIllIl11;
      private Vec3d lI1II11lIlI = Vec3d.ZERO;
      private Rotation ll11lIIlII = Rotation.zT;
      private Rotation IIlllIIIlI1l = Rotation.zT;
      private static final int __avt = 0;

      private static int __aetherealVaultGate() {
         return 0;
      }
   }

   public static final class IllI1l1l1 {
      private final int Il1III1I1I = new Random().nextInt();
      private static final int __avt = 23070;

      private double Ill111IlI11l(int var1, int var2) {
         int var3 = var1 * 374761393 + var2 * 668265263 + this.Il1III1I1I * 1442695041;
         var3 = (var3 ^ var3 >>> 13) * 1274126177;
         return ((var3 ^ var3 >>> 16) & 2147483647) / 1.073741823E9 - 1.0;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      private double l1lll11l1l(double var1, double var3) {
         if (__avt == 23070) {
            int var5 = (int)Math.floor(var1);
            int var6 = (int)Math.floor(var3);
            double var7 = l11IllI1I11(var1 - var5);
            double var9 = l11IllI1I11(var3 - var6);
            double var11 = I1l11IIlIIIll1l1lI1II(this.Ill111IlI11l(var5, var6), this.Ill111IlI11l(var5 + 1, var6), var7);
            double var13 = I1l11IIlIIIll1l1lI1II(this.Ill111IlI11l(var5, var6 + 1), this.Ill111IlI11l(var5 + 1, var6 + 1), var7);
            return I1l11IIlIIIll1l1lI1II(var11, var13, var9);
         } else {
            throw new IllegalStateException();
         }
      }

      private static double l11IllI1I11(double var0) {
         return var0 * var0 * var0 * (var0 * (var0 * 6.0 - 15.0) + 10.0);
      }

      private static double I1l11IIlIIIll1l1lI1II(double var0, double var2, double var4) {
         return var0 + (var2 - var0) * var4;
      }

      private double l1IIIIl1lII1IlIIIll1(double var1) {
         if (__avt == 23070) {
            return this.l1lll11l1l(var1, 0.0);
         } else {
            throw new IllegalStateException();
         }
      }
   }

   public static final class l1I1IlllIlI {
      private int lI11llllI11l11IlI1ll1111l = Integer.MIN_VALUE;
      private long Illl1IllIIlI1ll1lIIlI1Ill11I;
      private long Ill1III1IIll1l111I1I;
      private long IlIlllII1l1Ill1I1Il1ll;
      private long IIllll1lll1;
      private long IIlllI;
      private long lllIlIIlIl;
      private int I1lllII11Ill1Il11llIlIll1I1lI;
      private int IIll11I111lIl11l1lIII1l1I1IIl1 = 1;
      private int ll1l11I11l111IlIIIIll1IIl1lI;
      private float llllI1ll111I1l1lI1Ill11;
      private float l111l1l1llIl1ll1lIl111111l;
      private float I1II1l1l1ll1I1II1l;
      private float lIll111I1111l1IlII1llIII;
      private float II1II1ll1I1II11l1lll1;
      private float I1II11l1l1IIIII1I;
      private float Il1l11l1llll1IIIIIl1lI;
      private float llII1lI1Ill11Il1lI;
      private Vec3d lI1II11lIlI = Vec3d.ZERO;
      private Rotation ll11lIIlII = Rotation.zT;
      private Rotation IIlllIIIlI1l = Rotation.zT;
      private long Il1Il1llIllIIl11lI1ll1I1;
      private long IlIII1lIllIl11I1II11l1I;
      private static final int __avt = 0;

      private static int __aetherealVaultGate() {
         return 0;
      }
   }
}
