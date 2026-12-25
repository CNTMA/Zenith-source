package org.apache.bcel.generic;

public class POP2 extends StackInstruction implements PopInstruction {
   public POP2() {
      super((short)88);
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitStackConsumer(this);
      var1.visitPopInstruction(this);
      var1.visitStackInstruction(this);
      var1.visitPOP2(this);
   }
}
