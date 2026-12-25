package org.zenith.base.rotation.mods;

import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import org.zenith.I1I111ll;
import org.zenith.I1l1I1II1ll1ll1111;
import org.zenith.Rotation;
import org.zenith.GownoRotationConfig;
import org.zenith.l1I11III1lllIII1l;
import org.zenith.llIl1I1l1Il1IlIlI;
import org.zenith.client.modules.impl.combat.Aura;

public class l1I1IlllIlI extends I1l1I1II1ll1ll1111 {
   private static final int ll1ll1ll1l1II = Integer.MIN_VALUE;
   private static final float l1IIIl111IlIlI1II1II = 50.0F;
   private static final float l1l1IlII1Il1l1Il11lIllIlII11I = 176.0F;
   private static final float I1II1lll1I11l11l1Ill1llI11lI = 8.0F;
   private static final float IIlIlllII1II1lllII111l1lIll = 8.0F;
   private static final float II1l11I11l11lII1lI1I11IIIII = 20.0F;
   private static final float ll111l11IIlI1l11lI1lIl11III111 = 0.18F;
   private static final float llI111I1lI1llllIIIllll1Il1 = 0.055F;
   private static final float lI11l11Il1Il1II = 0.08F;
   private static final float l11IllIlIllI = 0.14F;
   private static final float llI1IIll1llll1IlIlIll11llI1l = 6.0F;
   private static final float I1Il1I1II1l1llllIlIl11I1l1111 = 1.15F;
   private static final float I11I1lIIIllI1l1lIIlIII1lllIII = 1.0F;
   private static final float llll1I1l1llllII1llIll = 8.0F;
   private static final float Il1I1llIlI1Il1111 = 4.0F;
   private static final float lI1I11lll1l1lII11lIl1 = 3.0F;
   private static final int lllI1lI1Ill1II1IIIll1III1l1l = 2;
   private static final float lll1I1lllIIlI111 = 6.0F;
   private static final float Illl1Illlll11III1IlI1lI1 = 1.0F;
   private static final float Ill11IlI1l1lll1l1IIIII1IIIII = 2.0F;
   private static final float Il11lI1IIIIlIl1II = 0.12F;
   private static final float ll11llII111IllI11ll11l11I1lll = 18.0F;
   private static final float I111II1ll1llIlI = 10.0F;
   private boolean IlI1I1lllIIlI11I1I = false;
   private int lll1II1lI1II11IlIlI = Integer.MIN_VALUE;
   private float[] IllI1Ill11lIIlIlI1IIl11 = null;
   private llIl1I1l1Il1IlIlI.l1IIl11lI I11IIIl1IllIlII1 = null;
   private float lI1Il11llIII111 = 0.0F;
   private float lI1I1l1111ll1IIlIllllllll1I1 = 0.0F;
   private int lII111IIlIlIlll1l11I1 = 0;
   private float I1II1ll1lIl1IlIl1IlIllll = 0.0F;
   private float llIII11l1I11Ill1111I11l11 = 0.0F;
   private float Il1I1Ill1I1IlII1III1l1I1 = 0.0F;
   private float IIII1II1IllI1II11111Ill11llIl = 0.0F;
   private boolean II1l11111IlI1I1lIIl11III = false;
   private float I1II1lIl1I1Il1 = 0.0F;
   private float l111l1IllIlI1l1 = 0.0F;
   private float I1llII1II11I111lIllIlII11I1III = 0.0F;
   private float II1l1IlIlllIII1l1IlIII1I1ll1l = 0.0F;
   private float I11l1I1l1I = 0.0F;
   private float llll1Il1lll1l1l1IlI11lI1l1I1I = 0.0F;
   private boolean llIlIl1111Il1IIllll1II1l11lll = false;
   private float I1l1I11IlIIl = 0.0F;
   private float Illl1lI11Il11lllllIl1IIl111I = 0.0F;
   private float IlII11I1III1 = 0.0F;
   private float lI111Il1l1I1lI1I = 0.0F;
   private double I1I11ll111llIllIII1I = 0.0;
   private double Ill1I11IIIlI1111lIll = 0.0;
   private double ll1IIIl1I1II = 0.0;
   private double l1IIII11lII1lI1l1II111lIl1 = 0.0;
   private double l11IlIlIII11I1l1ll1 = 0.0;
   private double I1lI1I1Il = 0.0;
   private boolean lI1llllIl1I11IlI1I = false;
   private float lIlI1IIIIlIIIlIIlIl = 0.0F;
   private float II111llIl1Il1IIIlIIl11 = 0.0F;
   private float lllIl1I1l1I = 0.0F;
   private float lII1l1I1II1l1111ll1 = 0.0F;
   private float I1l11I11IIII11I1 = 0.0F;
   private float lIllIl1Il11l1IIII1l1 = 0.0F;
   private static final int __avt = 23070;

   private l1I1IlllIlI.l1I1IlllIlI_1 II1Il11l111II11IIl(l1I1IlllIlI.II1Il11l111II11IIl var1, l1I1IlllIlI.l1I1IlllIlI_1 var2) {
      if (var1 != null && var2 != null) {
         l1I1IlllIlI.l1I1IlllIlI_1 var3 = this.l1I1IlllIlI(var1, var2);
         if (var3 != null) {
            return var3;
         }

         l1I1IlllIlI.l1I1IlllIlI_1 var4 = this.IllI1l1l1(var1, var2);
         return var4 != null ? var4 : var2;
      } else {
         return var2;
      }
   }

   public void l1I11llIIl111llI1IIIll11lI11I() {
      this.lllI1lIIII11l11l1();
   }

