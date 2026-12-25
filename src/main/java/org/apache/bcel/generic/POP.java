package org.apache.bcel.generic;

public class POP extends StackInstruction implements PopInstruction {
   public POP() {
      super((short)87);
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitStackConsumer(this);
      var1.visitPopInstruction(this);
      var1.visitStackInstruction(this);
      var1.visitPOP(this);
   }
}
