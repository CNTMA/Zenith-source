package org.apache.bcel.generic;

public class LSTORE extends StoreInstruction {
   LSTORE() {
      super((short)55, (short)63);
   }

   public LSTORE(int var1) {
      super((short)55, (short)63, var1);
   }

   @Override
   public void accept(Visitor var1) {
      super.accept(var1);
      var1.visitLSTORE(this);
   }
}
