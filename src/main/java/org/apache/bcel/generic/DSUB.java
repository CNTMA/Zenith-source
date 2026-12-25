package org.apache.bcel.generic;

public class DSUB extends ArithmeticInstruction {
   public DSUB() {
      super((short)103);
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitTypedInstruction(this);
      var1.visitStackProducer(this);
      var1.visitStackConsumer(this);
      var1.visitArithmeticInstruction(this);
      var1.visitDSUB(this);
   }
}
