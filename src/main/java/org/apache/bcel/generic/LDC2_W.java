package org.apache.bcel.generic;

import org.apache.bcel.classfile.Constant;
import org.apache.bcel.classfile.ConstantDouble;
import org.apache.bcel.classfile.ConstantLong;

public class LDC2_W extends CPInstruction implements PushInstruction {
   LDC2_W() {
   }

   public LDC2_W(int var1) {
      super((short)20, var1);
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitStackProducer(this);
      var1.visitPushInstruction(this);
      var1.visitTypedInstruction(this);
      var1.visitCPInstruction(this);
      var1.visitLDC2_W(this);
   }

   @Override
   public Type getType(ConstantPoolGen var1) {
      switch (var1.getConstantPool().<Constant>getConstant(super.getIndex()).getTag()) {
         case 5:
            return Type.LONG;
         case 6:
            return Type.DOUBLE;
         default:
            throw new IllegalArgumentException("Unknown constant type " + super.getOpcode());
      }
   }

   public Number getValue(ConstantPoolGen var1) {
      Constant var2 = var1.getConstantPool().getConstant(super.getIndex());
      switch (var2.getTag()) {
         case 5:
            return ((ConstantLong)var2).getBytes();
         case 6:
            return ((ConstantDouble)var2).getBytes();
         default:
            throw new IllegalArgumentException("Unknown or invalid constant type at " + super.getIndex());
      }
   }
}
