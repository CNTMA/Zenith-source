package org.apache.bcel.generic;

public class D2F extends ConversionInstruction {
   public D2F() {
      super((short)144);
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitTypedInstruction(this);
      var1.visitStackProducer(this);
      var1.visitStackConsumer(this);
      var1.visitConversionInstruction(this);
      var1.visitD2F(this);
   }
}
