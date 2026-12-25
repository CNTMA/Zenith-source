package org.apache.bcel.generic;

public class CALOAD extends ArrayInstruction implements StackProducer {
   public CALOAD() {
      super((short)52);
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitStackProducer(this);
      var1.visitExceptionThrower(this);
      var1.visitTypedInstruction(this);
      var1.visitArrayInstruction(this);
      var1.visitCALOAD(this);
   }
}
