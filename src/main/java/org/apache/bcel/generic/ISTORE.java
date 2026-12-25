package org.apache.bcel.generic;

public class ISTORE extends StoreInstruction {
   ISTORE() {
      super((short)54, (short)59);
   }

   public ISTORE(int var1) {
      super((short)54, (short)59, var1);
   }

   @Override
   public void accept(Visitor var1) {
      super.accept(var1);
      var1.visitISTORE(this);
   }
}
