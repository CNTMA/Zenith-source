package io.github.jaredmdobson.concentus;

class Stereo {
   static void silk_stereo_decode_pred(EntropyCoder var0, int[] var1) {
      int[][] var3 = Arrays.InitTwoDimensionalArrayInt(2, 3);
      int var2 = var0.dec_icdf(SilkTables.silk_stereo_pred_joint_iCDF, 8);
      var3[0][2] = Inlines.silk_DIV32_16(var2, 5);
      var3[1][2] = var2 - 5 * var3[0][2];

      for (int var6 = 0; var6 < 2; var6++) {
         var3[var6][0] = var0.dec_icdf(SilkTables.silk_uniform3_iCDF, 8);
         var3[var6][1] = var0.dec_icdf(SilkTables.silk_uniform5_iCDF, 8);
      }

      for (int var7 = 0; var7 < 2; var7++) {
         var3[var7][0] = var3[var7][0] + 3 * var3[var7][2];
         short var4 = SilkTables.silk_stereo_pred_quant_Q13[var3[var7][0]];
         int var5 = Inlines.silk_SMULWB(SilkTables.silk_stereo_pred_quant_Q13[var3[var7][0] + 1] - var4, 6554);
         var1[var7] = Inlines.silk_SMLABB(var4, var5, 2 * var3[var7][1] + 1);
      }

      var1[0] -= var1[1];
   }

   static void silk_stereo_decode_mid_only(EntropyCoder var0, BoxedValueInt var1) {
      var1.Val = var0.dec_icdf(SilkTables.silk_stereo_only_code_mid_iCDF, 8);
   }

   static void silk_stereo_encode_pred(EntropyCoder var0, byte[][] var1) {
      int var2 = 5 * var1[0][2] + var1[1][2];
      Inlines.OpusAssert(var2 < 25);
      var0.enc_icdf(var2, SilkTables.silk_stereo_pred_joint_iCDF, 8);

      for (int var3 = 0; var3 < 2; var3++) {
         Inlines.OpusAssert(var1[var3][0] < 3);
         Inlines.OpusAssert(var1[var3][1] < 5);
         var0.enc_icdf(var1[var3][0], SilkTables.silk_uniform3_iCDF, 8);
         var0.enc_icdf(var1[var3][1], SilkTables.silk_uniform5_iCDF, 8);
      }
   }

   static void silk_stereo_encode_mid_only(EntropyCoder var0, byte var1) {
      var0.enc_icdf(var1, SilkTables.silk_stereo_only_code_mid_iCDF, 8);
   }

   static int silk_stereo_find_predictor(BoxedValueInt var0, short[] var1, short[] var2, int[] var3, int var4, int var5, int var6) {
      BoxedValueInt var8 = new BoxedValueInt(0);
      BoxedValueInt var9 = new BoxedValueInt(0);
      BoxedValueInt var10 = new BoxedValueInt(0);
      BoxedValueInt var11 = new BoxedValueInt(0);
      SumSqrShift.silk_sum_sqr_shift(var8, var10, var1, var5);
      SumSqrShift.silk_sum_sqr_shift(var9, var11, var2, var5);
      int var7 = Inlines.silk_max_int(var10.Val, var11.Val);
      var7 += var7 & 1;
      var9.Val = Inlines.silk_RSHIFT32(var9.Val, var7 - var11.Val);
      var8.Val = Inlines.silk_RSHIFT32(var8.Val, var7 - var10.Val);
      var8.Val = Inlines.silk_max_int(var8.Val, 1);
      int var12 = Inlines.silk_inner_prod_aligned_scale(var1, var2, var7, var5);
      int var13 = Inlines.silk_DIV32_varQ(var12, var8.Val, 13);
      var13 = Inlines.silk_LIMIT(var13, -16384, 16384);
      int var14 = Inlines.silk_SMULWB(var13, var13);
      var6 = Inlines.silk_max_int(var6, Inlines.silk_abs(var14));
      Inlines.OpusAssert(var6 < 32768);
      var7 = Inlines.silk_RSHIFT(var7, 1);
      var3[var4] = Inlines.silk_SMLAWB(var3[var4], Inlines.silk_LSHIFT(Inlines.silk_SQRT_APPROX(var8.Val), var7) - var3[var4], var6);
      var9.Val = Inlines.silk_SUB_LSHIFT32(var9.Val, Inlines.silk_SMULWB(var12, var13), 4);
      var9.Val = Inlines.silk_ADD_LSHIFT32(var9.Val, Inlines.silk_SMULWB(var8.Val, var14), 6);
      var3[var4 + 1] = Inlines.silk_SMLAWB(var3[var4 + 1], Inlines.silk_LSHIFT(Inlines.silk_SQRT_APPROX(var9.Val), var7) - var3[var4 + 1], var6);
      var0.Val = Inlines.silk_DIV32_varQ(var3[var4 + 1], Inlines.silk_max(var3[var4], 1), 14);
      var0.Val = Inlines.silk_LIMIT(var0.Val, 0, 32767);
      return var13;
   }

