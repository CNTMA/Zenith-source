package org.apache.bcel.generic;

public class SALOAD extends ArrayInstruction implements StackProducer {
   public SALOAD() {
      super((short)53);
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitStackProducer(this);
      var1.visitExceptionThrower(this);
      var1.visitTypedInstruction(this);
      var1.visitArrayInstruction(this);
      var1.visitSALOAD(this);
   }
}
