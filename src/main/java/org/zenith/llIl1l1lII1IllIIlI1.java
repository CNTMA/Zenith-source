package org.zenith;

import java.io.ByteArrayOutputStream;

final class llIl1l1lII1IllIIlI1 {
   private static final int[] I1l1l1111lllI1I1l11l1I1I1lI1 = new int[]{0, 26, 44, 70, 100, 134, 172, 196, 242, 292, 346};
   private static final int[] l1llIIIIIllIIl = new int[]{0, 10, 16, 26, 18, 24, 16, 18, 22, 22, 26};
   private static final int[] I1I1I11IlIlllIIl1l1l1lll11IIIl = new int[]{0, 1, 1, 1, 2, 2, 4, 4, 4, 5, 5};
   private static final int[][] l111IIlIIl = new int[][]{
      new int[0], new int[0], {6, 18}, {6, 22}, {6, 26}, {6, 30}, {6, 34}, {6, 22, 38}, {6, 24, 42}, {6, 26, 46}, {6, 28, 50}
   };
   private final int l1l11IlII11I11111II1lIIIlI1;
   private final int lll1IIlI1llll1ll;
   private final boolean[][] l1IlIl1IlIIlIIII11lI;
   private final boolean[][] IlIl1Illl11I1llI;
   private static final int __avt = __aetherealVaultGate();

   private long I1III1lI1l11lllIII11Il1IlIIl1I() {
      long var1 = 0L;

      for (int var3 = 0; var3 < 2; var3++) {
         for (int var4 = 0; var4 < this.lll1IIlI1llll1ll; var4++) {
            int var5 = 1;

            for (int var6 = 1; var6 < this.lll1IIlI1llll1ll; var6++) {
               boolean var7 = var3 == 0 ? this.l1IlIl1IlIIlIIII11lI[var4][var6] : this.l1IlIl1IlIIlIIII11lI[var6][var4];
               boolean var8 = var3 == 0 ? this.l1IlIl1IlIIlIIII11lI[var4][var6 - 1] : this.l1IlIl1IlIIlIIII11lI[var6 - 1][var4];
               if (var7 == var8) {
                  if (++var5 == 5) {
                     var1 += 3L;
                  } else if (var5 > 5) {
                     var1++;
                  }
               } else {
                  var5 = 1;
               }
            }
         }
      }

      int var9 = 0;

      for (int var10 = 0; var10 < this.lll1IIlI1llll1ll; var10++) {
         for (int var12 = 0; var12 < this.lll1IIlI1llll1ll; var12++) {
            if (this.l1IlIl1IlIIlIIII11lI[var10][var12]) {
               var9++;
            }

            if (var12 + 1 < this.lll1IIlI1llll1ll && var10 + 1 < this.lll1IIlI1llll1ll) {
               boolean var14 = this.l1IlIl1IlIIlIIII11lI[var10][var12];
               if (var14 == this.l1IlIl1IlIIlIIII11lI[var10][var12 + 1]
                  && var14 == this.l1IlIl1IlIIlIIII11lI[var10 + 1][var12]
                  && var14 == this.l1IlIl1IlIIlIIII11lI[var10 + 1][var12 + 1]) {
                  var1 += 3L;
               }
            }
         }
      }

      int var11 = this.lll1IIlI1llll1ll * this.lll1IIlI1llll1ll;
      int var13 = (Math.abs(var9 * 20 - var11 * 10) + var11 - 1) / var11 - 1;
      return var1 + Math.max(0, var13) * 10L;
   }

   private byte[] ItemFilter(byte[] var1) {
      int var2 = I1I1I11IlIlllIIl1l1l1lll11IIIl[this.l1l11IlII11I11111II1lIIIlI1];
      int var3 = l1llIIIIIllIIl[this.l1l11IlII11I11111II1lIIIlI1];
      int var4 = I1l1l1111lllI1I1l11l1I1I1lI1[this.l1l11IlII11I11111II1lIIIlI1];
      int var5 = var2 - var4 % var2;
      int var6 = var4 / var2;
      byte[] var7 = CosmeticsConfig(var3);
      byte[][] var8 = new byte[var2][];
      int var9 = 0;
      int var10 = 0;

      while (var9 < var2) {
         int var11 = var6 - var3 + (var9 < var5 ? 0 : 1);
         byte[] var12 = new byte[var11];
         System.arraycopy(var1, var10, var12, 0, var11);
         var10 += var11;
         byte[] var13 = II1Il11l111II11IIl(var12, var7);
         byte[] var14 = new byte[var6 + 1];
         System.arraycopy(var12, 0, var14, 0, var11);
         System.arraycopy(var13, 0, var14, var14.length - var3, var3);
         var8[var9] = var14;
         var9++;
      }

      byte[] var15 = new byte[var4];
      var10 = 0;

      for (int var17 = 0; var17 < var8[0].length; var17++) {
         for (int var18 = 0; var18 < var8.length; var18++) {
            if (var17 != var6 - var3 || var18 >= var5) {
               var15[var10++] = var8[var18][var17];
            }
         }
      }

      return var15;
   }