   static void silk_stereo_LR_to_MS(
      StereoEncodeState var0,
      short[] var1,
      int var2,
      short[] var3,
      int var4,
      byte[][] var5,
      BoxedValueByte var6,
      int[] var7,
      int var8,
      int var9,
      int var10,
      int var11,
      int var12
   ) {
      int[] var23 = new int[2];
      BoxedValueInt var30 = new BoxedValueInt(0);
      BoxedValueInt var31 = new BoxedValueInt(0);
      int var37 = var2 - 2;
      short[] var32 = new short[var12 + 2];

      for (int var13 = 0; var13 < var12 + 2; var13++) {
         int var18 = var1[var2 + var13 - 2] + var3[var4 + var13 - 2];
         int var19 = var1[var2 + var13 - 2] - var3[var4 + var13 - 2];
         var1[var37 + var13] = (short)Inlines.silk_RSHIFT_ROUND(var18, 1);
         var32[var13] = (short)Inlines.silk_SAT16(Inlines.silk_RSHIFT_ROUND(var19, 1));
      }

      System.arraycopy(var0.sMid, 0, var1, var37, 2);
      System.arraycopy(var0.sSide, 0, var32, 0, 2);
      System.arraycopy(var1, var37 + var12, var0.sMid, 0, 2);
      System.arraycopy(var32, var12, var0.sSide, 0, 2);
      short[] var33 = new short[var12];
      short[] var34 = new short[var12];

      for (int var39 = 0; var39 < var12; var39++) {
         int var43 = Inlines.silk_RSHIFT_ROUND(Inlines.silk_ADD_LSHIFT32(var1[var37 + var39] + var1[var37 + var39 + 2], var1[var37 + var39 + 1], 1), 2);
         var33[var39] = (short)var43;
         var34[var39] = (short)(var1[var37 + var39 + 1] - var43);
      }

      short[] var35 = new short[var12];
      short[] var36 = new short[var12];

      for (int var40 = 0; var40 < var12; var40++) {
         int var44 = Inlines.silk_RSHIFT_ROUND(Inlines.silk_ADD_LSHIFT32(var32[var40] + var32[var40 + 2], var32[var40 + 1], 1), 2);
         var35[var40] = (short)var44;
         var36[var40] = (short)(var32[var40 + 1] - var44);
      }

      boolean var14 = var12 == 10 * var11;
      int var20 = var14 ? 328 : 655;
      var20 = Inlines.silk_SMULWB(Inlines.silk_SMULBB(var9, var9), var20);
      var23[0] = silk_stereo_find_predictor(var30, var33, var35, var0.mid_side_amp_Q0, 0, var12, var20);
      var23[1] = silk_stereo_find_predictor(var31, var34, var36, var0.mid_side_amp_Q0, 2, var12, var20);
      int var24 = Inlines.silk_SMLABB(var31.Val, var30.Val, 3);
      var24 = Inlines.silk_min(var24, 65536);
      var8 -= var14 ? 1200 : 600;
      if (var8 < 1) {
         var8 = 1;
      }

      int var26 = Inlines.silk_SMLABB(2000, var11, 900);
      Inlines.OpusAssert(var26 < 32767);
      int var25 = Inlines.silk_MUL(3, var24);
      var7[0] = Inlines.silk_DIV32_varQ(var8, 851968 + var25, 19);
      int var55;
      if (var7[0] < var26) {
         var7[0] = var26;
         var7[1] = var8 - var7[0];
         var55 = Inlines.silk_DIV32_varQ(Inlines.silk_LSHIFT(var7[1], 1) - var26, Inlines.silk_SMULWB(65536 + var25, var26), 16);
         var55 = Inlines.silk_LIMIT(var55, 0, 16384);
      } else {
         var7[1] = var8 - var7[0];
         var55 = 16384;
      }

      var0.smth_width_Q14 = (short)Inlines.silk_SMLAWB(var0.smth_width_Q14, var55 - var0.smth_width_Q14, var20);
      var6.Val = 0;
      short var56;
      if (var10 != 0) {
         var56 = 0;
         var23[0] = 0;
         var23[1] = 0;
         silk_stereo_quant_pred(var23, var5);
      } else if (var0.width_prev_Q14 != 0 || 8 * var8 >= 13 * var26 && Inlines.silk_SMULWB(var24, var0.smth_width_Q14) >= 819) {
         if (var0.width_prev_Q14 == 0 || 8 * var8 >= 11 * var26 && Inlines.silk_SMULWB(var24, var0.smth_width_Q14) >= 328) {
            if (var0.smth_width_Q14 > 15565) {
               silk_stereo_quant_pred(var23, var5);
               var56 = 16384;
            } else {
               var23[0] = Inlines.silk_RSHIFT(Inlines.silk_SMULBB(var0.smth_width_Q14, var23[0]), 14);
               var23[1] = Inlines.silk_RSHIFT(Inlines.silk_SMULBB(var0.smth_width_Q14, var23[1]), 14);
               silk_stereo_quant_pred(var23, var5);
               var56 = var0.smth_width_Q14;
            }
         } else {
            var23[0] = Inlines.silk_RSHIFT(Inlines.silk_SMULBB(var0.smth_width_Q14, var23[0]), 14);
            var23[1] = Inlines.silk_RSHIFT(Inlines.silk_SMULBB(var0.smth_width_Q14, var23[1]), 14);
            silk_stereo_quant_pred(var23, var5);
            var56 = 0;
            var23[0] = 0;
            var23[1] = 0;
         }
      } else {
         var23[0] = Inlines.silk_RSHIFT(Inlines.silk_SMULBB(var0.smth_width_Q14, var23[0]), 14);
         var23[1] = Inlines.silk_RSHIFT(Inlines.silk_SMULBB(var0.smth_width_Q14, var23[1]), 14);
         silk_stereo_quant_pred(var23, var5);
         var56 = 0;
         var23[0] = 0;
         var23[1] = 0;
         var7[0] = var8;
         var7[1] = 0;
         var6.Val = 1;
      }

      if (var6.Val == 1) {
         var0.silent_side_len += (short)(var12 - 8 * var11);
         if (var0.silent_side_len < 5 * var11) {
            var6.Val = 0;
         } else {
            var0.silent_side_len = 10000;
         }
      } else {
         var0.silent_side_len = 0;
      }

      if (var6.Val == 0 && var7[1] < 1) {
         var7[1] = 1;
         var7[0] = Inlines.silk_max_int(1, var8 - var7[1]);
      }

      int var21 = -var0.pred_prev_Q13[0];
      int var22 = -var0.pred_prev_Q13[1];
      int var28 = Inlines.silk_LSHIFT(var0.width_prev_Q14, 10);
      int var15 = Inlines.silk_DIV32_16(65536, 8 * var11);
      int var16 = 0 - Inlines.silk_RSHIFT_ROUND(Inlines.silk_SMULBB(var23[0] - var0.pred_prev_Q13[0], var15), 16);
      int var17 = 0 - Inlines.silk_RSHIFT_ROUND(Inlines.silk_SMULBB(var23[1] - var0.pred_prev_Q13[1], var15), 16);
      int var29 = Inlines.silk_LSHIFT(Inlines.silk_SMULWB(var56 - var0.width_prev_Q14, var15), 10);

      for (int var41 = 0; var41 < 8 * var11; var41++) {
         var21 += var16;
         var22 += var17;
         var28 += var29;
         int var45 = Inlines.silk_LSHIFT(Inlines.silk_ADD_LSHIFT(var1[var37 + var41] + var1[var37 + var41 + 2], var1[var37 + var41 + 1], 1), 9);
         var45 = Inlines.silk_SMLAWB(Inlines.silk_SMULWB(var28, var32[var41 + 1]), var45, var21);
         var45 = Inlines.silk_SMLAWB(var45, Inlines.silk_LSHIFT(var1[var37 + var41 + 1], 11), var22);
         var3[var4 + var41 - 1] = (short)Inlines.silk_SAT16(Inlines.silk_RSHIFT_ROUND(var45, 8));
      }

      var21 = 0 - var23[0];
      var22 = 0 - var23[1];
      var28 = Inlines.silk_LSHIFT(var56, 10);

      for (int var42 = 8 * var11; var42 < var12; var42++) {
         int var48 = Inlines.silk_LSHIFT(Inlines.silk_ADD_LSHIFT(var1[var37 + var42] + var1[var37 + var42 + 2], var1[var37 + var42 + 1], 1), 9);
         var48 = Inlines.silk_SMLAWB(Inlines.silk_SMULWB(var28, var32[var42 + 1]), var48, var21);
         var48 = Inlines.silk_SMLAWB(var48, Inlines.silk_LSHIFT(var1[var37 + var42 + 1], 11), var22);
         var3[var4 + var42 - 1] = (short)Inlines.silk_SAT16(Inlines.silk_RSHIFT_ROUND(var48, 8));
      }

      var0.pred_prev_Q13[0] = (short)var23[0];
      var0.pred_prev_Q13[1] = (short)var23[1];
      var0.width_prev_Q14 = (short)var56;
   }

