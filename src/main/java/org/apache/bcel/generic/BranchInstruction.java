package org.apache.bcel.generic;

import java.io.DataOutputStream;
import java.io.IOException;
import org.apache.bcel.util.ByteSequence;

public abstract class BranchInstruction extends Instruction implements InstructionTargeter {
   @Deprecated
   protected int index;
   @Deprecated
   protected InstructionHandle target;
   @Deprecated
   protected int position;

   static void notifyTarget(InstructionHandle var0, InstructionHandle var1, InstructionTargeter var2) {
      if (var0 != null) {
         var0.removeTargeter(var2);
      }

      if (var1 != null) {
         var1.addTargeter(var2);
      }
   }

   BranchInstruction() {
   }

   protected BranchInstruction(short var1, InstructionHandle var2) {
      super(var1, (short)3);
      this.setTarget(var2);
   }

   @Override
   public boolean containsTarget(InstructionHandle var1) {
      return this.target == var1;
   }

   @Override
   void dispose() {
      this.setTarget(null);
      this.index = -1;
      this.position = -1;
   }

   @Override
   public void dump(DataOutputStream var1) throws IOException {
      var1.writeByte(super.getOpcode());
      this.index = this.getTargetOffset();
      if (!isValidShort(this.index)) {
         throw new ClassGenException("Branch target offset too large for short: " + this.index);
      }

      var1.writeShort(this.index);
   }

   public final int getIndex() {
      return this.index;
   }

   protected int getPosition() {
      return this.position;
   }

   public InstructionHandle getTarget() {
      return this.target;
   }

   protected int getTargetOffset() {
      return this.getTargetOffset(this.target);
   }

   protected int getTargetOffset(InstructionHandle var1) {
      if (var1 == null) {
         throw new ClassGenException("Target of " + super.toString(true) + " is invalid null handle");
      } else {
         int var2 = var1.getPosition();
         if (var2 < 0) {
            throw new ClassGenException("Invalid branch target position offset for " + super.toString(true) + ":" + var2 + ":" + var1);
         } else {
            return var2 - this.position;
         }
      }
   }

   @Override
   protected void initFromFile(ByteSequence var1, boolean var2) throws IOException {
      super.setLength(3);
      this.index = var1.readShort();
   }

   protected void setIndex(int var1) {
      this.index = var1;
   }

   protected void setPosition(int var1) {
      this.position = var1;
   }

   public void setTarget(InstructionHandle var1) {
      notifyTarget(this.target, var1, this);
      this.target = var1;
   }

   @Override
   public String toString(boolean var1) {
      String var2 = super.toString(var1);
      String var3 = "null";
      if (this.target != null) {
         if (var1) {
            if (this.target.getInstruction() == this) {
               var3 = "<points to itself>";
            } else if (this.target.getInstruction() == null) {
               var3 = "<null instruction!!!?>";
            } else {
               var3 = "" + this.target.getPosition();
            }
         } else {
            this.index = this.target.getPosition();
            var3 = "" + this.index;
         }
      }

      return var2 + " -> " + var3;
   }

   protected int updatePosition(int var1, int var2) {
      this.position += var1;
      return 0;
   }

   @Override
   public void updateTarget(InstructionHandle var1, InstructionHandle var2) {
      if (this.target != var1) {
         throw new ClassGenException("Not targeting " + var1 + ", but " + this.target);
      }

      this.setTarget(var2);
   }
}
