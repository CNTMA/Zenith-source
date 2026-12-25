package org.apache.bcel.generic;

import java.io.DataOutputStream;
import java.io.IOException;
import org.apache.bcel.classfile.ConstantDouble;
import org.apache.bcel.classfile.ConstantFloat;
import org.apache.bcel.classfile.ConstantInteger;
import org.apache.bcel.classfile.ConstantLong;
import org.apache.bcel.classfile.ConstantUtf8;
import org.apache.bcel.classfile.ElementValue;
import org.apache.bcel.classfile.SimpleElementValue;

public class SimpleElementValueGen extends ElementValueGen {
   private final int idx;

   public SimpleElementValueGen(int var1, ConstantPoolGen var2, boolean var3) {
      super(var1, var2);
      if (var3) {
         this.idx = this.getConstantPool().addInteger(1);
      } else {
         this.idx = this.getConstantPool().addInteger(0);
      }
   }

   public SimpleElementValueGen(int var1, ConstantPoolGen var2, byte var3) {
      super(var1, var2);
      this.idx = this.getConstantPool().addInteger(var3);
   }

   public SimpleElementValueGen(int var1, ConstantPoolGen var2, char var3) {
      super(var1, var2);
      this.idx = this.getConstantPool().addInteger(var3);
   }

   public SimpleElementValueGen(int var1, ConstantPoolGen var2, double var3) {
      super(var1, var2);
      this.idx = this.getConstantPool().addDouble(var3);
   }

   public SimpleElementValueGen(int var1, ConstantPoolGen var2, float var3) {
      super(var1, var2);
      this.idx = this.getConstantPool().addFloat(var3);
   }

   public SimpleElementValueGen(int var1, ConstantPoolGen var2, int var3) {
      super(var1, var2);
      this.idx = this.getConstantPool().addInteger(var3);
   }

   public SimpleElementValueGen(int var1, ConstantPoolGen var2, long var3) {
      super(var1, var2);
      this.idx = this.getConstantPool().addLong(var3);
   }

   public SimpleElementValueGen(int var1, ConstantPoolGen var2, short var3) {
      super(var1, var2);
      this.idx = this.getConstantPool().addInteger(var3);
   }

   public SimpleElementValueGen(int var1, ConstantPoolGen var2, String var3) {
      super(var1, var2);
      this.idx = this.getConstantPool().addUtf8(var3);
   }

   protected SimpleElementValueGen(int var1, int var2, ConstantPoolGen var3) {
      super(var1, var3);
      this.idx = var2;
   }

   public SimpleElementValueGen(SimpleElementValue var1, ConstantPoolGen var2, boolean var3) {
      super(var1.getElementValueType(), var2);
      if (!var3) {
         this.idx = var1.getIndex();
      } else {
         switch (var1.getElementValueType()) {
            case 66:
               this.idx = var2.addInteger(var1.getValueByte());
               break;
            case 67:
               this.idx = var2.addInteger(var1.getValueChar());
               break;
            case 68:
               this.idx = var2.addDouble(var1.getValueDouble());
               break;
            case 70:
               this.idx = var2.addFloat(var1.getValueFloat());
               break;
            case 73:
               this.idx = var2.addInteger(var1.getValueInt());
               break;
            case 74:
               this.idx = var2.addLong(var1.getValueLong());
               break;
            case 83:
               this.idx = var2.addInteger(var1.getValueShort());
               break;
            case 90:
               if (var1.getValueBoolean()) {
                  this.idx = var2.addInteger(1);
               } else {
                  this.idx = var2.addInteger(0);
               }
               break;
            case 115:
               this.idx = var2.addUtf8(var1.getValueString());
               break;
            default:
               throw new IllegalArgumentException("SimpleElementValueGen class does not know how to copy this type " + super.getElementValueType());
         }
      }
   }

   @Override
   public void dump(DataOutputStream var1) throws IOException {
      var1.writeByte(super.getElementValueType());
      switch (super.getElementValueType()) {
         case 66:
         case 67:
         case 68:
         case 70:
         case 73:
         case 74:
         case 83:
         case 90:
         case 115:
            var1.writeShort(this.idx);
            return;
         default:
            throw new IllegalStateException("SimpleElementValueGen doesnt know how to write out type " + super.getElementValueType());
      }
   }

   @Override
   public ElementValue getElementValue() {
      return new SimpleElementValue(super.getElementValueType(), this.idx, this.getConstantPool().getConstantPool());
   }

   public int getIndex() {
      return this.idx;
   }

   public int getValueInt() {
      if (super.getElementValueType() != 73) {
         throw new IllegalStateException("Dont call getValueString() on a non STRING ElementValue");
      }

      ConstantInteger var1 = (ConstantInteger)this.getConstantPool().getConstant(this.idx);
      return var1.getBytes();
   }

   public String getValueString() {
      if (super.getElementValueType() != 115) {
         throw new IllegalStateException("Dont call getValueString() on a non STRING ElementValue");
      }

      ConstantUtf8 var1 = (ConstantUtf8)this.getConstantPool().getConstant(this.idx);
      return var1.getBytes();
   }

   @Override
   public String stringifyValue() {
      switch (super.getElementValueType()) {
         case 66:
            ConstantInteger var6 = (ConstantInteger)this.getConstantPool().getConstant(this.idx);
            return Integer.toString(var6.getBytes());
         case 67:
            ConstantInteger var7 = (ConstantInteger)this.getConstantPool().getConstant(this.idx);
            return Integer.toString(var7.getBytes());
         case 68:
            ConstantDouble var3 = (ConstantDouble)this.getConstantPool().getConstant(this.idx);
            return Double.toString(var3.getBytes());
         case 70:
            ConstantFloat var4 = (ConstantFloat)this.getConstantPool().getConstant(this.idx);
            return Float.toString(var4.getBytes());
         case 73:
            ConstantInteger var1 = (ConstantInteger)this.getConstantPool().getConstant(this.idx);
            return Integer.toString(var1.getBytes());
         case 74:
            ConstantLong var2 = (ConstantLong)this.getConstantPool().getConstant(this.idx);
            return Long.toString(var2.getBytes());
         case 83:
            ConstantInteger var5 = (ConstantInteger)this.getConstantPool().getConstant(this.idx);
            return Integer.toString(var5.getBytes());
         case 90:
            ConstantInteger var8 = (ConstantInteger)this.getConstantPool().getConstant(this.idx);
            if (var8.getBytes() == 0) {
               return "false";
            }

            return "true";
         case 115:
            ConstantUtf8 var9 = (ConstantUtf8)this.getConstantPool().getConstant(this.idx);
            return var9.getBytes();
         default:
            throw new IllegalStateException("SimpleElementValueGen class does not know how to stringify type " + super.getElementValueType());
      }
   }
}
