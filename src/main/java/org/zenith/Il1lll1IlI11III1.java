package org.zenith;

import java.util.Locale;

public enum Il1lll1IlI11III1 {
   lIlI1I1III11l1IIl1IllIl1l(-6642771, false, 0),
   Ill1I1Ill1Il1I1I(-11557889, false, 1),
   llI11IllllII1(-5018625, true, 2),
   IllIlIl1l111III1l1111ll11I1ll(-19651, true, 3),
   l1lIlI11l11llI(-45189, true, 4);

   private final int IIlIlIl1Il111;
   private final boolean II1Il1l1lIIIIlIIl1ll1II1111I1;
   private final int Illl1l111IlIIIIlIllI1l;
   private static final int __avt = __aetherealVaultGate();

   public boolean lIllIIIllIlII1ll1I1llI() {
      return this.II1Il1l1lIIIIlIIl1ll1II1111I1;
   }

   public static Il1lll1IlI11III1 WardrobeShotsManager(String var0) {
      if (var0 == null) {
         return lIlI1I1III11l1IIl1IllIl1l;
      }

      try {
         return valueOf(var0.strip().toUpperCase(Locale.ROOT));
      } catch (IllegalArgumentException var2) {
         return lIlI1I1III11l1IIl1IllIl1l;
      }
   }

   public int I1lll11l() {
      return this.IIlIlIl1Il111;
   }

   public String key() {
      return "wardrobe.rarity." + this.name().toLowerCase(Locale.ROOT);
   }

   public int lIIIlIlllII1I1Il1I1IlI() {
      return this.Illl1l111IlIIIIlIllI1l;
   }

   Il1lll1IlI11III1(int var3, boolean var4, int var5) {
      this.IIlIlIl1Il111 = var3;
      this.II1Il1l1lIIIIlIIl1ll1II1111I1 = var4;
      this.Illl1l111IlIIIIlIllI1l = var5;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }
}
