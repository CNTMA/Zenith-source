package org.apache.bcel.generic;

import java.io.DataOutputStream;
import java.io.IOException;
import org.apache.bcel.ExceptionConst;
import org.apache.bcel.classfile.ConstantInvokeDynamic;
import org.apache.bcel.classfile.ConstantNameAndType;
import org.apache.bcel.classfile.ConstantPool;
import org.apache.bcel.util.ByteSequence;

public class INVOKEDYNAMIC extends InvokeInstruction {
   INVOKEDYNAMIC() {
   }

   public INVOKEDYNAMIC(int var1) {
      super((short)186, var1);
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitExceptionThrower(this);
      var1.visitTypedInstruction(this);
      var1.visitStackConsumer(this);
      var1.visitStackProducer(this);
      var1.visitLoadClass(this);
      var1.visitCPInstruction(this);
      var1.visitFieldOrMethod(this);
      var1.visitInvokeInstruction(this);
      var1.visitINVOKEDYNAMIC(this);
   }

   @Override
   public void dump(DataOutputStream var1) throws IOException {
      var1.writeByte(super.getOpcode());
      var1.writeShort(super.getIndex());
      var1.writeByte(0);
      var1.writeByte(0);
   }

   @Override
   public String getClassName(ConstantPoolGen var1) {
      ConstantPool var2 = var1.getConstantPool();
      ConstantInvokeDynamic var3 = var2.getConstant(super.getIndex(), (byte)18, ConstantInvokeDynamic.class);
      return var2.getConstant(var3.getNameAndTypeIndex(), ConstantNameAndType.class).getName(var2);
   }

   @Override
   public Class<?>[] getExceptions() {
      return ExceptionConst.createExceptions(
         ExceptionConst.EXCS.EXCS_INTERFACE_METHOD_RESOLUTION,
         ExceptionConst.UNSATISFIED_LINK_ERROR,
         ExceptionConst.ABSTRACT_METHOD_ERROR,
         ExceptionConst.ILLEGAL_ACCESS_ERROR,
         ExceptionConst.INCOMPATIBLE_CLASS_CHANGE_ERROR
      );
   }

   @Override
   public ReferenceType getReferenceType(ConstantPoolGen var1) {
      return new ObjectType(Object.class.getName());
   }

   @Override
   protected void initFromFile(ByteSequence var1, boolean var2) throws IOException {
      super.initFromFile(var1, var2);
      super.setLength(5);
      var1.readByte();
      var1.readByte();
   }
}
