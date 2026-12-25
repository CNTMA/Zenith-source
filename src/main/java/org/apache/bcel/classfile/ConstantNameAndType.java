package org.apache.bcel.classfile;

import java.io.DataInput;
import java.io.DataOutputStream;
import java.io.IOException;

public final class ConstantNameAndType extends Constant {
   private int nameIndex;
   private int signatureIndex;

   public ConstantNameAndType(ConstantNameAndType var1) {
      this(var1.getNameIndex(), var1.getSignatureIndex());
   }

   ConstantNameAndType(DataInput var1) throws IOException {
      this(var1.readUnsignedShort(), var1.readUnsignedShort());
   }

   public ConstantNameAndType(int var1, int var2) {
      super((byte)12);
      this.nameIndex = var1;
      this.signatureIndex = var2;
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitConstantNameAndType(this);
   }

   @Override
   public void dump(DataOutputStream var1) throws IOException {
      var1.writeByte(super.getTag());
      var1.writeShort(this.nameIndex);
      var1.writeShort(this.signatureIndex);
   }

   public String getName(ConstantPool var1) {
      return var1.constantToString(this.getNameIndex(), (byte)1);
   }

   public int getNameIndex() {
      return this.nameIndex;
   }

   public String getSignature(ConstantPool var1) {
      return var1.constantToString(this.getSignatureIndex(), (byte)1);
   }

   public int getSignatureIndex() {
      return this.signatureIndex;
   }

   public void setNameIndex(int var1) {
      this.nameIndex = var1;
   }

   public void setSignatureIndex(int var1) {
      this.signatureIndex = var1;
   }

   @Override
   public String toString() {
      return super.toString() + "(nameIndex = " + this.nameIndex + ", signatureIndex = " + this.signatureIndex + ")";
   }
}
