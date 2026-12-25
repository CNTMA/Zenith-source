package org.apache.bcel.generic;

public class IF_ICMPLT extends IfInstruction {
   IF_ICMPLT() {
   }

   public IF_ICMPLT(InstructionHandle var1) {
      super((short)161, var1);
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitStackConsumer(this);
      var1.visitBranchInstruction(this);
      var1.visitIfInstruction(this);
      var1.visitIF_ICMPLT(this);
   }

   @Override
   public IfInstruction negate() {
      return new IF_ICMPGE(super.getTarget());
   }
}
