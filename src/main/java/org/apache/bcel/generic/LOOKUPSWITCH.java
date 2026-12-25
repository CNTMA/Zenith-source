package org.apache.bcel.generic;

import java.io.DataOutputStream;
import java.io.IOException;
import org.apache.bcel.util.ByteSequence;

public class LOOKUPSWITCH extends Select {
   LOOKUPSWITCH() {
   }

   public LOOKUPSWITCH(int[] var1, InstructionHandle[] var2, InstructionHandle var3) {
      super((short)171, var1, var2, var3);
      short var4 = (short)(9 + this.getMatchLength() * 8);
      super.setLength(var4);
      this.setFixedLength(var4);
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitVariableLengthInstruction(this);
      var1.visitStackConsumer(this);
      var1.visitBranchInstruction(this);
      var1.visitSelect(this);
      var1.visitLOOKUPSWITCH(this);
   }

   @Override
   public void dump(DataOutputStream var1) throws IOException {
      super.dump(var1);
      int var2 = this.getMatchLength();
      var1.writeInt(var2);

      for (int var3 = 0; var3 < var2; var3++) {
         var1.writeInt(super.getMatch(var3));
         var1.writeInt(this.setIndices(var3, this.getTargetOffset(super.getTarget(var3))));
      }
   }

   @Override
   protected void initFromFile(ByteSequence var1, boolean var2) throws IOException {
      super.initFromFile(var1, var2);
      int var3 = var1.readInt();
      this.setMatchLength(var3);
      short var4 = (short)(9 + var3 * 8);
      this.setFixedLength(var4);
      short var5 = (short)(var3 + super.getPadding());
      super.setLength(var5);
      super.setMatches(new int[var3]);
      super.setIndices(new int[var3]);
      super.setTargets(new InstructionHandle[var3]);

      for (int var6 = 0; var6 < var3; var6++) {
         super.setMatch(var6, var1.readInt());
         super.setIndices(var6, var1.readInt());
      }
   }
}
