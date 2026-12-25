package org.apache.bcel.generic;

public class FSTORE extends StoreInstruction {
   FSTORE() {
      super((short)56, (short)67);
   }

   public FSTORE(int var1) {
      super((short)56, (short)67, var1);
   }

   @Override
   public void accept(Visitor var1) {
      super.accept(var1);
      var1.visitFSTORE(this);
   }
}
