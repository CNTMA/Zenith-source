package io.github.jaredmdobson.concentus;

class CWRS {
   static final int[] CELT_PVQ_U_ROW = new int[]{0, 176, 351, 525, 698, 870, 1041, 1131, 1178, 1207, 1226, 1240, 1248, 1254, 1257};

   private static long CELT_PVQ_U(int var0, int var1) {
      return CeltTables.CELT_PVQ_U_DATA[CELT_PVQ_U_ROW[Inlines.IMIN(var0, var1)] + Inlines.IMAX(var0, var1)];
   }

   private static long CELT_PVQ_V(int var0, int var1) {
      return CELT_PVQ_U(var0, var1) + CELT_PVQ_U(var0, var1 + 1);
   }

   static long icwrs(int var0, int[] var1) {
      Inlines.OpusAssert(var0 >= 2);
      int var4 = var0 - 1;
      long var2 = var1[var4] < 0 ? 1L : 0L;
      int var5 = Inlines.abs(var1[var4]);

      do {
         var4--;
         var2 += CELT_PVQ_U(var0 - var4, var5);
         var5 += Inlines.abs(var1[var4]);
         if (var1[var4] < 0) {
            var2 += CELT_PVQ_U(var0 - var4, var5 + 1);
         }
      } while (var4 > 0);

      return var2;
   }

   static void encode_pulses(int[] var0, int var1, int var2, EntropyCoder var3) {
      Inlines.OpusAssert(var2 > 0);
      var3.enc_uint(icwrs(var1, var0), CELT_PVQ_V(var1, var2));
   }

   static int cwrsi(int var0, int var1, long var2, int[] var4) {
      int var10 = 0;
      int var11 = 0;
      Inlines.OpusAssert(var1 > 0);
      Inlines.OpusAssert(var0 > 1);

      for (; var0 > 2; var0--) {
         if (var1 >= var0) {
            int var14 = CELT_PVQ_U_ROW[var0];
            long var20 = CeltTables.CELT_PVQ_U_DATA[var14 + var1 + 1];
            int var23 = 0 - (var2 >= var20 ? 1 : 0);
            var2 -= Inlines.CapToUInt32(var20 & var23);
            int var26 = var1;
            long var33 = CeltTables.CELT_PVQ_U_DATA[var14 + var0];
            if (var33 > var2) {
               Inlines.OpusAssert(var20 > var33);
               var1 = var0;

               do {
                  var20 = CeltTables.CELT_PVQ_U_DATA[CELT_PVQ_U_ROW[--var1] + var0];
               } while (var20 > var2);
            } else {
               var20 = CeltTables.CELT_PVQ_U_DATA[var14 + var1];

               while (var20 > var2) {
                  var20 = CeltTables.CELT_PVQ_U_DATA[var14 + --var1];
               }
            }

            var2 -= var20;
            short var28 = (short)(var26 - var1 + var23 ^ var23);
            var4[var11++] = var28;
            var10 = Inlines.MAC16_16(var10, var28, var28);
         } else {
            long var5 = CeltTables.CELT_PVQ_U_DATA[CELT_PVQ_U_ROW[var1] + var0];
            long var12 = CeltTables.CELT_PVQ_U_DATA[CELT_PVQ_U_ROW[var1 + 1] + var0];
            if (var5 <= var2 && var2 < var12) {
               var2 -= var5;
               var4[var11++] = 0;
            } else {
               int var7 = 0 - (var2 >= var12 ? 1 : 0);
               var2 -= Inlines.CapToUInt32(var12 & var7);
               int var8 = var1;

               do {
                  var5 = CeltTables.CELT_PVQ_U_DATA[CELT_PVQ_U_ROW[--var1] + var0];
               } while (var5 > var2);

               var2 -= var5;
               short var9 = (short)(var8 - var1 + var7 ^ var7);
               var4[var11++] = var9;
               var10 = Inlines.MAC16_16(var10, var9, var9);
            }
         }
      }

      long var22 = 2L * var1 + 1L;
      int var24 = 0 - (var2 >= var22 ? 1 : 0);
      var2 -= Inlines.CapToUInt32(var22 & var24);
      int var27 = var1;
      var1 = (int)(var2 + 1L >> 1);
      if (var1 != 0) {
         var2 -= 2L * var1 - 1L;
      }

      short var29 = (short)(var27 - var1 + var24 ^ var24);
      var4[var11++] = var29;
      var10 = Inlines.MAC16_16(var10, var29, var29);
      var24 = -((int)var2);
      var29 = (short)(var1 + var24 ^ var24);
      var4[var11] = var29;
      return Inlines.MAC16_16(var10, var29, var29);
   }

   static int decode_pulses(int[] var0, int var1, int var2, EntropyCoder var3) {
      return cwrsi(var1, var2, var3.dec_uint(CELT_PVQ_V(var1, var2)), var0);
   }
}
