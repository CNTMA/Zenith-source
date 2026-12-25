package io.github.jaredmdobson.concentus;

class FindLTP {
   private static final int LTP_CORRS_HEAD_ROOM = 2;

   static void silk_find_LTP(short[] var0, int[] var1, BoxedValueInt var2, short[] var3, int[] var4, int[] var5, int var6, int var7, int var8, int[] var9) {
      int[] var18 = new int[5];
      int[] var19 = new int[5];
      int[] var20 = new int[4];
      int[] var21 = new int[4];
      int[] var23 = new int[4];
      int[] var37 = new int[5];
      int[] var38 = new int[4];
      byte var15 = 0;
      byte var17 = 0;
      int var13 = var8;

      for (int var11 = 0; var11 < var7; var11++) {
         int var14 = var13 - (var4[var11] + 2);
         BoxedValueInt var41 = new BoxedValueInt(0);
         BoxedValueInt var42 = new BoxedValueInt(0);
         SumSqrShift.silk_sum_sqr_shift(var41, var42, var3, var13, var6);
         var38[var11] = var41.Val;
         int var30 = var42.Val;
         int var33 = Inlines.silk_CLZ32(var38[var11]);
         if (var33 < 2) {
            var38[var11] = Inlines.silk_RSHIFT_ROUND(var38[var11], 2 - var33);
            var30 += 2 - var33;
         }

         var9[var11] = var30;
         BoxedValueInt var43 = new BoxedValueInt(var9[var11]);
         CorrelateMatrix.silk_corrMatrix(var3, var14, var6, 5, 2, var1, var17, var43);
         var9[var11] = var43.Val;
         CorrelateMatrix.silk_corrVector(var3, var14, var3, var13, var6, 5, var37, var9[var11]);
         if (var9[var11] > var30) {
            var38[var11] = Inlines.silk_RSHIFT(var38[var11], var9[var11] - var30);
         }

         Inlines.OpusAssert(var38[var11] >= 0);
         int var16 = 1;
         var16 = Inlines.silk_SMLAWB(var16, var38[var11], 1092);
         var16 = Inlines.silk_SMLAWB(var16, Inlines.MatrixGet(var1, var17, 0, 0, 5), 1092);
         var16 = Inlines.silk_SMLAWB(var16, Inlines.MatrixGet(var1, var17, 4, 4, 5), 1092);
         RegularizeCorrelations.silk_regularize_correlations(var1, var17, var38, var11, var16, 5);
         LinearAlgebra.silk_solve_LDL(var1, var17, 5, var37, var18);
         silk_fit_LTP(var18, var0, var15);
         var21[var11] = ResidualEnergy.silk_residual_energy16_covar(var0, var15, var1, var17, var37, var38[var11], 5, 14);
         int var29 = Inlines.silk_min_int(var9[var11], 2);
         int var28 = Inlines.silk_LSHIFT_SAT32(Inlines.silk_SMULWB(var21[var11], var5[var11]), 1 + var29)
            + Inlines.silk_RSHIFT(Inlines.silk_SMULWB(var6, 655), var9[var11] - var29);
         var28 = Inlines.silk_max(var28, 1);
         Inlines.OpusAssert((long)var5[var11] << 16 < 2147483647L);
         int var27 = Inlines.silk_DIV32(Inlines.silk_LSHIFT(var5[var11], 16), var28);
         var27 = Inlines.silk_RSHIFT(var27, 31 + var9[var11] - var29 - 26);
         int var24 = 0;

         for (int var10 = var17; var10 < var17 + 25; var10++) {
            var24 = Inlines.silk_max(var1[var10], var24);
         }

         int var12 = Inlines.silk_CLZ32(var24) - 1 - 3;
         Inlines.OpusAssert(8 + var12 >= 0);
         if (8 + var12 < 31) {
            var27 = Inlines.silk_min_32(var27, Inlines.silk_LSHIFT(1, 8 + var12));
         }

         Inlines.silk_scale_vector32_Q26_lshift_18(var1, var17, var27, 25);
         var23[var11] = Inlines.MatrixGet(var1, var17, 2, 2, 5);
         Inlines.OpusAssert(var23[var11] >= 0);
         var13 += var6;
         var15 += 5;
         var17 += 25;
      }

      int var31 = 0;

      for (int var47 = 0; var47 < var7; var47++) {
         var31 = Inlines.silk_max_int(var9[var47], var31);
      }

      if (var2 != null) {
         int var35 = 0;
         int var34 = 0;
         Inlines.OpusAssert(true);

         for (int var48 = 0; var48 < var7; var48++) {
            var34 = Inlines.silk_ADD32(
               var34, Inlines.silk_RSHIFT(Inlines.silk_ADD32(Inlines.silk_SMULWB(var38[var48], var5[var48]), 1), 1 + (var31 - var9[var48]))
            );
            var35 = Inlines.silk_ADD32(
               var35, Inlines.silk_RSHIFT(Inlines.silk_ADD32(Inlines.silk_SMULWB(var21[var48], var5[var48]), 1), 1 + (var31 - var9[var48]))
            );
         }

         var35 = Inlines.silk_max(var35, 1);
         int var36 = Inlines.silk_DIV32_varQ(var34, var35, 16);
         var2.Val = Inlines.silk_SMULBB(3, Inlines.silk_lin2log(var36) - 2048);
         Inlines.OpusAssert(var2.Val == Inlines.silk_SAT16(Inlines.silk_MUL(3, Inlines.silk_lin2log(var36) - 2048)));
      }

      var15 = 0;

      for (int var49 = 0; var49 < var7; var49++) {
         var20[var49] = 0;

         for (int var44 = var15; var44 < var15 + 5; var44++) {
            var20[var49] += var0[var44];
         }

         var15 += 5;
      }

      int var25 = 0;
      int var26 = 0;

      for (int var50 = 0; var50 < var7; var50++) {
         var25 = Inlines.silk_max_32(var25, Inlines.silk_abs(var20[var50]));
         var26 = Inlines.silk_max_32(var26, 32 - Inlines.silk_CLZ32(var23[var50]) + var9[var50] - var31);
      }

      Inlines.OpusAssert(var25 <= 163840);
      int var64 = var26 + 32 - Inlines.silk_CLZ32(var25) - 14;
      var64 -= 29 + var31;
      var64 = Inlines.silk_max_int(var64, 0);
      int var32 = var31 + var64;
      int var59 = Inlines.silk_RSHIFT(262, var31 + var64) + 1;
      int var39 = 0;

      for (int var51 = 0; var51 < var7; var51++) {
         var59 = Inlines.silk_ADD32(var59, Inlines.silk_RSHIFT(var23[var51], var32 - var9[var51]));
         var39 = Inlines.silk_ADD32(var39, Inlines.silk_LSHIFT(Inlines.silk_SMULWW(Inlines.silk_RSHIFT(var23[var51], var32 - var9[var51]), var20[var51]), 2));
      }

      int var40 = Inlines.silk_DIV32_varQ(var39, var59, 12);
      var15 = 0;

      for (int var52 = 0; var52 < var7; var52++) {
         if (2 - var9[var52] > 0) {
            var59 = Inlines.silk_RSHIFT(var23[var52], 2 - var9[var52]);
         } else {
            var59 = Inlines.silk_LSHIFT_SAT32(var23[var52], var9[var52] - 2);
         }

         int var22 = Inlines.silk_MUL(
            Inlines.silk_DIV32(6710887, Inlines.silk_RSHIFT(6710887, 10) + var59),
            Inlines.silk_LSHIFT_SAT32(Inlines.silk_SUB_SAT32(var40, Inlines.silk_RSHIFT(var20[var52], 2)), 4)
         );
         var59 = 0;

         for (int var45 = 0; var45 < 5; var45++) {
            var19[var45] = Inlines.silk_max_16(var0[var15 + var45], (short)1638);
            var59 += var19[var45];
         }

         var59 = Inlines.silk_DIV32(var22, var59);

         for (int var46 = 0; var46 < 5; var46++) {
            var0[var15 + var46] = (short)Inlines.silk_LIMIT_32(
               var0[var15 + var46] + Inlines.silk_SMULWB(Inlines.silk_LSHIFT_SAT32(var59, 4), var19[var46]), -16000, 28000
            );
         }

         var15 += 5;
      }
   }

   static void silk_fit_LTP(int[] var0, short[] var1, int var2) {
      for (int var3 = 0; var3 < 5; var3++) {
         var1[var2 + var3] = (short)Inlines.silk_SAT16(Inlines.silk_RSHIFT_ROUND(var0[var3], 2));
      }
   }
}
