package org.mozilla.javascript;

public class NativeMap extends IdScriptableObject {
   private static final long serialVersionUID = 1171922614280016891L;
   private static final Object MAP_TAG = "Map";
   static final String ITERATOR_TAG = "Map Iterator";
   private final Hashtable entries = new Hashtable();
   private boolean instanceOfMap = false;
   private static final int Id_constructor = 1;
   private static final int Id_set = 2;
   private static final int Id_get = 3;
   private static final int Id_delete = 4;
   private static final int Id_has = 5;
   private static final int Id_clear = 6;
   private static final int Id_keys = 7;
   private static final int Id_values = 8;
   private static final int Id_entries = 9;
   private static final int Id_forEach = 10;
   private static final int SymbolId_getSize = 11;
   private static final int SymbolId_toStringTag = 12;
   private static final int MAX_PROTOTYPE_ID = 12;

   static void init(Context var0, Scriptable var1, boolean var2) {
      NativeMap var3 = new NativeMap();
      IdFunctionObject var4 = var3.exportAsJSClass(12, var1, false);
      ScriptableObject var5 = (ScriptableObject)var0.newObject(var1);
      var5.put("enumerable", var5, Boolean.FALSE);
      var5.put("configurable", var5, Boolean.TRUE);
      var5.put("get", var5, var3.get(NativeSet.GETSIZE, var3));
      var3.defineOwnProperty(var0, "size", var5);
      ScriptRuntimeES6.addSymbolSpecies(var0, var1, var4);
      if (var2) {
         var3.sealObject();
      }
   }

   @Override
   public String getClassName() {
      return "Map";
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
               NativeMap var7 = new NativeMap();
               var7.instanceOfMap = true;
               if (var5.length > 0) {
                  loadFromIterable(var2, var3, var7, key(var5));
               }

               return var7;
            }

