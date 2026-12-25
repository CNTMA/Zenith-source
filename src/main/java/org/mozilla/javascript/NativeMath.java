package org.mozilla.javascript;

final class NativeMath extends ScriptableObject {
   private static final long serialVersionUID = -8838847185801131569L;
   private static final String MATH_TAG = "Math";
   private static final double LOG2E = 1.4426950408889634;
   private static final Double Double32 = 32.0;

   static void init(Scriptable var0, boolean var1) {
      NativeMath var2 = new NativeMath();
      var2.setPrototype(getObjectPrototype(var0));
      var2.setParentScope(var0);
      var2.defineProperty("toSource", "Math", 7);
      var2.defineProperty(var0, "abs", 1, NativeMath::abs, 2, 3);
      var2.defineProperty(var0, "acos", 1, NativeMath::acos, 2, 3);
      var2.defineProperty(var0, "acosh", 1, NativeMath::acosh, 2, 3);
      var2.defineProperty(var0, "asin", 1, NativeMath::asin, 2, 3);
      var2.defineProperty(var0, "asinh", 1, NativeMath::asinh, 2, 3);
      var2.defineProperty(var0, "atan", 1, NativeMath::atan, 2, 3);
      var2.defineProperty(var0, "atanh", 1, NativeMath::atanh, 2, 3);
      var2.defineProperty(var0, "atan2", 2, NativeMath::atan2, 2, 3);
      var2.defineProperty(var0, "cbrt", 1, NativeMath::cbrt, 2, 3);
      var2.defineProperty(var0, "ceil", 1, NativeMath::ceil, 2, 3);
      var2.defineProperty(var0, "clz32", 1, NativeMath::clz32, 2, 3);
      var2.defineProperty(var0, "cos", 1, NativeMath::cos, 2, 3);
      var2.defineProperty(var0, "cosh", 1, NativeMath::cosh, 2, 3);
      var2.defineProperty(var0, "exp", 1, NativeMath::exp, 2, 3);
      var2.defineProperty(var0, "expm1", 1, NativeMath::expm1, 2, 3);
      var2.defineProperty(var0, "floor", 1, NativeMath::floor, 2, 3);
      var2.defineProperty(var0, "fround", 1, NativeMath::fround, 2, 3);
      var2.defineProperty(var0, "hypot", 2, NativeMath::hypot, 2, 3);
      var2.defineProperty(var0, "imul", 2, NativeMath::imul, 2, 3);
      var2.defineProperty(var0, "log", 1, NativeMath::log, 2, 3);
      var2.defineProperty(var0, "log1p", 1, NativeMath::log1p, 2, 3);
      var2.defineProperty(var0, "log10", 1, NativeMath::log10, 2, 3);
      var2.defineProperty(var0, "log2", 1, NativeMath::log2, 2, 3);
      var2.defineProperty(var0, "max", 2, NativeMath::max, 2, 3);
      var2.defineProperty(var0, "min", 2, NativeMath::min, 2, 3);
      var2.defineProperty(var0, "pow", 2, NativeMath::pow, 2, 3);
      var2.defineProperty(var0, "random", 0, NativeMath::random, 2, 3);
      var2.defineProperty(var0, "round", 1, NativeMath::round, 2, 3);
      var2.defineProperty(var0, "sign", 1, NativeMath::sign, 2, 3);
      var2.defineProperty(var0, "sin", 1, NativeMath::sin, 2, 3);
      var2.defineProperty(var0, "sinh", 1, NativeMath::sinh, 2, 3);
      var2.defineProperty(var0, "sqrt", 1, NativeMath::sqrt, 2, 3);
      var2.defineProperty(var0, "tan", 1, NativeMath::tan, 2, 3);
      var2.defineProperty(var0, "tanh", 1, NativeMath::tanh, 2, 3);
      var2.defineProperty(var0, "trunc", 1, NativeMath::trunc, 2, 3);
      var2.defineProperty("E", Math.E, 7);
      var2.defineProperty("PI", Math.PI, 7);
      var2.defineProperty("LN10", 2.302585092994046, 7);
      var2.defineProperty("LN2", 0.6931471805599453, 7);
      var2.defineProperty("LOG2E", 1.4426950408889634, 7);
      var2.defineProperty("LOG10E", 0.4342944819032518, 7);
      var2.defineProperty("SQRT1_2", 0.7071067811865476, 7);
      var2.defineProperty("SQRT2", 1.4142135623730951, 7);
      var2.defineProperty(SymbolKey.TO_STRING_TAG, "Math", 3);
      ScriptableObject.defineProperty(var0, "Math", var2, 2);
      if (var1) {
         var2.sealObject();
      }
   }

