package io.github.jaredmdobson.concentus;

class Inlines {
   private static short[] sqrt_C = new short[]{23175, 11561, -3011, 1699, -664};
   private static short log2_C0 = -6793;

   static void OpusAssert(boolean var0) {
      if (!var0) {
         throw new AssertionError();
      }
   }

   static void OpusAssert(boolean var0, String var1) {
      if (!var0) {
         throw new AssertionError(var1);
      }
   }

   static long CapToUInt32(long var0) {
      return 4294967295L & (int)var0;
   }

   static long CapToUInt32(int var0) {
      return var0;
   }

   static int MULT16_16SU(int var0, int var1) {
      return (short)var0 * (var1 & 65535);
   }

   static int MULT16_32_Q16(short var0, int var1) {
      return ADD32(MULT16_16(var0, SHR(var1, 16)), SHR(MULT16_16SU(var0, var1 & 65535), 16));
   }

   static int MULT16_32_Q16(int var0, int var1) {
      return ADD32(MULT16_16(var0, SHR(var1, 16)), SHR(MULT16_16SU(var0, var1 & 65535), 16));
   }

   static int MULT16_32_P16(short var0, int var1) {
      return ADD32(MULT16_16(var0, SHR(var1, 16)), PSHR(MULT16_16SU(var0, var1 & 65535), 16));
   }

   static int MULT16_32_P16(int var0, int var1) {
      return ADD32(MULT16_16(var0, SHR(var1, 16)), PSHR(MULT16_16SU(var0, var1 & 65535), 16));
   }

   static int MULT16_32_Q15(short var0, int var1) {
      return (var0 * (var1 >> 16) << 1) + (var0 * (var1 & 65535) >> 15);
   }

   static int MULT16_32_Q15(int var0, int var1) {
      return (var0 * (var1 >> 16) << 1) + (var0 * (var1 & 65535) >> 15);
   }

   static int MULT32_32_Q31(int var0, int var1) {
      return ADD32(
         ADD32(SHL(MULT16_16(SHR(var0, 16), SHR(var1, 16)), 1), SHR(MULT16_16SU(SHR(var0, 16), var1 & 65535), 15)),
         SHR(MULT16_16SU(SHR(var1, 16), var0 & 65535), 15)
      );
   }

   static short QCONST16(float var0, int var1) {
      return (short)(0.5 + var0 * (1 << var1));
   }

   static int QCONST32(float var0, int var1) {
      return (int)(0.5 + var0 * (1 << var1));
   }

   static short NEG16(short var0) {
      return (short)(0 - var0);
   }

   static int NEG16(int var0) {
      return 0 - var0;
   }

   static int NEG32(int var0) {
      return 0 - var0;
   }

   static short EXTRACT16(int var0) {
      return (short)var0;
   }

   static int EXTEND32(short var0) {
      return var0;
   }

   static int EXTEND32(int var0) {
      return var0;
   }

   static short SHR16(short var0, int var1) {
      return (short)(var0 >> var1);
   }

   static int SHR16(int var0, int var1) {
      return var0 >> var1;
   }

   static short SHL16(short var0, int var1) {
      return (short)((var0 & '\uffff') << var1);
   }

   static int SHL16(int var0, int var1) {
      return (int)(-1L & (long)var0 << var1);
   }

   static int SHR32(int var0, int var1) {
      return var0 >> var1;
   }

   static int SHL32(int var0, int var1) {
      return (int)(-1L & (long)var0 << var1);
   }

   static int PSHR32(int var0, int var1) {
      return SHR32(var0 + (EXTEND32(1) << var1 >> 1), var1);
   }

   static short PSHR16(short var0, int var1) {
      return SHR16((short)(var0 + (1 << var1 >> 1)), var1);
   }

   static int PSHR16(int var0, int var1) {
      return SHR32(var0 + (1 << var1 >> 1), var1);
   }

   static int VSHR32(int var0, int var1) {
      return var1 > 0 ? SHR32(var0, var1) : SHL32(var0, -var1);
   }

   private static int SHR(int var0, int var1) {
      return var0 >> var1;
   }

   private static int SHL(int var0, int var1) {
      return SHL32(var0, var1);
   }

   private static int SHR(short var0, int var1) {
      return var0 >> var1;
   }

   private static int SHL(short var0, int var1) {
      return SHL32(var0, var1);
   }

   private static int PSHR(int var0, int var1) {
      return SHR(var0 + (EXTEND32(1) << var1 >> 1), var1);
   }

   static int SATURATE(int var0, int var1) {
      return var0 > var1 ? var1 : (var0 < -var1 ? -var1 : var0);
   }

   static short SATURATE16(int var0) {
      return EXTRACT16(var0 > 32767 ? 32767 : (var0 < -32768 ? -32768 : var0));
   }

   static short ROUND16(short var0, short var1) {
      return EXTRACT16(PSHR32(var0, var1));
   }

   static int ROUND16(int var0, int var1) {
      return PSHR32(var0, var1);
   }

   static int PDIV32(int var0, int var1) {
      return var0 / var1;
   }

   static short HALF16(short var0) {
      return SHR16(var0, 1);
   }

   static int HALF16(int var0) {
      return SHR32(var0, 1);
   }

   static int HALF32(int var0) {
      return SHR32(var0, 1);
   }

   static short ADD16(short var0, short var1) {
      return (short)(var0 + var1);
   }

   static int ADD16(int var0, int var1) {
      return var0 + var1;
   }

   static short SUB16(short var0, short var1) {
      return (short)(var0 - var1);
   }

