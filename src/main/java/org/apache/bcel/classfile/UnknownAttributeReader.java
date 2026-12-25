package org.apache.bcel.classfile;

import java.io.DataInput;

public interface UnknownAttributeReader {
   Attribute createAttribute(int var1, int var2, DataInput var3, ConstantPool var4);
}
