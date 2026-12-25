package org.zenith;

import java.util.Random;
import lombok.Generated;

public class l11I11IIIlIlIlIlll1I1II1I11 {
   private final int start;
   private final int GG;
   private final Random GH = new Random();
   private static final int __avt = 23070;

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public int l1IIIlII11l1ll() {
      if (__avt == 23070) {
         return this.start + this.GH.nextInt(this.GG - this.start + 1);
      } else {
         throw new IllegalStateException();
      }
   }

   @Generated
   public int getStart() {
      return this.start;
   }

   @Generated
   public int llIIllllIlIII1III11IlII1lIl() {
      return this.GG;
   }

   @Override
   public String toString() {
      if (__avt == 23070) {
         return this.start + ".." + this.GG;
      } else {
         throw new IllegalStateException();
      }
   }

   public l11I11IIIlIlIlIlll1I1II1I11(int var1, int var2) {
      if (var1 > var2) {
         throw new IllegalArgumentException("Start must be less than or equal to endInclusive");
      }

      this.start = var1;
      this.GG = var2;
   }
}