   static int SUB16(int var0, int var1) {
      return var0 - var1;
   }

   static int ADD32(int var0, int var1) {
      return var0 + var1;
   }

   static int SUB32(int var0, int var1) {
      return var0 - var1;
   }

   static short MULT16_16_16(short var0, short var1) {
      return (short)(var0 * var1);
   }

   static int MULT16_16_16(int var0, int var1) {
      return var0 * var1;
   }

   static int MULT16_16(int var0, int var1) {
      return var0 * var1;
   }

   static int MULT16_16(short var0, short var1) {
      return var0 * var1;
   }

   static int MAC16_16(short var0, short var1, short var2) {
      return var0 + var1 * var2;
   }

   static int MAC16_16(int var0, short var1, short var2) {
      return var0 + var1 * var2;
   }

   static int MAC16_16(int var0, int var1, int var2) {
      return var0 + var1 * var2;
   }

   static int MAC16_32_Q15(int var0, short var1, short var2) {
      return ADD32(var0, ADD32(MULT16_16(var1, SHR(var2, 15)), SHR(MULT16_16(var1, var2 & 32767), 15)));
   }

   static int MAC16_32_Q15(int var0, int var1, int var2) {
      return ADD32(var0, ADD32(MULT16_16(var1, SHR(var2, 15)), SHR(MULT16_16(var1, var2 & 32767), 15)));
   }

   static int MAC16_32_Q16(int var0, short var1, short var2) {
      return ADD32(var0, ADD32(MULT16_16(var1, SHR(var2, 16)), SHR(MULT16_16SU(var1, var2 & 65535), 16)));
   }

   static int MAC16_32_Q16(int var0, int var1, int var2) {
      return ADD32(var0, ADD32(MULT16_16(var1, SHR(var2, 16)), SHR(MULT16_16SU(var1, var2 & 65535), 16)));
   }

   static int MULT16_16_Q11_32(short var0, short var1) {
      return SHR(MULT16_16(var0, var1), 11);
   }

   static int MULT16_16_Q11_32(int var0, int var1) {
      return SHR(MULT16_16(var0, var1), 11);
   }

   static short MULT16_16_Q11(short var0, short var1) {
      return (short)SHR(MULT16_16(var0, var1), 11);
   }

   static int MULT16_16_Q11(int var0, int var1) {
      return SHR(MULT16_16(var0, var1), 11);
   }

   static short MULT16_16_Q13(short var0, short var1) {
      return (short)SHR(MULT16_16(var0, var1), 13);
   }

   static int MULT16_16_Q13(int var0, int var1) {
      return SHR(MULT16_16(var0, var1), 13);
   }

   static short MULT16_16_Q14(short var0, short var1) {
      return (short)SHR(MULT16_16(var0, var1), 14);
   }

   static int MULT16_16_Q14(int var0, int var1) {
      return SHR(MULT16_16(var0, var1), 14);
   }

   static short MULT16_16_Q15(short var0, short var1) {
      return (short)SHR(MULT16_16(var0, var1), 15);
   }

   static int MULT16_16_Q15(int var0, int var1) {
      return SHR(MULT16_16(var0, var1), 15);
   }

   static short MULT16_16_P13(short var0, short var1) {
      return (short)SHR(ADD32(4096, MULT16_16(var0, var1)), 13);
   }

   static int MULT16_16_P13(int var0, int var1) {
      return SHR(ADD32(4096, MULT16_16(var0, var1)), 13);
   }

   static short MULT16_16_P14(short var0, short var1) {
      return (short)SHR(ADD32(8192, MULT16_16(var0, var1)), 14);
   }

   static int MULT16_16_P14(int var0, int var1) {
      return SHR(ADD32(8192, MULT16_16(var0, var1)), 14);
   }

   static short MULT16_16_P15(short var0, short var1) {
      return (short)SHR(ADD32(16384, MULT16_16(var0, var1)), 15);
   }

   static int MULT16_16_P15(int var0, int var1) {
      return SHR(ADD32(16384, MULT16_16(var0, var1)), 15);
   }

   static short DIV32_16(int var0, short var1) {
      return (short)(var0 / var1);
   }

   static int DIV32_16(int var0, int var1) {
      return var0 / var1;
   }

   static int DIV32(int var0, int var1) {
      return var0 / var1;
   }

   static short SAT16(int var0) {
      return var0 > 32767 ? 32767 : (var0 < -32768 ? -32768 : (short)var0);
   }

   static short SIG2WORD16(int var0) {
      var0 = PSHR32(var0, 12);
      var0 = MAX32(var0, -32768);
      var0 = MIN32(var0, 32767);
      return EXTRACT16(var0);
   }

   static short MIN(short var0, short var1) {
      return var0 < var1 ? var0 : var1;
   }

   static short MAX(short var0, short var1) {
      return var0 > var1 ? var0 : var1;
   }

   static short MIN16(short var0, short var1) {
      return var0 < var1 ? var0 : var1;
   }

   static short MAX16(short var0, short var1) {
      return var0 > var1 ? var0 : var1;
   }

   static int MIN16(int var0, int var1) {
      return var0 < var1 ? var0 : var1;
   }

   static int MAX16(int var0, int var1) {
      return var0 > var1 ? var0 : var1;
   }

   static float MIN16(float var0, float var1) {
      return var0 < var1 ? var0 : var1;
   }

   static float MAX16(float var0, float var1) {
      return var0 > var1 ? var0 : var1;
   }

