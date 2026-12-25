package org.zenith;

import net.minecraft.util.Identifier;

public final class lIl1IllIII1lI {
   private final I1II1Il1I1ll11Il1I1llI11 llI1l11l11l1l1l1111IIlIlI1;
   private final lll11lIl1IlllI11lIlI1IlIlIIIIl II1lIl111II1l1I1ll1IlI1II1ll1;
   private final Identifier[] l1ll1IlI11lll11I1IlIl1l1IlIl1;
   private final IIIl1llll1lIIlI1lIlII1l1lI1III l11lIl1lI1l11IIl11I1IIll;
   private final Ill1lI1III11I111IlIIl Illlll111;
   private final lI1lIIlIIll1.II1Il11l111II11IIl llllllIl1I1;
   private final boolean l1111IlI1I1lIlIIIIl1lIlIIlI;
   private static final float III1ll1IIllI1lI1ll1lIIIIlI1 = 0.5F;
   private static final float IIIIl1I1I = 0.75F;
   private static final int __avt = 23070;

   public boolean lI1IlI1I1I11I11ll1II1() {
      return this.l1111IlI1I1lIlIIIIl1lIlIIlI;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private static boolean II1Il11l111II11IIl(lll11lIl1IlllI11lIlI1IlIlIIIIl var0, lI1lIIlIIll1.II1Il11l111II11IIl var1, Ill1lI1III11I111IlIIl var2) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      float[] var3 = var0.Illl1IIIIlIIIll1lllIlI();
      float var4 = Math.abs((var3[3] - var3[0]) * var1.IIIIII11l1IIl1l11lI1l1ll());
      boolean var5 = var2 == Ill1lI1III11I111IlIIl.IlIlIl11lllI11lI1Ill1lIllI || var2 == Ill1lI1III11I111IlIIl.Il11I1lI1l1ll11lI1lIl1l1llI;
      return var4 < (var5 ? 0.75F : 0.5F);
   }

   public I1II1Il1I1ll11Il1I1llI11 llllIIl1IIlIl11l1I() {
      if (__avt == 23070) {
         return this.llI1l11l11l1l1l1111IIlIlI1;
      } else {
         throw new IllegalStateException();
      }
   }

   public Identifier texture() {
      return this.l1ll1IlI11lll11I1IlIl1l1IlIl1[0];
   }

   public Identifier[] II1IIll1IlI1llII1lIlI1I1() {
      return this.l1ll1IlI11lll11I1IlIl1l1IlIl1;
   }

   public IIIl1llll1lIIlI1lIlII1l1lI1III ll11II111111I1I1IlIIl11111lI1() {
      return this.l11lIl1lI1l11IIl11I1IIll;
   }

   public Ill1lI1III11I111IlIIl I1ll1lllIII11l1() {
      return this.Illlll111;
   }

   lIl1IllIII1lI(
      I1II1Il1I1ll11Il1I1llI11 var1, lll11lIl1IlllI11lIlI1IlIlIIIIl var2, Identifier[] var3, IIIl1llll1lIIlI1lIlII1l1lI1III var4, lllI1IIllI1II1 var5
   ) {
      this.llI1l11l11l1l1l1111IIlIlI1 = var1;
      this.II1lIl111II1l1I1ll1IlI1II1ll1 = var2;
      this.l1ll1IlI11lll11I1IlIl1l1IlIl1 = var3;
      this.l11lIl1lI1l11IIl11I1IIll = var4;
      this.Illlll111 = var5 == null ? var1.I1ll1lllIII11l1() : var5.l1IIl11lI(var1);
      lI1lIIlIIll1.II1Il11l111II11IIl var6 = lI1lIIlIIll1.II1Il11l111II11IIl(var1.lI11l1I1l11(), var1.IIlI1l1IllIIII1I1ll1l1l(), this.Illlll111);
      lllI1IIllI1II1.II1Il11l111II11IIl var7 = var5 == null ? null : var5.lIlIlI1l1IIl(var1.RotationManager());
      this.llllllIl1I1 = var7 != null
         ? var5.II1Il11l111II11IIl(var1.RotationManager(), var6)
         : ll1lII1l1I1IlIl1II1.II1Il11l111II11IIl(var6, this.Illlll111, var2.Illl1IIIIlIIIll1lllIlI());
      this.l1111IlI1I1lIlIIIIl1lIlIIlI = var1.lI1IlI1I1I11I11ll1II1()
         && this.Illlll111.l1I11Il1lllI() != null
         && II1Il11l111II11IIl(var2, this.llllllIl1I1, this.Illlll111);
   }

   public lll11lIl1IlllI11lIlI1IlIlIIIIl IllIIlIlIl1I1I111111IIlI11() {
      return this.II1lIl111II1l1I1ll1IlI1II1ll1;
   }

   public lI1lIIlIIll1.II1Il11l111II11IIl IIIlI1I1111l1I1IIll() {
      return this.llllllIl1I1;
   }
}