   private NativeMath() {
   }

   @Override
   public String getClassName() {
      return "Math";
   }

   private static Object abs(Context var0, Scriptable var1, Scriptable var2, Object[] var3) {
      double var4 = ScriptRuntime.toNumber(var3, 0);
      var4 = var4 == 0.0 ? 0.0 : (var4 < 0.0 ? -var4 : var4);
      return ScriptRuntime.wrapNumber(var4);
   }

   private static Object acos(Context var0, Scriptable var1, Scriptable var2, Object[] var3) {
      double var4 = ScriptRuntime.toNumber(var3, 0);
      if (!Double.isNaN(var4) && -1.0 <= var4 && var4 <= 1.0) {
         var4 = Math.acos(var4);
      } else {
         var4 = Double.NaN;
      }

      return ScriptRuntime.wrapNumber(var4);
   }

   private static Object acosh(Context var0, Scriptable var1, Scriptable var2, Object[] var3) {
      double var4 = ScriptRuntime.toNumber(var3, 0);
      return !Double.isNaN(var4) ? Math.log(var4 + Math.sqrt(var4 * var4 - 1.0)) : ScriptRuntime.NaNobj;
   }

   private static Object asin(Context var0, Scriptable var1, Scriptable var2, Object[] var3) {
      double var4 = ScriptRuntime.toNumber(var3, 0);
      if (!Double.isNaN(var4) && -1.0 <= var4 && var4 <= 1.0) {
         var4 = Math.asin(var4);
      } else {
         var4 = Double.NaN;
      }

      return ScriptRuntime.wrapNumber(var4);
   }

   private static Object asinh(Context var0, Scriptable var1, Scriptable var2, Object[] var3) {
      double var4 = ScriptRuntime.toNumber(var3, 0);
      if (Double.isInfinite(var4)) {
         return var4;
      }

      if (!Double.isNaN(var4)) {
         if (var4 == 0.0) {
            return 1.0 / var4 > 0.0 ? ScriptRuntime.zeroObj : ScriptRuntime.negativeZeroObj;
         } else {
            return Math.log(var4 + Math.sqrt(var4 * var4 + 1.0));
         }
      } else {
         return ScriptRuntime.NaNobj;
      }
   }

   private static Object atan(Context var0, Scriptable var1, Scriptable var2, Object[] var3) {
      double var4 = ScriptRuntime.toNumber(var3, 0);
      var4 = Math.atan(var4);
      return ScriptRuntime.wrapNumber(var4);
   }

   private static Object atanh(Context var0, Scriptable var1, Scriptable var2, Object[] var3) {
      double var4 = ScriptRuntime.toNumber(var3, 0);
      if (Double.isNaN(var4) || !(-1.0 <= var4) || !(var4 <= 1.0)) {
         return ScriptRuntime.NaNobj;
      } else if (var4 == 0.0) {
         return 1.0 / var4 > 0.0 ? ScriptRuntime.zeroObj : ScriptRuntime.negativeZeroObj;
      } else {
         return 0.5 * Math.log((1.0 + var4) / (1.0 - var4));
      }
   }

