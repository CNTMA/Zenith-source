package org.mozilla.javascript.typedarrays;

import org.mozilla.javascript.ScriptRuntime;

public class Conversions {
   public static int toInt8(Object var0) {
      return (byte)ScriptRuntime.toInt32(var0);
   }

   public static int toUint8(Object var0) {
      return ScriptRuntime.toInt32(var0) & 0xFF;
   }

   public static int toUint8Clamp(Object var0) {
      double var1 = ScriptRuntime.toNumber(var0);
      if (var1 <= 0.0) {
         return 0;
      } else if (var1 >= 255.0) {
         return 255;
      } else {
         double var3 = Math.floor(var1);
         if (var3 + 0.5 < var1) {
            return (int)(var3 + 1.0);
         } else if (var1 < var3 + 0.5) {
            return (int)var3;
         } else {
            return (int)var3 % 2 != 0 ? (int)var3 + 1 : (int)var3;
         }
      }
   }

   public static int toInt16(Object var0) {
      return (short)ScriptRuntime.toInt32(var0);
   }

   public static int toUint16(Object var0) {
      return ScriptRuntime.toInt32(var0) & 65535;
   }

   public static int toInt32(Object var0) {
      return ScriptRuntime.toInt32(var0);
   }

   public static long toUint32(Object var0) {
      return ScriptRuntime.toUint32(var0);
   }
}
