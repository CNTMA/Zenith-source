package org.apache.bcel.generic;

public final class TargetLostException extends Exception {
   private static final long serialVersionUID = -6857272667645328384L;
   private final InstructionHandle[] targets;

   TargetLostException(InstructionHandle[] var1, String var2) {
      super(var2);
      this.targets = var1;
   }

   public InstructionHandle[] getTargets() {
      return this.targets;
   }
}
