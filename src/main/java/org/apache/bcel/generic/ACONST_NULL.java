package org.apache.bcel.generic;

public class ACONST_NULL extends Instruction implements PushInstruction, TypedInstruction {
   public ACONST_NULL() {
      super((short)1, (short)1);
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitStackProducer(this);
      var1.visitPushInstruction(this);
      var1.visitTypedInstruction(this);
      var1.visitACONST_NULL(this);
   }

   @Override
   public Type getType(ConstantPoolGen var1) {
      return Type.NULL;
   }
}
