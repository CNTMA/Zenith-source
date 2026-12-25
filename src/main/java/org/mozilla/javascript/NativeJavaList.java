package org.mozilla.javascript;

import java.util.ArrayList;
import java.util.List;

public class NativeJavaList extends NativeJavaObject {
   private static final long serialVersionUID = 660285467829047519L;
   private List<Object> list;

   public NativeJavaList(Scriptable var1, Object var2) {
      super(var1, var2, var2.getClass());
      assert var2 instanceof List;
      this.list = (List<Object>)var2;
   }

   @Override
   public String getClassName() {
      return "JavaList";
   }

   @Override
   public boolean has(String var1, Scriptable var2) {
      return var1.equals("length") ? true : super.has(var1, var2);
   }

   @Override
   public boolean has(int var1, Scriptable var2) {
      return this.isWithValidIndex(var1) ? true : super.has(var1, var2);
   }

   @Override
   public void delete(int var1) {
      if (this.isWithValidIndex(var1)) {
         this.list.set(var1, null);
      }
   }

   @Override
   public boolean has(Symbol var1, Scriptable var2) {
      return SymbolKey.IS_CONCAT_SPREADABLE.equals(var1) ? true : super.has(var1, var2);
   }

   @Override
   public Object get(String var1, Scriptable var2) {
      return "length".equals(var1) ? this.list.size() : super.get(var1, var2);
   }

   @Override
   public Object get(int var1, Scriptable var2) {
      if (this.isWithValidIndex(var1)) {
         Context var3 = Context.getCurrentContext();
         Object var4 = this.list.get(var1);
         return var3 != null ? var3.getWrapFactory().wrap(var3, this, var4, var4 == null ? null : var4.getClass()) : var4;
      } else {
         return Undefined.instance;
      }
   }

   @Override
   public Object get(Symbol var1, Scriptable var2) {
      return SymbolKey.IS_CONCAT_SPREADABLE.equals(var1) ? Boolean.TRUE : super.get(var1, var2);
   }

   @Override
   public void put(int var1, Scriptable var2, Object var3) {
      if (var1 >= 0) {
         Object var4 = Context.jsToJava(var3, Object.class);
         if (var1 == this.list.size()) {
            this.list.add(var4);
         } else {
            this.ensureCapacity(var1 + 1);
            this.list.set(var1, var4);
         }
      } else {
         super.put(var1, var2, var3);
      }
   }

   @Override
   public void put(String var1, Scriptable var2, Object var3) {
      if (this.list != null && "length".equals(var1)) {
         this.setLength(var3);
      } else {
         super.put(var1, var2, var3);
      }
   }

   private void ensureCapacity(int var1) {
      if (var1 > this.list.size()) {
         if (this.list instanceof ArrayList) {
            ((ArrayList)this.list).ensureCapacity(var1);
         }

         while (var1 > this.list.size()) {
            this.list.add(null);
         }
      }
   }

   private void setLength(Object var1) {
      double var2 = ScriptRuntime.toNumber(var1);
      long var4 = ScriptRuntime.toUint32(var2);
      if (var4 == var2 && var4 <= 2147483647L) {
         if (var4 < this.list.size()) {
            this.list.subList((int)var4, this.list.size()).clear();
         } else {
            this.ensureCapacity((int)var4);
         }
      } else {
         String var6 = ScriptRuntime.getMessageById("msg.arraylength.bad");
         throw ScriptRuntime.rangeError(var6);
      }
   }

   @Override
   public Object[] getIds() {
      List var1 = (List)this.javaObject;
      Object[] var2 = new Object[var1.size()];
      int var3 = var1.size();

      while (--var3 >= 0) {
         var2[var3] = var3;
      }

      return var2;
   }

   private boolean isWithValidIndex(int var1) {
      return var1 >= 0 && var1 < this.list.size();
   }

   @Override
   public boolean equals(Object var1) {
      return super.equals(var1);
   }

   @Override
   public int hashCode() {
      return super.hashCode();
   }
}
