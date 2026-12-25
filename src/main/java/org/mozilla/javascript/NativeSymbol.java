package org.mozilla.javascript;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

public class NativeSymbol extends IdScriptableObject implements Symbol {
   private static final long serialVersionUID = -589539749749830003L;
   public static final String CLASS_NAME = "Symbol";
   public static final String TYPE_NAME = "symbol";
   private static final Object GLOBAL_TABLE_KEY = new Object();
   private static final Object CONSTRUCTOR_SLOT = new Object();
   private final SymbolKey key;
   private final NativeSymbol symbolData;
   private static final int ConstructorId_keyFor = -2;
   private static final int ConstructorId_for = -1;
   private static final int Id_constructor = 1;
   private static final int Id_toString = 2;
   private static final int Id_valueOf = 4;
   private static final int SymbolId_toStringTag = 3;
   private static final int SymbolId_toPrimitive = 5;
   private static final int MAX_PROTOTYPE_ID = 5;

   public static void init(Context var0, Scriptable var1, boolean var2) {
      NativeSymbol var3 = new NativeSymbol("");
      IdFunctionObject var4 = var3.exportAsJSClass(5, var1, false);
      var0.putThreadLocal(CONSTRUCTOR_SLOT, Boolean.TRUE);

      try {
         createStandardSymbol(var0, var1, var4, "iterator", SymbolKey.ITERATOR);
         createStandardSymbol(var0, var1, var4, "species", SymbolKey.SPECIES);
         createStandardSymbol(var0, var1, var4, "toStringTag", SymbolKey.TO_STRING_TAG);
         createStandardSymbol(var0, var1, var4, "hasInstance", SymbolKey.HAS_INSTANCE);
         createStandardSymbol(var0, var1, var4, "isConcatSpreadable", SymbolKey.IS_CONCAT_SPREADABLE);
         createStandardSymbol(var0, var1, var4, "isRegExp", SymbolKey.IS_REGEXP);
         createStandardSymbol(var0, var1, var4, "toPrimitive", SymbolKey.TO_PRIMITIVE);
         createStandardSymbol(var0, var1, var4, "match", SymbolKey.MATCH);
         createStandardSymbol(var0, var1, var4, "replace", SymbolKey.REPLACE);
         createStandardSymbol(var0, var1, var4, "search", SymbolKey.SEARCH);
         createStandardSymbol(var0, var1, var4, "split", SymbolKey.SPLIT);
         createStandardSymbol(var0, var1, var4, "unscopables", SymbolKey.UNSCOPABLES);
      } finally {
         var0.removeThreadLocal(CONSTRUCTOR_SLOT);
      }

      if (var2) {
         var4.sealObject();
      }
   }

   private NativeSymbol(String var1) {
      this.key = new SymbolKey(var1);
      this.symbolData = null;
   }

   NativeSymbol(SymbolKey var1) {
      this.key = var1;
      this.symbolData = this;
   }

   public NativeSymbol(NativeSymbol var1) {
      this.key = var1.key;
      this.symbolData = var1.symbolData;
   }

   public static NativeSymbol construct(Context var0, Scriptable var1, Object[] var2) {
      var0.putThreadLocal(CONSTRUCTOR_SLOT, Boolean.TRUE);

      try {
         return (NativeSymbol)var0.newObject(var1, "Symbol", var2);
      } finally {
         var0.removeThreadLocal(CONSTRUCTOR_SLOT);
      }
   }

   @Override
   public String getClassName() {
      return "Symbol";
   }

   @Override
   protected void fillConstructorProperties(IdFunctionObject var1) {
      super.fillConstructorProperties(var1);
      this.addIdFunctionProperty(var1, "Symbol", -1, "for", 1);
      this.addIdFunctionProperty(var1, "Symbol", -2, "keyFor", 1);
   }

   private static void createStandardSymbol(Context var0, Scriptable var1, ScriptableObject var2, String var3, SymbolKey var4) {
      Scriptable var5 = var0.newObject(var1, "Symbol", new Object[]{var3, var4});
      var2.defineProperty(var3, var5, 7);
   }

   @Override
   protected int findPrototypeId(String var1) {
      byte var2 = 0;
      switch (var1) {
         case "constructor":
            var2 = 1;
            break;
         case "toString":
            var2 = 2;
            break;
         case "valueOf":
            var2 = 4;
            break;
         default:
            var2 = 0;
      }

      return var2;
   }

   @Override
   protected int findPrototypeId(Symbol var1) {
      if (SymbolKey.TO_STRING_TAG.equals(var1)) {
         return 3;
      } else {
         return SymbolKey.TO_PRIMITIVE.equals(var1) ? 5 : 0;
      }
   }

   @Override
   protected void initPrototypeId(int var1) {
      switch (var1) {
         case 1:
            this.initPrototypeMethod("Symbol", var1, "constructor", 0);
            break;
         case 2:
            this.initPrototypeMethod("Symbol", var1, "toString", 0);
            break;
         case 3:
            this.initPrototypeValue(var1, SymbolKey.TO_STRING_TAG, "Symbol", 3);
            break;
         case 4:
            this.initPrototypeMethod("Symbol", var1, "valueOf", 0);
            break;
         case 5:
            this.initPrototypeMethod("Symbol", var1, SymbolKey.TO_PRIMITIVE, "Symbol.toPrimitive", 1);
            break;
         default:
            super.initPrototypeId(var1);
      }
   }

