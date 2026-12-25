package io.github.jaredmdobson.concentus;

class BurgModified {
   private static final int MAX_FRAME_SIZE = 384;
   private static final int QA = 25;
   private static final int N_BITS_HEAD_ROOM = 2;
   private static final int MIN_RSHIFTS = -16;
   private static final int MAX_RSHIFTS = 7;

   static void silk_burg_modified(BoxedValueInt var0, BoxedValueInt var1, int[] var2, short[] var3, int var4, int var5, int var6, int var7, int var8) {
      int[] var27 = new int[16];
      int[] var28 = new int[16];
      int[] var29 = new int[16];
      int[] var30 = new int[17];
      int[] var31 = new int[17];
      int[] var32 = new int[16];
      Inlines.OpusAssert(var6 * var7 <= 384);
      long var33 = Inlines.silk_inner_prod16_aligned_64(var3, var4, var3, var4, var6 * var7);
      int var12 = Inlines.silk_CLZ64(var33);
      int var13 = 35 - var12;
      if (var13 > 7) {
         var13 = 7;
      }

      if (var13 < -16) {
         var13 = -16;
      }

      int var15;
      if (var13 > 0) {
         var15 = (int)Inlines.silk_RSHIFT64(var33, var13);
      } else {
         var15 = Inlines.silk_LSHIFT32((int)var33, -var13);
      }

      var31[0] = var30[0] = var15 + Inlines.silk_SMMUL(42950, var15) + 1;
      Arrays.MemSet(var27, 0, 16);
      if (var13 > 0) {
         for (int var11 = 0; var11 < var7; var11++) {
            int var26 = var4 + var11 * var6;

            for (int var10 = 1; var10 < var8 + 1; var10++) {
               var27[var10 - 1] = var27[var10 - 1]
                  + (int)Inlines.silk_RSHIFT64(Inlines.silk_inner_prod16_aligned_64(var3, var26, var3, var26 + var10, var6 - var10), var13);
            }
         }
      } else {
         for (int var49 = 0; var49 < var7; var49++) {
            int var82 = var4 + var49 * var6;
            CeltPitchXCorr.pitch_xcorr(var3, var82, var3, var82 + 1, var32, var6 - var8, var8);

            for (int var46 = 1; var46 < var8 + 1; var46++) {
               int var35 = var46 + var6 - var8;
               int var36 = 0;

               while (var35 < var6) {
                  var36 = Inlines.MAC16_16(var36, var3[var82 + var35], var3[var82 + var35 - var46]);
                  var35++;
               }

               var32[var46 - 1] = var32[var46 - 1] + var36;
            }

            for (int var47 = 1; var47 < var8 + 1; var47++) {
               var27[var47 - 1] = var27[var47 - 1] + Inlines.silk_LSHIFT32(var32[var47 - 1], -var13);
            }
         }
      }

      System.arraycopy(var27, 0, var28, 0, 16);
      var31[0] = var30[0] = var15 + Inlines.silk_SMMUL(42950, var15) + 1;
      int var19 = 1073741824;
      boolean var14 = false;

      for (int var48 = 0; var48 < var8; var48++) {
         if (var13 > -2) {
            for (int var50 = 0; var50 < var7; var50++) {
               int var83 = var4 + var50 * var6;
               int var24 = -Inlines.silk_LSHIFT32(var3[var83 + var48], 16 - var13);
               int var25 = -Inlines.silk_LSHIFT32(var3[var83 + var6 - var48 - 1], 16 - var13);
               int var22 = Inlines.silk_LSHIFT32(var3[var83 + var48], 9);
               int var23 = Inlines.silk_LSHIFT32(var3[var83 + var6 - var48 - 1], 9);

               for (int var9 = 0; var9 < var48; var9++) {
                  var27[var9] = Inlines.silk_SMLAWB(var27[var9], var24, var3[var83 + var48 - var9 - 1]);
                  var28[var9] = Inlines.silk_SMLAWB(var28[var9], var25, var3[var83 + var6 - var48 + var9]);
                  int var20 = var29[var9];
                  var22 = Inlines.silk_SMLAWB(var22, var20, var3[var83 + var48 - var9 - 1]);
                  var23 = Inlines.silk_SMLAWB(var23, var20, var3[var83 + var6 - var48 + var9]);
               }

               var22 = Inlines.silk_LSHIFT32(-var22, 7 - var13);
               var23 = Inlines.silk_LSHIFT32(-var23, 7 - var13);

               for (int var37 = 0; var37 <= var48; var37++) {
                  var30[var37] = Inlines.silk_SMLAWB(var30[var37], var22, var3[var83 + var48 - var37]);
                  var31[var37] = Inlines.silk_SMLAWB(var31[var37], var23, var3[var83 + var6 - var48 + var37 - 1]);
               }
            }
         } else {
            for (int var51 = 0; var51 < var7; var51++) {
               int var84 = var4 + var51 * var6;
               int var80 = -Inlines.silk_LSHIFT32(var3[var84 + var48], -var13);
               int var81 = -Inlines.silk_LSHIFT32(var3[var84 + var6 - var48 - 1], -var13);
               int var65 = Inlines.silk_LSHIFT32(var3[var84 + var48], 17);
               int var74 = Inlines.silk_LSHIFT32(var3[var84 + var6 - var48 - 1], 17);

               for (int var38 = 0; var38 < var48; var38++) {
                  var27[var38] = Inlines.silk_MLA(var27[var38], var80, var3[var84 + var48 - var38 - 1]);
                  var28[var38] = Inlines.silk_MLA(var28[var38], var81, var3[var84 + var6 - var48 + var38]);
                  int var21 = Inlines.silk_RSHIFT_ROUND(var29[var38], 8);
                  var65 = Inlines.silk_MLA(var65, var3[var84 + var48 - var38 - 1], var21);
                  var74 = Inlines.silk_MLA(var74, var3[var84 + var6 - var48 + var38], var21);
               }

               var65 = -var65;
               var74 = -var74;

               for (int var39 = 0; var39 <= var48; var39++) {
                  var30[var39] = Inlines.silk_SMLAWW(var30[var39], var65, Inlines.silk_LSHIFT32(var3[var84 + var48 - var39], -var13 - 1));
                  var31[var39] = Inlines.silk_SMLAWW(var31[var39], var74, Inlines.silk_LSHIFT32(var3[var84 + var6 - var48 + var39 - 1], -var13 - 1));
               }
            }
         }

         int var67 = var27[var48];
         int var76 = var28[var48];
         int var16 = 0;
         int var17 = Inlines.silk_ADD32(var31[0], var30[0]);

         for (int var40 = 0; var40 < var48; var40++) {
            int var61 = var29[var40];
            var12 = Inlines.silk_CLZ32(Inlines.silk_abs(var61)) - 1;
            var12 = Inlines.silk_min(7, var12);
            int var62 = Inlines.silk_LSHIFT32(var61, var12);
            var67 = Inlines.silk_ADD_LSHIFT32(var67, Inlines.silk_SMMUL(var28[var48 - var40 - 1], var62), 7 - var12);
            var76 = Inlines.silk_ADD_LSHIFT32(var76, Inlines.silk_SMMUL(var27[var48 - var40 - 1], var62), 7 - var12);
            var16 = Inlines.silk_ADD_LSHIFT32(var16, Inlines.silk_SMMUL(var31[var48 - var40], var62), 7 - var12);
            var17 = Inlines.silk_ADD_LSHIFT32(var17, Inlines.silk_SMMUL(Inlines.silk_ADD32(var31[var40 + 1], var30[var40 + 1]), var62), 7 - var12);
         }

         var30[var48 + 1] = var67;
         var31[var48 + 1] = var76;
         var16 = Inlines.silk_ADD32(var16, var76);
         var16 = Inlines.silk_LSHIFT32(-var16, 1);
         int var18;
         if (Inlines.silk_abs(var16) < var17) {
            var18 = Inlines.silk_DIV32_varQ(var16, var17, 31);
         } else {
            var18 = var16 > 0 ? Integer.MAX_VALUE : Integer.MIN_VALUE;
         }

         var67 = 1073741824 - Inlines.silk_SMMUL(var18, var18);
         var67 = Inlines.silk_LSHIFT(Inlines.silk_SMMUL(var19, var67), 2);
         if (var67 <= var5) {
            var76 = 1073741824 - Inlines.silk_DIV32_varQ(var5, var19, 30);
            var18 = Inlines.silk_SQRT_APPROX(var76);
            var18 = Inlines.silk_RSHIFT32(var18 + Inlines.silk_DIV32(var76, var18), 1);
            var18 = Inlines.silk_LSHIFT32(var18, 16);
            if (var16 < 0) {
               var18 = -var18;
            }

            var19 = var5;
            var14 = true;
         } else {
            var19 = var67;
         }

         for (int var41 = 0; var41 < var48 + 1 >> 1; var41++) {
            var67 = var29[var41];
            var76 = var29[var48 - var41 - 1];
            var29[var41] = Inlines.silk_ADD_LSHIFT32(var67, Inlines.silk_SMMUL(var76, var18), 1);
            var29[var48 - var41 - 1] = Inlines.silk_ADD_LSHIFT32(var76, Inlines.silk_SMMUL(var67, var18), 1);
         }

         var29[var48] = Inlines.silk_RSHIFT32(var18, 6);
         if (var14) {
            for (int var43 = var48 + 1; var43 < var8; var43++) {
               var29[var43] = 0;
            }
            break;
         }

         for (int var42 = 0; var42 <= var48 + 1; var42++) {
            var67 = var30[var42];
            var76 = var31[var48 - var42 + 1];
            var30[var42] = Inlines.silk_ADD_LSHIFT32(var67, Inlines.silk_SMMUL(var76, var18), 1);
            var31[var48 - var42 + 1] = Inlines.silk_ADD_LSHIFT32(var76, Inlines.silk_SMMUL(var67, var18), 1);
         }
      }

      if (var14) {
         for (int var44 = 0; var44 < var8; var44++) {
            var2[var44] = -Inlines.silk_RSHIFT_ROUND(var29[var44], 9);
         }

         if (var13 > 0) {
            for (int var53 = 0; var53 < var7; var53++) {
               int var86 = var4 + var53 * var6;
               var15 -= (int)Inlines.silk_RSHIFT64(Inlines.silk_inner_prod16_aligned_64(var3, var86, var3, var86, var8), var13);
            }
         } else {
            for (int var52 = 0; var52 < var7; var52++) {
               int var85 = var4 + var52 * var6;
               var15 -= Inlines.silk_LSHIFT32(Inlines.silk_inner_prod_self(var3, var85, var8), -var13);
            }
         }

         var0.Val = Inlines.silk_LSHIFT(Inlines.silk_SMMUL(var19, var15), 2);
         var1.Val = 0 - var13;
      } else {
         int var58 = var30[0];
         int var72 = 65536;

         for (int var45 = 0; var45 < var8; var45++) {
            int var63 = Inlines.silk_RSHIFT_ROUND(var29[var45], 9);
            var58 = Inlines.silk_SMLAWW(var58, var30[var45 + 1], var63);
            var72 = Inlines.silk_SMLAWW(var72, var63, var63);
            var2[var45] = -var63;
         }

         var0.Val = Inlines.silk_SMLAWW(var58, Inlines.silk_SMMUL(42950, var15), -var72);
         var1.Val = -var13;
      }
   }
}
