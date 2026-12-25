package org.apache.bcel.generic;

public class D2L extends ConversionInstruction {
   public D2L() {
      super((short)143);
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitTypedInstruction(this);
      var1.visitStackProducer(this);
      var1.visitStackConsumer(this);
      var1.visitConversionInstruction(this);
      var1.visitD2L(this);
   }
}
