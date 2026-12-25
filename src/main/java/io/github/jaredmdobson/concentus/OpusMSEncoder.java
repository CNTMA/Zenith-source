package io.github.jaredmdobson.concentus;

public class OpusMSEncoder {
   final ChannelLayout layout = new ChannelLayout();
   int lfe_stream = 0;
   OpusApplication application = OpusApplication.OPUS_APPLICATION_AUDIO;
   OpusFramesize variable_duration = OpusFramesize.OPUS_FRAMESIZE_UNKNOWN;
   int surround = 0;
   int bitrate_bps = 0;
   final float[] subframe_mem = new float[3];
   OpusEncoder[] encoders = null;
   int[] window_mem = null;
   int[] preemph_mem = null;
   private static final int[] diff_table = new int[]{512, 300, 165, 87, 45, 23, 11, 6, 3, 0, 0, 0, 0, 0, 0, 0, 0};
   private final int MS_FRAME_TMP = 3832;

   private OpusMSEncoder(int var1, int var2) {
      if (var1 >= 1 && var2 <= var1 && var2 >= 0) {
         this.encoders = new OpusEncoder[var1];

         for (int var3 = 0; var3 < var1; var3++) {
            this.encoders[var3] = new OpusEncoder();
         }

         int var4 = var2 * 2 + (var1 - var2);
         this.window_mem = new int[var4 * 120];
         this.preemph_mem = new int[var4];
      } else {
         throw new IllegalArgumentException("Invalid channel count in MS encoder");
      }
   }

   public void resetState() {
      this.subframe_mem[0] = this.subframe_mem[1] = this.subframe_mem[2] = 0.0F;
      if (this.surround != 0) {
         Arrays.MemSet(this.preemph_mem, 0, this.layout.nb_channels);
         Arrays.MemSet(this.window_mem, 0, this.layout.nb_channels * 120);
      }

      int var2 = 0;

      for (int var1 = 0; var1 < this.layout.nb_streams; var1++) {
         OpusEncoder var3 = this.encoders[var2++];
         var3.resetState();
      }
   }

   static int validate_encoder_layout(ChannelLayout var0) {
      for (int var1 = 0; var1 < var0.nb_streams; var1++) {
         if (var1 < var0.nb_coupled_streams) {
            if (OpusMultistream.get_left_channel(var0, var1, -1) == -1) {
               return 0;
            }

            if (OpusMultistream.get_right_channel(var0, var1, -1) == -1) {
               return 0;
            }
         } else if (OpusMultistream.get_mono_channel(var0, var1, -1) == -1) {
            return 0;
         }
      }

      return 1;
   }

   static void channel_pos(int var0, int[] var1) {
      if (var0 == 4) {
         var1[0] = 1;
         var1[1] = 3;
         var1[2] = 1;
         var1[3] = 3;
      } else if (var0 == 3 || var0 == 5 || var0 == 6) {
         var1[0] = 1;
         var1[1] = 2;
         var1[2] = 3;
         var1[3] = 1;
         var1[4] = 3;
         var1[5] = 0;
      } else if (var0 == 7) {
         var1[0] = 1;
         var1[1] = 2;
         var1[2] = 3;
         var1[3] = 1;
         var1[4] = 3;
         var1[5] = 2;
         var1[6] = 0;
      } else if (var0 == 8) {
         var1[0] = 1;
         var1[1] = 2;
         var1[2] = 3;
         var1[3] = 1;
         var1[4] = 3;
         var1[5] = 1;
         var1[6] = 3;
         var1[7] = 0;
      }
   }

   static int logSum(int var0, int var1) {
      int var2;
      int var3;
      if (var0 > var1) {
         var2 = var0;
         var3 = Inlines.SUB32(Inlines.EXTEND32(var0), Inlines.EXTEND32(var1));
      } else {
         var2 = var1;
         var3 = Inlines.SUB32(Inlines.EXTEND32(var1), Inlines.EXTEND32(var0));
      }

      if (var3 >= 8192) {
         return var2;
      }

      int var5 = Inlines.SHR32(var3, 9);
      int var4 = Inlines.SHL16(var3 - Inlines.SHL16(var5, 9), 6);
      return var2 + diff_table[var5] + Inlines.MULT16_16_Q15(var4, Inlines.SUB16(diff_table[var5 + 1], diff_table[var5]));
   }

