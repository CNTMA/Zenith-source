package org.apache.bcel.generic;

public class LALOAD extends ArrayInstruction implements StackProducer {
   public LALOAD() {
      super((short)47);
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitStackProducer(this);
      var1.visitExceptionThrower(this);
      var1.visitTypedInstruction(this);
      var1.visitArrayInstruction(this);
      var1.visitLALOAD(this);
   }
}
