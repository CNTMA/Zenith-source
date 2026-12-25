package io.github.jaredmdobson.concentus;

class Rate {
   private static final byte[] LOG2_FRAC_TABLE = new byte[]{0, 8, 13, 16, 19, 21, 23, 24, 26, 27, 28, 29, 30, 31, 32, 32, 33, 34, 34, 35, 36, 36, 37, 37};
   private static final int ALLOC_STEPS = 6;

   static int get_pulses(int var0) {
      return var0 < 8 ? var0 : 8 + (var0 & 7) << (var0 >> 3) - 1;
   }

   static int bits2pulses(CeltMode var0, int var1, int var2, int var3) {
      var2++;
      short[] var7 = var0.cache.bits;
      short var8 = var0.cache.index[var2 * var0.nbEBands + var1];
      int var5 = 0;
      int var6 = var7[var8];
      var3--;

      for (int var4 = 0; var4 < 6; var4++) {
         int var9 = var5 + var6 + 1 >> 1;
         if (var7[var8 + var9] >= var3) {
            var6 = var9;
         } else {
            var5 = var9;
         }
      }

      return var3 - (var5 == 0 ? -1 : var7[var8 + var5]) <= var7[var8 + var6] - var3 ? var5 : var6;
   }

   static int pulses2bits(CeltMode var0, int var1, int var2, int var3) {
      var2++;
      return var3 == 0 ? 0 : var0.cache.bits[var0.cache.index[var2 * var0.nbEBands + var1] + var3] + 1;
   }

