package io.github.jaredmdobson.concentus;

class CeltCommon {
   private static final short[] inv_table = new short[]{
      255,
      255,
      156,
      110,
      86,
      70,
      59,
      51,
      45,
      40,
      37,
      33,
      31,
      28,
      26,
      25,
      23,
      22,
      21,
      20,
      19,
      18,
      17,
      16,
      16,
      15,
      15,
      14,
      13,
      13,
      12,
      12,
      12,
      12,
      11,
      11,
      11,
      10,
      10,
      10,
      9,
      9,
      9,
      9,
      9,
      9,
      8,
      8,
      8,
      8,
      8,
      7,
      7,
      7,
      7,
      7,
      7,
      6,
      6,
      6,
      6,
      6,
      6,
      6,
      6,
      6,
      6,
      6,
      6,
      6,
      6,
      6,
      6,
      5,
      5,
      5,
      5,
      5,
      5,
      5,
      5,
      5,
      5,
      5,
      5,
      4,
      4,
      4,
      4,
      4,
      4,
      4,
      4,
      4,
      4,
      4,
      4,
      4,
      4,
      4,
      4,
      4,
      4,
      4,
      4,
      4,
      4,
      4,
      4,
      4,
      3,
      3,
      3,
      3,
      3,
      3,
      3,
      3,
      3,
      3,
      3,
      3,
      3,
      3,
      3,
      3,
      3,
      2
   };
   private static final short[][] gains = new short[][]{{10048, 7112, 4248}, {15200, 8784, 0}, {26208, 3280, 0}};
   private static final byte[][] tf_select_table = new byte[][]{
      {0, -1, 0, -1, 0, -1, 0, -1}, {0, -1, 0, -2, 1, 0, 1, -1}, {0, -2, 0, -3, 2, 0, 1, -1}, {0, -2, 0, -3, 3, 0, 1, -1}
   };

   static int compute_vbr(
      CeltMode var0,
      AnalysisInfo var1,
      int var2,
      int var3,
      int var4,
      int var5,
      int var6,
      int var7,
      int var8,
      int var9,
      int var10,
      int var11,
      int var12,
      int var13,
      OpusFramesize var14,
      int var15,
      int var16,
      int var17,
      int var18
   ) {
      int var23 = var0.nbEBands;
      short[] var24 = var0.eBands;
      int var21 = var5 != 0 ? var5 : var23;
      int var20 = var24[var21] << var3;
      if (var6 == 2) {
         var20 += var24[Inlines.IMIN(var7, var21)] << var3;
      }

      int var19 = var2;
      if (var1.enabled && var1.valid != 0 && var1.activity < 0.4) {
         var19 -= (int)((var20 << 3) * (0.4F - var1.activity));
      }

      if (var6 == 2) {
         int var25 = Inlines.IMIN(var7, var21);
         int var26 = (var24[var25] << var3) - var25;
         int var27 = Inlines.DIV32_16(Inlines.MULT16_16(26214, var26), var20);
         var9 = Inlines.MIN16(var9, 256);
         var19 -= Inlines.MIN32(Inlines.MULT16_32_Q15(var27, var19), Inlines.SHR32(Inlines.MULT16_16(var9 - 26, var26 << 3), 8));
      }

      var19 += var10 - (16 << var3);
      int var22 = var14 == OpusFramesize.OPUS_FRAMESIZE_VARIABLE ? 328 : 655;
      var19 += Inlines.SHL32(Inlines.MULT16_32_Q15(var11 - var22, var19), 1);
      if (var1.enabled && var1.valid != 0 && var15 == 0) {
         float var38 = Inlines.MAX16(0.0F, var1.tonality - 0.15F) - 0.09F;
         int var32 = var19 + (int)((var20 << 3) * 1.2F * var38);
         if (var12 != 0) {
            var32 += (int)((var20 << 3) * 0.8F);
         }

         var19 = var32;
      }

      if (var16 != 0 && var15 == 0) {
         int var33 = var19 + Inlines.SHR32(Inlines.MULT16_16(var17, var20 << 3), 10);
         var19 = Inlines.IMAX(var19 / 4, var33);
      }

      int var39 = var24[var23 - 2] << var3;
      int var34 = Inlines.SHR32(Inlines.MULT16_16(var6 * var39 << 3, var13), 10);
      var34 = Inlines.IMAX(var34, var19 >> 2);
      var19 = Inlines.IMIN(var19, var34);
      if ((var16 == 0 || var15 != 0) && (var8 != 0 || var4 < 64000)) {
         var34 = Inlines.MAX16(0, var4 - 32000);
         if (var8 != 0) {
            var34 = Inlines.MIN16(var34, 21955);
         }

         var19 = var2 + Inlines.MULT16_32_Q15(var34, var19 - var2);
      }

      if (var16 == 0 && var11 < 3277) {
         var34 = Inlines.MULT16_16_Q15(3329, Inlines.IMAX(0, Inlines.IMIN(32000, 96000 - var4)));
         var39 = Inlines.SHR32(Inlines.MULT16_16(var18, var34), 10);
         var19 += Inlines.MULT16_32_Q15(var39, var19);
      }

      return Inlines.IMIN(2 * var2, var19);
   }

