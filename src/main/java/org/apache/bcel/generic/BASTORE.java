package org.apache.bcel.generic;

public class BASTORE extends ArrayInstruction implements StackConsumer {
   public BASTORE() {
      super((short)84);
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitStackConsumer(this);
      var1.visitExceptionThrower(this);
      var1.visitTypedInstruction(this);
      var1.visitArrayInstruction(this);
      var1.visitBASTORE(this);
   }
}
