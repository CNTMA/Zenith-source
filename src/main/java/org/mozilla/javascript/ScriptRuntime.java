package org.mozilla.javascript;

import java.io.Serializable;
import java.lang.reflect.Constructor;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.MathContext;
import java.text.MessageFormat;
import java.util.Arrays;
import java.util.Locale;
import java.util.MissingResourceException;
import java.util.Optional;
import java.util.ResourceBundle;
import java.util.function.BiConsumer;
import org.mozilla.javascript.v8dtoa.DoubleConversion;
import org.mozilla.javascript.v8dtoa.FastDtoa;
import org.mozilla.javascript.xml.XMLLib;
import org.mozilla.javascript.xml.XMLObject;

public class ScriptRuntime {
   public static final Class<?> BooleanClass = Kit.classOrNull("java.lang.Boolean");
   public static final Class<?> ByteClass = Kit.classOrNull("java.lang.Byte");
   public static final Class<?> CharacterClass = Kit.classOrNull("java.lang.Character");
   public static final Class<?> ClassClass = Kit.classOrNull("java.lang.Class");
   public static final Class<?> DoubleClass = Kit.classOrNull("java.lang.Double");
   public static final Class<?> FloatClass = Kit.classOrNull("java.lang.Float");
   public static final Class<?> IntegerClass = Kit.classOrNull("java.lang.Integer");
   public static final Class<?> LongClass = Kit.classOrNull("java.lang.Long");
   public static final Class<?> NumberClass = Kit.classOrNull("java.lang.Number");
   public static final Class<?> ObjectClass = Kit.classOrNull("java.lang.Object");
   public static final Class<?> ShortClass = Kit.classOrNull("java.lang.Short");
   public static final Class<?> StringClass = Kit.classOrNull("java.lang.String");
   public static final Class<?> DateClass = Kit.classOrNull("java.util.Date");
   public static final Class<?> BigIntegerClass = Kit.classOrNull("java.math.BigInteger");
   public static final Class<?> ContextClass = Kit.classOrNull("org.mozilla.javascript.Context");
   public static final Class<?> ContextFactoryClass = Kit.classOrNull("org.mozilla.javascript.ContextFactory");
   public static final Class<?> FunctionClass = Kit.classOrNull("org.mozilla.javascript.Function");
   public static final Class<?> ScriptableObjectClass = Kit.classOrNull("org.mozilla.javascript.ScriptableObject");
   public static final Class<Scriptable> ScriptableClass = Scriptable.class;
   private static final Object LIBRARY_SCOPE_KEY = "LIBRARY_SCOPE";
   public static final double NaN = Double.NaN;
   public static final Double NaNobj = Double.NaN;
   public static final double negativeZero = Double.longBitsToDouble(Long.MIN_VALUE);
   public static final Double zeroObj = 0.0;
   public static final Double negativeZeroObj = -0.0;
   private static final String DEFAULT_NS_TAG = "__default_namespace__";
   public static final int ENUMERATE_KEYS = 0;
   public static final int ENUMERATE_VALUES = 1;
   public static final int ENUMERATE_ARRAY = 2;
   public static final int ENUMERATE_KEYS_NO_ITERATOR = 3;
   public static final int ENUMERATE_VALUES_NO_ITERATOR = 4;
   public static final int ENUMERATE_ARRAY_NO_ITERATOR = 5;
   public static final int ENUMERATE_VALUES_IN_ORDER = 6;
   public static final ScriptRuntime.MessageProvider messageProvider = new ScriptRuntime.DefaultMessageProvider();
   public static final Object[] emptyArgs = new Object[0];
   public static final String[] emptyStrings = new String[0];

   protected ScriptRuntime() {
   }

   @Deprecated
   public static BaseFunction typeErrorThrower() {
      return typeErrorThrower(Context.getCurrentContext());
   }

   public static BaseFunction typeErrorThrower(Context var0) {
      if (var0.typeErrorThrower == null) {
         BaseFunction var1 = new BaseFunction() {
            private static final long serialVersionUID = -5891740962154902286L;

            @Override
            public Object call(Context var1, Scriptable var2, Scriptable var3, Object[] var4) {
               throw ScriptRuntime.typeErrorById("msg.op.not.allowed");
            }

            @Override
            public int getLength() {
               return 0;
            }
         };
         setFunctionProtoAndParent(var1, var0, var0.topCallScope, false);
         var1.preventExtensions();
         var0.typeErrorThrower = var1;
      }

      return var0.typeErrorThrower;
   }

   public static boolean isRhinoRuntimeType(Class<?> var0) {
      return var0.isPrimitive()
         ? var0 != char.class
         : var0 == StringClass || var0 == BooleanClass || NumberClass.isAssignableFrom(var0) || ScriptableClass.isAssignableFrom(var0);
   }

   public static ScriptableObject initSafeStandardObjects(Context var0, ScriptableObject var1, boolean var2) {
      if (var1 == null) {
         var1 = new NativeObject();
      } else if (var1 instanceof TopLevel) {
         ((TopLevel)var1).clearCache();
      }

      var1.associateValue(LIBRARY_SCOPE_KEY, var1);
      new ClassCache().associate(var1);
      BaseFunction.init(var0, var1, var2);
      NativeObject.init(var1, var2);
      Scriptable var3 = ScriptableObject.getObjectPrototype(var1);
      Scriptable var4 = ScriptableObject.getClassPrototype(var1, "Function");
      var4.setPrototype(var3);
      if (var1.getPrototype() == null) {
         var1.setPrototype(var3);
      }

      NativeError.init(var1, var2);
      NativeGlobal.init(var0, var1, var2);
      NativeArray.init(var0, var1, var2);
      if (var0.getOptimizationLevel() > 0) {
         NativeArray.setMaximumInitialCapacity(200000);
      }

      NativeString.init(var1, var2);
      NativeBoolean.init(var1, var2);
      NativeNumber.init(var1, var2);
      NativeDate.init(var1, var2);
      NativeMath.init(var1, var2);
      NativeJSON.init(var1, var2);
      NativeWith.init(var1, var2);
      NativeCall.init(var1, var2);
      NativeScript.init(var0, var1, var2);
      NativeIterator.init(var0, var1, var2);
      NativeArrayIterator.init(var1, var2);
      NativeStringIterator.init(var1, var2);
      NativeJavaObject.init(var1, var2);
      NativeJavaMap.init(var1, var2);
      boolean var5 = var0.hasFeature(6) && var0.getE4xImplementationFactory() != null;
      new LazilyLoadedCtor(var1, "RegExp", "org.mozilla.javascript.regexp.NativeRegExp", var2, true);
      new LazilyLoadedCtor(var1, "Continuation", "org.mozilla.javascript.NativeContinuation", var2, true);
      if (var5) {
         String var6 = var0.getE4xImplementationFactory().getImplementationClassName();
         new LazilyLoadedCtor(var1, "XML", var6, var2, true);
         new LazilyLoadedCtor(var1, "XMLList", var6, var2, true);
         new LazilyLoadedCtor(var1, "Namespace", var6, var2, true);
         new LazilyLoadedCtor(var1, "QName", var6, var2, true);
      }

      if (var0.getLanguageVersion() >= 180 && var0.hasFeature(14) || var0.getLanguageVersion() >= 200) {
         new LazilyLoadedCtor(var1, "ArrayBuffer", "org.mozilla.javascript.typedarrays.NativeArrayBuffer", var2, true);
         new LazilyLoadedCtor(var1, "Int8Array", "org.mozilla.javascript.typedarrays.NativeInt8Array", var2, true);
         new LazilyLoadedCtor(var1, "Uint8Array", "org.mozilla.javascript.typedarrays.NativeUint8Array", var2, true);
         new LazilyLoadedCtor(var1, "Uint8ClampedArray", "org.mozilla.javascript.typedarrays.NativeUint8ClampedArray", var2, true);
         new LazilyLoadedCtor(var1, "Int16Array", "org.mozilla.javascript.typedarrays.NativeInt16Array", var2, true);
         new LazilyLoadedCtor(var1, "Uint16Array", "org.mozilla.javascript.typedarrays.NativeUint16Array", var2, true);
         new LazilyLoadedCtor(var1, "Int32Array", "org.mozilla.javascript.typedarrays.NativeInt32Array", var2, true);
         new LazilyLoadedCtor(var1, "Uint32Array", "org.mozilla.javascript.typedarrays.NativeUint32Array", var2, true);
         new LazilyLoadedCtor(var1, "Float32Array", "org.mozilla.javascript.typedarrays.NativeFloat32Array", var2, true);
         new LazilyLoadedCtor(var1, "Float64Array", "org.mozilla.javascript.typedarrays.NativeFloat64Array", var2, true);
         new LazilyLoadedCtor(var1, "DataView", "org.mozilla.javascript.typedarrays.NativeDataView", var2, true);
      }

      if (var0.getLanguageVersion() >= 200) {
         NativeSymbol.init(var0, var1, var2);
         NativeCollectionIterator.init(var1, "Set Iterator", var2);
         NativeCollectionIterator.init(var1, "Map Iterator", var2);
         NativeMap.init(var0, var1, var2);
         NativePromise.init(var0, var1, var2);
         NativeSet.init(var0, var1, var2);
         NativeWeakMap.init(var1, var2);
         NativeWeakSet.init(var1, var2);
         NativeBigInt.init(var1, var2);
      }

      if (var1 instanceof TopLevel) {
         ((TopLevel)var1).cacheBuiltins(var1, var2);
      }

      return var1;
   }

   public static ScriptableObject initStandardObjects(Context var0, ScriptableObject var1, boolean var2) {
      ScriptableObject var3 = initSafeStandardObjects(var0, var1, var2);
      new LazilyLoadedCtor(var3, "Packages", "org.mozilla.javascript.NativeJavaTopPackage", var2, true);
      new LazilyLoadedCtor(var3, "getClass", "org.mozilla.javascript.NativeJavaTopPackage", var2, true);
      new LazilyLoadedCtor(var3, "JavaAdapter", "org.mozilla.javascript.JavaAdapter", var2, true);
      new LazilyLoadedCtor(var3, "JavaImporter", "org.mozilla.javascript.ImporterTopLevel", var2, true);

      for (String var7 : getTopPackageNames()) {
         new LazilyLoadedCtor(var3, var7, "org.mozilla.javascript.NativeJavaTopPackage", var2, true);
      }

      return var3;
   }

   static String[] getTopPackageNames() {
      return "Dalvik".equals(System.getProperty("java.vm.name"))
         ? new String[]{"java", "javax", "org", "com", "edu", "net", "android"}
         : new String[]{"java", "javax", "org", "com", "edu", "net"};
   }

   public static ScriptableObject getLibraryScopeOrNull(Scriptable var0) {
      return (ScriptableObject)ScriptableObject.getTopScopeValue(var0, LIBRARY_SCOPE_KEY);
   }

   public static boolean isJSLineTerminator(int var0) {
      return (var0 & 57296) != 0 ? false : var0 == 10 || var0 == 13 || var0 == 8232 || var0 == 8233;
   }

   public static boolean isJSWhitespaceOrLineTerminator(int var0) {
      return isStrWhiteSpaceChar(var0) || isJSLineTerminator(var0);
   }

   static boolean isStrWhiteSpaceChar(int var0) {
      switch (var0) {
         case 9:
         case 10:
         case 11:
         case 12:
         case 13:
         case 32:
         case 160:
         case 8232:
         case 8233:
         case 65279:
            return true;
         default:
            return Character.getType(var0) == 12;
      }
   }

   public static Boolean wrapBoolean(boolean var0) {
      return var0;
   }

   public static Integer wrapInt(int var0) {
      return var0;
   }

   public static Number wrapNumber(double var0) {
      return Double.isNaN(var0) ? NaNobj : var0;
   }

   public static boolean toBoolean(Object var0) {
      while (!(var0 instanceof Boolean)) {
         if (var0 != null && !Undefined.isUndefined(var0)) {
            if (var0 instanceof CharSequence) {
               return ((CharSequence)var0).length() != 0;
            }

            if (var0 instanceof BigInteger) {
               return !BigInteger.ZERO.equals(var0);
            }

            if (!(var0 instanceof Number)) {
               if (var0 instanceof Scriptable) {
                  if (var0 instanceof ScriptableObject && ((ScriptableObject)var0).avoidObjectDetection()) {
                     return false;
                  }

                  if (Context.getContext().isVersionECMA1()) {
                     return true;
                  }

                  var0 = ((Scriptable)var0).getDefaultValue(BooleanClass);
                  if (!(var0 instanceof Scriptable) || isSymbol(var0)) {
                     continue;
                  }

                  throw errorWithClassName("msg.primitive.expected", var0);
               }

               warnAboutNonJSObject(var0);
               return true;
            }

            double var1 = ((Number)var0).doubleValue();
            return !Double.isNaN(var1) && var1 != 0.0;
         }

         return false;
      }

      return (Boolean)var0;
   }

   public static double toNumber(Object var0) {
      while (!(var0 instanceof BigInteger)) {
         if (var0 instanceof Number) {
            return ((Number)var0).doubleValue();
         }

         if (var0 == null) {
            return 0.0;
         }

         if (Undefined.isUndefined(var0)) {
            return Double.NaN;
         }

         if (var0 instanceof String) {
            return toNumber((String)var0);
         }

         if (var0 instanceof CharSequence) {
            return toNumber(var0.toString());
         }

         if (var0 instanceof Boolean) {
            return (Boolean)var0 ? 1.0 : 0.0;
         }

         if (var0 instanceof Symbol) {
            throw typeErrorById("msg.not.a.number");
         }

         if (var0 instanceof Scriptable) {
            var0 = ((Scriptable)var0).getDefaultValue(NumberClass);
            if (!(var0 instanceof Scriptable) || isSymbol(var0)) {
               continue;
            }

            throw errorWithClassName("msg.primitive.expected", var0);
         }

         warnAboutNonJSObject(var0);
         return Double.NaN;
      }

      throw typeErrorById("msg.cant.convert.to.number", "BigInt");
   }

   public static double toNumber(Object[] var0, int var1) {
      return var1 < var0.length ? toNumber(var0[var1]) : Double.NaN;
   }

   static double stringPrefixToNumber(String var0, int var1, int var2) {
      return stringToNumber(var0, var1, var0.length() - 1, var2, true);
   }

   static double stringToNumber(String var0, int var1, int var2, int var3) {
      return stringToNumber(var0, var1, var2, var3, false);
   }

   private static double stringToNumber(String var0, int var1, int var2, int var3, boolean var4) {
      char var5 = '9';
      char var6 = 'a';
      char var7 = 'A';
      if (var3 < 10) {
         var5 = (char)(48 + var3 - 1);
      }

      if (var3 > 10) {
         var6 = (char)(97 + var3 - 10);
         var7 = (char)(65 + var3 - 10);
      }

      double var9 = 0.0;

      int var8;
      for (var8 = var1; var8 <= var2; var8++) {
         char var11 = var0.charAt(var8);
         int var12;
         if ('0' <= var11 && var11 <= var5) {
            var12 = var11 - '0';
         } else if ('a' <= var11 && var11 < var6) {
            var12 = var11 - 'a' + 10;
         } else {
            if ('A' > var11 || var11 >= var7) {
               if (!var4) {
                  return Double.NaN;
               }
               break;
            }

            var12 = var11 - 'A' + 10;
         }

         var9 = var9 * var3 + var12;
      }

      if (var1 == var8) {
         return Double.NaN;
      }

      if (var9 > 9.007199254740991E15) {
         if (var3 == 10) {
            try {
               return Double.parseDouble(var0.substring(var1, var8));
            } catch (NumberFormatException var26) {
               return Double.NaN;
            }
         }

         if (var3 == 2 || var3 == 4 || var3 == 8 || var3 == 16 || var3 == 32) {
            int var27 = 1;
            int var28 = 0;
            boolean var13 = false;
            boolean var14 = true;
            byte var15 = 2;
            byte var16 = 3;
            byte var17 = 4;
            byte var18 = 0;
            int var19 = 53;
            double var20 = 0.0;
            boolean var22 = false;
            boolean var23 = false;
            int var24 = var1;

            while (true) {
               if (var27 == 1) {
                  if (var24 == var8) {
                     switch (var18) {
                        case 0:
                           var9 = 0.0;
                           return var9;
                        case 1:
                        case 2:
                        default:
                           return var9;
                        case 3:
                           if (var23 & var22) {
                              var9++;
                           }

                           var9 *= var20;
                           return var9;
                        case 4:
                           if (var23) {
                              var9++;
                           }

                           var9 *= var20;
                           return var9;
                     }
                  }

                  char var29 = var0.charAt(var24++);
                  if ('0' <= var29 && var29 <= '9') {
                     var28 = var29 - '0';
                  } else if ('a' <= var29 && var29 <= 'z') {
                     var28 = var29 - 'W';
                  } else {
                     var28 = var29 - '7';
                  }

                  var27 = var3;
               }

               var27 >>= 1;
               boolean var25 = (var28 & var27) != 0;
               switch (var18) {
                  case 0:
                     if (var25) {
                        var19--;
                        var9 = 1.0;
                        var18 = 1;
                     }
                     break;
                  case 1:
                     var9 *= 2.0;
                     if (var25) {
                        var9++;
                     }

                     if (--var19 == 0) {
                        var22 = var25;
                        var18 = 2;
                     }
                     break;
                  case 2:
                     var23 = var25;
                     var20 = 2.0;
                     var18 = 3;
                     break;
                  case 3:
                     if (var25) {
                        var18 = 4;
                     }
                  case 4:
                     var20 *= 2.0;
               }
            }
         }
      }

      return var9;
   }

