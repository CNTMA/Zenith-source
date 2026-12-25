package org.apache.bcel.generic;

import java.io.DataOutputStream;
import java.io.IOException;

public class GOTO extends GotoInstruction implements VariableLengthInstruction {
   GOTO() {
   }

   public GOTO(InstructionHandle var1) {
      super((short)167, var1);
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitVariableLengthInstruction(this);
      var1.visitUnconditionalBranch(this);
      var1.visitBranchInstruction(this);
      var1.visitGotoInstruction(this);
      var1.visitGOTO(this);
   }

   @Override
   public void dump(DataOutputStream var1) throws IOException {
      super.setIndex(this.getTargetOffset());
      short var2 = this.getOpcode();
      if (var2 == 167) {
         super.dump(var1);
      } else {
         super.setIndex(this.getTargetOffset());
         var1.writeByte(var2);
         var1.writeInt(super.getIndex());
      }
   }

   @Override
   protected int updatePosition(int var1, int var2) {
      int var3 = this.getTargetOffset();
      this.setPosition(this.getPosition() + var1);
      if (Math.abs(var3) >= 32767 - var2) {
         super.setOpcode((short)200);
         short var4 = (short)super.getLength();
         super.setLength(5);
         return super.getLength() - var4;
      } else {
         return 0;
      }
   }
}
