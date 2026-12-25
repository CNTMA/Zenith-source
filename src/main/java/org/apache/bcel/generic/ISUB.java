package org.apache.bcel.generic;

public class ISUB extends ArithmeticInstruction {
   public ISUB() {
      super((short)100);
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitTypedInstruction(this);
      var1.visitStackProducer(this);
      var1.visitStackConsumer(this);
      var1.visitArithmeticInstruction(this);
      var1.visitISUB(this);
   }
}
