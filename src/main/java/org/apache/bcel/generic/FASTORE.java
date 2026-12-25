package org.apache.bcel.generic;

public class FASTORE extends ArrayInstruction implements StackConsumer {
   public FASTORE() {
      super((short)81);
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitStackConsumer(this);
      var1.visitExceptionThrower(this);
      var1.visitTypedInstruction(this);
      var1.visitArrayInstruction(this);
      var1.visitFASTORE(this);
   }
}
