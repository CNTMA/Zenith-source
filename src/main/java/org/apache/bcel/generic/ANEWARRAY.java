package org.apache.bcel.generic;

import org.apache.bcel.ExceptionConst;

public class ANEWARRAY extends CPInstruction implements AllocationInstruction, ExceptionThrower, LoadClass, StackConsumer, StackProducer {
   ANEWARRAY() {
   }

   public ANEWARRAY(int var1) {
      super((short)189, var1);
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitLoadClass(this);
      var1.visitAllocationInstruction(this);
      var1.visitExceptionThrower(this);
      var1.visitStackProducer(this);
      var1.visitTypedInstruction(this);
      var1.visitCPInstruction(this);
      var1.visitANEWARRAY(this);
   }

   @Override
   public Class<?>[] getExceptions() {
      return ExceptionConst.createExceptions(ExceptionConst.EXCS.EXCS_CLASS_AND_INTERFACE_RESOLUTION, ExceptionConst.NEGATIVE_ARRAY_SIZE_EXCEPTION);
   }

   @Override
   public ObjectType getLoadClassType(ConstantPoolGen var1) {
      Type var2 = this.getType(var1);
      if (var2 instanceof ArrayType) {
         var2 = ((ArrayType)var2).getBasicType();
      }

      return var2 instanceof ObjectType ? (ObjectType)var2 : null;
   }
}
