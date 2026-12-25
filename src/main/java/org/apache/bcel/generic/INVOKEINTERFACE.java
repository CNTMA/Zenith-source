package org.apache.bcel.generic;

import java.io.DataOutputStream;
import java.io.IOException;
import org.apache.bcel.ExceptionConst;
import org.apache.bcel.classfile.ConstantPool;
import org.apache.bcel.util.ByteSequence;

public final class INVOKEINTERFACE extends InvokeInstruction {
   private int nargs;

   INVOKEINTERFACE() {
   }

   public INVOKEINTERFACE(int var1, int var2) {
      super((short)185, var1);
      super.setLength(5);
      if (var2 < 1) {
         throw new ClassGenException("Number of arguments must be > 0 " + var2);
      }

      this.nargs = var2;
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
      var1.visitINVOKEINTERFACE(this);
   }

   @Override
   public int consumeStack(ConstantPoolGen var1) {
      return this.nargs;
   }

   @Override
   public void dump(DataOutputStream var1) throws IOException {
      var1.writeByte(super.getOpcode());
      var1.writeShort(super.getIndex());
      var1.writeByte(this.nargs);
      var1.writeByte(0);
   }

   public int getCount() {
      return this.nargs;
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
   protected void initFromFile(ByteSequence var1, boolean var2) throws IOException {
      super.initFromFile(var1, var2);
      super.setLength(5);
      this.nargs = var1.readUnsignedByte();
      var1.readByte();
   }

   @Override
   public String toString(ConstantPool var1) {
      return super.toString(var1) + " " + this.nargs;
   }
}
