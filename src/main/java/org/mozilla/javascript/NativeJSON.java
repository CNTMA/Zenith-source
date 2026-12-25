package org.mozilla.javascript;

import java.lang.reflect.Array;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.Map;
import java.util.Stack;
import java.util.Map.Entry;
import org.mozilla.javascript.json.JsonParser;
import org.mozilla.javascript.xml.XMLObject;

public final class NativeJSON extends ScriptableObject {
   private static final long serialVersionUID = -4567599697595654984L;
   private static final String JSON_TAG = "JSON";
   private static final int MAX_STRINGIFY_GAP_LENGTH = 10;

   static void init(Scriptable var0, boolean var1) {
      NativeJSON var2 = new NativeJSON();
      var2.setPrototype(getObjectPrototype(var0));
      var2.setParentScope(var0);
      var2.defineProperty(var0, "parse", 2, NativeJSON::parse, 2, 3);
      var2.defineProperty(var0, "stringify", 3, NativeJSON::stringify, 2, 3);
      var2.defineProperty("toSource", "JSON", 7);
      var2.defineProperty(SymbolKey.TO_STRING_TAG, "JSON", 3);
      ScriptableObject.defineProperty(var0, "JSON", var2, 2);
      if (var1) {
         var2.sealObject();
      }
   }

   private NativeJSON() {
   }

   @Override
   public String getClassName() {
      return "JSON";
   }

   private static Object parse(Context var0, Scriptable var1, Scriptable var2, Object[] var3) {
      String var4 = ScriptRuntime.toString(var3, 0);
      Object var5 = null;
      if (var3.length > 1) {
         var5 = var3[1];
      }

      return var5 instanceof Callable ? parse(var0, var1, var4, (Callable)var5) : parse(var0, var1, var4);
   }

   private static Object stringify(Context var0, Scriptable var1, Scriptable var2, Object[] var3) {
      Object var4 = Undefined.instance;
      Object var5 = null;
      Object var6 = null;
      if (var3.length > 0) {
         var4 = var3[0];
         if (var3.length > 1) {
            var5 = var3[1];
            if (var3.length > 2) {
               var6 = var3[2];
            }
         }
      }

      return stringify(var0, var1, var4, var5, var6);
   }

   private static Object parse(Context var0, Scriptable var1, String var2) {
      try {
         return new JsonParser(var0, var1).parseValue(var2);
      } catch (JsonParser.ParseException var4) {
         throw ScriptRuntime.constructError("SyntaxError", var4.getMessage());
      }
   }

   public static Object parse(Context var0, Scriptable var1, String var2, Callable var3) {
      Object var4 = parse(var0, var1, var2);
      Scriptable var5 = var0.newObject(var1);
      var5.put("", var5, var4);
      return walk(var0, var1, var3, var5, "");
   }

   private static Object walk(Context var0, Scriptable var1, Callable var2, Scriptable var3, Object var4) {
      Object var5;
      if (var4 instanceof Number) {
         var5 = var3.get(((Number)var4).intValue(), var3);
      } else {
         var5 = var3.get((String)var4, var3);
      }

      if (var5 instanceof Scriptable) {
         Scriptable var6 = (Scriptable)var5;
         if (var6 instanceof NativeArray) {
            long var7 = ((NativeArray)var6).getLength();

            for (long var9 = 0L; var9 < var7; var9++) {
               if (var9 > 2147483647L) {
                  String var11 = Long.toString(var9);
                  Object var12 = walk(var0, var1, var2, var6, var11);
                  if (var12 == Undefined.instance) {
                     var6.delete(var11);
                  } else {
                     var6.put(var11, var6, var12);
                  }
               } else {
                  int var15 = (int)var9;
                  Object var17 = walk(var0, var1, var2, var6, var15);
                  if (var17 == Undefined.instance) {
                     var6.delete(var15);
                  } else {
                     var6.put(var15, var6, var17);
                  }
               }
            }
         } else {
            Object[] var13 = var6.getIds();

            for (Object var16 : var13) {
               Object var18 = walk(var0, var1, var2, var6, var16);
               if (var18 == Undefined.instance) {
                  if (var16 instanceof Number) {
                     var6.delete(((Number)var16).intValue());
                  } else {
                     var6.delete((String)var16);
                  }
               } else if (var16 instanceof Number) {
                  var6.put(((Number)var16).intValue(), var6, var18);
               } else {
                  var6.put((String)var16, var6, var18);
               }
            }
         }
      }

      return var2.call(var0, var1, var3, new Object[]{var4, var5});
   }

