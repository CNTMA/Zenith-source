package org.apache.bcel.generic;

public class AALOAD extends ArrayInstruction implements StackProducer {
   public AALOAD() {
      super((short)50);
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitStackProducer(this);
      var1.visitExceptionThrower(this);
      var1.visitTypedInstruction(this);
      var1.visitArrayInstruction(this);
      var1.visitAALOAD(this);
   }
}
