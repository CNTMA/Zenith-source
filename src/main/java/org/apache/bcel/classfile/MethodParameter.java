package org.apache.bcel.classfile;

import java.io.DataInput;
import java.io.DataOutputStream;
import java.io.IOException;

public class MethodParameter implements Cloneable {
   private int nameIndex;
   private int accessFlags;

   public MethodParameter() {
   }

   MethodParameter(DataInput var1) throws IOException {
      this.nameIndex = var1.readUnsignedShort();
      this.accessFlags = var1.readUnsignedShort();
   }

   public void accept(Visitor var1) {
      var1.visitMethodParameter(this);
   }

   public MethodParameter copy() {
      try {
         return (MethodParameter)this.clone();
      } catch (CloneNotSupportedException var2) {
         return null;
      }
   }

   public final void dump(DataOutputStream var1) throws IOException {
      var1.writeShort(this.nameIndex);
      var1.writeShort(this.accessFlags);
   }

   public int getAccessFlags() {
      return this.accessFlags;
   }

   public int getNameIndex() {
      return this.nameIndex;
   }

   public String getParameterName(ConstantPool var1) {
      return this.nameIndex == 0 ? null : var1.getConstantUtf8(this.nameIndex).getBytes();
   }

   public boolean isFinal() {
      return (this.accessFlags & 16) != 0;
   }

   public boolean isMandated() {
      return (this.accessFlags & -32768) != 0;
   }

   public boolean isSynthetic() {
      return (this.accessFlags & 4096) != 0;
   }

   public void setAccessFlags(int var1) {
      this.accessFlags = var1;
   }

   public void setNameIndex(int var1) {
      this.nameIndex = var1;
   }
}
