package org.zenith.base.scripting;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import java.util.ArrayList;
import java.util.List;
import java.util.Map.Entry;
import java.util.function.Supplier;
import org.mozilla.javascript.BaseFunction;
import org.mozilla.javascript.Callable;
import org.mozilla.javascript.ConsString;
import org.mozilla.javascript.Context;
import org.mozilla.javascript.Function;
import org.mozilla.javascript.LambdaFunction;
import org.mozilla.javascript.NativeArray;
import org.mozilla.javascript.NativeObject;
import org.mozilla.javascript.RhinoException;
import org.mozilla.javascript.ScriptRuntime;
import org.mozilla.javascript.Scriptable;
import org.mozilla.javascript.ScriptableObject;
import org.mozilla.javascript.TopLevel;
import org.mozilla.javascript.Undefined;

public final class l1I1IlllIlI {
   public static final int ll1ll1l1llIll = 32768;
   public static final int ll1Il1l11Il1IIllll1l11IIlII = 32;
   public static final int ll1I1I1lll111llI1lIl1l1l = 500000;
   private static final int __avt = 23070;

   public static boolean II1Il11l111II11IIl(Object[] var0, int var1) {
      return var1 < var0.length && !MojangApi(var0[var1]);
   }

   public static JsonElement II1Il11l111II11IIl(Object var0, int var1) {
      return II1Il11l111II11IIl(var0, var1, new int[1]);
   }

   public static boolean II1Il11l111II11IIl(Scriptable var0, String var1, boolean var2) {
      Object var3 = II1Il11l111II11IIl(var0, var1);
      return MojangApi(var3) ? var2 : Context.toBoolean(var3);
   }

   public static boolean MojangApi(Object var0) {
      return var0 == null || var0 == Undefined.instance;
   }

   public static double II1Il11l111II11IIl(Object[] var0, int var1, double var2) {
      Object var4 = arg(var0, var1);
      if (MojangApi(var4)) {
         return var2;
      }

      double var5 = Context.toNumber(var4);
      return Double.isNaN(var5) ? var2 : var5;
   }

   public static Scriptable II1Il11l111II11IIl(Scriptable var0, double var1, double var3, double var5) {
      return II1Il11l111II11IIl(var0).l1I1IlllIlI("x", var1).l1I1IlllIlI("y", var3).l1I1IlllIlI("z", var5).ll11Il1II1III1lIll11ll11lIIl();
   }

   public static Scriptable II1Il11l111II11IIl(Scriptable var0, List<?> var1) {
      NativeArray var2 = new NativeArray(var1.toArray());
      ScriptRuntime.setBuiltinProtoAndParent(var2, var0, TopLevel.Builtins.Array);
      return var2;
   }

   public static Scriptable l1lll11l1l(Object[] var0, int var1) {
      Object var2 = arg(var0, var1);
      return var2 instanceof Scriptable var3 && !(var2 instanceof Function) ? var3 : null;
   }

   public static l1I1IlllIlI.l1I1IlllIlI_1 II1Il11l111II11IIl(Scriptable var0) {
      if (__avt == 23070) {
         NativeObject var1 = new NativeObject();
         ScriptRuntime.setBuiltinProtoAndParent(var1, var0, TopLevel.Builtins.Object);
         return new l1I1IlllIlI.l1I1IlllIlI_1(var0, var1);
      } else {
         throw new IllegalStateException();
      }
   }

   public static int l1I1IlllIlI(Object[] var0, int var1, int var2) {
      Object var3 = arg(var0, var1);
      return MojangApi(var3) ? var2 : (int)((long)Context.toNumber(var3));
   }

   public static String II1Il11l111II11IIl(Scriptable var0, String var1, String var2) {
      Object var3 = II1Il11l111II11IIl(var0, var1);
      return MojangApi(var3) ? var2 : Animation(var3);
   }

   public static List<Object> Ill111IlI11l(Object var0) {
      ArrayList var1 = new ArrayList();
      if (var0 instanceof NativeArray var2) {
         long var3 = var2.getLength();
         if (var3 > 10000L) {
            throw lllI1l1lI("массив длиннее 10000 элементов");
         }

         for (int var5 = 0; var5 < var3; var5++) {
            Object var6 = var2.get(var5, var2);
            var1.add(var6 == Scriptable.NOT_FOUND ? Undefined.instance : var6);
         }
      }

      return var1;
   }