   static void surround_analysis(CeltMode var0, short[] var1, int var2, int[] var3, int[] var4, int[] var5, int var6, int var7, int var8, int var9) {
      int[] var13 = new int[]{0, 0, 0, 0, 0, 0, 0, 0};
      int[][] var17 = Arrays.InitTwoDimensionalArrayInt(1, 21);
      int[][] var18 = Arrays.InitTwoDimensionalArrayInt(3, 21);
      int var14 = CeltCommon.resampling_factor(var9);
      int var15 = var6 * var14;
      int var12 = 0;

      while (var12 < var0.maxLM && var0.shortMdctSize << var12 != var15) {
         var12++;
      }

      int[] var19 = new int[var15 + var7];
      short[] var20 = new short[var6];
      int[][] var21 = Arrays.InitTwoDimensionalArrayInt(1, var15);
      channel_pos(var8, var13);

      for (int var10 = 0; var10 < 3; var10++) {
         for (int var11 = 0; var11 < 21; var11++) {
            var18[var10][var11] = -28672;
         }
      }

      for (int var24 = 0; var24 < var8; var24++) {
         System.arraycopy(var4, var24 * var7, var19, 0, var7);
         opus_copy_channel_in_short(var20, 0, 1, var1, var2, var8, var24, var6);
         BoxedValueInt var22 = new BoxedValueInt(var5[var24]);
         CeltCommon.celt_preemphasis(var20, var19, var7, var15, 1, var14, var0.preemph, var22, 0);
         var5[var24] = var22.Val;
         MDCT.clt_mdct_forward(var0.mdct, var19, 0, var21[0], 0, var0.window, var7, var0.maxLM - var12, 1);
         if (var14 != 1) {
            int var23 = var6;

            int var27;
            for (var27 = 0; var27 < var23; var27++) {
               var21[0][var27] = var21[0][var27] * var14;
            }

            while (var27 < var15) {
               var21[0][var27] = 0;
               var27++;
            }
         }

         Bands.compute_band_energies(var0, var21, var17, 21, 1, var12);
         QuantizeBands.amp2Log2(var0, 21, 21, var17[0], var3, 21 * var24, 1);

         for (int var28 = 1; var28 < 21; var28++) {
            var3[21 * var24 + var28] = Inlines.MAX16(var3[21 * var24 + var28], var3[21 * var24 + var28 - 1] - 1024);
         }

         for (int var29 = 19; var29 >= 0; var29--) {
            var3[21 * var24 + var29] = Inlines.MAX16(var3[21 * var24 + var29], var3[21 * var24 + var29 + 1] - 2048);
         }

         if (var13[var24] == 1) {
            for (int var32 = 0; var32 < 21; var32++) {
               var18[0][var32] = logSum(var18[0][var32], var3[21 * var24 + var32]);
            }
         } else if (var13[var24] == 3) {
            for (int var31 = 0; var31 < 21; var31++) {
               var18[2][var31] = logSum(var18[2][var31], var3[21 * var24 + var31]);
            }
         } else if (var13[var24] == 2) {
            for (int var30 = 0; var30 < 21; var30++) {
               var18[0][var30] = logSum(var18[0][var30], var3[21 * var24 + var30] - 512);
               var18[2][var30] = logSum(var18[2][var30], var3[21 * var24 + var30] - 512);
            }
         }

         System.arraycopy(var19, var15, var4, var24 * var7, var7);
      }

      for (int var33 = 0; var33 < 21; var33++) {
         var18[1][var33] = Inlines.MIN32(var18[0][var33], var18[2][var33]);
      }

      int var16 = Inlines.HALF16(Inlines.celt_log2(32768 / (var8 - 1)));

      for (int var25 = 0; var25 < 3; var25++) {
         for (int var34 = 0; var34 < 21; var34++) {
            var18[var25][var34] = var18[var25][var34] + var16;
         }
      }

      for (int var26 = 0; var26 < var8; var26++) {
         if (var13[var26] != 0) {
            int[] var37 = var18[var13[var26] - 1];

            for (int var36 = 0; var36 < 21; var36++) {
               var3[21 * var26 + var36] = var3[21 * var26 + var36] - var37[var36];
            }
         } else {
            for (int var35 = 0; var35 < 21; var35++) {
               var3[21 * var26 + var35] = 0;
            }
         }
      }
   }

