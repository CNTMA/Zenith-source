package org.mozilla.javascript;

import java.io.Serializable;
import java.math.BigInteger;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class NativeConsole extends IdScriptableObject {
   private static final long serialVersionUID = 5694613212458273057L;
   private static final Object CONSOLE_TAG = "Console";
   private static final String DEFAULT_LABEL = "default";
   private static final Pattern FMT_REG = Pattern.compile("%[sfdioOc%]");
   private final Map<String, Long> timers = new ConcurrentHashMap<>();
   private final Map<String, AtomicInteger> counters = new ConcurrentHashMap<>();
   private final NativeConsole.ConsolePrinter printer;
   private static final int Id_toSource = 1;
   private static final int Id_trace = 2;
   private static final int Id_debug = 3;
   private static final int Id_log = 4;
   private static final int Id_info = 5;
   private static final int Id_warn = 6;
   private static final int Id_error = 7;
   private static final int Id_assert = 8;
   private static final int Id_count = 9;
   private static final int Id_countReset = 10;
   private static final int Id_time = 11;
   private static final int Id_timeEnd = 12;
   private static final int Id_timeLog = 13;
   private static final int LAST_METHOD_ID = 13;
   private static final int MAX_ID = 13;

   public static void init(Scriptable var0, boolean var1, NativeConsole.ConsolePrinter var2) {
      NativeConsole var3 = new NativeConsole(var2);
      var3.activatePrototypeMap(13);
      var3.setPrototype(getObjectPrototype(var0));
      var3.setParentScope(var0);
      if (var1) {
         var3.sealObject();
      }

      ScriptableObject.defineProperty(var0, "console", var3, 2);
   }

   private NativeConsole(NativeConsole.ConsolePrinter var1) {
      this.printer = var1;
   }

   @Override
   public String getClassName() {
      return "Console";
   }

   @Override
   protected void initPrototypeId(int var1) {
      if (var1 > 13) {
         throw new IllegalStateException(String.valueOf(var1));
      }

      String var2;
      byte var3;
      switch (var1) {
         case 1:
            var3 = 0;
            var2 = "toSource";
            break;
         case 2:
            var3 = 1;
            var2 = "trace";
            break;
         case 3:
            var3 = 1;
            var2 = "debug";
            break;
         case 4:
            var3 = 1;
            var2 = "log";
            break;
         case 5:
            var3 = 1;
            var2 = "info";
            break;
         case 6:
            var3 = 1;
            var2 = "warn";
            break;
         case 7:
            var3 = 1;
            var2 = "error";
            break;
         case 8:
            var3 = 2;
            var2 = "assert";
            break;
         case 9:
            var3 = 1;
            var2 = "count";
            break;
         case 10:
            var3 = 1;
            var2 = "countReset";
            break;
         case 11:
            var3 = 1;
            var2 = "time";
            break;
         case 12:
            var3 = 1;
            var2 = "timeEnd";
            break;
         case 13:
            var3 = 2;
            var2 = "timeLog";
            break;
         default:
            throw new IllegalStateException(String.valueOf(var1));
      }

      this.initPrototypeMethod(CONSOLE_TAG, var1, var2, var3);
   }

   @Override
   public Object execIdCall(IdFunctionObject var1, Context var2, Scriptable var3, Scriptable var4, Object[] var5) {
      if (!var1.hasTag(CONSOLE_TAG)) {
         return super.execIdCall(var1, var2, var3, var4, var5);
      }

      int var6 = var1.methodId();
      switch (var6) {
         case 1:
            return "Console";
         case 2:
            ScriptStackElement[] var7 = new EvaluatorException("[object Object]").getScriptStack();
            this.printer.print(var2, var3, NativeConsole.Level.TRACE, var5, var7);
            break;
         case 3:
            this.printer.print(var2, var3, NativeConsole.Level.DEBUG, var5, null);
            break;
         case 4:
         case 5:
            this.printer.print(var2, var3, NativeConsole.Level.INFO, var5, null);
            break;
         case 6:
            this.printer.print(var2, var3, NativeConsole.Level.WARN, var5, null);
            break;
         case 7:
            this.printer.print(var2, var3, NativeConsole.Level.ERROR, var5, null);
            break;
         case 8:
            this.jsAssert(var2, var3, var5);
            break;
         case 9:
            this.count(var2, var3, var5);
            break;
         case 10:
            this.countReset(var2, var3, var5);
            break;
         case 11:
            this.time(var2, var3, var5);
            break;
         case 12:
            this.timeEnd(var2, var3, var5);
            break;
         case 13:
            this.timeLog(var2, var3, var5);
            break;
         default:
            throw new IllegalStateException(String.valueOf(var6));
      }

      return Undefined.instance;
   }

   private void print(Context var1, Scriptable var2, NativeConsole.Level var3, String var4) {
      this.printer.print(var1, var2, var3, new String[]{var4}, null);
   }

   public static String format(Context var0, Scriptable var1, Object[] var2) {
      if (var2 != null && var2.length != 0) {
         StringBuffer var3 = new StringBuffer();
         int var4 = 0;
         Object var5 = var2[0];
         if (var5 instanceof String || var5 instanceof ConsString) {
            String var6 = var5.toString();
            Matcher var7 = FMT_REG.matcher(var6);
            var4 = 1;

            while (var7.find()) {
               String var8 = var7.group();
               String var9;
               if (var8.equals("%%")) {
                  var9 = "%";
               } else if (var4 >= var2.length) {
                  var9 = var8;
                  var4++;
               } else {
                  Object var10 = var2[var4];
                  switch (var8) {
                     case "%s":
                        var9 = formatString(var10);
                        break;
                     case "%d":
                     case "%i":
                        var9 = formatInt(var10);
                        break;
                     case "%f":
                        var9 = formatFloat(var10);
                        break;
                     case "%o":
                     case "%O":
                        var9 = formatObj(var0, var1, var10);
                        break;
                     default:
                        var9 = "";
                  }

                  var4++;
               }

               var7.appendReplacement(var3, Matcher.quoteReplacement(var9));
            }

            var7.appendTail(var3);
         }

         for (int var13 = var4; var13 < var2.length; var13++) {
            if (var3.length() > 0) {
               var3.append(' ');
            }

            Object var14 = var2[var13];
            if (var14 instanceof String) {
               var3.append(formatString(var14));
            } else {
               var3.append(formatObj(var0, var1, var14));
            }
         }

         return var3.toString();
      } else {
         return "";
      }
   }

   private static String formatString(Object var0) {
      if (var0 instanceof BigInteger) {
         return ScriptRuntime.toString(var0) + "n";
      } else {
         return ScriptRuntime.isSymbol(var0) ? var0.toString() : ScriptRuntime.toString(var0);
      }
   }

   private static String formatInt(Object var0) {
      if (var0 instanceof BigInteger) {
         return ScriptRuntime.bigIntToString((BigInteger)var0, 10) + "n";
      }

      if (ScriptRuntime.isSymbol(var0)) {
         return ScriptRuntime.NaNobj.toString();
      }

      double var1 = ScriptRuntime.toNumber(var0);
      return !Double.isInfinite(var1) && !Double.isNaN(var1) ? String.valueOf((long)var1) : ScriptRuntime.toString(var1);
   }

   private static String formatFloat(Object var0) {
      return !(var0 instanceof BigInteger) && !ScriptRuntime.isSymbol(var0)
         ? ScriptRuntime.numberToString(ScriptRuntime.toNumber(var0), 10)
         : ScriptRuntime.NaNobj.toString();
   }

   private static String formatObj(Context var0, Scriptable var1, final Object var2) {
      if (var2 == null) {
         return "null";
      }

      if (Undefined.isUndefined(var2)) {
         return Undefined.SCRIPTABLE_UNDEFINED.toString();
      }

      if (var2 instanceof NativeError) {
         NativeError var6 = (NativeError)var2;
         String var7 = var6.toString();
         var7 = var7 + "\n";
         return var7 + var6.get("stack");
      }

      try {
         Callable var3 = new Callable() {
            @Override
            public Object call(Context var1, Scriptable var2x, Scriptable var3x, Object[] var4) {
               Object var5 = var4[1];

               while (var5 instanceof Delegator) {
                  var5 = ((Delegator)var5).getDelegee();
               }

               if (var5 instanceof BaseFunction) {
                  StringBuilder var6 = new StringBuilder();
                  var6.append("function ").append(((BaseFunction)var5).getFunctionName()).append("() {...}");
                  return var6.toString();
               } else if (var5 instanceof Callable) {
                  return ScriptRuntime.toString(var5);
               } else {
                  return var2 instanceof NativeError ? ((NativeError)var2).toString() : var5;
               }
            }
         };
         Object var4 = NativeJSON.stringify(var0, var1, var2, var3, null);
         return ScriptRuntime.toString(var4);
      } catch (EcmaError var5) {
         if ("TypeError".equals(var5.getName())) {
            return ScriptRuntime.toString(var2);
         } else {
            throw var5;
         }
      }
   }

   private void jsAssert(Context var1, Scriptable var2, Object[] var3) {
      if (var3 == null || var3.length <= 0 || !ScriptRuntime.toBoolean(var3[0])) {
         if (var3 != null && var3.length >= 2) {
            Object var4 = var3[1];
            if (var4 instanceof String) {
               var3[1] = "Assertion failed: " + var4;
               Object[] var5 = new Object[var3.length - 1];
               System.arraycopy(var3, 1, var5, 0, var5.length);
               var3 = var5;
            } else {
               var3[0] = "Assertion failed:";
            }

            this.printer.print(var1, var2, NativeConsole.Level.ERROR, var3, null);
         } else {
            this.printer.print(var1, var2, NativeConsole.Level.ERROR, new String[]{"Assertion failed: console.assert"}, null);
         }
      }
   }

   private void count(Context var1, Scriptable var2, Object[] var3) {
      String var4 = var3.length > 0 ? ScriptRuntime.toString(var3[0]) : "default";
      int var5 = this.counters.computeIfAbsent(var4, var0 -> new AtomicInteger(0)).incrementAndGet();
      this.print(var1, var2, NativeConsole.Level.INFO, var4 + ": " + var5);
   }

   private void countReset(Context var1, Scriptable var2, Object[] var3) {
      String var4 = var3.length > 0 ? ScriptRuntime.toString(var3[0]) : "default";
      AtomicInteger var5 = this.counters.remove(var4);
      if (var5 == null) {
         this.print(var1, var2, NativeConsole.Level.WARN, "Count for '" + var4 + "' does not exist.");
      }
   }

   private void time(Context var1, Scriptable var2, Object[] var3) {
      String var4 = var3.length > 0 ? ScriptRuntime.toString(var3[0]) : "default";
      Long var5 = this.timers.get(var4);
      if (var5 != null) {
         this.print(var1, var2, NativeConsole.Level.WARN, "Timer '" + var4 + "' already exists.");
      } else {
         this.timers.put(var4, System.nanoTime());
      }
   }

   private void timeEnd(Context var1, Scriptable var2, Object[] var3) {
      String var4 = var3.length > 0 ? ScriptRuntime.toString(var3[0]) : "default";
      Long var5 = this.timers.remove(var4);
      if (var5 == null) {
         this.print(var1, var2, NativeConsole.Level.WARN, "Timer '" + var4 + "' does not exist.");
      } else {
         this.print(var1, var2, NativeConsole.Level.INFO, var4 + ": " + this.nano2Milli(System.nanoTime() - var5) + "ms");
      }
   }

   private void timeLog(Context var1, Scriptable var2, Object[] var3) {
      String var4 = var3.length > 0 ? ScriptRuntime.toString(var3[0]) : "default";
      Long var5 = this.timers.get(var4);
      if (var5 == null) {
         this.print(var1, var2, NativeConsole.Level.WARN, "Timer '" + var4 + "' does not exist.");
      } else {
         StringBuilder var6 = new StringBuilder(var4 + ": " + this.nano2Milli(System.nanoTime() - var5) + "ms");
         if (var3.length > 1) {
            for (int var7 = 1; var7 < var3.length; var7++) {
               var6.append(" ").append(ScriptRuntime.toString(var3[var7]));
            }
         }

         this.print(var1, var2, NativeConsole.Level.INFO, var6.toString());
      }
   }

   private double nano2Milli(Long var1) {
      return var1.longValue() / 1000000.0;
   }

   @Override
   protected int findPrototypeId(String var1) {
      byte var2;
      switch (var1) {
         case "log":
            var2 = 4;
            break;
         case "info":
            var2 = 5;
            break;
         case "time":
            var2 = 11;
            break;
         case "warn":
            var2 = 6;
            break;
         case "count":
            var2 = 9;
            break;
         case "debug":
            var2 = 3;
            break;
         case "error":
            var2 = 7;
            break;
         case "trace":
            var2 = 2;
            break;
         case "assert":
            var2 = 8;
            break;
         case "timeEnd":
            var2 = 12;
            break;
         case "timeLog":
            var2 = 13;
            break;
         case "toSource":
            var2 = 1;
            break;
         case "countReset":
            var2 = 10;
            break;
         default:
            var2 = 0;
      }

      return var2;
   }

   public interface ConsolePrinter extends Serializable {
      void print(Context var1, Scriptable var2, NativeConsole.Level var3, Object[] var4, ScriptStackElement[] var5);
   }

   public enum Level {
      TRACE,
      DEBUG,
      INFO,
      WARN,
      ERROR;
   }
}