   static int MIN(int var0, int var1) {
      return var0 < var1 ? var0 : var1;
   }

   static int MAX(int var0, int var1) {
      return var0 > var1 ? var0 : var1;
   }

   static int IMIN(int var0, int var1) {
      return var0 < var1 ? var0 : var1;
   }

   static long IMIN(long var0, long var2) {
      return var0 < var2 ? var0 : var2;
   }

   static int IMAX(int var0, int var1) {
      return var0 > var1 ? var0 : var1;
   }

   static int MIN32(int var0, int var1) {
      return var0 < var1 ? var0 : var1;
   }

   static int MAX32(int var0, int var1) {
      return var0 > var1 ? var0 : var1;
   }

   static float MIN32(float var0, float var1) {
      return var0 < var1 ? var0 : var1;
   }

   static float MAX32(float var0, float var1) {
      return var0 > var1 ? var0 : var1;
   }

   static int ABS16(int var0) {
      return var0 < 0 ? -var0 : var0;
   }

   static float ABS16(float var0) {
      return var0 < 0.0F ? -var0 : var0;
   }

   static short ABS16(short var0) {
      return (short)(var0 < 0 ? -var0 : var0);
   }

   static int ABS32(int var0) {
      return var0 < 0 ? -var0 : var0;
   }

   static int celt_udiv(int var0, int var1) {
      OpusAssert(var1 > 0);
      return var0 / var1;
   }

   static int celt_sudiv(int var0, int var1) {
      OpusAssert(var1 > 0);
      return var0 / var1;
   }

   static int celt_div(int var0, int var1) {
      return MULT32_32_Q31(var0, celt_rcp(var1));
   }

   static int celt_ilog2(int var0) {
      OpusAssert(var0 > 0, "celt_ilog2() only defined for strictly positive numbers");
      return EC_ILOG(var0) - 1;
   }

   static int celt_zlog2(int var0) {
      return var0 <= 0 ? 0 : celt_ilog2(var0);
   }

   static int celt_maxabs16(int[] var0, int var1, int var2) {
      int var4 = 0;
      int var5 = 0;

      for (int var3 = var1; var3 < var2 + var1; var3++) {
         var4 = MAX32(var4, var0[var3]);
         var5 = MIN32(var5, var0[var3]);
      }

      return MAX32(EXTEND32(var4), -EXTEND32(var5));
   }

   static int celt_maxabs32(int[] var0, int var1, int var2) {
      int var4 = 0;
      int var5 = 0;

      for (int var3 = var1; var3 < var1 + var2; var3++) {
         var4 = MAX32(var4, var0[var3]);
         var5 = MIN32(var5, var0[var3]);
      }

      return MAX32(var4, 0 - var5);
   }

   static short celt_maxabs32(short[] var0, int var1, int var2) {
      short var4 = 0;
      short var5 = 0;

      for (int var3 = var1; var3 < var1 + var2; var3++) {
         var4 = MAX16(var4, var0[var3]);
         var5 = MIN16(var5, var0[var3]);
      }

      return MAX(var4, (short)(0 - var5));
   }

   static int FRAC_MUL16(int var0, int var1) {
      return 16384 + (short)var0 * (short)var1 >> 15;
   }

   static int isqrt32(long var0) {
      int var3 = 0;
      int var4 = EC_ILOG(var0) - 1 >> 1;
      int var2 = 1 << var4;

      do {
         long var5 = (var3 << 1) + var2 << var4;
         if (var5 <= var0) {
            var3 += var2;
            var0 -= var5;
         }

         var2 >>= 1;
      } while (--var4 >= 0);

      return var3;
   }

   static int celt_sqrt(int var0) {
      if (var0 == 0) {
         return 0;
      }

      if (var0 >= 1073741824) {
         return 32767;
      }

      int var1 = (celt_ilog2(var0) >> 1) - 7;
      var0 = VSHR32(var0, 2 * var1);
      short var2 = (short)(var0 - 32768);
      short var3 = ADD16(
         sqrt_C[0],
         MULT16_16_Q15(var2, ADD16(sqrt_C[1], MULT16_16_Q15(var2, ADD16(sqrt_C[2], MULT16_16_Q15(var2, ADD16(sqrt_C[3], MULT16_16_Q15(var2, sqrt_C[4])))))))
      );
      return VSHR32(var3, 7 - var1);
   }

   static int celt_rcp(int var0) {
      OpusAssert(var0 > 0, "celt_rcp() only defined for positive values");
      int var1 = celt_ilog2(var0);
      int var2 = VSHR32(var0, var1 - 15) - 32768;
      int var3 = ADD16(30840, MULT16_16_Q15(-15420, var2));
      var3 = SUB16(var3, MULT16_16_Q15(var3, ADD16(MULT16_16_Q15(var3, var2), ADD16(var3, -32768))));
      var3 = SUB16(var3, ADD16(1, MULT16_16_Q15(var3, ADD16(MULT16_16_Q15(var3, var2), ADD16(var3, -32768)))));
      return VSHR32(EXTEND32(var3), var1 - 16);
   }

   static int celt_rsqrt_norm(int var0) {
      int var1 = var0 - 32768;
      int var2 = ADD16(23557, MULT16_16_Q15(var1, ADD16(-13490, MULT16_16_Q15(var1, 6713))));
      int var3 = MULT16_16_Q15(var2, var2);
      int var4 = SHL16(SUB16(ADD16(MULT16_16_Q15(var3, var1), var3), 16384), 1);
      return ADD16(var2, MULT16_16_Q15(var2, MULT16_16_Q15(var4, SUB16(MULT16_16_Q15(var4, 12288), 16384))));
   }

