package org.apache.bcel.classfile;

import java.io.DataInput;
import java.io.IOException;

public final class ConstantFieldref extends ConstantCP {
   public ConstantFieldref(ConstantFieldref var1) {
      super((byte)9, var1.getClassIndex(), var1.getNameAndTypeIndex());
   }

   ConstantFieldref(DataInput var1) throws IOException {
      super((byte)9, var1);
   }

   public ConstantFieldref(int var1, int var2) {
      super((byte)9, var1, var2);
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitConstantFieldref(this);
   }
}