   static int transient_analysis(int[][] var0, int var1, int var2, BoxedValueInt var3, BoxedValueInt var4) {
      int var9 = 0;
      int var10 = 0;
      var4.Val = 0;
      int[] var6 = new int[var1];
      int var13 = var1 / 2;

      for (int var11 = 0; var11 < var2; var11++) {
         int var15 = 0;
         int var7 = 0;
         int var8 = 0;

         for (int var5 = 0; var5 < var1; var5++) {
            int var18 = Inlines.SHR32(var0[var11][var5], 12);
            int var19 = Inlines.ADD32(var7, var18);
            var7 = var8 + var19 - Inlines.SHL32(var18, 1);
            var8 = var18 - Inlines.SHR32(var19, 1);
            var6[var5] = Inlines.EXTRACT16(Inlines.SHR32(var19, 2));
         }

         Arrays.MemSet(var6, 0, 12);
         int var30 = 0;
         var30 = 14 - Inlines.celt_ilog2(1 + Inlines.celt_maxabs32(var6, 0, var1));
         if (var30 != 0) {
            for (int var20 = 0; var20 < var1; var20++) {
               var6[var20] = Inlines.SHL16(var6[var20], var30);
            }
         }

         int var14 = 0;
         var7 = 0;

         for (int var21 = 0; var21 < var13; var21++) {
            var30 = Inlines.PSHR32(Inlines.MULT16_16(var6[2 * var21], var6[2 * var21]) + Inlines.MULT16_16(var6[2 * var21 + 1], var6[2 * var21 + 1]), 16);
            var14 += var30;
            var6[var21] = var7 + Inlines.PSHR32(var30 - var7, 4);
            var7 = var6[var21];
         }

         var7 = 0;
         int var17 = 0;

         for (int var22 = var13 - 1; var22 >= 0; var22--) {
            var6[var22] = var7 + Inlines.PSHR32(var6[var22] - var7, 3);
            var7 = var6[var22];
            var17 = Inlines.MAX16(var17, var7);
         }

         var14 = Inlines.MULT16_16(Inlines.celt_sqrt(var14), Inlines.celt_sqrt(Inlines.MULT16_16(var17, var13 >> 1)));
         int var16 = Inlines.SHL32(var13, 20) / Inlines.ADD32(1, Inlines.SHR32(var14, 1));
         var15 = (short)0;

         for (byte var23 = 12; var23 < var13 - 5; var23 += 4) {
            var30 = Inlines.MAX32(0, Inlines.MIN32(127, Inlines.MULT16_32_Q15(var6[var23] + 1, var16)));
            var15 += inv_table[var30];
         }

         var15 = 64 * var15 * 4 / (6 * (var13 - 17));
         if (var15 > var10) {
            var4.Val = var11;
            var10 = var15;
         }
      }

      var9 = var10 > 200 ? 1 : 0;
      int var12 = Inlines.MAX16(0, Inlines.celt_sqrt(27 * var10) - 42);
      var3.Val = Inlines.celt_sqrt(Inlines.MAX32(0, Inlines.SHL32(Inlines.MULT16_16(113, Inlines.MIN16(163, var12)), 14) - 37312528));
      return var9;
   }

   static int patch_transient_decision(int[][] var0, int[][] var1, int var2, int var3, int var4, int var5) {
      int var8 = 0;
      int[] var9 = new int[26];
      if (var5 == 1) {
         var9[var3] = var1[0][var3];

         for (int var6 = var3 + 1; var6 < var4; var6++) {
            var9[var6] = Inlines.MAX16(var9[var6 - 1] - 1024, var1[0][var6]);
         }
      } else {
         var9[var3] = Inlines.MAX16(var1[0][var3], var1[1][var3]);

         for (int var12 = var3 + 1; var12 < var4; var12++) {
            var9[var12] = Inlines.MAX16(var9[var12 - 1] - 1024, Inlines.MAX16(var1[0][var12], var1[1][var12]));
         }
      }

      for (int var13 = var4 - 2; var13 >= var3; var13--) {
         var9[var13] = Inlines.MAX16(var9[var13], var9[var13 + 1] - 1024);
      }

      int var7 = 0;

      do {
         for (int var14 = Inlines.IMAX(2, var3); var14 < var4 - 1; var14++) {
            int var10 = Inlines.MAX16(0, var0[var7][var14]);
            int var11 = Inlines.MAX16(0, var9[var14]);
            var8 = Inlines.ADD32(var8, Inlines.MAX16(0, Inlines.SUB16(var10, var11)));
         }
      } while (++var7 < var5);

      var8 = Inlines.DIV32(var8, var5 * (var4 - 1 - Inlines.IMAX(2, var3)));
      return var8 > 1024 ? 1 : 0;
   }

