package org.apache.bcel.generic;

public class FNEG extends ArithmeticInstruction {
   public FNEG() {
      super((short)118);
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitTypedInstruction(this);
      var1.visitStackProducer(this);
      var1.visitStackConsumer(this);
      var1.visitArithmeticInstruction(this);
      var1.visitFNEG(this);
   }
}