   public static double toNumber(String var0) {
      int var1 = var0.length();

      for (int var2 = 0; var2 != var1; var2++) {
         char var3 = var0.charAt(var2);
         if (!isStrWhiteSpaceChar(var3)) {
            int var4 = var1 - 1;

            char var5;
            while (isStrWhiteSpaceChar(var5 = var0.charAt(var4))) {
               var4--;
            }

            Context var6 = Context.getCurrentContext();
            boolean var7 = var6 == null || var6.getLanguageVersion() < 200;
            if (var3 == '0') {
               if (var2 + 2 <= var4) {
                  char var12 = var0.charAt(var2 + 1);
                  byte var14 = -1;
                  if (var12 != 'x' && var12 != 'X') {
                     if (var7 || var12 != 'o' && var12 != 'O') {
                        if (!var7 && (var12 == 'b' || var12 == 'B')) {
                           var14 = 2;
                        }
                     } else {
                        var14 = 8;
                     }
                  } else {
                     var14 = 16;
                  }

                  if (var14 != -1) {
                     if (var7) {
                        return stringPrefixToNumber(var0, var2 + 2, var14);
                     }

                     return stringToNumber(var0, var2 + 2, var4, var14);
                  }
               }
            } else if (var7 && (var3 == '+' || var3 == '-') && var2 + 3 <= var4 && var0.charAt(var2 + 1) == '0') {
               char var8 = var0.charAt(var2 + 2);
               if (var8 == 'x' || var8 == 'X') {
                  double var9 = stringPrefixToNumber(var0, var2 + 3, 16);
                  return var3 == '-' ? -var9 : var9;
               }
            }

            if (var5 == 'y') {
               if (var3 == '+' || var3 == '-') {
                  var2++;
               }

               if (var2 + 7 == var4 && var0.regionMatches(var2, "Infinity", 0, 8)) {
                  return var3 == '-' ? Double.NEGATIVE_INFINITY : Double.POSITIVE_INFINITY;
               }

               return Double.NaN;
            }

            String var13 = var0.substring(var2, var4 + 1);

            for (int var15 = var13.length() - 1; var15 >= 0; var15--) {
               char var10 = var13.charAt(var15);
               if (('0' > var10 || var10 > '9') && var10 != '.' && var10 != 'e' && var10 != 'E' && var10 != '+' && var10 != '-') {
                  return Double.NaN;
               }
            }

            try {
               return Double.parseDouble(var13);
            } catch (NumberFormatException var11) {
               return Double.NaN;
            }
         }
      }

      return 0.0;
   }

   public static BigInteger toBigInt(Object var0) {
      while (!(var0 instanceof BigInteger)) {
         if (var0 instanceof BigDecimal) {
            return ((BigDecimal)var0).toBigInteger();
         }

         if (var0 instanceof Number) {
            if (var0 instanceof Long) {
               return BigInteger.valueOf((Long)var0);
            }

            double var1 = ((Number)var0).doubleValue();
            if (!Double.isNaN(var1) && !Double.isInfinite(var1)) {
               BigDecimal var3 = new BigDecimal(var1, MathContext.UNLIMITED);

               try {
                  return var3.toBigIntegerExact();
               } catch (ArithmeticException var5) {
                  throw rangeErrorById("msg.cant.convert.to.bigint.isnt.integer", toString(var0));
               }
            }

            throw rangeErrorById("msg.cant.convert.to.bigint.isnt.integer", toString(var0));
         }

         if (var0 != null && !Undefined.isUndefined(var0)) {
            if (var0 instanceof String) {
               return toBigInt((String)var0);
            }

            if (var0 instanceof CharSequence) {
               return toBigInt(var0.toString());
            }

            if (var0 instanceof Boolean) {
               return (Boolean)var0 ? BigInteger.ONE : BigInteger.ZERO;
            }

            if (var0 instanceof Symbol) {
               throw typeErrorById("msg.cant.convert.to.bigint", toString(var0));
            }

            if (var0 instanceof Scriptable) {
               var0 = ((Scriptable)var0).getDefaultValue(BigIntegerClass);
               if (!(var0 instanceof Scriptable) || isSymbol(var0)) {
                  continue;
               }

               throw errorWithClassName("msg.primitive.expected", var0);
            }

            warnAboutNonJSObject(var0);
            return BigInteger.ZERO;
         }

         throw typeErrorById("msg.cant.convert.to.bigint", toString(var0));
      }

      return (BigInteger)var0;
   }

   public static BigInteger toBigInt(String var0) {
      int var1 = var0.length();

      for (int var2 = 0; var2 != var1; var2++) {
         char var3 = var0.charAt(var2);
         if (!isStrWhiteSpaceChar(var3)) {
            int var4 = var1 - 1;

            while (isStrWhiteSpaceChar(var0.charAt(var4))) {
               var4--;
            }

            if (var3 == '0' && var2 + 2 <= var4) {
               char var5 = var0.charAt(var2 + 1);
               byte var6 = -1;
               if (var5 == 'x' || var5 == 'X') {
                  var6 = 16;
               } else if (var5 == 'o' || var5 == 'O') {
                  var6 = 8;
               } else if (var5 == 'b' || var5 == 'B') {
                  var6 = 2;
               }

               if (var6 != -1) {
                  try {
                     return new BigInteger(var0.substring(var2 + 2, var4 + 1), var6);
                  } catch (NumberFormatException var8) {
                     throw syntaxErrorById("msg.bigint.bad.form");
                  }
               }
            }

            String var10 = var0.substring(var2, var4 + 1);

            for (int var11 = var10.length() - 1; var11 >= 0; var11--) {
               char var7 = var10.charAt(var11);
               if ((var11 != 0 || var7 != '+' && var7 != '-') && ('0' > var7 || var7 > '9')) {
                  throw syntaxErrorById("msg.bigint.bad.form");
               }
            }

            try {
               return new BigInteger(var10);
            } catch (NumberFormatException var9) {
               throw syntaxErrorById("msg.bigint.bad.form");
            }
         }
      }

      return BigInteger.ZERO;
   }

   public static Number toNumeric(Object var0) {
      return var0 instanceof Number ? (Number)var0 : toNumber(var0);
   }

   public static int toIndex(Object var0) {
      if (Undefined.isUndefined(var0)) {
         return 0;
      } else {
         double var1 = toInteger(var0);
         if (var1 < 0.0) {
            throw rangeError("index out of range");
         } else {
            double var3 = Math.min(var1, 9.007199254740991E15);
            if (var1 != var3) {
               throw rangeError("index out of range");
            } else {
               return (int)var3;
            }
         }
      }
   }

   public static Object[] padArguments(Object[] var0, int var1) {
      if (var1 < var0.length) {
         return var0;
      }

      Object[] var2 = new Object[var1];
      System.arraycopy(var0, 0, var2, 0, var0.length);
      if (var0.length < var1) {
         Arrays.fill(var2, var0.length, var1, Undefined.instance);
      }

      return var2;
   }

   public static Object[] padAndRestArguments(Context var0, Scriptable var1, Object[] var2, int var3) {
      Object[] var4 = new Object[var3];
      int var5 = var3 - 1;
      if (var2.length < var5) {
         System.arraycopy(var2, 0, var4, 0, var2.length);
         Arrays.fill(var4, var2.length, var5, Undefined.instance);
      } else {
         System.arraycopy(var2, 0, var4, 0, var5);
      }

      Object[] var6;
      if (var2.length > var5) {
         var6 = new Object[var2.length - var5];
         System.arraycopy(var2, var5, var6, 0, var6.length);
      } else {
         var6 = emptyArgs;
      }

      var4[var5] = var0.newArray(var1, var6);
      return var4;
   }

   public static String escapeString(String var0) {
      return escapeString(var0, '"');
   }

   public static String escapeString(String var0, char var1) {
      if (var1 != '"' && var1 != '\'') {
         Kit.codeBug();
      }

      StringBuilder var2 = null;
      int var3 = 0;

      for (int var4 = var0.length(); var3 != var4; var3++) {
         char var5 = var0.charAt(var3);
         if (' ' <= var5 && var5 <= '~' && var5 != var1 && var5 != '\\') {
            if (var2 != null) {
               var2.append((char)var5);
            }
         } else {
            if (var2 == null) {
               var2 = new StringBuilder(var4 + 3);
               var2.append(var0);
               var2.setLength(var3);
            }

            byte var6 = -1;
            switch (var5) {
               case '\b':
                  var6 = 98;
                  break;
               case '\t':
                  var6 = 116;
                  break;
               case '\n':
                  var6 = 110;
                  break;
               case '\u000b':
                  var6 = 118;
                  break;
               case '\f':
                  var6 = 102;
                  break;
               case '\r':
                  var6 = 114;
                  break;
               case ' ':
                  var6 = 32;
                  break;
               case '\\':
                  var6 = 92;
            }

            if (var6 >= 0) {
               var2.append('\\');
               var2.append((char)var6);
            } else if (var5 == var1) {
               var2.append('\\');
               var2.append(var1);
            } else {
               byte var7;
               if (var5 < 256) {
                  var2.append("\\x");
                  var7 = 2;
               } else {
                  var2.append("\\u");
                  var7 = 4;
               }

               for (int var8 = (var7 - 1) * 4; var8 >= 0; var8 -= 4) {
                  int var9 = 15 & var5 >> var8;
                  int var10 = var9 < 10 ? 48 + var9 : 87 + var9;
                  var2.append((char)var10);
               }
            }
         }
      }

      return var2 == null ? var0 : var2.toString();
   }

   static boolean isValidIdentifierName(String var0, Context var1, boolean var2) {
      int var3 = var0.length();
      if (var3 == 0) {
         return false;
      }

      if (!Character.isJavaIdentifierStart(var0.charAt(0))) {
         return false;
      }

      for (int var4 = 1; var4 != var3; var4++) {
         if (!Character.isJavaIdentifierPart(var0.charAt(var4))) {
            return false;
         }
      }

      return !TokenStream.isKeyword(var0, var1.getLanguageVersion(), var2);
   }

   public static CharSequence toCharSequence(Object var0) {
      if (var0 instanceof NativeString) {
         return ((NativeString)var0).toCharSequence();
      } else {
         return var0 instanceof CharSequence ? (CharSequence)var0 : toString(var0);
      }
   }

   public static String toString(Object var0) {
      while (var0 != null) {
         if (Undefined.isUndefined(var0)) {
            return "undefined";
         }

         if (var0 instanceof String) {
            return (String)var0;
         }

         if (var0 instanceof CharSequence) {
            return var0.toString();
         }

         if (var0 instanceof BigInteger) {
            return var0.toString();
         }

         if (var0 instanceof Number) {
            return numberToString(((Number)var0).doubleValue(), 10);
         }

         if (var0 instanceof Symbol) {
            throw typeErrorById("msg.not.a.string");
         }

         if (var0 instanceof Scriptable) {
            var0 = ((Scriptable)var0).getDefaultValue(StringClass);
            if (!(var0 instanceof Scriptable) || isSymbol(var0)) {
               continue;
            }

            throw errorWithClassName("msg.primitive.expected", var0);
         }

         return var0.toString();
      }

      return "null";
   }

   static String defaultObjectToString(Scriptable var0) {
      if (var0 == null) {
         return "[object Null]";
      } else {
         return Undefined.isUndefined(var0) ? "[object Undefined]" : "[object " + var0.getClassName() + ']';
      }
   }

   public static String toString(Object[] var0, int var1) {
      return var1 < var0.length ? toString(var0[var1]) : "undefined";
   }

   public static String toString(double var0) {
      return numberToString(var0, 10);
   }

   public static String numberToString(double var0, int var2) {
      if (var2 < 2 || var2 > 36) {
         throw Context.reportRuntimeErrorById("msg.bad.radix", Integer.toString(var2));
      }

      if (Double.isNaN(var0)) {
         return "NaN";
      }

      if (var0 == Double.POSITIVE_INFINITY) {
         return "Infinity";
      }

      if (var0 == Double.NEGATIVE_INFINITY) {
         return "-Infinity";
      }

      if (var0 == 0.0) {
         return "0";
      }

      if (var2 != 10) {
         return DToA.JS_dtobasestr(var2, var0);
      }

      String var3 = FastDtoa.numberToString(var0);
      if (var3 != null) {
         return var3;
      }

      StringBuilder var4 = new StringBuilder();
      DToA.JS_dtostr(var4, 0, 0, var0);
      return var4.toString();
   }

   public static String bigIntToString(BigInteger var0, int var1) {
      if (var1 >= 2 && var1 <= 36) {
         return var0.toString(var1);
      } else {
         throw rangeErrorById("msg.bad.radix", Integer.toString(var1));
      }
   }

   static String uneval(Context var0, Scriptable var1, Object var2) {
      if (var2 == null) {
         return "null";
      }

      if (Undefined.isUndefined(var2)) {
         return "undefined";
      }

      if (var2 instanceof CharSequence) {
         String var7 = escapeString(var2.toString());
         StringBuilder var8 = new StringBuilder(var7.length() + 2);
         var8.append('"');
         var8.append(var7);
         var8.append('"');
         return var8.toString();
      }

      if (var2 instanceof Number) {
         double var6 = ((Number)var2).doubleValue();
         return var6 == 0.0 && 1.0 / var6 < 0.0 ? "-0" : toString(var6);
      }

      if (var2 instanceof Boolean) {
         return toString(var2);
      }

      if (var2 instanceof Scriptable) {
         Scriptable var3 = (Scriptable)var2;
         if (ScriptableObject.hasProperty(var3, "toSource")) {
            Object var4 = ScriptableObject.getProperty(var3, "toSource");
            if (var4 instanceof Function) {
               Function var5 = (Function)var4;
               return toString(var5.call(var0, var1, var3, emptyArgs));
            }
         }

         return toString(var2);
      } else {
         warnAboutNonJSObject(var2);
         return var2.toString();
      }
   }

   static String defaultObjectToSource(Context var0, Scriptable var1, Scriptable var2, Object[] var3) {
      boolean var4;
      boolean var5;
      if (var0.iterating == null) {
         var4 = true;
         var5 = false;
         var0.iterating = new ObjToIntMap(31);
      } else {
         var4 = false;
         var5 = var0.iterating.has(var2);
      }

      StringBuilder var6 = new StringBuilder(128);
      if (var4) {
         var6.append("(");
      }

      var6.append('{');

      try {
         if (!var5) {
            var0.iterating.intern(var2);
            Object[] var7 = var2.getIds();

            for (int var8 = 0; var8 < var7.length; var8++) {
               Object var9 = var7[var8];
               Object var10;
               if (var9 instanceof Integer) {
                  int var11 = (Integer)var9;
                  var10 = var2.get(var11, var2);
                  if (var10 == Scriptable.NOT_FOUND) {
                     continue;
                  }

                  if (var8 > 0) {
                     var6.append(", ");
                  }

                  var6.append(var11);
               } else {
                  String var15 = (String)var9;
                  var10 = var2.get(var15, var2);
                  if (var10 == Scriptable.NOT_FOUND) {
                     continue;
                  }

                  if (var8 > 0) {
                     var6.append(", ");
                  }

                  if (isValidIdentifierName(var15, var0, var0.isStrictMode())) {
                     var6.append(var15);
                  } else {
                     var6.append('\'');
                     var6.append(escapeString(var15, '\''));
                     var6.append('\'');
                  }
               }

               var6.append(':');
               var6.append(uneval(var0, var1, var10));
            }
         }
      } finally {
         if (var4) {
            var0.iterating = null;
         }
      }

      var6.append('}');
      if (var4) {
         var6.append(')');
      }

      return var6.toString();
   }

   public static Scriptable toObject(Scriptable var0, Object var1) {
      return var1 instanceof Scriptable ? (Scriptable)var1 : toObject(Context.getContext(), var0, var1);
   }

   @Deprecated
   public static Scriptable toObjectOrNull(Context var0, Object var1) {
      if (var1 instanceof Scriptable) {
         return (Scriptable)var1;
      } else {
         return var1 != null && !Undefined.isUndefined(var1) ? toObject(var0, getTopCallScope(var0), var1) : null;
      }
   }

   public static Scriptable toObjectOrNull(Context var0, Object var1, Scriptable var2) {
      if (var1 instanceof Scriptable) {
         return (Scriptable)var1;
      } else {
         return var1 != null && !Undefined.isUndefined(var1) ? toObject(var0, var2, var1) : null;
      }
   }

   @Deprecated
   public static Scriptable toObject(Scriptable var0, Object var1, Class<?> var2) {
      return var1 instanceof Scriptable ? (Scriptable)var1 : toObject(Context.getContext(), var0, var1);
   }

