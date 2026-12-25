package org.apache.bcel.generic;

public class LCMP extends Instruction implements StackConsumer, StackProducer, TypedInstruction {
   public LCMP() {
      super((short)148, (short)1);
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitTypedInstruction(this);
      var1.visitStackProducer(this);
      var1.visitStackConsumer(this);
      var1.visitLCMP(this);
   }

   @Override
   public Type getType(ConstantPoolGen var1) {
      return Type.LONG;
   }
}