            throw ScriptRuntime.typeErrorById("msg.no.new", "Map");
         case 2:
            return realThis(var4, var1).js_set(key(var5), var5.length > 1 ? var5[1] : Undefined.instance);
         case 3:
            return realThis(var4, var1).js_get(key(var5));
         case 4:
            return realThis(var4, var1).js_delete(key(var5));
         case 5:
            return realThis(var4, var1).js_has(key(var5));
         case 6:
            return realThis(var4, var1).js_clear();
         case 7:
            return realThis(var4, var1).js_iterator(var3, NativeCollectionIterator.Type.KEYS);
         case 8:
            return realThis(var4, var1).js_iterator(var3, NativeCollectionIterator.Type.VALUES);
         case 9:
            return realThis(var4, var1).js_iterator(var3, NativeCollectionIterator.Type.BOTH);
         case 10:
            return realThis(var4, var1).js_forEach(var2, var3, var5.length > 0 ? var5[0] : Undefined.instance, var5.length > 1 ? var5[1] : Undefined.instance);
         case 11:
            return realThis(var4, var1).js_getSize();
         default:
            throw new IllegalArgumentException("Map.prototype has no method: " + var1.getFunctionName());
      }
   }

   private Object js_set(Object var1, Object var2) {
      Object var3 = var1;
      if (var3 instanceof Number && ((Number)var3).doubleValue() == ScriptRuntime.negativeZero) {
         var3 = ScriptRuntime.zeroObj;
      }

      this.entries.put(var3, var2);
      return this;
   }

   private Object js_delete(Object var1) {
      return this.entries.deleteEntry(var1);
   }

   private Object js_get(Object var1) {
      Hashtable.Entry var2 = this.entries.getEntry(var1);
      return var2 == null ? Undefined.instance : var2.value;
   }

   private Object js_has(Object var1) {
      return this.entries.has(var1);
   }

   private Object js_getSize() {
      return this.entries.size();
   }

   private Object js_iterator(Scriptable var1, NativeCollectionIterator.Type var2) {
      return new NativeCollectionIterator(var1, "Map Iterator", var2, this.entries.iterator());
   }

   private Object js_clear() {
      this.entries.clear();
      return Undefined.instance;
   }

   private Object js_forEach(Context var1, Scriptable var2, Object var3, Object var4) {
      if (!(var3 instanceof Callable)) {
         throw ScriptRuntime.typeErrorById("msg.isnt.function", var3, ScriptRuntime.typeof(var3));
      }

      Callable var5 = (Callable)var3;
      boolean var6 = var1.isStrictMode();

      for (Hashtable.Entry var8 : this.entries) {
         Scriptable var9 = ScriptRuntime.toObjectOrNull(var1, var4, var2);
         if (var9 == null && !var6) {
            var9 = var2;
         }

         if (var9 == null) {
            var9 = Undefined.SCRIPTABLE_UNDEFINED;
         }

         Hashtable.Entry var10 = var8;
         var5.call(var1, var2, var9, new Object[]{var10.value, var10.key, this});
      }

      return Undefined.instance;
   }

   static void loadFromIterable(Context var0, Scriptable var1, ScriptableObject var2, Object var3) {
      if (var3 != null && !Undefined.instance.equals(var3)) {
         Object var4 = ScriptRuntime.callIterator(var3, var0, var1);
         if (!Undefined.instance.equals(var4)) {
            Scriptable var5 = ScriptableObject.getClassPrototype(var1, var2.getClassName());
            Callable var6 = ScriptRuntime.getPropFunctionAndThis(var5, "set", var0, var1);
            ScriptRuntime.lastStoredScriptable(var0);
            ScriptRuntime.loadFromIterable(var0, var1, var3, (var4x, var5x) -> var6.call(var0, var1, var2, new Object[]{var4x, var5x}));
         }
      }
   }

   private static NativeMap realThis(Scriptable var0, IdFunctionObject var1) {
      NativeMap var2 = ensureType(var0, NativeMap.class, var1);
      if (!var2.instanceOfMap) {
         throw ScriptRuntime.typeErrorById("msg.incompat.call", var1.getFunctionName());
      } else {
         return var2;
      }
   }

   @Override
   protected void initPrototypeId(int var1) {
      switch (var1) {
         case 11:
            this.initPrototypeMethod(MAP_TAG, var1, NativeSet.GETSIZE, "get size", 0);
            return;
         case 12:
            this.initPrototypeValue(12, SymbolKey.TO_STRING_TAG, this.getClassName(), 3);
            return;
         default:
            Object var3 = null;
            String var2;
            byte var4;
            switch (var1) {
               case 1:
                  var4 = 0;
                  var2 = "constructor";
                  break;
               case 2:
                  var4 = 2;
                  var2 = "set";
                  break;
               case 3:
                  var4 = 1;
                  var2 = "get";
                  break;
               case 4:
                  var4 = 1;
                  var2 = "delete";
                  break;
               case 5:
                  var4 = 1;
                  var2 = "has";
                  break;
               case 6:
                  var4 = 0;
                  var2 = "clear";
                  break;
               case 7:
                  var4 = 0;
                  var2 = "keys";
                  break;
               case 8:
                  var4 = 0;
                  var2 = "values";
                  break;
               case 9:
                  var4 = 0;
                  var2 = "entries";
                  break;
               case 10:
                  var4 = 1;
                  var2 = "forEach";
                  break;
               default:
                  throw new IllegalArgumentException(String.valueOf(var1));
            }

            this.initPrototypeMethod(MAP_TAG, var1, var2, (String)var3, var4);
      }
   }

   @Override
   protected int findPrototypeId(Symbol var1) {
      if (NativeSet.GETSIZE.equals(var1)) {
         return 11;
      } else if (SymbolKey.ITERATOR.equals(var1)) {
         return 9;
      } else {
         return SymbolKey.TO_STRING_TAG.equals(var1) ? 12 : 0;
      }
   }

   @Override
   protected int findPrototypeId(String var1) {
      byte var2;
      switch (var1) {
         case "constructor":
            var2 = 1;
            break;
         case "set":
            var2 = 2;
            break;
         case "get":
            var2 = 3;
            break;
         case "delete":
            var2 = 4;
            break;
         case "has":
            var2 = 5;
            break;
         case "clear":
            var2 = 6;
            break;
         case "keys":
            var2 = 7;
            break;
         case "values":
            var2 = 8;
            break;
         case "entries":
            var2 = 9;
            break;
         case "forEach":
            var2 = 10;
            break;
         default:
            var2 = 0;
      }

      return var2;
   }

   static Object key(Object[] var0) {
      if (var0.length > 0) {
         Object var1 = var0[0];
         return var1 instanceof Delegator ? ((Delegator)var1).getDelegee() : var1;
      } else {
         return Undefined.instance;
      }
   }
}
