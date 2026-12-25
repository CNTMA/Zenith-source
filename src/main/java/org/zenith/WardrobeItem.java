package org.zenith;

public final class WardrobeItem {
   private final String IIlI11llI11l1IIlIII11II;
   private final WardrobeSlot IIII11l1lIllI1I1l1I1l;
   private final Il1lll1IlI11III1 lll1II1IlIlI1;
   private final String l1lI1III1llI111I1lIlll;
   private final String I1llIlll11l1I1II111lll1IlI11;
   private final String I11III111IIlI111I1IIl1lIlIl;
   private static final int __avt = 23070;

   public String RotationManager() {
      return this.IIlI11llI11l1IIlIII11II;
   }

   public String Il1llI1I() {
      if (__avt == 23070) {
         return "wardrobe.item." + this.IIlI11llI11l1IIlIII11II;
      } else {
         throw new IllegalStateException();
      }
   }

   public lI1lIl1I111II1l1II I1I11lIIlIlII() {
      if (__avt == 23070) {
         return this.IIII11l1lIllI1I1l1I1l.I1I11lIIlIlII();
      } else {
         throw new IllegalStateException();
      }
   }

   public WardrobeItem(String var1, WardrobeSlot var2, Il1lll1IlI11III1 var3, String var4, String var5, String var6) {
      this.IIlI11llI11l1IIlIII11II = var1;
      this.IIII11l1lIllI1I1l1I1l = var2;
      this.lll1II1IlIlI1 = var3;
      this.l1lI1III1llI111I1lIlll = var4;
      this.I1llIlll11l1I1II111lll1IlI11 = var5;
      this.I11III111IIlI111I1IIl1lIlIl = var6;
   }

   public String l1lIIIIl1I() {
      return this.I11III111IIlI111I1IIl1lIlIl;
   }

   public String lI111l1I111() {
      return "wardrobe.item." + this.IIlI11llI11l1IIlIII11II + ".desc";
   }

   public WardrobeSlot I11I1I1l1() {
      return this.IIII11l1lIllI1I1l1I1l;
   }

   public Il1lll1IlI11III1 IlII1llll1lll11lIl1() {
      return this.lll1II1IlIlI1;
   }

   public String llIIIl1llll1IlllIlll1II1() {
      return this.l1lI1III1llI111I1lIlll;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public String I1l11l1IIIl1llIlI11II() {
      return this.I1llIlll11l1I1II111lll1IlI11;
   }
}
