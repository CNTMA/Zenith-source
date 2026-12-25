package org.apache.bcel.generic;

public class ReturnaddressType extends Type {
   public static final ReturnaddressType NO_TARGET = new ReturnaddressType();
   private InstructionHandle returnTarget;

   private ReturnaddressType() {
      super((byte)16, "<return address>");
   }

   public ReturnaddressType(InstructionHandle var1) {
      super((byte)16, "<return address targeting " + var1 + ">");
      this.returnTarget = var1;
   }

   @Override
   public boolean equals(Object var1) {
      if (!(var1 instanceof ReturnaddressType)) {
         return false;
      }

      ReturnaddressType var2 = (ReturnaddressType)var1;
      return this.returnTarget != null && var2.returnTarget != null ? var2.returnTarget.equals(this.returnTarget) : var2.returnTarget == this.returnTarget;
   }

   public InstructionHandle getTarget() {
      return this.returnTarget;
   }

   @Override
   public int hashCode() {
      return this.returnTarget == null ? 0 : this.returnTarget.hashCode();
   }
}
