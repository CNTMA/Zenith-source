package org.apache.bcel.classfile;

import java.io.DataInput;
import java.io.DataOutputStream;
import java.io.IOException;

public final class ConstantMethodHandle extends Constant {
   private int referenceKind;
   private int referenceIndex;

   public ConstantMethodHandle(ConstantMethodHandle var1) {
      this(var1.getReferenceKind(), var1.getReferenceIndex());
   }

   ConstantMethodHandle(DataInput var1) throws IOException {
      this(var1.readUnsignedByte(), var1.readUnsignedShort());
   }

   public ConstantMethodHandle(int var1, int var2) {
      super((byte)15);
      this.referenceKind = var1;
      this.referenceIndex = var2;
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitConstantMethodHandle(this);
   }

   @Override
   public void dump(DataOutputStream var1) throws IOException {
      var1.writeByte(super.getTag());
      var1.writeByte(this.referenceKind);
      var1.writeShort(this.referenceIndex);
   }

   public int getReferenceIndex() {
      return this.referenceIndex;
   }

   public int getReferenceKind() {
      return this.referenceKind;
   }

   public void setReferenceIndex(int var1) {
      this.referenceIndex = var1;
   }

   public void setReferenceKind(int var1) {
      this.referenceKind = var1;
   }

   @Override
   public String toString() {
      return super.toString() + "(referenceKind = " + this.referenceKind + ", referenceIndex = " + this.referenceIndex + ")";
   }
}
