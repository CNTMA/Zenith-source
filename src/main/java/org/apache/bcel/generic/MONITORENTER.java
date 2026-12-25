package org.apache.bcel.generic;

import org.apache.bcel.ExceptionConst;

public class MONITORENTER extends Instruction implements ExceptionThrower, StackConsumer {
   public MONITORENTER() {
      super((short)194, (short)1);
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitExceptionThrower(this);
      var1.visitStackConsumer(this);
      var1.visitMONITORENTER(this);
   }

   @Override
   public Class<?>[] getExceptions() {
      return new Class[]{ExceptionConst.NULL_POINTER_EXCEPTION};
   }
}
