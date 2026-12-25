package org.apache.bcel.generic;

public class IF_ACMPEQ extends IfInstruction {
   IF_ACMPEQ() {
   }

   public IF_ACMPEQ(InstructionHandle var1) {
      super((short)165, var1);
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitStackConsumer(this);
      var1.visitBranchInstruction(this);
      var1.visitIfInstruction(this);
      var1.visitIF_ACMPEQ(this);
   }

   @Override
   public IfInstruction negate() {
      return new IF_ACMPNE(super.getTarget());
   }
}
