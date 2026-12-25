package org.apache.bcel.generic;

import java.io.DataOutputStream;
import java.io.IOException;
import org.apache.bcel.util.ByteSequence;

public abstract class Select extends BranchInstruction implements StackConsumer, StackProducer, VariableLengthInstruction {
   @Deprecated
   protected int[] match;
   @Deprecated
   protected int[] indices;
   @Deprecated
   protected InstructionHandle[] targets;
   @Deprecated
   protected int fixed_length;
   @Deprecated
   protected int match_length;
   @Deprecated
   protected int padding;

   Select() {
   }

   Select(short var1, int[] var2, InstructionHandle[] var3, InstructionHandle var4) {
      super(var1, null);
      this.match = var2;
      this.targets = var3;
      this.setTarget(var4);

      for (InstructionHandle var8 : var3) {
         notifyTarget(null, var8, this);
      }

      if ((this.match_length = var2.length) != var3.length) {
         throw new ClassGenException("Match and target array have not the same length: Match length: " + var2.length + " Target length: " + var3.length);
      }

      this.indices = new int[this.match_length];
   }

   @Override
   protected Object clone() throws CloneNotSupportedException {
      Select var1 = (Select)super.clone();
      var1.match = (int[])this.match.clone();
      var1.indices = (int[])this.indices.clone();
      var1.targets = (InstructionHandle[])this.targets.clone();
      return var1;
   }

   @Override
   public boolean containsTarget(InstructionHandle var1) {
      if (super.getTarget() == var1) {
         return true;
      }

      for (InstructionHandle var5 : this.targets) {
         if (var5 == var1) {
            return true;
         }
      }

      return false;
   }

   @Override
   void dispose() {
      super.dispose();

      for (InstructionHandle var4 : this.targets) {
         var4.removeTargeter(this);
      }
   }

   @Override
   public void dump(DataOutputStream var1) throws IOException {
      var1.writeByte(super.getOpcode());

      for (int var2 = 0; var2 < this.padding; var2++) {
         var1.writeByte(0);
      }

      super.setIndex(this.getTargetOffset());
      var1.writeInt(super.getIndex());
   }

   final int getFixedLength() {
      return this.fixed_length;
   }

   public int[] getIndices() {
      return this.indices;
   }

   final int getIndices(int var1) {
      return this.indices[var1];
   }

   final int getMatch(int var1) {
      return this.match[var1];
   }

   final int getMatchLength() {
      return this.match_length;
   }

   public int[] getMatchs() {
      return this.match;
   }

   final int getPadding() {
      return this.padding;
   }

   final InstructionHandle getTarget(int var1) {
      return this.targets[var1];
   }

   public InstructionHandle[] getTargets() {
      return this.targets;
   }

   @Override
   protected void initFromFile(ByteSequence var1, boolean var2) throws IOException {
      this.padding = (4 - var1.getIndex() % 4) % 4;

      for (int var3 = 0; var3 < this.padding; var3++) {
         var1.readByte();
      }

      super.setIndex(var1.readInt());
   }

   final void setFixedLength(int var1) {
      this.fixed_length = var1;
   }

   final int setIndices(int var1, int var2) {
      this.indices[var1] = var2;
      return var2;
   }

   final void setIndices(int[] var1) {
      this.indices = var1;
   }

   final void setMatch(int var1, int var2) {
      this.match[var1] = var2;
   }

   final int setMatchLength(int var1) {
      this.match_length = var1;
      return var1;
   }

   final void setMatches(int[] var1) {
      this.match = var1;
   }

   public void setTarget(int var1, InstructionHandle var2) {
      notifyTarget(this.targets[var1], var2, this);
      this.targets[var1] = var2;
   }

   final void setTargets(InstructionHandle[] var1) {
      this.targets = var1;
   }

   @Override
   public String toString(boolean var1) {
      StringBuilder var2 = new StringBuilder(super.toString(var1));
      if (var1) {
         for (int var3 = 0; var3 < this.match_length; var3++) {
            String var4 = "null";
            if (this.targets[var3] != null) {
               var4 = this.targets[var3].getInstruction().toString();
            }

            var2.append("(").append(this.match[var3]).append(", ").append(var4).append(" = {").append(this.indices[var3]).append("})");
         }
      } else {
         var2.append(" ...");
      }

      return var2.toString();
   }

   @Override
   protected int updatePosition(int var1, int var2) {
      this.setPosition(this.getPosition() + var1);
      short var3 = (short)super.getLength();
      this.padding = (4 - (this.getPosition() + 1) % 4) % 4;
      super.setLength((short)(this.fixed_length + this.padding));
      return super.getLength() - var3;
   }

   @Override
   public void updateTarget(InstructionHandle var1, InstructionHandle var2) {
      boolean var3 = false;
      if (super.getTarget() == var1) {
         var3 = true;
         this.setTarget(var2);
      }

      for (int var4 = 0; var4 < this.targets.length; var4++) {
         if (this.targets[var4] == var1) {
            var3 = true;
            this.setTarget(var4, var2);
         }
      }

      if (!var3) {
         throw new ClassGenException("Not targeting " + var1);
      }
   }
}