   private static Object atan2(Context var0, Scriptable var1, Scriptable var2, Object[] var3) {
      double var4 = ScriptRuntime.toNumber(var3, 0);
      var4 = Math.atan2(var4, ScriptRuntime.toNumber(var3, 1));
      return ScriptRuntime.wrapNumber(var4);
   }

   private static Object cbrt(Context var0, Scriptable var1, Scriptable var2, Object[] var3) {
      double var4 = ScriptRuntime.toNumber(var3, 0);
      var4 = Math.cbrt(var4);
      return ScriptRuntime.wrapNumber(var4);
   }

   private static Object ceil(Context var0, Scriptable var1, Scriptable var2, Object[] var3) {
      double var4 = ScriptRuntime.toNumber(var3, 0);
      var4 = Math.ceil(var4);
      return ScriptRuntime.wrapNumber(var4);
   }

   private static Object clz32(Context var0, Scriptable var1, Scriptable var2, Object[] var3) {
      double var4 = ScriptRuntime.toNumber(var3, 0);
      if (var4 != 0.0 && !Double.isNaN(var4) && !Double.isInfinite(var4)) {
         long var6 = ScriptRuntime.toUint32(var4);
         if (var6 == 0L) {
            return Double32;
         }

         int var8 = 0;
         if ((var6 & -65536L) != 0L) {
            var8 += 16;
            var6 >>>= 16;
         }

         if ((var6 & 65280L) != 0L) {
            var8 += 8;
            var6 >>>= 8;
         }

         if ((var6 & 240L) != 0L) {
            var8 += 4;
            var6 >>>= 4;
         }

         if ((var6 & 12L) != 0L) {
            var8 += 2;
            var6 >>>= 2;
         }

         if ((var6 & 2L) != 0L) {
            var8++;
            var6 >>>= 1;
         }

         if ((var6 & 1L) != 0L) {
            var8++;
         }

         return (double)(32 - var8);
      } else {
         return Double32;
      }
   }

   private static Object cos(Context var0, Scriptable var1, Scriptable var2, Object[] var3) {
      double var4 = ScriptRuntime.toNumber(var3, 0);
      var4 = Double.isInfinite(var4) ? Double.NaN : Math.cos(var4);
      return ScriptRuntime.wrapNumber(var4);
   }

   private static Object cosh(Context var0, Scriptable var1, Scriptable var2, Object[] var3) {
      double var4 = ScriptRuntime.toNumber(var3, 0);
      var4 = Math.cosh(var4);
      return ScriptRuntime.wrapNumber(var4);
   }

   private static Object exp(Context var0, Scriptable var1, Scriptable var2, Object[] var3) {
      double var4 = ScriptRuntime.toNumber(var3, 0);
      var4 = var4 == Double.POSITIVE_INFINITY ? var4 : (var4 == Double.NEGATIVE_INFINITY ? 0.0 : Math.exp(var4));
      return ScriptRuntime.wrapNumber(var4);
   }

   private static Object expm1(Context var0, Scriptable var1, Scriptable var2, Object[] var3) {
      double var4 = ScriptRuntime.toNumber(var3, 0);
      var4 = Math.expm1(var4);
      return ScriptRuntime.wrapNumber(var4);
   }

   private static Object floor(Context var0, Scriptable var1, Scriptable var2, Object[] var3) {
      double var4 = ScriptRuntime.toNumber(var3, 0);
      var4 = Math.floor(var4);
      return ScriptRuntime.wrapNumber(var4);
   }

   private static Object fround(Context var0, Scriptable var1, Scriptable var2, Object[] var3) {
      double var4 = ScriptRuntime.toNumber(var3, 0);
      var4 = (float)var4;
      return ScriptRuntime.wrapNumber(var4);
   }

