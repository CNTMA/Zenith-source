package org.apache.bcel.generic;

public class LASTORE extends ArrayInstruction implements StackConsumer {
   public LASTORE() {
      super((short)80);
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitStackConsumer(this);
      var1.visitExceptionThrower(this);
      var1.visitTypedInstruction(this);
      var1.visitArrayInstruction(this);
      var1.visitLASTORE(this);
   }
}
