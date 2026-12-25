package org.zenith;

import java.util.List;

public final class ll1lIlI11I1l11lll1ll {
   private final l1IlIII1I1l11l1l11 ll1lII1I1l11lIII1lII;
   private final int llllIlIlI1l1IIl1l1I1l11lIlIl;
   private final List<ll1lIlI11I1l11lll1ll.II1Il11l111II11IIl> l111111II11lll1I111I1l1IlI111;
   private final lI11ll1II111 lIIIIll1111;
   private final int lIIl1l1II;
   private static final int __avt = 23070;

   public static ll1lIlI11I1l11lll1ll II1Il11l111II11IIl(l1IlIII1I1l11l1l11 var0, int var1, lI11ll1II111 var2, int var3) {
      if (__avt == 23070) {
         return new ll1lIlI11I1l11lll1ll(var0, var1, List.of(), var2, var3);
      } else {
         throw new IllegalStateException();
      }
   }

   public int lI1l1I1Il11Ill1lI() {
      return Math.max(0, this.l111111II11lll1I111I1l1IlI111.size() - 1);
   }

   public int I1IIIl1lllIIIl1l111lIIl1() {
      return this.llllIlIlI1l1IIl1l1I1l11lIlIl;
   }

   public List<ll1lIlI11I1l11lll1ll.II1Il11l111II11IIl> lII1I1ll1IIl() {
      return this.l111111II11lll1I111I1l1IlI111;
   }

   public ll1lIlI11I1l11lll1ll.II1Il11l111II11IIl llIllIlI1III1ll11lI11IlI1() {
      return this.l111111II11lll1I111I1l1IlI111.isEmpty() ? null : this.l111111II11lll1I111I1l1IlI111.getFirst();
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public lI11ll1II111 lllI1Il1l11llIllIIllIIlI1() {
      return this.lIIIIll1111;
   }

   public boolean I1lll1Il1I1IlIlIIll() {
      if (__avt == 23070) {
         return !this.l111111II11lll1I111I1l1IlI111.isEmpty();
      } else {
         throw new IllegalStateException();
      }
   }

   public ll1lIlI11I1l11lll1ll(l1IlIII1I1l11l1l11 var1, int var2, List<ll1lIlI11I1l11lll1ll.II1Il11l111II11IIl> var3, lI11ll1II111 var4, int var5) {
      this.ll1lII1I1l11lIII1lII = var1;
      this.llllIlIlI1l1IIl1l1I1l11lIlIl = var2;
      this.l111111II11lll1I111I1l1IlI111 = var3;
      this.lIIIIll1111 = var4;
      this.lIIl1l1II = var5;
   }

   public int llIIIIIlII1l1II1lll1llllIl() {
      return this.lIIl1l1II;
   }

   public l1IlIII1I1l11l1l11 l1lIlII1l1I11ll11III1I11lI() {
      return this.ll1lII1I1l11lIII1lII;
   }

   public static final class II1Il11l111II11IIl {
      private final l1IlIII1I1l11l1l11 I11lll1lIlIllI1111ll1lIIIIlI;
      private final int lIIlI11llIl1lIlI1III1l11;
      private final int Il1ll1Ill11I111;
      private static final int __avt = 23070;

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public int I1IIIl1lllIIIl1l111lIIl1() {
         return this.lIIlI11llIl1lIlI1III1l11;
      }

      public II1Il11l111II11IIl(l1IlIII1I1l11l1l11 var1, int var2, int var3) {
         this.I11lll1lIlIllI1111ll1lIIIIlI = var1;
         this.lIIlI11llIl1lIlI1III1l11 = var2;
         this.Il1ll1Ill11I111 = var3;
      }

      public l1IlIII1I1l11l1l11 recipe() {
         return this.I11lll1lIlIllI1111ll1lIIIIlI;
      }

      @Override
      public String toString() {
         if (__avt == 23070) {
            return this.I11lll1lIlIllI1111ll1lIIIIlI.name() + " x" + this.lIIlI11llIl1lIlI1III1l11 + " (глубина " + this.Il1ll1Ill11I111 + ")";
         } else {
            throw new IllegalStateException();
         }
      }

      public int IlIlI1ll1IIII() {
         if (__avt == 23070) {
            return this.lIIlI11llIl1lIlI1III1l11 * this.I11lll1lIlIllI1111ll1lIIIIlI.lIl11Ill1111111l1llII11lllI();
         } else {
            throw new IllegalStateException();
         }
      }

      public int depth() {
         return this.Il1ll1Ill11I111;
      }
   }
}
