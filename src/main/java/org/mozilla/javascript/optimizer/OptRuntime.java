package org.mozilla.javascript.optimizer;

import org.mozilla.javascript.ArrowFunction;
import org.mozilla.javascript.Callable;
import org.mozilla.javascript.Context;
import org.mozilla.javascript.ContextFactory;
import org.mozilla.javascript.ES6Generator;
import org.mozilla.javascript.Function;
import org.mozilla.javascript.JavaScriptException;
import org.mozilla.javascript.NativeFunction;
import org.mozilla.javascript.NativeGenerator;
import org.mozilla.javascript.NativeIterator;
import org.mozilla.javascript.Script;
import org.mozilla.javascript.ScriptRuntime;
import org.mozilla.javascript.Scriptable;
import org.mozilla.javascript.ScriptableObject;
import org.mozilla.javascript.Undefined;

public final class OptRuntime extends ScriptRuntime {
   public static final Double oneObj = 1.0;
   public static final Double minusOneObj = -1.0;

   public static Object call0(Callable var0, Scriptable var1, Context var2, Scriptable var3) {
      return var0.call(var2, var3, var1, ScriptRuntime.emptyArgs);
   }

   public static Object call1(Callable var0, Scriptable var1, Object var2, Context var3, Scriptable var4) {
      return var0.call(var3, var4, var1, new Object[]{var2});
   }

   public static Object call2(Callable var0, Scriptable var1, Object var2, Object var3, Context var4, Scriptable var5) {
      return var0.call(var4, var5, var1, new Object[]{var2, var3});
   }

   public static Object callN(Callable var0, Scriptable var1, Object[] var2, Context var3, Scriptable var4) {
      return var0.call(var3, var4, var1, var2);
   }

   public static Object callName(Object[] var0, String var1, Context var2, Scriptable var3) {
      Callable var4 = getNameFunctionAndThis(var1, var2, var3);
      Scriptable var5 = lastStoredScriptable(var2);
      return var4.call(var2, var3, var5, var0);
   }

   public static Object callName0(String var0, Context var1, Scriptable var2) {
      Callable var3 = getNameFunctionAndThis(var0, var1, var2);
      Scriptable var4 = lastStoredScriptable(var1);
      return var3.call(var1, var2, var4, ScriptRuntime.emptyArgs);
   }

   public static Object callProp0(Object var0, String var1, Context var2, Scriptable var3) {
      Callable var4 = getPropFunctionAndThis(var0, var1, var2, var3);
      Scriptable var5 = lastStoredScriptable(var2);
      return var4.call(var2, var3, var5, ScriptRuntime.emptyArgs);
   }

   public static Object add(Object var0, double var1, Context var3) {
      if (var0 instanceof Double) {
         return (Double)var0 + var1;
      } else {
         return var0 instanceof Integer ? ((Integer)var0).intValue() + var1 : ScriptRuntime.add(var0, var1, var3);
      }
   }

   public static Object add(double var0, Object var2, Context var3) {
      if (var2 instanceof Double) {
         return var0 + (Double)var2;
      } else {
         return var2 instanceof Integer ? var0 + ((Integer)var2).intValue() : ScriptRuntime.add(var0, var2, var3);
      }
   }

   @Deprecated
   public static Object elemIncrDecr(Object var0, double var1, Context var3, int var4) {
      return elemIncrDecr(var0, var1, var3, getTopCallScope(var3), var4);
   }

   public static Object elemIncrDecr(Object var0, double var1, Context var3, Scriptable var4, int var5) {
      return ScriptRuntime.elemIncrDecr(var0, var1, var3, var4, var5);
   }

   public static Object[] padStart(Object[] var0, int var1) {
      Object[] var2 = new Object[var0.length + var1];
      System.arraycopy(var0, 0, var2, var1, var0.length);
      return var2;
   }

   public static void initFunction(NativeFunction var0, int var1, Scriptable var2, Context var3) {
      ScriptRuntime.initFunction(var3, var2, var0, var1, false);
   }

   public static Function bindThis(NativeFunction var0, Context var1, Scriptable var2, Scriptable var3) {
      return new ArrowFunction(var1, var2, var0, var3);
   }

   public static Object callSpecial(
      Context var0, Callable var1, Scriptable var2, Object[] var3, Scriptable var4, Scriptable var5, int var6, String var7, int var8
   ) {
      return ScriptRuntime.callSpecial(var0, var1, var2, var3, var4, var5, var6, var7, var8);
   }

   public static Object newObjectSpecial(Context var0, Object var1, Object[] var2, Scriptable var3, Scriptable var4, int var5) {
      return ScriptRuntime.newSpecial(var0, var1, var2, var3, var5);
   }