   static int frac_div32(int var0, int var1) {
      int var5 = celt_ilog2(var1) - 29;
      var0 = VSHR32(var0, var5);
      var1 = VSHR32(var1, var5);
      int var2 = ROUND16(celt_rcp(ROUND16(var1, 16)), 3);
      int var3 = MULT16_32_Q15(var2, var0);
      int var4 = PSHR32(var0, 2) - MULT32_32_Q31(var3, var1);
      var3 = ADD32(var3, SHL32(MULT16_32_Q15(var2, var4), 2));
      if (var3 >= 536870912) {
         return Integer.MAX_VALUE;
      } else {
         return var3 <= -536870912 ? -2147483647 : SHL32(var3, 2);
      }
   }

   static int celt_log2(int var0) {
      if (var0 == 0) {
         return -32767;
      }

      int var1 = celt_ilog2(var0);
      int var2 = VSHR32(var0, var1 - 15) - 32768 - 16384;
      int var3 = ADD16(
         log2_C0, MULT16_16_Q15(var2, ADD16(15746, MULT16_16_Q15(var2, ADD16(-5217, MULT16_16_Q15(var2, ADD16(2545, MULT16_16_Q15(var2, -1401)))))))
      );
      return SHL16((short)(var1 - 13), 10) + SHR16(var3, 4);
   }

   static int celt_exp2_frac(int var0) {
      int var1 = SHL16(var0, 4);
      return ADD16(16383, MULT16_16_Q15(var1, ADD16(22804, MULT16_16_Q15(var1, ADD16(14819, MULT16_16_Q15(10204, var1))))));
   }

   static int celt_exp2(int var0) {
      int var1 = SHR16(var0, 10);
      if (var1 > 14) {
         return 2130706432;
      }

      if (var1 < -15) {
         return 0;
      }

      short var2 = (short)celt_exp2_frac((short)(var0 - SHL16((short)var1, 10)));
      return VSHR32(EXTEND32((int)var2), -var1 - 2);
   }

   static int celt_atan01(int var0) {
      return MULT16_16_P15(var0, ADD32(32767, MULT16_16_P15(var0, ADD32(-21, MULT16_16_P15(var0, ADD32(-11943, MULT16_16_P15(4936, var0)))))));
   }

   static int celt_atan2p(int var0, int var1) {
      if (var0 < var1) {
         int var3 = celt_div(SHL32(EXTEND32(var0), 15), var1);
         if (var3 >= 32767) {
            var3 = 32767;
         }

         return SHR32(celt_atan01(EXTRACT16(var3)), 1);
      } else {
         int var2 = celt_div(SHL32(EXTEND32(var1), 15), var0);
         if (var2 >= 32767) {
            var2 = 32767;
         }

         return 25736 - SHR16(celt_atan01(EXTRACT16(var2)), 1);
      }
   }

   static int celt_cos_norm(int var0) {
      var0 &= 131071;
      if (var0 > SHL32(EXTEND32(1), 16)) {
         var0 = SUB32(SHL32(EXTEND32(1), 17), var0);
      }

      if ((var0 & 32767) != 0) {
         return var0 < SHL32(EXTEND32(1), 15) ? _celt_cos_pi_2(EXTRACT16(var0)) : NEG32(_celt_cos_pi_2(EXTRACT16(65536 - var0)));
      } else if ((var0 & 65535) != 0) {
         return 0;
      } else {
         return (var0 & 131071) != 0 ? -32767 : 32767;
      }
   }

   static int _celt_cos_pi_2(int var0) {
      int var1 = MULT16_16_P15(var0, var0);
      return ADD32(1, MIN32(32766, ADD32(SUB16(32767, var1), MULT16_16_P15(var1, ADD32(-7651, MULT16_16_P15(var1, ADD32(8277, MULT16_16_P15(-626, var1))))))));
   }

   static short FLOAT2INT16(float var0) {
      var0 *= 32768.0F;
      if (var0 < -32768.0F) {
         var0 = -32768.0F;
      }

      if (var0 > 32767.0F) {
         var0 = 32767.0F;
      }

      return (short)var0;
   }

   static int silk_ROR32(int var0, int var1) {
      int var2 = 0 - var1;
      if (var1 == 0) {
         return var0;
      } else {
         return var1 < 0 ? var0 << var2 | var0 >> 32 - var2 : var0 << 32 - var1 | var0 >> var1;
      }
   }

   static int silk_MUL(int var0, int var1) {
      return var0 * var1;
   }

   static int silk_MLA(int var0, int var1, int var2) {
      int var3 = silk_ADD32(var0, var1 * var2);
      OpusAssert(var3 == var0 + (long)var1 * var2);
      return var3;
   }

   static int silk_SMULTT(int var0, int var1) {
      return (var0 >> 16) * (var1 >> 16);
   }

   static int silk_SMLATT(int var0, int var1, int var2) {
      return silk_ADD32(var0, (var1 >> 16) * (var2 >> 16));
   }

   static long silk_SMLALBB(long var0, short var2, short var3) {
      return silk_ADD64(var0, var2 * var3);
   }

   static long silk_SMULL(int var0, int var1) {
      return (long)var0 * var1;
   }

   static int silk_ADD32_ovflw(int var0, int var1) {
      return (int)((long)var0 + var1);
   }

   static int silk_ADD32_ovflw(long var0, long var2) {
      return (int)(var0 + var2);
   }

