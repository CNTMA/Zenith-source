package org.apache.bcel.generic;

import org.apache.bcel.ExceptionConst;

public class LREM extends ArithmeticInstruction implements ExceptionThrower {
   public LREM() {
      super((short)113);
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitExceptionThrower(this);
      var1.visitTypedInstruction(this);
      var1.visitStackProducer(this);
      var1.visitStackConsumer(this);
      var1.visitArithmeticInstruction(this);
      var1.visitLREM(this);
   }

   @Override
   public Class<?>[] getExceptions() {
      return new Class[]{ExceptionConst.ARITHMETIC_EXCEPTION};
   }
}