   private void lllI1lIIII11l11l1() {
      Gz.Il1IlllllI11llIIlIl1I11lII111();
      this.lll1II1lI1II11IlIlI = Integer.MIN_VALUE;
      this.IllI1Ill11lIIlIlI1IIl11 = null;
      this.I11IIIl1IllIlII1 = null;
      this.lI1Il11llIII111 = 0.0F;
      this.lI1I1l1111ll1IIlIllllllll1I1 = 0.0F;
      this.lII111IIlIlIlll1l11I1 = 0;
      this.I1II1ll1lIl1IlIl1IlIllll = 0.0F;
      this.llIII11l1I11Ill1111I11l11 = 0.0F;
      this.Il1I1Ill1I1IlII1III1l1I1 = 0.0F;
      this.IIII1II1IllI1II11111Ill11llIl = 0.0F;
      this.II1l11111IlI1I1lIIl11III = false;
      this.I1II1lIl1I1Il1 = 0.0F;
      this.l111l1IllIlI1l1 = 0.0F;
      this.I1llII1II11I111lIllIlII11I1III = 0.0F;
      this.II1l1IlIlllIII1l1IlIII1I1ll1l = 0.0F;
      this.I11l1I1l1I = 0.0F;
      this.llll1Il1lll1l1l1IlI11lI1l1I1I = 0.0F;
      this.llIlIl1111Il1IIllll1II1l11lll = false;
      this.I1l1I11IlIIl = 0.0F;
      this.Illl1lI11Il11lllllIl1IIl111I = 0.0F;
      this.IlII11I1III1 = 0.0F;
      this.lI111Il1l1I1lI1I = 0.0F;
      this.I1I11ll111llIllIII1I = 0.0;
      this.Ill1I11IIIlI1111lIll = 0.0;
      this.ll1IIIl1I1II = 0.0;
      this.l1IIII11lII1lI1l1II111lIl1 = 0.0;
      this.l11IlIlIII11I1l1ll1 = 0.0;
      this.I1lI1I1Il = 0.0;
      this.lI1llllIl1I11IlI1I = false;
      this.lIlI1IIIIlIIIlIIlIl = 0.0F;
      this.II111llIl1Il1IIIlIIl11 = 0.0F;
      this.lllIl1I1l1I = 0.0F;
      this.lII1l1I1II1l1111ll1 = 0.0F;
      this.I1l11I11IIII11I1 = 0.0F;
      this.lIllIl1Il11l1IIII1l1 = 0.0F;
   }

   private float Ill111IlI11l(float var1, float var2) {
      return this.isFinite(var1) && this.isFinite(var2) && !(var2 <= 0.0F) ? Math.round(var1 / var2) : 0.0F;
   }

   private float lIll1Il1lll111l11l1I1llllI(float var1, float var2) {
      if (var1 <= 0.0F && var2 >= 0.0F) {
         return 0.0F;
      } else {
         return Math.abs(var1) <= Math.abs(var2) ? var1 : var2;
      }
   }

   private float[] II1Il11l111II11IIl(l1I1IlllIlI.II1Il11l111II11IIl var1, String[] var2) {
      if (var1 != null && var2 != null && var2.length != 0) {
         float[] var3 = new float[var2.length];

         for (int var4 = 0; var4 < var2.length; var4++) {
            float var5 = this.II1Il11l111II11IIl(var1, var2[var4]);
            if (!this.isFinite(var5)) {
               return null;
            }

            var3[var4] = var5;
         }

         return var3;
      } else {
         return null;
      }
   }

   private LivingEntity l1IIl1llllIII() {
      LivingEntity var1 = Aura.lIII11IlIIIlIIl1llllI11I.l1IlI11ll1l11II11();
      return var1 != null && var1.isAlive() ? var1 : null;
   }

   public float[] lII1ll11II1ll1I1l111Il1lI() {
      return this.IllI1Ill11lIIlIlI1IIl11 == null ? null : (float[])this.IllI1Ill11lIIlIlI1IIl11.clone();
   }

   private l1I1IlllIlI.II1Il11l111II11IIl IllI1l1l1(Rotation var1, LivingEntity var2) {
      return null;
   }

   private l1I1IlllIlI.l1I1IlllIlI_1 IllI1l1l1(l1I1IlllIlI.II1Il11l111II11IIl var1, l1I1IlllIlI.l1I1IlllIlI_1 var2) {
      if (var1 != null && var2 != null && var1.lI1I1IllIllIllI1I1IIl && !(var1.lIII1lIl1 < 6.0F)) {
         float var3 = var2.ll1IlllIlI11I1l1ll;
         float var4 = var2.I1I1llll11llIlI11;
         boolean var5 = false;
         if (this.l1I1IlllIlI(var3, var2.lIlIIllIlIl1I1Illl1II1lI1I, var1.I1II1ll1lIl1IlIl1IlIllll, 1.15F, 8.0F)) {
            var3 = 0.0F;
            var5 = true;
         }

         if (this.l1I1IlllIlI(var4, var2.lllI1IlIIlI1lIllIlI1IllIII11, var1.llIII11l1I11Ill1111I11l11, 1.0F, 4.0F)) {
            var4 = 0.0F;
            var5 = true;
         }

         return var5 ? this.Animation(var3, var4) : null;
      } else {
         return null;
      }
   }

   private l1I1IlllIlI.l1I1IlllIlI_1 Animation(float var1, float var2) {
      float var3 = Gz.II1Il1l1II1I111lIll1lI1l11I();
      if (this.isFinite(var3) && !(var3 <= 0.0F) && this.isFinite(var1) && this.isFinite(var2)) {
         var1 = Math.round(var1);
         var2 = Math.round(var2);
         this.lI1Il11llIII111 = 0.0F;
         this.lI1I1l1111ll1IIlIllllllll1I1 = 0.0F;
         return new l1I1IlllIlI.l1I1IlllIlI_1(var1 * var3, var2 * var3, var1, var2, var1, var2, 0.0F, 0.0F);
      } else {
         this.lI1Il11llIII111 = 0.0F;
         this.lI1I1l1111ll1IIlIllllllll1I1 = 0.0F;
         return null;
      }
   }

   private l1I1IlllIlI.l1I1IlllIlI_1 l1I1IlllIlI(l1I1IlllIlI.II1Il11l111II11IIl var1, l1I1IlllIlI.l1I1IlllIlI_1 var2) {
      if (var1 != null && var2 != null && !var1.lI1I1IllIllIllI1I1IIl && !(var1.I1lI11lI1IllllIIl1IlI11II < 3.0F)) {
         float var3 = var1.IIlI1Il1111II1Ill1I;
         float var4 = var1.l111lllI1llI;
         float var5 = Math.max(Math.abs(var3), Math.abs(var4));
         if (this.isFinite(var5) && !(var5 < 6.0F)) {
            boolean var6 = this.I1lIIII1III1lIlIl1l(var3, var2.ll1IlllIlI11I1l1ll);
            boolean var7 = this.I1lIIII1III1lIlIl1l(var4, var2.I1I1llll11llIlI11);
            if (!var6 && !var7) {
               this.lII111IIlIlIlll1l11I1 = 0;
               return null;
            }

            this.lII111IIlIlIlll1l11I1++;
            if (this.lII111IIlIlIlll1l11I1 < 2) {
               return null;
            }

            this.lII111IIlIlIlll1l11I1 = 0;
            float var8 = var6 ? this.MojangApi(var3, 18.0F) : var2.ll1IlllIlI11I1l1ll;
            float var9 = var7 ? this.MojangApi(var4, 10.0F) : var2.I1I1llll11llIlI11;
            return this.Animation(var8, var9);
         } else {
            this.lII111IIlIlIlll1l11I1 = 0;
            return null;
         }
      } else {
         this.lII111IIlIlIlll1l11I1 = 0;
         return null;
      }
   }

