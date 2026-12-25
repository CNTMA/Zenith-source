package org.apache.bcel.generic;

import java.io.DataOutputStream;
import java.io.IOException;
import org.apache.bcel.classfile.ConstantUtf8;
import org.apache.bcel.classfile.ElementValue;
import org.apache.bcel.classfile.EnumElementValue;

public class EnumElementValueGen extends ElementValueGen {
   private final int typeIdx;
   private final int valueIdx;

   public EnumElementValueGen(EnumElementValue var1, ConstantPoolGen var2, boolean var3) {
      super(101, var2);
      if (var3) {
         this.typeIdx = var2.addUtf8(var1.getEnumTypeString());
         this.valueIdx = var2.addUtf8(var1.getEnumValueString());
      } else {
         this.typeIdx = var1.getTypeIndex();
         this.valueIdx = var1.getValueIndex();
      }
   }

   protected EnumElementValueGen(int var1, int var2, ConstantPoolGen var3) {
      super(101, var3);
      if (super.getElementValueType() != 101) {
         throw new IllegalArgumentException("Only element values of type enum can be built with this ctor - type specified: " + super.getElementValueType());
      }

      this.typeIdx = var1;
      this.valueIdx = var2;
   }

   public EnumElementValueGen(ObjectType var1, String var2, ConstantPoolGen var3) {
      super(101, var3);
      this.typeIdx = var3.addUtf8(var1.getSignature());
      this.valueIdx = var3.addUtf8(var2);
   }

   @Override
   public void dump(DataOutputStream var1) throws IOException {
      var1.writeByte(super.getElementValueType());
      var1.writeShort(this.typeIdx);
      var1.writeShort(this.valueIdx);
   }

   @Override
   public ElementValue getElementValue() {
      System.err.println("Duplicating value: " + this.getEnumTypeString() + ":" + this.getEnumValueString());
      return new EnumElementValue(super.getElementValueType(), this.typeIdx, this.valueIdx, this.getConstantPool().getConstantPool());
   }

   public String getEnumTypeString() {
      return ((ConstantUtf8)this.getConstantPool().getConstant(this.typeIdx)).getBytes();
   }

   public String getEnumValueString() {
      return ((ConstantUtf8)this.getConstantPool().getConstant(this.valueIdx)).getBytes();
   }

   public int getTypeIndex() {
      return this.typeIdx;
   }

   public int getValueIndex() {
      return this.valueIdx;
   }

   @Override
   public String stringifyValue() {
      ConstantUtf8 var1 = (ConstantUtf8)this.getConstantPool().getConstant(this.valueIdx);
      return var1.getBytes();
   }
}