   static int silk_SUB32_ovflw(int var0, int var1) {
      return (int)((long)var0 - var1);
   }

   static int silk_MLA_ovflw(int var0, int var1, int var2) {
      return silk_ADD32_ovflw(var0, (long)var1 * var2);
   }

   static int silk_SMLABB_ovflw(int var0, int var1, int var2) {
      return silk_ADD32_ovflw(var0, (short)var1 * (short)var2);
   }

   static int silk_SMULBB(int var0, int var1) {
      return (short)var0 * (short)var1;
   }

   static int silk_SMULWB(int var0, int var1) {
      return (int)((long)var0 * (short)var1 >> 16);
   }

   static int silk_SMLABB(int var0, int var1, int var2) {
      return var0 + (short)var1 * (short)var2;
   }

   static int silk_DIV32_16(int var0, int var1) {
      return var0 / var1;
   }

   static int silk_DIV32(int var0, int var1) {
      return var0 / var1;
   }

   static short silk_ADD16(short var0, short var1) {
      return (short)(var0 + var1);
   }

   static int silk_ADD32(int var0, int var1) {
      return var0 + var1;
   }

   static long silk_ADD64(long var0, long var2) {
      long var4 = var0 + var2;
      OpusAssert(var4 == silk_ADD_SAT64(var0, var2));
      return var4;
   }

   static short silk_SUB16(short var0, short var1) {
      short var2 = (short)(var0 - var1);
      OpusAssert(var2 == silk_SUB_SAT16(var0, var1));
      return var2;
   }

   static int silk_SUB32(int var0, int var1) {
      int var2 = var0 - var1;
      OpusAssert(var2 == silk_SUB_SAT32(var0, var1));
      return var2;
   }

   static long silk_SUB64(long var0, long var2) {
      long var4 = var0 - var2;
      OpusAssert(var4 == silk_SUB_SAT64(var0, var2));
      return var4;
   }

   static int silk_SAT8(int var0) {
      return var0 > 127 ? 127 : (var0 < -128 ? -128 : var0);
   }

   static int silk_SAT16(int var0) {
      return var0 > 32767 ? 32767 : (var0 < -32768 ? -32768 : var0);
   }

   static int silk_SAT32(long var0) {
      return var0 > 2147483647L ? Integer.MAX_VALUE : (var0 < -2147483648L ? Integer.MIN_VALUE : (int)var0);
   }

   static short silk_ADD_SAT16(short var0, short var1) {
      short var2 = (short)silk_SAT16(silk_ADD32(var0, var1));
      OpusAssert(var2 == silk_SAT16(var0 + var1));
      return var2;
   }

   static int silk_ADD_SAT32(int var0, int var1) {
      int var2 = ((long)var0 + var1 & -2147483648L) == 0L
         ? ((var0 & var1 & -2147483648) != 0 ? Integer.MIN_VALUE : var0 + var1)
         : (((var0 | var1) & -2147483648) == 0 ? Integer.MAX_VALUE : var0 + var1);
      OpusAssert(var2 == silk_SAT32((long)var0 + var1));
      return var2;
   }

   static long silk_ADD_SAT64(long var0, long var2) {
      return (var0 + var2 & Long.MIN_VALUE) == 0L
         ? ((var0 & var2 & Long.MIN_VALUE) != 0L ? Long.MIN_VALUE : var0 + var2)
         : (((var0 | var2) & Long.MIN_VALUE) == 0L ? Long.MAX_VALUE : var0 + var2);
   }

   static short silk_SUB_SAT16(short var0, short var1) {
      short var2 = (short)silk_SAT16(silk_SUB32(var0, var1));
      OpusAssert(var2 == silk_SAT16(var0 - var1));
      return var2;
   }

   static int silk_SUB_SAT32(int var0, int var1) {
      int var2 = ((long)var0 - var1 & -2147483648L) == 0L
         ? ((var0 & (var1 ^ Integer.MIN_VALUE) & -2147483648) != 0 ? Integer.MIN_VALUE : var0 - var1)
         : (((var0 ^ Integer.MIN_VALUE) & var1 & -2147483648) != 0 ? Integer.MAX_VALUE : var0 - var1);
      OpusAssert(var2 == silk_SAT32((long)var0 - var1));
      return var2;
   }

   static long silk_SUB_SAT64(long var0, long var2) {
      return (var0 - var2 & Long.MIN_VALUE) == 0L
         ? ((var0 & (var2 ^ Long.MIN_VALUE) & Long.MIN_VALUE) != 0L ? Long.MIN_VALUE : var0 - var2)
         : (((var0 ^ Long.MIN_VALUE) & var2 & Long.MIN_VALUE) != 0L ? Long.MAX_VALUE : var0 - var2);
   }

   static byte silk_ADD_POS_SAT8(byte var0, byte var1) {
      return (byte)((var0 + var1 & 128) != 0 ? 127 : var0 + var1);
   }

   static short silk_ADD_POS_SAT16(short var0, short var1) {
      return (short)((var0 + var1 & 32768) != 0 ? 32767 : var0 + var1);
   }

   static int silk_ADD_POS_SAT32(int var0, int var1) {
      return (var0 + var1 & -2147483648) != 0 ? Integer.MAX_VALUE : var0 + var1;
   }

   static long silk_ADD_POS_SAT64(long var0, long var2) {
      return (var0 + var2 & Long.MIN_VALUE) != 0L ? Long.MAX_VALUE : var0 + var2;
   }

   static byte silk_LSHIFT8(byte var0, int var1) {
      return (byte)(var0 << var1);
   }

