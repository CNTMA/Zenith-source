package org.apache.bcel.generic;

import java.io.DataOutputStream;
import java.io.IOException;
import org.apache.bcel.util.ByteSequence;

public class TABLESWITCH extends Select {
   TABLESWITCH() {
   }

   public TABLESWITCH(int[] var1, InstructionHandle[] var2, InstructionHandle var3) {
      super((short)170, var1, var2, var3);
      short var4 = (short)(13 + this.getMatchLength() * 4);
      super.setLength(var4);
      this.setFixedLength(var4);
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitVariableLengthInstruction(this);
      var1.visitStackConsumer(this);
      var1.visitBranchInstruction(this);
      var1.visitSelect(this);
      var1.visitTABLESWITCH(this);
   }

   @Override
   public void dump(DataOutputStream var1) throws IOException {
      super.dump(var1);
      int var2 = this.getMatchLength();
      int var3 = var2 > 0 ? super.getMatch(0) : 0;
      var1.writeInt(var3);
      int var4 = var2 > 0 ? super.getMatch(var2 - 1) : 0;
      var1.writeInt(var4);

      for (int var5 = 0; var5 < var2; var5++) {
         var1.writeInt(this.setIndices(var5, this.getTargetOffset(super.getTarget(var5))));
      }
   }

   @Override
   protected void initFromFile(ByteSequence var1, boolean var2) throws IOException {
      super.initFromFile(var1, var2);
      int var3 = var1.readInt();
      int var4 = var1.readInt();
      int var5 = var4 - var3 + 1;
      this.setMatchLength(var5);
      short var6 = (short)(13 + var5 * 4);
      this.setFixedLength(var6);
      super.setLength((short)(var6 + super.getPadding()));
      super.setMatches(new int[var5]);
      super.setIndices(new int[var5]);
      super.setTargets(new InstructionHandle[var5]);

      for (int var7 = 0; var7 < var5; var7++) {
         super.setMatch(var7, var3 + var7);
         super.setIndices(var7, var1.readInt());
      }
   }
}
