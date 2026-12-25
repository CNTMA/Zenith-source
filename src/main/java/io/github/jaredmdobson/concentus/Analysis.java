package io.github.jaredmdobson.concentus;

class Analysis {
   private static final double M_PI = 3.141592653;
   private static final float cA = 0.43157974F;
   private static final float cB = 0.678484F;
   private static final float cC = 0.08595542F;
   private static final float cE = (float) (Math.PI / 2);
   private static final int NB_TONAL_SKIP_BANDS = 9;

   static float fast_atan2f(float var0, float var1) {
      if (Inlines.ABS16(var1) + Inlines.ABS16(var0) < 1.0E-9F) {
         var1 *= 1.0E12F;
         var0 *= 1.0E12F;
      }

      float var2 = var1 * var1;
      float var3 = var0 * var0;
      if (var2 < var3) {
         float var5 = (var3 + 0.678484F * var2) * (var3 + 0.08595542F * var2);
         if (var5 != 0.0F) {
            return -var1 * var0 * (var3 + 0.43157974F * var2) / var5 + (var0 < 0.0F ? (float) (-Math.PI / 2) : (float) (Math.PI / 2));
         } else {
            return var0 < 0.0F ? (float) (-Math.PI / 2) : (float) (Math.PI / 2);
         }
      } else {
         float var4 = (var2 + 0.678484F * var3) * (var2 + 0.08595542F * var3);
         return var4 != 0.0F
            ? var1 * var0 * (var2 + 0.43157974F * var3) / var4
               + (var0 < 0.0F ? (float) (-Math.PI / 2) : (float) (Math.PI / 2))
               - (var1 * var0 < 0.0F ? (float) (-Math.PI / 2) : (float) (Math.PI / 2))
            : (var0 < 0.0F ? (float) (-Math.PI / 2) : (float) (Math.PI / 2)) - (var1 * var0 < 0.0F ? (float) (-Math.PI / 2) : (float) (Math.PI / 2));
      }
   }

   static void tonality_analysis_init(TonalityAnalysisState var0) {
      var0.Reset();
   }

   static void tonality_get_info(TonalityAnalysisState var0, AnalysisInfo var1, int var2) {
      int var3 = var0.read_pos;
      int var4 = var0.write_pos - var0.read_pos;
      if (var4 < 0) {
         var4 += 200;
      }

      if (var2 > 480 && var3 != var0.write_pos) {
         if (++var3 == 200) {
            var3 = 0;
         }
      }

      if (var3 == var0.write_pos) {
         var3--;
      }

      if (var3 < 0) {
         var3 = 199;
      }

      var1.Assign(var0.info[var3]);

      for (var0.read_subframe += var2 / 120; var0.read_subframe >= 4; var0.read_pos++) {
         var0.read_subframe -= 4;
      }

      if (var0.read_pos >= 200) {
         var0.read_pos -= 200;
      }

      var4 = Inlines.IMAX(var4 - 10, 0);
      float var5 = 0.0F;

      int var6;
      for (var6 = 0; var6 < 200 - var4; var6++) {
         var5 += var0.pmusic[var6];
      }

      while (var6 < 200) {
         var5 += var0.pspeech[var6];
         var6++;
      }

      var5 = var5 * var0.music_confidence + (1.0F - var5) * var0.speech_confidence;
      var1.music_prob = var5;
   }

