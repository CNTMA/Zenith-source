package org.apache.bcel.generic;

public class IFNONNULL extends IfInstruction {
   IFNONNULL() {
   }

   public IFNONNULL(InstructionHandle var1) {
      super((short)199, var1);
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitStackConsumer(this);
      var1.visitBranchInstruction(this);
      var1.visitIfInstruction(this);
      var1.visitIFNONNULL(this);
   }

   @Override
   public IfInstruction negate() {
      return new IFNULL(super.getTarget());
   }
}
