package org.apache.bcel.classfile;

import java.io.DataInput;
import java.io.IOException;

public final class ConstantMethodref extends ConstantCP {
   public ConstantMethodref(ConstantMethodref var1) {
      super((byte)10, var1.getClassIndex(), var1.getNameAndTypeIndex());
   }

   ConstantMethodref(DataInput var1) throws IOException {
      super((byte)10, var1);
   }

   public ConstantMethodref(int var1, int var2) {
      super((byte)10, var1, var2);
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitConstantMethodref(this);
   }
}
