package org.zenith;

import dev.redstones.mediaplayerinfo.IMediaSession;

public final class Il1ll1Il1I1IlII1 {
   private static final Il1ll1Il1I1IlII1 II11I1111lI1lIIIlI1 = new Il1ll1Il1I1IlII1();
   private static final long l1lIIl11ll1II111Ill1Il11 = 650L;
   private String owner = "";
   private float IlllI111lllIII1Il1IllIll1Ill = -1.0F;
   private float IllIl1111llII1IIII1ll1l1lI = -1.0F;
   private long changedAt;
   private boolean lIlII1Il11;
   private float Il11lllIl1I111I = 1.0F;
   private float I1IllI111l1l1I = -1.0F;
   private long llI1lIl1l1Il1l1lll1;
   private volatile float lI1II1I1l1llll11111I1I1I;
   private volatile long IIll1llIlIlI11;
   private static final int __avt = __aetherealVaultGate();

   public float III11I1lI1I() {
      return this.lIlII1Il11 && this.I1IllI111l1l1I >= 0.0F ? this.I1IllI111l1l1I : this.IlllI111lllIII1Il1IllIll1Ill;
   }

   public void Illll1l1l1Il(float var1) {
      IMediaSession var2 = ll1I1I1Il1l111l1I11Ill11I11l1.I1II1III1lII11lII().Ill11I1l1II11ll1l1();
      if (var2 != null) {
         float var3 = Math.max(0.0F, Math.min(1.0F, var1));
         this.changedAt = System.currentTimeMillis();
         if (this.lIlII1Il11) {
            this.I1IllI111l1l1I = var3;
         } else {
            this.IlllI111lllIII1Il1IllIll1Ill = var3;
            ll1II11l1lI1llI.IlIIIII1lI1ll().II1Il11l111II11IIl(var2.getOwner(), var3);
         }
      }
   }

   void ItemFilter(float var1) {
      if (var1 >= 0.0F) {
         this.lI1II1I1l1llll11111I1I1I = var1;
         this.IIll1llIlIlI11 = System.currentTimeMillis();
      }
   }

   void I1I1lll1lIII1Il1llll1(String var1) {
      if (__avt == 23070) {
         String var2 = var1 == null ? "" : var1;
         if (!var2.equals(this.owner)) {
            this.owner = var2;
            this.IlllI111lllIII1Il1IllIll1Ill = -1.0F;
            this.lIlII1Il11 = false;
            this.I1IllI111l1l1I = -1.0F;
            ll1II11l1lI1llI.IlIIIII1lI1ll().lIllIIIll11llIlll1ll1l(this.owner);
            ll1II11l1lI1llI.IlIIIII1lI1ll().llI1I11I1I1l11Il1I111I1lllIII1(this.owner);
            ll1II11l1lI1llI.IlIIIII1lI1ll().I1lll11l(this.owner);
         }
      } else {
         throw new IllegalStateException();
      }
   }

   public static Il1ll1Il1I1IlII1 l1Il1lIl1Il1IlI1l1IIIIl1l1() {
      if (__avt == 23070) {
         return II11I1111lI1lIIIlI1;
      } else {
         throw new IllegalStateException();
      }
   }

   public long IIll1I111() {
      return this.changedAt;
   }

   private void II1Il11l111II11IIl(IMediaSession var1) {
      this.lIlII1Il11 = false;
      if (this.I1IllI111l1l1I >= 0.0F) {
         this.IlllI111lllIII1Il1IllIll1Ill = this.I1IllI111l1l1I;
         if (var1 != null) {
            ll1II11l1lI1llI.IlIIIII1lI1ll().II1Il11l111II11IIl(var1.getOwner(), this.I1IllI111l1l1I, 900);
         }
      }

      this.I1IllI111l1l1I = -1.0F;
   }

   public float l111l1lI1ll() {
      if (System.currentTimeMillis() - this.IIll1llIlIlI11 > 600L) {
         return -1.0F;
      }

      float var1 = this.lIlII1Il11 && this.I1IllI111l1l1I > 0.01F
         ? this.lI1II1I1l1llll11111I1I1I / Math.max(0.05F, this.Il11lllIl1I111I)
         : this.lI1II1I1l1llll11111I1I1I;
      return Math.min(1.0F, var1);
   }

   public boolean lI11IIIl111lI1IIII1lIIII() {
      return this.IlllI111lllIII1Il1IllIll1Ill >= 0.0F;
   }

   public float ll1lIIIIIl1() {
      float var1 = this.III11I1lI1I();
      if (this.IllIl1111llII1IIII1ll1l1lI < 0.0F) {
         this.IllIl1111llII1IIII1ll1l1lI = var1;
      }

      this.IllIl1111llII1IIII1ll1l1lI = this.IllIl1111llII1IIII1ll1l1lI + (var1 - this.IllIl1111llII1IIII1ll1l1lI) * 0.25F;
      return this.IllIl1111llII1IIII1ll1l1lI;
   }

   void l11IllI1I11(float var1) {
      if (!(var1 < 0.0F)) {
         if (!this.lIlII1Il11) {
            this.IlllI111lllIII1Il1IllIll1Ill = var1;
         }
      }
   }

   private Il1ll1Il1I1IlII1() {
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public void IlIlII1l1lI1I1l1III1llllI1111(float var1) {
      if (!this.lI11IIIl111lI1IIII1lIIII()) {
         IMediaSession var2 = ll1I1I1Il1l111l1I11Ill11I11l1.I1II1III1lII11lII().Ill11I1l1II11ll1l1();
         if (var2 != null) {
            ll1II11l1lI1llI.IlIIIII1lI1ll().lIllIIIll11llIlll1ll1l(var2.getOwner());
         }

         this.IlllI111lllIII1Il1IllIll1Ill = 0.5F;
      }

      this.Illll1l1l1Il(this.III11I1lI1I() + var1);
   }

   public boolean llI11I1IlIl1I1l1l1ll1lIlI() {
      return this.lIlII1Il11;
   }

   public void II1Il11l111II11IIl(boolean var1, float var2, boolean var3) {
      IMediaSession var4 = ll1I1I1Il1l111l1I11Ill11I11l1.I1II1III1lII11lII().Ill11I1l1II11ll1l1();
      long var5 = System.currentTimeMillis();
      if (var3 && var4 != null) {
         if (var1) {
            this.llI1lIl1l1Il1l1lll1 = var5;
            if (!this.lIlII1Il11 && this.lI11IIIl111lI1IIII1lIIII()) {
               this.I1IllI111l1l1I = this.IlllI111lllIII1Il1IllIll1Ill;
               this.Il11lllIl1I111I = var2;
               this.lIlII1Il11 = true;
               ll1II11l1lI1llI.IlIIIII1lI1ll().II1Il11l111II11IIl(var4.getOwner(), Math.max(0.0F, this.I1IllI111l1l1I * var2), 260);
            }
         } else {
            if (this.lIlII1Il11 && var5 - this.llI1lIl1l1Il1l1lll1 > 650L) {
               this.II1Il11l111II11IIl(var4);
            }
         }
      } else {
         if (this.lIlII1Il11) {
            this.II1Il11l111II11IIl(var4);
         }
      }
   }
}
