package org.mozilla.javascript;

final class NativeNumber extends IdScriptableObject {
   private static final long serialVersionUID = 3504516769741512101L;
   public static final double MAX_SAFE_INTEGER = 9.007199254740991E15;
   private static final Object NUMBER_TAG = "Number";
   private static final int MAX_PRECISION = 100;
   private static final double MIN_SAFE_INTEGER = -9.007199254740991E15;
   private static final double EPSILON = 2.220446E-16F;
   private static final int ConstructorId_isFinite = -1;
   private static final int ConstructorId_isNaN = -2;
   private static final int ConstructorId_isInteger = -3;
   private static final int ConstructorId_isSafeInteger = -4;
   private static final int Id_constructor = 1;
   private static final int Id_toString = 2;
   private static final int Id_toLocaleString = 3;
   private static final int Id_toSource = 4;
   private static final int Id_valueOf = 5;
   private static final int Id_toFixed = 6;
   private static final int Id_toExponential = 7;
   private static final int Id_toPrecision = 8;
   private static final int MAX_PROTOTYPE_ID = 8;
   private double doubleValue;

   static void init(Scriptable var0, boolean var1) {
      NativeNumber var2 = new NativeNumber(0.0);
      var2.exportAsJSClass(8, var0, var1);
   }

   NativeNumber(double var1) {
      this.doubleValue = var1;
   }

   @Override
   public String getClassName() {
      return "Number";
   }

   @Override
   protected void fillConstructorProperties(IdFunctionObject var1) {
      byte var2 = 7;
      var1.defineProperty("NaN", ScriptRuntime.NaNobj, 7);
      var1.defineProperty("POSITIVE_INFINITY", ScriptRuntime.wrapNumber(Double.POSITIVE_INFINITY), 7);
      var1.defineProperty("NEGATIVE_INFINITY", ScriptRuntime.wrapNumber(Double.NEGATIVE_INFINITY), 7);
      var1.defineProperty("MAX_VALUE", ScriptRuntime.wrapNumber(Double.MAX_VALUE), 7);
      var1.defineProperty("MIN_VALUE", ScriptRuntime.wrapNumber(Double.MIN_VALUE), 7);
      var1.defineProperty("MAX_SAFE_INTEGER", ScriptRuntime.wrapNumber(9.007199254740991E15), 7);
      var1.defineProperty("MIN_SAFE_INTEGER", ScriptRuntime.wrapNumber(-9.007199254740991E15), 7);
      var1.defineProperty("EPSILON", ScriptRuntime.wrapNumber(2.220446E-16F), 7);
      this.addIdFunctionProperty(var1, NUMBER_TAG, -1, "isFinite", 1);
      this.addIdFunctionProperty(var1, NUMBER_TAG, -2, "isNaN", 1);
      this.addIdFunctionProperty(var1, NUMBER_TAG, -3, "isInteger", 1);
      this.addIdFunctionProperty(var1, NUMBER_TAG, -4, "isSafeInteger", 1);
      Object var3 = ScriptRuntime.getTopLevelProp(var1, "parseFloat");
      if (var3 instanceof IdFunctionObject) {
         ((IdFunctionObject)var3).addAsProperty(var1);
      }

      Object var4 = ScriptRuntime.getTopLevelProp(var1, "parseInt");
      if (var4 instanceof IdFunctionObject) {
         ((IdFunctionObject)var4).addAsProperty(var1);
      }

      super.fillConstructorProperties(var1);
   }

   @Override
   protected void initPrototypeId(int var1) {
      String var2;
      byte var3;
      switch (var1) {
         case 1:
            var3 = 1;
            var2 = "constructor";
            break;
         case 2:
            var3 = 1;
            var2 = "toString";
            break;
         case 3:
            var3 = 1;
            var2 = "toLocaleString";
            break;
         case 4:
            var3 = 0;
            var2 = "toSource";
            break;
         case 5:
            var3 = 0;
            var2 = "valueOf";
            break;
         case 6:
            var3 = 1;
            var2 = "toFixed";
            break;
         case 7:
            var3 = 1;
            var2 = "toExponential";
            break;
         case 8:
            var3 = 1;
            var2 = "toPrecision";
            break;
         default:
            throw new IllegalArgumentException(String.valueOf(var1));
      }

      this.initPrototypeMethod(NUMBER_TAG, var1, var2, var3);
   }

