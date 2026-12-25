package org.zenith;

public enum I1Il1lIll {
   l1l11ll11I1111lI1II1ll1("talismans"),
   I1IIIl11Il1l1lIlIl1llIllI1l1("spheres"),
   ll1IlllI11I11Il11llll("gear"),
   I1llII11I11Il111l11l1l("potions"),
   l1l1l11II1I1ll11IIlI11("casts"),
   I1l11IlIl1l("spawners"),
   lIll1III1IIIII11I1I1llIl1I("keys"),
   I1IIl11IlI1IllII1l1ll1I("modifiers"),
   lII1l11111III11lIIl11l1l("valuables");

   private final String I1I1II11l11l;
   private static final int __avt = __aetherealVaultGate();

   public String l1111IlIlIII1ll1I() {
      return II1Il11l111II11IIl.l1I1IlllIlI().lIIl11l111lIIl1ll().translate(this.l11lII1lI1ll1II1IIl());
   }

   I1Il1lIll(String var3) {
      this.I1I1II11l11l = var3;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public String l11lII1lI1ll1II1IIl() {
      return "module.autoBuy.group." + this.I1I1II11l11l;
   }
}
