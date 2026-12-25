package org.apache.bcel.generic;

public class ASTORE extends StoreInstruction {
   ASTORE() {
      super((short)58, (short)75);
   }

   public ASTORE(int var1) {
      super((short)58, (short)75, var1);
   }

   @Override
   public void accept(Visitor var1) {
      super.accept(var1);
      var1.visitASTORE(this);
   }
}
