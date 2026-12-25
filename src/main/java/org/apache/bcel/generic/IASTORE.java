package org.apache.bcel.generic;

public class IASTORE extends ArrayInstruction implements StackConsumer {
   public IASTORE() {
      super((short)79);
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitStackConsumer(this);
      var1.visitExceptionThrower(this);
      var1.visitTypedInstruction(this);
      var1.visitArrayInstruction(this);
      var1.visitIASTORE(this);
   }
}
