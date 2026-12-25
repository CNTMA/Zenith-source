package io.github.jaredmdobson.concentus;

import java.util.ArrayList;
import java.util.List;

public class OpusPacketInfo {
   public byte TOCByte;
   public List<Byte[]> Frames;
   public int PayloadOffset;

   private OpusPacketInfo(byte var1, List<Byte[]> var2, int var3) {
      this.TOCByte = var1;
      this.Frames = var2;
      this.PayloadOffset = var3;
   }

   public static OpusPacketInfo parseOpusPacket(byte[] var0, int var1, int var2) throws OpusException {
      int var3 = getNumFrames(var0, var1, var2);
      BoxedValueInt var4 = new BoxedValueInt(0);
      BoxedValueByte var5 = new BoxedValueByte((byte)0);
      byte[][] var6 = new byte[var3][];
      short[] var7 = new short[var3];
      BoxedValueInt var8 = new BoxedValueInt(0);
      int var9 = opus_packet_parse_impl(var0, var1, var2, 0, var5, var6, 0, var7, 0, var4, var8);
      if (var9 < 0) {
         throw new OpusException("An error occurred while parsing the packet", var9);
      }

      ArrayList var10 = new ArrayList();

      for (int var11 = 0; var11 < var6.length; var11++) {
         Byte[] var12 = new Byte[var6[var11].length];

         for (int var13 = 0; var13 < var12.length; var13++) {
            var12[var13] = var6[var11][var13];
         }

         var10.add(var12);
      }

      return new OpusPacketInfo(var5.Val, var10, var4.Val);
   }

   public static int getNumSamplesPerFrame(byte[] var0, int var1, int var2) {
      int var4;
      if ((var0[var1] & 128) != 0) {
         var4 = var0[var1] >> 3 & 3;
         var4 = (var2 << var4) / 400;
      } else if ((var0[var1] & 96) == 96) {
         var4 = (var0[var1] & 8) != 0 ? var2 / 50 : var2 / 100;
      } else {
         var4 = var0[var1] >> 3 & 3;
         if (var4 == 3) {
            var4 = var2 * 60 / 1000;
         } else {
            var4 = (var2 << var4) / 100;
         }
      }

      return var4;
   }

   public static OpusBandwidth getBandwidth(byte[] var0, int var1) {
      OpusBandwidth var2;
      if ((var0[var1] & 128) != 0) {
         var2 = OpusBandwidthHelpers.GetBandwidth(OpusBandwidthHelpers.GetOrdinal(OpusBandwidth.OPUS_BANDWIDTH_MEDIUMBAND) + (var0[var1] >> 5 & 3));
         if (var2 == OpusBandwidth.OPUS_BANDWIDTH_MEDIUMBAND) {
            var2 = OpusBandwidth.OPUS_BANDWIDTH_NARROWBAND;
         }
      } else if ((var0[var1] & 96) == 96) {
         var2 = (var0[var1] & 16) != 0 ? OpusBandwidth.OPUS_BANDWIDTH_FULLBAND : OpusBandwidth.OPUS_BANDWIDTH_SUPERWIDEBAND;
      } else {
         var2 = OpusBandwidthHelpers.GetBandwidth(OpusBandwidthHelpers.GetOrdinal(OpusBandwidth.OPUS_BANDWIDTH_NARROWBAND) + (var0[var1] >> 5 & 3));
      }

      return var2;
   }

   public static int getNumEncodedChannels(byte[] var0, int var1) {
      return (var0[var1] & 4) != 0 ? 2 : 1;
   }

   public static int getNumFrames(byte[] var0, int var1, int var2) {
      if (var2 < 1) {
         return OpusError.OPUS_BAD_ARG;
      } else {
         int var3 = var0[var1] & 3;
         if (var3 == 0) {
            return 1;
         } else if (var3 != 3) {
            return 2;
         } else {
            return var2 < 2 ? OpusError.OPUS_INVALID_PACKET : var0[var1 + 1] & 63;
         }
      }
   }

   public static int getNumSamples(byte[] var0, int var1, int var2, int var3) {
      int var5 = getNumFrames(var0, var1, var2);
      if (var5 < 0) {
         return var5;
      }

      int var4 = var5 * getNumSamplesPerFrame(var0, var1, var3);
      return var4 * 25 > var3 * 3 ? OpusError.OPUS_INVALID_PACKET : var4;
   }

   public static int getNumSamples(OpusDecoder var0, byte[] var1, int var2, int var3) {
      return getNumSamples(var1, var2, var3, var0.Fs);
   }

   public static OpusMode getEncoderMode(byte[] var0, int var1) {
      OpusMode var2;
      if ((var0[var1] & 128) != 0) {
         var2 = OpusMode.MODE_CELT_ONLY;
      } else if ((var0[var1] & 96) == 96) {
         var2 = OpusMode.MODE_HYBRID;
      } else {
         var2 = OpusMode.MODE_SILK_ONLY;
      }

      return var2;
   }

   static int encode_size(int var0, byte[] var1, int var2) {
      if (var0 < 252) {
         var1[var2] = (byte)(var0 & 0xFF);
         return 1;
      } else {
         int var3 = 252 + (var0 & 3);
         var1[var2] = (byte)(var3 & 0xFF);
         var1[var2 + 1] = (byte)(var0 - var3 >> 2);
         return 2;
      }
   }

