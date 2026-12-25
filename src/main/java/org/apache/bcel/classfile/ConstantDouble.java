package org.apache.bcel.classfile;

import java.io.DataInput;
import java.io.DataOutputStream;
import java.io.IOException;

public final class ConstantDouble extends Constant implements ConstantObject {
   private double bytes;

   public ConstantDouble(ConstantDouble var1) {
      this(var1.getBytes());
   }

   ConstantDouble(DataInput var1) throws IOException {
      this(var1.readDouble());
   }

   public ConstantDouble(double var1) {
      super((byte)6);
      this.bytes = var1;
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitConstantDouble(this);
   }

   @Override
   public void dump(DataOutputStream var1) throws IOException {
      var1.writeByte(super.getTag());
      var1.writeDouble(this.bytes);
   }

   public double getBytes() {
      return this.bytes;
   }

   @Override
   public Object getConstantValue(ConstantPool var1) {
      return this.bytes;
   }

   public void setBytes(double var1) {
      this.bytes = var1;
   }

   @Override
   public String toString() {
      return super.toString() + "(bytes = " + this.bytes + ")";
   }
}
