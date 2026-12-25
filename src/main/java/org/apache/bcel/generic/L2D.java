package org.apache.bcel.generic;

public class L2D extends ConversionInstruction {
   public L2D() {
      super((short)138);
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitTypedInstruction(this);
      var1.visitStackProducer(this);
      var1.visitStackConsumer(this);
      var1.visitConversionInstruction(this);
      var1.visitL2D(this);
   }
}