   static int parse_size(byte[] var0, int var1, int var2, BoxedValueShort var3) {
      if (var2 < 1) {
         var3.Val = -1;
         return -1;
      } else if (Inlines.SignedByteToUnsignedInt(var0[var1]) < 252) {
         var3.Val = (short)Inlines.SignedByteToUnsignedInt(var0[var1]);
         return 1;
      } else if (var2 < 2) {
         var3.Val = -1;
         return -1;
      } else {
         var3.Val = (short)(4 * Inlines.SignedByteToUnsignedInt(var0[var1 + 1]) + Inlines.SignedByteToUnsignedInt(var0[var1]));
         return 2;
      }
   }

   static int opus_packet_parse_impl(
      byte[] var0, int var1, int var2, int var3, BoxedValueByte var4, byte[][] var5, int var6, short[] var7, int var8, BoxedValueInt var9, BoxedValueInt var10
   ) {
      int var19 = 0;
      int var20 = var1;
      var4.Val = 0;
      var9.Val = 0;
      var10.Val = 0;
      if (var7 == null || var2 < 0) {
         return OpusError.OPUS_BAD_ARG;
      }

      if (var2 == 0) {
         return OpusError.OPUS_INVALID_PACKET;
      }

      int var17 = getNumSamplesPerFrame(var0, var1, 48000);
      boolean var14 = false;
      int var15 = var0[var1++];
      int var18 = --var2;
      int var13;
      switch (var15 & 3) {
         case 0:
            var13 = 1;
            break;
         case 1:
            var13 = 2;
            var14 = true;
            if (var3 == 0) {
               if ((var2 & 1) != 0) {
                  return OpusError.OPUS_INVALID_PACKET;
               }

               var18 = var2 / 2;
               var7[var8] = (short)var18;
            }
            break;
         case 2:
            var13 = 2;
            BoxedValueShort var33 = new BoxedValueShort(var7[var8]);
            int var31 = parse_size(var0, var1, var2, var33);
            var7[var8] = var33.Val;
            var2 -= var31;
            if (var7[var8] < 0 || var7[var8] > var2) {
               return OpusError.OPUS_INVALID_PACKET;
            }

            var1 += var31;
            var18 = var2 - var7[var8];
            break;
         default:
            if (var2 < 1) {
               return OpusError.OPUS_INVALID_PACKET;
            }

            int var16 = Inlines.SignedByteToUnsignedInt(var0[var1++]);
            var13 = var16 & 63;
            if (var13 <= 0 || var17 * var13 > 5760) {
               return OpusError.OPUS_INVALID_PACKET;
            }

            var2--;
            int var22;
            if ((var16 & 64) != 0) {
               do {
                  if (var2 <= 0) {
                     return OpusError.OPUS_INVALID_PACKET;
                  }

                  var22 = Inlines.SignedByteToUnsignedInt(var0[var1++]);
                  var2--;
                  int var23 = var22 == 255 ? 254 : var22;
                  var2 -= var23;
                  var19 += var23;
               } while (var22 == 255);
            }

            if (var2 < 0) {
               return OpusError.OPUS_INVALID_PACKET;
            }

            var14 = (var16 & 128) == 0;
            if (!var14) {
               var18 = var2;

               for (int var11 = 0; var11 < var13 - 1; var11++) {
                  BoxedValueShort var21 = new BoxedValueShort(var7[var8 + var11]);
                  int var12 = parse_size(var0, var1, var2, var21);
                  var7[var8 + var11] = var21.Val;
                  var2 -= var12;
                  if (var7[var8 + var11] < 0 || var7[var8 + var11] > var2) {
                     return OpusError.OPUS_INVALID_PACKET;
                  }

                  var1 += var12;
                  var18 -= var12 + var7[var8 + var11];
               }

               if (var18 < 0) {
                  return OpusError.OPUS_INVALID_PACKET;
               }
            } else if (var3 == 0) {
               var18 = var2 / var13;
               if (var18 * var13 != var2) {
                  return OpusError.OPUS_INVALID_PACKET;
               }

               for (int var28 = 0; var28 < var13 - 1; var28++) {
                  var7[var8 + var28] = (short)var18;
               }
            }
      }

      if (var3 != 0) {
         BoxedValueShort var34 = new BoxedValueShort(var7[var8 + var13 - 1]);
         int var32 = parse_size(var0, var1, var2, var34);
         var7[var8 + var13 - 1] = var34.Val;
         var2 -= var32;
         if (var7[var8 + var13 - 1] < 0 || var7[var8 + var13 - 1] > var2) {
            return OpusError.OPUS_INVALID_PACKET;
         }

         var1 += var32;
         if (var14) {
            if (var7[var8 + var13 - 1] * var13 > var2) {
               return OpusError.OPUS_INVALID_PACKET;
            }

            for (int var29 = 0; var29 < var13 - 1; var29++) {
               var7[var8 + var29] = var7[var8 + var13 - 1];
            }
         } else if (var32 + var7[var8 + var13 - 1] > var18) {
            return OpusError.OPUS_INVALID_PACKET;
         }
      } else {
         if (var18 > 1275) {
            return OpusError.OPUS_INVALID_PACKET;
         }

         var7[var8 + var13 - 1] = (short)var18;
      }

      var9.Val = var1 - var20;

      for (int var30 = 0; var30 < var13; var30++) {
         if (var5 != null) {
            var5[var6 + var30] = new byte[var0.length - var1];
            System.arraycopy(var0, var1, var5[var6 + var30], 0, var0.length - var1);
         }

         var1 += var7[var8 + var30];
      }

      var10.Val = var19 + (var1 - var20);
      var4.Val = (byte)var15;
      return var13;
   }
}
