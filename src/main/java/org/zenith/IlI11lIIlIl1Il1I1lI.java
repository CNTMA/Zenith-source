package org.zenith;

import lombok.Generated;

public class IlI11lIIlIl1Il1I1lI {
   private long FT;
   private static final int __avt = 23070;

   public void reset() {
      this.FT = System.currentTimeMillis();
   }

   public boolean IllIlll1II11l1I1l(float var1) {
      if (__avt == 23070) {
         return System.currentTimeMillis() - (long)var1 >= this.FT;
      } else {
         throw new IllegalStateException();
      }
   }

   public boolean IIIIlIllI1111I1lIl(long var1) {
      return System.currentTimeMillis() - var1 >= this.FT;
   }

   public boolean I1lllIIlIlll(long var1) {
      if (__avt == 23070) {
         boolean var3 = this.IIIIlIllI1111I1lIl(var1);
         if (var3) {
            this.reset();
         }

         return var3;
      } else {
         throw new IllegalStateException();
      }
   }

   @Generated
   public long Illl1l1III11l1lI1Il11() {
      return this.FT;
   }

   public IlI11lIIlIl1Il1I1lI() {
      this.reset();
   }

   @Generated
   public void III1lII1lI1llIlllIl11lI1I1I1l1(long var1) {
      this.FT = var1;
   }

   public long llI11lllI1llI1l111Il1lIIl1I11l() {
      return System.currentTimeMillis() - this.FT;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }
}
