package org.apache.bcel.generic;

public class IFNE extends IfInstruction {
   IFNE() {
   }

   public IFNE(InstructionHandle var1) {
      super((short)154, var1);
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitStackConsumer(this);
      var1.visitBranchInstruction(this);
      var1.visitIfInstruction(this);
      var1.visitIFNE(this);
   }

   @Override
   public IfInstruction negate() {
      return new IFEQ(super.getTarget());
   }
}
