package org.mozilla.javascript;

import java.util.Arrays;

class ResolvedOverload {
   final Class<?>[] types;
   final int index;

   ResolvedOverload(Object[] var1, int var2) {
      this.index = var2;
      this.types = new Class[var1.length];
      int var3 = 0;

      for (int var4 = var1.length; var3 < var4; var3++) {
         Object var5 = var1[var3];
         if (var5 instanceof Wrapper) {
            var5 = ((Wrapper)var5).unwrap();
         }

         this.types[var3] = var5 == null ? null : var5.getClass();
      }
   }

   boolean matches(Object[] var1) {
      if (var1.length != this.types.length) {
         return false;
      }

      int var2 = 0;

      for (int var3 = var1.length; var2 < var3; var2++) {
         Object var4 = var1[var2];
         if (var4 instanceof Wrapper) {
            var4 = ((Wrapper)var4).unwrap();
         }

         if (var4 == null) {
            if (this.types[var2] != null) {
               return false;
            }
         } else if (var4.getClass() != this.types[var2]) {
            return false;
         }
      }

      return true;
   }

   @Override
   public boolean equals(Object var1) {
      if (!(var1 instanceof ResolvedOverload)) {
         return false;
      }

      ResolvedOverload var2 = (ResolvedOverload)var1;
      return Arrays.equals(this.types, var2.types) && this.index == var2.index;
   }

   @Override
   public int hashCode() {
      return Arrays.hashCode(this.types);
   }
}
