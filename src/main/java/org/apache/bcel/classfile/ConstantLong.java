package org.apache.bcel.classfile;

import java.io.DataInput;
import java.io.DataOutputStream;
import java.io.IOException;

public final class ConstantLong extends Constant implements ConstantObject {
   private long bytes;

   public ConstantLong(ConstantLong var1) {
      this(var1.getBytes());
   }

   ConstantLong(DataInput var1) throws IOException {
      this(var1.readLong());
   }

   public ConstantLong(long var1) {
      super((byte)5);
      this.bytes = var1;
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitConstantLong(this);
   }

   @Override
   public void dump(DataOutputStream var1) throws IOException {
      var1.writeByte(super.getTag());
      var1.writeLong(this.bytes);
   }

   public long getBytes() {
      return this.bytes;
   }

   @Override
   public Object getConstantValue(ConstantPool var1) {
      return this.bytes;
   }

   public void setBytes(long var1) {
      this.bytes = var1;
   }

   @Override
   public String toString() {
      return super.toString() + "(bytes = " + this.bytes + ")";
   }
}
