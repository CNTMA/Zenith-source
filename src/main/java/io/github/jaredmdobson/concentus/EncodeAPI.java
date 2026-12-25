package io.github.jaredmdobson.concentus;

class EncodeAPI {
   static int silk_InitEncoder(SilkEncoder var0, EncControlState var1) {
      int var2 = SilkError.SILK_NO_ERROR;
      var0.Reset();

      for (int var3 = 0; var3 < 2; var3++) {
         var2 += SilkEncoder.silk_init_encoder(var0.state_Fxx[var3]);
         Inlines.OpusAssert(var2 == SilkError.SILK_NO_ERROR);
      }

      var0.nChannelsAPI = 1;
      var0.nChannelsInternal = 1;
      var2 += silk_QueryEncoder(var0, var1);
      Inlines.OpusAssert(var2 == SilkError.SILK_NO_ERROR);
      return var2;
   }

   static int silk_QueryEncoder(SilkEncoder var0, EncControlState var1) {
      int var2 = SilkError.SILK_NO_ERROR;
      SilkChannelEncoder var3 = var0.state_Fxx[0];
      var1.Reset();
      var1.nChannelsAPI = var0.nChannelsAPI;
      var1.nChannelsInternal = var0.nChannelsInternal;
      var1.API_sampleRate = var3.API_fs_Hz;
      var1.maxInternalSampleRate = var3.maxInternal_fs_Hz;
      var1.minInternalSampleRate = var3.minInternal_fs_Hz;
      var1.desiredInternalSampleRate = var3.desiredInternal_fs_Hz;
      var1.payloadSize_ms = var3.PacketSize_ms;
      var1.bitRate = var3.TargetRate_bps;
      var1.packetLossPercentage = var3.PacketLoss_perc;
      var1.complexity = var3.Complexity;
      var1.useInBandFEC = var3.useInBandFEC;
      var1.useDTX = var3.useDTX;
      var1.useCBR = var3.useCBR;
      var1.internalSampleRate = Inlines.silk_SMULBB(var3.fs_kHz, 1000);
      var1.allowBandwidthSwitch = var3.allow_bandwidth_switch;
      var1.inWBmodeWithoutVariableLP = var3.fs_kHz == 16 && var3.sLP.mode == 0 ? 1 : 0;
      return var2;
   }

