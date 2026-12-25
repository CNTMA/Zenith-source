package org.apache.bcel.classfile;

import java.io.DataInput;
import java.io.DataOutputStream;
import java.io.IOException;

public class RuntimeInvisibleAnnotations extends Annotations {
   public RuntimeInvisibleAnnotations(int var1, int var2, DataInput var3, ConstantPool var4) throws IOException {
      super((byte)13, var1, var2, var3, var4, false);
   }

   @Override
   public Attribute copy(ConstantPool var1) {
      return (Attribute)this.clone();
   }

   @Override
   public final void dump(DataOutputStream var1) throws IOException {
      super.dump(var1);
      this.writeAnnotations(var1);
   }
}