   public static String II1Il11l111II11IIl(Object[] var0, int var1, String var2) {
      Object var3 = arg(var0, var1);
      return MojangApi(var3) ? var2 : Animation(var3);
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private static String II1Il11l111II11IIl(RuntimeException var0) {
      String var1 = var0.getMessage();
      if (var1 != null && !var1.isBlank()) {
         return var1.length() > 200 ? var1.substring(0, 200) : var1;
      } else {
         return "внутренняя ошибка";
      }
   }

   public static Function l1I1IlllIlI(Object[] var0, int var1) {
      if (arg(var0, var1) instanceof Function var3) {
         return var3;
      } else {
         throw lllI1l1lI("ожидалась функция в аргументе " + (var1 + 1));
      }
   }

   public static Object arg(Object[] var0, int var1) {
      return var1 < var0.length ? var0[var1] : Undefined.instance;
   }

   public static Object II1Il11l111II11IIl(Scriptable var0, JsonElement var1) {
      if (var1 == null || var1.isJsonNull()) {
         return null;
      }

      if (var1.isJsonPrimitive()) {
         JsonPrimitive var6 = var1.getAsJsonPrimitive();
         if (var6.isBoolean()) {
            return var6.getAsBoolean();
         } else {
            return var6.isNumber() ? var6.getAsDouble() : var6.getAsString();
         }
      } else if (var1.isJsonArray()) {
         ArrayList var5 = new ArrayList();

         for (JsonElement var8 : var1.getAsJsonArray()) {
            var5.add(II1Il11l111II11IIl(var0, var8));
         }

         return II1Il11l111II11IIl(var0, var5);
      } else {
         l1I1IlllIlI.l1I1IlllIlI_1 var2 = II1Il11l111II11IIl(var0);

         for (Entry var4 : var1.getAsJsonObject().entrySet()) {
            var2.l1I1IlllIlI((String)var4.getKey(), II1Il11l111II11IIl(var0, (JsonElement)var4.getValue()));
         }

         return var2.ll11Il1II1III1lIll11ll11lIIl();
      }
   }

   public static BaseFunction II1Il11l111II11IIl(Scriptable var0, String var1, l1I1IlllIlI.II1Il11l111II11IIl var2) {
      Callable var3 = (var2x, var3x, var4, var5) -> {
         try {
            Object var6 = var2.call(var5);
            return var6 == null ? Undefined.instance : var6;
         } catch (I1lIIII1III1lIlIl1l.II1Il11l111II11IIl | RhinoException var7) {
            throw var7;
         } catch (l1I1IlllIlI.IllI1l1l1 var8) {
            throw ScriptRuntime.constructError("Error", var8.getMessage());
         } catch (RuntimeException var9) {
            throw ScriptRuntime.constructError("Error", var1 + ": " + II1Il11l111II11IIl(var9));
         }
      };
      return new LambdaFunction(var0, var1, 0, var3);
   }

   public static double II1Il11l111II11IIl(Scriptable var0, String var1, double var2) {
      Object var4 = II1Il11l111II11IIl(var0, var1);
      if (MojangApi(var4)) {
         return var2;
      }

      double var5 = Context.toNumber(var4);
      return Double.isNaN(var5) ? var2 : var5;
   }

   public static int II1Il11l111II11IIl(Object[] var0, int var1, int var2) {
      double var3 = II1Il11l111II11IIl(var0, var1, (double)var2);
      if (var3 > 2.147483647E9) {
         return Integer.MAX_VALUE;
      } else {
         return var3 < -2.1474836E9F ? Integer.MIN_VALUE : (int)var3;
      }
   }

   public static boolean II1Il11l111II11IIl(Object[] var0, int var1, boolean var2) {
      Object var3 = arg(var0, var1);
      return MojangApi(var3) ? var2 : Context.toBoolean(var3);
   }

   public static Scriptable II1Il11l111II11IIl(Scriptable var0, Object[] var1) {
      NativeArray var2 = new NativeArray(var1);
      ScriptRuntime.setBuiltinProtoAndParent(var2, var0, TopLevel.Builtins.Array);
      return var2;
   }

   public static l1I1IlllIlI.IllI1l1l1 lllI1l1lI(String var0) {
      return new l1I1IlllIlI.IllI1l1l1(var0);
   }

   public static l1I1IlllIlI.l1I1IlllIlI_1 II1Il11l111II11IIl(Scriptable var0, ScriptableObject var1) {
      if (__avt == 23070) {
         return new l1I1IlllIlI.l1I1IlllIlI_1(var0, var1);
      } else {
         throw new IllegalStateException();
      }
   }

   public static Function IllI1l1l1(Object[] var0, int var1) {
      return arg(var0, var1) instanceof Function var3 ? var3 : null;
   }

   public static Object IllI1l1l1(Scriptable var0, String var1) {
      return null;
   }

   public static l1I1IlllIlI.l1I1IlllIlI_1 l1I1IlllIlI(Scriptable var0) {
      return II1Il11l111II11IIl(var0);
   }

   public static String Animation(Object var0) {
      if (MojangApi(var0)) {
         return "";
      }

      if (var0 instanceof CharSequence var6) {
         if (var6.length() > 32768) {
            throw lllI1l1lI("строка длиннее 32768 символов");
         } else {
            return var6.toString();
         }
      } else if (!(var0 instanceof Number var1)) {
         if (var0 instanceof Boolean var5) {
            return var5.toString();
         } else {
            String var4 = Context.toString(var0);
            if (var4.length() > 32768) {
               throw lllI1l1lI("строка длиннее 32768 символов");
            } else {
               return var4;
            }
         }
      } else {
         double var2 = var1.doubleValue();
         return var2 == Math.rint(var2) && !Double.isInfinite(var2) && Math.abs(var2) < 1.0E15 ? Long.toString((long)var2) : Double.toString(var2);
      }
   }

   public static Object II1Il11l111II11IIl(Scriptable var0, String var1) {
      if (var0 == null) {
         return Undefined.instance;
      }

      Object var2 = ScriptableObject.getProperty(var0, var1);
      return var2 == Scriptable.NOT_FOUND ? Undefined.instance : var2;
   }

   private static JsonElement II1Il11l111II11IIl(Object var0, int var1, int[] var2) {
      if (var1 > 32) {
         throw lllI1l1lI("слишком глубокая вложенность");
      } else if (++var2[0] > 500000) {
         throw lllI1l1lI("слишком большой объект (больше 500000 значений)");
      } else if (MojangApi(var0)) {
         return JsonNull.INSTANCE;
      } else if (var0 instanceof Boolean var15) {
         return new JsonPrimitive(var15);
      } else if (var0 instanceof Number var14) {
         return new JsonPrimitive(var14.doubleValue());
      } else {
         if (var0 instanceof CharSequence || var0 instanceof ConsString) {
            return new JsonPrimitive(Animation(var0));
         }

         if (var0 instanceof NativeArray var13) {
            JsonArray var16 = new JsonArray();

            for (Object var18 : Ill111IlI11l(var13)) {
               var16.add(II1Il11l111II11IIl(var18, var1 + 1, var2));
            }

            return var16;
         } else {
            if (var0 instanceof Function) {
               return JsonNull.INSTANCE;
            }

            if (var0 instanceof Scriptable var3) {
               JsonObject var4 = new JsonObject();
               Object[] var5 = var3.getIds();
               if (var5.length > 10000) {
                  throw lllI1l1lI("объект больше 10000 ключей");
               }

               for (Object var9 : var5) {
                  String var10 = Animation(var9);
                  Object var11 = var9 instanceof Number var12 ? var3.get(var12.intValue(), var3) : var3.get(var10, var3);
                  if (!(var11 instanceof Function)) {
                     var4.add(var10, II1Il11l111II11IIl(var11, var1 + 1, var2));
                  }
               }

               return var4;
            } else {
               return new JsonPrimitive(Animation(var0));
            }
         }
      }
   }

   private l1I1IlllIlI() {
   }

   @FunctionalInterface
   public interface II1Il11l111II11IIl {
      Object call(Object[] var1);
   }

   public static final class IllI1l1l1 extends RuntimeException {
      private static final int __avt = 0;

      private static int __aetherealVaultGate() {
         return 0;
      }

      public void llcItt(String var1) {
      }

      public IllI1l1l1(String var1) {
         super(var1, null, false, false);
      }
   }

   public static final class l1I1IlllIlI_1 {
      private final Scriptable lIlll1111lIIlllllllII1l1;
      private final ScriptableObject lIlll1IIl1l1llI1ll11I1I1lIIl;
      private static final int __avt = 23070;

      public l1I1IlllIlI.l1I1IlllIlI_1 II1Il11l111II11IIl(String var1, l1I1IlllIlI.II1Il11l111II11IIl var2) {
         if (__avt == 23070) {
            this.lIlll1IIl1l1llI1ll11I1I1lIIl.defineProperty(var1, l1I1IlllIlI.II1Il11l111II11IIl(this.lIlll1111lIIlllllllII1l1, var1, var2), 3);
            return this;
         } else {
            throw new IllegalStateException();
         }
      }

      public l1I1IlllIlI.l1I1IlllIlI_1 II1Il11l111II11IIl(String var1, Supplier<Object> var2) {
         this.lIlll1IIl1l1llI1ll11I1I1lIIl.defineProperty(var1, l1I1IlllIlI.II1Il11l111II11IIl(this.lIlll1111lIIlllllllII1l1, var1, var1x -> var2.get()), 3);
         return this;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public l1I1IlllIlI.l1I1IlllIlI_1 II1Il11l111II11IIl(String var1, Object var2) {
         if (__avt == 23070) {
            this.lIlll1IIl1l1llI1ll11I1I1lIIl.defineProperty(var1, var2, 1);
            return this;
         } else {
            throw new IllegalStateException();
         }
      }

      private l1I1IlllIlI_1(Scriptable var1, ScriptableObject var2) {
         this.lIlll1111lIIlllllllII1l1 = var1;
         this.lIlll1IIl1l1llI1ll11I1I1lIIl = var2;
      }

      public ScriptableObject ll11Il1II1III1lIll11ll11lIIl() {
         return this.lIlll1IIl1l1llI1ll11I1I1lIIl;
      }

      public l1I1IlllIlI.l1I1IlllIlI_1 l1I1IlllIlI(String var1, Object var2) {
         this.lIlll1IIl1l1llI1ll11I1I1lIIl.put(var1, this.lIlll1IIl1l1llI1ll11I1I1lIIl, var2);
         return this;
      }
   }
}