   public static Scriptable toObject(Context var0, Scriptable var1, Object var2) {
      if (var2 == null) {
         throw typeErrorById("msg.null.to.object");
      }

      if (Undefined.isUndefined(var2)) {
         throw typeErrorById("msg.undef.to.object");
      }

      if (isSymbol(var2)) {
         if (var2 instanceof SymbolKey) {
            NativeSymbol var9 = new NativeSymbol((SymbolKey)var2);
            setBuiltinProtoAndParent(var9, var1, TopLevel.Builtins.Symbol);
            return var9;
         } else {
            NativeSymbol var8 = new NativeSymbol((NativeSymbol)var2);
            setBuiltinProtoAndParent(var8, var1, TopLevel.Builtins.Symbol);
            return var8;
         }
      } else if (var2 instanceof Scriptable) {
         return (Scriptable)var2;
      } else if (var2 instanceof CharSequence) {
         NativeString var7 = new NativeString((CharSequence)var2);
         setBuiltinProtoAndParent(var7, var1, TopLevel.Builtins.String);
         return var7;
      } else if (var0.getLanguageVersion() >= 200 && var2 instanceof BigInteger) {
         NativeBigInt var6 = new NativeBigInt((BigInteger)var2);
         setBuiltinProtoAndParent(var6, var1, TopLevel.Builtins.BigInt);
         return var6;
      } else if (var2 instanceof Number) {
         NativeNumber var5 = new NativeNumber(((Number)var2).doubleValue());
         setBuiltinProtoAndParent(var5, var1, TopLevel.Builtins.Number);
         return var5;
      } else if (var2 instanceof Boolean) {
         NativeBoolean var4 = new NativeBoolean((Boolean)var2);
         setBuiltinProtoAndParent(var4, var1, TopLevel.Builtins.Boolean);
         return var4;
      } else {
         Object var3 = var0.getWrapFactory().wrap(var0, var1, var2, null);
         if (var3 instanceof Scriptable) {
            return (Scriptable)var3;
         } else {
            throw errorWithClassName("msg.invalid.type", var2);
         }
      }
   }

   @Deprecated
   public static Scriptable toObject(Context var0, Scriptable var1, Object var2, Class<?> var3) {
      return toObject(var0, var1, var2);
   }

   @Deprecated
   public static Object call(Context var0, Object var1, Object var2, Object[] var3, Scriptable var4) {
      if (!(var1 instanceof Function)) {
         throw notFunctionError(toString(var1));
      } else {
         Function var5 = (Function)var1;
         Scriptable var6 = toObjectOrNull(var0, var2, var4);
         if (var6 == null) {
            throw undefCallError(null, "function");
         } else {
            return var5.call(var0, var4, var6, var3);
         }
      }
   }

   public static Scriptable newObject(Context var0, Scriptable var1, String var2, Object[] var3) {
      var1 = ScriptableObject.getTopLevelScope(var1);
      Function var4 = getExistingCtor(var0, var1, var2);
      if (var3 == null) {
         var3 = emptyArgs;
      }

      return var4.construct(var0, var1, var3);
   }

   public static Scriptable newBuiltinObject(Context var0, Scriptable var1, TopLevel.Builtins var2, Object[] var3) {
      var1 = ScriptableObject.getTopLevelScope(var1);
      Function var4 = TopLevel.getBuiltinCtor(var0, var1, var2);
      if (var3 == null) {
         var3 = emptyArgs;
      }

      return var4.construct(var0, var1, var3);
   }

   static Scriptable newNativeError(Context var0, Scriptable var1, TopLevel.NativeErrors var2, Object[] var3) {
      var1 = ScriptableObject.getTopLevelScope(var1);
      Function var4 = TopLevel.getNativeErrorCtor(var0, var1, var2);
      if (var3 == null) {
         var3 = emptyArgs;
      }

      return var4.construct(var0, var1, var3);
   }

   public static double toInteger(Object var0) {
      return toInteger(toNumber(var0));
   }

   public static double toInteger(double var0) {
      if (Double.isNaN(var0)) {
         return 0.0;
      } else if (var0 == 0.0 || Double.isInfinite(var0)) {
         return var0;
      } else {
         return var0 > 0.0 ? Math.floor(var0) : Math.ceil(var0);
      }
   }

   public static double toInteger(Object[] var0, int var1) {
      return var1 < var0.length ? toInteger(var0[var1]) : 0.0;
   }

   public static long toLength(Object[] var0, int var1) {
      double var2 = toInteger(var0, var1);
      return var2 <= 0.0 ? 0L : (long)Math.min(var2, 9.007199254740991E15);
   }

   public static int toInt32(Object var0) {
      return var0 instanceof Integer ? (Integer)var0 : toInt32(toNumber(var0));
   }

   public static int toInt32(Object[] var0, int var1) {
      return var1 < var0.length ? toInt32(var0[var1]) : 0;
   }

   public static int toInt32(double var0) {
      return DoubleConversion.doubleToInt32(var0);
   }

   public static long toUint32(double var0) {
      return DoubleConversion.doubleToInt32(var0) & 4294967295L;
   }

   public static long toUint32(Object var0) {
      return toUint32(toNumber(var0));
   }

   public static char toUint16(Object var0) {
      double var1 = toNumber(var0);
      return (char)DoubleConversion.doubleToInt32(var1);
   }

   public static Optional<Double> canonicalNumericIndexString(String var0) {
      if ("-0".equals(var0)) {
         return Optional.of(Double.NEGATIVE_INFINITY);
      }

      double var1 = toNumber(var0);
      if (Double.isNaN(var1)) {
         return Optional.empty();
      }

      String var3 = toString(var1);
      return var3.equals(var0) ? Optional.of(var1) : Optional.empty();
   }

   public static Object setDefaultNamespace(Object var0, Context var1) {
      Scriptable var2 = var1.currentActivationCall;
      if (var2 == null) {
         var2 = getTopCallScope(var1);
      }

      XMLLib var3 = currentXMLLib(var1);
      Object var4 = var3.toDefaultXmlNamespace(var1, var0);
      if (!var2.has("__default_namespace__", var2)) {
         ScriptableObject.defineProperty(var2, "__default_namespace__", var4, 6);
      } else {
         var2.put("__default_namespace__", var2, var4);
      }

      return Undefined.instance;
   }

   public static Object searchDefaultNamespace(Context var0) {
      Scriptable var1 = var0.currentActivationCall;
      if (var1 == null) {
         var1 = getTopCallScope(var0);
      }

      Object var2;
      while (true) {
         Scriptable var3 = var1.getParentScope();
         if (var3 == null) {
            var2 = ScriptableObject.getProperty(var1, "__default_namespace__");
            if (var2 == Scriptable.NOT_FOUND) {
               return null;
            }
            break;
         }

         var2 = var1.get("__default_namespace__", var1);
         if (var2 != Scriptable.NOT_FOUND) {
            break;
         }

         var1 = var3;
      }

      return var2;
   }

   public static Object getTopLevelProp(Scriptable var0, String var1) {
      var0 = ScriptableObject.getTopLevelScope(var0);
      return ScriptableObject.getProperty(var0, var1);
   }

   static Function getExistingCtor(Context var0, Scriptable var1, String var2) {
      Object var3 = ScriptableObject.getProperty(var1, var2);
      if (var3 instanceof Function) {
         return (Function)var3;
      } else if (var3 == Scriptable.NOT_FOUND) {
         throw Context.reportRuntimeErrorById("msg.ctor.not.found", var2);
      } else {
         throw Context.reportRuntimeErrorById("msg.not.ctor", var2);
      }
   }

   public static long indexFromString(String var0) {
      byte var1 = 10;
      int var2 = var0.length();
      if (var2 > 0) {
         int var3 = 0;
         boolean var4 = false;
         int var5 = var0.charAt(0);
         if (var5 == 45 && var2 > 1) {
            var5 = var0.charAt(1);
            if (var5 == 48) {
               return -1L;
            }

            var3 = 1;
            var4 = true;
         }

         var5 -= 48;
         if (0 <= var5 && var5 <= 9 && var2 <= (var4 ? 11 : 10)) {
            int var6 = -var5;
            int var7 = 0;
            var3++;
            if (var6 != 0) {
               while (var3 != var2 && 0 <= (var5 = var0.charAt(var3) - '0') && var5 <= 9) {
                  var7 = var6;
                  var6 = 10 * var6 - var5;
                  var3++;
               }
            }

            if (var3 == var2 && (var7 > -214748364 || var7 == -214748364 && var5 <= (var4 ? 8 : 7))) {
               return 4294967295L & (var4 ? var6 : -var6);
            }
         }
      }

      return -1L;
   }

   public static long testUint32String(String var0) {
      byte var1 = 10;
      int var2 = var0.length();
      if (1 <= var2 && var2 <= 10) {
         int var3 = var0.charAt(0);
         var3 -= 48;
         if (var3 == 0) {
            return var2 == 1 ? 0L : -1L;
         }

         if (1 <= var3 && var3 <= 9) {
            long var4 = var3;

            for (int var6 = 1; var6 != var2; var6++) {
               var3 = var0.charAt(var6) - '0';
               if (0 > var3 || var3 > 9) {
                  return -1L;
               }

               var4 = 10L * var4 + var3;
            }

            if (var4 >>> 32 == 0L) {
               return var4;
            }
         }
      }

      return -1L;
   }

   static Object getIndexObject(String var0) {
      long var1 = indexFromString(var0);
      return var1 >= 0L && var1 <= 2147483647L ? (int)var1 : var0;
   }

   static Object getIndexObject(double var0) {
      int var2 = (int)var0;
      return var2 == var0 ? var2 : toString(var0);
   }

   public static ScriptRuntime.StringIdOrIndex toStringIdOrIndex(Object var0) {
      if (var0 instanceof Number) {
         double var4 = ((Number)var0).doubleValue();
         if (var4 < 0.0) {
            return new ScriptRuntime.StringIdOrIndex(toString(var0));
         }

         int var3 = (int)var4;
         return var3 == var4 ? new ScriptRuntime.StringIdOrIndex(var3) : new ScriptRuntime.StringIdOrIndex(toString(var0));
      } else {
         String var1;
         if (var0 instanceof String) {
            var1 = (String)var0;
         } else {
            var1 = toString(var0);
         }

         long var2 = indexFromString(var1);
         return var2 >= 0L && var2 <= 2147483647L ? new ScriptRuntime.StringIdOrIndex((int)var2) : new ScriptRuntime.StringIdOrIndex(var1);
      }
   }

   @Deprecated
   public static Object getObjectElem(Object var0, Object var1, Context var2) {
      return getObjectElem(var0, var1, var2, getTopCallScope(var2));
   }

   public static Object getObjectElem(Object var0, Object var1, Context var2, Scriptable var3) {
      Scriptable var4 = toObjectOrNull(var2, var0, var3);
      if (var4 == null) {
         throw undefReadError(var0, var1);
      } else {
         return getObjectElem(var4, var1, var2);
      }
   }

   public static Object getObjectElem(Scriptable var0, Object var1, Context var2) {
      Object var3;
      if (var0 instanceof XMLObject) {
         var3 = ((XMLObject)var0).get(var2, var1);
      } else if (isSymbol(var1)) {
         var3 = ScriptableObject.getProperty(var0, (Symbol)var1);
      } else {
         ScriptRuntime.StringIdOrIndex var4 = toStringIdOrIndex(var1);
         if (var4.stringId == null) {
            int var5 = var4.index;
            var3 = ScriptableObject.getProperty(var0, var5);
         } else {
            var3 = ScriptableObject.getProperty(var0, var4.stringId);
         }
      }

      if (var3 == Scriptable.NOT_FOUND) {
         var3 = Undefined.instance;
      }

      return var3;
   }

   @Deprecated
   public static Object getObjectProp(Object var0, String var1, Context var2) {
      return getObjectProp(var0, var1, var2, getTopCallScope(var2));
   }

   public static Object getObjectProp(Object var0, String var1, Context var2, Scriptable var3) {
      Scriptable var4 = toObjectOrNull(var2, var0, var3);
      if (var4 == null) {
         throw undefReadError(var0, var1);
      } else {
         return getObjectProp(var4, var1, var2);
      }
   }

   public static Object getObjectProp(Scriptable var0, String var1, Context var2) {
      Object var3 = ScriptableObject.getProperty(var0, var1);
      if (var3 == Scriptable.NOT_FOUND) {
         if (var2.hasFeature(11)) {
            Context.reportWarning(getMessageById("msg.ref.undefined.prop", var1));
         }

         var3 = Undefined.instance;
      }

      return var3;
   }

   @Deprecated
   public static Object getObjectPropNoWarn(Object var0, String var1, Context var2) {
      return getObjectPropNoWarn(var0, var1, var2, getTopCallScope(var2));
   }

   public static Object getObjectPropNoWarn(Object var0, String var1, Context var2, Scriptable var3) {
      Scriptable var4 = toObjectOrNull(var2, var0, var3);
      if (var4 == null) {
         throw undefReadError(var0, var1);
      }

      Object var5 = ScriptableObject.getProperty(var4, var1);
      return var5 == Scriptable.NOT_FOUND ? Undefined.instance : var5;
   }

   @Deprecated
   public static Object getObjectIndex(Object var0, double var1, Context var3) {
      return getObjectIndex(var0, var1, var3, getTopCallScope(var3));
   }

   public static Object getObjectIndex(Object var0, double var1, Context var3, Scriptable var4) {
      Scriptable var5 = toObjectOrNull(var3, var0, var4);
      if (var5 == null) {
         throw undefReadError(var0, toString(var1));
      }

      int var6 = (int)var1;
      if (var6 == var1 && var6 >= 0) {
         return getObjectIndex(var5, var6, var3);
      }

      String var7 = toString(var1);
      return getObjectProp(var5, var7, var3);
   }

   public static Object getObjectIndex(Scriptable var0, int var1, Context var2) {
      Object var3 = ScriptableObject.getProperty(var0, var1);
      if (var3 == Scriptable.NOT_FOUND) {
         var3 = Undefined.instance;
      }

      return var3;
   }

   @Deprecated
   public static Object setObjectElem(Object var0, Object var1, Object var2, Context var3) {
      return setObjectElem(var0, var1, var2, var3, getTopCallScope(var3));
   }

   public static Object setObjectElem(Object var0, Object var1, Object var2, Context var3, Scriptable var4) {
      Scriptable var5 = toObjectOrNull(var3, var0, var4);
      if (var5 == null) {
         throw undefWriteError(var0, var1, var2);
      } else {
         return setObjectElem(var5, var1, var2, var3);
      }
   }

   public static Object setObjectElem(Scriptable var0, Object var1, Object var2, Context var3) {
      if (var0 instanceof XMLObject) {
         ((XMLObject)var0).put(var3, var1, var2);
      } else if (isSymbol(var1)) {
         ScriptableObject.putProperty(var0, (Symbol)var1, var2);
      } else {
         ScriptRuntime.StringIdOrIndex var4 = toStringIdOrIndex(var1);
         if (var4.stringId == null) {
            ScriptableObject.putProperty(var0, var4.index, var2);
         } else {
            ScriptableObject.putProperty(var0, var4.stringId, var2);
         }
      }

      return var2;
   }

   @Deprecated
   public static Object setObjectProp(Object var0, String var1, Object var2, Context var3) {
      return setObjectProp(var0, var1, var2, var3, getTopCallScope(var3));
   }

   public static Object setObjectProp(Object var0, String var1, Object var2, Context var3, Scriptable var4) {
      if (!(var0 instanceof Scriptable) && var3.isStrictMode() && var3.getLanguageVersion() >= 180) {
         throw undefWriteError(var0, var1, var2);
      } else {
         Scriptable var5 = toObjectOrNull(var3, var0, var4);
         if (var5 == null) {
            throw undefWriteError(var0, var1, var2);
         } else {
            return setObjectProp(var5, var1, var2, var3);
         }
      }
   }

   public static Object setObjectProp(Scriptable var0, String var1, Object var2, Context var3) {
      ScriptableObject.putProperty(var0, var1, var2);
      return var2;
   }

   @Deprecated
   public static Object setObjectIndex(Object var0, double var1, Object var3, Context var4) {
      return setObjectIndex(var0, var1, var3, var4, getTopCallScope(var4));
   }

   public static Object setObjectIndex(Object var0, double var1, Object var3, Context var4, Scriptable var5) {
      Scriptable var6 = toObjectOrNull(var4, var0, var5);
      if (var6 == null) {
         throw undefWriteError(var0, String.valueOf(var1), var3);
      }

      int var7 = (int)var1;
      if (var7 == var1 && var7 >= 0) {
         return setObjectIndex(var6, var7, var3, var4);
      }

      String var8 = toString(var1);
      return setObjectProp(var6, var8, var3, var4);
   }

   public static Object setObjectIndex(Scriptable var0, int var1, Object var2, Context var3) {
      ScriptableObject.putProperty(var0, var1, var2);
      return var2;
   }

   public static boolean deleteObjectElem(Scriptable var0, Object var1, Context var2) {
      if (isSymbol(var1)) {
         SymbolScriptable var5 = ScriptableObject.ensureSymbolScriptable(var0);
         Symbol var4 = (Symbol)var1;
         var5.delete(var4);
         return !var5.has(var4, var0);
      } else {
         ScriptRuntime.StringIdOrIndex var3 = toStringIdOrIndex(var1);
         if (var3.stringId == null) {
            var0.delete(var3.index);
            return !var0.has(var3.index, var0);
         } else {
            var0.delete(var3.stringId);
            return !var0.has(var3.stringId, var0);
         }
      }
   }

   public static boolean hasObjectElem(Scriptable var0, Object var1, Context var2) {
      boolean var3;
      if (isSymbol(var1)) {
         var3 = ScriptableObject.hasProperty(var0, (Symbol)var1);
      } else {
         ScriptRuntime.StringIdOrIndex var4 = toStringIdOrIndex(var1);
         if (var4.stringId == null) {
            var3 = ScriptableObject.hasProperty(var0, var4.index);
         } else {
            var3 = ScriptableObject.hasProperty(var0, var4.stringId);
         }
      }

      return var3;
   }

