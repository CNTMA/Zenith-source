package org.apache.bcel.generic;

public class IFLE extends IfInstruction {
   IFLE() {
   }

   public IFLE(InstructionHandle var1) {
      super((short)158, var1);
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitStackConsumer(this);
      var1.visitBranchInstruction(this);
      var1.visitIfInstruction(this);
      var1.visitIFLE(this);
   }

   @Override
   public IfInstruction negate() {
      return new IFGT(super.getTarget());
   }
}
