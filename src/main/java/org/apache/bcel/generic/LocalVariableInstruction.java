package org.apache.bcel.generic;

import java.io.DataOutputStream;
import java.io.IOException;
import org.apache.bcel.util.ByteSequence;

public abstract class LocalVariableInstruction extends Instruction implements IndexedInstruction, TypedInstruction {
   @Deprecated
   protected int n = -1;
   private short cTag = -1;
   private short canonTag = -1;

   LocalVariableInstruction() {
   }

   LocalVariableInstruction(short var1, short var2) {
      this.canonTag = var1;
      this.cTag = var2;
   }

   protected LocalVariableInstruction(short var1, short var2, int var3) {
      super(var1, (short)2);
      this.cTag = var2;
      this.canonTag = var1;
      this.setIndex(var3);
   }

   @Override
   public void dump(DataOutputStream var1) throws IOException {
      if (this.wide()) {
         var1.writeByte(196);
      }

      var1.writeByte(super.getOpcode());
      if (super.getLength() > 1) {
         if (this.wide()) {
            var1.writeShort(this.n);
         } else {
            var1.writeByte(this.n);
         }
      }
   }

   public short getCanonicalTag() {
      return this.canonTag;
   }

   @Override
   public final int getIndex() {
      return this.n;
   }

   @Override
   public Type getType(ConstantPoolGen var1) {
      switch (this.canonTag) {
         case 21:
         case 54:
            return Type.INT;
         case 22:
         case 55:
            return Type.LONG;
         case 23:
         case 56:
            return Type.FLOAT;
         case 24:
         case 57:
            return Type.DOUBLE;
         case 25:
         case 58:
            return Type.OBJECT;
         case 26:
         case 27:
         case 28:
         case 29:
         case 30:
         case 31:
         case 32:
         case 33:
         case 34:
         case 35:
         case 36:
         case 37:
         case 38:
         case 39:
         case 40:
         case 41:
         case 42:
         case 43:
         case 44:
         case 45:
         case 46:
         case 47:
         case 48:
         case 49:
         case 50:
         case 51:
         case 52:
         case 53:
         default:
            throw new ClassGenException("Unknown case in switch" + this.canonTag);
      }
   }

   @Override
   protected void initFromFile(ByteSequence var1, boolean var2) throws IOException {
      if (var2) {
         this.n = var1.readUnsignedShort();
         super.setLength(4);
      } else {
         short var3 = super.getOpcode();
         if ((var3 < 21 || var3 > 25) && (var3 < 54 || var3 > 58)) {
            if (var3 <= 45) {
               this.n = (var3 - 26) % 4;
            } else {
               this.n = (var3 - 59) % 4;
            }

            super.setLength(1);
         } else {
            this.n = var1.readUnsignedByte();
            super.setLength(2);
         }
      }
   }

   @Override
   public void setIndex(int var1) {
      if (var1 >= 0 && var1 <= 65535) {
         this.n = var1;
         if (var1 <= 3) {
            super.setOpcode((short)(this.cTag + var1));
            super.setLength(1);
         } else {
            super.setOpcode(this.canonTag);
            if (this.wide()) {
               super.setLength(4);
            } else {
               super.setLength(2);
            }
         }
      } else {
         throw new ClassGenException("Illegal value: " + var1);
      }
   }

   final void setIndexOnly(int var1) {
      this.n = var1;
   }

   @Override
   public String toString(boolean var1) {
      short var2 = super.getOpcode();
      return (var2 < 26 || var2 > 45) && (var2 < 59 || var2 > 78) ? super.toString(var1) + " " + this.n : super.toString(var1);
   }

   private boolean wide() {
      return this.n > 255;
   }
}
