package org.apache.bcel.generic;

public class DUP_X1 extends StackInstruction {
   public DUP_X1() {
      super((short)90);
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitStackInstruction(this);
      var1.visitDUP_X1(this);
   }
}