   private static String repeat(char var0, int var1) {
      char[] var2 = new char[var1];
      Arrays.fill(var2, var0);
      return new String(var2);
   }

   public static Object stringify(Context var0, Scriptable var1, Object var2, Object var3, Object var4) {
      String var5 = "";
      String var6 = "";
      Object[] var7 = null;
      Callable var8 = null;
      if (var3 instanceof Callable) {
         var8 = (Callable)var3;
      } else if (var3 instanceof NativeArray) {
         LinkedHashSet var9 = new LinkedHashSet();
         NativeArray var10 = (NativeArray)var3;

         for (int var12 : var10.getIndexIds()) {
            Object var13 = var10.get(var12, var10);
            if (var13 instanceof String) {
               var9.add(var13);
            } else if (var13 instanceof Number || var13 instanceof NativeString || var13 instanceof NativeNumber) {
               var9.add(ScriptRuntime.toString(var13));
            }
         }

         var7 = new Object[var9.size()];
         int var19 = 0;

         for (Object var21 : var9) {
            ScriptRuntime.StringIdOrIndex var14 = ScriptRuntime.toStringIdOrIndex(var21);
            var7[var19++] = var14.stringId == null ? var14.index : var14.stringId;
         }
      }

      if (var4 instanceof NativeNumber) {
         var4 = ScriptRuntime.toNumber(var4);
      } else if (var4 instanceof NativeString) {
         var4 = ScriptRuntime.toString(var4);
      }

      if (var4 instanceof Number) {
         int var15 = (int)ScriptRuntime.toInteger(var4);
         var15 = Math.min(10, var15);
         var6 = var15 > 0 ? repeat(' ', var15) : "";
      } else if (var4 instanceof String) {
         var6 = (String)var4;
         if (var6.length() > 10) {
            var6 = var6.substring(0, 10);
         }
      }

      NativeJSON.StringifyState var17 = new NativeJSON.StringifyState(var0, var1, var5, var6, var8, var7);
      NativeObject var18 = new NativeObject();
      var18.setParentScope(var1);
      var18.setPrototype(ScriptableObject.getObjectPrototype(var1));
      var18.defineProperty("", var2, 0);
      return str("", var18, var17);
   }

   private static Object str(Object var0, Scriptable var1, NativeJSON.StringifyState var2) {
      Object var3 = null;
      Object var4 = null;
      String var5 = null;
      int var6 = 0;
      if (var0 instanceof String) {
         var5 = (String)var0;
         var3 = getProperty(var1, var5);
      } else {
         var6 = ((Number)var0).intValue();
         var3 = getProperty(var1, var6);
      }

      if (var3 instanceof Scriptable && hasProperty((Scriptable)var3, "toJSON")) {
         Object var10 = getProperty((Scriptable)var3, "toJSON");
         if (var10 instanceof Callable) {
            var3 = callMethod(var2.cx, (Scriptable)var3, "toJSON", new Object[]{var5 == null ? Integer.toString(var6) : var5});
         }
      } else if (var3 instanceof BigInteger) {
         Scriptable var7 = ScriptRuntime.toObject(var2.cx, var2.scope, var3);
         if (hasProperty(var7, "toJSON")) {
            Object var8 = getProperty(var7, "toJSON");
            if (var8 instanceof Callable) {
               var3 = callMethod(var2.cx, var7, "toJSON", new Object[]{var5 == null ? Integer.toString(var6) : var5});
            }
         }
      }

      if (var2.replacer != null) {
         var3 = var2.replacer.call(var2.cx, var2.scope, var1, new Object[]{var0, var3});
      }

      if (ScriptRuntime.isSymbol(var3)) {
         return Undefined.instance;
      }

      if (var3 instanceof NativeNumber) {
         var3 = ScriptRuntime.toNumber(var3);
      } else if (var3 instanceof NativeString) {
         var3 = ScriptRuntime.toString(var3);
      } else if (var3 instanceof NativeBoolean) {
         var3 = ((NativeBoolean)var3).getDefaultValue(ScriptRuntime.BooleanClass);
      } else if (var2.cx.getLanguageVersion() >= 200 && var3 instanceof NativeBigInt) {
         var3 = ((NativeBigInt)var3).getDefaultValue(ScriptRuntime.BigIntegerClass);
      } else if (var3 instanceof NativeJavaObject) {
         var4 = ((NativeJavaObject)var3).unwrap();
         if (!(var4 instanceof Map) && !(var4 instanceof Collection) && !var4.getClass().isArray()) {
            var3 = var4;
         } else {
            var4 = null;
         }
      } else if (var3 instanceof XMLObject) {
         var3 = var3.toString();
      }

      if (var3 == null) {
         return "null";
      }

      if (var3.equals(Boolean.TRUE)) {
         return "true";
      }

      if (var3.equals(Boolean.FALSE)) {
         return "false";
      }

      if (var3 instanceof CharSequence) {
         return quote(var3.toString());
      }

      if (var3 instanceof Number) {
         if (var3 instanceof BigInteger) {
            throw ScriptRuntime.typeErrorById("msg.json.cant.serialize", "BigInt");
         }

         double var11 = ((Number)var3).doubleValue();
         return !Double.isNaN(var11) && var11 != Double.POSITIVE_INFINITY && var11 != Double.NEGATIVE_INFINITY ? ScriptRuntime.toString(var3) : "null";
      } else if (var4 != null) {
         return javaToJSON(var3, var2);
      } else if (!(var3 instanceof Scriptable) || var3 instanceof Callable) {
         return Undefined.instance;
      } else {
         return isObjectArrayLike(var3) ? ja((Scriptable)var3, var2) : jo((Scriptable)var3, var2);
      }
   }