   private static Object hypot(Context var0, Scriptable var1, Scriptable var2, Object[] var3) {
      if (var3 == null) {
         return 0.0;
      }

      double var4 = 0.0;
      boolean var6 = false;
      boolean var7 = false;

      for (Object var11 : var3) {
         double var12 = ScriptRuntime.toNumber(var11);
         if (Double.isNaN(var12)) {
            var6 = true;
         } else if (Double.isInfinite(var12)) {
            var7 = true;
         } else {
            var4 += var12 * var12;
         }
      }

      if (var7) {
         return Double.POSITIVE_INFINITY;
      } else {
         return var6 ? Double.NaN : Math.sqrt(var4);
      }
   }

   private static Object imul(Context var0, Scriptable var1, Scriptable var2, Object[] var3) {
      if (var3 == null) {
         return 0;
      }

      int var4 = ScriptRuntime.toInt32(var3, 0);
      int var5 = ScriptRuntime.toInt32(var3, 1);
      return ScriptRuntime.wrapNumber(var4 * var5);
   }

   private static Object log(Context var0, Scriptable var1, Scriptable var2, Object[] var3) {
      double var4 = ScriptRuntime.toNumber(var3, 0);
      var4 = var4 < 0.0 ? Double.NaN : Math.log(var4);
      return ScriptRuntime.wrapNumber(var4);
   }

   private static Object log1p(Context var0, Scriptable var1, Scriptable var2, Object[] var3) {
      double var4 = ScriptRuntime.toNumber(var3, 0);
      var4 = Math.log1p(var4);
      return ScriptRuntime.wrapNumber(var4);
   }

   private static Object log10(Context var0, Scriptable var1, Scriptable var2, Object[] var3) {
      double var4 = ScriptRuntime.toNumber(var3, 0);
      var4 = Math.log10(var4);
      return ScriptRuntime.wrapNumber(var4);
   }

   private static Object log2(Context var0, Scriptable var1, Scriptable var2, Object[] var3) {
      double var4 = ScriptRuntime.toNumber(var3, 0);
      var4 = var4 < 0.0 ? Double.NaN : Math.log(var4) * 1.4426950408889634;
      return ScriptRuntime.wrapNumber(var4);
   }

   private static Object max(Context var0, Scriptable var1, Scriptable var2, Object[] var3) {
      double var4 = Double.NEGATIVE_INFINITY;

      for (int var6 = 0; var6 != var3.length; var6++) {
         double var7 = ScriptRuntime.toNumber(var3[var6]);
         var4 = Math.max(var4, var7);
      }

      return ScriptRuntime.wrapNumber(var4);
   }

   private static Object min(Context var0, Scriptable var1, Scriptable var2, Object[] var3) {
      double var4 = Double.POSITIVE_INFINITY;

      for (int var6 = 0; var6 != var3.length; var6++) {
         double var7 = ScriptRuntime.toNumber(var3[var6]);
         var4 = Math.min(var4, var7);
      }

      return ScriptRuntime.wrapNumber(var4);
   }

   private static Object pow(Context var0, Scriptable var1, Scriptable var2, Object[] var3) {
      double var4 = ScriptRuntime.toNumber(var3, 0);
      double var6 = ScriptRuntime.toNumber(var3, 1);
      double var8;
      if (Double.isNaN(var6)) {
         var8 = var6;
      } else if (var6 == 0.0) {
         var8 = 1.0;
      } else if (var4 == 0.0) {
         if (1.0 / var4 > 0.0) {
            var8 = var6 > 0.0 ? 0.0 : Double.POSITIVE_INFINITY;
         } else {
            long var10 = (long)var6;
            if (var10 == var6 && (var10 & 1L) != 0L) {
               var8 = var6 > 0.0 ? -0.0 : Double.NEGATIVE_INFINITY;
            } else {
               var8 = var6 > 0.0 ? 0.0 : Double.POSITIVE_INFINITY;
            }
         }
      } else {
         var8 = Math.pow(var4, var6);
         if (Double.isNaN(var8)) {
            if (var6 == Double.POSITIVE_INFINITY) {
               if (var4 < -1.0 || 1.0 < var4) {
                  var8 = Double.POSITIVE_INFINITY;
               } else if (-1.0 < var4 && var4 < 1.0) {
                  var8 = 0.0;
               }
            } else if (var6 == Double.NEGATIVE_INFINITY) {
               if (var4 < -1.0 || 1.0 < var4) {
                  var8 = 0.0;
               } else if (-1.0 < var4 && var4 < 1.0) {
                  var8 = Double.POSITIVE_INFINITY;
               }
            } else if (var4 == Double.POSITIVE_INFINITY) {
               var8 = var6 > 0.0 ? Double.POSITIVE_INFINITY : 0.0;
            } else if (var4 == Double.NEGATIVE_INFINITY) {
               long var12 = (long)var6;
               if (var12 == var6 && (var12 & 1L) != 0L) {
                  var8 = var6 > 0.0 ? Double.NEGATIVE_INFINITY : -0.0;
               } else {
                  var8 = var6 > 0.0 ? Double.POSITIVE_INFINITY : 0.0;
               }
            }
         }
      }

      return ScriptRuntime.wrapNumber(var8);
   }

