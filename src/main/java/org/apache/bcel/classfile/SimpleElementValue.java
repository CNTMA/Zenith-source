package org.apache.bcel.classfile;

import java.io.DataOutputStream;
import java.io.IOException;

public class SimpleElementValue extends ElementValue {
   private int index;

   public SimpleElementValue(int var1, int var2, ConstantPool var3) {
      super(var1, var3);
      this.index = var2;
   }

   @Override
   public void dump(DataOutputStream var1) throws IOException {
      int var2 = super.getType();
      var1.writeByte(var2);
      switch (var2) {
         case 66:
         case 67:
         case 68:
         case 70:
         case 73:
         case 74:
         case 83:
         case 90:
         case 115:
            var1.writeShort(this.getIndex());
            return;
         default:
            throw new IllegalStateException("SimpleElementValue doesnt know how to write out type " + var2);
      }
   }

   public int getIndex() {
      return this.index;
   }

   public boolean getValueBoolean() {
      if (super.getType() != 90) {
         throw new IllegalStateException("Dont call getValueBoolean() on a non BOOLEAN ElementValue");
      }

      ConstantInteger var1 = super.getConstantPool().getConstant(this.getIndex());
      return var1.getBytes() != 0;
   }

   public byte getValueByte() {
      if (super.getType() != 66) {
         throw new IllegalStateException("Dont call getValueByte() on a non BYTE ElementValue");
      } else {
         return (byte)super.getConstantPool().getConstantInteger(this.getIndex()).getBytes();
      }
   }

   public char getValueChar() {
      if (super.getType() != 67) {
         throw new IllegalStateException("Dont call getValueChar() on a non CHAR ElementValue");
      } else {
         return (char)super.getConstantPool().getConstantInteger(this.getIndex()).getBytes();
      }
   }

   public double getValueDouble() {
      if (super.getType() != 68) {
         throw new IllegalStateException("Dont call getValueDouble() on a non DOUBLE ElementValue");
      }

      ConstantDouble var1 = super.getConstantPool().getConstant(this.getIndex());
      return var1.getBytes();
   }

   public float getValueFloat() {
      if (super.getType() != 70) {
         throw new IllegalStateException("Dont call getValueFloat() on a non FLOAT ElementValue");
      }

      ConstantFloat var1 = super.getConstantPool().getConstant(this.getIndex());
      return var1.getBytes();
   }

   public int getValueInt() {
      if (super.getType() != 73) {
         throw new IllegalStateException("Dont call getValueString() on a non STRING ElementValue");
      } else {
         return super.getConstantPool().getConstantInteger(this.getIndex()).getBytes();
      }
   }

   public long getValueLong() {
      if (super.getType() != 74) {
         throw new IllegalStateException("Dont call getValueLong() on a non LONG ElementValue");
      }

      ConstantLong var1 = super.getConstantPool().getConstant(this.getIndex());
      return var1.getBytes();
   }

   public short getValueShort() {
      if (super.getType() != 83) {
         throw new IllegalStateException("Dont call getValueShort() on a non SHORT ElementValue");
      }

      ConstantInteger var1 = super.getConstantPool().getConstant(this.getIndex());
      return (short)var1.getBytes();
   }

   public String getValueString() {
      if (super.getType() != 115) {
         throw new IllegalStateException("Dont call getValueString() on a non STRING ElementValue");
      } else {
         return super.getConstantPool().getConstantUtf8(this.getIndex()).getBytes();
      }
   }

   public void setIndex(int var1) {
      this.index = var1;
   }

   @Override
   public String stringifyValue() {
      ConstantPool var1 = super.getConstantPool();
      int var2 = super.getType();
      switch (var2) {
         case 66:
            ConstantInteger var7 = var1.getConstantInteger(this.getIndex());
            return Integer.toString(var7.getBytes());
         case 67:
            ConstantInteger var8 = var1.getConstantInteger(this.getIndex());
            return String.valueOf((char)var8.getBytes());
         case 68:
            ConstantDouble var4 = var1.getConstant(this.getIndex(), (byte)6, ConstantDouble.class);
            return Double.toString(var4.getBytes());
         case 70:
            ConstantFloat var5 = var1.getConstant(this.getIndex(), (byte)4, ConstantFloat.class);
            return Float.toString(var5.getBytes());
         case 73:
            return Integer.toString(var1.getConstantInteger(this.getIndex()).getBytes());
         case 74:
            ConstantLong var3 = var1.getConstant(this.getIndex(), (byte)5, ConstantLong.class);
            return Long.toString(var3.getBytes());
         case 83:
            ConstantInteger var6 = var1.getConstantInteger(this.getIndex());
            return Integer.toString(var6.getBytes());
         case 90:
            ConstantInteger var9 = var1.getConstantInteger(this.getIndex());
            if (var9.getBytes() == 0) {
               return "false";
            }

            return "true";
         case 115:
            return var1.getConstantUtf8(this.getIndex()).getBytes();
         default:
            throw new IllegalStateException("SimpleElementValue class does not know how to stringify type " + var2);
      }
   }

   @Override
   public String toString() {
      return this.stringifyValue();
   }
}
