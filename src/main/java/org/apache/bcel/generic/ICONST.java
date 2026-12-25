package org.apache.bcel.generic;

public class ICONST extends Instruction implements ConstantPushInstruction {
   private int value;

   ICONST() {
   }

   public ICONST(int var1) {
      super((short)3, (short)1);
      if (var1 >= -1 && var1 <= 5) {
         super.setOpcode((short)(3 + var1));
         this.value = var1;
      } else {
         throw new ClassGenException("ICONST can be used only for value between -1 and 5: " + var1);
      }
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitPushInstruction(this);
      var1.visitStackProducer(this);
      var1.visitTypedInstruction(this);
      var1.visitConstantPushInstruction(this);
      var1.visitICONST(this);
   }

   @Override
   public Type getType(ConstantPoolGen var1) {
      return Type.INT;
   }

   @Override
   public Number getValue() {
      return this.value;
   }
}
