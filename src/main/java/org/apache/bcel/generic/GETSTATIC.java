package org.apache.bcel.generic;

import org.apache.bcel.ExceptionConst;

public class GETSTATIC extends FieldInstruction implements ExceptionThrower, PushInstruction {
   GETSTATIC() {
   }

   public GETSTATIC(int var1) {
      super((short)178, var1);
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitStackProducer(this);
      var1.visitPushInstruction(this);
      var1.visitExceptionThrower(this);
      var1.visitTypedInstruction(this);
      var1.visitLoadClass(this);
      var1.visitCPInstruction(this);
      var1.visitFieldOrMethod(this);
      var1.visitFieldInstruction(this);
      var1.visitGETSTATIC(this);
   }

   @Override
   public Class<?>[] getExceptions() {
      return ExceptionConst.createExceptions(ExceptionConst.EXCS.EXCS_FIELD_AND_METHOD_RESOLUTION, ExceptionConst.INCOMPATIBLE_CLASS_CHANGE_ERROR);
   }

   @Override
   public int produceStack(ConstantPoolGen var1) {
      return this.getFieldSize(var1);
   }
}
