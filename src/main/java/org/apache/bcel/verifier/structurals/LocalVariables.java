package org.apache.bcel.verifier.structurals;

import java.util.Arrays;
import org.apache.bcel.generic.ReferenceType;
import org.apache.bcel.generic.Type;
import org.apache.bcel.verifier.exc.AssertionViolatedException;
import org.apache.bcel.verifier.exc.StructuralCodeConstraintException;

public class LocalVariables implements Cloneable {
   private final Type[] locals;

   public LocalVariables(int var1) {
      this.locals = new Type[var1];
      Arrays.fill(this.locals, Type.UNKNOWN);
   }

   @Override
   public Object clone() {
      LocalVariables var1 = new LocalVariables(this.locals.length);
      System.arraycopy(this.locals, 0, var1.locals, 0, this.locals.length);
      return var1;
   }

   @Override
   public boolean equals(Object var1) {
      if (!(var1 instanceof LocalVariables)) {
         return false;
      }

      LocalVariables var2 = (LocalVariables)var1;
      if (this.locals.length != var2.locals.length) {
         return false;
      }

      for (int var3 = 0; var3 < this.locals.length; var3++) {
         if (!this.locals[var3].equals(var2.locals[var3])) {
            return false;
         }
      }

      return true;
   }

   public Type get(int var1) {
      return this.locals[var1];
   }

   public LocalVariables getClone() {
      return (LocalVariables)this.clone();
   }

   @Override
   public int hashCode() {
      return this.locals.length;
   }

   public void initializeObject(UninitializedObjectType var1) {
      for (int var2 = 0; var2 < this.locals.length; var2++) {
         if (this.locals[var2] == var1) {
            this.locals[var2] = var1.getInitialized();
         }
      }
   }

   public int maxLocals() {
      return this.locals.length;
   }

   public void merge(LocalVariables var1) {
      if (this.locals.length != var1.locals.length) {
         throw new AssertionViolatedException("Merging LocalVariables of different size?!? From different methods or what?!?");
      }

      for (int var2 = 0; var2 < this.locals.length; var2++) {
         this.merge(var1, var2);
      }
   }

   private void merge(LocalVariables var1, int var2) {
      try {
         if (!(this.locals[var2] instanceof UninitializedObjectType) && var1.locals[var2] instanceof UninitializedObjectType) {
            throw new StructuralCodeConstraintException("Backwards branch with an uninitialized object in the local variables detected.");
         }

         if (!this.locals[var2].equals(var1.locals[var2])
            && this.locals[var2] instanceof UninitializedObjectType
            && var1.locals[var2] instanceof UninitializedObjectType) {
            throw new StructuralCodeConstraintException("Backwards branch with an uninitialized object in the local variables detected.");
         }

         if (this.locals[var2] instanceof UninitializedObjectType && !(var1.locals[var2] instanceof UninitializedObjectType)) {
            this.locals[var2] = ((UninitializedObjectType)this.locals[var2]).getInitialized();
         }

         if (this.locals[var2] instanceof ReferenceType && var1.locals[var2] instanceof ReferenceType) {
            if (!this.locals[var2].equals(var1.locals[var2])) {
               ReferenceType var3 = ((ReferenceType)this.locals[var2]).getFirstCommonSuperclass((ReferenceType)var1.locals[var2]);
               if (var3 == null) {
                  throw new AssertionViolatedException("Could not load all the super classes of '" + this.locals[var2] + "' and '" + var1.locals[var2] + "'.");
               }

               this.locals[var2] = var3;
            }
         } else if (!this.locals[var2].equals(var1.locals[var2])) {
            this.locals[var2] = Type.UNKNOWN;
         }
      } catch (ClassNotFoundException var4) {
         throw new AssertionViolatedException("Missing class: " + var4, var4);
      }
   }

   public void set(int var1, Type var2) {
      if (var2 != Type.BYTE && var2 != Type.SHORT && var2 != Type.BOOLEAN && var2 != Type.CHAR) {
         this.locals[var1] = var2;
      } else {
         throw new AssertionViolatedException("LocalVariables do not know about '" + var2 + "'. Use Type.INT instead.");
      }
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();

      for (int var2 = 0; var2 < this.locals.length; var2++) {
         var1.append(Integer.toString(var2));
         var1.append(": ");
         var1.append(this.locals[var2]);
         var1.append("\n");
      }

      return var1.toString();
   }
}
