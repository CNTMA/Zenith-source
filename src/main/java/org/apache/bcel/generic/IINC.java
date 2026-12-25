package org.apache.bcel.generic;

import java.io.DataOutputStream;
import java.io.IOException;
import org.apache.bcel.util.ByteSequence;

public class IINC extends LocalVariableInstruction {
   private boolean wide;
   private int c;

   IINC() {
   }

   public IINC(int var1, int var2) {
      super.setOpcode((short)132);
      super.setLength(3);
      this.setIndex(var1);
      this.setIncrement(var2);
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitLocalVariableInstruction(this);
      var1.visitIINC(this);
   }

   @Override
   public void dump(DataOutputStream var1) throws IOException {
      if (this.wide) {
         var1.writeByte(196);
      }

      var1.writeByte(super.getOpcode());
      if (this.wide) {
         var1.writeShort(super.getIndex());
         var1.writeShort(this.c);
      } else {
         var1.writeByte(super.getIndex());
         var1.writeByte(this.c);
      }
   }

   public final int getIncrement() {
      return this.c;
   }

   @Override
   public Type getType(ConstantPoolGen var1) {
      return Type.INT;
   }

   @Override
   protected void initFromFile(ByteSequence var1, boolean var2) throws IOException {
      this.wide = var2;
      if (var2) {
         super.setLength(6);
         super.setIndexOnly(var1.readUnsignedShort());
         this.c = var1.readShort();
      } else {
         super.setLength(3);
         super.setIndexOnly(var1.readUnsignedByte());
         this.c = var1.readByte();
      }
   }

   public final void setIncrement(int var1) {
      this.c = var1;
      this.setWide();
   }

   @Override
   public final void setIndex(int var1) {
      if (var1 < 0) {
         throw new ClassGenException("Negative index value: " + var1);
      }

      super.setIndexOnly(var1);
      this.setWide();
   }

   private void setWide() {
      this.wide = super.getIndex() > 255;
      if (this.c > 0) {
         this.wide = this.wide || this.c > 127;
      } else {
         this.wide = this.wide || this.c < -128;
      }

      if (this.wide) {
         super.setLength(6);
      } else {
         super.setLength(3);
      }
   }

   @Override
   public String toString(boolean var1) {
      return super.toString(var1) + " " + this.c;
   }
}
