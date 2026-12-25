package org.apache.bcel.generic;

public abstract class JsrInstruction extends BranchInstruction implements StackProducer, TypedInstruction, UnconditionalBranch {
   JsrInstruction() {
   }

   JsrInstruction(short var1, InstructionHandle var2) {
      super(var1, var2);
   }

   @Override
   public Type getType(ConstantPoolGen var1) {
      return new ReturnaddressType(this.physicalSuccessor());
   }

   public InstructionHandle physicalSuccessor() {
      InstructionHandle var1 = super.getTarget();

      while (var1.getPrev() != null) {
         var1 = var1.getPrev();
      }

      while (var1.getInstruction() != this) {
         var1 = var1.getNext();
      }

      InstructionHandle var2 = var1;

      while (var1 != null) {
         var1 = var1.getNext();
         if (var1 != null && var1.getInstruction() == this) {
            throw new IllegalStateException("physicalSuccessor() called on a shared JsrInstruction.");
         }
      }

      return var2.getNext();
   }
}