   @Override
   public Object execIdCall(IdFunctionObject var1, Context var2, Scriptable var3, Scriptable var4, Object[] var5) {
      if (!var1.hasTag(NUMBER_TAG)) {
         return super.execIdCall(var1, var2, var3, var4, var5);
      }

      int var6 = var1.methodId();
      if (var6 == 1) {
         double var10 = var5.length >= 1 ? ScriptRuntime.toNumeric(var5[0]).doubleValue() : 0.0;
         return var4 == null ? new NativeNumber(var10) : ScriptRuntime.wrapNumber(var10);
      }

      if (var6 < 1) {
         return execConstructorCall(var6, var5);
      }

      double var7 = ensureType(var4, NativeNumber.class, var1).doubleValue;
      switch (var6) {
         case 2:
         case 3:
            int var11 = var5.length != 0 && !Undefined.isUndefined(var5[0]) ? ScriptRuntime.toInt32(var5[0]) : 10;
            return ScriptRuntime.numberToString(var7, var11);
         case 4:
            return "(new Number(" + ScriptRuntime.toString(var7) + "))";
         case 5:
            return ScriptRuntime.wrapNumber(var7);
         case 6:
            int var9 = var2.version < 200 ? -20 : 0;
            return num_to(var7, var5, 2, 2, var9, 0);
         case 7:
            if (Double.isNaN(var7)) {
               return "NaN";
            } else {
               if (Double.isInfinite(var7)) {
                  if (var7 >= 0.0) {
                     return "Infinity";
                  }

                  return "-Infinity";
               }

               return num_to(var7, var5, 1, 3, 0, 1);
            }
         case 8:
            if (var5.length != 0 && !Undefined.isUndefined(var5[0])) {
               if (Double.isNaN(var7)) {
                  return "NaN";
               }

               if (Double.isInfinite(var7)) {
                  if (var7 >= 0.0) {
                     return "Infinity";
                  }

                  return "-Infinity";
               }

               return num_to(var7, var5, 0, 4, 1, 0);
            }

            return ScriptRuntime.numberToString(var7, 10);
         default:
            throw new IllegalArgumentException(String.valueOf(var6));
      }
   }

   private static Object execConstructorCall(int var0, Object[] var1) {
      switch (var0) {
         case -4:
            if (var1.length != 0 && Undefined.instance != var1[0]) {
               if (var1[0] instanceof Number) {
                  return isSafeInteger((Number)var1[0]);
               }

               return Boolean.FALSE;
            }

            return Boolean.FALSE;
         case -3:
            if (var1.length != 0 && !Undefined.isUndefined(var1[0])) {
               if (var1[0] instanceof Number) {
                  return isInteger((Number)var1[0]);
               }

               return Boolean.FALSE;
            }

            return Boolean.FALSE;
         case -2:
            if (var1.length != 0 && !Undefined.isUndefined(var1[0])) {
               if (var1[0] instanceof Number) {
                  return isNaN((Number)var1[0]);
               }

               return Boolean.FALSE;
            }

            return Boolean.FALSE;
         case -1:
            if (var1.length != 0 && !Undefined.isUndefined(var1[0])) {
               if (var1[0] instanceof Number) {
                  return isFinite(var1[0]);
               }

               return Boolean.FALSE;
            }

            return Boolean.FALSE;
         default:
            throw new IllegalArgumentException(String.valueOf(var0));
      }
   }

   @Override
   public String toString() {
      return ScriptRuntime.numberToString(this.doubleValue, 10);
   }

   private static String num_to(double var0, Object[] var2, int var3, int var4, int var5, int var6) {
      int var7;
      if (var2.length == 0) {
         var7 = 0;
         var4 = var3;
      } else {
         double var8 = ScriptRuntime.toInteger(var2[0]);
         if (var8 < var5 || var8 > 100.0) {
            String var10 = ScriptRuntime.getMessageById("msg.bad.precision", ScriptRuntime.toString(var2[0]));
            throw ScriptRuntime.rangeError(var10);
         }

         var7 = ScriptRuntime.toInt32(var8);
      }

      StringBuilder var11 = new StringBuilder();
      DToA.JS_dtostr(var11, var4, var7 + var6, var0);
      return var11.toString();
   }

   static Object isFinite(Object var0) {
      double var1 = ScriptRuntime.toNumber(var0);
      Double var3 = var1;
      return ScriptRuntime.wrapBoolean(!var3.isInfinite() && !var3.isNaN());
   }

   private static Boolean isNaN(Number var0) {
      if (var0 instanceof Double) {
         return ((Double)var0).isNaN();
      }

      double var1 = var0.doubleValue();
      return Double.isNaN(var1);
   }

   private static boolean isInteger(Number var0) {
      return var0 instanceof Double ? isDoubleInteger((Double)var0) : isDoubleInteger(var0.doubleValue());
   }

   private static boolean isDoubleInteger(Double var0) {
      return !var0.isInfinite() && !var0.isNaN() && Math.floor(var0) == var0;
   }

   private static boolean isDoubleInteger(double var0) {
      return !Double.isInfinite(var0) && !Double.isNaN(var0) && Math.floor(var0) == var0;
   }

   private static boolean isSafeInteger(Number var0) {
      return var0 instanceof Double ? isDoubleSafeInteger((Double)var0) : isDoubleSafeInteger(var0.doubleValue());
   }

   private static boolean isDoubleSafeInteger(Double var0) {
      return isDoubleInteger(var0) && var0 <= 9.007199254740991E15 && var0 >= -9.007199254740991E15;
   }

   private static boolean isDoubleSafeInteger(double var0) {
      return isDoubleInteger(var0) && var0 <= 9.007199254740991E15 && var0 >= -9.007199254740991E15;
   }

   @Override
   protected int findPrototypeId(String var1) {
      byte var2;
      switch (var1) {
         case "constructor":
            var2 = 1;
            break;
         case "toString":
            var2 = 2;
            break;
         case "toLocaleString":
            var2 = 3;
            break;
         case "toSource":
            var2 = 4;
            break;
         case "valueOf":
            var2 = 5;
            break;
         case "toFixed":
            var2 = 6;
            break;
         case "toExponential":
            var2 = 7;
            break;
         case "toPrecision":
            var2 = 8;
            break;
         default:
            var2 = 0;
      }

      return var2;
   }
}
