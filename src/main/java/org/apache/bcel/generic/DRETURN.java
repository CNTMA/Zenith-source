package org.apache.bcel.generic;

public class DRETURN extends ReturnInstruction {
   public DRETURN() {
      super((short)175);
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitExceptionThrower(this);
      var1.visitTypedInstruction(this);
      var1.visitStackConsumer(this);
      var1.visitReturnInstruction(this);
      var1.visitDRETURN(this);
   }
}
