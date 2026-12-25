package org.apache.bcel.generic;

public class DALOAD extends ArrayInstruction implements StackProducer {
   public DALOAD() {
      super((short)49);
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitStackProducer(this);
      var1.visitExceptionThrower(this);
      var1.visitTypedInstruction(this);
      var1.visitArrayInstruction(this);
      var1.visitDALOAD(this);
   }
}
