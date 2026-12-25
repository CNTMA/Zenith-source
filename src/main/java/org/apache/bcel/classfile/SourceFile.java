package org.apache.bcel.classfile;

import java.io.DataInput;
import java.io.DataOutputStream;
import java.io.IOException;

public final class SourceFile extends Attribute {
   private int sourceFileIndex;

   SourceFile(int var1, int var2, DataInput var3, ConstantPool var4) throws IOException {
      this(var1, var2, var3.readUnsignedShort(), var4);
   }

   public SourceFile(int var1, int var2, int var3, ConstantPool var4) {
      super((byte)0, var1, var2, var4);
      this.sourceFileIndex = var3;
   }

   public SourceFile(SourceFile var1) {
      this(var1.getNameIndex(), var1.getLength(), var1.getSourceFileIndex(), var1.getConstantPool());
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitSourceFile(this);
   }

   @Override
   public Attribute copy(ConstantPool var1) {
      return (Attribute)this.clone();
   }

   @Override
   public void dump(DataOutputStream var1) throws IOException {
      super.dump(var1);
      var1.writeShort(this.sourceFileIndex);
   }

   public int getSourceFileIndex() {
      return this.sourceFileIndex;
   }

   public String getSourceFileName() {
      return super.getConstantPool().getConstantUtf8(this.sourceFileIndex).getBytes();
   }

   public void setSourceFileIndex(int var1) {
      this.sourceFileIndex = var1;
   }

   @Override
   public String toString() {
      return "SourceFile: " + this.getSourceFileName();
   }
}
