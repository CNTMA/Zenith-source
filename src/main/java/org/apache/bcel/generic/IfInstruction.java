package org.apache.bcel.generic;

public abstract class IfInstruction extends BranchInstruction implements StackConsumer {
   IfInstruction() {
   }

   protected IfInstruction(short var1, InstructionHandle var2) {
      super(var1, var2);
   }

   public abstract IfInstruction negate();
}
