package org.apache.bcel.generic;

public class DUP2_X2 extends StackInstruction {
   public DUP2_X2() {
      super((short)94);
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitStackInstruction(this);
      var1.visitDUP2_X2(this);
   }
}