   private static String join(Collection<Object> var0, String var1) {
      if (var0 != null && !var0.isEmpty()) {
         Iterator var2 = var0.iterator();
         if (!var2.hasNext()) {
            return "";
         }

         StringBuilder var3 = new StringBuilder(var2.next().toString());

         while (var2.hasNext()) {
            var3.append(var1).append(var2.next());
         }

         return var3.toString();
      } else {
         return "";
      }
   }

   private static String jo(Scriptable var0, NativeJSON.StringifyState var1) {
      Object var2 = var0;
      Object var3 = null;
      if (var0 instanceof Wrapper) {
         var2 = var3 = ((Wrapper)var0).unwrap();
      }

      if (var1.stack.search(var2) != -1) {
         throw ScriptRuntime.typeErrorById("msg.cyclic.value", var2.getClass().getName());
      }

      var1.stack.push(var2);
      if (var3 instanceof Map) {
         Map var4 = (Map)var3;
         Scriptable var5 = var1.cx.newObject(var1.scope);

         for (Entry var7 : var4.entrySet()) {
            if (!(var7.getKey() instanceof Symbol)) {
               Object var8 = Context.javaToJS(var7.getValue(), var1.scope, var1.cx);
               byte var9;
               String var10;
               if (var7.getKey() instanceof String) {
                  var10 = (String)var7.getKey();
                  var9 = 5;
               } else {
                  var10 = var7.getKey().toString();
                  var9 = 0;
               }

               try {
                  ScriptableObject.defineProperty(var5, var10, var8, var9);
               } catch (EcmaError var13) {
               }
            }
         }

         var0 = var5;
      }

      String var14 = var1.indent;
      var1.indent = var1.indent + var1.gap;
      Object var15 = null;
      if (var1.propertyList != null) {
         var15 = var1.propertyList;
      } else {
         var15 = var0.getIds();
      }

      LinkedList var17 = new LinkedList();

      for (Object var24 : var15) {
         Object var11 = str(var24, var0, var1);
         if (var11 != Undefined.instance) {
            Object var12 = quote(var24.toString()) + ":";
            if (var1.gap.length() > 0) {
               var12 = var12 + " ";
            }

            var12 = var12 + var11;
            var17.add(var12);
         }
      }

      String var19;
      if (var17.isEmpty()) {
         var19 = "{}";
      } else if (var1.gap.length() == 0) {
         var19 = '{' + join(var17, ",") + '}';
      } else {
         String var21 = ",\n" + var1.indent;
         String var23 = join(var17, var21);
         var19 = "{\n" + var1.indent + var23 + '\n' + var14 + '}';
      }

      var1.stack.pop();
      var1.indent = var14;
      return var19;
   }

