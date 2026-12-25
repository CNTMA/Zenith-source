package org.apache.bcel.generic;

public class IF_ICMPLE extends IfInstruction {
   IF_ICMPLE() {
   }

   public IF_ICMPLE(InstructionHandle var1) {
      super((short)164, var1);
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitStackConsumer(this);
      var1.visitBranchInstruction(this);
      var1.visitIfInstruction(this);
      var1.visitIF_ICMPLE(this);
   }

   @Override
   public IfInstruction negate() {
      return new IF_ICMPGT(super.getTarget());
   }
}
