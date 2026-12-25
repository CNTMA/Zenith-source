package org.apache.bcel.generic;

public class FALOAD extends ArrayInstruction implements StackProducer {
   public FALOAD() {
      super((short)48);
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitStackProducer(this);
      var1.visitExceptionThrower(this);
      var1.visitTypedInstruction(this);
      var1.visitArrayInstruction(this);
      var1.visitFALOAD(this);
   }
}
