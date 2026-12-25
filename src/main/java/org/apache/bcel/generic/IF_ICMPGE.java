package org.apache.bcel.generic;

public class IF_ICMPGE extends IfInstruction {
   IF_ICMPGE() {
   }

   public IF_ICMPGE(InstructionHandle var1) {
      super((short)162, var1);
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitStackConsumer(this);
      var1.visitBranchInstruction(this);
      var1.visitIfInstruction(this);
      var1.visitIF_ICMPGE(this);
   }

   @Override
   public IfInstruction negate() {
      return new IF_ICMPLT(super.getTarget());
   }
}
