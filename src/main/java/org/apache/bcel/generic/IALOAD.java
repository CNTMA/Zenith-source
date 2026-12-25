package org.apache.bcel.generic;

public class IALOAD extends ArrayInstruction implements StackProducer {
   public IALOAD() {
      super((short)46);
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitStackProducer(this);
      var1.visitExceptionThrower(this);
      var1.visitTypedInstruction(this);
      var1.visitArrayInstruction(this);
      var1.visitIALOAD(this);
   }
}