   public static Object refGet(Ref var0, Context var1) {
      return var0.get(var1);
   }

   @Deprecated
   public static Object refSet(Ref var0, Object var1, Context var2) {
      return refSet(var0, var1, var2, getTopCallScope(var2));
   }

   public static Object refSet(Ref var0, Object var1, Context var2, Scriptable var3) {
      return var0.set(var2, var3, var1);
   }

   public static Object refDel(Ref var0, Context var1) {
      return wrapBoolean(var0.delete(var1));
   }

   static boolean isSpecialProperty(String var0) {
      return var0.equals("__proto__") || var0.equals("__parent__");
   }

   @Deprecated
   public static Ref specialRef(Object var0, String var1, Context var2) {
      return specialRef(var0, var1, var2, getTopCallScope(var2));
   }

   public static Ref specialRef(Object var0, String var1, Context var2, Scriptable var3) {
      return SpecialRef.createSpecial(var2, var3, var0, var1);
   }

   @Deprecated
   public static Object delete(Object var0, Object var1, Context var2) {
      return delete(var0, var1, var2, false);
   }

   @Deprecated
   public static Object delete(Object var0, Object var1, Context var2, boolean var3) {
      return delete(var0, var1, var2, getTopCallScope(var2), var3);
   }

   public static Object delete(Object var0, Object var1, Context var2, Scriptable var3, boolean var4) {
      Scriptable var5 = toObjectOrNull(var2, var0, var3);
      if (var5 == null) {
         if (var4) {
            return Boolean.TRUE;
         } else {
            throw undefDeleteError(var0, var1);
         }
      } else {
         boolean var6 = deleteObjectElem(var5, var1, var2);
         return wrapBoolean(var6);
      }
   }

   public static Object name(Context var0, Scriptable var1, String var2) {
      Scriptable var3 = var1.getParentScope();
      if (var3 == null) {
         Object var4 = topScopeName(var0, var1, var2);
         if (var4 == Scriptable.NOT_FOUND) {
            throw notFoundError(var1, var2);
         } else {
            return var4;
         }
      } else {
         return nameOrFunction(var0, var1, var3, var2, false);
      }
   }

   private static Object nameOrFunction(Context var0, Scriptable var1, Scriptable var2, String var3, boolean var4) {
      Scriptable var6 = var1;
      XMLObject var7 = null;

      Object var5;
      while (true) {
         if (var1 instanceof NativeWith) {
            Scriptable var8 = var1.getPrototype();
            if (var8 instanceof XMLObject) {
               XMLObject var9 = (XMLObject)var8;
               if (var9.has(var3, var9)) {
                  var6 = var9;
                  var5 = var9.get(var3, var9);
                  break;
               }

               if (var7 == null) {
                  var7 = var9;
               }
            } else {
               var5 = ScriptableObject.getProperty(var8, var3);
               if (var5 != Scriptable.NOT_FOUND) {
                  var6 = var8;
                  break;
               }
            }
         } else if (var1 instanceof NativeCall) {
            var5 = var1.get(var3, var1);
            if (var5 != Scriptable.NOT_FOUND) {
               if (var4) {
                  var6 = ScriptableObject.getTopLevelScope(var2);
               }
               break;
            }
         } else {
            var5 = ScriptableObject.getProperty(var1, var3);
            if (var5 != Scriptable.NOT_FOUND) {
               var6 = var1;
               break;
            }
         }

         var1 = var2;
         var2 = var2.getParentScope();
         if (var2 == null) {
            var5 = topScopeName(var0, var1, var3);
            if (var5 == Scriptable.NOT_FOUND) {
               if (var7 == null || var4) {
                  throw notFoundError(var1, var3);
               }

               var5 = var7.get(var3, var7);
            }

            var6 = var1;
            break;
         }
      }

      if (var4) {
         if (!(var5 instanceof Callable)) {
            throw notFunctionError(var5, var3);
         }

         storeScriptable(var0, var6);
      }

      return var5;
   }

   private static Object topScopeName(Context var0, Scriptable var1, String var2) {
      if (var0.useDynamicScope) {
         var1 = checkDynamicScope(var0.topCallScope, var1);
      }

      return ScriptableObject.getProperty(var1, var2);
   }

   public static Scriptable bind(Context var0, Scriptable var1, String var2) {
      XMLObject var3 = null;
      Scriptable var4 = var1.getParentScope();
      if (var4 != null) {
         label47:
         do {
            if (!(var1 instanceof NativeWith)) {
               while (!ScriptableObject.hasProperty(var1, var2)) {
                  var1 = var4;
                  var4 = var4.getParentScope();
                  if (var4 == null) {
                     break label47;
                  }
               }

               return var1;
            }

            Scriptable var5 = var1.getPrototype();
            if (var5 instanceof XMLObject) {
               XMLObject var6 = (XMLObject)var5;
               if (var6.has(var0, var2)) {
                  return var6;
               }

               if (var3 == null) {
                  var3 = var6;
               }
            } else if (ScriptableObject.hasProperty(var5, var2)) {
               return var5;
            }

            var1 = var4;
            var4 = var4.getParentScope();
         } while (var4 != null);
      }

      if (var0.useDynamicScope) {
         var1 = checkDynamicScope(var0.topCallScope, var1);
      }

      return ScriptableObject.hasProperty(var1, var2) ? var1 : var3;
   }

   public static Object setName(Scriptable var0, Object var1, Context var2, Scriptable var3, String var4) {
      if (var0 != null) {
         ScriptableObject.putProperty(var0, var4, var1);
      } else {
         if (var2.hasFeature(11) || var2.hasFeature(8)) {
            Context.reportWarning(getMessageById("msg.assn.create.strict", var4));
         }

         var0 = ScriptableObject.getTopLevelScope(var3);
         if (var2.useDynamicScope) {
            var0 = checkDynamicScope(var2.topCallScope, var0);
         }

         var0.put(var4, var0, var1);
      }

      return var1;
   }

   public static Object strictSetName(Scriptable var0, Object var1, Context var2, Scriptable var3, String var4) {
      if (var0 != null) {
         ScriptableObject.putProperty(var0, var4, var1);
         return var1;
      } else {
         String var5 = "Assignment to undefined \"" + var4 + "\" in strict mode";
         throw constructError("ReferenceError", var5);
      }
   }

   public static Object setConst(Scriptable var0, Object var1, Context var2, String var3) {
      if (var0 instanceof XMLObject) {
         var0.put(var3, var0, var1);
      } else {
         ScriptableObject.putConstProperty(var0, var3, var1);
      }

      return var1;
   }

   public static Scriptable toIterator(Context var0, Scriptable var1, Scriptable var2, boolean var3) {
      if (ScriptableObject.hasProperty(var2, "__iterator__")) {
         Object var4 = ScriptableObject.getProperty(var2, "__iterator__");
         if (!(var4 instanceof Callable)) {
            throw typeErrorById("msg.invalid.iterator");
         } else {
            Callable var5 = (Callable)var4;
            Object[] var6 = new Object[]{var3 ? Boolean.TRUE : Boolean.FALSE};
            var4 = var5.call(var0, var1, var2, var6);
            if (!(var4 instanceof Scriptable)) {
               throw typeErrorById("msg.iterator.primitive");
            } else {
               return (Scriptable)var4;
            }
         }
      } else {
         return null;
      }
   }

   @Deprecated
   public static Object enumInit(Object var0, Context var1, boolean var2) {
      return enumInit(var0, var1, var2 ? 1 : 0);
   }

   @Deprecated
   public static Object enumInit(Object var0, Context var1, int var2) {
      return enumInit(var0, var1, getTopCallScope(var1), var2);
   }

   public static Object enumInit(Object var0, Context var1, Scriptable var2, int var3) {
      ScriptRuntime.IdEnumeration var4 = new ScriptRuntime.IdEnumeration();
      var4.obj = toObjectOrNull(var1, var0, var2);
      if (var3 == 6) {
         var4.enumType = var3;
         var4.iterator = null;
         return enumInitInOrder(var1, var4);
      }

      if (var4.obj == null) {
         return var4;
      }

      var4.enumType = var3;
      var4.iterator = null;
      if (var3 != 3 && var3 != 4 && var3 != 5) {
         var4.iterator = toIterator(var1, var4.obj.getParentScope(), var4.obj, var3 == 0);
      }

      if (var4.iterator == null) {
         enumChangeObject(var4);
      }

      return var4;
   }

   private static Object enumInitInOrder(Context var0, ScriptRuntime.IdEnumeration var1) {
      if (var1.obj instanceof SymbolScriptable && ScriptableObject.hasProperty(var1.obj, SymbolKey.ITERATOR)) {
         Object var2 = ScriptableObject.getProperty(var1.obj, SymbolKey.ITERATOR);
         if (!(var2 instanceof Callable)) {
            throw typeErrorById("msg.not.iterable", toString(var1.obj));
         }

         Callable var3 = (Callable)var2;
         Scriptable var4 = var1.obj.getParentScope();
         Object[] var5 = new Object[0];
         Object var6 = var3.call(var0, var4, var1.obj, var5);
         if (!(var6 instanceof Scriptable)) {
            throw typeErrorById("msg.not.iterable", toString(var1.obj));
         }

         var1.iterator = (Scriptable)var6;
         return var1;
      } else {
         throw typeErrorById("msg.not.iterable", toString(var1.obj));
      }
   }

   public static void setEnumNumbers(Object var0, boolean var1) {
      ((ScriptRuntime.IdEnumeration)var0).enumNumbers = var1;
   }

   @Deprecated
   public static Boolean enumNext(Object var0) {
      return enumNext(var0, Context.getContext());
   }

   public static Boolean enumNext(Object var0, Context var1) {
      ScriptRuntime.IdEnumeration var2 = (ScriptRuntime.IdEnumeration)var0;
      if (var2.iterator != null) {
         if (var2.enumType == 6) {
            return enumNextInOrder(var2, var1);
         }

         Object var7 = ScriptableObject.getProperty(var2.iterator, "next");
         if (!(var7 instanceof Callable)) {
            return Boolean.FALSE;
         }

         Callable var9 = (Callable)var7;

         try {
            var2.currentId = var9.call(var1, var2.iterator.getParentScope(), var2.iterator, emptyArgs);
            return Boolean.TRUE;
         } catch (JavaScriptException var6) {
            if (var6.getValue() instanceof NativeIterator.StopIteration) {
               return Boolean.FALSE;
            } else {
               throw var6;
            }
         }
      } else {
         while (true) {
            if (var2.obj == null) {
               return Boolean.FALSE;
            }

            if (var2.index != var2.ids.length) {
               Object var3 = var2.ids[var2.index++];
               if ((var2.used == null || !var2.used.has(var3)) && !(var3 instanceof Symbol)) {
                  if (var3 instanceof String) {
                     String var8 = (String)var3;
                     if (var2.obj.has(var8, var2.obj)) {
                        var2.currentId = var8;
                        break;
                     }
                  } else {
                     int var4 = ((Number)var3).intValue();
                     if (var2.obj.has(var4, var2.obj)) {
                        var2.currentId = var2.enumNumbers ? var4 : String.valueOf(var4);
                        break;
                     }
                  }
               }
            } else {
               var2.obj = var2.obj.getPrototype();
               enumChangeObject(var2);
            }
         }

         return Boolean.TRUE;
      }
   }

   private static Boolean enumNextInOrder(ScriptRuntime.IdEnumeration var0, Context var1) {
      Object var2 = ScriptableObject.getProperty(var0.iterator, "next");
      if (!(var2 instanceof Callable)) {
         throw notFunctionError(var0.iterator, "next");
      }

      Callable var3 = (Callable)var2;
      Scriptable var4 = var0.iterator.getParentScope();
      Object var5 = var3.call(var1, var4, var0.iterator, emptyArgs);
      Scriptable var6 = toObject(var1, var4, var5);
      Object var7 = ScriptableObject.getProperty(var6, "done");
      if (var7 != Scriptable.NOT_FOUND && toBoolean(var7)) {
         return Boolean.FALSE;
      }

      var0.currentId = ScriptableObject.getProperty(var6, "value");
      return Boolean.TRUE;
   }

   public static Object enumId(Object var0, Context var1) {
      ScriptRuntime.IdEnumeration var2 = (ScriptRuntime.IdEnumeration)var0;
      if (var2.iterator != null) {
         return var2.currentId;
      }

      switch (var2.enumType) {
         case 0:
         case 3:
            return var2.currentId;
         case 1:
         case 4:
            return enumValue(var0, var1);
         case 2:
         case 5:
            Object[] var3 = new Object[]{var2.currentId, enumValue(var0, var1)};
            return var1.newArray(ScriptableObject.getTopLevelScope(var2.obj), var3);
         default:
            throw Kit.codeBug();
      }
   }

   public static Object enumValue(Object var0, Context var1) {
      ScriptRuntime.IdEnumeration var2 = (ScriptRuntime.IdEnumeration)var0;
      Object var3;
      if (isSymbol(var2.currentId)) {
         SymbolScriptable var4 = ScriptableObject.ensureSymbolScriptable(var2.obj);
         var3 = var4.get((Symbol)var2.currentId, var2.obj);
      } else {
         ScriptRuntime.StringIdOrIndex var5 = toStringIdOrIndex(var2.currentId);
         if (var5.stringId == null) {
            var3 = var2.obj.get(var5.index, var2.obj);
         } else {
            var3 = var2.obj.get(var5.stringId, var2.obj);
         }
      }

      return var3;
   }

   private static void enumChangeObject(ScriptRuntime.IdEnumeration var0) {
      Object[] var1 = null;

      while (var0.obj != null) {
         var1 = var0.obj.getIds();
         if (var1.length != 0) {
            break;
         }

         var0.obj = var0.obj.getPrototype();
      }

      if (var0.obj != null && var0.ids != null) {
         Object[] var2 = var0.ids;
         int var3 = var2.length;
         if (var0.used == null) {
            var0.used = new ObjToIntMap(var3);
         }

         for (int var4 = 0; var4 != var3; var4++) {
            var0.used.intern(var2[var4]);
         }
      }

      var0.ids = var1;
      var0.index = 0;
   }

   public static boolean loadFromIterable(Context var0, Scriptable var1, Object var2, BiConsumer<Object, Object> var3) {
      if (var2 != null && !Undefined.isUndefined(var2)) {
         Object var4 = callIterator(var2, var0, var1);
         if (Undefined.isUndefined(var4)) {
            return false;
         }

         try (IteratorLikeIterable var5 = new IteratorLikeIterable(var0, var1, var4)) {
            for (Object var8 : var5) {
               Scriptable var9 = ScriptableObject.ensureScriptable(var8);
               if (var9 instanceof Symbol) {
                  throw typeErrorById("msg.arg.not.object", typeof(var9));
               }

               Object var10 = var9.get(0, var9);
               if (var10 == Scriptable.NOT_FOUND) {
                  var10 = Undefined.instance;
               }

               Object var11 = var9.get(1, var9);
               if (var11 == Scriptable.NOT_FOUND) {
                  var11 = Undefined.instance;
               }

               var3.accept(var10, var11);
            }
         }

         return true;
      } else {
         return false;
      }
   }

   public static Callable getNameFunctionAndThis(String var0, Context var1, Scriptable var2) {
      Scriptable var3 = var2.getParentScope();
      if (var3 == null) {
         Object var4 = topScopeName(var1, var2, var0);
         if (!(var4 instanceof Callable)) {
            if (var4 == Scriptable.NOT_FOUND) {
               throw notFoundError(var2, var0);
            } else {
               throw notFunctionError(var4, var0);
            }
         } else {
            storeScriptable(var1, var2);
            return (Callable)var4;
         }
      } else {
         return (Callable)nameOrFunction(var1, var2, var3, var0, true);
      }
   }

   @Deprecated
   public static Callable getElemFunctionAndThis(Object var0, Object var1, Context var2) {
      return getElemFunctionAndThis(var0, var1, var2, getTopCallScope(var2));
   }

   public static Callable getElemFunctionAndThis(Object var0, Object var1, Context var2, Scriptable var3) {
      Scriptable var4;
      Object var5;
      if (isSymbol(var1)) {
         var4 = toObjectOrNull(var2, var0, var3);
         if (var4 == null) {
            throw undefCallError(var0, String.valueOf(var1));
         }

         var5 = ScriptableObject.getProperty(var4, (Symbol)var1);
      } else {
         ScriptRuntime.StringIdOrIndex var6 = toStringIdOrIndex(var1);
         if (var6.stringId != null) {
            return getPropFunctionAndThis(var0, var6.stringId, var2, var3);
         }

         var4 = toObjectOrNull(var2, var0, var3);
         if (var4 == null) {
            throw undefCallError(var0, String.valueOf(var1));
         }

         var5 = ScriptableObject.getProperty(var4, var6.index);
      }

      if (!(var5 instanceof Callable)) {
         throw notFunctionError(var5, var1);
      }

      storeScriptable(var2, var4);
      return (Callable)var5;
   }

   @Deprecated
   public static Callable getPropFunctionAndThis(Object var0, String var1, Context var2) {
      return getPropFunctionAndThis(var0, var1, var2, getTopCallScope(var2));
   }

   public static Callable getPropFunctionAndThis(Object var0, String var1, Context var2, Scriptable var3) {
      Scriptable var4 = toObjectOrNull(var2, var0, var3);
      return getPropFunctionAndThisHelper(var0, var1, var2, var4);
   }

