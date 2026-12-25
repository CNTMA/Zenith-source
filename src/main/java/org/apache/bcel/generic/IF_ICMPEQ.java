package org.apache.bcel.generic;

public class IF_ICMPEQ extends IfInstruction {
   IF_ICMPEQ() {
   }

   public IF_ICMPEQ(InstructionHandle var1) {
      super((short)159, var1);
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitStackConsumer(this);
      var1.visitBranchInstruction(this);
      var1.visitIfInstruction(this);
      var1.visitIF_ICMPEQ(this);
   }

   @Override
   public IfInstruction negate() {
      return new IF_ICMPNE(super.getTarget());
   }
}
