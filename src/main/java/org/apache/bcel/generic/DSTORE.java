package org.apache.bcel.generic;

public class DSTORE extends StoreInstruction {
   DSTORE() {
      super((short)57, (short)71);
   }

   public DSTORE(int var1) {
      super((short)57, (short)71, var1);
   }

   @Override
   public void accept(Visitor var1) {
      super.accept(var1);
      var1.visitDSTORE(this);
   }
}
