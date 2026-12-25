package org.mozilla.javascript;

import java.util.function.Consumer;
import java.util.function.Supplier;

public class LambdaSlot extends Slot {
   private static final long serialVersionUID = -3046681698806493052L;
   transient Supplier<Object> getter;
   transient Consumer<Object> setter;

   LambdaSlot(Slot var1) {
      super(var1);
   }

   @Override
   boolean isValueSlot() {
      return false;
   }

   @Override
   boolean isSetterSlot() {
      return false;
   }

   @Override
   ScriptableObject getPropertyDescriptor(Context var1, Scriptable var2) {
      ScriptableObject var3 = (ScriptableObject)var1.newObject(var2);
      if (this.getter != null) {
         var3.defineProperty("value", this.getter.get(), 0);
      } else {
         var3.defineProperty("value", this.value, 0);
      }

      var3.setCommonDescriptorProperties(this.getAttributes(), true);
      return var3;
   }

   @Override
   public boolean setValue(Object var1, Scriptable var2, Scriptable var3, boolean var4) {
      if (this.setter != null) {
         if (var2 == var3) {
            this.setter.accept(var1);
            return true;
         } else {
            return false;
         }
      } else {
         return super.setValue(var1, var2, var3, var4);
      }
   }

   @Override
   public Object getValue(Scriptable var1) {
      return this.getter != null ? this.getter.get() : super.getValue(var1);
   }
}