   private static Callable getPropFunctionAndThisHelper(Object var0, String var1, Context var2, Scriptable var3) {
      if (var3 == null) {
         throw undefCallError(var0, var1);
      }

      Object var4 = ScriptableObject.getProperty(var3, var1);
      if (!(var4 instanceof Callable)) {
         Object var5 = ScriptableObject.getProperty(var3, "__noSuchMethod__");
         if (var5 instanceof Callable) {
            var4 = new ScriptRuntime.NoSuchMethodShim((Callable)var5, var1);
         }
      }

      if (!(var4 instanceof Callable)) {
         throw notFunctionError(var3, var4, var1);
      }

      storeScriptable(var2, var3);
      return (Callable)var4;
   }

   public static Callable getValueFunctionAndThis(Object var0, Context var1) {
      if (!(var0 instanceof Callable)) {
         throw notFunctionError(var0);
      }

      Callable var2 = (Callable)var0;
      Scriptable var3 = null;
      if (var2 instanceof Scriptable) {
         var3 = ((Scriptable)var2).getParentScope();
      }

      if (var3 == null) {
         if (var1.topCallScope == null) {
            throw new IllegalStateException();
         }

         var3 = var1.topCallScope;
      }

      if (var3.getParentScope() != null && !(var3 instanceof NativeWith) && var3 instanceof NativeCall) {
         var3 = ScriptableObject.getTopLevelScope(var3);
      }

      storeScriptable(var1, var3);
      return var2;
   }

   public static Object callIterator(Object var0, Context var1, Scriptable var2) {
      Callable var3 = getElemFunctionAndThis(var0, SymbolKey.ITERATOR, var1, var2);
      Scriptable var4 = lastStoredScriptable(var1);
      return var3.call(var1, var2, var4, emptyArgs);
   }

   public static boolean isIteratorDone(Context var0, Object var1) {
      if (!(var1 instanceof Scriptable)) {
         return false;
      }

      Object var2 = getObjectProp((Scriptable)var1, "done", var0);
      return toBoolean(var2);
   }

   public static Ref callRef(Callable var0, Scriptable var1, Object[] var2, Context var3) {
      if (var0 instanceof RefCallable) {
         RefCallable var6 = (RefCallable)var0;
         Ref var5 = var6.refCall(var3, var1, var2);
         if (var5 == null) {
            throw new IllegalStateException(var6.getClass().getName() + ".refCall() returned null");
         } else {
            return var5;
         }
      } else {
         String var4 = getMessageById("msg.no.ref.from.function", toString(var0));
         throw constructError("ReferenceError", var4);
      }
   }

   public static Scriptable newObject(Object var0, Context var1, Scriptable var2, Object[] var3) {
      if (!(var0 instanceof Function)) {
         throw notFunctionError(var0);
      }

      Function var4 = (Function)var0;
      return var4.construct(var1, var2, var3);
   }

   public static Object callSpecial(
      Context var0, Callable var1, Scriptable var2, Object[] var3, Scriptable var4, Scriptable var5, int var6, String var7, int var8
   ) {
      if (var6 == 1) {
         if (var2.getParentScope() == null && NativeGlobal.isEvalFunction(var1)) {
            return evalSpecial(var0, var4, var5, var3, var7, var8);
         }
      } else {
         if (var6 != 2) {
            throw Kit.codeBug();
         }

         if (NativeWith.isWithFunction(var1)) {
            throw Context.reportRuntimeErrorById("msg.only.from.new", "With");
         }
      }

      return var1.call(var0, var4, var2, var3);
   }

   public static Object newSpecial(Context var0, Object var1, Object[] var2, Scriptable var3, int var4) {
      if (var4 == 1) {
         if (NativeGlobal.isEvalFunction(var1)) {
            throw typeErrorById("msg.not.ctor", "eval");
         }
      } else {
         if (var4 != 2) {
            throw Kit.codeBug();
         }

         if (NativeWith.isWithFunction(var1)) {
            return NativeWith.newWithSpecial(var0, var3, var2);
         }
      }

      return newObject(var1, var0, var3, var2);
   }

   public static Object applyOrCall(boolean var0, Context var1, Scriptable var2, Scriptable var3, Object[] var4) {
      int var5 = var4.length;
      Callable var6 = getCallable(var3);
      Scriptable var7 = null;
      if (var5 != 0) {
         if (var1.hasFeature(15)) {
            var7 = toObjectOrNull(var1, var4[0], var2);
         } else {
            var7 = var4[0] == Undefined.instance ? Undefined.SCRIPTABLE_UNDEFINED : toObjectOrNull(var1, var4[0], var2);
         }
      }

      if (var7 == null && var1.hasFeature(15)) {
         var7 = getTopCallScope(var1);
      }

      Object[] var8;
      if (var0) {
         var8 = var5 <= 1 ? emptyArgs : getApplyArguments(var1, var4[1]);
      } else if (var5 <= 1) {
         var8 = emptyArgs;
      } else {
         var8 = new Object[var5 - 1];
         System.arraycopy(var4, 1, var8, 0, var5 - 1);
      }

      return var6.call(var1, var2, var7, var8);
   }

   private static boolean isArrayLike(Scriptable var0) {
      return var0 != null && (var0 instanceof NativeArray || var0 instanceof Arguments || ScriptableObject.hasProperty(var0, "length"));
   }

   static Object[] getApplyArguments(Context var0, Object var1) {
      if (var1 == null || Undefined.isUndefined(var1)) {
         return emptyArgs;
      } else if (var1 instanceof Scriptable && isArrayLike((Scriptable)var1)) {
         return var0.getElements((Scriptable)var1);
      } else if (var1 instanceof ScriptableObject) {
         return emptyArgs;
      } else {
         throw typeErrorById("msg.arg.isnt.array");
      }
   }

   static Callable getCallable(Scriptable var0) {
      Callable var1;
      if (var0 instanceof Callable) {
         var1 = (Callable)var0;
      } else {
         if (var0 == null) {
            throw notFunctionError(null, null);
         }

         Object var2 = var0.getDefaultValue(FunctionClass);
         if (!(var2 instanceof Callable)) {
            throw notFunctionError(var2, var0);
         }

         var1 = (Callable)var2;
      }

      return var1;
   }

   public static Object evalSpecial(Context var0, Scriptable var1, Object var2, Object[] var3, String var4, int var5) {
      if (var3.length < 1) {
         return Undefined.instance;
      }

      Object var6 = var3[0];
      if (!(var6 instanceof CharSequence)) {
         if (!var0.hasFeature(11) && !var0.hasFeature(9)) {
            String var13 = getMessageById("msg.eval.nonstring");
            Context.reportWarning(var13);
            return var6;
         } else {
            throw Context.reportRuntimeErrorById("msg.eval.nonstring.strict");
         }
      } else {
         if (var4 == null) {
            int[] var7 = new int[1];
            var4 = Context.getSourcePositionFromStack(var7);
            if (var4 != null) {
               var5 = var7[0];
            } else {
               var4 = "";
            }
         }

         String var12 = makeUrlForGeneratedScript(true, var4, var5);
         ErrorReporter var8 = DefaultErrorReporter.forEval(var0.getErrorReporter());
         Evaluator var9 = Context.createInterpreter();
         if (var9 == null) {
            throw new JavaScriptException("Interpreter not present", var4, var5);
         }

         Script var10 = var0.compileString(var6.toString(), var9, var8, var12, 1, null);
         var9.setEvalScriptFlag(var10);
         Callable var11 = (Callable)var10;
         return var11.call(var0, var1, (Scriptable)var2, emptyArgs);
      }
   }

   public static String typeof(Object var0) {
      if (var0 == null) {
         return "object";
      } else if (var0 == Undefined.instance) {
         return "undefined";
      } else if (var0 instanceof Delegator) {
         return typeof(((Delegator)var0).getDelegee());
      } else if (var0 instanceof ScriptableObject) {
         return ((ScriptableObject)var0).getTypeOf();
      } else if (var0 instanceof Scriptable) {
         return var0 instanceof Callable ? "function" : "object";
      } else if (var0 instanceof CharSequence) {
         return "string";
      } else if (var0 instanceof BigInteger) {
         return "bigint";
      } else if (var0 instanceof Number) {
         return "number";
      } else if (var0 instanceof Boolean) {
         return "boolean";
      } else if (isSymbol(var0)) {
         return "symbol";
      } else {
         throw errorWithClassName("msg.invalid.type", var0);
      }
   }

   public static String typeofName(Scriptable var0, String var1) {
      Context var2 = Context.getContext();
      Scriptable var3 = bind(var2, var0, var1);
      return var3 == null ? "undefined" : typeof(getObjectProp(var3, var1, var2));
   }

   public static boolean isObject(Object var0) {
      if (var0 == null) {
         return false;
      }

      if (Undefined.isUndefined(var0)) {
         return false;
      }

      if (!(var0 instanceof ScriptableObject)) {
         return var0 instanceof Scriptable ? !(var0 instanceof Callable) : false;
      }

      String var1 = ((ScriptableObject)var0).getTypeOf();
      return "object".equals(var1) || "function".equals(var1);
   }

   public static Object add(Object var0, Object var1, Context var2) {
      if (var0 instanceof BigInteger && var1 instanceof BigInteger) {
         return ((BigInteger)var0).add((BigInteger)var1);
      }

      if ((!(var0 instanceof Number) || !(var1 instanceof BigInteger)) && (!(var0 instanceof BigInteger) || !(var1 instanceof Number))) {
         if (var0 instanceof Number && var1 instanceof Number) {
            return wrapNumber(((Number)var0).doubleValue() + ((Number)var1).doubleValue());
         }

         if (var0 instanceof CharSequence && var1 instanceof CharSequence) {
            return new ConsString((CharSequence)var0, (CharSequence)var1);
         }

         if (var0 instanceof XMLObject) {
            Object var3 = ((XMLObject)var0).addValues(var2, true, var1);
            if (var3 != Scriptable.NOT_FOUND) {
               return var3;
            }
         }

         if (var1 instanceof XMLObject) {
            Object var5 = ((XMLObject)var1).addValues(var2, false, var0);
            if (var5 != Scriptable.NOT_FOUND) {
               return var5;
            }
         }

         if (!(var0 instanceof Symbol) && !(var1 instanceof Symbol)) {
            if (var0 instanceof Scriptable) {
               var0 = ((Scriptable)var0).getDefaultValue(null);
            }

            if (var1 instanceof Scriptable) {
               var1 = ((Scriptable)var1).getDefaultValue(null);
            }

            if (!(var0 instanceof CharSequence) && !(var1 instanceof CharSequence)) {
               Number var6 = var0 instanceof Number ? (Number)var0 : toNumeric(var0);
               Number var4 = var1 instanceof Number ? (Number)var1 : toNumeric(var1);
               if (var6 instanceof BigInteger && var4 instanceof BigInteger) {
                  return ((BigInteger)var6).add((BigInteger)var4);
               } else if (!(var6 instanceof BigInteger) && !(var4 instanceof BigInteger)) {
                  return var6.doubleValue() + var4.doubleValue();
               } else {
                  throw typeErrorById("msg.cant.convert.to.number", "BigInt");
               }
            } else {
               return new ConsString(toCharSequence(var0), toCharSequence(var1));
            }
         } else {
            throw typeErrorById("msg.not.a.number");
         }
      } else {
         throw typeErrorById("msg.cant.convert.to.number", "BigInt");
      }
   }

   @Deprecated
   public static CharSequence add(CharSequence var0, Object var1) {
      return new ConsString(var0, toCharSequence(var1));
   }

   @Deprecated
   public static CharSequence add(Object var0, CharSequence var1) {
      return new ConsString(toCharSequence(var0), var1);
   }

   public static Number subtract(Number var0, Number var1) {
      if (var0 instanceof BigInteger && var1 instanceof BigInteger) {
         return ((BigInteger)var0).subtract((BigInteger)var1);
      } else if (!(var0 instanceof BigInteger) && !(var1 instanceof BigInteger)) {
         return var0.doubleValue() - var1.doubleValue();
      } else {
         throw typeErrorById("msg.cant.convert.to.number", "BigInt");
      }
   }

   public static Number multiply(Number var0, Number var1) {
      if (var0 instanceof BigInteger && var1 instanceof BigInteger) {
         return ((BigInteger)var0).multiply((BigInteger)var1);
      } else if (!(var0 instanceof BigInteger) && !(var1 instanceof BigInteger)) {
         return var0.doubleValue() * var1.doubleValue();
      } else {
         throw typeErrorById("msg.cant.convert.to.number", "BigInt");
      }
   }

   public static Number divide(Number var0, Number var1) {
      if (var0 instanceof BigInteger && var1 instanceof BigInteger) {
         if (var1.equals(BigInteger.ZERO)) {
            throw rangeErrorById("msg.division.zero");
         } else {
            return ((BigInteger)var0).divide((BigInteger)var1);
         }
      } else if (!(var0 instanceof BigInteger) && !(var1 instanceof BigInteger)) {
         return var0.doubleValue() / var1.doubleValue();
      } else {
         throw typeErrorById("msg.cant.convert.to.number", "BigInt");
      }
   }

   public static Number remainder(Number var0, Number var1) {
      if (var0 instanceof BigInteger && var1 instanceof BigInteger) {
         if (var1.equals(BigInteger.ZERO)) {
            throw rangeErrorById("msg.division.zero");
         } else {
            return ((BigInteger)var0).remainder((BigInteger)var1);
         }
      } else if (!(var0 instanceof BigInteger) && !(var1 instanceof BigInteger)) {
         return var0.doubleValue() % var1.doubleValue();
      } else {
         throw typeErrorById("msg.cant.convert.to.number", "BigInt");
      }
   }

   public static Number exponentiate(Number var0, Number var1) {
      if (var0 instanceof BigInteger && var1 instanceof BigInteger) {
         if (((BigInteger)var1).signum() == -1) {
            throw rangeErrorById("msg.bigint.negative.exponent");
         }

         try {
            int var2 = ((BigInteger)var1).intValueExact();
            return ((BigInteger)var0).pow(var2);
         } catch (ArithmeticException var3) {
            throw rangeErrorById("msg.bigint.out.of.range.arithmetic");
         }
      } else if (!(var0 instanceof BigInteger) && !(var1 instanceof BigInteger)) {
         return Math.pow(var0.doubleValue(), var1.doubleValue());
      } else {
         throw typeErrorById("msg.cant.convert.to.number", "BigInt");
      }
   }

   public static Number bitwiseAND(Number var0, Number var1) {
      if (var0 instanceof BigInteger && var1 instanceof BigInteger) {
         return ((BigInteger)var0).and((BigInteger)var1);
      } else if (!(var0 instanceof BigInteger) && !(var1 instanceof BigInteger)) {
         int var2 = toInt32(var0.doubleValue()) & toInt32(var1.doubleValue());
         return (double)var2;
      } else {
         throw typeErrorById("msg.cant.convert.to.number", "BigInt");
      }
   }

   public static Number bitwiseOR(Number var0, Number var1) {
      if (var0 instanceof BigInteger && var1 instanceof BigInteger) {
         return ((BigInteger)var0).or((BigInteger)var1);
      } else if (!(var0 instanceof BigInteger) && !(var1 instanceof BigInteger)) {
         int var2 = toInt32(var0.doubleValue()) | toInt32(var1.doubleValue());
         return (double)var2;
      } else {
         throw typeErrorById("msg.cant.convert.to.number", "BigInt");
      }
   }

   public static Number bitwiseXOR(Number var0, Number var1) {
      if (var0 instanceof BigInteger && var1 instanceof BigInteger) {
         return ((BigInteger)var0).xor((BigInteger)var1);
      } else if (!(var0 instanceof BigInteger) && !(var1 instanceof BigInteger)) {
         int var2 = toInt32(var0.doubleValue()) ^ toInt32(var1.doubleValue());
         return (double)var2;
      } else {
         throw typeErrorById("msg.cant.convert.to.number", "BigInt");
      }
   }

   public static Number leftShift(Number var0, Number var1) {
      if (var0 instanceof BigInteger && var1 instanceof BigInteger) {
         try {
            int var4 = ((BigInteger)var1).intValueExact();
            return ((BigInteger)var0).shiftLeft(var4);
         } catch (ArithmeticException var3) {
            throw rangeErrorById("msg.bigint.out.of.range.arithmetic");
         }
      } else if (!(var0 instanceof BigInteger) && !(var1 instanceof BigInteger)) {
         int var2 = toInt32(var0.doubleValue()) << toInt32(var1.doubleValue());
         return (double)var2;
      } else {
         throw typeErrorById("msg.cant.convert.to.number", "BigInt");
      }
   }

   public static Number signedRightShift(Number var0, Number var1) {
      if (var0 instanceof BigInteger && var1 instanceof BigInteger) {
         try {
            int var4 = ((BigInteger)var1).intValueExact();
            return ((BigInteger)var0).shiftRight(var4);
         } catch (ArithmeticException var3) {
            throw rangeErrorById("msg.bigint.out.of.range.arithmetic");
         }
      } else if (!(var0 instanceof BigInteger) && !(var1 instanceof BigInteger)) {
         int var2 = toInt32(var0.doubleValue()) >> toInt32(var1.doubleValue());
         return (double)var2;
      } else {
         throw typeErrorById("msg.cant.convert.to.number", "BigInt");
      }
   }

   public static Number bitwiseNOT(Number var0) {
      if (var0 instanceof BigInteger) {
         return ((BigInteger)var0).not();
      }

      int var1 = ~toInt32(var0.doubleValue());
      return (double)var1;
   }