   private void II1Il11l111II11IIl(l1I1IlllIlI.II1Il11l111II11IIl var1) {
      if (var1 != null) {
         float var2 = Gz.lIIlIll1l1llllll1III111l();
         float var3 = Gz.Ill111lI1lIII1l1();
         float var4 = Gz.lI1I111ll11lI1I();
         float var5 = Math.max(0.05F, Gz.lllI1I1II11l1I());
         float var6 = this.I1l11IIlIIIll1l1lI1II(var1.IIlllIl11Ill111l1I, var1.IlllI1lll11lIl);
         float var7 = this.I1l11IIlIIIll1l1lI1II(var1.ll1I1Ill1III1III11lI1IIl, var1.IlllI1lll11lIl);
         float var8 = this.I1l11IIlIIIll1l1lI1II(var1.lIl1l1lI1llllIlIlIlll1, var1.IlllI1lll11lIl);
         float var9 = this.I1l11IIlIIIll1l1lI1II(var1.lll11l1llllII111I, var1.IlllI1lll11lIl);
         float var10 = this.I1l11IIlIIIll1l1lI1II(var1.ll1llll1l1Ill1lIIl1I1II1I111lI, var1.IlllI1lll11lIl);
         float var11 = this.I1l11IIlIIIll1l1lI1II(var1.lll1lIl1ll11, var1.IlllI1lll11lIl);
         float var12 = Math.abs(this.I1l11IIlIIIll1l1lI1II(var1.Il1111I11IIlI11lIII, var1.IlllI1lll11lIl));
         float var13 = Math.abs(this.I1l11IIlIIIll1l1lI1II(var1.l11I11ll1I11lIII1ll11IIll1I, var1.IlllI1lll11lIl));
         float var14 = Math.max(Math.abs(var6), Math.abs(var7));
         float var15 = Math.max(
            Math.abs(this.Ill111IlI11l(var1.lIll1lll1lI1I, var1.IlllI1lll11lIl)), Math.abs(this.Ill111IlI11l(var1.llII11l111l1lI1lll1, var1.IlllI1lll11lIl))
         );
         boolean var16 = var1.lI1I1IllIllIllI1I1IIl;
         float var17 = var1.IlI11I1lIl1llI1III1I1I11ll;
         float var18 = MathHelper.clamp(var2 / Math.max(var12, 1.0E-6F), 0.0F, 1.0F);
         float var19 = MathHelper.clamp(var3 / Math.max(var13, 1.0E-6F), 0.0F, 1.0F);
         float var20 = var16 ? MathHelper.clamp(var4 / Math.max(var14, 1.0E-6F), 0.0F, 1.0F) : 1.0F;
         float var21 = MathHelper.clamp(var17 / Math.max(var5, 1.0E-6F), 0.0F, 1.0F);
         float var22 = Math.min(Math.min(var18, var19), Math.min(var20, var21));
         boolean var23 = var22 < 0.999F;
         boolean var24 = var17 < var5 || var16 && var23;
         float var25 = this.lIll1Il1lll111l11l1I1llllI(var8, var9);
         float var26 = this.lIll1Il1lll111l11l1I1llllI(var10, var11);
         float var27 = var24 ? MathHelper.clamp(var6, -var4, var4) : var6;
         float var28 = var24 ? MathHelper.clamp(var7, -var4, var4) : var7;
         var1.llI1l1IIl1111ll1l11Ill1Il = var23 ? 1.0F : 0.0F;
         var1.IIIlII11II11111lIlIl1l11II1lII = var22;
         var1.llI1ll11I1lIlIIlll1I1lI1111I1 = (var16 ? 1.0F : 0.0F) * var22;
         var1.I11lIlII1I11l1l1Ill1 = var24 ? 1.0F : 0.0F;
         var1.IIIlllIlIll1Il111Ill1lI1111l = var14;
         var1.I11IlI11l1IllI1I1I = var15;
         var1.IIlI1Il1111II1Ill1I = var25;
         var1.l111lllI1llI = var26;
         var1.Illl1I1I1lI1IlIl1I = var27;
         var1.lI11111l111 = var28;
      }
   }

   private float hypot(float var1, float var2) {
      return (float)Math.sqrt(var1 * var1 + var2 * var2);
   }

   private float CloudAvatarApi(float var1) {
      return var1 * var1;
   }

   private l1I1IlllIlI.l1I1IlllIlI_1 l1IIl11lI(float var1, float var2) {
      return this.isFinite(var1) && this.isFinite(var2) ? new l1I1IlllIlI.l1I1IlllIlI_1(var1, var2) : null;
   }

   private boolean isFinite(float var1) {
      return !Float.isNaN(var1) && !Float.isInfinite(var1);
   }

   public llIl1I1l1Il1IlIlI.l1IIl11lI ll1II1lI1I1Illl11() {
      return this.I11IIIl1IllIlII1;
   }

   private boolean l1I1IlllIlI(float var1, float var2, float var3, float var4, float var5) {
      return this.isFinite(var1) && this.isFinite(var2) && this.isFinite(var3) && Math.abs(var1) == 1.0F && Math.abs(var2) <= var4 && Math.abs(var3) <= var5;
   }

   public Rotation II1Il11l111II11IIl(GownoRotationConfig var1, Rotation var2) {
      if (__avt == 23070) {
         return this.II1Il11l111II11IIl(var1, var2, this.l1IIl1llllIII());
      } else {
         throw new IllegalStateException();
      }
   }

   private void II1Il11l111II11IIl(float var1, float var2, float var3, float var4, boolean var5) {
      float var6 = Math.max(Math.abs(var1) * 0.4F, 0.25F);
      float var7 = Math.max(Math.abs(var2) * 0.4F, 0.18F);
      float var8 = (float)Math.sqrt(this.CloudAvatarApi(var3 / var6) + this.CloudAvatarApi(var4 / var7));
      var8 = Math.min(var8, 1.5F);
      if (var8 > 0.18F) {
         this.lIllIl1Il11l1IIII1l1 = Math.min(this.lIllIl1Il11l1IIII1l1 + 1.0F, 20.0F);
         this.I1l11I11IIII11I1 = Math.min(this.I1l11I11IIII11I1 + var8 * 0.055F, 1.0F);
      } else {
         this.lIllIl1Il11l1IIII1l1 = Math.max(this.lIllIl1Il11l1IIII1l1 - 2.0F, 0.0F);
         float var9 = var5 ? 0.14F : 0.08F;
         this.I1l11I11IIII11I1 = Math.max(this.I1l11I11IIII11I1 - var9, 0.0F);
      }
   }