   static void compute_mdcts(CeltMode var0, int var1, int[][] var2, int[][] var3, int var4, int var5, int var6, int var7) {
      int var8 = var0.overlap;
      int var9;
      int var10;
      int var11;
      if (var1 != 0) {
         var10 = var1;
         var9 = var0.shortMdctSize;
         var11 = var0.maxLM;
      } else {
         var10 = 1;
         var9 = var0.shortMdctSize << var6;
         var11 = var0.maxLM - var6;
      }

      int var14 = 0;

      do {
         for (int var13 = 0; var13 < var10; var13++) {
            MDCT.clt_mdct_forward(var0.mdct, var2[var14], var13 * var9, var3[var14], var13, var0.window, var8, var11, var10);
         }
      } while (++var14 < var5);

      if (var5 == 2 && var4 == 1) {
         for (int var12 = 0; var12 < var10 * var9; var12++) {
            var3[0][var12] = Inlines.ADD32(Inlines.HALF32(var3[0][var12]), Inlines.HALF32(var3[1][var12]));
         }
      }

      if (var7 != 1) {
         var14 = 0;

         do {
            int var15 = var10 * var9 / var7;

            for (int var16 = 0; var16 < var15; var16++) {
               var3[var14][var16] = var3[var14][var16] * var7;
            }

            Arrays.MemSetWithOffset(var3[var14], 0, var15, var10 * var9 - var15);
         } while (++var14 < var4);
      }
   }

   static void celt_preemphasis(short[] var0, int var1, int[] var2, int var3, int var4, int var5, int var6, int[] var7, BoxedValueInt var8, int var9) {
      int var11 = var7[0];
      int var12 = var8.Val;
      if (var7[1] == 0 && var6 == 1 && var9 == 0) {
         for (int var16 = 0; var16 < var4; var16++) {
            short var17 = var0[var1 + var5 * var16];
            var2[var3 + var16] = Inlines.SHL32(var17, 12) - var12;
            var12 = Inlines.SHR32(Inlines.MULT16_16(var11, var17), 3);
         }

         var8.Val = var12;
      } else {
         int var13 = var4 / var6;
         if (var6 != 1) {
            Arrays.MemSetWithOffset(var2, 0, var3, var4);
         }

         for (int var10 = 0; var10 < var13; var10++) {
            var2[var3 + var10 * var6] = var0[var1 + var5 * var10];
         }

         for (int var15 = 0; var15 < var4; var15++) {
            int var14 = var2[var3 + var15];
            var2[var3 + var15] = Inlines.SHL32(var14, 12) - var12;
            var12 = Inlines.SHR32(Inlines.MULT16_16(var11, var14), 3);
         }

         var8.Val = var12;
      }
   }

   static void celt_preemphasis(short[] var0, int[] var1, int var2, int var3, int var4, int var5, int[] var6, BoxedValueInt var7, int var8) {
      int var10 = var6[0];
      int var11 = var7.Val;
      if (var6[1] == 0 && var5 == 1 && var8 == 0) {
         for (int var15 = 0; var15 < var3; var15++) {
            short var16 = var0[var4 * var15];
            var1[var2 + var15] = Inlines.SHL32(var16, 12) - var11;
            var11 = Inlines.SHR32(Inlines.MULT16_16(var10, var16), 3);
         }

         var7.Val = var11;
      } else {
         int var12 = var3 / var5;
         if (var5 != 1) {
            Arrays.MemSetWithOffset(var1, 0, var2, var3);
         }

         for (int var9 = 0; var9 < var12; var9++) {
            var1[var2 + var9 * var5] = var0[var4 * var9];
         }

         for (int var14 = 0; var14 < var3; var14++) {
            int var13 = var1[var2 + var14];
            var1[var2 + var14] = Inlines.SHL32(var13, 12) - var11;
            var11 = Inlines.SHR32(Inlines.MULT16_16(var10, var13), 3);
         }

         var7.Val = var11;
      }
   }

   static int l1_metric(int[] var0, int var1, int var2, int var3) {
      int var5 = 0;

      for (int var4 = 0; var4 < var1; var4++) {
         var5 += Inlines.EXTEND32(Inlines.ABS32(var0[var4]));
      }

      return Inlines.MAC16_32_Q15(var5, var2 * var3, var5);
   }

