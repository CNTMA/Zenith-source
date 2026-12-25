package org.apache.bcel.generic;

public class IFEQ extends IfInstruction {
   IFEQ() {
   }

   public IFEQ(InstructionHandle var1) {
      super((short)153, var1);
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitStackConsumer(this);
      var1.visitBranchInstruction(this);
      var1.visitIfInstruction(this);
      var1.visitIFEQ(this);
   }

   @Override
   public IfInstruction negate() {
      return new IFNE(super.getTarget());
   }
}
