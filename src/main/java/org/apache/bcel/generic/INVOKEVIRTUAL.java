package org.apache.bcel.generic;

import java.io.DataOutputStream;
import java.io.IOException;
import org.apache.bcel.ExceptionConst;

public class INVOKEVIRTUAL extends InvokeInstruction {
   INVOKEVIRTUAL() {
   }

   public INVOKEVIRTUAL(int var1) {
      super((short)182, var1);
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
      var1.visitINVOKEVIRTUAL(this);
   }

   @Override
   public void dump(DataOutputStream var1) throws IOException {
      var1.writeByte(super.getOpcode());
      var1.writeShort(super.getIndex());
   }

   @Override
   public Class<?>[] getExceptions() {
      return ExceptionConst.createExceptions(
         ExceptionConst.EXCS.EXCS_FIELD_AND_METHOD_RESOLUTION,
         ExceptionConst.NULL_POINTER_EXCEPTION,
         ExceptionConst.INCOMPATIBLE_CLASS_CHANGE_ERROR,
         ExceptionConst.ABSTRACT_METHOD_ERROR,
         ExceptionConst.UNSATISFIED_LINK_ERROR
      );
   }
}
