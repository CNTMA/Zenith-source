package org.apache.bcel.generic;

public class IRETURN extends ReturnInstruction {
   public IRETURN() {
      super((short)172);
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitExceptionThrower(this);
      var1.visitTypedInstruction(this);
      var1.visitStackConsumer(this);
      var1.visitReturnInstruction(this);
      var1.visitIRETURN(this);
   }
}