   @Deprecated
   public static Object nameIncrDecr(Scriptable var0, String var1, int var2) {
      return nameIncrDecr(var0, var1, Context.getContext(), var2);
   }

   public static Object nameIncrDecr(Scriptable var0, String var1, Context var2, int var3) {
      do {
         if (var2.useDynamicScope && var0.getParentScope() == null) {
            var0 = checkDynamicScope(var2.topCallScope, var0);
         }

         Scriptable var4 = var0;

         while (!(var4 instanceof NativeWith) || !(var4.getPrototype() instanceof XMLObject)) {
            Object var5 = var4.get(var1, var0);
            if (var5 != Scriptable.NOT_FOUND) {
               return doScriptableIncrDecr(var4, var1, var0, var5, var3);
            }

            var4 = var4.getPrototype();
            if (var4 == null) {
               break;
            }
         }

         var0 = var0.getParentScope();
      } while (var0 != null);

      throw notFoundError(null, var1);
   }

   @Deprecated
   public static Object propIncrDecr(Object var0, String var1, Context var2, int var3) {
      return propIncrDecr(var0, var1, var2, getTopCallScope(var2), var3);
   }

   public static Object propIncrDecr(Object var0, String var1, Context var2, Scriptable var3, int var4) {
      Scriptable var5 = toObjectOrNull(var2, var0, var3);
      if (var5 == null) {
         throw undefReadError(var0, var1);
      }

      Scriptable var6 = var5;

      do {
         Object var7 = var6.get(var1, var5);
         if (var7 != Scriptable.NOT_FOUND) {
            return doScriptableIncrDecr(var6, var1, var5, var7, var4);
         }

         var6 = var6.getPrototype();
      } while (var6 != null);

      var5.put(var1, var5, NaNobj);
      return NaNobj;
   }

   private static Object doScriptableIncrDecr(Scriptable var0, String var1, Scriptable var2, Object var3, int var4) {
      boolean var5 = (var4 & 2) != 0;
      Number var6;
      if (var3 instanceof Number) {
         var6 = (Number)var3;
      } else {
         var6 = toNumeric(var3);
      }

      Number var7;
      if (var6 instanceof BigInteger) {
         if ((var4 & 1) == 0) {
            var7 = ((BigInteger)var6).add(BigInteger.ONE);
         } else {
            var7 = ((BigInteger)var6).subtract(BigInteger.ONE);
         }
      } else if ((var4 & 1) == 0) {
         var7 = var6.doubleValue() + 1.0;
      } else {
         var7 = var6.doubleValue() - 1.0;
      }

      var0.put(var1, var2, var7);
      return var5 ? var6 : var7;
   }

   @Deprecated
   public static Object elemIncrDecr(Object var0, Object var1, Context var2, int var3) {
      return elemIncrDecr(var0, var1, var2, getTopCallScope(var2), var3);
   }

   public static Object elemIncrDecr(Object var0, Object var1, Context var2, Scriptable var3, int var4) {
      Object var5 = getObjectElem(var0, var1, var2, var3);
      boolean var6 = (var4 & 2) != 0;
      Number var7;
      if (var5 instanceof Number) {
         var7 = (Number)var5;
      } else {
         var7 = toNumeric(var5);
      }

      Number var8;
      if (var7 instanceof BigInteger) {
         if ((var4 & 1) == 0) {
            var8 = ((BigInteger)var7).add(BigInteger.ONE);
         } else {
            var8 = ((BigInteger)var7).subtract(BigInteger.ONE);
         }
      } else if ((var4 & 1) == 0) {
         var8 = var7.doubleValue() + 1.0;
      } else {
         var8 = var7.doubleValue() - 1.0;
      }

      setObjectElem(var0, var1, var8, var2, var3);
      return var6 ? var7 : var8;
   }

   @Deprecated
   public static Object refIncrDecr(Ref var0, Context var1, int var2) {
      return refIncrDecr(var0, var1, getTopCallScope(var1), var2);
   }

   public static Object refIncrDecr(Ref var0, Context var1, Scriptable var2, int var3) {
      Object var4 = var0.get(var1);
      boolean var5 = (var3 & 2) != 0;
      Number var6;
      if (var4 instanceof Number) {
         var6 = (Number)var4;
      } else {
         var6 = toNumeric(var4);
      }

      Number var7;
      if (var6 instanceof BigInteger) {
         if ((var3 & 1) == 0) {
            var7 = ((BigInteger)var6).add(BigInteger.ONE);
         } else {
            var7 = ((BigInteger)var6).subtract(BigInteger.ONE);
         }
      } else if ((var3 & 1) == 0) {
         var7 = var6.doubleValue() + 1.0;
      } else {
         var7 = var6.doubleValue() - 1.0;
      }

      var0.set(var1, var2, var7);
      return var5 ? var6 : var7;
   }

   public static Number negate(Number var0) {
      return var0 instanceof BigInteger ? ((BigInteger)var0).negate() : -var0.doubleValue();
   }

   public static Object toPrimitive(Object var0) {
      return toPrimitive(var0, null);
   }

   public static Object toPrimitive(Object var0, Class<?> var1) {
      if (!(var0 instanceof Scriptable)) {
         return var0;
      } else {
         Scriptable var2 = (Scriptable)var0;
         Object var3 = var2.getDefaultValue(var1);
         if (var3 instanceof Scriptable && !isSymbol(var3)) {
            throw typeErrorById("msg.bad.default.value");
         } else {
            return var3;
         }
      }
   }

   public static boolean eq(Object var0, Object var1) {
      if (var0 != null && !Undefined.isUndefined(var0)) {
         if (var0 instanceof BigInteger) {
            return eqBigInt((BigInteger)var0, var1);
         }

         if (var0 instanceof Number) {
            return eqNumber(((Number)var0).doubleValue(), var1);
         }

         if (var0 == var1) {
            return true;
         }

         if (var0 instanceof CharSequence) {
            return eqString((CharSequence)var0, var1);
         }

         if (var0 instanceof Boolean) {
            boolean var9 = (Boolean)var0;
            if (var1 instanceof Boolean) {
               return var9 == (Boolean)var1;
            }

            if (var1 instanceof ScriptableObject) {
               Object var10 = ((ScriptableObject)var1).equivalentValues(var0);
               if (var10 != Scriptable.NOT_FOUND) {
                  return (Boolean)var10;
               }
            }

            return eqNumber(var9 ? 1.0 : 0.0, var1);
         } else if (var0 instanceof Scriptable) {
            if (var0 instanceof Delegator) {
               var0 = ((Delegator)var0).getDelegee();
               if (var1 instanceof Delegator) {
                  return eq(var0, ((Delegator)var1).getDelegee());
               }

               if (var0 == var1) {
                  return true;
               }
            }

            if (var1 instanceof Delegator && ((Delegator)var1).getDelegee() == var0) {
               return true;
            }

            if (!(var1 instanceof Scriptable)) {
               if (var1 instanceof Boolean) {
                  if (var0 instanceof ScriptableObject) {
                     Object var7 = ((ScriptableObject)var0).equivalentValues(var1);
                     if (var7 != Scriptable.NOT_FOUND) {
                        return (Boolean)var7;
                     }
                  }

                  double var8 = (Boolean)var1 ? 1.0 : 0.0;
                  return eqNumber(var8, var0);
               } else if (var1 instanceof BigInteger) {
                  return eqBigInt((BigInteger)var1, var0);
               } else if (var1 instanceof Number) {
                  return eqNumber(((Number)var1).doubleValue(), var0);
               } else {
                  return var1 instanceof CharSequence ? eqString((CharSequence)var1, var0) : false;
               }
            } else {
               if (var0 instanceof ScriptableObject) {
                  Object var4 = ((ScriptableObject)var0).equivalentValues(var1);
                  if (var4 != Scriptable.NOT_FOUND) {
                     return (Boolean)var4;
                  }
               }

               if (var1 instanceof ScriptableObject) {
                  Object var5 = ((ScriptableObject)var1).equivalentValues(var0);
                  if (var5 != Scriptable.NOT_FOUND) {
                     return (Boolean)var5;
                  }
               }

               if (var0 instanceof Wrapper && var1 instanceof Wrapper) {
                  Object var6 = ((Wrapper)var0).unwrap();
                  Object var3 = ((Wrapper)var1).unwrap();
                  return var6 == var3 || isPrimitive(var6) && isPrimitive(var3) && eq(var6, var3);
               } else {
                  return false;
               }
            }
         } else {
            warnAboutNonJSObject(var0);
            return var0 == var1;
         }
      } else if (var1 != null && !Undefined.isUndefined(var1)) {
         if (var1 instanceof ScriptableObject) {
            Object var2 = ((ScriptableObject)var1).equivalentValues(var0);
            if (var2 != Scriptable.NOT_FOUND) {
               return (Boolean)var2;
            }
         }

         return false;
      } else {
         return true;
      }
   }

   public static boolean same(Object var0, Object var1) {
      if (!typeof(var0).equals(typeof(var1))) {
         return false;
      } else if (var0 instanceof Number) {
         return isNaN(var0) && isNaN(var1) ? true : var0.equals(var1);
      } else {
         return eq(var0, var1);
      }
   }

   public static boolean sameZero(Object var0, Object var1) {
      if (!typeof(var0).equals(typeof(var1))) {
         return false;
      }

      if (var0 instanceof BigInteger) {
         return var0.equals(var1);
      }

      if (var0 instanceof Number) {
         if (isNaN(var0) && isNaN(var1)) {
            return true;
         }

         double var2 = ((Number)var0).doubleValue();
         if (var1 instanceof Number) {
            double var4 = ((Number)var1).doubleValue();
            if (var2 == negativeZero && var4 == 0.0 || var2 == 0.0 && var4 == negativeZero) {
               return true;
            }
         }

         return eqNumber(var2, var1);
      } else {
         return eq(var0, var1);
      }
   }

   public static boolean isNaN(Object var0) {
      if (var0 instanceof Double) {
         return ((Double)var0).isNaN();
      } else {
         return var0 instanceof Float ? ((Float)var0).isNaN() : false;
      }
   }

   public static boolean isPrimitive(Object var0) {
      return var0 == null || Undefined.isUndefined(var0) || var0 instanceof Number || var0 instanceof String || var0 instanceof Boolean;
   }

   static boolean eqNumber(double var0, Object var2) {
      while (var2 != null && !Undefined.isUndefined(var2)) {
         if (var2 instanceof BigInteger) {
            return eqBigInt((BigInteger)var2, var0);
         }

         if (var2 instanceof Number) {
            return var0 == ((Number)var2).doubleValue();
         }

         if (var2 instanceof CharSequence) {
            return var0 == toNumber(var2);
         }

         if (var2 instanceof Boolean) {
            return var0 == ((Boolean)var2 ? 1.0 : 0.0);
         }

         if (isSymbol(var2)) {
            return false;
         }

         if (!(var2 instanceof Scriptable)) {
            warnAboutNonJSObject(var2);
            return false;
         }

         if (var2 instanceof ScriptableObject) {
            Number var3 = wrapNumber(var0);
            Object var4 = ((ScriptableObject)var2).equivalentValues(var3);
            if (var4 != Scriptable.NOT_FOUND) {
               return (Boolean)var4;
            }
         }

         var2 = toPrimitive(var2);
      }

      return false;
   }

   static boolean eqBigInt(BigInteger var0, Object var1) {
      while (var1 != null && !Undefined.isUndefined(var1)) {
         if (var1 instanceof BigInteger) {
            return var0.equals(var1);
         }

         if (var1 instanceof Number) {
            return eqBigInt(var0, ((Number)var1).doubleValue());
         }

         if (var1 instanceof CharSequence) {
            BigInteger var6;
            try {
               var6 = toBigInt(var1);
            } catch (EcmaError var4) {
               return false;
            }

            return var0.equals(var6);
         }

         if (var1 instanceof Boolean) {
            BigInteger var5 = (Boolean)var1 ? BigInteger.ONE : BigInteger.ZERO;
            return var0.equals(var5);
         }

         if (isSymbol(var1)) {
            return false;
         }

         if (!(var1 instanceof Scriptable)) {
            warnAboutNonJSObject(var1);
            return false;
         }

         if (var1 instanceof ScriptableObject) {
            Object var2 = ((ScriptableObject)var1).equivalentValues(var0);
            if (var2 != Scriptable.NOT_FOUND) {
               return (Boolean)var2;
            }
         }

         var1 = toPrimitive(var1);
      }

      return false;
   }

   private static boolean eqBigInt(BigInteger var0, double var1) {
      if (!Double.isNaN(var1) && !Double.isInfinite(var1)) {
         double var3 = Math.ceil(var1);
         if (var3 != var1) {
            return false;
         }

         BigDecimal var5 = new BigDecimal(var0);
         BigDecimal var6 = new BigDecimal(var3, MathContext.UNLIMITED);
         return var5.compareTo(var6) == 0;
      } else {
         return false;
      }
   }

   private static boolean eqString(CharSequence var0, Object var1) {
      while (var1 != null && !Undefined.isUndefined(var1)) {
         if (!(var1 instanceof CharSequence)) {
            if (var1 instanceof BigInteger) {
               BigInteger var6;
               try {
                  var6 = toBigInt(var0);
               } catch (EcmaError var4) {
                  return false;
               }

               return var6.equals(var1);
            }

            if (var1 instanceof Number) {
               return toNumber(var0.toString()) == ((Number)var1).doubleValue();
            }

            if (var1 instanceof Boolean) {
               return toNumber(var0.toString()) == ((Boolean)var1 ? 1.0 : 0.0);
            }

            if (isSymbol(var1)) {
               return false;
            }

            if (var1 instanceof Scriptable) {
               if (var1 instanceof ScriptableObject) {
                  Object var5 = ((ScriptableObject)var1).equivalentValues(var0.toString());
                  if (var5 != Scriptable.NOT_FOUND) {
                     return (Boolean)var5;
                  }
               }

               var1 = toPrimitive(var1);
               continue;
            }

            warnAboutNonJSObject(var1);
            return false;
         }

         CharSequence var2 = (CharSequence)var1;
         return var0.length() == var2.length() && var0.toString().equals(var2.toString());
      }

      return false;
   }

   public static boolean shallowEq(Object var0, Object var1) {
      if (var0 == var1) {
         if (!(var0 instanceof Number)) {
            return true;
         }

         double var2 = ((Number)var0).doubleValue();
         return !Double.isNaN(var2);
      } else if (var0 != null && var0 != Undefined.instance && var0 != Undefined.SCRIPTABLE_UNDEFINED) {
         if (var0 instanceof BigInteger) {
            if (var1 instanceof BigInteger) {
               return var0.equals(var1);
            }
         } else if (var0 instanceof Number && !(var0 instanceof BigInteger)) {
            if (var1 instanceof Number && !(var1 instanceof BigInteger)) {
               return ((Number)var0).doubleValue() == ((Number)var1).doubleValue();
            }
         } else if (var0 instanceof CharSequence) {
            if (var1 instanceof CharSequence) {
               return var0.toString().equals(var1.toString());
            }
         } else if (var0 instanceof Boolean) {
            if (var1 instanceof Boolean) {
               return var0.equals(var1);
            }
         } else {
            if (!(var0 instanceof Scriptable)) {
               warnAboutNonJSObject(var0);
               return var0 == var1;
            }

            if (var0 instanceof Wrapper && var1 instanceof Wrapper) {
               return ((Wrapper)var0).unwrap() == ((Wrapper)var1).unwrap();
            }

            if (var0 instanceof Delegator) {
               var0 = ((Delegator)var0).getDelegee();
               if (var1 instanceof Delegator) {
                  return shallowEq(var0, ((Delegator)var1).getDelegee());
               }

               if (var0 == var1) {
                  return true;
               }
            }

            if (var1 instanceof Delegator && ((Delegator)var1).getDelegee() == var0) {
               return true;
            }
         }

         return false;
      } else {
         return var0 == Undefined.instance && var1 == Undefined.SCRIPTABLE_UNDEFINED || var0 == Undefined.SCRIPTABLE_UNDEFINED && var1 == Undefined.instance;
      }
   }

   public static boolean instanceOf(Object var0, Object var1, Context var2) {
      if (!(var1 instanceof Scriptable)) {
         throw typeErrorById("msg.instanceof.not.object");
      } else {
         return !(var0 instanceof Scriptable) ? false : ((Scriptable)var1).hasInstance((Scriptable)var0);
      }
   }

   public static boolean jsDelegatesTo(Scriptable var0, Scriptable var1) {
      for (Scriptable var2 = var0.getPrototype(); var2 != null; var2 = var2.getPrototype()) {
         if (var2.equals(var1)) {
            return true;
         }
      }

      return false;
   }

   public static boolean in(Object var0, Object var1, Context var2) {
      if (!(var1 instanceof Scriptable)) {
         throw typeErrorById("msg.in.not.object");
      } else {
         return hasObjectElem((Scriptable)var1, var0, var2);
      }
   }