   static short silk_LSHIFT16(short var0, int var1) {
      return (short)(var0 << var1);
   }

   static int silk_LSHIFT32(int var0, int var1) {
      return var0 << var1;
   }

   static long silk_LSHIFT64(long var0, int var2) {
      return var0 << var2;
   }

   static int silk_LSHIFT(int var0, int var1) {
      return var0 << var1;
   }

   static int silk_LSHIFT_ovflw(int var0, int var1) {
      return var0 << var1;
   }

   static int silk_LSHIFT_SAT32(int var0, int var1) {
      return silk_LSHIFT32(silk_LIMIT(var0, silk_RSHIFT32(Integer.MIN_VALUE, var1), silk_RSHIFT32(Integer.MAX_VALUE, var1)), var1);
   }

   static byte silk_RSHIFT8(byte var0, int var1) {
      return (byte)(var0 >> var1);
   }

   static short silk_RSHIFT16(short var0, int var1) {
      return (short)(var0 >> var1);
   }

   static int silk_RSHIFT32(int var0, int var1) {
      return var0 >> var1;
   }

   static int silk_RSHIFT(int var0, int var1) {
      return var0 >> var1;
   }

   static long silk_RSHIFT64(long var0, int var2) {
      return var0 >> var2;
   }

   static long silk_RSHIFT_uint(long var0, int var2) {
      return CapToUInt32(var0) >> var2;
   }

   static int silk_ADD_LSHIFT(int var0, int var1, int var2) {
      return var0 + (var1 << var2);
   }

   static int silk_ADD_LSHIFT32(int var0, int var1, int var2) {
      return var0 + (var1 << var2);
   }

   static int silk_ADD_RSHIFT(int var0, int var1, int var2) {
      return var0 + (var1 >> var2);
   }

   static int silk_ADD_RSHIFT32(int var0, int var1, int var2) {
      return var0 + (var1 >> var2);
   }

   static long silk_ADD_RSHIFT_uint(long var0, long var2, int var4) {
      return CapToUInt32(var0 + (CapToUInt32(var2) >> var4));
   }

   static int silk_SUB_LSHIFT32(int var0, int var1, int var2) {
      return var0 - (var1 << var2);
   }

   static int silk_SUB_RSHIFT32(int var0, int var1, int var2) {
      return var0 - (var1 >> var2);
   }

   static int silk_RSHIFT_ROUND(int var0, int var1) {
      return var1 == 1 ? (var0 >> 1) + (var0 & 1) : (var0 >> var1 - 1) + 1 >> 1;
   }

   static long silk_RSHIFT_ROUND64(long var0, int var2) {
      return var2 == 1 ? (var0 >> 1) + (var0 & 1L) : (var0 >> var2 - 1) + 1L >> 1;
   }

   static int silk_min(int var0, int var1) {
      return var0 < var1 ? var0 : var1;
   }

   static int silk_max(int var0, int var1) {
      return var0 > var1 ? var0 : var1;
   }

   static float silk_min(float var0, float var1) {
      return var0 < var1 ? var0 : var1;
   }

   static float silk_max(float var0, float var1) {
      return var0 > var1 ? var0 : var1;
   }

   static int SILK_CONST(float var0, int var1) {
      return (int)(var0 * (float)(1L << var1) + 0.5);
   }

   static int silk_min_int(int var0, int var1) {
      return var0 < var1 ? var0 : var1;
   }

   static short silk_min_16(short var0, short var1) {
      return var0 < var1 ? var0 : var1;
   }

   static int silk_min_32(int var0, int var1) {
      return var0 < var1 ? var0 : var1;
   }

   static long silk_min_64(long var0, long var2) {
      return var0 < var2 ? var0 : var2;
   }

   static int silk_max_int(int var0, int var1) {
      return var0 > var1 ? var0 : var1;
   }

   static short silk_max_16(short var0, short var1) {
      return var0 > var1 ? var0 : var1;
   }

   static int silk_max_32(int var0, int var1) {
      return var0 > var1 ? var0 : var1;
   }

   static long silk_max_64(long var0, long var2) {
      return var0 > var2 ? var0 : var2;
   }

   static float silk_LIMIT(float var0, float var1, float var2) {
      return var1 > var2 ? (var0 > var1 ? var1 : (var0 < var2 ? var2 : var0)) : (var0 > var2 ? var2 : (var0 < var1 ? var1 : var0));
   }

   static int silk_LIMIT(int var0, int var1, int var2) {
      return silk_LIMIT_32(var0, var1, var2);
   }

   static int silk_LIMIT_int(int var0, int var1, int var2) {
      return silk_LIMIT_32(var0, var1, var2);
   }

   static short silk_LIMIT_16(short var0, short var1, short var2) {
      return var1 > var2 ? (var0 > var1 ? var1 : (var0 < var2 ? var2 : var0)) : (var0 > var2 ? var2 : (var0 < var1 ? var1 : var0));
   }

   static int silk_LIMIT_32(int var0, int var1, int var2) {
      return var1 > var2 ? (var0 > var1 ? var1 : (var0 < var2 ? var2 : var0)) : (var0 > var2 ? var2 : (var0 < var1 ? var1 : var0));
   }

   static int silk_abs(int var0) {
      return var0 > 0 ? var0 : -var0;
   }

   static int silk_abs_int16(int var0) {
      return (var0 ^ var0 >> 15) - (var0 >> 15);
   }

   static int silk_abs_int32(int var0) {
      return (var0 ^ var0 >> 31) - (var0 >> 31);
   }

