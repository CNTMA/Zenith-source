package org.apache.bcel.generic;

public class DASTORE extends ArrayInstruction implements StackConsumer {
   public DASTORE() {
      super((short)82);
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitStackConsumer(this);
      var1.visitExceptionThrower(this);
      var1.visitTypedInstruction(this);
      var1.visitArrayInstruction(this);
      var1.visitDASTORE(this);
   }
}