   public static boolean compare(Object var0, Object var1, int var2) {
      assert var2 == 17 || var2 == 15 || var2 == 16 || var2 == 14;
      if (var0 instanceof Number && var1 instanceof Number) {
         return compare((Number)var0, (Number)var1, var2);
      }

      if (!(var0 instanceof Symbol) && !(var1 instanceof Symbol)) {
         if (var0 instanceof Scriptable) {
            var0 = ((Scriptable)var0).getDefaultValue(NumberClass);
         }

         if (var1 instanceof Scriptable) {
            var1 = ((Scriptable)var1).getDefaultValue(NumberClass);
         }

         return var0 instanceof CharSequence && var1 instanceof CharSequence
            ? compareTo(var0.toString(), var1.toString(), var2)
            : compare(toNumeric(var0), toNumeric(var1), var2);
      } else {
         throw typeErrorById("msg.compare.symbol");
      }
   }

   public static boolean compare(Number var0, Number var1, int var2) {
      assert var2 == 17 || var2 == 15 || var2 == 16 || var2 == 14;
      if (var0 instanceof BigInteger && var1 instanceof BigInteger) {
         return compareTo((BigInteger)var0, (BigInteger)var1, var2);
      }

      if (!(var0 instanceof BigInteger) && !(var1 instanceof BigInteger)) {
         return compareTo(var0.doubleValue(), var1.doubleValue(), var2);
      }

      BigDecimal var3;
      if (var0 instanceof BigInteger) {
         var3 = new BigDecimal((BigInteger)var0);
      } else {
         double var4 = var0.doubleValue();
         if (Double.isNaN(var4)) {
            return false;
         }

         if (var4 == Double.POSITIVE_INFINITY) {
            return var2 == 17 || var2 == 16;
         }

         if (var4 == Double.NEGATIVE_INFINITY) {
            return var2 == 15 || var2 == 14;
         }

         var3 = new BigDecimal(var4, MathContext.UNLIMITED);
      }

      BigDecimal var7;
      if (var1 instanceof BigInteger) {
         var7 = new BigDecimal((BigInteger)var1);
      } else {
         double var5 = var1.doubleValue();
         if (Double.isNaN(var5)) {
            return false;
         }

         if (var5 == Double.POSITIVE_INFINITY) {
            return var2 == 15 || var2 == 14;
         }

         if (var5 == Double.NEGATIVE_INFINITY) {
            return var2 == 17 || var2 == 16;
         }

         var7 = new BigDecimal(var5, MathContext.UNLIMITED);
      }

      return compareTo(var3, var7, var2);
   }

   private static <T> boolean compareTo(Comparable<T> var0, T var1, int var2) {
      switch (var2) {
         case 14:
            return var0.compareTo(var1) < 0;
         case 15:
            return var0.compareTo(var1) <= 0;
         case 16:
            return var0.compareTo(var1) > 0;
         case 17:
            return var0.compareTo(var1) >= 0;
         default:
            throw Kit.codeBug();
      }
   }

   private static <T> boolean compareTo(double var0, double var2, int var4) {
      switch (var4) {
         case 14:
            return var0 < var2;
         case 15:
            return var0 <= var2;
         case 16:
            return var0 > var2;
         case 17:
            return var0 >= var2;
         default:
            throw Kit.codeBug();
      }
   }

   public static ScriptableObject getGlobal(Context var0) {
      String var1 = "org.mozilla.javascript.tools.shell.Global";
      Class var2 = Kit.classOrNull("org.mozilla.javascript.tools.shell.Global");
      if (var2 != null) {
         try {
            Class[] var3 = new Class[]{ContextClass};
            Constructor var4 = var2.getConstructor(var3);
            Object[] var5 = new Object[]{var0};
            return (ScriptableObject)var4.newInstance(var5);
         } catch (RuntimeException var6) {
            throw var6;
         } catch (Exception var7) {
         }
      }

      return new ImporterTopLevel(var0);
   }

   public static boolean hasTopCall(Context var0) {
      return var0.topCallScope != null;
   }

   public static Scriptable getTopCallScope(Context var0) {
      Scriptable var1 = var0.topCallScope;
      if (var1 == null) {
         throw new IllegalStateException();
      } else {
         return var1;
      }
   }

   @Deprecated
   public static Object doTopCall(Callable var0, Context var1, Scriptable var2, Scriptable var3, Object[] var4) {
      return doTopCall(var0, var1, var2, var3, var4, var1.isTopLevelStrict);
   }

   public static Object doTopCall(Callable var0, Context var1, Scriptable var2, Scriptable var3, Object[] var4, boolean var5) {
      if (var2 == null) {
         throw new IllegalArgumentException();
      }

      if (var1.topCallScope != null) {
         throw new IllegalStateException();
      }

      var1.topCallScope = ScriptableObject.getTopLevelScope(var2);
      var1.useDynamicScope = var1.hasFeature(7);
      boolean var7 = var1.isTopLevelStrict;
      var1.isTopLevelStrict = var5;
      ContextFactory var8 = var1.getFactory();

      Object var6;
      try {
         var6 = var8.doTopCall(var0, var1, var2, var3, var4);
      } finally {
         var1.topCallScope = null;
         var1.cachedXMLLib = null;
         var1.isTopLevelStrict = var7;
         if (var1.currentActivationCall != null) {
            throw new IllegalStateException();
         }
      }

      return var6;
   }

   static Scriptable checkDynamicScope(Scriptable var0, Scriptable var1) {
      if (var0 == var1) {
         return var0;
      }

      Scriptable var2 = var0;

      do {
         var2 = var2.getPrototype();
         if (var2 == var1) {
            return var0;
         }
      } while (var2 != null);

      return var1;
   }

   public static void addInstructionCount(Context var0, int var1) {
      var0.instructionCount += var1;
      if (var0.instructionCount > var0.instructionThreshold) {
         var0.observeInstructionCount(var0.instructionCount);
         var0.instructionCount = 0;
      }
   }

   public static void initScript(NativeFunction var0, Scriptable var1, Context var2, Scriptable var3, boolean var4) {
      if (var2.topCallScope == null) {
         throw new IllegalStateException();
      }

      int var5 = var0.getParamAndVarCount();
      if (var5 != 0) {
         Scriptable var6 = var3;

         while (var6 instanceof NativeWith) {
            var6 = var6.getParentScope();
         }

         int var7 = var5;

         while (var7-- != 0) {
            String var8 = var0.getParamOrVarName(var7);
            boolean var9 = var0.getParamOrVarConst(var7);
            if (!ScriptableObject.hasProperty(var3, var8)) {
               if (var9) {
                  ScriptableObject.defineConstProperty(var6, var8);
               } else if (!var4) {
                  if (!(var0 instanceof InterpretedFunction) || ((InterpretedFunction)var0).hasFunctionNamed(var8)) {
                     ScriptableObject.defineProperty(var6, var8, Undefined.instance, 4);
                  }
               } else {
                  var6.put(var8, var6, Undefined.instance);
               }
            } else {
               ScriptableObject.redefineProperty(var3, var8, var9);
            }
         }
      }
   }

   @Deprecated
   public static Scriptable createFunctionActivation(NativeFunction var0, Scriptable var1, Object[] var2) {
      return createFunctionActivation(var0, Context.getCurrentContext(), var1, var2, false, false);
   }

   @Deprecated
   public static Scriptable createFunctionActivation(NativeFunction var0, Scriptable var1, Object[] var2, boolean var3) {
      return new NativeCall(var0, Context.getCurrentContext(), var1, var2, false, var3, false);
   }

   public static Scriptable createFunctionActivation(NativeFunction var0, Context var1, Scriptable var2, Object[] var3, boolean var4, boolean var5) {
      return new NativeCall(var0, var1, var2, var3, false, var4, var5);
   }

   @Deprecated
   public static Scriptable createArrowFunctionActivation(NativeFunction var0, Scriptable var1, Object[] var2, boolean var3) {
      return new NativeCall(var0, Context.getCurrentContext(), var1, var2, true, var3, false);
   }

   public static Scriptable createArrowFunctionActivation(NativeFunction var0, Context var1, Scriptable var2, Object[] var3, boolean var4, boolean var5) {
      return new NativeCall(var0, var1, var2, var3, true, var4, var5);
   }

   public static void enterActivationFunction(Context var0, Scriptable var1) {
      if (var0.topCallScope == null) {
         throw new IllegalStateException();
      }

      NativeCall var2 = (NativeCall)var1;
      var2.parentActivationCall = var0.currentActivationCall;
      var0.currentActivationCall = var2;
      var2.defineAttributesForArguments();
   }

   public static void exitActivationFunction(Context var0) {
      NativeCall var1 = var0.currentActivationCall;
      var0.currentActivationCall = var1.parentActivationCall;
      var1.parentActivationCall = null;
   }

   static NativeCall findFunctionActivation(Context var0, Function var1) {
      for (NativeCall var2 = var0.currentActivationCall; var2 != null; var2 = var2.parentActivationCall) {
         if (var2.function == var1) {
            return var2;
         }
      }

      return null;
   }

   public static Scriptable newCatchScope(Throwable var0, Scriptable var1, String var2, Context var3, Scriptable var4) {
      Object var5;
      boolean var6;
      if (var0 instanceof JavaScriptException) {
         var6 = false;
         var5 = ((JavaScriptException)var0).getValue();
      } else {
         var6 = true;
         if (var1 != null) {
            NativeObject var7 = (NativeObject)var1;
            var5 = var7.getAssociatedValue(var0);
            if (var5 == null) {
               Kit.codeBug();
            }
         } else {
            Throwable var10 = null;
            TopLevel.NativeErrors var8;
            String var9;
            RhinoException var16;
            if (var0 instanceof EcmaError) {
               EcmaError var11 = (EcmaError)var0;
               var16 = var11;
               var8 = TopLevel.NativeErrors.valueOf(var11.getName());
               var9 = var11.getErrorMessage();
            } else if (var0 instanceof WrappedException) {
               WrappedException var18 = (WrappedException)var0;
               var16 = var18;
               var10 = var18.getWrappedException();
               if (!isVisible(var3, var10)) {
                  var8 = TopLevel.NativeErrors.InternalError;
                  var9 = var10.getMessage();
               } else {
                  var8 = TopLevel.NativeErrors.JavaException;
                  var9 = var10.getClass().getName() + ": " + var10.getMessage();
               }
            } else if (var0 instanceof EvaluatorException) {
               EvaluatorException var19 = (EvaluatorException)var0;
               var16 = var19;
               var8 = TopLevel.NativeErrors.InternalError;
               var9 = var19.getMessage();
            } else {
               if (!var3.hasFeature(13)) {
                  throw Kit.codeBug();
               }

               var16 = new WrappedException(var0);
               var8 = TopLevel.NativeErrors.JavaException;
               var9 = var0.toString();
            }

            String var20 = var16.sourceName();
            if (var20 == null) {
               var20 = "";
            }

            int var12 = var16.lineNumber();
            Object[] var13;
            if (var12 > 0) {
               var13 = new Object[]{var9, var20, var12};
            } else {
               var13 = new Object[]{var9, var20};
            }

            Scriptable var14 = newNativeError(var3, var4, var8, var13);
            if (var14 instanceof NativeError) {
               ((NativeError)var14).setStackProvider(var16);
            }

            if (var10 != null && isVisible(var3, var10)) {
               Object var15 = var3.getWrapFactory().wrap(var3, var4, var10, null);
               ScriptableObject.defineProperty(var14, "javaException", var15, 7);
            }

            if (isVisible(var3, var16)) {
               Object var21 = var3.getWrapFactory().wrap(var3, var4, var16, null);
               ScriptableObject.defineProperty(var14, "rhinoException", var21, 7);
            }

            var5 = var14;
         }
      }

      NativeObject var17 = new NativeObject();
      if (var2 != null) {
         var17.defineProperty(var2, (Object)var5, 4);
      }

      if (isVisible(var3, var0)) {
         var17.defineProperty("__exception__", (Object)Context.javaToJS(var0, var4), 6);
      }

      if (var6) {
         var17.associateValue(var0, var5);
      }

      return var17;
   }

   public static Scriptable wrapException(Throwable var0, Scriptable var1, Context var2) {
      Throwable var6 = null;
      RhinoException var3;
      String var4;
      String var5;
      if (var0 instanceof EcmaError) {
         EcmaError var7 = (EcmaError)var0;
         var3 = var7;
         var4 = var7.getName();
         var5 = var7.getErrorMessage();
      } else if (var0 instanceof WrappedException) {
         WrappedException var12 = (WrappedException)var0;
         var3 = var12;
         var6 = var12.getWrappedException();
         var4 = "JavaException";
         var5 = var6.getClass().getName() + ": " + var6.getMessage();
      } else if (var0 instanceof EvaluatorException) {
         EvaluatorException var13 = (EvaluatorException)var0;
         var3 = var13;
         var4 = "InternalError";
         var5 = var13.getMessage();
      } else {
         if (!var2.hasFeature(13)) {
            throw Kit.codeBug();
         }

         var3 = new WrappedException(var0);
         var4 = "JavaException";
         var5 = var0.toString();
      }

      String var14 = var3.sourceName();
      if (var14 == null) {
         var14 = "";
      }

      int var8 = var3.lineNumber();
      Object[] var9;
      if (var8 > 0) {
         var9 = new Object[]{var5, var14, var8};
      } else {
         var9 = new Object[]{var5, var14};
      }

      Scriptable var10 = var2.newObject(var1, var4, var9);
      ScriptableObject.putProperty(var10, "name", var4);
      if (var10 instanceof NativeError) {
         ((NativeError)var10).setStackProvider(var3);
      }

      if (var6 != null && isVisible(var2, var6)) {
         Object var11 = var2.getWrapFactory().wrap(var2, var1, var6, null);
         ScriptableObject.defineProperty(var10, "javaException", var11, 7);
      }

      if (isVisible(var2, var3)) {
         Object var15 = var2.getWrapFactory().wrap(var2, var1, var3, null);
         ScriptableObject.defineProperty(var10, "rhinoException", var15, 7);
      }

      return var10;
   }

   private static boolean isVisible(Context var0, Object var1) {
      ClassShutter var2 = var0.getClassShutter();
      return var2 == null || var2.visibleToScripts(var1.getClass().getName());
   }

   public static Scriptable enterWith(Object var0, Context var1, Scriptable var2) {
      Scriptable var3 = toObjectOrNull(var1, var0, var2);
      if (var3 == null) {
         throw typeErrorById("msg.undef.with", toString(var0));
      } else if (var3 instanceof XMLObject) {
         XMLObject var4 = (XMLObject)var3;
         return var4.enterWith(var2);
      } else {
         return new NativeWith(var2, var3);
      }
   }

   public static Scriptable leaveWith(Scriptable var0) {
      NativeWith var1 = (NativeWith)var0;
      return var1.getParentScope();
   }

   public static Scriptable enterDotQuery(Object var0, Scriptable var1) {
      if (!(var0 instanceof XMLObject)) {
         throw notXmlError(var0);
      }

      XMLObject var2 = (XMLObject)var0;
      return var2.enterDotQuery(var1);
   }

   public static Object updateDotQuery(boolean var0, Scriptable var1) {
      NativeWith var2 = (NativeWith)var1;
      return var2.updateDotQuery(var0);
   }

   public static Scriptable leaveDotQuery(Scriptable var0) {
      NativeWith var1 = (NativeWith)var0;
      return var1.getParentScope();
   }

   @Deprecated
   public static void setFunctionProtoAndParent(BaseFunction var0, Scriptable var1) {
      setFunctionProtoAndParent(var0, Context.getCurrentContext(), var1, false);
   }

   public static void setFunctionProtoAndParent(BaseFunction var0, Context var1, Scriptable var2) {
      setFunctionProtoAndParent(var0, var1, var2, false);
   }

   @Deprecated
   public static void setFunctionProtoAndParent(BaseFunction var0, Scriptable var1, boolean var2) {
      setFunctionProtoAndParent(var0, Context.getCurrentContext(), var1, var2);
   }

   public static void setFunctionProtoAndParent(BaseFunction var0, Context var1, Scriptable var2, boolean var3) {
      var0.setParentScope(var2);
      if (var3) {
         var0.setPrototype(ScriptableObject.getGeneratorFunctionPrototype(var2));
      } else {
         var0.setPrototype(ScriptableObject.getFunctionPrototype(var2));
      }

      if (var1 != null && var1.getLanguageVersion() >= 200) {
         var0.setStandardPropertyAttributes(3);
      }
   }

   public static void setObjectProtoAndParent(ScriptableObject var0, Scriptable var1) {
      var1 = ScriptableObject.getTopLevelScope(var1);
      var0.setParentScope(var1);
      Scriptable var2 = ScriptableObject.getClassPrototype(var1, var0.getClassName());
      var0.setPrototype(var2);
   }

   public static void setBuiltinProtoAndParent(ScriptableObject var0, Scriptable var1, TopLevel.Builtins var2) {
      var1 = ScriptableObject.getTopLevelScope(var1);
      var0.setParentScope(var1);
      var0.setPrototype(TopLevel.getBuiltinPrototype(var1, var2));
   }

   public static void initFunction(Context var0, Scriptable var1, NativeFunction var2, int var3, boolean var4) {
      if (var3 == 1) {
         String var5 = var2.getFunctionName();
         if (var5 != null && var5.length() != 0) {
            if (!var4) {
               ScriptableObject.defineProperty(var1, var5, var2, 4);
            } else {
               var1.put(var5, var1, var2);
            }
         }
      } else {
         if (var3 != 3) {
            throw Kit.codeBug();
         }

         String var6 = var2.getFunctionName();
         if (var6 != null && var6.length() != 0) {
            while (var1 instanceof NativeWith) {
               var1 = var1.getParentScope();
            }

            var1.put(var6, var1, var2);
         }
      }
   }

