package org.apache.bcel.generic;

public class DUP2_X1 extends StackInstruction {
   public DUP2_X1() {
      super((short)93);
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitStackInstruction(this);
      var1.visitDUP2_X1(this);
   }
}
