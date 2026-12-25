package org.apache.bcel.generic;

import org.apache.bcel.ExceptionConst;

public class IREM extends ArithmeticInstruction implements ExceptionThrower {
   public IREM() {
      super((short)112);
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitExceptionThrower(this);
      var1.visitTypedInstruction(this);
      var1.visitStackProducer(this);
      var1.visitStackConsumer(this);
      var1.visitArithmeticInstruction(this);
      var1.visitIREM(this);
   }

   @Override
   public Class<?>[] getExceptions() {
      return new Class[]{ExceptionConst.ARITHMETIC_EXCEPTION};
   }
}
