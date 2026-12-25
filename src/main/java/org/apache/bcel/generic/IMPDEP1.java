package org.apache.bcel.generic;

public class IMPDEP1 extends Instruction {
   public IMPDEP1() {
      super((short)254, (short)1);
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitIMPDEP1(this);
   }
}
