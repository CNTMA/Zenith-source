package org.mozilla.javascript;

import java.lang.reflect.Array;
import java.util.Objects;

public class NativeJavaArray extends NativeJavaObject implements SymbolScriptable {
   private static final long serialVersionUID = -924022554283675333L;
   Object array;
   int length;
   Class<?> cls;

   @Override
   public String getClassName() {
      return "JavaArray";
   }

   public static NativeJavaArray wrap(Scriptable var0, Object var1) {
      return new NativeJavaArray(var0, var1);
   }

   @Override
   public Object unwrap() {
      return this.array;
   }

   public NativeJavaArray(Scriptable var1, Object var2) {
      super(var1, null, ScriptRuntime.ObjectClass);
      Class var3 = var2.getClass();
      if (!var3.isArray()) {
         throw new RuntimeException("Array expected");
      }

      this.array = var2;
      this.length = Array.getLength(var2);
      this.cls = var3.getComponentType();
   }

   @Override
   public boolean has(String var1, Scriptable var2) {
      return var1.equals("length") || super.has(var1, var2);
   }

   @Override
   public boolean has(int var1, Scriptable var2) {
      return 0 <= var1 && var1 < this.length;
   }

   @Override
   public boolean has(Symbol var1, Scriptable var2) {
      return SymbolKey.IS_CONCAT_SPREADABLE.equals(var1);
   }

   @Override
   public Object get(String var1, Scriptable var2) {
      if (var1.equals("length")) {
         return this.length;
      } else {
         Object var3 = super.get(var1, var2);
         if (var3 == NOT_FOUND && !ScriptableObject.hasProperty(this.getPrototype(), var1)) {
            throw Context.reportRuntimeErrorById("msg.java.member.not.found", this.array.getClass().getName(), var1);
         } else {
            return var3;
         }
      }
   }

   @Override
   public Object get(int var1, Scriptable var2) {
      if (0 <= var1 && var1 < this.length) {
         Context var3 = Context.getContext();
         Object var4 = Array.get(this.array, var1);
         return var3.getWrapFactory().wrap(var3, this, var4, this.cls);
      } else {
         return Undefined.instance;
      }
   }

   @Override
   public Object get(Symbol var1, Scriptable var2) {
      return SymbolKey.IS_CONCAT_SPREADABLE.equals(var1) ? Boolean.TRUE : Scriptable.NOT_FOUND;
   }

   @Override
   public void put(String var1, Scriptable var2, Object var3) {
      if (!var1.equals("length")) {
         throw Context.reportRuntimeErrorById("msg.java.array.member.not.found", var1);
      }
   }

   @Override
   public void put(int var1, Scriptable var2, Object var3) {
      if (0 <= var1 && var1 < this.length) {
         Array.set(this.array, var1, Context.jsToJava(var3, this.cls));
      } else {
         throw Context.reportRuntimeErrorById("msg.java.array.index.out.of.bounds", String.valueOf(var1), String.valueOf(this.length - 1));
      }
   }

   @Override
   public void delete(Symbol var1) {
   }

   @Override
   public Object getDefaultValue(Class<?> var1) {
      if (var1 == null || var1 == ScriptRuntime.StringClass) {
         return this.array.toString();
      } else if (var1 == ScriptRuntime.BooleanClass) {
         return Boolean.TRUE;
      } else {
         return var1 == ScriptRuntime.NumberClass ? ScriptRuntime.NaNobj : this;
      }
   }

   @Override
   public Object[] getIds() {
      Object[] var1 = new Object[this.length];
      int var2 = this.length;

      while (--var2 >= 0) {
         var1[var2] = var2;
      }

      return var1;
   }

   @Override
   public boolean hasInstance(Scriptable var1) {
      if (!(var1 instanceof Wrapper)) {
         return false;
      }

      Object var2 = ((Wrapper)var1).unwrap();
      return this.cls.isInstance(var2);
   }

   @Override
   public Scriptable getPrototype() {
      if (this.prototype == null) {
         this.prototype = ScriptableObject.getArrayPrototype(this.getParentScope());
      }

      return this.prototype;
   }

   @Override
   public boolean equals(Object var1) {
      return var1 instanceof NativeJavaArray && Objects.equals(((NativeJavaArray)var1).array, this.array);
   }

   @Override
   public int hashCode() {
      return this.array == null ? 0 : this.array.hashCode();
   }
}
