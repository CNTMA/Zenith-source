package org.mozilla.javascript;

import java.math.BigInteger;
import java.util.List;
import java.util.Map;

public class WrapFactory {
   private boolean javaPrimitiveWrap = true;

   public Object wrap(Context var1, Scriptable var2, Object var3, Class<?> var4) {
      if (var3 == null || var3 == Undefined.instance || var3 instanceof Scriptable) {
         return var3;
      }

      if (var4 != null && var4.isPrimitive()) {
         if (var4 == void.class) {
            return Undefined.instance;
         } else {
            return var4 == char.class ? Integer.valueOf((Character)var3) : var3;
         }
      } else {
         if (!this.isJavaPrimitiveWrap()) {
            if (var3 instanceof String
               || var3 instanceof Boolean
               || var3 instanceof Integer
               || var3 instanceof Short
               || var3 instanceof Long
               || var3 instanceof Float
               || var3 instanceof Double
               || var3 instanceof BigInteger) {
               return var3;
            }

            if (var3 instanceof Character) {
               return String.valueOf(((Character)var3).charValue());
            }
         }

         Class var5 = var3.getClass();
         return var5.isArray() ? NativeJavaArray.wrap(var2, var3) : this.wrapAsJavaObject(var1, var2, var3, var4);
      }
   }

   public Scriptable wrapNewObject(Context var1, Scriptable var2, Object var3) {
      if (var3 instanceof Scriptable) {
         return (Scriptable)var3;
      }

      Class var4 = var3.getClass();
      return var4.isArray() ? NativeJavaArray.wrap(var2, var3) : this.wrapAsJavaObject(var1, var2, var3, null);
   }

   public Scriptable wrapAsJavaObject(Context var1, Scriptable var2, Object var3, Class<?> var4) {
      if (List.class.isAssignableFrom(var3.getClass())) {
         return new NativeJavaList(var2, var3);
      } else {
         return Map.class.isAssignableFrom(var3.getClass()) ? new NativeJavaMap(var2, var3) : new NativeJavaObject(var2, var3, var4);
      }
   }

   public Scriptable wrapJavaClass(Context var1, Scriptable var2, Class<?> var3) {
      return new NativeJavaClass(var2, var3);
   }

   public final boolean isJavaPrimitiveWrap() {
      return this.javaPrimitiveWrap;
   }

   public final void setJavaPrimitiveWrap(boolean var1) {
      Context var2 = Context.getCurrentContext();
      if (var2 != null && var2.isSealed()) {
         Context.onSealedMutation();
      }

      this.javaPrimitiveWrap = var1;
   }
}
