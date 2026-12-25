package org.apache.bcel.classfile;

import java.io.DataInput;
import java.io.IOException;

public final class ConstantInterfaceMethodref extends ConstantCP {
   public ConstantInterfaceMethodref(ConstantInterfaceMethodref var1) {
      super((byte)11, var1.getClassIndex(), var1.getNameAndTypeIndex());
   }

   ConstantInterfaceMethodref(DataInput var1) throws IOException {
      super((byte)11, var1);
   }

   public ConstantInterfaceMethodref(int var1, int var2) {
      super((byte)11, var1, var2);
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitConstantInterfaceMethodref(this);
   }
}
