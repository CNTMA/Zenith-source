package org.apache.bcel.generic;

import org.apache.bcel.ExceptionConst;

public class GETFIELD extends FieldInstruction implements ExceptionThrower, StackConsumer, StackProducer {
   GETFIELD() {
   }

   public GETFIELD(int var1) {
      super((short)180, var1);
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitExceptionThrower(this);
      var1.visitStackConsumer(this);
      var1.visitStackProducer(this);
      var1.visitTypedInstruction(this);
      var1.visitLoadClass(this);
      var1.visitCPInstruction(this);
      var1.visitFieldOrMethod(this);
      var1.visitFieldInstruction(this);
      var1.visitGETFIELD(this);
   }

   @Override
   public Class<?>[] getExceptions() {
      return ExceptionConst.createExceptions(
         ExceptionConst.EXCS.EXCS_FIELD_AND_METHOD_RESOLUTION, ExceptionConst.NULL_POINTER_EXCEPTION, ExceptionConst.INCOMPATIBLE_CLASS_CHANGE_ERROR
      );
   }

   @Override
   public int produceStack(ConstantPoolGen var1) {
      return this.getFieldSize(var1);
   }
}