   int opus_multistream_encoder_init(int var1, int var2, int var3, int var4, short[] var5, OpusApplication var6, int var7) {
      if (var2 <= 255 && var2 >= 1 && var4 <= var3 && var3 >= 1 && var4 >= 0 && var3 <= 255 - var4) {
         this.layout.nb_channels = var2;
         this.layout.nb_streams = var3;
         this.layout.nb_coupled_streams = var4;
         this.subframe_mem[0] = this.subframe_mem[1] = this.subframe_mem[2] = 0.0F;
         if (var7 == 0) {
            this.lfe_stream = -1;
         }

         this.bitrate_bps = -1000;
         this.application = var6;
         this.variable_duration = OpusFramesize.OPUS_FRAMESIZE_ARG;

         for (int var8 = 0; var8 < this.layout.nb_channels; var8++) {
            this.layout.mapping[var8] = var5[var8];
         }

         if (OpusMultistream.validate_layout(this.layout) != 0 && validate_encoder_layout(this.layout) != 0) {
            int var10 = 0;

            int var11;
            for (var11 = 0; var11 < this.layout.nb_coupled_streams; var11++) {
               int var9 = this.encoders[var10].opus_init_encoder(var1, 2, var6);
               if (var9 != OpusError.OPUS_OK) {
                  return var9;
               }

               if (var11 == this.lfe_stream) {
                  this.encoders[var10].setIsLFE(true);
               }

               var10++;
            }

            while (var11 < this.layout.nb_streams) {
               int var12 = this.encoders[var10].opus_init_encoder(var1, 1, var6);
               if (var11 == this.lfe_stream) {
                  this.encoders[var10].setIsLFE(true);
               }

               if (var12 != OpusError.OPUS_OK) {
                  return var12;
               }

               var10++;
               var11++;
            }

            if (var7 != 0) {
               Arrays.MemSet(this.preemph_mem, 0, var2);
               Arrays.MemSet(this.window_mem, 0, var2 * 120);
            }

            this.surround = var7;
            return OpusError.OPUS_OK;
         } else {
            return OpusError.OPUS_BAD_ARG;
         }
      } else {
         return OpusError.OPUS_BAD_ARG;
      }
   }

   int opus_multistream_surround_encoder_init(int var1, int var2, int var3, BoxedValueInt var4, BoxedValueInt var5, short[] var6, OpusApplication var7) {
      var4.Val = 0;
      var5.Val = 0;
      if (var2 <= 255 && var2 >= 1) {
         this.lfe_stream = -1;
         if (var3 == 0) {
            if (var2 == 1) {
               var4.Val = 1;
               var5.Val = 0;
               var6[0] = 0;
            } else {
               if (var2 != 2) {
                  return OpusError.OPUS_UNIMPLEMENTED;
               }

               var4.Val = 1;
               var5.Val = 1;
               var6[0] = 0;
               var6[1] = 1;
            }
         } else if (var3 == 1 && var2 <= 8 && var2 >= 1) {
            var4.Val = VorbisLayout.vorbis_mappings[var2 - 1].nb_streams;
            var5.Val = VorbisLayout.vorbis_mappings[var2 - 1].nb_coupled_streams;

            for (int var9 = 0; var9 < var2; var9++) {
               var6[var9] = VorbisLayout.vorbis_mappings[var2 - 1].mapping[var9];
            }

            if (var2 >= 6) {
               this.lfe_stream = var4.Val - 1;
            }
         } else {
            if (var3 != 255) {
               return OpusError.OPUS_UNIMPLEMENTED;
            }

            var4.Val = var2;
            var5.Val = 0;

            for (byte var8 = 0; var8 < var2; var8++) {
               var6[var8] = var8;
            }
         }

         return this.opus_multistream_encoder_init(var1, var2, var4.Val, var5.Val, var6, var7, var2 > 2 && var3 == 1 ? 1 : 0);
      } else {
         return OpusError.OPUS_BAD_ARG;
      }
   }

