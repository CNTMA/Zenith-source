package io.github.jaredmdobson.concentus;

class Arrays {
   static int[][] InitTwoDimensionalArrayInt(int var0, int var1) {
      return new int[var0][var1];
   }

   static float[][] InitTwoDimensionalArrayFloat(int var0, int var1) {
      return new float[var0][var1];
   }

   static short[][] InitTwoDimensionalArrayShort(int var0, int var1) {
      return new short[var0][var1];
   }

   static byte[][] InitTwoDimensionalArrayByte(int var0, int var1) {
      return new byte[var0][var1];
   }

   static byte[][][] InitThreeDimensionalArrayByte(int var0, int var1, int var2) {
      return new byte[var0][var1][var2];
   }

   static void MemSet(byte[] var0, byte var1) {
      java.util.Arrays.fill(var0, var1);
   }

   static void MemSet(short[] var0, short var1) {
      java.util.Arrays.fill(var0, var1);
   }

   static void MemSet(int[] var0, int var1) {
      java.util.Arrays.fill(var0, var1);
   }

   static void MemSet(float[] var0, float var1) {
      java.util.Arrays.fill(var0, var1);
   }

   static void MemSet(byte[] var0, byte var1, int var2) {
      java.util.Arrays.fill(var0, 0, var2, var1);
   }

   static void MemSet(short[] var0, short var1, int var2) {
      java.util.Arrays.fill(var0, 0, var2, var1);
   }

   static void MemSet(int[] var0, int var1, int var2) {
      java.util.Arrays.fill(var0, 0, var2, var1);
   }

   static void MemSet(float[] var0, float var1, int var2) {
      java.util.Arrays.fill(var0, 0, var2, var1);
   }

   static void MemSetWithOffset(byte[] var0, byte var1, int var2, int var3) {
      java.util.Arrays.fill(var0, var2, var2 + var3, var1);
   }

   static void MemSetWithOffset(short[] var0, short var1, int var2, int var3) {
      java.util.Arrays.fill(var0, var2, var2 + var3, var1);
   }

   static void MemSetWithOffset(int[] var0, int var1, int var2, int var3) {
      java.util.Arrays.fill(var0, var2, var2 + var3, var1);
   }

   static void MemMove(byte[] var0, int var1, int var2, int var3) {
      System.arraycopy(var0, var1, var0, var2, var3);
   }

   static void MemMove(short[] var0, int var1, int var2, int var3) {
      System.arraycopy(var0, var1, var0, var2, var3);
   }

   static void MemMove(int[] var0, int var1, int var2, int var3) {
      System.arraycopy(var0, var1, var0, var2, var3);
   }
}
