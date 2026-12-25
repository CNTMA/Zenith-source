package org.apache.bcel.classfile;

import java.io.DataInput;
import java.io.DataOutputStream;
import java.io.IOException;

public class EnclosingMethod extends Attribute {
   private int classIndex;
   private int methodIndex;

   EnclosingMethod(int var1, int var2, DataInput var3, ConstantPool var4) throws IOException {
      this(var1, var2, var3.readUnsignedShort(), var3.readUnsignedShort(), var4);
   }

   private EnclosingMethod(int var1, int var2, int var3, int var4, ConstantPool var5) {
      super((byte)18, var1, var2, var5);
      this.classIndex = var3;
      this.methodIndex = var4;
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitEnclosingMethod(this);
   }

   @Override
   public Attribute copy(ConstantPool var1) {
      return (Attribute)this.clone();
   }

   @Override
   public final void dump(DataOutputStream var1) throws IOException {
      super.dump(var1);
      var1.writeShort(this.classIndex);
      var1.writeShort(this.methodIndex);
   }

   public final ConstantClass getEnclosingClass() {
      return super.getConstantPool().getConstant(this.classIndex, (byte)7, ConstantClass.class);
   }

   public final int getEnclosingClassIndex() {
      return this.classIndex;
   }

   public final ConstantNameAndType getEnclosingMethod() {
      return this.methodIndex == 0 ? null : super.getConstantPool().getConstant(this.methodIndex, (byte)12, ConstantNameAndType.class);
   }

   public final int getEnclosingMethodIndex() {
      return this.methodIndex;
   }

   public final void setEnclosingClassIndex(int var1) {
      this.classIndex = var1;
   }

   public final void setEnclosingMethodIndex(int var1) {
      this.methodIndex = var1;
   }
}
