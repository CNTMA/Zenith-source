package org.apache.bcel.generic;

public class IFLT extends IfInstruction {
   IFLT() {
   }

   public IFLT(InstructionHandle var1) {
      super((short)155, var1);
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitStackConsumer(this);
      var1.visitBranchInstruction(this);
      var1.visitIfInstruction(this);
      var1.visitIFLT(this);
   }

   @Override
   public IfInstruction negate() {
      return new IFGE(super.getTarget());
   }
}
