package org.apache.bcel.generic;

public class AASTORE extends ArrayInstruction implements StackConsumer {
   public AASTORE() {
      super((short)83);
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitStackConsumer(this);
      var1.visitExceptionThrower(this);
      var1.visitTypedInstruction(this);
      var1.visitArrayInstruction(this);
      var1.visitAASTORE(this);
   }
}
