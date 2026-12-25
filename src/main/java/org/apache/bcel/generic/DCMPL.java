package org.apache.bcel.generic;

public class DCMPL extends Instruction implements StackConsumer, StackProducer, TypedInstruction {
   public DCMPL() {
      super((short)151, (short)1);
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitTypedInstruction(this);
      var1.visitStackProducer(this);
      var1.visitStackConsumer(this);
      var1.visitDCMPL(this);
   }

   @Override
   public Type getType(ConstantPoolGen var1) {
      return Type.DOUBLE;
   }
}
