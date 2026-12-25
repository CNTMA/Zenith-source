package org.apache.bcel.generic;

public class IF_ICMPGT extends IfInstruction {
   IF_ICMPGT() {
   }

   public IF_ICMPGT(InstructionHandle var1) {
      super((short)163, var1);
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitStackConsumer(this);
      var1.visitBranchInstruction(this);
      var1.visitIfInstruction(this);
      var1.visitIF_ICMPGT(this);
   }

   @Override
   public IfInstruction negate() {
      return new IF_ICMPLE(super.getTarget());
   }
}
