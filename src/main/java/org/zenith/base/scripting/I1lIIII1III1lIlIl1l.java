package org.zenith.base.scripting;

import java.lang.management.ManagementFactory;
import java.lang.management.MemoryPoolMXBean;
import java.lang.management.MemoryType;
import java.lang.management.MemoryUsage;
import java.lang.management.ThreadMXBean;
import java.util.Locale;
import org.mozilla.javascript.Callable;
import org.mozilla.javascript.ClassShutter;
import org.mozilla.javascript.Context;
import org.mozilla.javascript.ContextFactory;
import org.mozilla.javascript.Script;
import org.mozilla.javascript.Scriptable;
import org.mozilla.javascript.ScriptableObject;
import org.mozilla.javascript.WrapFactory;

public final class I1lIIII1III1lIlIl1l extends ContextFactory {
   public static final I1lIIII1III1lIlIl1l II1I111I1 = new I1lIIII1III1lIlIl1l();
   public static final long IIIlllIIIlIlIl = 250L;
   public static final long IlllI1llI = 3000L;
   public static final int ll1Ill1lll1lllIIlIlII1II1 = 1000;
   private static final ClassShutter lI1l1l1l1l1lllI1lI1 = var0 -> false;
   private static final WrapFactory l11lI111lIlIlllllI1111lIlIl1I = new WrapFactory() {
      private static final int __avt = 23070;

      @Override
      public Scriptable wrapAsJavaObject(Context var1, Scriptable var2, Object var3, Class<?> var4) {
         if (__avt == 23070) {
            throw Context.reportRuntimeError("доступ к Java закрыт");
         } else {
            throw new IllegalStateException();
         }
      }

      @Override
      public Scriptable wrapJavaClass(Context var1, Scriptable var2, Class<?> var3) {
         if (__avt == 23070) {
            throw Context.reportRuntimeError("доступ к Java закрыт");
         } else {
            throw new IllegalStateException();
         }
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }
   };
   private static final String[] IllIIll1lI1 = new String[]{
      "Packages",
      "java",
      "javax",
      "org",
      "com",
      "edu",
      "net",
      "getClass",
      "JavaAdapter",
      "JavaImporter",
      "importClass",
      "importPackage",
      "Continuation",
      "XML",
      "XMLList",
      "Namespace",
      "QName",
      "JavaException",
      "With",
      "Call",
      "load",
      "loadClass",
      "defineClass",
      "readFile",
      "readUrl",
      "runCommand",
      "spawn",
      "sync",
      "serialize",
      "deserialize",
      "ArrayBuffer",
      "SharedArrayBuffer",
      "DataView",
      "Int8Array",
      "Uint8Array",
      "Uint8ClampedArray",
      "Int16Array",
      "Uint16Array",
      "Int32Array",
      "Uint32Array",
      "Float32Array",
      "Float64Array",
      "BigInt64Array",
      "BigUint64Array"
   };
   private static final ThreadMXBean II1111lIlllII1I111I = ManagementFactory.getThreadMXBean();
   private static final boolean I1Il1I1II1I11111l = II1111lIlllII1I111I.isCurrentThreadCpuTimeSupported() && l111l1IlI11llll11II();
   private static final MemoryPoolMXBean I11l1I1II1I11lIl1IllII1IIll = IIl1llI1Il111I11I111II();
   private static final String I1IllII11IlIlIlI = "(function () {\n  var LIMIT = 1000000;\n  function guard(owner, name, check) {\n    var original = owner[name];\n    if (typeof original !== 'function') return;\n    Object.defineProperty(owner, name, {\n      value: function () { check.apply(this, arguments); return original.apply(this, arguments); },\n      writable: false, configurable: false, enumerable: false\n    });\n  }\n  function big(n) { return typeof n === 'number' && n > LIMIT; }\n  guard(String.prototype, 'repeat', function (n) {\n    if (String(this).length * (+n || 0) > LIMIT) throw new RangeError('строка больше миллиона символов');\n  });\n  guard(String.prototype, 'padStart', function (n) { if (big(+n)) throw new RangeError('строка больше миллиона символов'); });\n  guard(String.prototype, 'padEnd', function (n) { if (big(+n)) throw new RangeError('строка больше миллиона символов'); });\n  guard(Array.prototype, 'fill', function () { if (big(this.length)) throw new RangeError('массив больше миллиона элементов'); });\n  guard(Array.prototype, 'join', function () { if (big(this.length)) throw new RangeError('массив больше миллиона элементов'); });\n  guard(Array, 'from', function (src) { if (src != null && big(src.length)) throw new RangeError('массив больше миллиона элементов'); });\n  ['map', 'forEach', 'filter', 'reduce', 'reduceRight', 'some', 'every', 'indexOf', 'lastIndexOf', 'includes',\n   'find', 'findIndex', 'sort', 'reverse', 'splice', 'slice', 'concat', 'copyWithin', 'entries', 'keys', 'values',\n   'toString', 'toLocaleString', 'flat', 'flatMap'].forEach(function (name) {\n    guard(Array.prototype, name, function () { if (big(this.length)) throw new RangeError('массив больше миллиона элементов'); });\n  });\n  guard(String.prototype, 'split', function () { if (String(this).length > LIMIT) throw new RangeError('строка больше миллиона символов'); });\n})();\n";
   private static final Script llI11lIII11Ill1I1lI11 = IllllIll11lIlI1Il11lllII1IlI1();
   private static int lIlIl11lI1l1IIl1l1l1;
   private static final int __avt = __aetherealVaultGate();

