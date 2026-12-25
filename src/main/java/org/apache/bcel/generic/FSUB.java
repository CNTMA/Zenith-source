package org.apache.bcel.generic;

public class FSUB extends ArithmeticInstruction {
   public FSUB() {
      super((short)102);
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitTypedInstruction(this);
      var1.visitStackProducer(this);
      var1.visitStackConsumer(this);
      var1.visitArithmeticInstruction(this);
      var1.visitFSUB(this);
   }
}
