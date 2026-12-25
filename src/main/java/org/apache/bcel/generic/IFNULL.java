package org.apache.bcel.generic;

public class IFNULL extends IfInstruction {
   IFNULL() {
   }

   public IFNULL(InstructionHandle var1) {
      super((short)198, var1);
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitStackConsumer(this);
      var1.visitBranchInstruction(this);
      var1.visitIfInstruction(this);
      var1.visitIFNULL(this);
   }

   @Override
   public IfInstruction negate() {
      return new IFNONNULL(super.getTarget());
   }
}
