package org.apache.bcel.generic;

public class IF_ICMPNE extends IfInstruction {
   IF_ICMPNE() {
   }

   public IF_ICMPNE(InstructionHandle var1) {
      super((short)160, var1);
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitStackConsumer(this);
      var1.visitBranchInstruction(this);
      var1.visitIfInstruction(this);
      var1.visitIF_ICMPNE(this);
   }

   @Override
   public IfInstruction negate() {
      return new IF_ICMPEQ(super.getTarget());
   }
}
