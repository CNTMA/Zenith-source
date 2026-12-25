package org.apache.bcel.classfile;

import java.io.DataOutputStream;
import java.io.IOException;

public class EnumElementValue extends ElementValue {
   private final int typeIdx;
   private final int valueIdx;

   public EnumElementValue(int var1, int var2, int var3, ConstantPool var4) {
      super(var1, var4);
      if (var1 != 101) {
         throw new IllegalArgumentException("Only element values of type enum can be built with this ctor - type specified: " + var1);
      }

      this.typeIdx = var2;
      this.valueIdx = var3;
   }

   @Override
   public void dump(DataOutputStream var1) throws IOException {
      var1.writeByte(super.getType());
      var1.writeShort(this.typeIdx);
      var1.writeShort(this.valueIdx);
   }

   public String getEnumTypeString() {
      return super.getConstantPool().getConstantUtf8(this.typeIdx).getBytes();
   }

   public String getEnumValueString() {
      return super.getConstantPool().getConstantUtf8(this.valueIdx).getBytes();
   }

   public int getTypeIndex() {
      return this.typeIdx;
   }

   public int getValueIndex() {
      return this.valueIdx;
   }

   @Override
   public String stringifyValue() {
      return super.getConstantPool().getConstantUtf8(this.valueIdx).getBytes();
   }
}
