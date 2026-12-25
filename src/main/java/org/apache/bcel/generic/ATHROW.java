package org.apache.bcel.generic;

import org.apache.bcel.ExceptionConst;

public class ATHROW extends Instruction implements ExceptionThrower, UnconditionalBranch {
   public ATHROW() {
      super((short)191, (short)1);
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitUnconditionalBranch(this);
      var1.visitExceptionThrower(this);
      var1.visitATHROW(this);
   }

   @Override
   public Class<?>[] getExceptions() {
      return new Class[]{ExceptionConst.THROWABLE};
   }
}
