package io.github.jaredmdobson.concentus;

class ShellCoder {
   static void combine_pulses(int[] var0, int[] var1, int var2, int var3) {
      for (int var4 = 0; var4 < var3; var4++) {
         var0[var4] = var1[var2 + 2 * var4] + var1[var2 + 2 * var4 + 1];
      }
   }

   static void combine_pulses(int[] var0, int[] var1, int var2) {
      for (int var3 = 0; var3 < var2; var3++) {
         var0[var3] = var1[2 * var3] + var1[2 * var3 + 1];
      }
   }

   static void encode_split(EntropyCoder var0, int var1, int var2, short[] var3) {
      if (var2 > 0) {
         var0.enc_icdf(var1, var3, SilkTables.silk_shell_code_table_offsets[var2], 8);
      }
   }

   static void decode_split(short[] var0, int var1, short[] var2, int var3, EntropyCoder var4, int var5, short[] var6) {
      if (var5 > 0) {
         var0[var1] = (short)var4.dec_icdf(var6, SilkTables.silk_shell_code_table_offsets[var5], 8);
         var2[var3] = (short)(var5 - var0[var1]);
      } else {
         var0[var1] = 0;
         var2[var3] = 0;
      }
   }

   static void silk_shell_encoder(EntropyCoder var0, int[] var1, int var2) {
      int[] var3 = new int[8];
      int[] var4 = new int[4];
      int[] var5 = new int[2];
      int[] var6 = new int[1];
      Inlines.OpusAssert(true);
      combine_pulses(var3, var1, var2, 8);
      combine_pulses(var4, var3, 4);
      combine_pulses(var5, var4, 2);
      combine_pulses(var6, var5, 1);
      encode_split(var0, var5[0], var6[0], SilkTables.silk_shell_code_table3);
      encode_split(var0, var4[0], var5[0], SilkTables.silk_shell_code_table2);
      encode_split(var0, var3[0], var4[0], SilkTables.silk_shell_code_table1);
      encode_split(var0, var1[var2], var3[0], SilkTables.silk_shell_code_table0);
      encode_split(var0, var1[var2 + 2], var3[1], SilkTables.silk_shell_code_table0);
      encode_split(var0, var3[2], var4[1], SilkTables.silk_shell_code_table1);
      encode_split(var0, var1[var2 + 4], var3[2], SilkTables.silk_shell_code_table0);
      encode_split(var0, var1[var2 + 6], var3[3], SilkTables.silk_shell_code_table0);
      encode_split(var0, var4[2], var5[1], SilkTables.silk_shell_code_table2);
      encode_split(var0, var3[4], var4[2], SilkTables.silk_shell_code_table1);
      encode_split(var0, var1[var2 + 8], var3[4], SilkTables.silk_shell_code_table0);
      encode_split(var0, var1[var2 + 10], var3[5], SilkTables.silk_shell_code_table0);
      encode_split(var0, var3[6], var4[3], SilkTables.silk_shell_code_table1);
      encode_split(var0, var1[var2 + 12], var3[6], SilkTables.silk_shell_code_table0);
      encode_split(var0, var1[var2 + 14], var3[7], SilkTables.silk_shell_code_table0);
   }

   static void silk_shell_decoder(short[] var0, int var1, EntropyCoder var2, int var3) {
      short[] var4 = new short[8];
      short[] var5 = new short[4];
      short[] var6 = new short[2];
      Inlines.OpusAssert(true);
      decode_split(var6, 0, var6, 1, var2, var3, SilkTables.silk_shell_code_table3);
      decode_split(var5, 0, var5, 1, var2, var6[0], SilkTables.silk_shell_code_table2);
      decode_split(var4, 0, var4, 1, var2, var5[0], SilkTables.silk_shell_code_table1);
      decode_split(var0, var1, var0, var1 + 1, var2, var4[0], SilkTables.silk_shell_code_table0);
      decode_split(var0, var1 + 2, var0, var1 + 3, var2, var4[1], SilkTables.silk_shell_code_table0);
      decode_split(var4, 2, var4, 3, var2, var5[1], SilkTables.silk_shell_code_table1);
      decode_split(var0, var1 + 4, var0, var1 + 5, var2, var4[2], SilkTables.silk_shell_code_table0);
      decode_split(var0, var1 + 6, var0, var1 + 7, var2, var4[3], SilkTables.silk_shell_code_table0);
      decode_split(var5, 2, var5, 3, var2, var6[1], SilkTables.silk_shell_code_table2);
      decode_split(var4, 4, var4, 5, var2, var5[2], SilkTables.silk_shell_code_table1);
      decode_split(var0, var1 + 8, var0, var1 + 9, var2, var4[4], SilkTables.silk_shell_code_table0);
      decode_split(var0, var1 + 10, var0, var1 + 11, var2, var4[5], SilkTables.silk_shell_code_table0);
      decode_split(var4, 6, var4, 7, var2, var5[3], SilkTables.silk_shell_code_table1);
      decode_split(var0, var1 + 12, var0, var1 + 13, var2, var4[6], SilkTables.silk_shell_code_table0);
      decode_split(var0, var1 + 14, var0, var1 + 15, var2, var4[7], SilkTables.silk_shell_code_table0);
   }
}
