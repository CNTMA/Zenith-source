package org.apache.bcel.classfile;

import java.io.DataInput;
import java.io.DataOutputStream;
import java.io.IOException;

public final class ConstantString extends Constant implements ConstantObject {
   private int stringIndex;

   public ConstantString(ConstantString var1) {
      this(var1.getStringIndex());
   }

   ConstantString(DataInput var1) throws IOException {
      this(var1.readUnsignedShort());
   }

   public ConstantString(int var1) {
      super((byte)8);
      this.stringIndex = var1;
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitConstantString(this);
   }

   @Override
   public void dump(DataOutputStream var1) throws IOException {
      var1.writeByte(super.getTag());
      var1.writeShort(this.stringIndex);
   }

   public String getBytes(ConstantPool var1) {
      return (String)this.getConstantValue(var1);
   }

   @Override
   public Object getConstantValue(ConstantPool var1) {
      return var1.getConstantUtf8(this.stringIndex).getBytes();
   }

   public int getStringIndex() {
      return this.stringIndex;
   }

   public void setStringIndex(int var1) {
      this.stringIndex = var1;
   }

   @Override
   public String toString() {
      return super.toString() + "(stringIndex = " + this.stringIndex + ")";
   }
}