   public static OpusMSEncoder Create(int var0, int var1, int var2, int var3, short[] var4, OpusApplication var5) throws OpusException {
      if (var1 <= 255 && var1 >= 1 && var3 <= var2 && var2 >= 1 && var3 >= 0 && var2 <= 255 - var3) {
         OpusMSEncoder var7 = new OpusMSEncoder(var2, var3);
         int var6 = var7.opus_multistream_encoder_init(var0, var1, var2, var3, var4, var5, 0);
         if (var6 == OpusError.OPUS_OK) {
            return var7;
         } else if (var6 == OpusError.OPUS_BAD_ARG) {
            throw new IllegalArgumentException("OPUS_BAD_ARG when creating MS encoder");
         } else {
            throw new OpusException("Could not create MS encoder", var6);
         }
      } else {
         throw new IllegalArgumentException("Invalid channel / stream configuration");
      }
   }

   static void GetStreamCount(int var0, int var1, BoxedValueInt var2, BoxedValueInt var3) {
      if (var1 == 0) {
         if (var0 == 1) {
            var2.Val = 1;
            var3.Val = 0;
         } else {
            if (var0 != 2) {
               throw new IllegalArgumentException("More than 2 channels requires custom mappings");
            }

            var2.Val = 1;
            var3.Val = 1;
         }
      } else if (var1 == 1 && var0 <= 8 && var0 >= 1) {
         var2.Val = VorbisLayout.vorbis_mappings[var0 - 1].nb_streams;
         var3.Val = VorbisLayout.vorbis_mappings[var0 - 1].nb_coupled_streams;
      } else {
         if (var1 != 255) {
            throw new IllegalArgumentException("Invalid mapping family");
         }

         var2.Val = var0;
         var3.Val = 0;
      }
   }

   public static OpusMSEncoder CreateSurround(int var0, int var1, int var2, BoxedValueInt var3, BoxedValueInt var4, short[] var5, OpusApplication var6) throws OpusException {
      if (var1 <= 255 && var1 >= 1 && var6 != OpusApplication.OPUS_APPLICATION_UNIMPLEMENTED) {
         BoxedValueInt var9 = new BoxedValueInt(0);
         BoxedValueInt var10 = new BoxedValueInt(0);
         GetStreamCount(var1, var2, var9, var10);
         OpusMSEncoder var8 = new OpusMSEncoder(var9.Val, var10.Val);
         int var7 = var8.opus_multistream_surround_encoder_init(var0, var1, var2, var3, var4, var5, var6);
         if (var7 == OpusError.OPUS_OK) {
            return var8;
         } else if (var7 == OpusError.OPUS_BAD_ARG) {
            throw new IllegalArgumentException("Bad argument passed to CreateSurround");
         } else {
            throw new OpusException("Could not create multistream encoder", var7);
         }
      } else {
         throw new IllegalArgumentException("Invalid channel count or application");
      }
   }

   int surround_rate_allocation(int[] var1, int var2) {
      int var11 = 0;
      OpusEncoder var6 = this.encoders[0];
      int var5 = var6.getSampleRate();
      int var7;
      if (this.bitrate_bps > this.layout.nb_channels * 40000) {
         var7 = 20000;
      } else {
         var7 = this.bitrate_bps / this.layout.nb_channels / 2;
      }

      var7 += 60 * (var5 / var2 - 50);
      int var8 = 3500 + 60 * (var5 / var2 - 50);
      short var9 = 512;
      byte var10 = 32;
      int var4;
      if (this.bitrate_bps == -1000) {
         var4 = var5 + 60 * var5 / var2;
      } else if (this.bitrate_bps == -1) {
         var4 = 300000;
      } else {
         int var12 = this.lfe_stream != -1 ? 1 : 0;
         int var14 = this.layout.nb_coupled_streams;
         int var13 = this.layout.nb_streams - var14 - var12;
         int var15 = (var13 << 8) + var9 * var14 + var12 * var10;
         var4 = 256 * (this.bitrate_bps - var8 * var12 - var7 * (var14 + var13)) / var15;
      }

      for (int var3 = 0; var3 < this.layout.nb_streams; var3++) {
         if (var3 < this.layout.nb_coupled_streams) {
            var1[var3] = var7 + (var4 * var9 >> 8);
         } else if (var3 != this.lfe_stream) {
            var1[var3] = var7 + var4;
         } else {
            var1[var3] = var8 + (var4 * var10 >> 8);
         }

         var1[var3] = Inlines.IMAX(var1[var3], 500);
         var11 += var1[var3];
      }

      return var11;
   }

