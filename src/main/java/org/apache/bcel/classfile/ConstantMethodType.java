package org.apache.bcel.classfile;

import java.io.DataInput;
import java.io.DataOutputStream;
import java.io.IOException;

public final class ConstantMethodType extends Constant {
   private int descriptorIndex;

   public ConstantMethodType(ConstantMethodType var1) {
      this(var1.getDescriptorIndex());
   }

   ConstantMethodType(DataInput var1) throws IOException {
      this(var1.readUnsignedShort());
   }

   public ConstantMethodType(int var1) {
      super((byte)16);
      this.descriptorIndex = var1;
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitConstantMethodType(this);
   }

   @Override
   public void dump(DataOutputStream var1) throws IOException {
      var1.writeByte(super.getTag());
      var1.writeShort(this.descriptorIndex);
   }

   public int getDescriptorIndex() {
      return this.descriptorIndex;
   }

   public void setDescriptorIndex(int var1) {
      this.descriptorIndex = var1;
   }

   @Override
   public String toString() {
      return super.toString() + "(descriptorIndex = " + this.descriptorIndex + ")";
   }
}