   static void silk_stereo_MS_to_LR(StereoDecodeState var0, short[] var1, int var2, short[] var3, int var4, int[] var5, int var6, int var7) {
      System.arraycopy(var0.sMid, 0, var1, var2, 2);
      System.arraycopy(var0.sSide, 0, var3, var4, 2);
      System.arraycopy(var1, var2 + var7, var0.sMid, 0, 2);
      System.arraycopy(var3, var4 + var7, var0.sSide, 0, 2);
      int var14 = var0.pred_prev_Q13[0];
      int var15 = var0.pred_prev_Q13[1];
      int var9 = Inlines.silk_DIV32_16(65536, 8 * var6);
      int var10 = Inlines.silk_RSHIFT_ROUND(Inlines.silk_SMULBB(var5[0] - var0.pred_prev_Q13[0], var9), 16);
      int var11 = Inlines.silk_RSHIFT_ROUND(Inlines.silk_SMULBB(var5[1] - var0.pred_prev_Q13[1], var9), 16);

      for (int var8 = 0; var8 < 8 * var6; var8++) {
         var14 += var10;
         var15 += var11;
         int var12 = Inlines.silk_LSHIFT(Inlines.silk_ADD_LSHIFT(var1[var2 + var8] + var1[var2 + var8 + 2], var1[var2 + var8 + 1], 1), 9);
         var12 = Inlines.silk_SMLAWB(Inlines.silk_LSHIFT(var3[var4 + var8 + 1], 8), var12, var14);
         var12 = Inlines.silk_SMLAWB(var12, Inlines.silk_LSHIFT(var1[var2 + var8 + 1], 11), var15);
         var3[var4 + var8 + 1] = (short)Inlines.silk_SAT16(Inlines.silk_RSHIFT_ROUND(var12, 8));
      }

      var14 = var5[0];
      var15 = var5[1];

      for (int var16 = 8 * var6; var16 < var7; var16++) {
         int var20 = Inlines.silk_LSHIFT(Inlines.silk_ADD_LSHIFT(var1[var2 + var16] + var1[var2 + var16 + 2], var1[var2 + var16 + 1], 1), 9);
         var20 = Inlines.silk_SMLAWB(Inlines.silk_LSHIFT(var3[var4 + var16 + 1], 8), var20, var14);
         var20 = Inlines.silk_SMLAWB(var20, Inlines.silk_LSHIFT(var1[var2 + var16 + 1], 11), var15);
         var3[var4 + var16 + 1] = (short)Inlines.silk_SAT16(Inlines.silk_RSHIFT_ROUND(var20, 8));
      }

      var0.pred_prev_Q13[0] = (short)var5[0];
      var0.pred_prev_Q13[1] = (short)var5[1];

      for (int var17 = 0; var17 < var7; var17++) {
         int var23 = var1[var2 + var17 + 1] + var3[var4 + var17 + 1];
         int var13 = var1[var2 + var17 + 1] - var3[var4 + var17 + 1];
         var1[var2 + var17 + 1] = (short)Inlines.silk_SAT16(var23);
         var3[var4 + var17 + 1] = (short)Inlines.silk_SAT16(var13);
      }
   }

