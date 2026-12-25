package org.apache.bcel.generic;

public class DUP_X2 extends StackInstruction {
   public DUP_X2() {
      super((short)91);
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitStackInstruction(this);
      var1.visitDUP_X2(this);
   }
}