   @Override
   public Object execIdCall(IdFunctionObject var1, Context var2, Scriptable var3, Scriptable var4, Object[] var5) {
      if (!var1.hasTag("Symbol")) {
         return super.execIdCall(var1, var2, var3, var4, var5);
      }

      int var6 = var1.methodId();
      switch (var6) {
         case -2:
            return this.js_keyFor(var2, var3, var5);
         case -1:
            return this.js_for(var2, var3, var5);
         case 0:
         case 3:
         default:
            return super.execIdCall(var1, var2, var3, var4, var5);
         case 1:
            if (var4 == null) {
               if (var2.getThreadLocal(CONSTRUCTOR_SLOT) == null) {
                  throw ScriptRuntime.typeErrorById("msg.no.symbol.new");
               }

               return js_constructor(var5);
            }

            return construct(var2, var3, var5);
         case 2:
            return getSelf(var2, var3, var4).toString();
         case 4:
         case 5:
            return getSelf(var2, var3, var4).js_valueOf();
      }
   }

   private static NativeSymbol getSelf(Context var0, Scriptable var1, Object var2) {
      try {
         return (NativeSymbol)ScriptRuntime.toObject(var0, var1, var2);
      } catch (ClassCastException var4) {
         throw ScriptRuntime.typeErrorById("msg.invalid.type", var2.getClass().getName());
      }
   }

   private static NativeSymbol js_constructor(Object[] var0) {
      String var1;
      if (var0.length > 0) {
         if (Undefined.instance.equals(var0[0])) {
            var1 = "";
         } else {
            var1 = ScriptRuntime.toString(var0[0]);
         }
      } else {
         var1 = "";
      }

      return var0.length > 1 ? new NativeSymbol((SymbolKey)var0[1]) : new NativeSymbol(new SymbolKey(var1));
   }

   private Object js_valueOf() {
      return this.symbolData;
   }

   private Object js_for(Context var1, Scriptable var2, Object[] var3) {
      String var4 = var3.length > 0 ? ScriptRuntime.toString(var3[0]) : ScriptRuntime.toString(Undefined.instance);
      Map var5 = this.getGlobalMap();
      NativeSymbol var6 = (NativeSymbol)var5.get(var4);
      if (var6 == null) {
         var6 = construct(var1, var2, new Object[]{var4});
         var5.put(var4, var6);
      }

      return var6;
   }

   private Object js_keyFor(Context var1, Scriptable var2, Object[] var3) {
      Object var4 = var3.length > 0 ? var3[0] : Undefined.instance;
      if (!(var4 instanceof NativeSymbol)) {
         throw ScriptRuntime.throwCustomError(var1, var2, "TypeError", "Not a Symbol");
      }

      NativeSymbol var5 = (NativeSymbol)var4;
      Map var6 = this.getGlobalMap();

      for (Entry var8 : var6.entrySet()) {
         if (((NativeSymbol)var8.getValue()).key == var5.key) {
            return var8.getKey();
         }
      }

      return Undefined.instance;
   }

   @Override
   public String toString() {
      return this.key.toString();
   }

   private static boolean isStrictMode() {
      Context var0 = Context.getCurrentContext();
      return var0 != null && var0.isStrictMode();
   }

   @Override
   public void put(String var1, Scriptable var2, Object var3) {
      if (!this.isSymbol()) {
         super.put(var1, var2, var3);
      } else if (isStrictMode()) {
         throw ScriptRuntime.typeErrorById("msg.no.assign.symbol.strict");
      }
   }

   @Override
   public void put(int var1, Scriptable var2, Object var3) {
      if (!this.isSymbol()) {
         super.put(var1, var2, var3);
      } else if (isStrictMode()) {
         throw ScriptRuntime.typeErrorById("msg.no.assign.symbol.strict");
      }
   }

   @Override
   public void put(Symbol var1, Scriptable var2, Object var3) {
      if (!this.isSymbol()) {
         super.put(var1, var2, var3);
      } else if (isStrictMode()) {
         throw ScriptRuntime.typeErrorById("msg.no.assign.symbol.strict");
      }
   }

   public boolean isSymbol() {
      return this.symbolData == this;
   }

   @Override
   public String getTypeOf() {
      return this.isSymbol() ? "symbol" : super.getTypeOf();
   }

   @Override
   public int hashCode() {
      return this.key.hashCode();
   }

   @Override
   public boolean equals(Object var1) {
      return this.key.equals(var1);
   }

   SymbolKey getKey() {
      return this.key;
   }

   private Map<String, NativeSymbol> getGlobalMap() {
      ScriptableObject var1 = (ScriptableObject)getTopLevelScope(this);
      Map var2 = (Map)var1.getAssociatedValue(GLOBAL_TABLE_KEY);
      if (var2 == null) {
         var2 = new HashMap();
         var1.associateValue(GLOBAL_TABLE_KEY, var2);
      }

      return var2;
   }
}
