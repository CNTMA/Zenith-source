package org.zenith.base.rotation.mods;

import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.util.math.MathHelper;
import org.zenith.I1l1I1II1ll1ll1111;
import org.zenith.Rotation;

public final class lIIl11l111lIIl1ll extends I1l1I1II1ll1ll1111 {
   private static final float I1IIIl1lllIIIl1l111lIIl1 = 70.0F;
   private static final float lII1I1ll1IIl = 0.5F;
   private float lllI1Il1l11llIllIIllIIlI1 = 0.75F;
   private float llIIIIIlII1l1II1lll1llllIl;
   private float IlIlI1ll1IIII;
   private static final int __avt = 23070;

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public void l1I1lI1I11(float var1) {
      if (__avt == 23070) {
         this.lllI1Il1l11llIllIIllIIlI1 = MathHelper.clamp(var1, 0.1F, 0.95F);
      } else {
         throw new IllegalStateException();
      }
   }

   public Rotation l1lll11l1l(Rotation var1) {
      if (__avt == 23070) {
         Rotation var2 = GA.I1IIIII1IIlIIllIlI1I1l1l1lIII();
         ThreadLocalRandom var3 = ThreadLocalRandom.current();
         float var4 = MathHelper.wrapDegrees(var1.I1lIlI1lI11I1lIIII() - var2.I1lIlI1lI11I1lIIII());
         float var5 = var1.lIl11l1I1lllI1I1l() - var2.lIl11l1I1lllI1I1l();
         if (Math.abs(var4) < 0.5F && Math.abs(var5) < 0.5F) {
            this.llIIIIIlII1l1II1lll1llllIl = this.IlIlI1ll1IIII = 0.0F;
            return var2;
         }

         float var6 = this.lllI1Il1l11llIllIIllIIlI1 * (0.9F + var3.nextFloat() * 0.2F);
         float var7 = MathHelper.clamp(var4 * var6, -70.0F, 70.0F);
         float var8 = MathHelper.clamp(var5 * var6 * 0.6F, -35.0F, 35.0F);
         float var9 = 0.03F + Math.abs(var7) * 0.01F;
         var7 += (float)var3.nextGaussian() * var9 + this.llIIIIIlII1l1II1lll1llllIl;
         var8 += (float)var3.nextGaussian() * var9 * 0.6F + this.IlIlI1ll1IIII;
         float var10 = Rotation.IllI11l1III();
         if (!(var10 > 0.0F) || Float.isInfinite(var10)) {
            var10 = 0.15F;
         }

         float var11 = Math.round(var7 / var10) * var10;
         float var12 = Math.round(var8 / var10) * var10;
         this.llIIIIIlII1l1II1lll1llllIl = var7 - var11;
         this.IlIlI1ll1IIII = var8 - var12;
         return new Rotation(var2.I1lIlI1lI11I1lIIII() + var11, MathHelper.clamp(var2.lIl11l1I1lllI1I1l() + var12, -90.0F, 90.0F), true);
      } else {
         throw new IllegalStateException();
      }
   }
}