   private llIl1l1lII1IllIIlI1(int var1) {
      this.l1l11IlII11I11111II1lIIIlI1 = var1;
      this.lll1IIlI1llll1ll = var1 * 4 + 17;
      this.l1IlIl1IlIIlIIII11lI = new boolean[this.lll1IIlI1llll1ll][this.lll1IIlI1llll1ll];
      this.IlIl1Illl11I1llI = new boolean[this.lll1IIlI1llll1ll][this.lll1IIlI1llll1ll];
   }

   static boolean[][] l11IllI1I11(byte[] var0) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      int var1;
      for (var1 = 1; var1 <= 10; var1++) {
         int var2 = (I1l1l1111lllI1I1l11l1I1I1lI1[var1] - l1llIIIIIllIIl[var1] * I1I1I11IlIlllIIl1l1l1lll11IIIl[var1]) * 8;
         int var3 = 4 + (var1 < 10 ? 8 : 16) + var0.length * 8;
         if (var3 <= var2) {
            break;
         }
      }

      if (var1 > 10) {
         throw new IllegalArgumentException("текст слишком длинный для QR (до 213 байт)");
      }

      int var13 = I1l1l1111lllI1I1l11l1I1I1lI1[var1] - l1llIIIIIllIIl[var1] * I1I1I11IlIlllIIl1l1l1lll11IIIl[var1];
      llIl1l1lII1IllIIlI1.II1Il11l111II11IIl var14 = new llIl1l1lII1IllIIlI1.II1Il11l111II11IIl();
      var14.IIIlll111l111(4, 4);
      var14.IIIlll111l111(var0.length, var1 < 10 ? 8 : 16);

      for (byte var7 : var0) {
         var14.IIIlll111l111(var7 & 255, 8);
      }

      int var15 = var13 * 8;
      var14.IIIlll111l111(0, Math.min(4, var15 - var14.length));
      var14.IIIlll111l111(0, (8 - var14.length % 8) % 8);

      for (short var16 = 236; var14.length < var15; var16 ^= 253) {
         var14.IIIlll111l111(var16, 8);
      }

      byte[] var17 = var14.l1l11IlII();
      llIl1l1lII1IllIIlI1 var18 = new llIl1l1lII1IllIIlI1(var1);
      var18.I1l1IIlll11l1llIlI();
      var18.Illll1l1l1Il(var18.ItemFilter(var17));
      int var19 = 0;
      long var8 = Long.MAX_VALUE;

      for (int var10 = 0; var10 < 8; var10++) {
         var18.CosmeticsAssets(var10);
         var18.IIIl1lIl1I1111llIlI1IIlIlI(var10);
         long var11 = var18.I1III1lI1l11lllIII11Il1IlIIl1I();
         if (var11 < var8) {
            var8 = var11;
            var19 = var10;
         }

         var18.CosmeticsAssets(var10);
      }

