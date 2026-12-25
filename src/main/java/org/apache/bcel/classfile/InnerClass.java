package org.apache.bcel.classfile;

import java.io.DataInput;
import java.io.DataOutputStream;
import java.io.IOException;

public final class InnerClass implements Cloneable, Node {
   private int innerClassIndex;
   private int outerClassIndex;
   private int innerNameIndex;
   private int innerAccessFlags;

   InnerClass(DataInput var1) throws IOException {
      this(var1.readUnsignedShort(), var1.readUnsignedShort(), var1.readUnsignedShort(), var1.readUnsignedShort());
   }

   public InnerClass(InnerClass var1) {
      this(var1.getInnerClassIndex(), var1.getOuterClassIndex(), var1.getInnerNameIndex(), var1.getInnerAccessFlags());
   }

   public InnerClass(int var1, int var2, int var3, int var4) {
      this.innerClassIndex = var1;
      this.outerClassIndex = var2;
      this.innerNameIndex = var3;
      this.innerAccessFlags = var4;
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitInnerClass(this);
   }

   public InnerClass copy() {
      try {
         return (InnerClass)this.clone();
      } catch (CloneNotSupportedException var2) {
         return null;
      }
   }

   public void dump(DataOutputStream var1) throws IOException {
      var1.writeShort(this.innerClassIndex);
      var1.writeShort(this.outerClassIndex);
      var1.writeShort(this.innerNameIndex);
      var1.writeShort(this.innerAccessFlags);
   }

   public int getInnerAccessFlags() {
      return this.innerAccessFlags;
   }

   public int getInnerClassIndex() {
      return this.innerClassIndex;
   }

   public int getInnerNameIndex() {
      return this.innerNameIndex;
   }

   public int getOuterClassIndex() {
      return this.outerClassIndex;
   }

   public void setInnerAccessFlags(int var1) {
      this.innerAccessFlags = var1;
   }

   public void setInnerClassIndex(int var1) {
      this.innerClassIndex = var1;
   }

   public void setInnerNameIndex(int var1) {
      this.innerNameIndex = var1;
   }

   public void setOuterClassIndex(int var1) {
      this.outerClassIndex = var1;
   }

   @Override
   public String toString() {
      return "InnerClass(" + this.innerClassIndex + ", " + this.outerClassIndex + ", " + this.innerNameIndex + ", " + this.innerAccessFlags + ")";
   }

   public String toString(ConstantPool var1) {
      String var4 = var1.getConstantString(this.innerClassIndex, (byte)7);
      var4 = Utility.compactClassName(var4, false);
      String var6;
      if (this.outerClassIndex != 0) {
         var6 = var1.getConstantString(this.outerClassIndex, (byte)7);
         var6 = " of class " + Utility.compactClassName(var6, false);
      } else {
         var6 = "";
      }

      String var3;
      if (this.innerNameIndex != 0) {
         var3 = var1.getConstantUtf8(this.innerNameIndex).getBytes();
      } else {
         var3 = "(anonymous)";
      }

      String var5 = Utility.accessToString(this.innerAccessFlags, true);
      var5 = var5.isEmpty() ? "" : var5 + " ";
      return "  " + var5 + var3 + "=class " + var4 + var6;
   }
}
