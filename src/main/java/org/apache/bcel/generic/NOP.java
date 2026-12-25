package org.apache.bcel.generic;

public class NOP extends Instruction {
   public NOP() {
      super((short)0, (short)1);
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitNOP(this);
   }
}
