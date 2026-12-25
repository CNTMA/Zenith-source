package org.apache.bcel.generic;

public class IF_ACMPNE extends IfInstruction {
   IF_ACMPNE() {
   }

   public IF_ACMPNE(InstructionHandle var1) {
      super((short)166, var1);
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitStackConsumer(this);
      var1.visitBranchInstruction(this);
      var1.visitIfInstruction(this);
      var1.visitIF_ACMPNE(this);
   }

   @Override
   public IfInstruction negate() {
      return new IF_ACMPEQ(super.getTarget());
   }
}