   static int silk_Encode(SilkEncoder var0, EncControlState var1, short[] var2, int var3, EntropyCoder var4, BoxedValueInt var5, int var6) {
      int var7 = SilkError.SILK_NO_ERROR;
      int var12 = 0;
      int var13 = 0;
      int var17 = 0;
      int[] var24 = new int[2];
      var5.Val = 0;
      if (var1.reducedDependency != 0) {
         var0.state_Fxx[0].first_frame_after_reset = 1;
         var0.state_Fxx[1].first_frame_after_reset = 1;
      }

      var0.state_Fxx[0].nFramesEncoded = var0.state_Fxx[1].nFramesEncoded = 0;
      var7 += var1.check_control_input();
      if (var7 != SilkError.SILK_NO_ERROR) {
         Inlines.OpusAssert(false);
         return var7;
      }

      var1.switchReady = 0;
      if (var1.nChannelsInternal > var0.nChannelsInternal) {
         var7 += SilkEncoder.silk_init_encoder(var0.state_Fxx[1]);
         Arrays.MemSet(var0.sStereo.pred_prev_Q13, (short)0, 2);
         Arrays.MemSet(var0.sStereo.sSide, (short)0, 2);
         var0.sStereo.mid_side_amp_Q0[0] = 0;
         var0.sStereo.mid_side_amp_Q0[1] = 1;
         var0.sStereo.mid_side_amp_Q0[2] = 0;
         var0.sStereo.mid_side_amp_Q0[3] = 1;
         var0.sStereo.width_prev_Q14 = 0;
         var0.sStereo.smth_width_Q14 = 16384;
         if (var0.nChannelsAPI == 2) {
            var0.state_Fxx[1].resampler_state.Assign(var0.state_Fxx[0].resampler_state);
            System.arraycopy(var0.state_Fxx[0].In_HP_State, 0, var0.state_Fxx[1].In_HP_State, 0, 2);
         }
      }

      boolean var26 = var1.payloadSize_ms != var0.state_Fxx[0].PacketSize_ms || var0.nChannelsInternal != var1.nChannelsInternal;
      var0.nChannelsAPI = var1.nChannelsAPI;
      var0.nChannelsInternal = var1.nChannelsInternal;
      int var16 = Inlines.silk_DIV32(100 * var3, var1.API_sampleRate);
      int var28 = var16 > 1 ? var16 >> 1 : 1;
      int var27 = 0;
      if (var6 != 0) {
         if (var16 != 1) {
            Inlines.OpusAssert(false);
            return SilkError.SILK_ENC_INPUT_INVALID_NO_OF_SAMPLES;
         }

         for (int var8 = 0; var8 < var1.nChannelsInternal; var8++) {
            var7 += SilkEncoder.silk_init_encoder(var0.state_Fxx[var8]);
            Inlines.OpusAssert(var7 == SilkError.SILK_NO_ERROR);
         }

         var12 = var1.payloadSize_ms;
         var1.payloadSize_ms = 10;
         var13 = var1.complexity;
         var1.complexity = 0;

         for (int var35 = 0; var35 < var1.nChannelsInternal; var35++) {
            var0.state_Fxx[var35].controlled_since_last_payload = 0;
            var0.state_Fxx[var35].prefillFlag = 1;
         }
      } else {
         if (var16 * var1.API_sampleRate != 100 * var3 || var3 < 0) {
            Inlines.OpusAssert(false);
            return SilkError.SILK_ENC_INPUT_INVALID_NO_OF_SAMPLES;
         }

         if (1000 * var3 > var1.payloadSize_ms * var1.API_sampleRate) {
            Inlines.OpusAssert(false);
            return SilkError.SILK_ENC_INPUT_INVALID_NO_OF_SAMPLES;
         }
      }

      int var20 = Inlines.silk_RSHIFT32(var1.bitRate, var1.nChannelsInternal - 1);

      for (int var36 = 0; var36 < var1.nChannelsInternal; var36++) {
         int var29 = var36 == 1 ? var0.state_Fxx[0].fs_kHz : 0;
         var7 += var0.state_Fxx[var36].silk_control_encoder(var1, var20, var0.allowBandwidthSwitch, var36, var29);
         if (var7 != SilkError.SILK_NO_ERROR) {
            Inlines.OpusAssert(false);
            return var7;
         }

         if (var0.state_Fxx[var36].first_frame_after_reset != 0 || var26) {
            for (int var9 = 0; var9 < var0.state_Fxx[0].nFramesPerPacket; var9++) {
               var0.state_Fxx[var36].LBRR_flags[var9] = 0;
            }
         }

         var0.state_Fxx[var36].inDTX = var0.state_Fxx[var36].useDTX;
      }

      Inlines.OpusAssert(var1.nChannelsInternal == 1 || var0.state_Fxx[0].fs_kHz == var0.state_Fxx[1].fs_kHz);
      int var15 = 10 * var16 * var0.state_Fxx[0].fs_kHz;
      int var18 = Inlines.silk_DIV32_16(var15 * var0.state_Fxx[0].API_fs_Hz, (short)(var0.state_Fxx[0].fs_kHz * 1000));
      short[] var25 = new short[var18];
      int var60 = 0;

      while (true) {
         int var14 = var0.state_Fxx[0].frame_length - var0.state_Fxx[0].inputBufIx;
         var14 = Inlines.silk_min(var14, var15);
         var17 = Inlines.silk_DIV32_16(var14 * var0.state_Fxx[0].API_fs_Hz, var0.state_Fxx[0].fs_kHz * 1000);
         if (var1.nChannelsAPI == 2 && var1.nChannelsInternal == 2) {
            int var30 = var0.state_Fxx[0].nFramesEncoded;

            for (int var39 = 0; var39 < var17; var39++) {
               var25[var39] = var2[var60 + 2 * var39];
            }

            if (var0.nPrevChannelsInternal == 1 && var30 == 0) {
               var0.state_Fxx[1].resampler_state.Assign(var0.state_Fxx[0].resampler_state);
            }

            var7 += Resampler.silk_resampler(var0.state_Fxx[0].resampler_state, var0.state_Fxx[0].inputBuf, var0.state_Fxx[0].inputBufIx + 2, var25, 0, var17);
            var0.state_Fxx[0].inputBufIx += var14;
            var14 = var0.state_Fxx[1].frame_length - var0.state_Fxx[1].inputBufIx;
            var14 = Inlines.silk_min(var14, 10 * var16 * var0.state_Fxx[1].fs_kHz);

            for (int var40 = 0; var40 < var17; var40++) {
               var25[var40] = var2[var60 + 2 * var40 + 1];
            }

            var7 += Resampler.silk_resampler(var0.state_Fxx[1].resampler_state, var0.state_Fxx[1].inputBuf, var0.state_Fxx[1].inputBufIx + 2, var25, 0, var17);
            var0.state_Fxx[1].inputBufIx += var14;
         } else if (var1.nChannelsAPI == 2 && var1.nChannelsInternal == 1) {
            for (int var37 = 0; var37 < var17; var37++) {
               int var23 = var2[var60 + 2 * var37] + var2[var60 + 2 * var37 + 1];
               var25[var37] = (short)Inlines.silk_RSHIFT_ROUND(var23, 1);
            }

            var7 += Resampler.silk_resampler(var0.state_Fxx[0].resampler_state, var0.state_Fxx[0].inputBuf, var0.state_Fxx[0].inputBufIx + 2, var25, 0, var17);
            if (var0.nPrevChannelsInternal == 2 && var0.state_Fxx[0].nFramesEncoded == 0) {
               var7 += Resampler.silk_resampler(
                  var0.state_Fxx[1].resampler_state, var0.state_Fxx[1].inputBuf, var0.state_Fxx[1].inputBufIx + 2, var25, 0, var17
               );

               for (int var38 = 0; var38 < var0.state_Fxx[0].frame_length; var38++) {
                  var0.state_Fxx[0].inputBuf[var0.state_Fxx[0].inputBufIx + var38 + 2] = (short)Inlines.silk_RSHIFT(
                     var0.state_Fxx[0].inputBuf[var0.state_Fxx[0].inputBufIx + var38 + 2]
                        + var0.state_Fxx[1].inputBuf[var0.state_Fxx[1].inputBufIx + var38 + 2],
                     1
                  );
               }
            }

            var0.state_Fxx[0].inputBufIx += var14;
         } else {
            Inlines.OpusAssert(var1.nChannelsAPI == 1 && var1.nChannelsInternal == 1);
            System.arraycopy(var2, var60, var25, 0, var17);
            var7 += Resampler.silk_resampler(var0.state_Fxx[0].resampler_state, var0.state_Fxx[0].inputBuf, var0.state_Fxx[0].inputBufIx + 2, var25, 0, var17);
            var0.state_Fxx[0].inputBufIx += var14;
         }

         var60 += var17 * var1.nChannelsAPI;
         var3 -= var17;
         var0.allowBandwidthSwitch = 0;
         if (var0.state_Fxx[0].inputBufIx < var0.state_Fxx[0].frame_length) {
            break;
         }

         Inlines.OpusAssert(var0.state_Fxx[0].inputBufIx == var0.state_Fxx[0].frame_length);
         Inlines.OpusAssert(var1.nChannelsInternal == 1 || var0.state_Fxx[1].inputBufIx == var0.state_Fxx[1].frame_length);
         if (var0.state_Fxx[0].nFramesEncoded == 0 && var6 == 0) {
            short[] var61 = new short[]{(short)(256 - Inlines.silk_RSHIFT(256, (var0.state_Fxx[0].nFramesPerPacket + 1) * var1.nChannelsInternal)), 0};
            var4.enc_icdf(0, var61, 8);

            for (int var41 = 0; var41 < var1.nChannelsInternal; var41++) {
               int var22 = 0;

               for (int var47 = 0; var47 < var0.state_Fxx[var41].nFramesPerPacket; var47++) {
                  var22 |= Inlines.silk_LSHIFT(var0.state_Fxx[var41].LBRR_flags[var47], var47);
               }

               var0.state_Fxx[var41].LBRR_flag = (byte)(var22 > 0 ? 1 : 0);
               if (var22 != 0 && var0.state_Fxx[var41].nFramesPerPacket > 1) {
                  var4.enc_icdf(var22 - 1, SilkTables.silk_LBRR_flags_iCDF_ptr[var0.state_Fxx[var41].nFramesPerPacket - 2], 8);
               }
            }

            for (int var48 = 0; var48 < var0.state_Fxx[0].nFramesPerPacket; var48++) {
               for (int var42 = 0; var42 < var1.nChannelsInternal; var42++) {
                  if (var0.state_Fxx[var42].LBRR_flags[var48] != 0) {
                     if (var1.nChannelsInternal == 2 && var42 == 0) {
                        Stereo.silk_stereo_encode_pred(var4, var0.sStereo.predIx[var48]);
                        if (var0.state_Fxx[1].LBRR_flags[var48] == 0) {
                           Stereo.silk_stereo_encode_mid_only(var4, var0.sStereo.mid_only_flags[var48]);
                        }
                     }

                     byte var31;
                     if (var48 > 0 && var0.state_Fxx[var42].LBRR_flags[var48 - 1] != 0) {
                        var31 = 2;
                     } else {
                        var31 = 0;
                     }

                     EncodeIndices.silk_encode_indices(var0.state_Fxx[var42], var4, var48, 1, var31);
                     EncodePulses.silk_encode_pulses(
                        var4,
                        var0.state_Fxx[var42].indices_LBRR[var48].signalType,
                        var0.state_Fxx[var42].indices_LBRR[var48].quantOffsetType,
                        var0.state_Fxx[var42].pulses_LBRR[var48],
                        var0.state_Fxx[var42].frame_length
                     );
                  }
               }
            }

            for (int var43 = 0; var43 < var1.nChannelsInternal; var43++) {
               Arrays.MemSet(var0.state_Fxx[var43].LBRR_flags, 0, 3);
            }

            var0.nBitsUsedLBRR = var4.tell();
         }

         HPVariableCutoff.silk_HP_variable_cutoff(var0.state_Fxx);
         int var10 = Inlines.silk_DIV32_16(Inlines.silk_MUL(var1.bitRate, var1.payloadSize_ms), 1000);
         if (var6 == 0) {
            var10 -= var0.nBitsUsedLBRR;
         }

         var10 = Inlines.silk_DIV32_16(var10, var0.state_Fxx[0].nFramesPerPacket);
         if (var1.payloadSize_ms == 10) {
            var20 = Inlines.silk_SMULBB(var10, 100);
         } else {
            var20 = Inlines.silk_SMULBB(var10, 50);
         }

         var20 -= Inlines.silk_DIV32_16(Inlines.silk_MUL(var0.nBitsExceeded, 1000), 500);
         if (var6 == 0 && var0.state_Fxx[0].nFramesEncoded > 0) {
            int var62 = var4.tell() - var0.nBitsUsedLBRR - var10 * var0.state_Fxx[0].nFramesEncoded;
            var20 -= Inlines.silk_DIV32_16(Inlines.silk_MUL(var62, 1000), 500);
         }

         var20 = Inlines.silk_LIMIT(var20, var1.bitRate, 5000);
         if (var1.nChannelsInternal == 2) {
            BoxedValueByte var63 = new BoxedValueByte(var0.sStereo.mid_only_flags[var0.state_Fxx[0].nFramesEncoded]);
            Stereo.silk_stereo_LR_to_MS(
               var0.sStereo,
               var0.state_Fxx[0].inputBuf,
               2,
               var0.state_Fxx[1].inputBuf,
               2,
               var0.sStereo.predIx[var0.state_Fxx[0].nFramesEncoded],
               var63,
               var24,
               var20,
               var0.state_Fxx[0].speech_activity_Q8,
               var1.toMono,
               var0.state_Fxx[0].fs_kHz,
               var0.state_Fxx[0].frame_length
            );
            var0.sStereo.mid_only_flags[var0.state_Fxx[0].nFramesEncoded] = var63.Val;
            if (var63.Val == 0) {
               if (var0.prev_decode_only_middle == 1) {
                  var0.state_Fxx[1].sShape.Reset();
                  var0.state_Fxx[1].sPrefilt.Reset();
                  var0.state_Fxx[1].sNSQ.Reset();
                  Arrays.MemSet(var0.state_Fxx[1].prev_NLSFq_Q15, (short)0, 16);
                  Arrays.MemSet(var0.state_Fxx[1].sLP.In_LP_State, 0, 2);
                  var0.state_Fxx[1].prevLag = 100;
                  var0.state_Fxx[1].sNSQ.lagPrev = 100;
                  var0.state_Fxx[1].sShape.LastGainIndex = 10;
                  var0.state_Fxx[1].prevSignalType = 0;
                  var0.state_Fxx[1].sNSQ.prev_gain_Q16 = 65536;
                  var0.state_Fxx[1].first_frame_after_reset = 1;
               }

               var0.state_Fxx[1].silk_encode_do_VAD();
            } else {
               var0.state_Fxx[1].VAD_flags[var0.state_Fxx[0].nFramesEncoded] = 0;
            }

            if (var6 == 0) {
               Stereo.silk_stereo_encode_pred(var4, var0.sStereo.predIx[var0.state_Fxx[0].nFramesEncoded]);
               if (var0.state_Fxx[1].VAD_flags[var0.state_Fxx[0].nFramesEncoded] == 0) {
                  Stereo.silk_stereo_encode_mid_only(var4, var0.sStereo.mid_only_flags[var0.state_Fxx[0].nFramesEncoded]);
               }
            }
         } else {
            System.arraycopy(var0.sStereo.sMid, 0, var0.state_Fxx[0].inputBuf, 0, 2);
            System.arraycopy(var0.state_Fxx[0].inputBuf, var0.state_Fxx[0].frame_length, var0.sStereo.sMid, 0, 2);
         }

         var0.state_Fxx[0].silk_encode_do_VAD();

         for (int var44 = 0; var44 < var1.nChannelsInternal; var44++) {
            int var64 = var1.maxBits;
            if (var28 == 2 && var27 == 0) {
               var64 = var64 * 3 / 5;
            } else if (var28 == 3) {
               if (var27 == 0) {
                  var64 = var64 * 2 / 5;
               } else if (var27 == 1) {
                  var64 = var64 * 3 / 4;
               }
            }

            int var65 = var1.useCBR != 0 && var27 == var28 - 1 ? 1 : 0;
            int var21;
            if (var1.nChannelsInternal == 1) {
               var21 = var20;
            } else {
               var21 = var24[var44];
               if (var44 == 0 && var24[1] > 0) {
                  var65 = 0;
                  var64 -= var1.maxBits / (var28 * 2);
               }
            }

            if (var21 > 0) {
               var0.state_Fxx[var44].silk_control_SNR(var21);
               byte var32;
               if (var0.state_Fxx[0].nFramesEncoded - var44 <= 0) {
                  var32 = 0;
               } else if (var44 > 0 && var0.prev_decode_only_middle != 0) {
                  var32 = 1;
               } else {
                  var32 = 2;
               }

               var7 += var0.state_Fxx[var44].silk_encode_frame(var5, var4, var32, var64, var65);
               Inlines.OpusAssert(var7 == SilkError.SILK_NO_ERROR);
            }

            var0.state_Fxx[var44].controlled_since_last_payload = 0;
            var0.state_Fxx[var44].inputBufIx = 0;
            var0.state_Fxx[var44].nFramesEncoded++;
         }

         var0.prev_decode_only_middle = var0.sStereo.mid_only_flags[var0.state_Fxx[0].nFramesEncoded - 1];
         if (var5.Val > 0 && var0.state_Fxx[0].nFramesEncoded == var0.state_Fxx[0].nFramesPerPacket) {
            int var11 = 0;

            for (int var45 = 0; var45 < var1.nChannelsInternal; var45++) {
               for (int var49 = 0; var49 < var0.state_Fxx[var45].nFramesPerPacket; var49++) {
                  var11 = Inlines.silk_LSHIFT(var11, 1);
                  var11 |= var0.state_Fxx[var45].VAD_flags[var49];
               }

               var11 = Inlines.silk_LSHIFT(var11, 1);
               var11 |= var0.state_Fxx[var45].LBRR_flag;
            }

            if (var6 == 0) {
               var4.enc_patch_initial_bits(var11, (var0.state_Fxx[0].nFramesPerPacket + 1) * var1.nChannelsInternal);
            }

            if (var0.state_Fxx[0].inDTX != 0 && (var1.nChannelsInternal == 1 || var0.state_Fxx[1].inDTX != 0)) {
               var5.Val = 0;
            }

            var0.nBitsExceeded = var0.nBitsExceeded + var5.Val * 8;
            var0.nBitsExceeded = var0.nBitsExceeded - Inlines.silk_DIV32_16(Inlines.silk_MUL(var1.bitRate, var1.payloadSize_ms), 1000);
            var0.nBitsExceeded = Inlines.silk_LIMIT(var0.nBitsExceeded, 0, 10000);
            int var19 = Inlines.silk_SMLAWB(13, 3188, var0.timeSinceSwitchAllowed_ms);
            if (var0.state_Fxx[0].speech_activity_Q8 < var19) {
               var0.allowBandwidthSwitch = 1;
               var0.timeSinceSwitchAllowed_ms = 0;
            } else {
               var0.allowBandwidthSwitch = 0;
               var0.timeSinceSwitchAllowed_ms = var0.timeSinceSwitchAllowed_ms + var1.payloadSize_ms;
            }
         }

         if (var3 == 0) {
            break;
         }

         var27++;
      }

      var0.nPrevChannelsInternal = var1.nChannelsInternal;
      var1.allowBandwidthSwitch = var0.allowBandwidthSwitch;
      var1.inWBmodeWithoutVariableLP = var0.state_Fxx[0].fs_kHz == 16 && var0.state_Fxx[0].sLP.mode == 0 ? 1 : 0;
      var1.internalSampleRate = Inlines.silk_SMULBB(var0.state_Fxx[0].fs_kHz, 1000);
      var1.stereoWidth_Q14 = var1.toMono != 0 ? 0 : var0.sStereo.smth_width_Q14;
      if (var6 != 0) {
         var1.payloadSize_ms = var12;
         var1.complexity = var13;

         for (int var46 = 0; var46 < var1.nChannelsInternal; var46++) {
            var0.state_Fxx[var46].controlled_since_last_payload = 0;
            var0.state_Fxx[var46].prefillFlag = 0;
         }
      }

      return var7;
   }
}