   static int tf_analysis(CeltMode var0, int var1, int var2, int[] var3, int var4, int[][] var5, int var6, int var7, BoxedValueInt var8, int var9, int var10) {
      int[] var20 = new int[2];
      byte var21 = 0;
      int var22 = Inlines.MULT16_16_Q14(1311, Inlines.MAX16(-4096, 8192 - var9));
      int[] var12 = new int[var1];
      int[] var17 = new int[var0.eBands[var1] - var0.eBands[var1 - 1] << var7];
      int[] var18 = new int[var0.eBands[var1] - var0.eBands[var1 - 1] << var7];
      int[] var15 = new int[var1];
      int[] var16 = new int[var1];
      var8.Val = 0;

      for (int var11 = 0; var11 < var1; var11++) {
         int var28 = 0;
         int var24 = var0.eBands[var11 + 1] - var0.eBands[var11] << var7;
         boolean var25 = var0.eBands[var11 + 1] - var0.eBands[var11] == 1;
         System.arraycopy(var5[var10], var0.eBands[var11] << var7, var17, 0, var24);
         int var26 = l1_metric(var17, var24, var2 != 0 ? var7 : 0, var22);
         int var27 = var26;
         if (var2 != 0 && !var25) {
            System.arraycopy(var17, 0, var18, 0, var24);
            Bands.haar1ZeroOffset(var18, var24 >> var7, 1 << var7);
            var26 = l1_metric(var18, var24, var7 + 1, var22);
            if (var26 < var27) {
               var27 = var26;
               var28 = -1;
            }
         }

         for (int var23 = 0; var23 < var7 + (var2 == 0 && !var25 ? 1 : 0); var23++) {
            int var29;
            if (var2 != 0) {
               var29 = var7 - var23 - 1;
            } else {
               var29 = var23 + 1;
            }

            Bands.haar1ZeroOffset(var17, var24 >> var23, 1 << var23);
            var26 = l1_metric(var17, var24, var29, var22);
            if (var26 < var27) {
               var27 = var26;
               var28 = var23 + 1;
            }
         }

         if (var2 != 0) {
            var12[var11] = 2 * var28;
         } else {
            var12[var11] = -2 * var28;
         }

         var8.Val = var8.Val + ((var2 != 0 ? var7 : 0) - var12[var11] / 2);
         if (var25 && (var12[var11] == 0 || var12[var11] == -2 * var7)) {
            var12[var11]--;
         }
      }

      var21 = 0;

      for (int var19 = 0; var19 < 2; var19++) {
         int var13 = 0;
         int var14 = var2 != 0 ? 0 : var4;

         for (int var30 = 1; var30 < var1; var30++) {
            int var37 = Inlines.IMIN(var13, var14 + var4);
            int var39 = Inlines.IMIN(var13 + var4, var14);
            var13 = var37 + Inlines.abs(var12[var30] - 2 * CeltTables.tf_select_table[var7][4 * var2 + 2 * var19 + 0]);
            var14 = var39 + Inlines.abs(var12[var30] - 2 * CeltTables.tf_select_table[var7][4 * var2 + 2 * var19 + 1]);
         }

         var13 = Inlines.IMIN(var13, var14);
         var20[var19] = var13;
      }

      if (var20[1] < var20[0] && var2 != 0) {
         var21 = 1;
      }

      int var34 = 0;
      int var35 = var2 != 0 ? 0 : var4;

      for (int var31 = 1; var31 < var1; var31++) {
         int var41 = var34;
         int var45 = var35 + var4;
         int var38;
         if (var41 < var45) {
            var38 = var41;
            var15[var31] = 0;
         } else {
            var38 = var45;
            var15[var31] = 1;
         }

         var41 = var34 + var4;
         var45 = var35;
         int var40;
         if (var41 < var45) {
            var40 = var41;
            var16[var31] = 0;
         } else {
            var40 = var45;
            var16[var31] = 1;
         }

         var34 = var38 + Inlines.abs(var12[var31] - 2 * CeltTables.tf_select_table[var7][4 * var2 + 2 * var21 + 0]);
         var35 = var40 + Inlines.abs(var12[var31] - 2 * CeltTables.tf_select_table[var7][4 * var2 + 2 * var21 + 1]);
      }

      var3[var1 - 1] = var34 < var35 ? 0 : 1;

      for (int var32 = var1 - 2; var32 >= 0; var32--) {
         if (var3[var32 + 1] == 1) {
            var3[var32] = var16[var32 + 1];
         } else {
            var3[var32] = var15[var32 + 1];
         }
      }

      return var21;
   }

   static void tf_encode(int var0, int var1, int var2, int[] var3, int var4, int var5, EntropyCoder var6) {
      int var12 = var6.storage * 8;
      int var13 = var6.tell();
      int var11 = var2 != 0 ? 2 : 4;
      int var9 = var4 > 0 && var13 + var11 + 1 <= var12 ? 1 : 0;
      var12 -= var9;
      int var10 = 0;
      int var7 = 0;

      for (int var8 = var0; var8 < var1; var8++) {
         if (var13 + var11 <= var12) {
            var6.enc_bit_logp(var3[var8] ^ var7, var11);
            var13 = var6.tell();
            var7 = var3[var8];
            var10 |= var7;
         } else {
            var3[var8] = var7;
         }

         var11 = var2 != 0 ? 4 : 5;
      }

      if (var9 != 0 && CeltTables.tf_select_table[var4][4 * var2 + 0 + var10] != CeltTables.tf_select_table[var4][4 * var2 + 2 + var10]) {
         var6.enc_bit_logp(var5, 1);
      } else {
         var5 = 0;
      }

      for (int var14 = var0; var14 < var1; var14++) {
         var3[var14] = CeltTables.tf_select_table[var4][4 * var2 + 2 * var5 + var3[var14]];
      }
   }

