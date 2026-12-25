package org.apache.bcel.generic;

public class ISHR extends ArithmeticInstruction {
   public ISHR() {
      super((short)122);
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitTypedInstruction(this);
      var1.visitStackProducer(this);
      var1.visitStackConsumer(this);
      var1.visitArithmeticInstruction(this);
      var1.visitISHR(this);
   }
}
