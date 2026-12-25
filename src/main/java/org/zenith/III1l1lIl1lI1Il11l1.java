package org.zenith;

public enum III1l1lIl1lI1Il11l1 {
   aad("winter", 8.0F, 14.0F),
   aae("spring", 13.0F, 40.0F),
   aaf("summer", 17.0F, 58.0F),
   aag("autumn", 10.5F, 28.0F);

   public final String aah;
   public final float aai;
   public final float aaj;
   private static final int __avt = __aetherealVaultGate();

   III1l1lIl1lI1Il11l1(String var3, float var4, float var5) {
      this.aah = var3;
      this.aai = var4;
      this.aaj = var5;
   }

   public III1l1lIl1lI1Il11l1 IIIlll11lIlllllIll() {
      return values()[(this.ordinal() + 1) % values().length];
   }

   public float IIl1111llIIIl1lII1lIlI(float var1) {
      float var2 = (var1 % 24.0F + 24.0F) % 24.0F;
      float var3 = 12.0F - this.aai * 0.5F;
      if (var2 >= 6.0F && var2 <= 18.0F) {
         return var3 + (var2 - 6.0F) / 12.0F * this.aai;
      }

      float var4 = 24.0F - this.aai;
      float var5 = var2 >= 18.0F ? var2 - 18.0F : var2 + 6.0F;
      return (12.0F + this.aai * 0.5F + var5 / 12.0F * var4) % 24.0F;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public boolean l1111l1I1I11II1lI1ll11I() {
      return this == aad;
   }

   public float HookManager(float var1) {
      float var2 = (var1 % 24.0F + 24.0F) % 24.0F;
      float var3 = 12.0F - this.aai * 0.5F;
      float var4 = 12.0F + this.aai * 0.5F;
      if (var2 >= var3 && var2 <= var4) {
         return 6.0F + (var2 - var3) / this.aai * 12.0F;
      }

      float var5 = 24.0F - this.aai;
      float var6 = var2 > var4 ? var2 - var4 : var2 + 24.0F - var4;
      return (18.0F + var6 / var5 * 12.0F) % 24.0F;
   }

   public static III1l1lIl1lI1Il11l1 II1lIIllI1l1IIlIIII(int var0) {
      return switch (var0) {
         case 1, 2, 12 -> aad;
         case 3, 4, 5 -> aae;
         case 6, 7, 8 -> aaf;
         default -> aag;
      };
   }
}