   static int alloc_trim_analysis(
      CeltMode var0, int[][] var1, int[][] var2, int var3, int var4, int var5, AnalysisInfo var6, BoxedValueInt var7, int var8, int var9, int var10
   ) {
      int var12 = 0;
      int var15 = 1280;
      if (var5 == 2) {
         int var18 = 0;

         for (int var11 = 0; var11 < 8; var11++) {
            int var20 = Kernels.celt_inner_prod(
               var1[0], var0.eBands[var11] << var4, var1[1], var0.eBands[var11] << var4, var0.eBands[var11 + 1] - var0.eBands[var11] << var4
            );
            var18 = Inlines.ADD16(var18, Inlines.EXTRACT16(Inlines.SHR32(var20, 18)));
         }

         var18 = Inlines.MULT16_16_Q15(4096, var18);
         var18 = Inlines.MIN16(1024, Inlines.ABS32(var18));
         int var19 = var18;

         for (int var21 = 8; var21 < var9; var21++) {
            int var32 = Kernels.celt_inner_prod(
               var1[0], var0.eBands[var21] << var4, var1[1], var0.eBands[var21] << var4, var0.eBands[var21 + 1] - var0.eBands[var21] << var4
            );
            var19 = Inlines.MIN16(var19, Inlines.ABS16(Inlines.EXTRACT16(Inlines.SHR32(var32, 18))));
         }

         var19 = Inlines.MIN16(1024, Inlines.ABS32(var19));
         int var16 = Inlines.celt_log2(1049625 - Inlines.MULT16_16(var18, var18));
         int var17 = Inlines.MAX16(Inlines.HALF16(var16), Inlines.celt_log2(1049625 - Inlines.MULT16_16(var19, var19)));
         var16 = Inlines.PSHR32(var16 - 6144, 2);
         var17 = Inlines.PSHR32(var17 - 6144, 2);
         var15 += Inlines.MAX16(-1024, Inlines.MULT16_16_Q15(24576, var16));
         var7.Val = Inlines.MIN16(var7.Val + 64, 0 - Inlines.HALF16(var17));
      }

      int var13 = 0;

      do {
         for (int var22 = 0; var22 < var3 - 1; var22++) {
            var12 += var2[var13][var22] * (2 + 2 * var22 - var3);
         }
      } while (++var13 < var5);

      var12 /= var5 * (var3 - 1);
      var15 -= Inlines.MAX16(Inlines.NEG16((short)512), Inlines.MIN16(512, Inlines.SHR16(var12 + 1024, 2) / 6));
      var15 -= Inlines.SHR16(var10, 2);
      var15 -= 2 * Inlines.SHR16(var8, 6);
      if (var6.enabled && var6.valid != 0) {
         var15 -= Inlines.MAX16(-512, Inlines.MIN16(512, (int)(512.0F * (var6.tonality_slope + 0.05F))));
      }

      int var14 = Inlines.PSHR32(var15, 8);
      return Inlines.IMAX(0, Inlines.IMIN(10, var14));
   }

   static int stereo_analysis(CeltMode var0, int[][] var1, int var2) {
      int var5 = 1;
      int var6 = 1;

      for (int var3 = 0; var3 < 13; var3++) {
         for (int var7 = var0.eBands[var3] << var2; var7 < var0.eBands[var3 + 1] << var2; var7++) {
            int var8 = Inlines.EXTEND32(var1[0][var7]);
            int var9 = Inlines.EXTEND32(var1[1][var7]);
            int var10 = Inlines.ADD32(var8, var9);
            int var11 = Inlines.SUB32(var8, var9);
            var5 = Inlines.ADD32(var5, Inlines.ADD32(Inlines.ABS32(var8), Inlines.ABS32(var9)));
            var6 = Inlines.ADD32(var6, Inlines.ADD32(Inlines.ABS32(var10), Inlines.ABS32(var11)));
         }
      }

      var6 = Inlines.MULT16_32_Q15((short)23170, var6);
      byte var4 = 13;
      if (var2 <= 1) {
         var4 -= 8;
      }

      return Inlines.MULT16_32_Q15((var0.eBands[13] << var2 + 1) + var4, var6) > Inlines.MULT16_32_Q15(var0.eBands[13] << var2 + 1, var5) ? 1 : 0;
   }

   static int median_of_5(int[] var0, int var1) {
      int var4 = var0[var1 + 2];
      int var2;
      int var3;
      if (var0[var1] > var0[var1 + 1]) {
         var2 = var0[var1 + 1];
         var3 = var0[var1];
      } else {
         var2 = var0[var1];
         var3 = var0[var1 + 1];
      }

      int var5;
      int var6;
      if (var0[var1 + 3] > var0[var1 + 4]) {
         var5 = var0[var1 + 4];
         var6 = var0[var1 + 3];
      } else {
         var5 = var0[var1 + 3];
         var6 = var0[var1 + 4];
      }

      if (var2 > var5) {
         var5 = var2;
         int var7 = var6;
         var6 = var3;
         var3 = var7;
      }

      if (var4 > var3) {
         return var3 < var5 ? Inlines.MIN16(var4, var5) : Inlines.MIN16(var6, var3);
      } else {
         return var4 < var5 ? Inlines.MIN16(var3, var5) : Inlines.MIN16(var4, var6);
      }
   }

   static int median_of_3(int[] var0, int var1) {
      int var2;
      int var3;
      if (var0[var1] > var0[var1 + 1]) {
         var2 = var0[var1 + 1];
         var3 = var0[var1];
      } else {
         var2 = var0[var1];
         var3 = var0[var1 + 1];
      }

      int var4 = var0[var1 + 2];
      if (var3 < var4) {
         return var3;
      } else {
         return var2 < var4 ? var4 : var2;
      }
   }