   public static void lIllI1lI1Ill1I() {
      if ((++lIlIl11lI1l1IIl1l1l1 & 4095) == 0) {
         Context var0 = Context.getCurrentContext();
         if (var0 != null && var0.getFactory() == II1I111I1) {
            if (var0.getThreadLocal(I1lIIII1III1lIlIl1l.l1I1IlllIlI.class) instanceof I1lIIII1III1lIlIl1l.l1I1IlllIlI var2
               && var2.lI11Il111III != 0L
               && (I1l111ll1I() > var2.lI11Il111III || System.currentTimeMillis() > var2.lllllll1ll11I)) {
               throw new I1lIIII1III1lIlIl1l.II1Il11l111II11IIl("регулярное выражение работает слишком долго");
            }
         }
      }
   }

   private I1lIIII1III1lIlIl1l() {
   }

   private static long I1l111ll1I() {
      return I1Il1I1II1I11111l ? II1111lIlllII1I111I.getCurrentThreadCpuTime() / 1000000L : System.currentTimeMillis();
   }

   private static Script IllllIll11lIlI1Il11lllII1IlI1() {
      Context var0 = II1I111I1.enterContext();

      try {
         return var0.compileString(
            "(function () {\n  var LIMIT = 1000000;\n  function guard(owner, name, check) {\n    var original = owner[name];\n    if (typeof original !== 'function') return;\n    Object.defineProperty(owner, name, {\n      value: function () { check.apply(this, arguments); return original.apply(this, arguments); },\n      writable: false, configurable: false, enumerable: false\n    });\n  }\n  function big(n) { return typeof n === 'number' && n > LIMIT; }\n  guard(String.prototype, 'repeat', function (n) {\n    if (String(this).length * (+n || 0) > LIMIT) throw new RangeError('строка больше миллиона символов');\n  });\n  guard(String.prototype, 'padStart', function (n) { if (big(+n)) throw new RangeError('строка больше миллиона символов'); });\n  guard(String.prototype, 'padEnd', function (n) { if (big(+n)) throw new RangeError('строка больше миллиона символов'); });\n  guard(Array.prototype, 'fill', function () { if (big(this.length)) throw new RangeError('массив больше миллиона элементов'); });\n  guard(Array.prototype, 'join', function () { if (big(this.length)) throw new RangeError('массив больше миллиона элементов'); });\n  guard(Array, 'from', function (src) { if (src != null && big(src.length)) throw new RangeError('массив больше миллиона элементов'); });\n  ['map', 'forEach', 'filter', 'reduce', 'reduceRight', 'some', 'every', 'indexOf', 'lastIndexOf', 'includes',\n   'find', 'findIndex', 'sort', 'reverse', 'splice', 'slice', 'concat', 'copyWithin', 'entries', 'keys', 'values',\n   'toString', 'toLocaleString', 'flat', 'flatMap'].forEach(function (name) {\n    guard(Array.prototype, name, function () { if (big(this.length)) throw new RangeError('массив больше миллиона элементов'); });\n  });\n  guard(String.prototype, 'split', function () { if (String(this).length > LIMIT) throw new RangeError('строка больше миллиона символов'); });\n})();\n",
            "guards",
            1,
            null
         );
      } finally {
         Context.exit();
      }
   }

   private static boolean II1Il11l111II11IIl() {
      return false;
   }

   private static MemoryPoolMXBean IIl1llI1Il111I11I111II() {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      for (MemoryPoolMXBean var1 : ManagementFactory.getMemoryPoolMXBeans()) {
         if (var1.getType() == MemoryType.HEAP && var1.isCollectionUsageThresholdSupported()) {
            String var2 = var1.getName().toLowerCase(Locale.ROOT);
            if (var2.contains("old") || var2.contains("tenured")) {
               return var1;
            }
         }
      }

      return null;
   }

