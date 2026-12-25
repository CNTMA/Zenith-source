package org.apache.bcel.generic;

import org.apache.bcel.ExceptionConst;

public abstract class ReturnInstruction extends Instruction implements ExceptionThrower, StackConsumer, TypedInstruction {
   ReturnInstruction() {
   }

   protected ReturnInstruction(short var1) {
      super(var1, (short)1);
   }

   @Override
   public Class<?>[] getExceptions() {
      return new Class[]{ExceptionConst.ILLEGAL_MONITOR_STATE};
   }

   public Type getType() {
      short var1 = super.getOpcode();
      switch (var1) {
         case 172:
            return Type.INT;
         case 173:
            return Type.LONG;
         case 174:
            return Type.FLOAT;
         case 175:
            return Type.DOUBLE;
         case 176:
            return Type.OBJECT;
         case 177:
            return Type.VOID;
         default:
            throw new ClassGenException("Unknown type " + var1);
      }
   }

   @Override
   public Type getType(ConstantPoolGen var1) {
      return this.getType();
   }
}
