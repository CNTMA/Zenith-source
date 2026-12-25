package org.apache.bcel.generic;

public abstract class GotoInstruction extends BranchInstruction implements UnconditionalBranch {
   GotoInstruction() {
   }

   GotoInstruction(short var1, InstructionHandle var2) {
      super(var1, var2);
   }
}
