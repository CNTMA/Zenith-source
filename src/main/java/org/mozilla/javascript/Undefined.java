package org.mozilla.javascript;

import java.io.Serializable;

public class Undefined implements Serializable {
   private static final long serialVersionUID = 9195680630202616767L;
   public static final Object instance = new Undefined();
   private static final int instanceHash = System.identityHashCode(instance);
   public static final Scriptable SCRIPTABLE_UNDEFINED = new Scriptable() {
      @Override
      public String getClassName() {
         return "undefined";
      }

      @Override
      public Object get(String var1, Scriptable var2) {
         return NOT_FOUND;
      }

      @Override
      public Object get(int var1, Scriptable var2) {
         return NOT_FOUND;
      }

      @Override
      public boolean has(String var1, Scriptable var2) {
         return false;
      }

      @Override
      public boolean has(int var1, Scriptable var2) {
         return false;
      }

      @Override
      public void put(String var1, Scriptable var2, Object var3) {
      }

      @Override
      public void put(int var1, Scriptable var2, Object var3) {
      }

      @Override
      public void delete(String var1) {
      }

      @Override
      public void delete(int var1) {
      }

      @Override
      public Scriptable getPrototype() {
         return null;
      }

      @Override
      public void setPrototype(Scriptable var1) {
      }

      @Override
      public Scriptable getParentScope() {
         return null;
      }

      @Override
      public void setParentScope(Scriptable var1) {
      }

      @Override
      public Object[] getIds() {
         return ScriptRuntime.emptyArgs;
      }

      @Override
      public Object getDefaultValue(Class<?> var1) {
         return var1 != null && var1 != ScriptRuntime.StringClass ? null : this.toString();
      }

      @Override
      public boolean hasInstance(Scriptable var1) {
         return false;
      }

      @Override
      public String toString() {
         return "undefined";
      }

      @Override
      public boolean equals(Object var1) {
         return Undefined.isUndefined(var1) || super.equals(var1);
      }

      @Override
      public int hashCode() {
         return Undefined.instanceHash;
      }
   };

   private Undefined() {
   }

   public Object readResolve() {
      return instance;
   }

   @Override
   public boolean equals(Object var1) {
      return isUndefined(var1) || super.equals(var1);
   }

   @Override
   public int hashCode() {
      return instanceHash;
   }

   public static boolean isUndefined(Object var0) {
      return instance == var0 || SCRIPTABLE_UNDEFINED == var0;
   }
}
