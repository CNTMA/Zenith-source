package org.apache.bcel.generic;

import org.apache.bcel.ExceptionConst;

public class PUTSTATIC extends FieldInstruction implements ExceptionThrower, PopInstruction {
   PUTSTATIC() {
   }

   public PUTSTATIC(int var1) {
      super((short)179, var1);
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitExceptionThrower(this);
      var1.visitStackConsumer(this);
      var1.visitPopInstruction(this);
      var1.visitTypedInstruction(this);
      var1.visitLoadClass(this);
      var1.visitCPInstruction(this);
      var1.visitFieldOrMethod(this);
      var1.visitFieldInstruction(this);
      var1.visitPUTSTATIC(this);
   }

   @Override
   public int consumeStack(ConstantPoolGen var1) {
      return this.getFieldSize(var1);
   }

   @Override
   public Class<?>[] getExceptions() {
      return ExceptionConst.createExceptions(ExceptionConst.EXCS.EXCS_FIELD_AND_METHOD_RESOLUTION, ExceptionConst.INCOMPATIBLE_CLASS_CHANGE_ERROR);
   }
}
