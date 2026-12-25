package org.zenith;

public final class I1lll11l implements llI1I11I1I1l11Il1I111I1lllIII1 {
   private final l1lI1l1 lI1ll1lll11ll11I1IlI1I1Il111l;
   private final int[][] lllIlI1I11lI1II1111III1l;
   private int IlIll11lI1I;
   private int cursor;
   private static final int __avt = 23070;

   public I1lll11l(IlI1111II1l1lI var1) {
      this.lI1ll1lll11ll11I1IlI1I1Il111l = new l1lI1l1(var1);
      this.lllIlI1I11lI1II1111III1l = new int[var1.Il11lll1l1lIII1I1l111llIlI][2];
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   @Override
   public void reset() {
      if (__avt == 23070) {
         this.lI1ll1lll11ll11I1IlI1I1Il111l.reset();
         this.IlIll11lI1I = 0;
         this.cursor = 0;
      } else {
         throw new IllegalStateException();
      }
   }

   @Override
   public int[] IllI1l1l1(float[] var1) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      if (this.cursor >= this.IlIll11lI1I) {
         int[][] var2 = this.lI1ll1lll11ll11I1IlI1I1Il111l.l1IIl11lI(var1);

         for (int var3 = 0; var3 < this.lllIlI1I11lI1II1111III1l.length; var3++) {
            this.lllIlI1I11lI1II1111III1l[var3][0] = var2[var3][0];
            this.lllIlI1I11lI1II1111III1l[var3][1] = var2[var3][1];
         }

         this.IlIll11lI1I = this.lllIlI1I11lI1II1111III1l.length;
         this.cursor = 0;
      }

      int[] var4 = this.lllIlI1I11lI1II1111III1l[this.cursor++];
      return new int[]{var4[0], var4[1]};
   }

   public void IllI1l1l1(IlI1111II1l1lI var1) {
   }

   @Override
   public String lIl1I11IlI1I() {
      return "policy";
   }
}
