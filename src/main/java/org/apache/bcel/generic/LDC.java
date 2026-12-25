package org.apache.bcel.generic;

import java.io.DataOutputStream;
import java.io.IOException;
import org.apache.bcel.ExceptionConst;
import org.apache.bcel.classfile.Constant;
import org.apache.bcel.classfile.ConstantClass;
import org.apache.bcel.classfile.ConstantFloat;
import org.apache.bcel.classfile.ConstantInteger;
import org.apache.bcel.classfile.ConstantString;
import org.apache.bcel.classfile.ConstantUtf8;
import org.apache.bcel.util.ByteSequence;

public class LDC extends CPInstruction implements ExceptionThrower, PushInstruction {
   LDC() {
   }

   public LDC(int var1) {
      super((short)19, var1);
      this.setSize();
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitStackProducer(this);
      var1.visitPushInstruction(this);
      var1.visitExceptionThrower(this);
      var1.visitTypedInstruction(this);
      var1.visitCPInstruction(this);
      var1.visitLDC(this);
   }

   @Override
   public void dump(DataOutputStream var1) throws IOException {
      var1.writeByte(super.getOpcode());
      if (super.getLength() == 2) {
         var1.writeByte(super.getIndex());
      } else {
         var1.writeShort(super.getIndex());
      }
   }

   @Override
   public Class<?>[] getExceptions() {
      return ExceptionConst.createExceptions(ExceptionConst.EXCS.EXCS_STRING_RESOLUTION);
   }

   @Override
   public Type getType(ConstantPoolGen var1) {
      switch (var1.getConstantPool().<Constant>getConstant(super.getIndex()).getTag()) {
         case 3:
            return Type.INT;
         case 4:
            return Type.FLOAT;
         case 5:
         case 6:
         default:
            throw new IllegalArgumentException("Unknown or invalid constant type at " + super.getIndex());
         case 7:
            return Type.CLASS;
         case 8:
            return Type.STRING;
      }
   }

   public Object getValue(ConstantPoolGen var1) {
      Constant var2 = var1.getConstantPool().getConstant(super.getIndex());
      switch (var2.getTag()) {
         case 3:
            return ((ConstantInteger)var2).getBytes();
         case 4:
            return ((ConstantFloat)var2).getBytes();
         case 5:
         case 6:
         default:
            throw new IllegalArgumentException("Unknown or invalid constant type at " + super.getIndex());
         case 7:
            int var4 = ((ConstantClass)var2).getNameIndex();
            var2 = var1.getConstantPool().getConstant(var4);
            return new ObjectType(((ConstantUtf8)var2).getBytes());
         case 8:
            int var3 = ((ConstantString)var2).getStringIndex();
            var2 = var1.getConstantPool().getConstant(var3);
            return ((ConstantUtf8)var2).getBytes();
      }
   }

   @Override
   protected void initFromFile(ByteSequence var1, boolean var2) throws IOException {
      super.setLength(2);
      super.setIndex(var1.readUnsignedByte());
   }

   @Override
   public final void setIndex(int var1) {
      super.setIndex(var1);
      this.setSize();
   }

   protected final void setSize() {
      if (super.getIndex() <= 255) {
         super.setOpcode((short)18);
         super.setLength(2);
      } else {
         super.setOpcode((short)19);
         super.setLength(3);
      }
   }
}