   static int dynalloc_analysis(
      int[][] var0,
      int[][] var1,
      int var2,
      int var3,
      int var4,
      int var5,
      int[] var6,
      int var7,
      short[] var8,
      int var9,
      int var10,
      int var11,
      short[] var12,
      int var13,
      int var14,
      BoxedValueInt var15,
      int var16,
      int[] var17
   ) {
      int var20 = 0;
      int[][] var22 = Arrays.InitTwoDimensionalArrayInt(2, var2);
      int[] var23 = new int[var5 * var2];
      Arrays.MemSet(var6, 0, var2);
      int var21 = -32666;

      for (int var18 = 0; var18 < var4; var18++) {
         var23[var18] = Inlines.MULT16_16((short)64, var8[var18])
            + 512
            + Inlines.SHL16(9 - var7, 10)
            - Inlines.SHL16(CeltTables.eMeans[var18], 6)
            + Inlines.MULT16_16(6, (var18 + 5) * (var18 + 5));
      }

      int var19 = 0;

      do {
         for (int var29 = 0; var29 < var4; var29++) {
            var21 = Inlines.MAX16(var21, var0[var19][var29] - var23[var29]);
         }
      } while (++var19 < var5);

      if (var14 > 50 && var13 >= 1 && var16 == 0) {
         int var24 = 0;
         var19 = 0;

         do {
            int[] var27 = var22[var19];
            var27[0] = var1[var19][0];

            for (int var30 = 1; var30 < var4; var30++) {
               if (var1[var19][var30] > var1[var19][var30 - 1] + 512) {
                  var24 = var30;
               }

               var27[var30] = Inlines.MIN16(var27[var30 - 1] + 1536, var1[var19][var30]);
            }

            for (int var31 = var24 - 1; var31 >= 0; var31--) {
               var27[var31] = Inlines.MIN16(var27[var31], Inlines.MIN16(var27[var31 + 1] + 2048, var1[var19][var31]));
            }

            short var25 = 1024;

            for (int var32 = 2; var32 < var4 - 2; var32++) {
               var27[var32] = Inlines.MAX16(var27[var32], median_of_5(var1[var19], var32 - 2) - var25);
            }

            int var26 = median_of_3(var1[var19], 0) - var25;
            var27[0] = Inlines.MAX16(var27[0], var26);
            var27[1] = Inlines.MAX16(var27[1], var26);
            var26 = median_of_3(var1[var19], var4 - 3) - var25;
            var27[var4 - 2] = Inlines.MAX16(var27[var4 - 2], var26);
            var27[var4 - 1] = Inlines.MAX16(var27[var4 - 1], var26);

            for (int var33 = 0; var33 < var4; var33++) {
               var27[var33] = Inlines.MAX16(var27[var33], var23[var33]);
            }
         } while (++var19 < var5);

         if (var5 == 2) {
            for (int var35 = var3; var35 < var4; var35++) {
               var22[1][var35] = Inlines.MAX16(var22[1][var35], var22[0][var35] - 4096);
               var22[0][var35] = Inlines.MAX16(var22[0][var35], var22[1][var35] - 4096);
               var22[0][var35] = Inlines.HALF16(Inlines.MAX16(0, var0[0][var35] - var22[0][var35]) + Inlines.MAX16(0, var0[1][var35] - var22[1][var35]));
            }
         } else {
            for (int var34 = var3; var34 < var4; var34++) {
               var22[0][var34] = Inlines.MAX16(0, var0[0][var34] - var22[0][var34]);
            }
         }

         for (int var36 = var3; var36 < var4; var36++) {
            var22[0][var36] = Inlines.MAX16(var22[0][var36], var17[var36]);
         }

         if ((var10 == 0 || var11 != 0) && var9 == 0) {
            for (int var37 = var3; var37 < var4; var37++) {
               var22[0][var37] = Inlines.HALF16(var22[0][var37]);
            }
         }

         for (int var38 = var3; var38 < var4; var38++) {
            if (var38 < 8) {
               var22[0][var38] = var22[0][var38] * 2;
            }

            if (var38 >= 12) {
               var22[0][var38] = Inlines.HALF16(var22[0][var38]);
            }

            var22[0][var38] = Inlines.MIN16(var22[0][var38], 4096);
            int var40 = var5 * (var12[var38 + 1] - var12[var38]) << var13;
            int var42;
            int var43;
            if (var40 < 6) {
               var42 = Inlines.SHR32(var22[0][var38], 10);
               var43 = var42 * var40 << 3;
            } else if (var40 > 48) {
               var42 = Inlines.SHR32(var22[0][var38] * 8, 10);
               var43 = (var42 * var40 << 3) / 8;
            } else {
               var42 = Inlines.SHR32(var22[0][var38] * var40 / 6, 10);
               var43 = var42 * 6 << 3;
            }

            if ((var10 == 0 || var11 != 0 && var9 == 0) && var20 + var43 >> 3 >> 3 > var14 / 4) {
               int var28 = var14 / 4 << 3 << 3;
               var6[var38] = var28 - var20;
               var20 = var28;
               break;
            }

            var6[var38] = var42;
            var20 += var43;
         }
      }

      var15.Val = var20;
      return var21;
   }

