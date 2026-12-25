package org.mozilla.javascript;

public class NativeSet extends IdScriptableObject {
   private static final long serialVersionUID = -8442212766987072986L;
   private static final Object SET_TAG = "Set";
   static final String ITERATOR_TAG = "Set Iterator";
   static final SymbolKey GETSIZE = new SymbolKey("[Symbol.getSize]");
   private final Hashtable entries = new Hashtable();
   private boolean instanceOfSet = false;
   private static final int Id_constructor = 1;
   private static final int Id_add = 2;
   private static final int Id_delete = 3;
   private static final int Id_has = 4;
   private static final int Id_clear = 5;
   private static final int Id_keys = 6;
   private static final int Id_values = 6;
   private static final int Id_entries = 7;
   private static final int Id_forEach = 8;
   private static final int SymbolId_getSize = 9;
   private static final int SymbolId_toStringTag = 10;
   private static final int MAX_PROTOTYPE_ID = 10;

   static void init(Context var0, Scriptable var1, boolean var2) {
      NativeSet var3 = new NativeSet();
      IdFunctionObject var4 = var3.exportAsJSClass(10, var1, false);
      ScriptableObject var5 = (ScriptableObject)var0.newObject(var1);
      var5.put("enumerable", var5, Boolean.FALSE);
      var5.put("configurable", var5, Boolean.TRUE);
      var5.put("get", var5, var3.get(GETSIZE, var3));
      var3.defineOwnProperty(var0, "size", var5);
      ScriptRuntimeES6.addSymbolSpecies(var0, var1, var4);
      if (var2) {
         var3.sealObject();
      }
   }

   @Override
   public String getClassName() {
      return "Set";
   }

   @Override
   public Object execIdCall(IdFunctionObject var1, Context var2, Scriptable var3, Scriptable var4, Object[] var5) {
      if (!var1.hasTag(SET_TAG)) {
         return super.execIdCall(var1, var2, var3, var4, var5);
      }

      int var6 = var1.methodId();
      switch (var6) {
         case 1:
            if (var4 == null) {
               NativeSet var7 = new NativeSet();
               var7.instanceOfSet = true;
               if (var5.length > 0) {
                  loadFromIterable(var2, var3, var7, NativeMap.key(var5));
               }

               return var7;
            }

            throw ScriptRuntime.typeErrorById("msg.no.new", "Set");
         case 2:
            return realThis(var4, var1).js_add(NativeMap.key(var5));
         case 3:
            return realThis(var4, var1).js_delete(NativeMap.key(var5));
         case 4:
            return realThis(var4, var1).js_has(NativeMap.key(var5));
         case 5:
            return realThis(var4, var1).js_clear();
         case 6:
            return realThis(var4, var1).js_iterator(var3, NativeCollectionIterator.Type.VALUES);
         case 7:
            return realThis(var4, var1).js_iterator(var3, NativeCollectionIterator.Type.BOTH);
         case 8:
            return realThis(var4, var1).js_forEach(var2, var3, NativeMap.key(var5), var5.length > 1 ? var5[1] : Undefined.instance);
         case 9:
            return realThis(var4, var1).js_getSize();
         default:
            throw new IllegalArgumentException("Set.prototype has no method: " + var1.getFunctionName());
      }
   }

   private Object js_add(Object var1) {
      Object var2 = var1;
      if (var2 instanceof Number && ((Number)var2).doubleValue() == ScriptRuntime.negativeZero) {
         var2 = ScriptRuntime.zeroObj;
      }

      this.entries.put(var2, var2);
      return this;
   }

   private Object js_delete(Object var1) {
      return this.entries.deleteEntry(var1);
   }

   private Object js_has(Object var1) {
      return this.entries.has(var1);
   }

   private Object js_clear() {
      this.entries.clear();
      return Undefined.instance;
   }

   private Object js_getSize() {
      return this.entries.size();
   }

   private Object js_iterator(Scriptable var1, NativeCollectionIterator.Type var2) {
      return new NativeCollectionIterator(var1, "Set Iterator", var2, this.entries.iterator());
   }

   private Object js_forEach(Context var1, Scriptable var2, Object var3, Object var4) {
      if (!(var3 instanceof Callable)) {
         throw ScriptRuntime.notFunctionError(var3);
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
         var5.call(var1, var2, var9, new Object[]{var10.value, var10.value, this});
      }

      return Undefined.instance;
   }

   static void loadFromIterable(Context var0, Scriptable var1, ScriptableObject var2, Object var3) {
      if (var3 != null && !Undefined.instance.equals(var3)) {
         Object var4 = ScriptRuntime.callIterator(var3, var0, var1);
         if (!Undefined.instance.equals(var4)) {
            ScriptableObject var5 = ensureScriptableObject(var0.newObject(var1, var2.getClassName()));
            Callable var6 = ScriptRuntime.getPropFunctionAndThis(var5.getPrototype(), "add", var0, var1);
            ScriptRuntime.lastStoredScriptable(var0);

            try (IteratorLikeIterable var7 = new IteratorLikeIterable(var0, var1, var4)) {
               for (Object var10 : var7) {
                  Object var11 = var10 == Scriptable.NOT_FOUND ? Undefined.instance : var10;
                  var6.call(var0, var1, var2, new Object[]{var11});
               }
            }
         }
      }
   }

   private static NativeSet realThis(Scriptable var0, IdFunctionObject var1) {
      NativeSet var2 = ensureType(var0, NativeSet.class, var1);
      if (!var2.instanceOfSet) {
         throw ScriptRuntime.typeErrorById("msg.incompat.call", var1.getFunctionName());
      } else {
         return var2;
      }
   }

   @Override
   protected void initPrototypeId(int var1) {
      switch (var1) {
         case 9:
            this.initPrototypeMethod(SET_TAG, var1, GETSIZE, "get size", 0);
            return;
         case 10:
            this.initPrototypeValue(10, SymbolKey.TO_STRING_TAG, this.getClassName(), 3);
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
               case 5:
                  var4 = 0;
                  var2 = "clear";
                  break;
               case 6:
                  var4 = 0;
                  var2 = "values";
                  break;
               case 7:
                  var4 = 0;
                  var2 = "entries";
                  break;
               case 8:
                  var4 = 1;
                  var2 = "forEach";
                  break;
               default:
                  throw new IllegalArgumentException(String.valueOf(var1));
            }

            this.initPrototypeMethod(SET_TAG, var1, var2, (String)var3, var4);
      }
   }

   @Override
   protected int findPrototypeId(Symbol var1) {
      if (GETSIZE.equals(var1)) {
         return 9;
      } else if (SymbolKey.ITERATOR.equals(var1)) {
         return 6;
      } else {
         return SymbolKey.TO_STRING_TAG.equals(var1) ? 10 : 0;
      }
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
         case "clear":
            var2 = 5;
            break;
         case "keys":
            var2 = 6;
            break;
         case "values":
            var2 = 6;
            break;
         case "entries":
            var2 = 7;
            break;
         case "forEach":
            var2 = 8;
            break;
         default:
            var2 = 0;
      }

      return var2;
   }
}
