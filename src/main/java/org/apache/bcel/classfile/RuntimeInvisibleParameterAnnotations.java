package org.apache.bcel.classfile;

import java.io.DataInput;
import java.io.IOException;

public class RuntimeInvisibleParameterAnnotations extends ParameterAnnotations {
   public RuntimeInvisibleParameterAnnotations(int var1, int var2, DataInput var3, ConstantPool var4) throws IOException {
      super((byte)15, var1, var2, var3, var4);
   }
}
