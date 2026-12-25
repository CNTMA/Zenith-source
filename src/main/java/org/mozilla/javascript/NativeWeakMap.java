package org.mozilla.javascript;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.WeakHashMap;

public class NativeWeakMap extends IdScriptableObject {
   private static final long serialVersionUID = 8670434366883930453L;
   private static final Object MAP_TAG = "WeakMap";
   private boolean instanceOfWeakMap = false;
   private transient WeakHashMap<Scriptable, Object> map = new WeakHashMap<>();
   private static final Object NULL_VALUE = new Object();
   private static final int Id_constructor = 1;
   private static final int Id_delete = 2;
   private static final int Id_get = 3;
   private static final int Id_has = 4;
   private static final int Id_set = 5;
   private static final int SymbolId_toStringTag = 6;
   private static final int MAX_PROTOTYPE_ID = 6;

   static void init(Scriptable var0, boolean var1) {
      NativeWeakMap var2 = new NativeWeakMap();
      var2.exportAsJSClass(6, var0, var1);
   }

   @Override
   public String getClassName() {
      return "WeakMap";
   }

   @Override
   public Object execIdCall(IdFunctionObject var1, Context var2, Scriptable var3, Scriptable var4, Object[] var5) {
      if (!var1.hasTag(MAP_TAG)) {
         return super.execIdCall(var1, var2, var3, var4, var5);
      }

      int var6 = var1.methodId();
      switch (var6) {
         case 1:
            if (var4 == null) {
               NativeWeakMap var7 = new NativeWeakMap();
               var7.instanceOfWeakMap = true;
               if (var5.length > 0) {
                  NativeMap.loadFromIterable(var2, var3, var7, NativeMap.key(var5));
               }

               return var7;
            }

            throw ScriptRuntime.typeErrorById("msg.no.new", "WeakMap");
         case 2:
            return realThis(var4, var1).js_delete(NativeMap.key(var5));
         case 3:
            return realThis(var4, var1).js_get(NativeMap.key(var5));
         case 4:
            return realThis(var4, var1).js_has(NativeMap.key(var5));
         case 5:
            return realThis(var4, var1).js_set(NativeMap.key(var5), var5.length > 1 ? var5[1] : Undefined.instance);
         default:
            throw new IllegalArgumentException("WeakMap.prototype has no method: " + var1.getFunctionName());
      }
   }

   private Object js_delete(Object var1) {
      return !ScriptRuntime.isObject(var1) ? Boolean.FALSE : this.map.remove(var1) != null;
   }

   private Object js_get(Object var1) {
      if (!ScriptRuntime.isObject(var1)) {
         return Undefined.instance;
      } else {
         Object var2 = this.map.get(var1);
         if (var2 == null) {
            return Undefined.instance;
         } else {
            return var2 == NULL_VALUE ? null : var2;
         }
      }
   }

   private Object js_has(Object var1) {
      return !ScriptRuntime.isObject(var1) ? Boolean.FALSE : this.map.containsKey(var1);
   }

   private Object js_set(Object var1, Object var2) {
      if (!ScriptRuntime.isObject(var1)) {
         throw ScriptRuntime.typeErrorById("msg.arg.not.object", ScriptRuntime.typeof(var1));
      }

      Object var3 = var2 == null ? NULL_VALUE : var2;
      this.map.put((Scriptable)var1, var3);
      return this;
   }

   private static NativeWeakMap realThis(Scriptable var0, IdFunctionObject var1) {
      NativeWeakMap var2 = ensureType(var0, NativeWeakMap.class, var1);
      if (!var2.instanceOfWeakMap) {
         throw ScriptRuntime.typeErrorById("msg.incompat.call", var1.getFunctionName());
      } else {
         return var2;
      }
   }

   @Override
   protected void initPrototypeId(int var1) {
      if (var1 == 6) {
         this.initPrototypeValue(6, SymbolKey.TO_STRING_TAG, this.getClassName(), 3);
      } else {
         Object var3 = null;
         String var2;
         byte var4;
         switch (var1) {
            case 1:
               var4 = 0;
               var2 = "constructor";
               break;
            case 2:
               var4 = 1;
               var2 = "delete";
               break;
            case 3:
               var4 = 1;
               var2 = "get";
               break;
            case 4:
               var4 = 1;
               var2 = "has";
               break;
            case 5:
               var4 = 2;
               var2 = "set";
               break;
            default:
               throw new IllegalArgumentException(String.valueOf(var1));
         }

         this.initPrototypeMethod(MAP_TAG, var1, var2, (String)var3, var4);
      }
   }

   @Override
   protected int findPrototypeId(Symbol var1) {
      return SymbolKey.TO_STRING_TAG.equals(var1) ? 6 : 0;
   }

   @Override
   protected int findPrototypeId(String var1) {
      byte var2;
      switch (var1) {
         case "constructor":
            var2 = 1;
            break;
         case "delete":
            var2 = 2;
            break;
         case "get":
            var2 = 3;
            break;
         case "has":
            var2 = 4;
            break;
         case "set":
            var2 = 5;
            break;
         default:
            var2 = 0;
      }

      return var2;
   }

   private void readObject(ObjectInputStream var1) throws IOException, ClassNotFoundException {
      var1.defaultReadObject();
      this.map = new WeakHashMap<>();
   }
}