   static void tonality_analysis(TonalityAnalysisState var0, CeltMode var1, short[] var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9) {
      short var15 = 480;
      short var16 = 240;
      float[] var17 = var0.angle;
      float[] var18 = var0.d_angle;
      float[] var19 = var0.d2_angle;
      float[] var22 = new float[18];
      float[] var23 = new float[18];
      float[] var24 = new float[8];
      float[] var25 = new float[25];
      float var29 = 97.40909F;
      float var30 = 0.0F;
      float[] var33 = new float[2];
      int var39 = 0;
      float var40 = 0.0F;
      var0.last_transition++;
      float var34 = 1.0F / Inlines.IMIN(20, 1 + var0.count);
      float var35 = 1.0F / Inlines.IMIN(50, 1 + var0.count);
      float var36 = 1.0F / Inlines.IMIN(1000, 1 + var0.count);
      if (var0.count < 4) {
         var0.music_prob = 0.5F;
      }

      FFTState var12 = var1.mdct.kfft[0];
      if (var0.count == 0) {
         var0.mem_fill = 240;
      }

      Downmix.downmix_int(var2, var3, var0.inmem, var0.mem_fill, Inlines.IMIN(var4, 720 - var0.mem_fill), var5, var6, var7, var8);
      if (var0.mem_fill + var4 < 720) {
         var0.mem_fill += var4;
      } else {
         AnalysisInfo var43 = var0.info[var0.write_pos++];
         if (var0.write_pos >= 200) {
            var0.write_pos -= 200;
         }

         int[] var13 = new int[960];
         int[] var14 = new int[960];
         float[] var20 = new float[240];
         float[] var21 = new float[240];

         for (int var10 = 0; var10 < var16; var10++) {
            float var44 = OpusTables.analysis_window[var10];
            var13[2 * var10] = (int)(var44 * var0.inmem[var10]);
            var13[2 * var10 + 1] = (int)(var44 * var0.inmem[var16 + var10]);
            var13[2 * (var15 - var10 - 1)] = (int)(var44 * var0.inmem[var15 - var10 - 1]);
            var13[2 * (var15 - var10 - 1) + 1] = (int)(var44 * var0.inmem[var15 + var16 - var10 - 1]);
         }

         Arrays.MemMove(var0.inmem, 480, 0, 240);
         int var42 = var4 - (720 - var0.mem_fill);
         Downmix.downmix_int(var2, var3, var0.inmem, 240, var42, var5 + 720 - var0.mem_fill, var6, var7, var8);
         var0.mem_fill = 240 + var42;
         KissFFT.opus_fft(var12, var13, var14);

         for (int var57 = 1; var57 < var16; var57++) {
            float var87 = (float)var14[2 * var57] + var14[2 * (var15 - var57)];
            float var46 = (float)var14[2 * var57 + 1] - var14[2 * (var15 - var57) + 1];
            float var45 = (float)var14[2 * var57 + 1] + var14[2 * (var15 - var57) + 1];
            float var47 = (float)var14[2 * (var15 - var57)] - var14[2 * var57];
            float var48 = 0.15915494F * fast_atan2f(var46, var87);
            float var49 = var48 - var17[var57];
            float var50 = var49 - var18[var57];
            float var51 = 0.15915494F * fast_atan2f(var47, var45);
            float var52 = var51 - var48;
            float var53 = var52 - var49;
            float var54 = var50 - (float)Math.floor(0.5F + var50);
            var21[var57] = Inlines.ABS16(var54);
            var54 *= var54;
            var54 *= var54;
            float var55 = var53 - (float)Math.floor(0.5F + var53);
            var21[var57] += Inlines.ABS16(var55);
            var55 *= var55;
            var55 *= var55;
            float var56 = 0.25F * (var19[var57] + 2.0F * var54 + var55);
            var20[var57] = 1.0F / (1.0F + 640.0F * var29 * var56) - 0.015F;
            var17[var57] = var51;
            var18[var57] = var52;
            var19[var57] = var55;
         }

         float var26 = 0.0F;
         float var27 = 0.0F;
         var43.activity = 0.0F;
         float var28 = 0.0F;
         float var31 = 0.0F;
         if (var0.count == 0) {
            for (int var11 = 0; var11 < 18; var11++) {
               var0.lowE[var11] = 1.0E10F;
               var0.highE[var11] = -1.0E10F;
            }
         }

         float var32 = 0.0F;
         float var37 = 0.0F;

         for (int var73 = 0; var73 < 18; var73++) {
            float var88 = 0.0F;
            float var93 = 0.0F;
            float var97 = 0.0F;

            for (int var58 = OpusTables.tbands[var73]; var58 < OpusTables.tbands[var73 + 1]; var58++) {
               float var111 = (float)var14[2 * var58] * var14[2 * var58]
                  + (float)var14[2 * (var15 - var58)] * var14[2 * (var15 - var58)]
                  + (float)var14[2 * var58 + 1] * var14[2 * var58 + 1]
                  + (float)var14[2 * (var15 - var58) + 1] * var14[2 * (var15 - var58) + 1];
               var111 *= 5.55E-17F;
               var88 += var111;
               var93 += var111 * var20[var58];
               var97 += var111 * 2.0F * (0.5F - var21[var58]);
            }

            var0.E[var0.E_count][var73] = var88;
            var28 += var97 / (1.0E-15F + var88);
            var37 += (float)Math.sqrt(var88 + 1.0E-10F);
            var23[var73] = (float)Math.log(var88 + 1.0E-10F);
            var0.lowE[var73] = Inlines.MIN32(var23[var73], var0.lowE[var73] + 0.01F);
            var0.highE[var73] = Inlines.MAX32(var23[var73], var0.highE[var73] - 0.1F);
            if (var0.highE[var73] < var0.lowE[var73] + 1.0F) {
               var0.highE[var73] = var0.highE[var73] + 0.5F;
               var0.lowE[var73] = var0.lowE[var73] - 0.5F;
            }

            var32 += (var23[var73] - var0.lowE[var73]) / (1.0E-15F + var0.highE[var73] - var0.lowE[var73]);
            float var105 = 0.0F;
            float var101 = 0.0F;

            for (int var59 = 0; var59 < 8; var59++) {
               var101 += (float)Math.sqrt(var0.E[var59][var73]);
               var105 += var0.E[var59][var73];
            }

            float var107 = Inlines.MIN16(0.99F, var101 / (float)Math.sqrt(1.0E-15 + 8.0F * var105));
            var107 *= var107;
            var107 *= var107;
            var31 += var107;
            var22[var73] = Inlines.MAX16(var93 / (1.0E-15F + var88), var107 * var0.prev_band_tonality[var73]);
            var26 += var22[var73];
            if (var73 >= 9) {
               var26 -= var22[var73 - 18 + 9];
            }

            var27 = Inlines.MAX16(var27, (1.0F + 0.03F * (var73 - 18)) * var26);
            var30 += var22[var73] * (var73 - 8);
            var0.prev_band_tonality[var73] = var22[var73];
         }

         float var38 = 0.0F;
         var39 = 0;
         var40 = 0.0F;
         float var41 = 5.7E-4F / (1 << Inlines.IMAX(0, var9 - 8));
         var41 *= 1.3421773E8F;
         var41 *= var41;

         for (int var74 = 0; var74 < 21; var74++) {
            float var89 = 0.0F;
            int var94 = OpusTables.extra_bands[var74];
            int var98 = OpusTables.extra_bands[var74 + 1];

            for (int var60 = var94; var60 < var98; var60++) {
               float var102 = (float)var14[2 * var60] * var14[2 * var60]
                  + (float)var14[2 * (var15 - var60)] * var14[2 * (var15 - var60)]
                  + (float)var14[2 * var60 + 1] * var14[2 * var60 + 1]
                  + (float)var14[2 * (var15 - var60) + 1] * var14[2 * (var15 - var60) + 1];
               var89 += var102;
            }

            var40 = Inlines.MAX32(var40, var89);
            var0.meanE[var74] = Inlines.MAX32((1.0F - var36) * var0.meanE[var74], var89);
            var89 = Inlines.MAX32(var89, var0.meanE[var74]);
            var38 = Inlines.MAX32(0.05F * var38, var89);
            if (var89 > 0.1 * var38 && var89 * 1.0E9F > var40 && var89 > var41 * (var98 - var94)) {
               var39 = var74;
            }
         }

         if (var0.count <= 2) {
            var39 = 20;
         }

         var37 = 20.0F * (float)Math.log10(var37);
         var0.Etracker = Inlines.MAX32(var0.Etracker - 0.03F, var37);
         var0.lowECount *= 1.0F - var35;
         if (var37 < var0.Etracker - 30.0F) {
            var0.lowECount += var35;
         }

         for (int var61 = 0; var61 < 8; var61++) {
            float var91 = 0.0F;

            for (int var75 = 0; var75 < 16; var75++) {
               var91 += OpusTables.dct_table[var61 * 16 + var75] * var23[var75];
            }

            var24[var61] = var91;
         }

         var31 /= 18.0F;
         var32 /= 18.0F;
         if (var0.count < 10) {
            var32 = 0.5F;
         }

         var28 /= 18.0F;
         var43.activity = var28 + (1.0F - var28) * var32;
         var26 = var27 / 9.0F;
         var26 = Inlines.MAX16(var26, var0.prev_tonality * 0.8F);
         var0.prev_tonality = var26;
         var30 /= 64.0F;
         var43.tonality_slope = var30;
         var0.E_count = (var0.E_count + 1) % 8;
         var0.count++;
         var43.tonality = var26;

         for (int var62 = 0; var62 < 4; var62++) {
            var25[var62] = -0.12299F * (var24[var62] + var0.mem[var62 + 24])
               + 0.49195F * (var0.mem[var62] + var0.mem[var62 + 16])
               + 0.69693F * var0.mem[var62 + 8]
               - 1.4349F * var0.cmean[var62];
         }

         for (int var63 = 0; var63 < 4; var63++) {
            var0.cmean[var63] = (1.0F - var34) * var0.cmean[var63] + var34 * var24[var63];
         }

         for (int var64 = 0; var64 < 4; var64++) {
            var25[4 + var64] = 0.63246F * (var24[var64] - var0.mem[var64 + 24]) + 0.31623F * (var0.mem[var64] - var0.mem[var64 + 16]);
         }

         for (int var65 = 0; var65 < 3; var65++) {
            var25[8 + var65] = 0.53452F * (var24[var65] + var0.mem[var65 + 24])
               - 0.26726F * (var0.mem[var65] + var0.mem[var65 + 16])
               - 0.53452F * var0.mem[var65 + 8];
         }

         if (var0.count > 5) {
            for (int var66 = 0; var66 < 9; var66++) {
               var0.std[var66] = (1.0F - var34) * var0.std[var66] + var34 * var25[var66] * var25[var66];
            }
         }

         for (int var67 = 0; var67 < 8; var67++) {
            var0.mem[var67 + 24] = var0.mem[var67 + 16];
            var0.mem[var67 + 16] = var0.mem[var67 + 8];
            var0.mem[var67 + 8] = var0.mem[var67];
            var0.mem[var67] = var24[var67];
         }

         for (int var68 = 0; var68 < 9; var68++) {
            var25[11 + var68] = (float)Math.sqrt(var0.std[var68]);
         }

         var25[20] = var43.tonality;
         var25[21] = var43.activity;
         var25[22] = var31;
         var25[23] = var43.tonality_slope;
         var25[24] = var0.lowECount;
         if (var43.enabled) {
            MultiLayerPerceptron.mlp_process(OpusTables.net, var25, var33);
            var33[0] = 0.5F * (var33[0] + 1.0F);
            var33[0] = 0.01F + 1.21F * var33[0] * var33[0] - 0.23F * (float)Math.pow(var33[0], 10.0);
            var33[1] = 0.5F * var33[1] + 0.5F;
            var33[0] = var33[1] * var33[0] + (1.0F - var33[1]) * 0.5F;
            float var92 = 5.0E-5F * var33[1];
            float var95 = 0.05F;
            float var118 = Inlines.MAX16(0.05F, Inlines.MIN16(0.95F, var33[0]));
            float var123 = Inlines.MAX16(0.05F, Inlines.MIN16(0.95F, var0.music_prob));
            var95 = 0.01F + 0.05F * Inlines.ABS16(var118 - var123) / (var118 * (1.0F - var123) + var123 * (1.0F - var118));
            float var99 = (1.0F - var0.music_prob) * (1.0F - var92) + var0.music_prob * var92;
            float var103 = var0.music_prob * (1.0F - var92) + (1.0F - var0.music_prob) * var92;
            var99 *= (float)Math.pow(1.0F - var33[0], var95);
            var103 *= (float)Math.pow(var33[0], var95);
            var0.music_prob = var103 / (var99 + var103);
            var43.music_prob = var0.music_prob;
            float var113 = 1.0E-20F;
            float var116 = (float)Math.pow(1.0F - var33[0], var95);
            float var117 = (float)Math.pow(var33[0], var95);
            if (var0.count == 1) {
               var0.pspeech[0] = 0.5F;
               var0.pmusic[0] = 0.5F;
            }

            float var106 = var0.pspeech[0] + var0.pspeech[1];
            float var110 = var0.pmusic[0] + var0.pmusic[1];
            var0.pspeech[0] = var106 * (1.0F - var92) * var116;
            var0.pmusic[0] = var110 * (1.0F - var92) * var117;

            for (int var69 = 1; var69 < 199; var69++) {
               var0.pspeech[var69] = var0.pspeech[var69 + 1] * var116;
               var0.pmusic[var69] = var0.pmusic[var69 + 1] * var117;
            }

            var0.pspeech[199] = var110 * var92 * var116;
            var0.pmusic[199] = var106 * var92 * var117;

            for (int var70 = 0; var70 < 200; var70++) {
               var113 += var0.pspeech[var70] + var0.pmusic[var70];
            }

            var113 = 1.0F / var113;

            for (int var71 = 0; var71 < 200; var71++) {
               var0.pspeech[var71] = var0.pspeech[var71] * var113;
               var0.pmusic[var71] = var0.pmusic[var71] * var113;
            }

            var113 = var0.pmusic[0];

            for (int var72 = 1; var72 < 200; var72++) {
               var113 += var0.pspeech[var72];
            }

            if (var33[1] > 0.75) {
               if (var0.music_prob > 0.9) {
                  var118 = 1.0F / ++var0.music_confidence_count;
                  var0.music_confidence_count = Inlines.IMIN(var0.music_confidence_count, 500);
                  var0.music_confidence = var0.music_confidence + var118 * Inlines.MAX16(-0.2F, var33[0] - var0.music_confidence);
               }

               if (var0.music_prob < 0.1) {
                  var118 = 1.0F / ++var0.speech_confidence_count;
                  var0.speech_confidence_count = Inlines.IMIN(var0.speech_confidence_count, 500);
                  var0.speech_confidence = var0.speech_confidence + var118 * Inlines.MIN16(0.2F, var33[0] - var0.speech_confidence);
               }
            } else {
               if (var0.music_confidence_count == 0) {
                  var0.music_confidence = 0.9F;
               }

               if (var0.speech_confidence_count == 0) {
                  var0.speech_confidence = 0.1F;
               }
            }

            if (var0.last_music != (var0.music_prob > 0.5F ? 1 : 0)) {
               var0.last_transition = 0;
            }

            var0.last_music = var0.music_prob > 0.5F ? 1 : 0;
         } else {
            var43.music_prob = 0.0F;
         }

         var43.bandwidth = var39;
         var43.noisiness = var28;
         var43.valid = 1;
      }
   }

   static void run_analysis(
      TonalityAnalysisState var0,
      CeltMode var1,
      short[] var2,
      int var3,
      int var4,
      int var5,
      int var6,
      int var7,
      int var8,
      int var9,
      int var10,
      AnalysisInfo var11
   ) {
      if (var2 != null) {
         var4 = Inlines.IMIN(195 * var9 / 100, var4);
         int var13 = var4 - var0.analysis_offset;
         int var12 = var0.analysis_offset;

         do {
            tonality_analysis(var0, var1, var2, var3, Inlines.IMIN(480, var13), var12, var6, var7, var8, var10);
            var12 += 480;
            var13 -= 480;
         } while (var13 > 0);

         var0.analysis_offset = var4;
         var0.analysis_offset -= var5;
      }

      var11.valid = 0;
      tonality_get_info(var0, var11, var5);
   }
}
