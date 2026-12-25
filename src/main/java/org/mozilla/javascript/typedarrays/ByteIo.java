package org.mozilla.javascript.typedarrays;

public class ByteIo {
   public static Byte readInt8(byte[] var0, int var1) {
      return var0[var1];
   }

   public static void writeInt8(byte[] var0, int var1, int var2) {
      var0[var1] = (byte)var2;
   }

   public static Integer readUint8(byte[] var0, int var1) {
      return var0[var1] & 0xFF;
   }

   public static void writeUint8(byte[] var0, int var1, int var2) {
      var0[var1] = (byte)(var2 & 0xFF);
   }

   private static short doReadInt16(byte[] var0, int var1, boolean var2) {
      return var2 ? (short)(var0[var1] & 0xFF | (var0[var1 + 1] & 255) << 8) : (short)((var0[var1] & 255) << 8 | var0[var1 + 1] & 0xFF);
   }

   private static void doWriteInt16(byte[] var0, int var1, int var2, boolean var3) {
      if (var3) {
         var0[var1] = (byte)(var2 & 0xFF);
         var0[var1 + 1] = (byte)(var2 >>> 8 & 0xFF);
      } else {
         var0[var1] = (byte)(var2 >>> 8 & 0xFF);
         var0[var1 + 1] = (byte)(var2 & 0xFF);
      }
   }

   public static Short readInt16(byte[] var0, int var1, boolean var2) {
      return doReadInt16(var0, var1, var2);
   }

   public static void writeInt16(byte[] var0, int var1, int var2, boolean var3) {
      doWriteInt16(var0, var1, var2, var3);
   }

   public static Integer readUint16(byte[] var0, int var1, boolean var2) {
      return doReadInt16(var0, var1, var2) & 65535;
   }

   public static void writeUint16(byte[] var0, int var1, int var2, boolean var3) {
      doWriteInt16(var0, var1, var2 & 65535, var3);
   }

   public static Integer readInt32(byte[] var0, int var1, boolean var2) {
      return var2
         ? var0[var1] & 0xFF | (var0[var1 + 1] & 0xFF) << 8 | (var0[var1 + 2] & 0xFF) << 16 | (var0[var1 + 3] & 0xFF) << 24
         : (var0[var1] & 0xFF) << 24 | (var0[var1 + 1] & 0xFF) << 16 | (var0[var1 + 2] & 0xFF) << 8 | var0[var1 + 3] & 0xFF;
   }

   public static void writeInt32(byte[] var0, int var1, int var2, boolean var3) {
      if (var3) {
         var0[var1] = (byte)(var2 & 0xFF);
         var0[var1 + 1] = (byte)(var2 >>> 8 & 0xFF);
         var0[var1 + 2] = (byte)(var2 >>> 16 & 0xFF);
         var0[var1 + 3] = (byte)(var2 >>> 24 & 0xFF);
      } else {
         var0[var1] = (byte)(var2 >>> 24 & 0xFF);
         var0[var1 + 1] = (byte)(var2 >>> 16 & 0xFF);
         var0[var1 + 2] = (byte)(var2 >>> 8 & 0xFF);
         var0[var1 + 3] = (byte)(var2 & 0xFF);
      }
   }

   public static long readUint32Primitive(byte[] var0, int var1, boolean var2) {
      return var2
         ? (var0[var1] & 255L | (var0[var1 + 1] & 255L) << 8 | (var0[var1 + 2] & 255L) << 16 | (var0[var1 + 3] & 255L) << 24) & 4294967295L
         : ((var0[var1] & 255L) << 24 | (var0[var1 + 1] & 255L) << 16 | (var0[var1 + 2] & 255L) << 8 | var0[var1 + 3] & 255L) & 4294967295L;
   }

   public static void writeUint32(byte[] var0, int var1, long var2, boolean var4) {
      if (var4) {
         var0[var1] = (byte)(var2 & 255L);
         var0[var1 + 1] = (byte)(var2 >>> 8 & 255L);
         var0[var1 + 2] = (byte)(var2 >>> 16 & 255L);
         var0[var1 + 3] = (byte)(var2 >>> 24 & 255L);
      } else {
         var0[var1] = (byte)(var2 >>> 24 & 255L);
         var0[var1 + 1] = (byte)(var2 >>> 16 & 255L);
         var0[var1 + 2] = (byte)(var2 >>> 8 & 255L);
         var0[var1 + 3] = (byte)(var2 & 255L);
      }
   }

   public static Object readUint32(byte[] var0, int var1, boolean var2) {
      return readUint32Primitive(var0, var1, var2);
   }

   public static long readUint64Primitive(byte[] var0, int var1, boolean var2) {
      return var2
         ? var0[var1] & 255L
            | (var0[var1 + 1] & 255L) << 8
            | (var0[var1 + 2] & 255L) << 16
            | (var0[var1 + 3] & 255L) << 24
            | (var0[var1 + 4] & 255L) << 32
            | (var0[var1 + 5] & 255L) << 40
            | (var0[var1 + 6] & 255L) << 48
            | (var0[var1 + 7] & 255L) << 56
         : (var0[var1] & 255L) << 56
            | (var0[var1 + 1] & 255L) << 48
            | (var0[var1 + 2] & 255L) << 40
            | (var0[var1 + 3] & 255L) << 32
            | (var0[var1 + 4] & 255L) << 24
            | (var0[var1 + 5] & 255L) << 16
            | (var0[var1 + 6] & 255L) << 8
            | (var0[var1 + 7] & 255L) << 0;
   }

   public static void writeUint64(byte[] var0, int var1, long var2, boolean var4) {
      if (var4) {
         var0[var1] = (byte)(var2 & 255L);
         var0[var1 + 1] = (byte)(var2 >>> 8 & 255L);
         var0[var1 + 2] = (byte)(var2 >>> 16 & 255L);
         var0[var1 + 3] = (byte)(var2 >>> 24 & 255L);
         var0[var1 + 4] = (byte)(var2 >>> 32 & 255L);
         var0[var1 + 5] = (byte)(var2 >>> 40 & 255L);
         var0[var1 + 6] = (byte)(var2 >>> 48 & 255L);
         var0[var1 + 7] = (byte)(var2 >>> 56 & 255L);
      } else {
         var0[var1] = (byte)(var2 >>> 56 & 255L);
         var0[var1 + 1] = (byte)(var2 >>> 48 & 255L);
         var0[var1 + 2] = (byte)(var2 >>> 40 & 255L);
         var0[var1 + 3] = (byte)(var2 >>> 32 & 255L);
         var0[var1 + 4] = (byte)(var2 >>> 24 & 255L);
         var0[var1 + 5] = (byte)(var2 >>> 16 & 255L);
         var0[var1 + 6] = (byte)(var2 >>> 8 & 255L);
         var0[var1 + 7] = (byte)(var2 & 255L);
      }
   }

   public static Float readFloat32(byte[] var0, int var1, boolean var2) {
      long var3 = readUint32Primitive(var0, var1, var2);
      return Float.intBitsToFloat((int)var3);
   }

   public static void writeFloat32(byte[] var0, int var1, double var2, boolean var4) {
      long var5 = Float.floatToIntBits((float)var2);
      writeUint32(var0, var1, var5, var4);
   }

   public static Double readFloat64(byte[] var0, int var1, boolean var2) {
      long var3 = readUint64Primitive(var0, var1, var2);
      return Double.longBitsToDouble(var3);
   }

   public static void writeFloat64(byte[] var0, int var1, double var2, boolean var4) {
      long var5 = Double.doubleToLongBits(var2);
      writeUint64(var0, var1, var5, var4);
   }
}
