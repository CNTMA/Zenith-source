package org.apache.bcel.verifier.structurals;

import java.util.ArrayList;
import org.apache.bcel.generic.ObjectType;
import org.apache.bcel.generic.ReferenceType;
import org.apache.bcel.generic.Type;
import org.apache.bcel.verifier.exc.AssertionViolatedException;
import org.apache.bcel.verifier.exc.StructuralCodeConstraintException;

public class OperandStack implements Cloneable {
   private ArrayList<Type> stack = new ArrayList<>();
   private final int maxStack;

   public OperandStack(int var1) {
      this.maxStack = var1;
   }

   public OperandStack(int var1, ObjectType var2) {
      this.maxStack = var1;
      this.push(var2);
   }

   public void clear() {
      this.stack = new ArrayList<>();
   }

   @Override
   public Object clone() {
      OperandStack var1 = new OperandStack(this.maxStack);
      ArrayList var2 = (ArrayList)this.stack.clone();
      var1.stack = var2;
      return var1;
   }

   @Override
   public boolean equals(Object var1) {
      if (!(var1 instanceof OperandStack)) {
         return false;
      }

      OperandStack var2 = (OperandStack)var1;
      return this.stack.equals(var2.stack);
   }

   public OperandStack getClone() {
      return (OperandStack)this.clone();
   }

   @Override
   public int hashCode() {
      return this.stack.hashCode();
   }

   public void initializeObject(UninitializedObjectType var1) {
      for (int var2 = 0; var2 < this.stack.size(); var2++) {
         if (this.stack.get(var2) == var1) {
            this.stack.set(var2, var1.getInitialized());
         }
      }
   }

   public boolean isEmpty() {
      return this.stack.isEmpty();
   }

   public int maxStack() {
      return this.maxStack;
   }

   public void merge(OperandStack var1) {
      try {
         if (this.slotsUsed() == var1.slotsUsed() && this.size() == var1.size()) {
            for (int var2 = 0; var2 < this.size(); var2++) {
               if (!(this.stack.get(var2) instanceof UninitializedObjectType) && var1.stack.get(var2) instanceof UninitializedObjectType) {
                  throw new StructuralCodeConstraintException("Backwards branch with an uninitialized object on the stack detected.");
               }

               if (!this.stack.get(var2).equals(var1.stack.get(var2))
                  && this.stack.get(var2) instanceof UninitializedObjectType
                  && !(var1.stack.get(var2) instanceof UninitializedObjectType)) {
                  throw new StructuralCodeConstraintException("Backwards branch with an uninitialized object on the stack detected.");
               }

               if (this.stack.get(var2) instanceof UninitializedObjectType && !(var1.stack.get(var2) instanceof UninitializedObjectType)) {
                  this.stack.set(var2, ((UninitializedObjectType)this.stack.get(var2)).getInitialized());
               }

               if (!this.stack.get(var2).equals(var1.stack.get(var2))) {
                  if (!(this.stack.get(var2) instanceof ReferenceType) || !(var1.stack.get(var2) instanceof ReferenceType)) {
                     throw new StructuralCodeConstraintException("Cannot merge stacks of different types:\nStack A:\n" + this + "\nStack B:\n" + var1);
                  }

                  this.stack.set(var2, ((ReferenceType)this.stack.get(var2)).getFirstCommonSuperclass((ReferenceType)var1.stack.get(var2)));
               }
            }
         } else {
            throw new StructuralCodeConstraintException("Cannot merge stacks of different size:\nOperandStack A:\n" + this + "\nOperandStack B:\n" + var1);
         }
      } catch (ClassNotFoundException var3) {
         throw new AssertionViolatedException("Missing class: " + var3, var3);
      }
   }

   public Type peek() {
      return this.peek(0);
   }

   public Type peek(int var1) {
      return this.stack.get(this.size() - var1 - 1);
   }

   public Type pop() {
      return this.stack.remove(this.size() - 1);
   }

   public Type pop(int var1) {
      for (int var2 = 0; var2 < var1; var2++) {
         this.pop();
      }

      return null;
   }

   public void push(Type var1) {
      if (var1 == null) {
         throw new AssertionViolatedException("Cannot push NULL onto OperandStack.");
      }

      if (var1 != Type.BOOLEAN && var1 != Type.CHAR && var1 != Type.BYTE && var1 != Type.SHORT) {
         if (this.slotsUsed() >= this.maxStack) {
            throw new AssertionViolatedException("OperandStack too small, should have thrown proper Exception elsewhere. Stack: " + this);
         }

         this.stack.add(var1);
      } else {
         throw new AssertionViolatedException("The OperandStack does not know about '" + var1 + "'; use Type.INT instead.");
      }
   }

   public int size() {
      return this.stack.size();
   }

   public int slotsUsed() {
      int var1 = 0;

      for (int var2 = 0; var2 < this.stack.size(); var2++) {
         var1 += this.peek(var2).getSize();
      }

      return var1;
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("Slots used: ");
      var1.append(this.slotsUsed());
      var1.append(" MaxStack: ");
      var1.append(this.maxStack);
      var1.append(".\n");

      for (int var2 = 0; var2 < this.size(); var2++) {
         var1.append(this.peek(var2));
         var1.append(" (Size: ");
         var1.append(String.valueOf(this.peek(var2).getSize()));
         var1.append(")\n");
      }

      return var1.toString();
   }
}
