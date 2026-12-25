package org.zenith;

import java.util.Locale;

public enum Ill1lI1III11I111IlIIl {
   lllIlIlII11II1(Ill1lI1III11I111IlIIl.II1Il11l111II11IIl.Il1Il1llI),
   IlIll1I1lIIlll1(Ill1lI1III11I111IlIIl.II1Il11l111II11IIl.Il1Il1llI),
   l1l11Il11I1l1I1I1l1l11II(Ill1lI1III11I111IlIIl.II1Il11l111II11IIl.I1I1lIll1lIII1III1I1l11Ill1II),
   IlIlIl11lllI11lI1Ill1lIllI(Ill1lI1III11I111IlIIl.II1Il11l111II11IIl.I1I1I1l1lI),
   Il11I1lI1l1ll11lI1lIl1l1llI(Ill1lI1III11I111IlIIl.II1Il11l111II11IIl.I1ll1I1II11l1lIIlI1I1lIIl),
   llIlIll1I1l1l1ll1lIII1(Ill1lI1III11I111IlIIl.II1Il11l111II11IIl.lII1l1lI1lII11IlII),
   I1lI1IIIl11I1lll1Ill1(Ill1lI1III11I111IlIIl.II1Il11l111II11IIl.lll1l1lllIII1ll1I11lI1I1),
   lI11IIlII1l11IIll11lllI(Ill1lI1III11I111IlIIl.II1Il11l111II11IIl.I1I1lIll1lIII1III1I1l11Ill1II),
   lIIl11111IIlI1lI1Il1I11lI1(Ill1lI1III11I111IlIIl.II1Il11l111II11IIl.I1I1lIll1lIII1III1I1l11Ill1II),
   IllIl1Il1l(Ill1lI1III11I111IlIIl.II1Il11l111II11IIl.I1I1lIll1lIII1III1I1l11Ill1II),
   lI1lIll1II1111II1l1Il(Ill1lI1III11I111IlIIl.II1Il11l111II11IIl.lIllIIIllIlII1ll1I1llI),
   II1I1III1lIl1l1llI1llIl11l1I(Ill1lI1III11I111IlIIl.II1Il11l111II11IIl.lIllIIIllIlII1ll1I1llI),
   l1IlllIIIl1II1lllIIIl(Ill1lI1III11I111IlIIl.II1Il11l111II11IIl.lIllIIIllIlII1ll1I1llI),
   ll11IllIllI1lllI1(Ill1lI1III11I111IlIIl.II1Il11l111II11IIl.lIllIIIllIlII1ll1I1llI),
   lI11lI1I11(Ill1lI1III11I111IlIIl.II1Il11l111II11IIl.I1lIlIIllIl1lI11I1III1I1l1),
   IlII1l11I11lIll11l1I1lII(Ill1lI1III11I111IlIIl.II1Il11l111II11IIl.I1lIlIIllIl1lI11I1III1I1l1);

   private final Ill1lI1III11I111IlIIl.II1Il11l111II11IIl lI1III11lIII1IIllllIl;
   private static final int __avt = __aetherealVaultGate();

   Ill1lI1III11I111IlIIl(Ill1lI1III11I111IlIIl.II1Il11l111II11IIl var3) {
      this.lI1III11lIII1IIllllIl = var3;
   }

   public Ill1lI1III11I111IlIIl.II1Il11l111II11IIl l1I11Il1lllI() {
      return switch (this.lI1III11lIII1IIllllIl) {
         case I1I1I1l1lI -> Ill1lI1III11I111IlIIl.II1Il11l111II11IIl.I1ll1I1II11l1lIIlI1I1lIIl;
         case I1ll1I1II11l1lIIlI1I1lIIl -> Ill1lI1III11I111IlIIl.II1Il11l111II11IIl.I1I1I1l1lI;
         case lII1l1lI1lII11IlII -> Ill1lI1III11I111IlIIl.II1Il11l111II11IIl.lll1l1lllIII1ll1I11lI1I1;
         case lll1l1lllIII1ll1I11lI1I1 -> Ill1lI1III11I111IlIIl.II1Il11l111II11IIl.lII1l1lI1lII11IlII;
         default -> null;
      };
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public Ill1lI1III11I111IlIIl.II1Il11l111II11IIl WProf() {
      return this.lI1III11lIII1IIllllIl;
   }

   public boolean lIl1lllI1IlIl11lI1llllIll() {
      return this.lI1III11lIII1IIllllIl != Ill1lI1III11I111IlIIl.II1Il11l111II11IIl.I1lIlIIllIl1lI11I1III1I1l1;
   }

   public static Ill1lI1III11I111IlIIl PlayerTickEndEvent(String var0) {
      if (var0 != null && !var0.isBlank()) {
         try {
            return valueOf(var0.strip().toUpperCase(Locale.ROOT));
         } catch (IllegalArgumentException var2) {
            return IlII1l11I11lIll11l1I1lII;
         }
      } else {
         return IlII1l11I11lIll11l1I1lII;
      }
   }

   public enum II1Il11l111II11IIl {
      Il1Il1llI,
      I1I1lIll1lIII1III1I1l11Ill1II,
      I1I1I1l1lI,
      I1ll1I1II11l1lIIlI1I1lIIl,
      lII1l1lI1lII11IlII,
      lll1l1lllIII1ll1I11lI1I1,
      lIllIIIllIlII1ll1I1llI,
      I1lIlIIllIl1lI11I1III1I1l1;

      private static final int __avt = __aetherealVaultGate();

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }
}