   private static Object random(Context var0, Scriptable var1, Scriptable var2, Object[] var3) {
      return ScriptRuntime.wrapNumber(Math.random());
   }

   private static Object round(Context var0, Scriptable var1, Scriptable var2, Object[] var3) {
      double var4 = ScriptRuntime.toNumber(var3, 0);
      if (!Double.isNaN(var4) && !Double.isInfinite(var4)) {
         long var6 = Math.round(var4);
         if (var6 != 0L) {
            var4 = var6;
         } else if (var4 < 0.0) {
            var4 = ScriptRuntime.negativeZero;
         } else if (var4 != 0.0) {
            var4 = 0.0;
         }
      }

      return ScriptRuntime.wrapNumber(var4);
   }

   private static Object sign(Context var0, Scriptable var1, Scriptable var2, Object[] var3) {
      double var4 = ScriptRuntime.toNumber(var3, 0);
      if (!Double.isNaN(var4)) {
         if (var4 == 0.0) {
            return 1.0 / var4 > 0.0 ? ScriptRuntime.zeroObj : ScriptRuntime.negativeZeroObj;
         } else {
            return Math.signum(var4);
         }
      } else {
         return ScriptRuntime.NaNobj;
      }
   }

   private static Object sin(Context var0, Scriptable var1, Scriptable var2, Object[] var3) {
      double var4 = ScriptRuntime.toNumber(var3, 0);
      var4 = Double.isInfinite(var4) ? Double.NaN : Math.sin(var4);
      return ScriptRuntime.wrapNumber(var4);
   }

   private static Object sinh(Context var0, Scriptable var1, Scriptable var2, Object[] var3) {
      double var4 = ScriptRuntime.toNumber(var3, 0);
      var4 = Math.sinh(var4);
      return ScriptRuntime.wrapNumber(var4);
   }

   private static Object sqrt(Context var0, Scriptable var1, Scriptable var2, Object[] var3) {
      double var4 = ScriptRuntime.toNumber(var3, 0);
      var4 = Math.sqrt(var4);
      return ScriptRuntime.wrapNumber(var4);
   }

   private static Object tan(Context var0, Scriptable var1, Scriptable var2, Object[] var3) {
      double var4 = ScriptRuntime.toNumber(var3, 0);
      var4 = Math.tan(var4);
      return ScriptRuntime.wrapNumber(var4);
   }

   private static Object tanh(Context var0, Scriptable var1, Scriptable var2, Object[] var3) {
      double var4 = ScriptRuntime.toNumber(var3, 0);
      var4 = Math.tanh(var4);
      return ScriptRuntime.wrapNumber(var4);
   }

   private static Object trunc(Context var0, Scriptable var1, Scriptable var2, Object[] var3) {
      double var4 = ScriptRuntime.toNumber(var3, 0);
      var4 = var4 < 0.0 ? Math.ceil(var4) : Math.floor(var4);
      return ScriptRuntime.wrapNumber(var4);
   }
}