      var18.CosmeticsAssets(var19);
      var18.IIIl1lIl1I1111llIlI1IIlIlI(var19);
      return var18.l1IlIl1IlIIlIIII11lI;
   }

   private void IIl1IlII1III1IIl1IIl(int var1, int var2) {
      for (int var3 = -4; var3 <= 4; var3++) {
         for (int var4 = -4; var4 <= 4; var4++) {
            int var5 = Math.max(Math.abs(var4), Math.abs(var3));
            int var6 = var1 + var4;
            int var7 = var2 + var3;
            if (var6 >= 0 && var6 < this.lll1IIlI1llll1ll && var7 >= 0 && var7 < this.lll1IIlI1llll1ll) {
               this.l1I1IlllIlI(var6, var7, var5 != 2 && var5 != 4);
            }
         }
      }
   }

   private void l11II1IIl1IIlIll1IIl(int var1, int var2) {
      for (int var3 = -2; var3 <= 2; var3++) {
         for (int var4 = -2; var4 <= 2; var4++) {
            this.l1I1IlllIlI(var1 + var4, var2 + var3, Math.max(Math.abs(var4), Math.abs(var3)) != 1);
         }
      }
   }

   private static byte[] II1Il11l111II11IIl(byte[] var0, byte[] var1) {
      byte[] var2 = new byte[var1.length];

      for (byte var6 : var0) {
         int var7 = (var6 ^ var2[0]) & 0xFF;
         System.arraycopy(var2, 1, var2, 0, var2.length - 1);
         var2[var2.length - 1] = 0;

         for (int var8 = 0; var8 < var2.length; var8++) {
            var2[var8] ^= (byte)l1I1IIl111Il1l1l(var1[var8] & 255, var7);
         }
      }

      return var2;
   }

   private void Illll1l1l1Il(byte[] var1) {
      int var2 = 0;

      for (int var3 = this.lll1IIlI1llll1ll - 1; var3 >= 1; var3 -= 2) {
         if (var3 == 6) {
            var3 = 5;
         }

         for (int var4 = 0; var4 < this.lll1IIlI1llll1ll; var4++) {
            for (int var5 = 0; var5 < 2; var5++) {
               int var6 = var3 - var5;
               boolean var7 = (var3 + 1 & 2) == 0;
               int var8 = var7 ? this.lll1IIlI1llll1ll - 1 - var4 : var4;
               if (!this.IlIl1Illl11I1llI[var8][var6] && var2 < var1.length * 8) {
                  this.l1IlIl1IlIIlIIII11lI[var8][var6] = (var1[var2 >>> 3] >>> 7 - (var2 & 7) & 1) != 0;
                  var2++;
               }
            }
         }
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private void IIIl1lIl1I1111llIlI1IIlIlI(int var1) {
      int var2 = var1;
      int var3 = var2;

      for (int var4 = 0; var4 < 10; var4++) {
         var3 = var3 << 1 ^ (var3 >>> 9) * 1335;
      }

      int var6 = (var2 << 10 | var3) ^ 21522;

      for (int var5 = 0; var5 <= 5; var5++) {
         this.l1I1IlllIlI(8, var5, (var6 >>> var5 & 1) != 0);
      }

      this.l1I1IlllIlI(8, 7, (var6 >>> 6 & 1) != 0);
      this.l1I1IlllIlI(8, 8, (var6 >>> 7 & 1) != 0);
      this.l1I1IlllIlI(7, 8, (var6 >>> 8 & 1) != 0);

      for (int var7 = 9; var7 < 15; var7++) {
         this.l1I1IlllIlI(14 - var7, 8, (var6 >>> var7 & 1) != 0);
      }

      for (int var8 = 0; var8 < 8; var8++) {
         this.l1I1IlllIlI(this.lll1IIlI1llll1ll - 1 - var8, 8, (var6 >>> var8 & 1) != 0);
      }

      for (int var9 = 8; var9 < 15; var9++) {
         this.l1I1IlllIlI(8, this.lll1IIlI1llll1ll - 15 + var9, (var6 >>> var9 & 1) != 0);
      }

      this.l1I1IlllIlI(8, this.lll1IIlI1llll1ll - 8, true);
   }

   private void I1l1IIlll11l1llIlI() {
      for (int var1 = 0; var1 < this.lll1IIlI1llll1ll; var1++) {
         this.l1I1IlllIlI(6, var1, var1 % 2 == 0);
         this.l1I1IlllIlI(var1, 6, var1 % 2 == 0);
      }

      this.IIl1IlII1III1IIl1IIl(3, 3);
      this.IIl1IlII1III1IIl1IIl(this.lll1IIlI1llll1ll - 4, 3);
      this.IIl1IlII1III1IIl1IIl(3, this.lll1IIlI1llll1ll - 4);
      int[] var8 = l111IIlIIl[this.l1l11IlII11I11111II1lIIIlI1];

      for (int var2 = 0; var2 < var8.length; var2++) {
         for (int var3 = 0; var3 < var8.length; var3++) {
            boolean var4 = var2 == 0 && var3 == 0 || var2 == 0 && var3 == var8.length - 1 || var2 == var8.length - 1 && var3 == 0;
            if (!var4) {
               this.l11II1IIl1IIlIll1IIl(var8[var2], var8[var3]);
            }
         }
      }

      this.IIIl1lIl1I1111llIlI1IIlIlI(0);
      if (this.l1l11IlII11I11111II1lIIIlI1 >= 7) {
         int var9 = this.l1l11IlII11I11111II1lIIIlI1;

         for (int var10 = 0; var10 < 12; var10++) {
            var9 = var9 << 1 ^ (var9 >>> 11) * 7973;
         }

         int var11 = this.l1l11IlII11I11111II1lIIIlI1 << 12 | var9;

         for (int var12 = 0; var12 < 18; var12++) {
            boolean var5 = (var11 >>> var12 & 1) != 0;
            int var6 = this.lll1IIlI1llll1ll - 11 + var12 % 3;
            int var7 = var12 / 3;
            this.l1I1IlllIlI(var6, var7, var5);
            this.l1I1IlllIlI(var7, var6, var5);
         }
      }
   }

   private void l1I1IlllIlI(int var1, int var2, boolean var3) {
      if (__avt == 23070) {
         this.l1IlIl1IlIIlIIII11lI[var2][var1] = var3;
         this.IlIl1Illl11I1llI[var2][var1] = true;
      } else {
         throw new IllegalStateException();
      }
   }

   private static byte[] CosmeticsConfig(int var0) {
      byte[] var1 = new byte[var0];
      var1[var0 - 1] = 1;
      int var2 = 1;

      for (int var3 = 0; var3 < var0; var3++) {
         for (int var4 = 0; var4 < var1.length; var4++) {
            var1[var4] = (byte)l1I1IIl111Il1l1l(var1[var4] & 255, var2);
            if (var4 + 1 < var1.length) {
               var1[var4] ^= var1[var4 + 1];
            }
         }

         var2 = l1I1IIl111Il1l1l(var2, 2);
      }

      return var1;
   }

   private static int l1I1IIl111Il1l1l(int var0, int var1) {
      int var2 = 0;

      for (int var3 = 7; var3 >= 0; var3--) {
         var2 = var2 << 1 ^ (var2 >>> 7) * 285;
         var2 ^= (var1 >>> var3 & 1) * var0;
      }

      return var2 & 0xFF;
   }

   private void CosmeticsAssets(int var1) {
      for (int var2 = 0; var2 < this.lll1IIlI1llll1ll; var2++) {
         for (int var3 = 0; var3 < this.lll1IIlI1llll1ll; var3++) {
            if (!this.IlIl1Illl11I1llI[var2][var3]) {
               boolean var4 = switch (var1) {
                  case 0 -> (var3 + var2) % 2 == 0;
                  case 1 -> var2 % 2 == 0;
                  case 2 -> var3 % 3 == 0;
                  case 3 -> (var3 + var2) % 3 == 0;
                  case 4 -> (var3 / 3 + var2 / 2) % 2 == 0;
                  case 5 -> var3 * var2 % 2 + var3 * var2 % 3 == 0;
                  case 6 -> (var3 * var2 % 2 + var3 * var2 % 3) % 2 == 0;
                  default -> ((var3 + var2) % 2 + var3 * var2 % 3) % 2 == 0;
               };
               this.l1IlIl1IlIIlIIII11lI[var2][var3] = this.l1IlIl1IlIIlIIII11lI[var2][var3] ^ var4;
            }
         }
      }
   }

   public static final class II1Il11l111II11IIl {
      final ByteArrayOutputStream l1lI11l1IIl1l1II11IIl11l11 = new ByteArrayOutputStream();
      int current;
      int length;
      private static final int __avt = 23070;

      private static int __aetherealVaultGate() {
         return 23070;
      }

      void IIIlll111l111(int var1, int var2) {
         if (__avt == 23070) {
            for (int var3 = var2 - 1; var3 >= 0; var3--) {
               this.current = this.current << 1 | var1 >>> var3 & 1;
               this.length++;
               if (this.length % 8 == 0) {
                  this.l1lI11l1IIl1l1II11IIl11l11.write(this.current);
                  this.current = 0;
               }
            }
         } else {
            throw new IllegalStateException();
         }
      }

      byte[] l1l11IlII() {
         if (__avt == 23070) {
            return this.l1lI11l1IIl1l1II11IIl11l11.toByteArray();
         } else {
            throw new IllegalStateException();
         }
      }
   }
}
