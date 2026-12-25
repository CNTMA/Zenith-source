package org.apache.bcel.generic;

import org.apache.bcel.ExceptionConst;

public class NEW extends CPInstruction implements AllocationInstruction, ExceptionThrower, LoadClass, StackProducer {
   NEW() {
   }

   public NEW(int var1) {
      super((short)187, var1);
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitLoadClass(this);
      var1.visitAllocationInstruction(this);
      var1.visitExceptionThrower(this);
      var1.visitStackProducer(this);
      var1.visitTypedInstruction(this);
      var1.visitCPInstruction(this);
      var1.visitNEW(this);
   }

   @Override
   public Class<?>[] getExceptions() {
      return ExceptionConst.createExceptions(
         ExceptionConst.EXCS.EXCS_CLASS_AND_INTERFACE_RESOLUTION, ExceptionConst.ILLEGAL_ACCESS_ERROR, ExceptionConst.INSTANTIATION_ERROR
      );
   }

   @Override
   public ObjectType getLoadClassType(ConstantPoolGen var1) {
      return (ObjectType)this.getType(var1);
   }
}
