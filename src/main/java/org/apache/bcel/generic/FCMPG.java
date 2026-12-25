package org.apache.bcel.generic;

public class FCMPG extends Instruction implements StackConsumer, StackProducer, TypedInstruction {
   public FCMPG() {
      super((short)150, (short)1);
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitTypedInstruction(this);
      var1.visitStackProducer(this);
      var1.visitStackConsumer(this);
      var1.visitFCMPG(this);
   }

   @Override
   public Type getType(ConstantPoolGen var1) {
      return Type.FLOAT;
   }
}
