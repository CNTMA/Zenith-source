package org.apache.bcel.generic;

public class IFGE extends IfInstruction {
   IFGE() {
   }

   public IFGE(InstructionHandle var1) {
      super((short)156, var1);
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitStackConsumer(this);
      var1.visitBranchInstruction(this);
      var1.visitIfInstruction(this);
      var1.visitIFGE(this);
   }

   @Override
   public IfInstruction negate() {
      return new IFLT(super.getTarget());
   }
}
