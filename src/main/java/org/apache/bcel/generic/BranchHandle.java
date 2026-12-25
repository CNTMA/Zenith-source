package org.apache.bcel.generic;

public final class BranchHandle extends InstructionHandle {
   private BranchInstruction bi;

   static BranchHandle getBranchHandle(BranchInstruction var0) {
      return new BranchHandle(var0);
   }

   private BranchHandle(BranchInstruction var1) {
      super(var1);
      this.bi = var1;
   }

   @Override
   public int getPosition() {
      return this.bi.getPosition();
   }

   public InstructionHandle getTarget() {
      return this.bi.getTarget();
   }

   @Override
   public void setInstruction(Instruction var1) {
      super.setInstruction(var1);
      if (!(var1 instanceof BranchInstruction)) {
         throw new ClassGenException("Assigning " + var1 + " to branch handle which is not a branch instruction");
      }

      this.bi = (BranchInstruction)var1;
   }

   @Override
   void setPosition(int var1) {
      this.bi.setPosition(var1);
      super.setPosition(var1);
   }

   public void setTarget(InstructionHandle var1) {
      this.bi.setTarget(var1);
   }

   @Override
   protected int updatePosition(int var1, int var2) {
      int var3 = this.bi.updatePosition(var1, var2);
      super.setPosition(this.bi.getPosition());
      return var3;
   }

   public void updateTarget(InstructionHandle var1, InstructionHandle var2) {
      this.bi.updateTarget(var1, var2);
   }
}
