package org.apache.bcel.classfile;

import java.io.DataInput;
import java.io.DataOutputStream;
import java.io.IOException;

public final class ConstantInteger extends Constant implements ConstantObject {
   private int bytes;

   public ConstantInteger(ConstantInteger var1) {
      this(var1.getBytes());
   }

   ConstantInteger(DataInput var1) throws IOException {
      this(var1.readInt());
   }

   public ConstantInteger(int var1) {
      super((byte)3);
      this.bytes = var1;
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitConstantInteger(this);
   }

   @Override
   public void dump(DataOutputStream var1) throws IOException {
      var1.writeByte(super.getTag());
      var1.writeInt(this.bytes);
   }

   public int getBytes() {
      return this.bytes;
   }

   @Override
   public Object getConstantValue(ConstantPool var1) {
      return this.bytes;
   }

   public void setBytes(int var1) {
      this.bytes = var1;
   }

   @Override
   public String toString() {
      return super.toString() + "(bytes = " + this.bytes + ")";
   }
}
