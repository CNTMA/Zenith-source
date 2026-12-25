package org.apache.bcel.generic;

public class F2D extends ConversionInstruction {
   public F2D() {
      super((short)141);
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitTypedInstruction(this);
      var1.visitStackProducer(this);
      var1.visitStackConsumer(this);
      var1.visitConversionInstruction(this);
      var1.visitF2D(this);
   }
}
