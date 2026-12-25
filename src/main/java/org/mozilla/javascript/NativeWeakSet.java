package org.mozilla.javascript;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.WeakHashMap;

public class NativeWeakSet extends IdScriptableObject {
   private static final long serialVersionUID = 2065753364224029534L;
   private static final Object MAP_TAG = "WeakSet";
   private boolean instanceOfWeakSet = false;
   private transient WeakHashMap<Scriptable, Boolean> map = new WeakHashMap<>();
   private static final int Id_constructor = 1;
   private static final int Id_add = 2;
   private static final int Id_delete = 3;
   private static final int Id_has = 4;
   private static final int SymbolId_toStringTag = 5;
   private static final int MAX_PROTOTYPE_ID = 5;

   static void init(Scriptable var0, boolean var1) {
      NativeWeakSet var2 = new NativeWeakSet();
      var2.exportAsJSClass(5, var0, var1);
   }

   @Override
   public String getClassName() {
      return "WeakSet";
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
               NativeWeakSet var7 = new NativeWeakSet();
               var7.instanceOfWeakSet = true;
               if (var5.length > 0) {
                  NativeSet.loadFromIterable(var2, var3, var7, NativeMap.key(var5));
               }

               return var7;
            }

            throw ScriptRuntime.typeErrorById("msg.no.new", "WeakSet");
         case 2:
            return realThis(var4, var1).js_add(NativeMap.key(var5));
         case 3:
            return realThis(var4, var1).js_delete(NativeMap.key(var5));
         case 4:
            return realThis(var4, var1).js_has(NativeMap.key(var5));
         default:
            throw new IllegalArgumentException("WeakMap.prototype has no method: " + var1.getFunctionName());
      }
   }

   private Object js_add(Object var1) {
      if (!ScriptRuntime.isObject(var1)) {
         throw ScriptRuntime.typeErrorById("msg.arg.not.object", ScriptRuntime.typeof(var1));
      }

      this.map.put((Scriptable)var1, Boolean.TRUE);
      return this;
   }

   private Object js_delete(Object var1) {
      return !ScriptRuntime.isObject(var1) ? Boolean.FALSE : this.map.remove(var1) != null;
   }

   private Object js_has(Object var1) {
      return !ScriptRuntime.isObject(var1) ? Boolean.FALSE : this.map.containsKey(var1);
   }

   private static NativeWeakSet realThis(Scriptable var0, IdFunctionObject var1) {
      NativeWeakSet var2 = ensureType(var0, NativeWeakSet.class, var1);
      if (!var2.instanceOfWeakSet) {
         throw ScriptRuntime.typeErrorById("msg.incompat.call", var1.getFunctionName());
      } else {
         return var2;
      }
   }

   @Override
   protected void initPrototypeId(int var1) {
      if (var1 == 5) {
         this.initPrototypeValue(5, SymbolKey.TO_STRING_TAG, this.getClassName(), 3);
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
               var2 = "add";
               break;
            case 3:
               var4 = 1;
               var2 = "delete";
               break;
            case 4:
               var4 = 1;
               var2 = "has";
               break;
            default:
               throw new IllegalArgumentException(String.valueOf(var1));
         }

         this.initPrototypeMethod(MAP_TAG, var1, var2, (String)var3, var4);
      }
   }

   @Override
   protected int findPrototypeId(Symbol var1) {
      return SymbolKey.TO_STRING_TAG.equals(var1) ? 5 : 0;
   }

   @Override
   protected int findPrototypeId(String var1) {
      byte var2;
      switch (var1) {
         case "constructor":
            var2 = 1;
            break;
         case "add":
            var2 = 2;
            break;
         case "delete":
            var2 = 3;
            break;
         case "has":
            var2 = 4;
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
