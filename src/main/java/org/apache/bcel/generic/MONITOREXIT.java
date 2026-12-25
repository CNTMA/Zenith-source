package org.apache.bcel.generic;

import org.apache.bcel.ExceptionConst;

public class MONITOREXIT extends Instruction implements ExceptionThrower, StackConsumer {
   public MONITOREXIT() {
      super((short)195, (short)1);
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitExceptionThrower(this);
      var1.visitStackConsumer(this);
      var1.visitMONITOREXIT(this);
   }

   @Override
   public Class<?>[] getExceptions() {
      return new Class[]{ExceptionConst.NULL_POINTER_EXCEPTION};
   }
}
