package org.apache.bcel.generic;

public class LCONST extends Instruction implements ConstantPushInstruction {
   private long value;

   LCONST() {
   }

   public LCONST(long var1) {
      super((short)9, (short)1);
      if (var1 == 0L) {
         super.setOpcode((short)9);
      } else {
         if (var1 != 1L) {
            throw new ClassGenException("LCONST can be used only for 0 and 1: " + var1);
         }

         super.setOpcode((short)10);
      }

      this.value = var1;
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitPushInstruction(this);
      var1.visitStackProducer(this);
      var1.visitTypedInstruction(this);
      var1.visitConstantPushInstruction(this);
      var1.visitLCONST(this);
   }

   @Override
   public Type getType(ConstantPoolGen var1) {
      return Type.LONG;
   }

   @Override
   public Number getValue() {
      return this.value;
   }
}