   int opus_multistream_encode_native(short[] var1, int var2, int var3, byte[] var4, int var5, int var6, int var7, int var8) {
      byte[] var15 = new byte[3832];
      OpusRepacketizer var16 = new OpusRepacketizer();
      int[] var19 = new int[256];
      int[] var20 = new int[42];
      int[] var21 = null;
      int[] var22 = null;
      if (this.surround != 0) {
         var22 = this.preemph_mem;
         var21 = this.window_mem;
      }

      int var11 = 0;
      int var9 = this.encoders[var11].getSampleRate();
      boolean var17 = this.encoders[var11].getUseVBR();
      CeltMode var18 = this.encoders[var11].GetCeltMode();
      int var27 = this.layout.nb_streams + this.layout.nb_coupled_streams;
      int var26 = this.encoders[var11].getLookahead();
      var26 -= var9 / 400;
      int var23 = CodecHelpers.compute_frame_size(
         var1, var2, var3, this.variable_duration, var27, var9, this.bitrate_bps, var26, this.subframe_mem, this.encoders[var11].analysis.enabled
      );
      if (400 * var23 < var9) {
         return OpusError.OPUS_BAD_ARG;
      }

      if (400 * var23 != var9 && 200 * var23 != var9 && 100 * var23 != var9 && 50 * var23 != var9 && 25 * var23 != var9 && 50 * var23 != 3 * var9) {
         return OpusError.OPUS_BAD_ARG;
      }

      int var25 = this.layout.nb_streams * 2 - 1;
      if (var6 < var25) {
         return OpusError.OPUS_BUFFER_TOO_SMALL;
      }

      short[] var13 = new short[2 * var23];
      int[] var14 = new int[21 * this.layout.nb_channels];
      if (this.surround != 0) {
         surround_analysis(var18, var1, var2, var14, var21, var22, var23, 120, this.layout.nb_channels, var9);
      }

      int var24 = this.surround_rate_allocation(var19, var23);
      if (!var17) {
         if (this.bitrate_bps == -1000) {
            var6 = Inlines.IMIN(var6, 3 * var24 / (24 * var9 / var23));
         } else if (this.bitrate_bps != -1) {
            var6 = Inlines.IMIN(var6, Inlines.IMAX(var25, 3 * this.bitrate_bps / (24 * var9 / var23)));
         }
      }

      for (int var10 = 0; var10 < this.layout.nb_streams; var10++) {
         OpusEncoder var37 = this.encoders[var11];
         var11++;
         var37.setBitrate(var19[var10]);
         if (this.surround != 0) {
            var27 = this.bitrate_bps;
            if (var23 * 50 < var9) {
               var27 -= 60 * (var9 / var23 - 50) * this.layout.nb_channels;
            }

            if (var27 > 10000 * this.layout.nb_channels) {
               var37.setBandwidth(OpusBandwidth.OPUS_BANDWIDTH_FULLBAND);
            } else if (var27 > 7000 * this.layout.nb_channels) {
               var37.setBandwidth(OpusBandwidth.OPUS_BANDWIDTH_SUPERWIDEBAND);
            } else if (var27 > 5000 * this.layout.nb_channels) {
               var37.setBandwidth(OpusBandwidth.OPUS_BANDWIDTH_WIDEBAND);
            } else {
               var37.setBandwidth(OpusBandwidth.OPUS_BANDWIDTH_NARROWBAND);
            }

            if (var10 < this.layout.nb_coupled_streams) {
               var37.setForceMode(OpusMode.MODE_CELT_ONLY);
               var37.setForceChannels(2);
            }
         }
      }

      var11 = 0;
      int var12 = 0;

      for (int var34 = 0; var34 < this.layout.nb_streams; var34++) {
         var16.Reset();
         OpusEncoder var38 = this.encoders[var11];
         int var29;
         int var30;
         if (var34 < this.layout.nb_coupled_streams) {
            int var45 = OpusMultistream.get_left_channel(this.layout, var34, -1);
            int var33 = OpusMultistream.get_right_channel(this.layout, var34, -1);
            opus_copy_channel_in_short(var13, 0, 2, var1, var2, this.layout.nb_channels, var45, var23);
            opus_copy_channel_in_short(var13, 1, 2, var1, var2, this.layout.nb_channels, var33, var23);
            var11++;
            if (this.surround != 0) {
               for (int var44 = 0; var44 < 21; var44++) {
                  var20[var44] = var14[21 * var45 + var44];
                  var20[21 + var44] = var14[21 * var33 + var44];
               }
            }

            var29 = var45;
            var30 = var33;
         } else {
            int var32 = OpusMultistream.get_mono_channel(this.layout, var34, -1);
            opus_copy_channel_in_short(var13, 0, 1, var1, var2, this.layout.nb_channels, var32, var23);
            var11++;
            if (this.surround != 0) {
               for (int var31 = 0; var31 < 21; var31++) {
                  var20[var31] = var14[21 * var32 + var31];
               }
            }

            var29 = var32;
            var30 = -1;
         }

         if (this.surround != 0) {
            var38.SetEnergyMask(var20);
         }

         int var28 = var6 - var12;
         var28 -= Inlines.IMAX(0, 2 * (this.layout.nb_streams - var34 - 1) - 1);
         var28 = Inlines.IMIN(var28, 3832);
         if (var34 != this.layout.nb_streams - 1) {
            var28 -= var28 > 253 ? 2 : 1;
         }

         if (!var17 && var34 == this.layout.nb_streams - 1) {
            var38.setBitrate(var28 * (8 * var9 / var23));
         }

         var27 = var38.opus_encode_native(var13, 0, var23, var15, 0, var28, var7, var1, var2, var3, var29, var30, this.layout.nb_channels, var8);
         if (var27 < 0) {
            return var27;
         }

         var16.addPacket(var15, 0, var27);
         var27 = var16.opus_repacketizer_out_range_impl(
            0,
            var16.getNumFrames(),
            var4,
            var5,
            var6 - var12,
            var34 != this.layout.nb_streams - 1 ? 1 : 0,
            !var17 && var34 == this.layout.nb_streams - 1 ? 1 : 0
         );
         var5 += var27;
         var12 += var27;
      }

      return var12;
   }

