package org.apache.bcel.generic;

import java.io.DataOutputStream;
import java.io.IOException;
import org.apache.bcel.util.ByteSequence;

public class GOTO_W extends GotoInstruction {
   GOTO_W() {
   }

   public GOTO_W(InstructionHandle var1) {
      super((short)200, var1);
      super.setLength(5);
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitUnconditionalBranch(this);
      var1.visitBranchInstruction(this);
      var1.visitGotoInstruction(this);
      var1.visitGOTO_W(this);
   }

   @Override
   public void dump(DataOutputStream var1) throws IOException {
      super.setIndex(this.getTargetOffset());
      var1.writeByte(super.getOpcode());
      var1.writeInt(super.getIndex());
   }

   @Override
   protected void initFromFile(ByteSequence var1, boolean var2) throws IOException {
      super.setIndex(var1.readInt());
      super.setLength(5);
   }
}