   static void silk_stereo_quant_pred(int[] var0, byte[][] var1) {
      int var10 = 0;
      Arrays.MemSet(var1[0], (byte)0, 3);
      Arrays.MemSet(var1[1], (byte)0, 3);

      for (int var4 = 0; var4 < 2; var4++) {
         boolean var11 = false;
         int var8 = Integer.MAX_VALUE;

         for (byte var2 = 0; !var11 && var2 < 15; var2++) {
            short var5 = SilkTables.silk_stereo_pred_quant_Q13[var2];
            int var6 = Inlines.silk_SMULWB(SilkTables.silk_stereo_pred_quant_Q13[var2 + 1] - var5, 6554);

            for (byte var3 = 0; !var11 && var3 < 5; var3++) {
               int var7 = Inlines.silk_SMLABB(var5, var6, 2 * var3 + 1);
               int var9 = Inlines.silk_abs(var0[var4] - var7);
               if (var9 < var8) {
                  var8 = var9;
                  var10 = var7;
                  var1[var4][0] = var2;
                  var1[var4][1] = var3;
               } else {
                  var11 = true;
               }
            }
         }

         var1[var4][2] = (byte)Inlines.silk_DIV32_16(var1[var4][0], 3);
         var1[var4][0] = (byte)(var1[var4][0] - (byte)(var1[var4][2] * 3));
         var0[var4] = var10;
      }

      var0[0] -= var0[1];
   }
}
