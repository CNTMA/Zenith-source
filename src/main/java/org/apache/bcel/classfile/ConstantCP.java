package org.apache.bcel.classfile;

import java.io.DataInput;
import java.io.DataOutputStream;
import java.io.IOException;

public abstract class ConstantCP extends Constant {
   @java.lang.Deprecated
   protected int class_index;
   @java.lang.Deprecated
   protected int name_and_type_index;

   ConstantCP(byte var1, DataInput var2) throws IOException {
      this(var1, var2.readUnsignedShort(), var2.readUnsignedShort());
   }

   protected ConstantCP(byte var1, int var2, int var3) {
      super(var1);
      this.class_index = var2;
      this.name_and_type_index = var3;
   }

   public ConstantCP(ConstantCP var1) {
      this(var1.getTag(), var1.getClassIndex(), var1.getNameAndTypeIndex());
   }

   @Override
   public final void dump(DataOutputStream var1) throws IOException {
      var1.writeByte(super.getTag());
      var1.writeShort(this.class_index);
      var1.writeShort(this.name_and_type_index);
   }

   public String getClass(ConstantPool var1) {
      return var1.constantToString(this.class_index, (byte)7);
   }

   public final int getClassIndex() {
      return this.class_index;
   }

   public final int getNameAndTypeIndex() {
      return this.name_and_type_index;
   }

   public final void setClassIndex(int var1) {
      this.class_index = var1;
   }

   public final void setNameAndTypeIndex(int var1) {
      this.name_and_type_index = var1;
   }

   @Override
   public String toString() {
      return super.toString() + "(class_index = " + this.class_index + ", name_and_type_index = " + this.name_and_type_index + ")";
   }
}