   public static Scriptable newArrayLiteral(Object[] var0, int[] var1, Context var2, Scriptable var3) {
      byte var4 = 2;
      int var5 = var0.length;
      int var6 = 0;
      if (var1 != null) {
         var6 = var1.length;
      }

      int var7 = var5 + var6;
      if (var7 > 1 && var6 * 2 < var7) {
         Object[] var12;
         if (var6 == 0) {
            var12 = var0;
         } else {
            var12 = new Object[var7];
            int var13 = 0;
            int var14 = 0;
            int var15 = 0;

            while (var14 != var7) {
               if (var13 != var6 && var1[var13] == var14) {
                  var12[var14] = Scriptable.NOT_FOUND;
                  var13++;
               } else {
                  var12[var14] = var0[var15];
                  var15++;
               }

               var14++;
            }
         }

         return var2.newArray(var3, var12);
      } else {
         Scriptable var8 = var2.newArray(var3, var7);
         int var9 = 0;
         int var10 = 0;
         int var11 = 0;

         while (var10 != var7) {
            if (var9 != var6 && var1[var9] == var10) {
               var9++;
            } else {
               var8.put(var10, var8, var0[var11]);
               var11++;
            }

            var10++;
         }

         return var8;
      }
   }

   @Deprecated
   public static Scriptable newObjectLiteral(Object[] var0, Object[] var1, Context var2, Scriptable var3) {
      return newObjectLiteral(var0, var1, null, var2, var3);
   }

   public static Scriptable newObjectLiteral(Object[] var0, Object[] var1, int[] var2, Context var3, Scriptable var4) {
      Scriptable var5 = var3.newObject(var4);
      int var6 = var0 == null ? 0 : var0.length;

      for (int var7 = 0; var7 != var6; var7++) {
         Object var8 = var0[var7];
         int var9 = var2 == null ? 0 : var2[var7];
         Object var10 = var1[var7];
         if (var9 == 0) {
            if (var8 instanceof Symbol) {
               Symbol var11 = (Symbol)var8;
               SymbolScriptable var12 = (SymbolScriptable)var5;
               var12.put(var11, var5, var10);
            } else if (var8 instanceof Integer) {
               int var16 = (Integer)var8;
               var5.put(var16, var5, var10);
            } else {
               String var17 = toString(var8);
               if (isSpecialProperty(var17)) {
                  Ref var19 = specialRef(var5, var17, var3, var4);
                  var19.set(var3, var4, var10);
               } else {
                  var5.put(var17, var5, var10);
               }
            }
         } else {
            ScriptableObject var18 = (ScriptableObject)var5;
            Callable var20 = (Callable)var10;
            boolean var13 = var9 == 1;
            String var14 = var8 instanceof String ? (String)var8 : null;
            int var15 = var14 == null ? (Integer)var8 : 0;
            var18.setGetterOrSetter(var14, var15, var20, var13);
         }
      }

      return var5;
   }

   public static boolean isArrayObject(Object var0) {
      return var0 instanceof NativeArray || var0 instanceof Arguments;
   }

   public static Object[] getArrayElements(Scriptable var0) {
      Context var1 = Context.getContext();
      long var2 = NativeArray.getLengthProperty(var1, var0);
      if (var2 > 2147483647L) {
         throw new IllegalArgumentException();
      }

      int var4 = (int)var2;
      if (var4 == 0) {
         return emptyArgs;
      }

      Object[] var5 = new Object[var4];

      for (int var6 = 0; var6 < var4; var6++) {
         Object var7 = ScriptableObject.getProperty(var0, var6);
         var5[var6] = var7 == Scriptable.NOT_FOUND ? Undefined.instance : var7;
      }

      return var5;
   }

   static void checkDeprecated(Context var0, String var1) {
      int var2 = var0.getLanguageVersion();
      if (var2 >= 140 || var2 == 0) {
         String var3 = getMessageById("msg.deprec.ctor", var1);
         if (var2 != 0) {
            throw Context.reportRuntimeError(var3);
         }

         Context.reportWarning(var3);
      }
   }

   @Deprecated
   public static String getMessage0(String var0) {
      return getMessage(var0, null);
   }

   @Deprecated
   public static String getMessage1(String var0, Object var1) {
      Object[] var2 = new Object[]{var1};
      return getMessage(var0, var2);
   }

   @Deprecated
   public static String getMessage2(String var0, Object var1, Object var2) {
      Object[] var3 = new Object[]{var1, var2};
      return getMessage(var0, var3);
   }

   @Deprecated
   public static String getMessage3(String var0, Object var1, Object var2, Object var3) {
      Object[] var4 = new Object[]{var1, var2, var3};
      return getMessage(var0, var4);
   }

   @Deprecated
   public static String getMessage4(String var0, Object var1, Object var2, Object var3, Object var4) {
      Object[] var5 = new Object[]{var1, var2, var3, var4};
      return getMessage(var0, var5);
   }

   @Deprecated
   public static String getMessage(String var0, Object[] var1) {
      return messageProvider.getMessage(var0, var1);
   }

   public static String getMessageById(String var0, Object... var1) {
      return messageProvider.getMessage(var0, var1);
   }

   public static EcmaError constructError(String var0, String var1) {
      int[] var2 = new int[1];
      String var3 = Context.getSourcePositionFromStack(var2);
      return constructError(var0, var1, var3, var2[0], null, 0);
   }

   public static EcmaError constructError(String var0, String var1, int var2) {
      int[] var3 = new int[1];
      String var4 = Context.getSourcePositionFromStack(var3);
      if (var3[0] != 0) {
         var3[0] += var2;
      }

      return constructError(var0, var1, var4, var3[0], null, 0);
   }

   public static EcmaError constructError(String var0, String var1, String var2, int var3, String var4, int var5) {
      return new EcmaError(var0, var1, var2, var3, var4, var5);
   }

   public static EcmaError rangeError(String var0) {
      return constructError("RangeError", var0);
   }

   public static EcmaError rangeErrorById(String var0, Object... var1) {
      String var2 = getMessageById(var0, var1);
      return rangeError(var2);
   }

   public static EcmaError typeError(String var0) {
      return constructError("TypeError", var0);
   }

   public static EcmaError typeErrorById(String var0, Object... var1) {
      String var2 = getMessageById(var0, var1);
      return typeError(var2);
   }

   @Deprecated
   public static EcmaError typeError0(String var0) {
      String var1 = getMessage0(var0);
      return typeError(var1);
   }

   @Deprecated
   public static EcmaError typeError1(String var0, Object var1) {
      String var2 = getMessage1(var0, var1);
      return typeError(var2);
   }

   @Deprecated
   public static EcmaError typeError2(String var0, Object var1, Object var2) {
      String var3 = getMessage2(var0, var1, var2);
      return typeError(var3);
   }

   @Deprecated
   public static EcmaError typeError3(String var0, String var1, String var2, String var3) {
      String var4 = getMessage3(var0, var1, var2, var3);
      return typeError(var4);
   }

   public static RuntimeException undefReadError(Object var0, Object var1) {
      return typeErrorById("msg.undef.prop.read", toString(var0), toString(var1));
   }

   public static RuntimeException undefCallError(Object var0, Object var1) {
      return typeErrorById("msg.undef.method.call", toString(var0), toString(var1));
   }

   public static RuntimeException undefWriteError(Object var0, Object var1, Object var2) {
      return typeErrorById("msg.undef.prop.write", toString(var0), toString(var1), toString(var2));
   }

   private static RuntimeException undefDeleteError(Object var0, Object var1) {
      throw typeErrorById("msg.undef.prop.delete", toString(var0), toString(var1));
   }

   public static RuntimeException notFoundError(Scriptable var0, String var1) {
      String var2 = getMessageById("msg.is.not.defined", var1);
      throw constructError("ReferenceError", var2);
   }

   public static RuntimeException notFunctionError(Object var0) {
      return notFunctionError(var0, var0);
   }

   public static RuntimeException notFunctionError(Object var0, Object var1) {
      String var2 = var1 == null ? "null" : var1.toString();
      return var0 == Scriptable.NOT_FOUND ? typeErrorById("msg.function.not.found", var2) : typeErrorById("msg.isnt.function", var2, typeof(var0));
   }

   public static RuntimeException notFunctionError(Object var0, Object var1, String var2) {
      String var3 = toString(var0);
      if (var0 instanceof NativeFunction) {
         int var4 = var3.indexOf(41);
         int var5 = var3.indexOf(123, var4);
         if (var5 > -1) {
            var3 = var3.substring(0, var5 + 1) + "...}";
         }
      }

      return var1 == Scriptable.NOT_FOUND
         ? typeErrorById("msg.function.not.found.in", var2, var3)
         : typeErrorById("msg.isnt.function.in", var2, var3, typeof(var1));
   }

   private static RuntimeException notXmlError(Object var0) {
      throw typeErrorById("msg.isnt.xml.object", toString(var0));
   }

   public static EcmaError syntaxError(String var0) {
      return constructError("SyntaxError", var0);
   }

   public static EcmaError syntaxErrorById(String var0, Object... var1) {
      String var2 = getMessageById(var0, var1);
      return syntaxError(var2);
   }

   private static void warnAboutNonJSObject(Object var0) {
      String var1 = getMessageById("params.omit.non.js.object.warning");
      if (!"true".equals(var1)) {
         String var2 = getMessageById("msg.non.js.object.warning", var0, var0.getClass().getName());
         Context.reportWarning(var2);
         System.err.println(var2);
      }
   }

   public static RegExpProxy getRegExpProxy(Context var0) {
      return var0.getRegExpProxy();
   }

   public static void setRegExpProxy(Context var0, RegExpProxy var1) {
      if (var1 == null) {
         throw new IllegalArgumentException();
      }

      var0.regExpProxy = var1;
   }

   public static RegExpProxy checkRegExpProxy(Context var0) {
      RegExpProxy var1 = getRegExpProxy(var0);
      if (var1 == null) {
         throw Context.reportRuntimeErrorById("msg.no.regexp");
      } else {
         return var1;
      }
   }

   public static Scriptable wrapRegExp(Context var0, Scriptable var1, Object var2) {
      return var0.getRegExpProxy().wrapRegExp(var0, var1, var2);
   }

   public static Scriptable getTemplateLiteralCallSite(Context var0, Scriptable var1, Object[] var2, int var3) {
      Object var4 = var2[var3];
      if (var4 instanceof Scriptable) {
         return (Scriptable)var4;
      }

      assert var4 instanceof String[];
      String[] var5 = (String[])var4;
      assert (var5.length & 1) == 0;
      ScriptableObject var6 = (ScriptableObject)var0.newArray(var1, var5.length >>> 1);
      ScriptableObject var7 = (ScriptableObject)var0.newArray(var1, var5.length >>> 1);
      var6.put("raw", var6, var7);
      var6.setAttributes("raw", 2);
      byte var8 = 0;

      for (int var9 = var5.length; var8 < var9; var8 += 2) {
         int var10 = var8 >>> 1;
         var6.put(var10, var6, var5[var8] == null ? Undefined.instance : var5[var8]);
         var7.put(var10, var7, var5[var8 + 1]);
      }

      AbstractEcmaObjectOperations.setIntegrityLevel(var0, var7, AbstractEcmaObjectOperations.INTEGRITY_LEVEL.FROZEN);
      AbstractEcmaObjectOperations.setIntegrityLevel(var0, var6, AbstractEcmaObjectOperations.INTEGRITY_LEVEL.FROZEN);
      var2[var3] = var6;
      return var6;
   }

   private static XMLLib currentXMLLib(Context var0) {
      if (var0.topCallScope == null) {
         throw new IllegalStateException();
      }

      XMLLib var1 = var0.cachedXMLLib;
      if (var1 == null) {
         var1 = XMLLib.extractFromScope(var0.topCallScope);
         if (var1 == null) {
            throw new IllegalStateException();
         }

         var0.cachedXMLLib = var1;
      }

      return var1;
   }

   public static String escapeAttributeValue(Object var0, Context var1) {
      XMLLib var2 = currentXMLLib(var1);
      return var2.escapeAttributeValue(var0);
   }

   public static String escapeTextValue(Object var0, Context var1) {
      XMLLib var2 = currentXMLLib(var1);
      return var2.escapeTextValue(var0);
   }

   public static Ref memberRef(Object var0, Object var1, Context var2, int var3) {
      if (!(var0 instanceof XMLObject)) {
         throw notXmlError(var0);
      }

      XMLObject var4 = (XMLObject)var0;
      return var4.memberRef(var2, var1, var3);
   }

   public static Ref memberRef(Object var0, Object var1, Object var2, Context var3, int var4) {
      if (!(var0 instanceof XMLObject)) {
         throw notXmlError(var0);
      }

      XMLObject var5 = (XMLObject)var0;
      return var5.memberRef(var3, var1, var2, var4);
   }

   public static Ref nameRef(Object var0, Context var1, Scriptable var2, int var3) {
      XMLLib var4 = currentXMLLib(var1);
      return var4.nameRef(var1, var0, var2, var3);
   }

   public static Ref nameRef(Object var0, Object var1, Context var2, Scriptable var3, int var4) {
      XMLLib var5 = currentXMLLib(var2);
      return var5.nameRef(var2, var0, var1, var3, var4);
   }

   public static void storeUint32Result(Context var0, long var1) {
      if (var1 >>> 32 != 0L) {
         throw new IllegalArgumentException();
      }

      var0.scratchUint32 = var1;
   }

   public static long lastUint32Result(Context var0) {
      long var1 = var0.scratchUint32;
      if (var1 >>> 32 != 0L) {
         throw new IllegalStateException();
      } else {
         return var1;
      }
   }

   private static void storeScriptable(Context var0, Scriptable var1) {
      if (var0.scratchScriptable != null) {
         throw new IllegalStateException();
      }

      var0.scratchScriptable = var1;
   }

   public static Scriptable lastStoredScriptable(Context var0) {
      Scriptable var1 = var0.scratchScriptable;
      var0.scratchScriptable = null;
      return var1;
   }

   static String makeUrlForGeneratedScript(boolean var0, String var1, int var2) {
      return var0 ? var1 + '#' + var2 + "(eval)" : var1 + '#' + var2 + "(Function)";
   }

   static boolean isGeneratedScript(String var0) {
      return var0.indexOf("(eval)") >= 0 || var0.indexOf("(Function)") >= 0;
   }

   static boolean isSymbol(Object var0) {
      return var0 instanceof NativeSymbol && ((NativeSymbol)var0).isSymbol() || var0 instanceof SymbolKey;
   }

   private static RuntimeException errorWithClassName(String var0, Object var1) {
      return Context.reportRuntimeErrorById(var0, var1.getClass().getName());
   }

   public static JavaScriptException throwError(Context var0, Scriptable var1, String var2) {
      int[] var3 = new int[]{0};
      String var4 = Context.getSourcePositionFromStack(var3);
      Scriptable var5 = newBuiltinObject(var0, var1, TopLevel.Builtins.Error, new Object[]{var2, var4, var3[0]});
      return new JavaScriptException(var5, var4, var3[0]);
   }

   public static JavaScriptException throwCustomError(Context var0, Scriptable var1, String var2, String var3) {
      int[] var4 = new int[]{0};
      String var5 = Context.getSourcePositionFromStack(var4);
      Scriptable var6 = var0.newObject(var1, var2, new Object[]{var3, var5, var4[0]});
      return new JavaScriptException(var6, var5, var4[0]);
   }

   private static class DefaultMessageProvider implements ScriptRuntime.MessageProvider {
      private DefaultMessageProvider() {
      }

      @Override
      public String getMessage(String var1, Object[] var2) {
         String var3 = "org.mozilla.javascript.resources.Messages";
         Context var4 = Context.getCurrentContext();
         Locale var5 = var4 != null ? var4.getLocale() : Locale.getDefault();
         ResourceBundle var6 = ResourceBundle.getBundle("org.mozilla.javascript.resources.Messages", var5);

         String var7;
         try {
            var7 = var6.getString(var1);
         } catch (MissingResourceException var9) {
            throw new RuntimeException("no message resource found for message property " + var1);
         }

         MessageFormat var8 = new MessageFormat(var7);
         return var8.format(var2);
      }
   }

   private static class IdEnumeration implements Serializable {
      private static final long serialVersionUID = 1L;
      Scriptable obj;
      Object[] ids;
      ObjToIntMap used;
      Object currentId;
      int index;
      int enumType;
      boolean enumNumbers;
      Scriptable iterator;

      private IdEnumeration() {
      }
   }

   public interface MessageProvider {
      String getMessage(String var1, Object[] var2);
   }

   static class NoSuchMethodShim implements Callable {
      String methodName;
      Callable noSuchMethodMethod;

      NoSuchMethodShim(Callable var1, String var2) {
         this.noSuchMethodMethod = var1;
         this.methodName = var2;
      }

      @Override
      public Object call(Context var1, Scriptable var2, Scriptable var3, Object[] var4) {
         Object[] var5 = new Object[]{this.methodName, ScriptRuntime.newArrayLiteral(var4, null, var1, var2)};
         return this.noSuchMethodMethod.call(var1, var2, var3, var5);
      }
   }

   public static final class StringIdOrIndex {
      final String stringId;
      final int index;

      StringIdOrIndex(String var1) {
         this.stringId = var1;
         this.index = -1;
      }

      StringIdOrIndex(int var1) {
         this.stringId = null;
         this.index = var1;
      }

      public String getStringId() {
         return this.stringId;
      }

      public int getIndex() {
         return this.index;
      }
   }
}