   static boolean IlIIl1llI1lI1() {
      if (I11l1I1II1I11lIl1IllII1IIll != null) {
         MemoryUsage var0 = I11l1I1II1I11lIl1IllII1IIll.getCollectionUsage();
         long var1 = I11l1I1II1I11lIl1IllII1IIll.getUsage().getMax();
         if (var0 != null && var1 > 0L && var0.getUsed() > var1 * 0.94) {
            return true;
         }
      }

      Runtime var3 = Runtime.getRuntime();
      return var3.maxMemory() - (var3.totalMemory() - var3.freeMemory()) < 50331648L;
   }

   public static Context IlI1Il111lIlIl11I() {
      return II1I111I1.enterContext();
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   @Override
   protected void observeInstructionCount(Context var1, int var2) {
      if (var1.getThreadLocal(I1lIIII1III1lIlIl1l.l1I1IlllIlI.class) instanceof I1lIIII1III1lIlIl1l.l1I1IlllIlI var4 && var4.lI11Il111III != 0L) {
         long var5 = System.currentTimeMillis();
         if (I1l111ll1I() <= var4.lI11Il111III && var5 <= var4.lllllll1ll11I) {
            if (var5 - var4.III11lIlI > 20L) {
               var4.III11lIlI = var5;
               if (IlIIl1llI1lI1()) {
                  throw new I1lIIII1III1lIlIl1l.II1Il11l111II11IIl("скрипт исчерпал память");
               }
            }
         } else {
            throw new I1lIIII1III1lIlIl1l.II1Il11l111II11IIl("скрипт превысил лимит времени (вечный цикл?)");
         }
      }
   }

   public static ScriptableObject II1Il11l111II11IIl(Context var0) {
      ScriptableObject var1 = var0.initSafeStandardObjects(null, false);

      for (String var5 : IllIIll1lI1) {
         var1.delete(var5);
      }

      llI11lIII11Ill1I1lI11.exec(var0, var1);
      return var1;
   }

   @Override
   protected Context makeContext() {
      Context var1 = super.makeContext();
      var1.setLanguageVersion(200);
      var1.setOptimizationLevel(-1);
      var1.setMaximumInterpreterStackDepth(1000);
      var1.setInstructionObserverThreshold(5000);
      var1.setClassShutter(lI1l1l1l1l1lllI1lI1);
      var1.setWrapFactory(l11lI111lIlIlllllI1111lIlIl1I);
      var1.setGeneratingDebug(true);
      return var1;
   }

   private static boolean l111l1IlI11llll11II() {
      if (__avt == 23070) {
         try {
            if (!II1111lIlllII1I111I.isThreadCpuTimeEnabled()) {
               II1111lIlllII1I111I.setThreadCpuTimeEnabled(true);
            }

            return II1111lIlllII1I111I.isThreadCpuTimeEnabled();
         } catch (RuntimeException var1) {
            return false;
         }
      } else {
         throw new IllegalStateException();
      }
   }

   public static Object II1Il11l111II11IIl(long var0, Callable var2, Scriptable var3, Object[] var4) {
      Context var5 = II1I111I1.enterContext();
      I1lIIII1III1lIlIl1l.l1I1IlllIlI var6 = var5.getThreadLocal(I1lIIII1III1lIlIl1l.l1I1IlllIlI.class) instanceof I1lIIII1III1lIlIl1l.l1I1IlllIlI var7
         ? var7
         : new I1lIIII1III1lIlIl1l.l1I1IlllIlI();
      long var14 = var6.lI11Il111III;
      boolean var9 = var14 == 0L;

      try {
         if (var9) {
            var6.lI11Il111III = I1l111ll1I() + var0;
            var6.lllllll1ll11I = System.currentTimeMillis() + var0 * 6L + 500L;
            var6.III11lIlI = 0L;
            var5.putThreadLocal(I1lIIII1III1lIlIl1l.l1I1IlllIlI.class, var6);
         }

         return var2.call(var5, var3, var3, var4);
      } finally {
         if (var9) {
            var6.lI11Il111III = 0L;
         }

         Context.exit();
      }
   }

   @Override
   protected boolean hasFeature(Context var1, int var2) {
      return switch (var2) {
         case 6, 13, 20, 21 -> false;
         default -> super.hasFeature(var1, var2);
         case 10, 14 -> true;
      };
   }

   public static final class II1Il11l111II11IIl extends Error {
      private static final int __avt = 0;

      private static int __aetherealVaultGate() {
         return 0;
      }

      public II1Il11l111II11IIl(String var1) {
         super(var1, null, false, false);
      }
   }

   public static final class l1I1IlllIlI {
      long lI11Il111III;
      long lllllll1ll11I;
      long III11lIlI;
      private static final int __avt = 0;

      private static int __aetherealVaultGate() {
         return 0;
      }
   }
}
