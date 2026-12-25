package org.apache.bcel.generic;

public class FRETURN extends ReturnInstruction {
   public FRETURN() {
      super((short)174);
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitExceptionThrower(this);
      var1.visitTypedInstruction(this);
      var1.visitStackConsumer(this);
      var1.visitReturnInstruction(this);
      var1.visitFRETURN(this);
   }
}