   static long silk_abs_int64(long var0) {
      return var0 > 0L ? var0 : -var0;
   }

   static long silk_sign(int var0) {
      return var0 > 0 ? 1L : (var0 < 0 ? -1 : 0);
   }

   static int silk_RAND(int var0) {
      return silk_MLA_ovflw(907633515, var0, 196314165);
   }

   static int silk_SMMUL(int var0, int var1) {
      return (int)silk_RSHIFT64(silk_SMULL(var0, var1), 32);
   }

   static int silk_SMLAWT(int var0, int var1, int var2) {
      return var0 + (var1 >> 16) * (var2 >> 16) + ((var1 & 65535) * (var2 >> 16) >> 16);
   }

   static int silk_DIV32_varQ(int var0, int var1, int var2) {
      OpusAssert(var1 != 0);
      OpusAssert(var2 >= 0);
      int var3 = silk_CLZ32(silk_abs(var0)) - 1;
      int var7 = silk_LSHIFT(var0, var3);
      int var4 = silk_CLZ32(silk_abs(var1)) - 1;
      int var8 = silk_LSHIFT(var1, var4);
      int var6 = silk_DIV32_16(536870911, silk_RSHIFT(var8, 16));
      int var9 = silk_SMULWB(var7, var6);
      var7 = silk_SUB32_ovflw(var7, silk_LSHIFT_ovflw(silk_SMMUL(var8, var9), 3));
      var9 = silk_SMLAWB(var9, var7, var6);
      int var5 = 29 + var3 - var4 - var2;
      if (var5 < 0) {
         return silk_LSHIFT_SAT32(var9, -var5);
      } else {
         return var5 < 32 ? silk_RSHIFT(var9, var5) : 0;
      }
   }

   static int silk_INVERSE32_varQ(int var0, int var1) {
      OpusAssert(var0 != 0);
      OpusAssert(var1 > 0);
      int var2 = silk_CLZ32(silk_abs(var0)) - 1;
      int var5 = silk_LSHIFT(var0, var2);
      int var4 = silk_DIV32_16(536870911, (short)silk_RSHIFT(var5, 16));
      int var7 = silk_LSHIFT(var4, 16);
      int var6 = silk_LSHIFT(536870912 - silk_SMULWB(var5, var4), 3);
      var7 = silk_SMLAWW(var7, var6, var4);
      int var3 = 61 - var2 - var1;
      if (var3 <= 0) {
         return silk_LSHIFT_SAT32(var7, -var3);
      } else {
         return var3 < 32 ? silk_RSHIFT(var7, var3) : 0;
      }
   }

   static int silk_SMLAWB(int var0, int var1, int var2) {
      return var0 + silk_SMULWB(var1, var2);
   }

   static int silk_SMULWT(int var0, int var1) {
      return (var0 >> 16) * (var1 >> 16) + ((var0 & 65535) * (var1 >> 16) >> 16);
   }

   static int silk_SMULBT(int var0, int var1) {
      return (short)var0 * (var1 >> 16);
   }

   static int silk_SMLABT(int var0, int var1, int var2) {
      return var0 + (short)var1 * (var2 >> 16);
   }

   static long silk_SMLAL(long var0, int var2, int var3) {
      return silk_ADD64(var0, (long)var2 * var3);
   }

   static int MatrixGetPointer(int var0, int var1, int var2) {
      return var0 * var2 + var1;
   }

   static int MatrixGet(int[] var0, int var1, int var2, int var3) {
      return var0[var1 * var3 + var2];
   }

   static short MatrixGet(short[] var0, int var1, int var2, int var3) {
      return var0[var1 * var3 + var2];
   }

   static PitchAnalysisCore.silk_pe_stage3_vals MatrixGet(PitchAnalysisCore.silk_pe_stage3_vals[] var0, int var1, int var2, int var3) {
      return var0[var1 * var3 + var2];
   }

   static int MatrixGet(int[] var0, int var1, int var2, int var3, int var4) {
      return var0[var1 + var2 * var4 + var3];
   }

   static short MatrixGet(short[] var0, int var1, int var2, int var3, int var4) {
      return var0[var1 + var2 * var4 + var3];
   }

   static void MatrixSet(int[] var0, int var1, int var2, int var3, int var4, int var5) {
      var0[var1 + var2 * var4 + var3] = var5;
   }

   static void MatrixSet(short[] var0, int var1, int var2, int var3, int var4, short var5) {
      var0[var1 + var2 * var4 + var3] = var5;
   }

   static void MatrixSet(int[] var0, int var1, int var2, int var3, int var4) {
      var0[var1 * var3 + var2] = var4;
   }

   static void MatrixSet(short[] var0, int var1, int var2, int var3, short var4) {
      var0[var1 * var3 + var2] = var4;
   }

   static int silk_SMULWW(int var0, int var1) {
      return silk_MLA(silk_SMULWB(var0, var1), var0, silk_RSHIFT_ROUND(var1, 16));
   }

   static int silk_SMLAWW(int var0, int var1, int var2) {
      return silk_MLA(silk_SMLAWB(var0, var1, var2), var1, silk_RSHIFT_ROUND(var2, 16));
   }

   static int silk_CLZ64(long var0) {
      int var2 = (int)silk_RSHIFT64(var0, 32);
      return var2 == 0 ? 32 + silk_CLZ32((int)var0) : silk_CLZ32(var2);
   }

   static int silk_CLZ32(int var0) {
      return var0 == 0 ? 32 : 32 - EC_ILOG(var0);
   }

