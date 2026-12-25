package org.apache.bcel.classfile;

import java.io.DataInput;
import java.io.DataOutputStream;
import java.io.IOException;

public final class ConstantFloat extends Constant implements ConstantObject {
   private float bytes;

   public ConstantFloat(ConstantFloat var1) {
      this(var1.getBytes());
   }

   ConstantFloat(DataInput var1) throws IOException {
      this(var1.readFloat());
   }

   public ConstantFloat(float var1) {
      super((byte)4);
      this.bytes = var1;
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitConstantFloat(this);
   }

   @Override
   public void dump(DataOutputStream var1) throws IOException {
      var1.writeByte(super.getTag());
      var1.writeFloat(this.bytes);
   }

   public float getBytes() {
      return this.bytes;
   }

   @Override
   public Object getConstantValue(ConstantPool var1) {
      return this.bytes;
   }

   public void setBytes(float var1) {
      this.bytes = var1;
   }

   @Override
   public String toString() {
      return super.toString() + "(bytes = " + this.bytes + ")";
   }
}
