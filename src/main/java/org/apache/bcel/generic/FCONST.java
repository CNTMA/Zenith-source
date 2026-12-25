package org.apache.bcel.generic;

public class FCONST extends Instruction implements ConstantPushInstruction {
   private float value;

   FCONST() {
   }

   public FCONST(float var1) {
      super((short)11, (short)1);
      if (var1 == 0.0) {
         super.setOpcode((short)11);
      } else if (var1 == 1.0) {
         super.setOpcode((short)12);
      } else {
         if (var1 != 2.0) {
            throw new ClassGenException("FCONST can be used only for 0.0, 1.0 and 2.0: " + var1);
         }

         super.setOpcode((short)13);
      }

      this.value = var1;
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitPushInstruction(this);
      var1.visitStackProducer(this);
      var1.visitTypedInstruction(this);
      var1.visitConstantPushInstruction(this);
      var1.visitFCONST(this);
   }

   @Override
   public Type getType(ConstantPoolGen var1) {
      return Type.FLOAT;
   }

   @Override
   public Number getValue() {
      return this.value;
   }
}
