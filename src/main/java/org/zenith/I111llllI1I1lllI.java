package org.zenith;

import lombok.Generated;

public class I111llllI1I1lllI {
   private long startTime;
   private static final int __avt = 23070;

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public boolean l1lll1lllI1I11(double var1) {
      if (__avt == 23070) {
         return System.currentTimeMillis() - var1 >= this.startTime;
      } else {
         throw new IllegalStateException();
      }
   }

   public boolean I11ll1111lIl11I(double var1) {
      if (__avt == 23070) {
         boolean var3 = this.l1lll1lllI1I11(var1);
         if (var3) {
            this.reset();
         }

         return var3;
      } else {
         throw new IllegalStateException();
      }
   }

   public int lII1l11l1lIl1I() {
      return Math.toIntExact(System.currentTimeMillis() - this.startTime);
   }

   public void reset() {
      this.startTime = System.currentTimeMillis();
   }

   public void CosmeticsCatalog(long var1) {
      this.startTime = System.currentTimeMillis() - var1;
   }

   @Generated
   public long getStartTime() {
      return this.startTime;
   }

   public I111llllI1I1lllI() {
      this.reset();
   }
}