   public static Double wrapDouble(double var0) {
      if (var0 == 0.0) {
         if (1.0 / var0 > 0.0) {
            return zeroObj;
         }
      } else {
         if (var0 == 1.0) {
            return oneObj;
         }

         if (var0 == -1.0) {
            return minusOneObj;
         }

         if (Double.isNaN(var0)) {
            return NaNobj;
         }
      }

      return var0;
   }

   static String encodeIntArray(int[] var0) {
      if (var0 == null) {
         return null;
      }

      int var1 = var0.length;
      char[] var2 = new char[1 + var1 * 2];
      var2[0] = 1;

      for (int var3 = 0; var3 != var1; var3++) {
         int var4 = var0[var3];
         int var5 = 1 + var3 * 2;
         var2[var5] = (char)(var4 >>> 16);
         var2[var5 + 1] = (char)var4;
      }

      return new String(var2);
   }

   private static int[] decodeIntArray(String var0, int var1) {
      if (var1 == 0) {
         if (var0 != null) {
            throw new IllegalArgumentException();
         } else {
            return null;
         }
      } else {
         if (var0.length() != 1 + var1 * 2 && var0.charAt(0) != 1) {
            throw new IllegalArgumentException();
         }

         int[] var2 = new int[var1];

         for (int var3 = 0; var3 != var1; var3++) {
            int var4 = 1 + var3 * 2;
            var2[var3] = var0.charAt(var4) << 16 | var0.charAt(var4 + 1);
         }

         return var2;
      }
   }

   public static Scriptable newArrayLiteral(Object[] var0, String var1, int var2, Context var3, Scriptable var4) {
      int[] var5 = decodeIntArray(var1, var2);
      return newArrayLiteral(var0, var5, var3, var4);
   }

   public static void main(Script var0, String[] var1) {
      ContextFactory.getGlobal().call(var2 -> {
         ScriptableObject var3 = getGlobal(var2);
         Object[] var4 = new Object[var1.length];
         System.arraycopy(var1, 0, var4, 0, var1.length);
         Scriptable var5 = var2.newArray(var3, var4);
         var3.defineProperty("arguments", var5, 2);
         var0.exec(var2, var3);
         return null;
      });
   }

   public static void throwStopIteration(Object var0, Object var1) {
      Object var2 = getGeneratorReturnValue(var1);
      Object var3 = var2 == Undefined.instance ? NativeIterator.getStopIterationObject((Scriptable)var0) : new NativeIterator.StopIteration(var2);
      throw new JavaScriptException(var3, "", 0);
   }

   public static Scriptable createNativeGenerator(NativeFunction var0, Scriptable var1, Scriptable var2, int var3, int var4) {
      OptRuntime.GeneratorState var5 = new OptRuntime.GeneratorState(var2, var3, var4);
      return Context.getCurrentContext().getLanguageVersion() >= 200 ? new ES6Generator(var1, var0, var5) : new NativeGenerator(var1, var0, var5);
   }

   public static Object[] getGeneratorStackState(Object var0) {
      OptRuntime.GeneratorState var1 = (OptRuntime.GeneratorState)var0;
      if (var1.stackState == null) {
         var1.stackState = new Object[var1.maxStack];
      }

      return var1.stackState;
   }

   public static Object[] getGeneratorLocalsState(Object var0) {
      OptRuntime.GeneratorState var1 = (OptRuntime.GeneratorState)var0;
      if (var1.localsState == null) {
         var1.localsState = new Object[var1.maxLocals];
      }

      return var1.localsState;
   }

   public static void setGeneratorReturnValue(Object var0, Object var1) {
      OptRuntime.GeneratorState var2 = (OptRuntime.GeneratorState)var0;
      var2.returnValue = var1;
   }

   public static Object getGeneratorReturnValue(Object var0) {
      OptRuntime.GeneratorState var1 = (OptRuntime.GeneratorState)var0;
      return var1.returnValue == null ? Undefined.instance : var1.returnValue;
   }

   public static class GeneratorState {
      static final String CLASS_NAME = "org/mozilla/javascript/optimizer/OptRuntime$GeneratorState";
      public int resumptionPoint;
      static final String resumptionPoint_NAME = "resumptionPoint";
      static final String resumptionPoint_TYPE = "I";
      public Scriptable thisObj;
      static final String thisObj_NAME = "thisObj";
      static final String thisObj_TYPE = "Lorg/mozilla/javascript/Scriptable;";
      Object[] stackState;
      Object[] localsState;
      int maxLocals;
      int maxStack;
      Object returnValue;

      GeneratorState(Scriptable var1, int var2, int var3) {
         this.thisObj = var1;
         this.maxLocals = var2;
         this.maxStack = var3;
      }
   }
}