   static void opus_copy_channel_in_short(short[] var0, int var1, int var2, short[] var3, int var4, int var5, int var6, int var7) {
      for (int var8 = 0; var8 < var7; var8++) {
         var0[var1 + var8 * var2] = var3[var8 * var5 + var6 + var4];
      }
   }

   public int encodeMultistream(short[] var1, int var2, int var3, byte[] var4, int var5, int var6) {
      return this.opus_multistream_encode_native(var1, var2, var3, var4, var5, var6, 16, 0);
   }

   public int getBitrate() {
      int var2 = 0;
      int var3 = 0;

      for (int var1 = 0; var1 < this.layout.nb_streams; var1++) {
         OpusEncoder var4 = this.encoders[var3++];
         var2 += var4.getBitrate();
      }

      return var2;
   }

   public void setBitrate(int var1) {
      if (var1 < 0 && var1 != -1000 && var1 != -1) {
         throw new IllegalArgumentException("Invalid bitrate");
      }

      this.bitrate_bps = var1;
   }

   public OpusApplication getApplication() {
      return this.encoders[0].getApplication();
   }

   public void setApplication(OpusApplication var1) {
      for (int var2 = 0; var2 < this.layout.nb_streams; var2++) {
         this.encoders[var2].setApplication(var1);
      }
   }

   public int getForceChannels() {
      return this.encoders[0].getForceChannels();
   }

   public void setForceChannels(int var1) {
      for (int var2 = 0; var2 < this.layout.nb_streams; var2++) {
         this.encoders[var2].setForceChannels(var1);
      }
   }

   public OpusBandwidth getMaxBandwidth() {
      return this.encoders[0].getMaxBandwidth();
   }

   public void setMaxBandwidth(OpusBandwidth var1) {
      for (int var2 = 0; var2 < this.layout.nb_streams; var2++) {
         this.encoders[var2].setMaxBandwidth(var1);
      }
   }

