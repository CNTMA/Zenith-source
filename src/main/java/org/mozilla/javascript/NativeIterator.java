package org.mozilla.javascript;

import java.util.Iterator;

public final class NativeIterator extends IdScriptableObject {
   private static final long serialVersionUID = -4136968203581667681L;
   private static final Object ITERATOR_TAG = "Iterator";
   private static final String STOP_ITERATION = "StopIteration";
   public static final String ITERATOR_PROPERTY_NAME = "__iterator__";
   private static final int Id_constructor = 1;
   private static final int Id_next = 2;
   private static final int Id___iterator__ = 3;
   private static final int MAX_PROTOTYPE_ID = 3;
   private Object objectIterator;

   static void init(Context var0, ScriptableObject var1, boolean var2) {
      NativeIterator var3 = new NativeIterator();
      var3.exportAsJSClass(3, var1, var2);
      if (var0.getLanguageVersion() >= 200) {
         ES6Generator.init(var1, var2);
      } else {
         NativeGenerator.init(var1, var2);
      }

      NativeIterator.StopIteration var4 = new NativeIterator.StopIteration();
      var4.setPrototype(getObjectPrototype(var1));
      var4.setParentScope(var1);
      if (var2) {
         var4.sealObject();
      }

      ScriptableObject.defineProperty(var1, "StopIteration", var4, 2);
      var1.associateValue(ITERATOR_TAG, var4);
   }

   private NativeIterator() {
   }

   private NativeIterator(Object var1) {
      this.objectIterator = var1;
   }

   public static Object getStopIterationObject(Scriptable var0) {
      Scriptable var1 = ScriptableObject.getTopLevelScope(var0);
      return ScriptableObject.getTopScopeValue(var1, ITERATOR_TAG);
   }

   @Override
   public String getClassName() {
      return "Iterator";
   }

   @Override
   protected void initPrototypeId(int var1) {
      String var2;
      byte var3;
      switch (var1) {
         case 1:
            var3 = 2;
            var2 = "constructor";
            break;
         case 2:
            var3 = 0;
            var2 = "next";
            break;
         case 3:
            var3 = 1;
            var2 = "__iterator__";
            break;
         default:
            throw new IllegalArgumentException(String.valueOf(var1));
      }

      this.initPrototypeMethod(ITERATOR_TAG, var1, var2, var3);
   }

   @Override
   public Object execIdCall(IdFunctionObject var1, Context var2, Scriptable var3, Scriptable var4, Object[] var5) {
      if (!var1.hasTag(ITERATOR_TAG)) {
         return super.execIdCall(var1, var2, var3, var4, var5);
      }

      int var6 = var1.methodId();
      if (var6 == 1) {
         return jsConstructor(var2, var3, var4, var5);
      }

      NativeIterator var7 = ensureType(var4, NativeIterator.class, var1);
      switch (var6) {
         case 2:
            return var7.next(var2, var3);
         case 3:
            return var4;
         default:
            throw new IllegalArgumentException(String.valueOf(var6));
      }
   }

   private static Object jsConstructor(Context var0, Scriptable var1, Scriptable var2, Object[] var3) {
      if (var3.length != 0 && var3[0] != null && var3[0] != Undefined.instance) {
         Scriptable var9 = ScriptRuntime.toObject(var0, var1, var3[0]);
         boolean var5 = var3.length > 1 && ScriptRuntime.toBoolean(var3[1]);
         if (var2 != null) {
            Iterator var6 = getJavaIterator(var9);
            if (var6 != null) {
               var1 = ScriptableObject.getTopLevelScope(var1);
               return var0.getWrapFactory().wrap(var0, var1, new NativeIterator.WrappedJavaIterator(var6, var1), NativeIterator.WrappedJavaIterator.class);
            }

            Scriptable var7 = ScriptRuntime.toIterator(var0, var1, var9, var5);
            if (var7 != null) {
               return var7;
            }
         }

         Object var10 = ScriptRuntime.enumInit(var9, var0, var1, var5 ? 3 : 5);
         ScriptRuntime.setEnumNumbers(var10, true);
         NativeIterator var11 = new NativeIterator(var10);
         var11.setPrototype(ScriptableObject.getClassPrototype(var1, var11.getClassName()));
         var11.setParentScope(var1);
         return var11;
      } else {
         Object var4 = var3.length == 0 ? Undefined.instance : var3[0];
         throw ScriptRuntime.typeErrorById("msg.no.properties", ScriptRuntime.toString(var4));
      }
   }

   private Object next(Context var1, Scriptable var2) {
      Boolean var3 = ScriptRuntime.enumNext(this.objectIterator, var1);
      if (!var3) {
         throw new JavaScriptException(getStopIterationObject(var2), null, 0);
      } else {
         return ScriptRuntime.enumId(this.objectIterator, var1);
      }
   }

   private static Iterator<?> getJavaIterator(Object var0) {
      if (var0 instanceof Wrapper) {
         Object var1 = ((Wrapper)var0).unwrap();
         Iterator var2 = null;
         if (var1 instanceof Iterator) {
            var2 = (Iterator)var1;
         }

         if (var1 instanceof Iterable) {
            var2 = ((Iterable)var1).iterator();
         }

         return var2;
      } else {
         return null;
      }
   }

   @Override
   protected int findPrototypeId(String var1) {
      byte var2;
      switch (var1) {
         case "constructor":
            var2 = 1;
            break;
         case "next":
            var2 = 2;
            break;
         case "__iterator__":
            var2 = 3;
            break;
         default:
            var2 = 0;
      }

      return var2;
   }

   public static class StopIteration extends NativeObject {
      private static final long serialVersionUID = 2485151085722377663L;
      private Object value = Undefined.instance;

      public StopIteration() {
      }

      public StopIteration(Object var1) {
         this.value = var1;
      }

      public Object getValue() {
         return this.value;
      }

      @Override
      public String getClassName() {
         return "StopIteration";
      }

      @Override
      public boolean hasInstance(Scriptable var1) {
         return var1 instanceof NativeIterator.StopIteration;
      }
   }

   public static class WrappedJavaIterator {
      private Iterator<?> iterator;
      private Scriptable scope;

      WrappedJavaIterator(Iterator<?> var1, Scriptable var2) {
         this.iterator = var1;
         this.scope = var2;
      }

      public Object next() {
         if (!this.iterator.hasNext()) {
            throw new JavaScriptException(NativeIterator.getStopIterationObject(this.scope), null, 0);
         } else {
            return this.iterator.next();
         }
      }

      public Object __iterator__(boolean var1) {
         return this;
      }
   }
}
