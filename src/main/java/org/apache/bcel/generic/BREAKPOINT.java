package org.apache.bcel.generic;

public class BREAKPOINT extends Instruction {
   public BREAKPOINT() {
      super((short)202, (short)1);
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitBREAKPOINT(this);
   }
}
