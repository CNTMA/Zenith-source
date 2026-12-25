package org.apache.bcel.generic;

import org.apache.bcel.ExceptionConst;

public class ARRAYLENGTH extends Instruction implements ExceptionThrower, StackConsumer, StackProducer {
   public ARRAYLENGTH() {
      super((short)190, (short)1);
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitExceptionThrower(this);
      var1.visitStackProducer(this);
      var1.visitARRAYLENGTH(this);
   }

   @Override
   public Class<?>[] getExceptions() {
      return new Class[]{ExceptionConst.NULL_POINTER_EXCEPTION};
   }
}
