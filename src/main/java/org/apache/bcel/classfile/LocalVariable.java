package org.apache.bcel.classfile;

import java.io.DataInput;
import java.io.DataOutputStream;
import java.io.IOException;
import org.apache.bcel.Constants;

public final class LocalVariable implements Cloneable, Constants, Node {
   private int startPc;
   private int length;
   private int nameIndex;
   private int signatureIndex;
   private int index;
   private ConstantPool constantPool;
   private int origIndex;

   LocalVariable(DataInput var1, ConstantPool var2) throws IOException {
      this(var1.readUnsignedShort(), var1.readUnsignedShort(), var1.readUnsignedShort(), var1.readUnsignedShort(), var1.readUnsignedShort(), var2);
   }

   public LocalVariable(int var1, int var2, int var3, int var4, int var5, ConstantPool var6) {
      this.startPc = var1;
      this.length = var2;
      this.nameIndex = var3;
      this.signatureIndex = var4;
      this.index = var5;
      this.constantPool = var6;
      this.origIndex = var5;
   }

   public LocalVariable(int var1, int var2, int var3, int var4, int var5, ConstantPool var6, int var7) {
      this.startPc = var1;
      this.length = var2;
      this.nameIndex = var3;
      this.signatureIndex = var4;
      this.index = var5;
      this.constantPool = var6;
      this.origIndex = var7;
   }

   public LocalVariable(LocalVariable var1) {
      this(var1.getStartPC(), var1.getLength(), var1.getNameIndex(), var1.getSignatureIndex(), var1.getIndex(), var1.getConstantPool());
      this.origIndex = var1.getOrigIndex();
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitLocalVariable(this);
   }

   public LocalVariable copy() {
      try {
         return (LocalVariable)this.clone();
      } catch (CloneNotSupportedException var2) {
         return null;
      }
   }

   public void dump(DataOutputStream var1) throws IOException {
      var1.writeShort(this.startPc);
      var1.writeShort(this.length);
      var1.writeShort(this.nameIndex);
      var1.writeShort(this.signatureIndex);
      var1.writeShort(this.index);
   }

   public ConstantPool getConstantPool() {
      return this.constantPool;
   }

   public int getIndex() {
      return this.index;
   }

   public int getLength() {
      return this.length;
   }

   public String getName() {
      return this.constantPool.getConstantUtf8(this.nameIndex).getBytes();
   }

   public int getNameIndex() {
      return this.nameIndex;
   }

   public int getOrigIndex() {
      return this.origIndex;
   }

   public String getSignature() {
      return this.constantPool.getConstantUtf8(this.signatureIndex).getBytes();
   }

   public int getSignatureIndex() {
      return this.signatureIndex;
   }

   public int getStartPC() {
      return this.startPc;
   }

   public void setConstantPool(ConstantPool var1) {
      this.constantPool = var1;
   }

   public void setIndex(int var1) {
      this.index = var1;
   }

   public void setLength(int var1) {
      this.length = var1;
   }

   public void setNameIndex(int var1) {
      this.nameIndex = var1;
   }

   public void setSignatureIndex(int var1) {
      this.signatureIndex = var1;
   }

   public void setStartPC(int var1) {
      this.startPc = var1;
   }

   @Override
   public String toString() {
      return this.toStringShared(false);
   }

   String toStringShared(boolean var1) {
      String var2 = this.getName();
      String var3 = Utility.signatureToString(this.getSignature(), false);
      String var4 = "LocalVariable" + (var1 ? "Types" : "");
      return var4 + "(startPc = " + this.startPc + ", length = " + this.length + ", index = " + this.index + ":" + var3 + " " + var2 + ")";
   }
}
