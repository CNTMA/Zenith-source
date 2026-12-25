package org.zenith;

public final class lI1I1lIl1llIIIII {
   private float[] IlIlII1ll1II1I1l11lI1l = new float[3072];
   private float[] l11lllIII11l1l1I11II11 = new float[3072];
   private int abu;
   private static final int __avt = 23070;

   public float lI1ll11IlIl1II1lIlll1I(int var1, int var2) {
      return this.IlIlII1ll1II1I1l11lI1l[var1 * 12 + var2 * 3 + 2];
   }

   public float MojangApi(int var1, int var2) {
      return 0.0F;
   }

   public float I1lIl1II11ll111l1lI1Il(int var1, int var2) {
      return this.l11lllIII11l1l1I11II11[var1 * 12 + var2 * 3 + 2];
   }

   public boolean isEmpty() {
      return this.abu == 0;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public void MojangApi(float[] var1, float[] var2) {
      this.ensure(this.abu + 1);
      System.arraycopy(var1, 0, this.IlIlII1ll1II1I1l11lI1l, this.abu * 12, 12);
      System.arraycopy(var2, 0, this.l11lllIII11l1l1I11II11, this.abu * 12, 12);
      this.abu++;
   }

   public float I1I1lI1Illl1I1Il(int var1, int var2) {
      return this.l11lllIII11l1l1I11II11[var1 * 12 + var2 * 3];
   }

   public float lllIlIIIII1l(int var1, int var2) {
      return this.IlIlII1ll1II1I1l11lI1l[var1 * 12 + var2 * 3];
   }

   public long I1IIlI1IIl11lllIllIl1l() {
      return this.IlIlII1ll1II1I1l11lI1l.length * 4L + this.l11lllIII11l1l1I11II11.length * 4L;
   }

   public float I1IIIlll11l1llIl1ll(int var1, int var2) {
      return this.IlIlII1ll1II1I1l11lI1l[var1 * 12 + var2 * 3 + 1];
   }

   public int Il1IIlI11IIIIIlIl1lIIIIlI1Il() {
      if (__avt == 23070) {
         return this.abu;
      } else {
         throw new IllegalStateException();
      }
   }

   public void clear() {
      if (__avt == 23070) {
         this.abu = 0;
      } else {
         throw new IllegalStateException();
      }
   }

   public float EmoteManager(int var1, int var2) {
      return this.l11lllIII11l1l1I11II11[var1 * 12 + var2 * 3 + 1];
   }

   private void ensure(int var1) {
      if (var1 * 12 > this.IlIlII1ll1II1I1l11lI1l.length) {
         int var2 = Math.max(this.IlIlII1ll1II1I1l11lI1l.length * 2, var1 * 12);
         float[] var3 = new float[var2];
         float[] var4 = new float[var2];
         System.arraycopy(this.IlIlII1ll1II1I1l11lI1l, 0, var3, 0, this.abu * 12);
         System.arraycopy(this.l11lllIII11l1l1I11II11, 0, var4, 0, this.abu * 12);
         this.IlIlII1ll1II1I1l11lI1l = var3;
         this.l11lllIII11l1l1I11II11 = var4;
      }
   }
}