   static void deemphasis(int[][] var0, int[] var1, short[] var2, int var3, int var4, int var5, int var6, int[] var7, int[] var8, int var9) {
      boolean var12 = false;
      int[] var14 = new int[var4];
      int var13 = var7[0];
      int var11 = var4 / var6;
      int var10 = 0;

      do {
         int var18 = var8[var10];
         int[] var19 = var0[var10];
         int var16 = var1[var10];
         int var17 = var3 + var10;
         if (var6 > 1) {
            for (int var22 = 0; var22 < var4; var22++) {
               int var25 = var19[var16 + var22] + var18 + 0;
               var18 = Inlines.MULT16_32_Q15(var13, var25);
               var14[var22] = var25;
            }

            var12 = true;
         } else if (var9 != 0) {
            for (int var21 = 0; var21 < var4; var21++) {
               int var24 = var19[var16 + var21] + var18 + 0;
               var18 = Inlines.MULT16_32_Q15(var13, var24);
               var2[var17 + var21 * var5] = Inlines.SAT16(Inlines.ADD32(var2[var17 + var21 * var5], Inlines.SIG2WORD16(var24)));
            }
         } else {
            for (int var15 = 0; var15 < var4; var15++) {
               int var20 = var19[var16 + var15] + var18 + 0;
               if (var19[var16 + var15] > 0 && var18 > 0 && var20 < 0) {
                  var20 = Integer.MAX_VALUE;
                  var18 = Integer.MAX_VALUE;
               } else {
                  var18 = Inlines.MULT16_32_Q15(var13, var20);
               }

               var2[var17 + var15 * var5] = Inlines.SIG2WORD16(var20);
            }
         }

         var8[var10] = var18;
         if (var12) {
            for (int var23 = 0; var23 < var11; var23++) {
               var2[var17 + var23 * var5] = Inlines.SIG2WORD16(var14[var23 * var6]);
            }
         }
      } while (++var10 < var5);
   }

   static void celt_synthesis(
      CeltMode var0, int[][] var1, int[][] var2, int[] var3, int[] var4, int var5, int var6, int var7, int var8, int var9, int var10, int var11, int var12
   ) {
      int var22 = var0.overlap;
      int var21 = var0.nbEBands;
      int var18 = var0.shortMdctSize << var10;
      int[] var23 = new int[var18];
      int var15 = 1 << var10;
      int var17;
      int var19;
      int var20;
      if (var9 != 0) {
         var17 = var15;
         var19 = var0.shortMdctSize;
         var20 = var0.maxLM;
      } else {
         var17 = 1;
         var19 = var0.shortMdctSize << var10;
         var20 = var0.maxLM - var10;
      }

      if (var8 == 2 && var7 == 1) {
         Bands.denormalise_bands(var0, var1[0], var23, 0, var4, 0, var5, var6, var15, var11, var12);
         int var28 = var3[1] + var22 / 2;
         System.arraycopy(var23, 0, var2[1], var28, var18);

         for (int var26 = 0; var26 < var17; var26++) {
            MDCT.clt_mdct_backward(var0.mdct, var2[1], var28 + var26, var2[0], var3[0] + var19 * var26, var0.window, var22, var20, var17);
         }

         for (int var27 = 0; var27 < var17; var27++) {
            MDCT.clt_mdct_backward(var0.mdct, var23, var27, var2[1], var3[1] + var19 * var27, var0.window, var22, var20, var17);
         }
      } else if (var8 == 1 && var7 == 2) {
         int var24 = var3[0] + var22 / 2;
         Bands.denormalise_bands(var0, var1[0], var23, 0, var4, 0, var5, var6, var15, var11, var12);
         Bands.denormalise_bands(var0, var1[1], var2[0], var24, var4, var21, var5, var6, var15, var11, var12);

         for (int var14 = 0; var14 < var18; var14++) {
            var23[var14] = Inlines.HALF32(Inlines.ADD32(var23[var14], var2[0][var24 + var14]));
         }

         for (int var25 = 0; var25 < var17; var25++) {
            MDCT.clt_mdct_backward(var0.mdct, var23, var25, var2[0], var3[0] + var19 * var25, var0.window, var22, var20, var17);
         }
      } else {
         int var13 = 0;

         do {
            Bands.denormalise_bands(var0, var1[var13], var23, 0, var4, var13 * var21, var5, var6, var15, var11, var12);

            for (int var16 = 0; var16 < var17; var16++) {
               MDCT.clt_mdct_backward(var0.mdct, var23, var16, var2[var13], var3[var13] + var19 * var16, var0.window, var22, var20, var17);
            }
         } while (++var13 < var8);
      }
   }

   static void tf_decode(int var0, int var1, int var2, int[] var3, int var4, EntropyCoder var5) {
      int var12 = var5.storage * 8;
      int var13 = var5.tell();
      int var11 = var2 != 0 ? 2 : 4;
      int var9 = var4 > 0 && var13 + var11 + 1 <= var12 ? 1 : 0;
      var12 -= var9;
      int var7 = 0;
      int var10 = 0;

      for (int var6 = var0; var6 < var1; var6++) {
         if (var13 + var11 <= var12) {
            var7 ^= var5.dec_bit_logp(var11);
            var13 = var5.tell();
            var10 |= var7;
         }

         var3[var6] = var7;
         var11 = var2 != 0 ? 4 : 5;
      }

      int var8 = 0;
      if (var9 != 0 && CeltTables.tf_select_table[var4][4 * var2 + 0 + var10] != CeltTables.tf_select_table[var4][4 * var2 + 2 + var10]) {
         var8 = var5.dec_bit_logp(1L);
      }

      for (int var14 = var0; var14 < var1; var14++) {
         var3[var14] = CeltTables.tf_select_table[var4][4 * var2 + 2 * var8 + var3[var14]];
      }
   }

