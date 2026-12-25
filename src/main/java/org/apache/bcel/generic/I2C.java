package org.apache.bcel.generic;

public class I2C extends ConversionInstruction {
   public I2C() {
      super((short)146);
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitTypedInstruction(this);
      var1.visitStackProducer(this);
      var1.visitStackConsumer(this);
      var1.visitConversionInstruction(this);
      var1.visitI2C(this);
   }
}
