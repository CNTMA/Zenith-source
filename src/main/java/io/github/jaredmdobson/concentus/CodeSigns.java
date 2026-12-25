package io.github.jaredmdobson.concentus;

class CodeSigns {
   private static int silk_enc_map(int var0) {
      return Inlines.silk_RSHIFT(var0, 15) + 1;
   }

   private static int silk_dec_map(int var0) {
      return Inlines.silk_LSHIFT(var0, 1) - 1;
   }

   static void silk_encode_signs(EntropyCoder var0, byte[] var1, int var2, int var3, int var4, int[] var5) {
      short[] var9 = new short[2];
      short[] var11 = SilkTables.silk_sign_iCDF;
      var9[1] = 0;
      byte var10 = 0;
      int var6 = Inlines.silk_SMULBB(7, Inlines.silk_ADD_LSHIFT(var4, var3, 1));
      int var12 = var6;
      var2 = Inlines.silk_RSHIFT(var2 + 8, 4);

      for (int var14 = 0; var14 < var2; var14++) {
         int var8 = var5[var14];
         if (var8 > 0) {
            var9[0] = var11[var12 + Inlines.silk_min(var8 & 31, 6)];

            for (int var7 = var10; var7 < var10 + 16; var7++) {
               if (var1[var7] != 0) {
                  var0.enc_icdf(silk_enc_map(var1[var7]), var9, 8);
               }
            }
         }

         var10 += 16;
      }
   }

   static void silk_decode_signs(EntropyCoder var0, short[] var1, int var2, int var3, int var4, int[] var5) {
      short[] var9 = new short[2];
      short[] var11 = SilkTables.silk_sign_iCDF;
      var9[1] = 0;
      byte var10 = 0;
      int var6 = Inlines.silk_SMULBB(7, Inlines.silk_ADD_LSHIFT(var4, var3, 1));
      int var12 = var6;
      var2 = Inlines.silk_RSHIFT(var2 + 8, 4);

      for (int var14 = 0; var14 < var2; var14++) {
         int var8 = var5[var14];
         if (var8 > 0) {
            var9[0] = var11[var12 + Inlines.silk_min(var8 & 31, 6)];

            for (int var7 = 0; var7 < 16; var7++) {
               if (var1[var10 + var7] > 0) {
                  var1[var10 + var7] = (short)(var1[var10 + var7] * (short)silk_dec_map(var0.dec_icdf(var9, 8)));
               }
            }
         }

         var10 += 16;
      }
   }
}