   static int celt_plc_pitch_search(int[][] var0, int var1) {
      BoxedValueInt var2 = new BoxedValueInt(0);
      int[] var3 = new int[1024];
      Pitch.pitch_downsample(var0, var3, 2048, var1);
      Pitch.pitch_search(var3, 360, var3, 1328, 620, var2);
      var2.Val = 720 - var2.Val;
      return var2.Val;
   }

   static int resampling_factor(int var0) {
      byte var1;
      switch (var0) {
         case 8000:
            var1 = 6;
            break;
         case 12000:
            var1 = 4;
            break;
         case 16000:
            var1 = 3;
            break;
         case 24000:
            var1 = 2;
            break;
         case 48000:
            var1 = 1;
            break;
         default:
            Inlines.OpusAssert(false);
            var1 = 0;
      }

      return var1;
   }

   static void comb_filter_const(int[] var0, int var1, int[] var2, int var3, int var4, int var5, int var6, int var7, int var8) {
      int var15 = var3 - var4;
      int var13 = var2[var15 - 2];
      int var12 = var2[var15 - 1];
      int var11 = var2[var15];
      int var10 = var2[var15 + 1];

      for (int var14 = 0; var14 < var5; var14++) {
         int var9 = var2[var15 + var14 + 2];
         var0[var1 + var14] = var2[var3 + var14]
            + Inlines.MULT16_32_Q15(var6, var11)
            + Inlines.MULT16_32_Q15(var7, Inlines.ADD32(var10, var12))
            + Inlines.MULT16_32_Q15(var8, Inlines.ADD32(var9, var13));
         var13 = var12;
         var12 = var11;
         var11 = var10;
         var10 = var9;
      }
   }

   static void comb_filter(
      int[] var0, int var1, int[] var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9, int var10, int[] var11, int var12
   ) {
      if (var7 == 0 && var8 == 0) {
         if (var3 != var1) {
         }
      } else {
         int var14 = Inlines.MULT16_16_P15(var7, gains[var9][0]);
         int var15 = Inlines.MULT16_16_P15(var7, gains[var9][1]);
         int var16 = Inlines.MULT16_16_P15(var7, gains[var9][2]);
         int var17 = Inlines.MULT16_16_P15(var8, gains[var10][0]);
         int var18 = Inlines.MULT16_16_P15(var8, gains[var10][1]);
         int var19 = Inlines.MULT16_16_P15(var8, gains[var10][2]);
         int var21 = var2[var3 - var5 + 1];
         int var22 = var2[var3 - var5];
         int var23 = var2[var3 - var5 - 1];
         int var24 = var2[var3 - var5 - 2];
         if (var7 == var8 && var4 == var5 && var9 == var10) {
            var12 = 0;
         }

         int var13;
         for (var13 = 0; var13 < var12; var13++) {
            int var20 = var2[var3 + var13 - var5 + 2];
            int var25 = Inlines.MULT16_16_Q15(var11[var13], var11[var13]);
            var0[var1 + var13] = var2[var3 + var13]
               + Inlines.MULT16_32_Q15(Inlines.MULT16_16_Q15((short)(32767 - var25), var14), var2[var3 + var13 - var4])
               + Inlines.MULT16_32_Q15(
                  Inlines.MULT16_16_Q15((short)(32767 - var25), var15), Inlines.ADD32(var2[var3 + var13 - var4 + 1], var2[var3 + var13 - var4 - 1])
               )
               + Inlines.MULT16_32_Q15(
                  Inlines.MULT16_16_Q15((short)(32767 - var25), var16), Inlines.ADD32(var2[var3 + var13 - var4 + 2], var2[var3 + var13 - var4 - 2])
               )
               + Inlines.MULT16_32_Q15(Inlines.MULT16_16_Q15(var25, var17), var22)
               + Inlines.MULT16_32_Q15(Inlines.MULT16_16_Q15(var25, var18), Inlines.ADD32(var21, var23))
               + Inlines.MULT16_32_Q15(Inlines.MULT16_16_Q15(var25, var19), Inlines.ADD32(var20, var24));
            var24 = var23;
            var23 = var22;
            var22 = var21;
            var21 = var20;
         }

         if (var8 == 0) {
            if (var3 != var1) {
            }
         } else {
            comb_filter_const(var0, var1 + var13, var2, var3 + var13, var5, var6 - var13, var17, var18, var19);
         }
      }
   }

   static void init_caps(CeltMode var0, int[] var1, int var2, int var3) {
      for (int var4 = 0; var4 < var0.nbEBands; var4++) {
         int var5 = var0.eBands[var4 + 1] - var0.eBands[var4] << var2;
         var1[var4] = (var0.cache.caps[var0.nbEBands * (2 * var2 + var3 - 1) + var4] + 64) * var3 * var5 >> 2;
      }
   }
}
