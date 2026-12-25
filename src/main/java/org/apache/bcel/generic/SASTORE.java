package org.apache.bcel.generic;

public class SASTORE extends ArrayInstruction implements StackConsumer {
   public SASTORE() {
      super((short)86);
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitStackConsumer(this);
      var1.visitExceptionThrower(this);
      var1.visitTypedInstruction(this);
      var1.visitArrayInstruction(this);
      var1.visitSASTORE(this);
   }
}
