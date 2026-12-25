package io.github.jaredmdobson.concentus;

class DecodeAPI {
   static int silk_InitDecoder(SilkDecoder var0) {
      var0.Reset();
      int var2 = SilkError.SILK_NO_ERROR;
      SilkChannelDecoder[] var3 = var0.channel_state;

      for (int var1 = 0; var1 < 2; var1++) {
         var2 = var3[var1].silk_init_decoder();
      }

      var0.sStereo.Reset();
      var0.prev_decode_only_middle = 0;
      return var2;
   }

   static int silk_Decode(SilkDecoder var0, DecControlState var1, int var2, int var3, EntropyCoder var4, short[] var5, int var6, BoxedValueInt var7) {
      int var10 = 0;
      int var11 = SilkError.SILK_NO_ERROR;
      BoxedValueInt var13 = new BoxedValueInt(0);
      int[] var15 = new int[2];
      int[] var19 = new int[]{0, 0};
      SilkChannelDecoder[] var22 = var0.channel_state;
      var7.Val = 0;
      Inlines.OpusAssert(var1.nChannelsInternal == 1 || var1.nChannelsInternal == 2);
      if (var3 != 0) {
         for (int var9 = 0; var9 < var1.nChannelsInternal; var9++) {
            var22[var9].nFramesDecoded = 0;
         }
      }

      if (var1.nChannelsInternal > var0.nChannelsInternal) {
         var11 += var22[1].silk_init_decoder();
      }

      boolean var24 = var1.nChannelsInternal == 1 && var0.nChannelsInternal == 2 && var1.internalSampleRate == 1000 * var22[0].fs_kHz;
      if (var22[0].nFramesDecoded == 0) {
         for (int var35 = 0; var35 < var1.nChannelsInternal; var35++) {
            if (var1.payloadSize_ms == 0) {
               var22[var35].nFramesPerPacket = 1;
               var22[var35].nb_subfr = 2;
            } else if (var1.payloadSize_ms == 10) {
               var22[var35].nFramesPerPacket = 1;
               var22[var35].nb_subfr = 2;
            } else if (var1.payloadSize_ms == 20) {
               var22[var35].nFramesPerPacket = 1;
               var22[var35].nb_subfr = 4;
            } else if (var1.payloadSize_ms == 40) {
               var22[var35].nFramesPerPacket = 2;
               var22[var35].nb_subfr = 4;
            } else {
               if (var1.payloadSize_ms != 60) {
                  Inlines.OpusAssert(false);
                  return SilkError.SILK_DEC_INVALID_FRAME_SIZE;
               }

               var22[var35].nFramesPerPacket = 3;
               var22[var35].nb_subfr = 4;
            }

            int var26 = (var1.internalSampleRate >> 10) + 1;
            if (var26 != 8 && var26 != 12 && var26 != 16) {
               Inlines.OpusAssert(false);
               return SilkError.SILK_DEC_INVALID_SAMPLING_FREQUENCY;
            }

            var11 += var22[var35].silk_decoder_set_fs(var26, var1.API_sampleRate);
         }
      }

      if (var1.nChannelsAPI == 2 && var1.nChannelsInternal == 2 && (var0.nChannelsAPI == 1 || var0.nChannelsInternal == 1)) {
         Arrays.MemSet(var0.sStereo.pred_prev_Q13, (short)0, 2);
         Arrays.MemSet(var0.sStereo.sSide, (short)0, 2);
         var22[1].resampler_state.Assign(var22[0].resampler_state);
      }

      var0.nChannelsAPI = var1.nChannelsAPI;
      var0.nChannelsInternal = var1.nChannelsInternal;
      if (var1.API_sampleRate <= 48000 && var1.API_sampleRate >= 8000) {
         if (var2 != 1 && var22[0].nFramesDecoded == 0) {
            for (int var36 = 0; var36 < var1.nChannelsInternal; var36++) {
               for (int var8 = 0; var8 < var22[var36].nFramesPerPacket; var8++) {
                  var22[var36].VAD_flags[var8] = var4.dec_bit_logp(1L);
               }

               var22[var36].LBRR_flag = var4.dec_bit_logp(1L);
            }

            for (int var37 = 0; var37 < var1.nChannelsInternal; var37++) {
               Arrays.MemSet(var22[var37].LBRR_flags, 0, 3);
               if (var22[var37].LBRR_flag != 0) {
                  if (var22[var37].nFramesPerPacket == 1) {
                     var22[var37].LBRR_flags[0] = 1;
                  } else {
                     int var12 = var4.dec_icdf(SilkTables.silk_LBRR_flags_iCDF_ptr[var22[var37].nFramesPerPacket - 2], 8) + 1;

                     for (int var29 = 0; var29 < var22[var37].nFramesPerPacket; var29++) {
                        var22[var37].LBRR_flags[var29] = Inlines.silk_RSHIFT(var12, var29) & 1;
                     }
                  }
               }
            }

            if (var2 == 0) {
               for (int var30 = 0; var30 < var22[0].nFramesPerPacket; var30++) {
                  for (int var38 = 0; var38 < var1.nChannelsInternal; var38++) {
                     if (var22[var38].LBRR_flags[var30] != 0) {
                        short[] var42 = new short[320];
                        if (var1.nChannelsInternal == 2 && var38 == 0) {
                           Stereo.silk_stereo_decode_pred(var4, var19);
                           if (var22[1].LBRR_flags[var30] == 0) {
                              BoxedValueInt var28 = new BoxedValueInt(var10);
                              Stereo.silk_stereo_decode_mid_only(var4, var28);
                              var10 = var28.Val;
                           }
                        }

                        byte var27;
                        if (var30 > 0 && var22[var38].LBRR_flags[var30 - 1] != 0) {
                           var27 = 2;
                        } else {
                           var27 = 0;
                        }

                        DecodeIndices.silk_decode_indices(var22[var38], var4, var30, 1, var27);
                        DecodePulses.silk_decode_pulses(
                           var4, var42, var22[var38].indices.signalType, var22[var38].indices.quantOffsetType, var22[var38].frame_length
                        );
                     }
                  }
               }
            }
         }

         if (var1.nChannelsInternal == 2) {
            if (var2 == 0 || var2 == 2 && var22[0].LBRR_flags[var22[0].nFramesDecoded] == 1) {
               Stereo.silk_stereo_decode_pred(var4, var19);
               if ((var2 != 0 || var22[1].VAD_flags[var22[0].nFramesDecoded] != 0) && (var2 != 2 || var22[1].LBRR_flags[var22[0].nFramesDecoded] != 0)) {
                  var10 = 0;
               } else {
                  BoxedValueInt var43 = new BoxedValueInt(var10);
                  Stereo.silk_stereo_decode_mid_only(var4, var43);
                  var10 = var43.Val;
               }
            } else {
               for (int var39 = 0; var39 < 2; var39++) {
                  var19[var39] = var0.sStereo.pred_prev_Q13[var39];
               }
            }
         }

         if (var1.nChannelsInternal == 2 && var10 == 0 && var0.prev_decode_only_middle == 1) {
            Arrays.MemSet(var0.channel_state[1].outBuf, (short)0, 480);
            Arrays.MemSet(var0.channel_state[1].sLPC_Q14_buf, 0, 16);
            var0.channel_state[1].lagPrev = 100;
            var0.channel_state[1].LastGainIndex = 10;
            var0.channel_state[1].prevSignalType = 0;
            var0.channel_state[1].first_frame_after_reset = 1;
         }

         boolean var25 = var1.internalSampleRate * var1.nChannelsInternal < var1.API_sampleRate * var1.nChannelsAPI;
         short[] var14;
         if (var25) {
            var14 = var5;
            var15[0] = var6;
            var15[1] = var6 + var22[0].frame_length + 2;
         } else {
            short[] var16 = new short[var1.nChannelsInternal * (var22[0].frame_length + 2)];
            var14 = var16;
            var15[0] = 0;
            var15[1] = var22[0].frame_length + 2;
         }

         boolean var23;
         if (var2 == 0) {
            var23 = var10 == 0;
         } else {
            var23 = var0.prev_decode_only_middle == 0 || var1.nChannelsInternal == 2 && var2 == 2 && var22[1].LBRR_flags[var22[1].nFramesDecoded] == 1;
         }

         for (int var40 = 0; var40 < var1.nChannelsInternal; var40++) {
            if (var40 != 0 && !var23) {
               Arrays.MemSetWithOffset(var14, (short)0, var15[var40] + 2, var13.Val);
            } else {
               int var44 = var22[0].nFramesDecoded - var40;
               byte var47;
               if (var44 <= 0) {
                  var47 = 0;
               } else if (var2 == 2) {
                  var47 = (byte)(var22[var40].LBRR_flags[var44 - 1] != 0 ? 2 : 0);
               } else if (var40 > 0 && var0.prev_decode_only_middle != 0) {
                  var47 = 1;
               } else {
                  var47 = 2;
               }

               var11 += var22[var40].silk_decode_frame(var4, var14, var15[var40] + 2, var13, var2, var47);
            }

            var22[var40].nFramesDecoded++;
         }

         if (var1.nChannelsAPI == 2 && var1.nChannelsInternal == 2) {
            Stereo.silk_stereo_MS_to_LR(var0.sStereo, var14, var15[0], var14, var15[1], var19, var22[0].fs_kHz, var13.Val);
         } else {
            System.arraycopy(var0.sStereo.sMid, 0, var14, var15[0], 2);
            System.arraycopy(var14, var15[0] + var13.Val, var0.sStereo.sMid, 0, 2);
         }

         var7.Val = Inlines.silk_DIV32(var13.Val * var1.API_sampleRate, Inlines.silk_SMULBB(var22[0].fs_kHz, 1000));
         short[] var20;
         int var21;
         if (var1.nChannelsAPI == 2) {
            short[] var18 = new short[var7.Val];
            var20 = var18;
            var21 = 0;
         } else {
            var20 = var5;
            var21 = var6;
         }

         if (var25) {
            short[] var17 = new short[var1.nChannelsInternal * (var22[0].frame_length + 2)];
            System.arraycopy(var5, var6, var17, 0, var1.nChannelsInternal * (var22[0].frame_length + 2));
            var14 = var17;
            var15[0] = 0;
            var15[1] = var22[0].frame_length + 2;
         }

         for (int var41 = 0; var41 < Inlines.silk_min(var1.nChannelsAPI, var1.nChannelsInternal); var41++) {
            var11 += Resampler.silk_resampler(var22[var41].resampler_state, var20, var21, var14, var15[var41] + 1, var13.Val);
            if (var1.nChannelsAPI == 2) {
               int var45 = var6 + var41;

               for (int var31 = 0; var31 < var7.Val; var31++) {
                  var5[var45 + 2 * var31] = var20[var21 + var31];
               }
            }
         }

         if (var1.nChannelsAPI == 2 && var1.nChannelsInternal == 1) {
            if (var24) {
               var11 += Resampler.silk_resampler(var22[1].resampler_state, var20, var21, var14, var15[0] + 1, var13.Val);

               for (int var32 = 0; var32 < var7.Val; var32++) {
                  var5[var6 + 1 + 2 * var32] = var20[var21 + var32];
               }
            } else {
               for (int var33 = 0; var33 < var7.Val; var33++) {
                  var5[var6 + 1 + 2 * var33] = var5[var6 + 2 * var33];
               }
            }
         }

         if (var22[0].prevSignalType == 2) {
            int[] var46 = new int[]{6, 4, 3};
            var1.prevPitchLag = var22[0].lagPrev * var46[var22[0].fs_kHz - 8 >> 2];
         } else {
            var1.prevPitchLag = 0;
         }

         if (var2 == 1) {
            for (int var34 = 0; var34 < var0.nChannelsInternal; var34++) {
               var0.channel_state[var34].LastGainIndex = 10;
            }
         } else {
            var0.prev_decode_only_middle = var10;
         }

         return var11;
      } else {
         return SilkError.SILK_DEC_INVALID_SAMPLING_FREQUENCY;
      }
   }
}
