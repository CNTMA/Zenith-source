package org.apache.bcel.generic;

public class DLOAD extends LoadInstruction {
   DLOAD() {
      super((short)24, (short)38);
   }

   public DLOAD(int var1) {
      super((short)24, (short)38, var1);
   }

   @Override
   public void accept(Visitor var1) {
      super.accept(var1);
      var1.visitDLOAD(this);
   }
}
