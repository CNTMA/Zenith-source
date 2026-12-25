package org.mozilla.javascript;

public class LazyLoadSlot extends Slot {
   LazyLoadSlot(Slot var1) {
      super(var1);
   }

   @Override
   public Object getValue(Scriptable var1) {
      Object var2 = this.value;
      if (var2 instanceof LazilyLoadedCtor) {
         LazilyLoadedCtor var3 = (LazilyLoadedCtor)var2;

         try {
            var3.init();
         } finally {
            this.value = var3.getValue();
         }
      }

      return var2;
   }
}
