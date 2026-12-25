package org.apache.bcel.generic;

public class IFGT extends IfInstruction {
   IFGT() {
   }

   public IFGT(InstructionHandle var1) {
      super((short)157, var1);
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitStackConsumer(this);
      var1.visitBranchInstruction(this);
      var1.visitIfInstruction(this);
      var1.visitIFGT(this);
   }

   @Override
   public IfInstruction negate() {
      return new IFLE(super.getTarget());
   }
}
