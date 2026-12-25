package org.apache.bcel.generic;

import org.apache.bcel.Const;
import org.apache.bcel.classfile.ConstantPool;

public abstract class FieldInstruction extends FieldOrMethod {
   FieldInstruction() {
   }

   protected FieldInstruction(short var1, int var2) {
      super(var1, var2);
   }

   public String getFieldName(ConstantPoolGen var1) {
      return this.getName(var1);
   }

   protected int getFieldSize(ConstantPoolGen var1) {
      return Type.size(Type.getTypeSize(this.getSignature(var1)));
   }

   public Type getFieldType(ConstantPoolGen var1) {
      return Type.getType(this.getSignature(var1));
   }

   @Override
   public Type getType(ConstantPoolGen var1) {
      return this.getFieldType(var1);
   }

   @Override
   public String toString(ConstantPool var1) {
      return Const.getOpcodeName(super.getOpcode()) + " " + var1.constantToString(super.getIndex(), (byte)9);
   }
}