   static int interp_bits2pulses(
      CeltMode var0,
      int var1,
      int var2,
      int var3,
      int[] var4,
      int[] var5,
      int[] var6,
      int[] var7,
      int var8,
      BoxedValueInt var9,
      int var10,
      BoxedValueInt var11,
      int var12,
      BoxedValueInt var13,
      int var14,
      int[] var15,
      int[] var16,
      int[] var17,
      int var18,
      int var19,
      EntropyCoder var20,
      int var21,
      int var22,
      int var23
   ) {
      int var31 = -1;
      int var32 = var18 << 3;
      int var30 = var18 > 1 ? 1 : 0;
      int var29 = var19 << 3;
      int var25 = 0;
      int var26 = 64;

      for (int var27 = 0; var27 < 6; var27++) {
         int var37 = var25 + var26 >> 1;
         int var24 = 0;
         boolean var35 = false;
         int var28 = var2;

         while (var28-- > var1) {
            int var38 = var4[var28] + (var37 * var5[var28] >> 6);
            if (var38 >= var6[var28] || var35) {
               var35 = true;
               var24 += Inlines.IMIN(var38, var7[var28]);
            } else if (var38 >= var32) {
               var24 += var32;
            }
         }

         if (var24 > var8) {
            var26 = var37;
         } else {
            var25 = var37;
         }
      }

      int var46 = 0;
      boolean var58 = false;
      int var48 = var2;

      while (var48-- > var1) {
         int var59 = var4[var48] + (var25 * var5[var48] >> 6);
         if (var59 >= var6[var48] || var58) {
            var58 = true;
         } else if (var59 >= var32) {
            var59 = var32;
         } else {
            var59 = 0;
         }

         var59 = Inlines.IMIN(var59, var7[var48]);
         var15[var48] = var59;
         var46 += var59;
      }

      var31 = var2;

      while (true) {
         var48 = var31 - 1;
         if (var48 <= var3) {
            var8 += var10;
            break;
         }

         int var33 = var8 - var46;
         int var34 = Inlines.celt_udiv(var33, var0.eBands[var31] - var0.eBands[var1]);
         var33 -= (var0.eBands[var31] - var0.eBands[var1]) * var34;
         int var39 = Inlines.IMAX(var33 - (var0.eBands[var48] - var0.eBands[var1]), 0);
         int var61 = var0.eBands[var31] - var0.eBands[var48];
         int var64 = var15[var48] + var34 * var61 + var39;
         if (var64 >= Inlines.IMAX(var6[var48], var32 + 8)) {
            if (var21 != 0) {
               if (var31 <= var1 + 2 || var64 > (var48 < var22 ? 7 : 9) * var61 << var19 << 3 >> 4 && var48 <= var23) {
                  var20.enc_bit_logp(1, 1);
                  break;
               }

               var20.enc_bit_logp(0, 1);
            } else if (var20.dec_bit_logp(1L) != 0) {
               break;
            }

            var46 += 8;
            var64 -= 8;
         }

         var46 -= var15[var48] + var12;
         if (var12 > 0) {
            var12 = LOG2_FRAC_TABLE[var48 - var1];
         }

         var46 += var12;
         if (var64 >= var32) {
            var46 += var32;
            var15[var48] = var32;
         } else {
            var15[var48] = 0;
         }

         var31--;
      }

      Inlines.OpusAssert(var31 > var1);
      if (var12 > 0) {
         if (var21 != 0) {
            var11.Val = Inlines.IMIN(var11.Val, var31);
            var20.enc_uint(var11.Val - var1, var31 + 1 - var1);
         } else {
            var11.Val = var1 + (int)var20.dec_uint(var31 + 1 - var1);
         }
      } else {
         var11.Val = 0;
      }

      if (var11.Val <= var1) {
         var8 += var14;
         var14 = 0;
      }

      if (var14 > 0) {
         if (var21 != 0) {
            var20.enc_bit_logp(var13.Val, 1);
         } else {
            var13.Val = var20.dec_bit_logp(1L);
         }
      } else {
         var13.Val = 0;
      }

      int var55 = var8 - var46;
      int var57 = Inlines.celt_udiv(var55, var0.eBands[var31] - var0.eBands[var1]);
      var55 -= (var0.eBands[var31] - var0.eBands[var1]) * var57;

      for (int var50 = var1; var50 < var31; var50++) {
         var15[var50] += var57 * (var0.eBands[var50 + 1] - var0.eBands[var50]);
      }

      for (int var51 = var1; var51 < var31; var51++) {
         int var62 = Inlines.IMIN(var55, var0.eBands[var51 + 1] - var0.eBands[var51]);
         var15[var51] += var62;
         var55 -= var62;
      }

      int var36 = 0;

      for (var48 = var1; var48 < var31; var48++) {
         Inlines.OpusAssert(var15[var48] >= 0);
         int var63 = var0.eBands[var48 + 1] - var0.eBands[var48];
         int var65 = var63 << var19;
         int var43 = var15[var48] + var36;
         int var42;
         if (var65 > 1) {
            var42 = Inlines.MAX32(var43 - var7[var48], 0);
            var15[var48] = var43 - var42;
            int var66 = var18 * var65 + (var18 == 2 && var65 > 2 && var13.Val == 0 && var48 < var11.Val ? 1 : 0);
            int var41 = var66 * (var0.logN[var48] + var29);
            int var40 = (var41 >> 1) - var66 * 21;
            if (var65 == 2) {
               var40 += var66 << 3 >> 2;
            }

            if (var15[var48] + var40 < var66 * 2 << 3) {
               var40 += var41 >> 2;
            } else if (var15[var48] + var40 < var66 * 3 << 3) {
               var40 += var41 >> 3;
            }

            var16[var48] = Inlines.IMAX(0, var15[var48] + var40 + (var66 << 2));
            var16[var48] = Inlines.celt_udiv(var16[var48], var66) >> 3;
            if (var18 * var16[var48] > var15[var48] >> 3) {
               var16[var48] = var15[var48] >> var30 >> 3;
            }

            var16[var48] = Inlines.IMIN(var16[var48], 8);
            var17[var48] = var16[var48] * (var66 << 3) >= var15[var48] + var40 ? 1 : 0;
            var15[var48] -= var18 * var16[var48] << 3;
         } else {
            var42 = Inlines.MAX32(0, var43 - (var18 << 3));
            var15[var48] = var43 - var42;
            var16[var48] = 0;
            var17[var48] = 1;
         }

         if (var42 > 0) {
            int var44 = Inlines.IMIN(var42 >> var30 + 3, 8 - var16[var48]);
            var16[var48] += var44;
            int var45 = var44 * var18 << 3;
            var17[var48] = var45 >= var42 - var36 ? 1 : 0;
            var42 -= var45;
         }

         var36 = var42;
         Inlines.OpusAssert(var15[var48] >= 0);
         Inlines.OpusAssert(var16[var48] >= 0);
      }

      for (var9.Val = var36; var48 < var2; var48++) {
         var16[var48] = var15[var48] >> var30 >> 3;
         Inlines.OpusAssert(var18 * var16[var48] << 3 == var15[var48]);
         var15[var48] = 0;
         var17[var48] = var16[var48] < 1 ? 1 : 0;
      }

      return var31;
   }

