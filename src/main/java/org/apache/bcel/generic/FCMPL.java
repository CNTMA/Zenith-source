package org.apache.bcel.generic;

public class FCMPL extends Instruction implements StackConsumer, StackProducer, TypedInstruction {
   public FCMPL() {
      super((short)149, (short)1);
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitTypedInstruction(this);
      var1.visitStackProducer(this);
      var1.visitStackConsumer(this);
      var1.visitFCMPL(this);
   }

   @Override
   public Type getType(ConstantPoolGen var1) {
      return Type.FLOAT;
   }
}
