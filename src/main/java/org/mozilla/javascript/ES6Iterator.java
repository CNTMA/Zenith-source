package org.mozilla.javascript;

public abstract class ES6Iterator extends IdScriptableObject {
   private static final long serialVersionUID = 2438373029140003950L;
   protected boolean exhausted = false;
   private String tag;
   private static final int Id_next = 1;
   private static final int SymbolId_iterator = 2;
   private static final int SymbolId_toStringTag = 3;
   private static final int MAX_PROTOTYPE_ID = 3;
   public static final String NEXT_METHOD = "next";
   public static final String DONE_PROPERTY = "done";
   public static final String RETURN_PROPERTY = "return";
   public static final String VALUE_PROPERTY = "value";
   public static final String RETURN_METHOD = "return";

   protected static void init(ScriptableObject var0, boolean var1, IdScriptableObject var2, String var3) {
      if (var0 != null) {
         var2.setParentScope(var0);
         var2.setPrototype(getObjectPrototype(var0));
      }

      var2.activatePrototypeMap(3);
      if (var1) {
         var2.sealObject();
      }

      if (var0 != null) {
         var0.associateValue(var3, var2);
      }
   }

   protected ES6Iterator() {
   }

   protected ES6Iterator(Scriptable var1, String var2) {
      this.tag = var2;
      Scriptable var3 = ScriptableObject.getTopLevelScope(var1);
      this.setParentScope(var3);
      IdScriptableObject var4 = (IdScriptableObject)ScriptableObject.getTopScopeValue(var3, var2);
      this.setPrototype(var4);
   }

   @Override
   protected void initPrototypeId(int var1) {
      switch (var1) {
         case 1:
            this.initPrototypeMethod(this.getTag(), var1, "next", 0);
            return;
         case 2:
            this.initPrototypeMethod(this.getTag(), var1, SymbolKey.ITERATOR, "[Symbol.iterator]", 3);
            return;
         case 3:
            this.initPrototypeValue(3, SymbolKey.TO_STRING_TAG, this.getClassName(), 3);
            return;
         default:
            throw new IllegalArgumentException(String.valueOf(var1));
      }
   }

   @Override
   public Object execIdCall(IdFunctionObject var1, Context var2, Scriptable var3, Scriptable var4, Object[] var5) {
      if (!var1.hasTag(this.getTag())) {
         return super.execIdCall(var1, var2, var3, var4, var5);
      }

      int var6 = var1.methodId();
      ES6Iterator var7 = ensureType(var4, ES6Iterator.class, var1);
      switch (var6) {
         case 1:
            return var7.next(var2, var3);
         case 2:
            return var7;
         default:
            throw new IllegalArgumentException(String.valueOf(var6));
      }
   }

   @Override
   protected int findPrototypeId(Symbol var1) {
      if (SymbolKey.ITERATOR.equals(var1)) {
         return 2;
      } else {
         return SymbolKey.TO_STRING_TAG.equals(var1) ? 3 : 0;
      }
   }

   @Override
   protected int findPrototypeId(String var1) {
      return "next".equals(var1) ? 1 : 0;
   }

   protected abstract boolean isDone(Context var1, Scriptable var2);

   protected abstract Object nextValue(Context var1, Scriptable var2);

   protected Object next(Context var1, Scriptable var2) {
      Object var3 = Undefined.instance;
      boolean var4 = this.isDone(var1, var2) || this.exhausted;
      if (!var4) {
         var3 = this.nextValue(var1, var2);
      } else {
         this.exhausted = true;
      }

      return makeIteratorResult(var1, var2, var4, var3);
   }

   protected String getTag() {
      return this.tag;
   }

   static Scriptable makeIteratorResult(Context var0, Scriptable var1, Boolean var2) {
      return makeIteratorResult(var0, var1, var2, Undefined.instance);
   }

   static Scriptable makeIteratorResult(Context var0, Scriptable var1, Boolean var2, Object var3) {
      Scriptable var4 = var0.newObject(var1);
      ScriptableObject.putProperty(var4, "value", var3);
      ScriptableObject.putProperty(var4, "done", var2);
      return var4;
   }
}
