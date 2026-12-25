package org.apache.bcel.generic;

public class DCONST extends Instruction implements ConstantPushInstruction {
   private double value;

   DCONST() {
   }

   public DCONST(double var1) {
      super((short)14, (short)1);
      if (var1 == 0.0) {
         super.setOpcode((short)14);
      } else {
         if (var1 != 1.0) {
            throw new ClassGenException("DCONST can be used only for 0.0 and 1.0: " + var1);
         }

         super.setOpcode((short)15);
      }

      this.value = var1;
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitPushInstruction(this);
      var1.visitStackProducer(this);
      var1.visitTypedInstruction(this);
      var1.visitConstantPushInstruction(this);
      var1.visitDCONST(this);
   }

   @Override
   public Type getType(ConstantPoolGen var1) {
      return Type.DOUBLE;
   }

   @Override
   public Number getValue() {
      return this.value;
   }
}