   private static String ja(Scriptable var0, NativeJSON.StringifyState var1) {
      Object var2 = var0;
      Object var3 = null;
      if (var0 instanceof Wrapper) {
         var2 = var3 = ((Wrapper)var0).unwrap();
      }

      if (var1.stack.search(var2) != -1) {
         throw ScriptRuntime.typeErrorById("msg.cyclic.value", var2.getClass().getName());
      }

      var1.stack.push(var2);
      String var4 = var1.indent;
      var1.indent = var1.indent + var1.gap;
      LinkedList var5 = new LinkedList();
      if (var3 != null) {
         Object[] var6 = null;
         if (var3.getClass().isArray()) {
            int var12 = Array.getLength(var3);
            var6 = new Object[var12];

            for (int var13 = 0; var13 < var12; var13++) {
               var6[var13] = Context.javaToJS(Array.get(var3, var13), var1.scope, var1.cx);
            }
         } else if (var3 instanceof Collection) {
            Collection var7 = (Collection)var3;
            var6 = new Object[var7.size()];
            int var8 = 0;

            for (Object var10 : var7) {
               var6[var8++] = Context.javaToJS(var10, var1.scope, var1.cx);
            }
         }

         if (var6 != null) {
            var0 = var1.cx.newArray(var1.scope, var6);
         }
      }

      long var11 = ((NativeArray)var0).getLength();

      for (long var14 = 0L; var14 < var11; var14++) {
         Object var17;
         if (var14 > 2147483647L) {
            var17 = str(Long.toString(var14), var0, var1);
         } else {
            var17 = str((int)var14, var0, var1);
         }

         if (var17 == Undefined.instance) {
            var5.add("null");
         } else {
            var5.add(var17);
         }
      }

      String var15;
      if (var5.isEmpty()) {
         var15 = "[]";
      } else if (var1.gap.length() == 0) {
         var15 = '[' + join(var5, ",") + ']';
      } else {
         String var16 = ",\n" + var1.indent;
         String var18 = join(var5, var16);
         var15 = "[\n" + var1.indent + var18 + '\n' + var4 + ']';
      }

      var1.stack.pop();
      var1.indent = var4;
      return var15;
   }

   private static String quote(String var0) {
      StringBuilder var1 = new StringBuilder(var0.length() + 2);
      var1.append('"');
      int var2 = var0.length();

      for (int var3 = 0; var3 < var2; var3++) {
         char var4 = var0.charAt(var3);
         switch (var4) {
            case '\b':
               var1.append("\\b");
               break;
            case '\t':
               var1.append("\\t");
               break;
            case '\n':
               var1.append("\\n");
               break;
            case '\f':
               var1.append("\\f");
               break;
            case '\r':
               var1.append("\\r");
               break;
            case '"':
               var1.append("\\\"");
               break;
            case '\\':
               var1.append("\\\\");
               break;
            default:
               if (var4 < ' ') {
                  var1.append("\\u");
                  String var5 = String.format("%04x", Integer.valueOf(var4));
                  var1.append(var5);
               } else {
                  var1.append(var4);
               }
         }
      }

      var1.append('"');
      return var1.toString();
   }

   private static Object javaToJSON(Object var0, NativeJSON.StringifyState var1) {
      var0 = var1.cx.getJavaToJSONConverter().apply(var0);
      var0 = Context.javaToJS(var0, var1.scope, var1.cx);
      NativeObject var2 = new NativeObject();
      var2.setParentScope(var1.scope);
      var2.setPrototype(ScriptableObject.getObjectPrototype(var1.scope));
      var2.defineProperty("", var0, 0);
      return str("", var2, var1);
   }

   private static boolean isObjectArrayLike(Object var0) {
      if (var0 instanceof NativeArray) {
         return true;
      }

      if (!(var0 instanceof NativeJavaObject)) {
         return false;
      }

      Object var1 = ((NativeJavaObject)var0).unwrap();
      return var1 instanceof Collection || var1.getClass().isArray();
   }

   private static class StringifyState {
      Stack<Object> stack = new Stack<>();
      String indent;
      String gap;
      Callable replacer;
      Object[] propertyList;
      Context cx;
      Scriptable scope;

      StringifyState(Context var1, Scriptable var2, String var3, String var4, Callable var5, Object[] var6) {
         this.cx = var1;
         this.scope = var2;
         this.indent = var3;
         this.gap = var4;
         this.replacer = var5;
         this.propertyList = var6;
      }
   }
}
