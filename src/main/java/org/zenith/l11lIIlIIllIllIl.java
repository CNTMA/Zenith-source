package org.zenith;

import java.util.Arrays;

final class l11lIIlIIllIllIl {
   private final int abk;
   private byte abl;
   private byte[] IIlIl1llll11IIll;
   private static final int __avt = 23070;

   l11lIIlIIllIllIl(int var1, byte var2) {
      this.abk = var1;
      this.abl = var2;
   }

   private int index(int var1, int var2, int var3) {
      return (var2 * this.abk + var3) * this.abk + var1;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   int II1Il11l111II11IIl(byte var1) {
      if (this.IIlIl1llll11IIll == null) {
         return this.abl > var1 ? this.abk * this.abk * this.abk : 0;
      }

      int var2 = 0;

      for (byte var6 : this.IIlIl1llll11IIll) {
         if (var6 > var1) {
            var2++;
         }
      }

      return var2;
   }

   void set(int var1, int var2, int var3, byte var4) {
      if (__avt == 23070) {
         if (this.IIlIl1llll11IIll == null) {
            if (var4 == this.abl) {
               return;
            }

            this.IIlIl1llll11IIll = new byte[this.abk * this.abk * this.abk];
            Arrays.fill(this.IIlIl1llll11IIll, this.abl);
         }

         this.IIlIl1llll11IIll[this.index(var1, var2, var3)] = var4;
      } else {
         throw new IllegalStateException();
      }
   }

   long I1IIlI1IIl11lllIllIl1l() {
      return this.IIlIl1llll11IIll == null ? 16L : 16L + this.IIlIl1llll11IIll.length;
   }

   byte l11IllI1I11(int var1, int var2, int var3) {
      if (__avt == 23070) {
         return this.IIlIl1llll11IIll == null ? this.abl : this.IIlIl1llll11IIll[this.index(var1, var2, var3)];
      } else {
         throw new IllegalStateException();
      }
   }

   boolean lI1lI1l1lIIl() {
      return this.IIlIl1llll11IIll == null;
   }

   byte I1IIlllI1l1l11IIIl1l() {
      return this.abl;
   }

   boolean l111l11II11() {
      if (this.IIlIl1llll11IIll == null) {
         return true;
      }

      byte var1 = this.IIlIl1llll11IIll[0];

      for (byte var5 : this.IIlIl1llll11IIll) {
         if (var5 != var1) {
            return false;
         }
      }

      this.abl = var1;
      this.IIlIl1llll11IIll = null;
      return true;
   }
}
