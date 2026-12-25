package org.apache.bcel.classfile;

import java.io.DataOutputStream;
import java.io.IOException;

public class ClassElementValue extends ElementValue {
   private final int idx;

   public ClassElementValue(int var1, int var2, ConstantPool var3) {
      super(var1, var3);
      this.idx = var2;
   }

   @Override
   public void dump(DataOutputStream var1) throws IOException {
      var1.writeByte(super.getType());
      var1.writeShort(this.idx);
   }

   public String getClassString() {
      return super.getConstantPool().getConstantUtf8(this.idx).getBytes();
   }

   public int getIndex() {
      return this.idx;
   }

   @Override
   public String stringifyValue() {
      return super.getConstantPool().getConstantUtf8(this.idx).getBytes();
   }
}
