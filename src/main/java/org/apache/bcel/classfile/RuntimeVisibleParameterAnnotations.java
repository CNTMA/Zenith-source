package org.apache.bcel.classfile;

import java.io.DataInput;
import java.io.IOException;

public class RuntimeVisibleParameterAnnotations extends ParameterAnnotations {
   public RuntimeVisibleParameterAnnotations(int var1, int var2, DataInput var3, ConstantPool var4) throws IOException {
      super((byte)14, var1, var2, var3, var4);
   }
}