   public OpusBandwidth getBandwidth() {
      return this.encoders[0].getBandwidth();
   }

   public void setBandwidth(OpusBandwidth var1) {
      for (int var2 = 0; var2 < this.layout.nb_streams; var2++) {
         this.encoders[var2].setBandwidth(var1);
      }
   }

   public boolean getUseDTX() {
      return this.encoders[0].getUseDTX();
   }

   public void setUseDTX(boolean var1) {
      for (int var2 = 0; var2 < this.layout.nb_streams; var2++) {
         this.encoders[var2].setUseDTX(var1);
      }
   }

   public int getComplexity() {
      return this.encoders[0].getComplexity();
   }

   public void setComplexity(int var1) {
      for (int var2 = 0; var2 < this.layout.nb_streams; var2++) {
         this.encoders[var2].setComplexity(var1);
      }
   }

   public OpusMode getForceMode() {
      return this.encoders[0].getForceMode();
   }

   public void setForceMode(OpusMode var1) {
      for (int var2 = 0; var2 < this.layout.nb_streams; var2++) {
         this.encoders[var2].setForceMode(var1);
      }
   }

   public boolean getUseInbandFEC() {
      return this.encoders[0].getUseInbandFEC();
   }

   public void setUseInbandFEC(boolean var1) {
      for (int var2 = 0; var2 < this.layout.nb_streams; var2++) {
         this.encoders[var2].setUseInbandFEC(var1);
      }
   }

   public int getPacketLossPercent() {
      return this.encoders[0].getPacketLossPercent();
   }

   public void setPacketLossPercent(int var1) {
      for (int var2 = 0; var2 < this.layout.nb_streams; var2++) {
         this.encoders[var2].setPacketLossPercent(var1);
      }
   }

   public boolean getUseVBR() {
      return this.encoders[0].getUseVBR();
   }

   public void setUseVBR(boolean var1) {
      for (int var2 = 0; var2 < this.layout.nb_streams; var2++) {
         this.encoders[var2].setUseVBR(var1);
      }
   }

   public boolean getUseConstrainedVBR() {
      return this.encoders[0].getUseConstrainedVBR();
   }

   public void setUseConstrainedVBR(boolean var1) {
      for (int var2 = 0; var2 < this.layout.nb_streams; var2++) {
         this.encoders[var2].setUseConstrainedVBR(var1);
      }
   }

   public OpusSignal getSignalType() {
      return this.encoders[0].getSignalType();
   }

   public void setSignalType(OpusSignal var1) {
      for (int var2 = 0; var2 < this.layout.nb_streams; var2++) {
         this.encoders[var2].setSignalType(var1);
      }
   }

   public int getLookahead() {
      return this.encoders[0].getLookahead();
   }

   public int getSampleRate() {
      return this.encoders[0].getSampleRate();
   }

   public int getFinalRange() {
      int var2 = 0;
      int var3 = 0;

      for (int var1 = 0; var1 < this.layout.nb_streams; var1++) {
         var2 ^= this.encoders[var3++].getFinalRange();
      }

      return var2;
   }

   public int getLSBDepth() {
      return this.encoders[0].getLSBDepth();
   }

   public void setLSBDepth(int var1) {
      for (int var2 = 0; var2 < this.layout.nb_streams; var2++) {
         this.encoders[var2].setLSBDepth(var1);
      }
   }

   public boolean getPredictionDisabled() {
      return this.encoders[0].getPredictionDisabled();
   }

   public void setPredictionDisabled(boolean var1) {
      for (int var2 = 0; var2 < this.layout.nb_streams; var2++) {
         this.encoders[var2].setPredictionDisabled(var1);
      }
   }

   public OpusFramesize getExpertFrameDuration() {
      return this.variable_duration;
   }

   public void setExpertFrameDuration(OpusFramesize var1) {
      this.variable_duration = var1;
   }

   public OpusEncoder getMultistreamEncoderState(int var1) {
      if (var1 >= this.layout.nb_streams) {
         throw new IllegalArgumentException("Requested stream doesn't exist");
      } else {
         return this.encoders[var1];
      }
   }
}
