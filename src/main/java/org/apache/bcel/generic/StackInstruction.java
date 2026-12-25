package org.apache.bcel.generic;

public abstract class StackInstruction extends Instruction {
   StackInstruction() {
   }

   protected StackInstruction(short var1) {
      super(var1, (short)1);
   }

   public Type getType(ConstantPoolGen var1) {
      return Type.UNKNOWN;
   }
}