   static int compute_allocation(
      CeltMode var0,
      int var1,
      int var2,
      int[] var3,
      int[] var4,
      int var5,
      BoxedValueInt var6,
      BoxedValueInt var7,
      int var8,
      BoxedValueInt var9,
      int[] var10,
      int[] var11,
      int[] var12,
      int var13,
      int var14,
      EntropyCoder var15,
      int var16,
      int var17,
      int var18
   ) {
      var8 = Inlines.IMAX(var8, 0);
      int var21 = var0.nbEBands;
      int var24 = var1;
      int var25 = var8 >= 8 ? 8 : 0;
      var8 -= var25;
      byte var27 = 0;
      byte var26 = 0;
      if (var13 == 2) {
         var26 = LOG2_FRAC_TABLE[var2 - var1];
         if (var26 > var8) {
            var26 = 0;
         } else {
            var8 -= var26;
            var27 = (byte)(var8 >= 8 ? 8 : 0);
            var8 -= var27;
         }
      }

      int[] var28 = new int[var21];
      int[] var29 = new int[var21];
      int[] var30 = new int[var21];
      int[] var31 = new int[var21];

      for (int var22 = var1; var22 < var2; var22++) {
         var30[var22] = Inlines.IMAX(var13 << 3, 3 * (var0.eBands[var22 + 1] - var0.eBands[var22]) << var14 << 3 >> 4);
         var31[var22] = var13 * (var0.eBands[var22 + 1] - var0.eBands[var22]) * (var5 - 5 - var14) * (var2 - var22 - 1) * (1 << var14 + 3) >> 6;
         if (var0.eBands[var22 + 1] - var0.eBands[var22] << var14 == 1) {
            var31[var22] -= var13 << 3;
         }
      }

      int var19 = 1;
      int var20 = var0.nbAllocVectors - 1;

      do {
         boolean var32 = false;
         int var33 = 0;
         int var34 = var19 + var20 >> 1;
         int var42 = var2;

         while (var42-- > var1) {
            int var36 = var0.eBands[var42 + 1] - var0.eBands[var42];
            int var35 = var13 * var36 * var0.allocVectors[var34 * var21 + var42] << var14 >> 2;
            if (var35 > 0) {
               var35 = Inlines.IMAX(0, var35 + var31[var42]);
            }

            var35 += var3[var42];
            if (var35 >= var30[var42] || var32) {
               var32 = true;
               var33 += Inlines.IMIN(var35, var4[var42]);
            } else if (var35 >= var13 << 3) {
               var33 += var13 << 3;
            }
         }

         if (var33 > var8) {
            var20 = var34 - 1;
         } else {
            var19 = var34 + 1;
         }
      } while (var19 <= var20);

      var20 = var19--;

      for (int var43 = var1; var43 < var2; var43++) {
         int var48 = var0.eBands[var43 + 1] - var0.eBands[var43];
         int var44 = var13 * var48 * var0.allocVectors[var19 * var21 + var43] << var14 >> 2;
         int var45 = var20 >= var0.nbAllocVectors ? var4[var43] : var13 * var48 * var0.allocVectors[var20 * var21 + var43] << var14 >> 2;
         if (var44 > 0) {
            var44 = Inlines.IMAX(0, var44 + var31[var43]);
         }

         if (var45 > 0) {
            var45 = Inlines.IMAX(0, var45 + var31[var43]);
         }

         if (var19 > 0) {
            var44 += var3[var43];
         }

         var45 += var3[var43];
         if (var3[var43] > 0) {
            var24 = var43;
         }

         var45 = Inlines.IMAX(0, var45 - var44);
         var28[var43] = var44;
         var29[var43] = var45;
      }

      return interp_bits2pulses(
         var0,
         var1,
         var2,
         var24,
         var28,
         var29,
         var30,
         var4,
         var8,
         var9,
         var25,
         var6,
         var26,
         var7,
         var27,
         var10,
         var11,
         var12,
         var13,
         var14,
         var15,
         var16,
         var17,
         var18
      );
   }
}
