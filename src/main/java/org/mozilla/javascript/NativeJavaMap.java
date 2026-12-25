package org.mozilla.javascript;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;

public class NativeJavaMap extends NativeJavaObject {
   private static final long serialVersionUID = -3786257752907047381L;
   private Map<Object, Object> map;
   private static Callable symbol_iterator = (var0, var1, var2, var3) -> {
      if (!(var2 instanceof NativeJavaMap)) {
         throw ScriptRuntime.typeErrorById("msg.incompat.call", SymbolKey.ITERATOR);
      } else {
         return new NativeJavaMap.NativeJavaMapIterator(var1, ((NativeJavaMap)var2).map);
      }
   };

   static void init(ScriptableObject var0, boolean var1) {
      NativeJavaMap.NativeJavaMapIterator.init(var0, var1);
   }

   public NativeJavaMap(Scriptable var1, Object var2) {
      super(var1, var2, var2.getClass());
      assert var2 instanceof Map;
      this.map = (Map<Object, Object>)var2;
   }

   @Override
   public String getClassName() {
      return "JavaMap";
   }

   @Override
   public boolean has(String var1, Scriptable var2) {
      Context var3 = Context.getCurrentContext();
      return var3 != null && var3.hasFeature(21) && this.map.containsKey(var1) ? true : super.has(var1, var2);
   }

   @Override
   public boolean has(int var1, Scriptable var2) {
      Context var3 = Context.getCurrentContext();
      return var3 != null && var3.hasFeature(21) && this.map.containsKey(var1) ? true : super.has(var1, var2);
   }

   @Override
   public boolean has(Symbol var1, Scriptable var2) {
      return SymbolKey.ITERATOR.equals(var1);
   }

   @Override
   public Object get(String var1, Scriptable var2) {
      Context var3 = Context.getCurrentContext();
      if (var3 != null && var3.hasFeature(21) && this.map.containsKey(var1)) {
         Object var4 = this.map.get(var1);
         return var3.getWrapFactory().wrap(var3, this, var4, var4 == null ? null : var4.getClass());
      } else {
         return super.get(var1, var2);
      }
   }

   @Override
   public Object get(int var1, Scriptable var2) {
      Context var3 = Context.getCurrentContext();
      if (var3 != null && var3.hasFeature(21) && this.map.containsKey(var1)) {
         Object var4 = this.map.get(var1);
         return var3.getWrapFactory().wrap(var3, this, var4, var4 == null ? null : var4.getClass());
      } else {
         return super.get(var1, var2);
      }
   }

   @Override
   public Object get(Symbol var1, Scriptable var2) {
      return SymbolKey.ITERATOR.equals(var1) ? symbol_iterator : super.get(var1, var2);
   }

   @Override
   public void put(String var1, Scriptable var2, Object var3) {
      Context var4 = Context.getCurrentContext();
      if (var4 != null && var4.hasFeature(21)) {
         this.map.put(var1, Context.jsToJava(var3, Object.class));
      } else {
         super.put(var1, var2, var3);
      }
   }

   @Override
   public void put(int var1, Scriptable var2, Object var3) {
      Context var4 = Context.getContext();
      if (var4 != null && var4.hasFeature(21)) {
         this.map.put(var1, Context.jsToJava(var3, Object.class));
      } else {
         super.put(var1, var2, var3);
      }
   }

   @Override
   public Object[] getIds() {
      Context var1 = Context.getCurrentContext();
      if (var1 != null && var1.hasFeature(21)) {
         ArrayList var2 = new ArrayList(this.map.size());

         for (Object var4 : this.map.keySet()) {
            if (var4 instanceof Integer) {
               var2.add(var4);
            } else {
               var2.add(ScriptRuntime.toString(var4));
            }
         }

         return var2.toArray();
      } else {
         return super.getIds();
      }
   }

   @Override
   public boolean equals(Object var1) {
      return super.equals(var1);
   }

   @Override
   public int hashCode() {
      return super.hashCode();
   }

   private static final class NativeJavaMapIterator extends ES6Iterator {
      private static final long serialVersionUID = 1L;
      private static final String ITERATOR_TAG = "JavaMapIterator";
      private Iterator<Entry<Object, Object>> iterator;

      static void init(ScriptableObject var0, boolean var1) {
         ES6Iterator.init(var0, var1, new NativeJavaMap.NativeJavaMapIterator(), "JavaMapIterator");
      }

      private NativeJavaMapIterator() {
      }

      NativeJavaMapIterator(Scriptable var1, Map<Object, Object> var2) {
         super(var1, "JavaMapIterator");
         this.iterator = var2.entrySet().iterator();
      }

      @Override
      public String getClassName() {
         return "Java Map Iterator";
      }

      @Override
      protected boolean isDone(Context var1, Scriptable var2) {
         return !this.iterator.hasNext();
      }

      @Override
      protected Object nextValue(Context var1, Scriptable var2) {
         if (!this.iterator.hasNext()) {
            return var1.newArray(var2, new Object[]{Undefined.instance, Undefined.instance});
         }

         Entry var3 = this.iterator.next();
         Object var4 = var3.getKey();
         Object var5 = var3.getValue();
         WrapFactory var6 = var1.getWrapFactory();
         var4 = var6.wrap(var1, this, var4, var4 == null ? null : var4.getClass());
         var5 = var6.wrap(var1, this, var5, var5 == null ? null : var5.getClass());
         return var1.newArray(var2, new Object[]{var4, var5});
      }

      @Override
      protected String getTag() {
         return "JavaMapIterator";
      }
   }
}