   private float II1Il11l111II11IIl(l1I1IlllIlI.II1Il11l111II11IIl var1, String var2) {
      if (var2 == null) {
         return Float.NaN;
      }

      switch (var2) {
         case "raw_center_Diffyaw":
            return this.I1l11IIlIIIll1l1lI1II(var1.IIlllIl11Ill111l1I, var1.IlllI1lll11lIl);
         case "raw_center_Diffpitch":
            return this.I1l11IIlIIIll1l1lI1II(var1.ll1I1Ill1III1III11lI1IIl, var1.IlllI1lll11lIl);
         case "raw_min_Diffyaw":
            return this.I1l11IIlIIIll1l1lI1II(var1.lIl1l1lI1llllIlIlIlll1, var1.IlllI1lll11lIl);
         case "raw_max_Diffyaw":
            return this.I1l11IIlIIIll1l1lI1II(var1.lll11l1llllII111I, var1.IlllI1lll11lIl);
         case "raw_min_Diffpitch":
            return this.I1l11IIlIIIll1l1lI1II(var1.ll1llll1l1Ill1lIIl1I1II1I111lI, var1.IlllI1lll11lIl);
         case "raw_max_Diffpitch":
            return this.I1l11IIlIIIll1l1lI1II(var1.lll1lIl1ll11, var1.IlllI1lll11lIl);
         case "raw_width_Diffyaw":
            return this.I1l11IIlIIIll1l1lI1II(var1.Il1111I11IIlI11lIII, var1.IlllI1lll11lIl);
         case "raw_height_Diffpitch":
            return this.I1l11IIlIIIll1l1lI1II(var1.l11I11ll1I11lIII1ll11IIll1I, var1.IlllI1lll11lIl);
         case "raw_target_x_norm":
            return var1.I11I111l1l11IIlIll1l1l1I1lIl1;
         case "raw_target_y_norm":
            return var1.II1Il1III11111Ill;
         case "raw_distance":
            return var1.IllIIlllll1;
         case "raw_delta_center_Diffyaw":
            return this.I1l11IIlIIIll1l1lI1II(var1.l11l11Ill1l11Il, var1.IlllI1lll11lIl);
         case "raw_delta_center_Diffpitch":
            return this.I1l11IIlIIIll1l1lI1II(var1.l1IllIIl1IlI11Il1lI, var1.IlllI1lll11lIl);
         case "raw_delta_distance":
            return var1.I1IIIlIIIl1ll1III1;
         case "raw_inside_box":
            return var1.lI1I1IllIllIllI1I1IIl ? 1.0F : 0.0F;
         case "raw_inside_ticks_clamped":
            return var1.lIII1lIl1;
         case "outside_box_ticks":
            return var1.I1lI11lI1IllllIIl1IlI11II;
         case "yaw_vel":
            return this.Ill111IlI11l(var1.lIll1lll1lI1I, var1.IlllI1lll11lIl);
         case "pitch_vel":
            return this.Ill111IlI11l(var1.llII11l111l1lI1lll1, var1.IlllI1lll11lIl);
         case "yaw_acc":
            return this.Ill111IlI11l(var1.l1lIIl1Il1l1IIIl1IIlI, var1.IlllI1lll11lIl);
         case "pitch_acc":
            return this.Ill111IlI11l(var1.I1l1IIIlIlll1I, var1.IlllI1lll11lIl);
         case "normalized_center_yaw":
            return var1.I1IIl1llIllIIIlll1;
         case "normalized_center_pitch":
            return var1.I1I1I1llIlIlII1IIlIIl1111I;
         case "yaw_jerk":
            return this.Ill111IlI11l(var1.IlII1l1lIIIl111IlIII1II, var1.IlllI1lll11lIl);
         case "pitch_jerk":
            return this.Ill111IlI11l(var1.Il11Il1111lIlIllIlIll1Il, var1.IlllI1lll11lIl);
         case "ang_dist":
            return this.I1l11IIlIIIll1l1lI1II(var1.l1lI1lIlI111llIIllIl1lIIl1, var1.IlllI1lll11lIl);
         case "dir_sin":
            return var1.Il1l11l1111;
         case "dir_cos":
            return var1.IIllI11l11IlIllI1II1I11IIlIl11;
         case "t_since_entered_box":
            return var1.lllIl1I1l1I;
         case "t_since_left_box":
            return var1.lII1l1I1II1l1111ll1;
         case "effort_fatigue":
            return var1.I1l11I11IIII11I1;
         case "active_burst_ticks":
            return var1.lIllIl1Il11l1IIII1l1;
         case "input_forward":
            return var1.IlI1IllIll11llI1IIIIllIlI;
         case "input_backward":
            return var1.II1Ill11Il11II1l11I1lIl1111I11;
         case "input_left":
            return var1.lIll1lII1llII1l1I1II1;
         case "input_right":
            return var1.IlIl11llllII1lIlIl1I;
         case "input_jump":
            return var1.l1IIlI1lII1l11Il1llI1II;
         case "diff_y":
            return var1.I111111IllI1I11l111;
         case "distance_xz":
            return var1.IlI11I1lIl1llI1III1I1I11ll;
         case "target_motion_x":
            return var1.lIIl1Il11111lIlI1I1lll1l11ll1;
         case "target_motion_y":
            return var1.II11Illll11l1lIIlIIl1II1l11;
         case "target_motion_z":
            return var1.lI11IlI1Illl11llIll11lIIIl;
         case "player_motion_x":
            return var1.III11I1l11llIl1I;
         case "player_motion_y":
            return var1.lll1ll1l1IIIl1l11I11;
         case "player_motion_z":
            return var1.IlIl1llIIlIlll1l1IIIll;
         case "v18_geometry_unstable":
            return var1.llI1l1IIl1111ll1l11Ill1Il;
         case "v18_geometry_confidence":
            return var1.IIIlII11II11111lIlIl1l11II1lII;
         case "v18_inside_confidence":
            return var1.llI1ll11I1lIlIIlll1I1lI1111I1;
         case "v18_close_overlap":
            return var1.I11lIlII1I11l1l1Ill1;
         case "v18_center_absmax":
            return var1.IIIlllIlIll1Il111Ill1lI1111l;
         case "v18_prev_vel_absmax":
            return var1.I11IlI11l1IllI1I1I;
         case "v18_nearest_yaw_error":
            return var1.IIlI1Il1111II1Ill1I;
         case "v18_nearest_pitch_error":
            return var1.l111lllI1llI;
         case "v18_aim_yaw_error":
            return var1.Illl1I1I1lI1IlIl1I;
         case "v18_aim_pitch_error":
            return var1.lI11111l111;
         case "prev_action_yaw_count":
            return var1.I1II1ll1lIl1IlIl1IlIllll;
         case "prev_action_pitch_count":
            return var1.llIII11l1I11Ill1111I11l11;
         case "prev2_action_yaw_count":
            return var1.Il1I1Ill1I1IlII1III1l1I1;
         case "prev2_action_pitch_count":
            return var1.IIII1II1IllI1II11111Ill11llIl;
         default:
            return Float.NaN;
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private boolean I1lIIII1III1lIlIl1l(float var1, float var2) {
      if (!this.isFinite(var1) || Math.abs(var1) < 6.0F) {
         return false;
      } else {
         return this.isFinite(var2) && !(Math.abs(var2) <= 1.0F) ? Math.signum(var1) != Math.signum(var2) : true;
      }
   }

   private void lI1I1l1l1I11Il1lI1lll11ll11IlI() {
      if (!Gz.isLoaded() && !this.IlI1I1lllIIlI11I1I) {
         this.IlI1I1lllIIlI11I1I = true;
         Gz.l1ll1III1IlI11I11llI();
      }
   }

   private boolean l1lll11l1l(Vec3d var1) {
      return var1 != null && this.isFinite((float)var1.x) && this.isFinite((float)var1.y) && this.isFinite((float)var1.z);
   }

   private l1I1IlllIlI.l1I1IlllIlI_1 II1Il11l111II11IIl(l1I1IlllIlI.l1I1IlllIlI_1 var1) {
      if (var1 == null) {
         return null;
      }

      float var2 = Gz.II1Il1l1II1I111lIll1lI1l11I();
      if (this.isFinite(var2) && !(var2 <= 0.0F)) {
         float var3 = var1.lIII1II1Il1lll1lIIlII / var2 + this.lI1Il11llIII111;
         float var4 = var1.Illl1l11ll / var2 + this.lI1I1l1111ll1IIlIllllllll1I1;
         if (this.isFinite(var3) && this.isFinite(var4)) {
            int var5 = Math.round(var3);
            int var6 = Math.round(var4);
            this.lI1Il11llIII111 = var3 - var5;
            this.lI1I1l1111ll1IIlIllllllll1I1 = var4 - var6;
            return new l1I1IlllIlI.l1I1IlllIlI_1(var5 * var2, var6 * var2, var3, var4, var5, var6, this.lI1Il11llIII111, this.lI1I1l1111ll1IIlIllllllll1I1);
         } else {
            this.lI1Il11llIII111 = 0.0F;
            this.lI1I1l1111ll1IIlIllllllll1I1 = 0.0F;
            return null;
         }
      } else {
         this.lI1Il11llIII111 = 0.0F;
         this.lI1I1l1111ll1IIlIllllllll1I1 = 0.0F;
         return null;
      }
   }

   private float I1I1lI111lII1(float var1, float var2) {
      float var3 = var1 - var2;
      return !Float.isFinite(var3) ? var1 : var2 + MathHelper.wrapDegrees(var3);
   }

   public Rotation II1Il11l111II11IIl(GownoRotationConfig var1, Rotation var2, LivingEntity var3) {
      if (__avt == 23070) {
         Rotation var4 = GA.I1IIIII1IIlIIllIlI1I1l1l1lIII();
         this.lI1I1l1l1I11Il1lI1lll11ll11IlI();
         if (!Gz.I1IlIIlll1Il11lllI11Il()) {
            this.lllI1lIIII11l11l1();
            return var4;
         }

         GC.player.tick();
         if (var2 == null || var2.IIIIl11lII1I1lIllIl()) {
            this.lllI1lIIII11l11l1();
            return var4;
         }

         if (var3 != null && var3.isAlive()) {
            int var5 = var3.getId();
            if (this.lll1II1lI1II11IlIlI != var5) {
               this.lllI1lIIII11l11l1();
               this.lll1II1lI1II11IlIlI = var5;
            }

            l1I1IlllIlI.II1Il11l111II11IIl var6 = this.II1Il11l111II11IIl(var4, var3);
            if (var6 == null) {
               this.lllI1lIIII11l11l1();
               return var4;
            }

            String[] var7 = Gz.I11I1III1I1I11111lllII111l();
            float[] var8 = this.II1Il11l111II11IIl(var6, var7);
            int var9 = Gz.Ill1IIlI1lIlIIIl111l();
            if (var8 != null && var8.length == var9 && this.l1I1IIl111Il1l1l(var8)) {
               this.IllI1Ill11lIIlIlI1IIl11 = (float[])var8.clone();
               llIl1I1l1Il1IlIlI.l1IIl11lI var10 = Gz.II1Il11l111II11IIl(var8, var6.lIll1lll1lI1I, var6.llII11l111l1lI1lll1);
               if (var10 == null) {
                  this.I11IIIl1IllIlII1 = null;
                  return var4;
               }

               l1I1IlllIlI.l1I1IlllIlI_1 var11 = this.l1IIl11lI(var10.I1Il1l1l111II11Illlll11lIIIIl(), var10.l1IllII11IlIlI1I1l1IIl1I1ll1());
               if (var11 == null) {
                  this.I11IIIl1IllIlII1 = null;
                  return var4;
               }

               l1I1IlllIlI.l1I1IlllIlI_1 var12 = this.II1Il11l111II11IIl(var11);
               if (var12 != null && this.isFinite(var12.lIII1II1Il1lll1lIIlII) && this.isFinite(var12.Illl1l11ll)) {
                  var12 = this.II1Il11l111II11IIl(var6, var12);
                  if (var12 != null && this.isFinite(var12.lIII1II1Il1lll1lIIlII) && this.isFinite(var12.Illl1l11ll)) {
                     this.I11IIIl1IllIlII1 = var10.II1Il11l111II11IIl(
                        var12.lIII1II1Il1lll1lIIlII,
                        var12.Illl1l11ll,
                        var6.lIll1lll1lI1I,
                        var6.llII11l111l1lI1lll1,
                        var12.lIlIIllIlIl1I1Illl1II1lI1I,
                        var12.lllI1IlIIlI1lIllIlI1IllIII11,
                        var12.ll1IlllIlI11I1l1ll,
                        var12.I1I1llll11llIlI11,
                        var12.llIl111I11,
                        var12.I111lIll11ll
                     );
                     this.Il1I1Ill1I1IlII1III1l1I1 = this.I1II1ll1lIl1IlIl1IlIllll;
                     this.IIII1II1IllI1II11111Ill11llIl = this.llIII11l1I11Ill1111I11l11;
                     this.I1II1ll1lIl1IlIl1IlIllll = var12.ll1IlllIlI11I1l1ll;
                     this.llIII11l1I11Ill1111I11l11 = var12.I1I1llll11llIlI11;
                     Rotation var13 = var4.IlII1lII1lIIIll(var12.lIII1II1Il1lll1lIIlII, var12.Illl1l11ll);
                     return new Rotation(var13.I1lIlI1lI11I1lIIII(), MathHelper.clamp(var13.lIl11l1I1lllI1I1l(), -90.0F, 90.0F));
                  } else {
                     this.I11IIIl1IllIlII1 = null;
                     return var4;
                  }
               } else {
                  this.I11IIIl1IllIlII1 = null;
                  return var4;
               }
            } else {
               this.lllI1lIIII11l11l1();
               return var4;
            }
         } else {
            this.lllI1lIIII11l11l1();
            return var4;
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private float MojangApi(float var1, float var2) {
      float var3 = MathHelper.clamp(Math.abs(var1) * 0.12F, 2.0F, var2);
      return Math.copySign(Math.round(var3), var1);
   }

   private float I1l11IIlIIIll1l1lI1II(float var1, float var2) {
      return this.isFinite(var1) && this.isFinite(var2) && !(var2 <= 0.0F) ? var1 / var2 : 0.0F;
   }

   private l1I1IlllIlI.II1Il11l111II11IIl II1Il11l111II11IIl(Rotation var1, LivingEntity var2) {
      if (var1 != null && var2 != null) {
         Box var3 = var2.getBoundingBox();
         Vec3d var4 = GC.player.getEntityPos();
         Vec3d var5 = GC.player.getEyePos();
         Vec3d var6 = var3.getCenter();
         Rotation var7 = I1I111ll.IIIl1llll1lIIlI1lIlII1l1lI1III(var6.subtract(var5));
         l1I11III1lllIII1l var8 = var1.CosmeticsConfig(var7);
         float var9 = var8.l1llI1lI1l1I1lIIl1lIll();
         float var10 = var8.l1llIlI1Il();
         if (this.isFinite(var9) && this.isFinite(var10)) {
            float var11 = Float.MAX_VALUE;
            float var12 = -Float.MAX_VALUE;
            float var13 = Float.MAX_VALUE;
            float var14 = -Float.MAX_VALUE;
            Vec3d[] var15 = new Vec3d[]{
               new Vec3d(var3.minX, var3.minY, var3.minZ),
               new Vec3d(var3.minX, var3.minY, var3.maxZ),
               new Vec3d(var3.minX, var3.maxY, var3.minZ),
               new Vec3d(var3.minX, var3.maxY, var3.maxZ),
               new Vec3d(var3.maxX, var3.minY, var3.minZ),
               new Vec3d(var3.maxX, var3.minY, var3.maxZ),
               new Vec3d(var3.maxX, var3.maxY, var3.minZ),
               new Vec3d(var3.maxX, var3.maxY, var3.maxZ)
            };

            for (Vec3d var19 : var15) {
               Rotation var20 = I1I111ll.IIIl1llll1lIIlI1lIlII1l1lI1III(var19.subtract(var5));
               l1I11III1lllIII1l var21 = var1.CosmeticsConfig(var20);
               float var22 = var21.l1llIlI1Il();
               if (this.isFinite(var21.l1llI1lI1l1I1lIIl1lIll()) && this.isFinite(var22)) {
                  float var23 = this.I1I1lI111lII1(var21.l1llI1lI1l1I1lIIl1lIll(), var9);
                  var11 = Math.min(var11, var23);
                  var12 = Math.max(var12, var23);
                  var13 = Math.min(var13, var22);
                  var14 = Math.max(var14, var22);
               }
            }

            if (var11 == Float.MAX_VALUE) {
               var11 = var9;
               var12 = var9;
               var13 = var10;
               var14 = var10;
            }

            float var43 = var12 - var11;
            float var44 = var14 - var13;
            boolean var45 = var11 <= 0.0F && var12 >= 0.0F;
            boolean var46 = var13 <= 0.0F && var14 >= 0.0F;
            boolean var47 = var45 && var46;
            float var48 = 0.0F;
            if (var45 && Math.abs(var43) > 1.0E-6F) {
               var48 = MathHelper.clamp((0.0F - var11) / var43, 0.0F, 1.0F);
            }

            float var49 = 0.0F;
            if (var46 && Math.abs(var44) > 1.0E-6F) {
               var49 = MathHelper.clamp((0.0F - var13) / var44, 0.0F, 1.0F);
            }

            float var50 = 0.0F;
            float var24 = 0.0F;
            if (this.II1l11111IlI1I1lIIl11III) {
               var50 = MathHelper.wrapDegrees(var1.I1lIlI1lI11I1lIIII() - this.I1II1lIl1I1Il1);
               var24 = var1.lIl11l1I1lllI1I1l() - this.l111l1IllIlI1l1;
            }

            float var25 = var50 - this.I1llII1II11I111lIllIlII11I1III;
            float var26 = var24 - this.II1l1IlIlllIII1l1IlIII1I1ll1l;
            float var27 = var25 - this.I11l1I1l1I;
            float var28 = var26 - this.llll1Il1lll1l1l1IlI11lI1l1I1I;
            this.lIlI1IIIIlIIIlIIlIl = var47 ? MathHelper.clamp(this.lIlI1IIIIlIIIlIIlIl + 1.0F, 0.0F, 50.0F) : 0.0F;
            this.II111llIl1Il1IIIlIIl11 = var47 ? 0.0F : Math.min(this.II111llIl1Il1IIIlIIl11 + 1.0F, 8.0F);
            if (var47) {
               this.lllIl1I1l1I = MathHelper.clamp(this.lI1llllIl1I11IlI1I ? this.lllIl1I1l1I + 1.0F : 1.0F, 0.0F, 176.0F);
               this.lII1l1I1II1l1111ll1 = 0.0F;
            } else {
               this.lllIl1I1l1I = 0.0F;
               this.lII1l1I1II1l1111ll1 = MathHelper.clamp(this.lI1llllIl1I11IlI1I ? 1.0F : this.lII1l1I1II1l1111ll1 + 1.0F, 0.0F, 8.0F);
            }

            this.II1Il11l111II11IIl(var43, var44, var50, var24, var47);
            float var29 = (float)(var6.x - var5.x);
            float var30 = Math.abs((float)(var6.y - var5.y));
            float var31 = (float)(var6.z - var5.z);
            float var32 = this.hypot(var29, var31);
            float var33 = this.hypot(var32, var30);
            float var34 = this.llIlIl1111Il1IIllll1II1l11lll ? this.hypot(this.IlII11I1III1, this.lI111Il1l1I1lI1I) : var33;
            float var35 = this.llIlIl1111Il1IIllll1II1l11lll ? MathHelper.wrapDegrees(var9 - this.I1l1I11IlIIl) : 0.0F;
            float var36 = this.llIlIl1111Il1IIllll1II1l11lll ? var10 - this.Illl1lI11Il11lllllIl1IIl111I : 0.0F;
            float var37 = var33 - var34;
            Vec3d var38 = this.llIlIl1111Il1IIllll1II1l11lll
               ? var6.subtract(this.I1I11ll111llIllIII1I, this.Ill1I11IIIlI1111lIll, this.ll1IIIl1I1II)
               : Vec3d.ZERO;
            if (!this.l1lll11l1l(var38) || var38.lengthSquared() <= 1.0E-10) {
               Vec3d var39 = var2.getVelocity();
               var38 = this.l1lll11l1l(var39) ? var39 : Vec3d.ZERO;
            }

            Vec3d var51 = this.llIlIl1111Il1IIllll1II1l11lll
               ? var4.subtract(this.l1IIII11lII1lI1l1II111lIl1, this.l11IlIlIII11I1l1ll1, this.I1lI1I1Il)
               : Vec3d.ZERO;
            if (!this.l1lll11l1l(var51) || var51.lengthSquared() <= 1.0E-10) {
               Vec3d var40 = GC.player.getVelocity();
               var51 = this.l1lll11l1l(var40) ? var40 : Vec3d.ZERO;
            }

            float var52 = Gz.II1Il1l1II1I111lIll1lI1l11I();
            if (this.isFinite(var52) && !(var52 <= 0.0F)) {
               l1I1IlllIlI.II1Il11l111II11IIl var41 = new l1I1IlllIlI.II1Il11l111II11IIl();
               var41.IIlllIl11Ill111l1I = var9;
               var41.ll1I1Ill1III1III11lI1IIl = var10;
               var41.lIl1l1lI1llllIlIlIlll1 = var11;
               var41.lll11l1llllII111I = var12;
               var41.ll1llll1l1Ill1lIIl1I1II1I111lI = var13;
               var41.lll1lIl1ll11 = var14;
               var41.Il1111I11IIlI11lIII = var43;
               var41.l11I11ll1I11lIII1ll11IIll1I = var44;
               var41.I11I111l1l11IIlIll1l1l1I1lIl1 = var48;
               var41.II1Il1III11111Ill = var49;
               var41.I111111IllI1I11l111 = var30;
               var41.IllIIlllll1 = var33;
               var41.IlI11I1lIl1llI1III1I1I11ll = var32;
               var41.lI1I1IllIllIllI1I1IIl = var47;
               var41.lIII1lIl1 = this.lIlI1IIIIlIIIlIIlIl;
               var41.I1lI11lI1IllllIIl1IlI11II = this.II111llIl1Il1IIIlIIl11;
               var41.l11l11Ill1l11Il = var35;
               var41.l1IllIIl1IlI11Il1lI = var36;
               var41.I1IIIlIIIl1ll1III1 = var37;
               var41.lIIl1Il11111lIlI1I1lll1l11ll1 = (float)var38.x;
               var41.II11Illll11l1lIIlIIl1II1l11 = (float)var38.y;
               var41.lI11IlI1Illl11llIll11lIIIl = (float)var38.z;
               var41.III11I1l11llIl1I = (float)var51.x;
               var41.lll1ll1l1IIIl1l11I11 = (float)var51.y;
               var41.IlIl1llIIlIlll1l1IIIll = (float)var51.z;
               var41.lIll1lll1lI1I = var50;
               var41.llII11l111l1lI1lll1 = var24;
               var41.l1lIIl1Il1l1IIIl1IIlI = var25;
               var41.I1l1IIIlIlll1I = var26;
               var41.IlII1l1lIIIl111IlIII1II = var27;
               var41.Il11Il1111lIlIllIlIll1Il = var28;
               var41.I1IIl1llIllIIIlll1 = var9 / Math.max(Math.abs(var43), 0.1F);
               var41.I1I1I1llIlIlII1IIlIIl1111I = var10 / Math.max(Math.abs(var44), 0.1F);
               var41.l1lI1lIlI111llIIllIl1lIIl1 = this.hypot(var9, var10);
               float var42 = (float)Math.atan2(var10, var9);
               var41.Il1l11l1111 = (float)Math.sin(var42);
               var41.IIllI11l11IlIllI1II1I11IIlIl11 = (float)Math.cos(var42);
               var41.lllIl1I1l1I = this.lllIl1I1l1I;
               var41.lII1l1I1II1l1111ll1 = this.lII1l1I1II1l1111ll1;
               var41.I1l11I11IIII11I1 = this.I1l11I11IIII11I1;
               var41.lIllIl1Il11l1IIII1l1 = this.lIllIl1Il11l1IIII1l1;
               var41.IlI1IllIll11llI1IIIIllIlI = GC.player.input.playerInput.forward() ? 1.0F : 0.0F;
               var41.II1Ill11Il11II1l11I1lIl1111I11 = GC.player.input.playerInput.backward() ? 1.0F : 0.0F;
               var41.lIll1lII1llII1l1I1II1 = GC.player.input.playerInput.left() ? 1.0F : 0.0F;
               var41.IlIl11llllII1lIlIl1I = GC.player.input.playerInput.right() ? 1.0F : 0.0F;
               var41.l1IIlI1lII1l11Il1llI1II = GC.player.input.playerInput.jump() ? 1.0F : 0.0F;
               var41.IlllI1lll11lIl = var52;
               var41.I1II1ll1lIl1IlIl1IlIllll = this.I1II1ll1lIl1IlIl1IlIllll;
               var41.llIII11l1I11Ill1111I11l11 = this.llIII11l1I11Ill1111I11l11;
               var41.Il1I1Ill1I1IlII1III1l1I1 = this.Il1I1Ill1I1IlII1III1l1I1;
               var41.IIII1II1IllI1II11111Ill11llIl = this.IIII1II1IllI1II11111Ill11llIl;
               this.II1Il11l111II11IIl(var41);
               this.II1l11111IlI1I1lIIl11III = true;
               this.I1II1lIl1I1Il1 = var1.I1lIlI1lI11I1lIIII();
               this.l111l1IllIlI1l1 = var1.lIl11l1I1lllI1I1l();
               this.I1llII1II11I111lIllIlII11I1III = var50;
               this.II1l1IlIlllIII1l1IlIII1I1ll1l = var24;
               this.I11l1I1l1I = var25;
               this.llll1Il1lll1l1l1IlI11lI1l1I1I = var26;
               this.llIlIl1111Il1IIllll1II1l11lll = true;
               this.I1l1I11IlIIl = var9;
               this.Illl1lI11Il11lllllIl1IIl111I = var10;
               this.IlII11I1III1 = var32;
               this.lI111Il1l1I1lI1I = var30;
               this.I1I11ll111llIllIII1I = var6.x;
               this.Ill1I11IIIlI1111lIll = var6.y;
               this.ll1IIIl1I1II = var6.z;
               this.l1IIII11lII1lI1l1II111lIl1 = var4.x;
               this.l11IlIlIII11I1l1ll1 = var4.y;
               this.I1lI1I1Il = var4.z;
               this.lI1llllIl1I11IlI1I = var47;
               return var41;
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

   private boolean l1I1IIl111Il1l1l(float[] var1) {
      if (var1 == null) {
         return false;
      }

      for (float var5 : var1) {
         if (!this.isFinite(var5)) {
            return false;
         }
      }

      return true;
   }

   public static final class II1Il11l111II11IIl {
      float IIlllIl11Ill111l1I;
      float ll1I1Ill1III1III11lI1IIl;
      float lIl1l1lI1llllIlIlIlll1;
      float lll11l1llllII111I;
      float ll1llll1l1Ill1lIIl1I1II1I111lI;
      float lll1lIl1ll11;
      float Il1111I11IIlI11lIII;
      float l11I11ll1I11lIII1ll11IIll1I;
      float I11I111l1l11IIlIll1l1l1I1lIl1;
      float II1Il1III11111Ill;
      float I111111IllI1I11l111;
      float IllIIlllll1;
      float IlI11I1lIl1llI1III1I1I11ll;
      boolean lI1I1IllIllIllI1I1IIl;
      float lIII1lIl1;
      float I1lI11lI1IllllIIl1IlI11II;
      float l11l11Ill1l11Il;
      float l1IllIIl1IlI11Il1lI;
      float I1IIIlIIIl1ll1III1;
      float lIIl1Il11111lIlI1I1lll1l11ll1;
      float II11Illll11l1lIIlIIl1II1l11;
      float lI11IlI1Illl11llIll11lIIIl;
      float III11I1l11llIl1I;
      float lll1ll1l1IIIl1l11I11;
      float IlIl1llIIlIlll1l1IIIll;
      float lIll1lll1lI1I;
      float llII11l111l1lI1lll1;
      float l1lIIl1Il1l1IIIl1IIlI;
      float I1l1IIIlIlll1I;
      float IlII1l1lIIIl111IlIII1II;
      float Il11Il1111lIlIllIlIll1Il;
      float I1IIl1llIllIIIlll1;
      float I1I1I1llIlIlII1IIlIIl1111I;
      float l1lI1lIlI111llIIllIl1lIIl1;
      float Il1l11l1111;
      float IIllI11l11IlIllI1II1I11IIlIl11;
      float lllIl1I1l1I;
      float lII1l1I1II1l1111ll1;
      float I1l11I11IIII11I1;
      float lIllIl1Il11l1IIII1l1;
      float IlI1IllIll11llI1IIIIllIlI;
      float II1Ill11Il11II1l11I1lIl1111I11;
      float lIll1lII1llII1l1I1II1;
      float IlIl11llllII1lIlIl1I;
      float l1IIlI1lII1l11Il1llI1II;
      float IlllI1lll11lIl;
      float llI1l1IIl1111ll1l11Ill1Il;
      float IIIlII11II11111lIlIl1l11II1lII;
      float llI1ll11I1lIlIIlll1I1lI1111I1;
      float I11lIlII1I11l1l1Ill1;
      float IIIlllIlIll1Il111Ill1lI1111l;
      float I11IlI11l1IllI1I1I;
      float IIlI1Il1111II1Ill1I;
      float l111lllI1llI;
      float Illl1I1I1lI1IlIl1I;
      float lI11111l111;
      float I1II1ll1lIl1IlIl1IlIllll;
      float llIII11l1I11Ill1111I11l11;
      float Il1I1Ill1I1IlII1III1l1I1;
      float IIII1II1IllI1II11111Ill11llIl;
      private static final int __avt = 0;

      private static int __aetherealVaultGate() {
         return 0;
      }
   }

   public static final class l1I1IlllIlI_1 {
      final float lIII1II1Il1lll1lIIlII;
      final float Illl1l11ll;
      final float lIlIIllIlIl1I1Illl1II1lI1I;
      final float lllI1IlIIlI1lIllIlI1IllIII11;
      final float ll1IlllIlI11I1l1ll;
      final float I1I1llll11llIlI11;
      final float llIl111I11;
      final float I111lIll11ll;
      private static final int __avt = 0;

      private static int __aetherealVaultGate() {
         return 0;
      }

      l1I1IlllIlI_1(float var1, float var2) {
         this(var1, var2, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
      }

      l1I1IlllIlI_1(float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8) {
         this.lIII1II1Il1lll1lIIlII = var1;
         this.Illl1l11ll = var2;
         this.lIlIIllIlIl1I1Illl1II1lI1I = var3;
         this.lllI1IlIIlI1lIllIlI1IllIII11 = var4;
         this.ll1IlllIlI11I1l1ll = var5;
         this.I1I1llll11llIlI11 = var6;
         this.llIl111I11 = var7;
         this.I111lIll11ll = var8;
      }
   }
}
