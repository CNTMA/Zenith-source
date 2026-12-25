package org.apache.bcel.generic;

public class LAND extends ArithmeticInstruction {
   public LAND() {
      super((short)127);
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitTypedInstruction(this);
      var1.visitStackProducer(this);
      var1.visitStackConsumer(this);
      var1.visitArithmeticInstruction(this);
      var1.visitLAND(this);
   }
}
