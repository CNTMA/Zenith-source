package org.apache.bcel.generic;

import org.apache.bcel.classfile.ConstantCP;
import org.apache.bcel.classfile.ConstantNameAndType;
import org.apache.bcel.classfile.ConstantPool;
import org.apache.bcel.classfile.ConstantUtf8;

public abstract class NameSignatureInstruction extends CPInstruction {
   public NameSignatureInstruction() {
   }

   public NameSignatureInstruction(short var1, int var2) {
      super(var1, var2);
   }

   public String getName(ConstantPoolGen var1) {
      ConstantPool var2 = var1.getConstantPool();
      ConstantNameAndType var3 = this.getNameAndType(var1);
      return var2.<ConstantUtf8>getConstant(var3.getNameIndex()).getBytes();
   }

   public ConstantNameAndType getNameAndType(ConstantPoolGen var1) {
      ConstantPool var2 = var1.getConstantPool();
      ConstantCP var3 = var2.getConstant(super.getIndex());
      return var2.getConstant(var3.getNameAndTypeIndex());
   }

   public String getSignature(ConstantPoolGen var1) {
      ConstantPool var2 = var1.getConstantPool();
      ConstantNameAndType var3 = this.getNameAndType(var1);
      return var2.<ConstantUtf8>getConstant(var3.getSignatureIndex()).getBytes();
   }
}