   static void silk_CLZ_FRAC(int var0, BoxedValueInt var1, BoxedValueInt var2) {
      int var3 = silk_CLZ32(var0);
      var1.Val = var3;
      var2.Val = silk_ROR32(var0, 24 - var3) & 127;
   }

   static int silk_SQRT_APPROX(int var0) {
      if (var0 <= 0) {
         return 0;
      }

      BoxedValueInt var4 = new BoxedValueInt(0);
      BoxedValueInt var5 = new BoxedValueInt(0);
      silk_CLZ_FRAC(var0, var4, var5);
      int var2 = var4.Val;
      int var3 = var5.Val;
      char var1;
      if ((var2 & 1) != 0) {
         var1 = 32768;
      } else {
         var1 = 46214;
      }

      var1 >>= silk_RSHIFT(var2, 1);
      return silk_SMLAWB(var1, var1, silk_SMULBB(213, var3));
   }

   static int MUL32_FRAC_Q(int var0, int var1, int var2) {
      return (int)silk_RSHIFT_ROUND64(silk_SMULL(var0, var1), var2);
   }

   static int silk_lin2log(int var0) {
      BoxedValueInt var1 = new BoxedValueInt(0);
      BoxedValueInt var2 = new BoxedValueInt(0);
      silk_CLZ_FRAC(var0, var1, var2);
      return silk_LSHIFT(31 - var1.Val, 7) + silk_SMLAWB(var2.Val, silk_MUL(var2.Val, 128 - var2.Val), 179);
   }

   static int silk_log2lin(int var0) {
      if (var0 < 0) {
         return 0;
      }

      if (var0 >= 3967) {
         return Integer.MAX_VALUE;
      }

      int var1 = silk_LSHIFT(1, silk_RSHIFT(var0, 7));
      int var2 = var0 & 127;
      if (var0 < 2048) {
         var1 = silk_ADD_RSHIFT32(var1, silk_MUL(var1, silk_SMLAWB(var2, silk_SMULBB(var2, 128 - var2), -174)), 7);
      } else {
         var1 = silk_MLA(var1, silk_RSHIFT(var1, 7), silk_SMLAWB(var2, silk_SMULBB(var2, 128 - var2), -174));
      }

      return var1;
   }

   static void silk_interpolate(short[] var0, short[] var1, short[] var2, int var3, int var4) {
      OpusAssert(var3 >= 0);
      OpusAssert(var3 <= 4);

      for (int var5 = 0; var5 < var4; var5++) {
         var0[var5] = (short)silk_ADD_RSHIFT(var1[var5], silk_SMULBB(var2[var5] - var1[var5], var3), 2);
      }
   }

   static int silk_inner_prod_aligned_scale(short[] var0, short[] var1, int var2, int var3) {
      int var5 = 0;

      for (int var4 = 0; var4 < var3; var4++) {
         var5 = silk_ADD_RSHIFT32(var5, silk_SMULBB(var0[var4], var1[var4]), var2);
      }

      return var5;
   }

   static void silk_scale_copy_vector16(short[] var0, int var1, short[] var2, int var3, int var4, int var5) {
      for (int var6 = 0; var6 < var5; var6++) {
         var0[var1 + var6] = (short)silk_SMULWB(var4, var2[var3 + var6]);
      }
   }

   static void silk_scale_vector32_Q26_lshift_18(int[] var0, int var1, int var2, int var3) {
      for (int var4 = var1; var4 < var1 + var3; var4++) {
         var0[var4] = (int)silk_RSHIFT64(silk_SMULL(var0[var4], var2), 8);
      }
   }

   static int silk_inner_prod(short[] var0, int var1, short[] var2, int var3, int var4) {
      int var6 = 0;

      for (int var5 = 0; var5 < var4; var5++) {
         var6 = MAC16_16(var6, var0[var1 + var5], var2[var3 + var5]);
      }

      return var6;
   }

   static int silk_inner_prod_self(short[] var0, int var1, int var2) {
      int var4 = 0;

      for (int var3 = var1; var3 < var1 + var2; var3++) {
         var4 = MAC16_16(var4, var0[var3], var0[var3]);
      }

      return var4;
   }

   static long silk_inner_prod16_aligned_64(short[] var0, int var1, short[] var2, int var3, int var4) {
      long var6 = 0L;

      for (int var5 = 0; var5 < var4; var5++) {
         var6 = silk_SMLALBB(var6, var0[var1 + var5], var2[var3 + var5]);
      }

      return var6;
   }

   static long EC_MINI(long var0, long var2) {
      return var0 + (var2 - var0 & (var2 < var0 ? -1 : 0));
   }

   static int EC_ILOG(long var0) {
      if (var0 == 0L) {
         return 1;
      }

      var0 |= var0 >> 1;
      var0 |= var0 >> 2;
      var0 |= var0 >> 4;
      var0 |= var0 >> 8;
      var0 |= var0 >> 16;
      long var2 = var0 - (var0 >> 1 & 1431655765L);
      var2 = (var2 >> 2 & 858993459L) + (var2 & 858993459L);
      var2 = (var2 >> 4) + var2 & 252645135L;
      var2 += var2 >> 8;
      var2 += var2 >> 16;
      var2 &= 63L;
      return (int)var2;
   }

   static int abs(int var0) {
      return var0 < 0 ? 0 - var0 : var0;
   }

   static int SignedByteToUnsignedInt(byte var0) {
      return var0 & 0xFF;
   }
}
