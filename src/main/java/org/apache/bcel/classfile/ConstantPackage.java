package org.apache.bcel.classfile;

import java.io.DataInput;
import java.io.DataOutputStream;
import java.io.IOException;

public final class ConstantPackage extends Constant implements ConstantObject {
   private int nameIndex;

   public ConstantPackage(ConstantPackage var1) {
      this(var1.getNameIndex());
   }

   ConstantPackage(DataInput var1) throws IOException {
      this(var1.readUnsignedShort());
   }

   public ConstantPackage(int var1) {
      super((byte)20);
      this.nameIndex = var1;
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitConstantPackage(this);
   }

   @Override
   public void dump(DataOutputStream var1) throws IOException {
      var1.writeByte(super.getTag());
      var1.writeShort(this.nameIndex);
   }

   public String getBytes(ConstantPool var1) {
      return (String)this.getConstantValue(var1);
   }

   @Override
   public Object getConstantValue(ConstantPool var1) {
      return var1.getConstantUtf8(this.nameIndex).getBytes();
   }

   public int getNameIndex() {
      return this.nameIndex;
   }

   public void setNameIndex(int var1) {
      this.nameIndex = var1;
   }

   @Override
   public String toString() {
      return super.toString() + "(nameIndex = " + this.nameIndex + ")";
   }
}
