package org.apache.bcel.classfile;

import java.io.DataInput;
import java.io.IOException;

public final class ConstantInvokeDynamic extends ConstantCP {
   public ConstantInvokeDynamic(ConstantInvokeDynamic var1) {
      this(var1.getBootstrapMethodAttrIndex(), var1.getNameAndTypeIndex());
   }

   ConstantInvokeDynamic(DataInput var1) throws IOException {
      this(var1.readShort(), var1.readShort());
   }

   public ConstantInvokeDynamic(int var1, int var2) {
      super((byte)18, var1, var2);
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitConstantInvokeDynamic(this);
   }

   public int getBootstrapMethodAttrIndex() {
      return super.getClassIndex();
   }

   @Override
   public String toString() {
      return super.toString().replace("class_index", "bootstrap_method_attr_index");
   }
}
