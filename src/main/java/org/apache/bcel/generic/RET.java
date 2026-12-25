package org.apache.bcel.generic;

import java.io.DataOutputStream;
import java.io.IOException;
import org.apache.bcel.util.ByteSequence;

public class RET extends Instruction implements IndexedInstruction, TypedInstruction {
   private boolean wide;
   private int index;

   RET() {
   }

   public RET(int var1) {
      super((short)169, (short)2);
      this.setIndex(var1);
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitRET(this);
   }

   @Override
   public void dump(DataOutputStream var1) throws IOException {
      if (this.wide) {
         var1.writeByte(196);
      }

      var1.writeByte(super.getOpcode());
      if (this.wide) {
         var1.writeShort(this.index);
      } else {
         var1.writeByte(this.index);
      }
   }

   @Override
   public final int getIndex() {
      return this.index;
   }

   @Override
   public Type getType(ConstantPoolGen var1) {
      return ReturnaddressType.NO_TARGET;
   }

   @Override
   protected void initFromFile(ByteSequence var1, boolean var2) throws IOException {
      this.wide = var2;
      if (var2) {
         this.index = var1.readUnsignedShort();
         super.setLength(4);
      } else {
         this.index = var1.readUnsignedByte();
         super.setLength(2);
      }
   }

   @Override
   public final void setIndex(int var1) {
      if (var1 < 0) {
         throw new ClassGenException("Negative index value: " + var1);
      }

      this.index = var1;
      this.setWide();
   }

   private void setWide() {
      this.wide = this.index > 255;
      if (this.wide) {
         super.setLength(4);
      } else {
         super.setLength(2);
      }
   }

   @Override
   public String toString(boolean var1) {
      return super.toString(var1) + " " + this.index;
   }
}
