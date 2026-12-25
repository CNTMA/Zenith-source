package org.zenith;

public final class IlI1Il1I11 {
   private final IllIIlIlIl1I1I111111IIlI11 ZT;
   private final String ZU;
   private float[] ZV;
   private static final int __avt = 23070;

   IlI1Il1I11(IllIIlIlIl1I1I111111IIlI11 var1, String var2) {
      this.ZT = var1;
      this.ZU = var2;
   }

   public void llI1lIII(int var1, int var2) {
      this.l1I1IlllIlI(var1, var2);
   }

   public String name() {
      if (__avt == 23070) {
         return this.ZU;
      } else {
         throw new IllegalStateException();
      }
   }

   public void l1I1IlllIlI(float var1, float var2) {
      float[] var3 = this.IllIllIlIIIIl1(2);
      var3[0] = var1;
      var3[1] = var2;
   }

   private float[] IllIllIlIIIIl1(int var1) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      float[] var2 = this.ZV;
      if (var2 == null || var2.length != var1) {
         var2 = new float[var1];
         this.ZV = var2;
         this.ZT.II1Il11l111II11IIl(this.ZU, var2);
      }

      return var2;
   }

   public void Illll1l1l1Il(float var1) {
      this.IllIllIlIIIIl1(1)[0] = var1;
   }

   public void I111IIll11l(float var1, float var2, float var3, float var4) {
      float[] var5 = this.IllIllIlIIIIl1(4);
      var5[0] = var1;
      var5[1] = var2;
      var5[2] = var3;
      var5[3] = var4;
   }

   public void l1I1lI1I11(float var1, float var2, float var3) {
      float[] var4 = this.IllIllIlIIIIl1(3);
      var4[0] = var1;
      var4[1] = var2;
      var4[2] = var3;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public void UserSearchApi(float[] var1) {
      System.arraycopy(var1, 0, this.IllIllIlIIIIl1(var1.length), 0, var1.length);
   }

   public void set(int var1) {
      this.Illll1l1l1Il(var1);
   }
}
