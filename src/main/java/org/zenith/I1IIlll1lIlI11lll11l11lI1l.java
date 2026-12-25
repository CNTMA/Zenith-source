package org.zenith;

import lombok.Generated;

public class I1IIlll1lIlI11lll11l11lI1l extends CancellableEvent {
   private boolean l1lII1I1111;
   private float IllIIlllll1;
   private Rotation llll1Il11Il1II11Ill1I1l1II;
   private static final int __avt = 23070;

   private static int __aetherealVaultGate() {
      return 23070;
   }

   @Generated
   public void I1l11IIlIIIll1l1lI1II(boolean var1) {
      this.l1lII1I1111 = var1;
   }

   @Generated
   public I1IIlll1lIlI11lll11l11lI1l(boolean var1, float var2, Rotation var3) {
      this.l1lII1I1111 = var1;
      this.IllIIlllll1 = var2;
      this.llll1Il11Il1II11Ill1I1l1II = var3;
   }

   @Generated
   public Rotation I11l111111() {
      return this.llll1Il11Il1II11Ill1I1l1II;
   }

   @Generated
   public void l1I1IlllIlI(Rotation var1) {
      this.llll1Il11Il1II11Ill1I1l1II = var1;
   }

   @Generated
   public boolean lI1llIl1lI1Il11lll11ll1I11l1() {
      if (__avt == 23070) {
         return this.l1lII1I1111;
      } else {
         throw new IllegalStateException();
      }
   }

   @Generated
   public float II1l11I11I1IIlIlII11l11l() {
      if (__avt == 23070) {
         return this.IllIIlllll1;
      } else {
         throw new IllegalStateException();
      }
   }

   @Generated
   public void l1I1IIl111Il1l1l(float var1) {
      this.IllIIlllll1 = var1;
   }
}
