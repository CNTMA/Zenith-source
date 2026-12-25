package org.apache.bcel.generic;

public class FLOAD extends LoadInstruction {
   FLOAD() {
      super((short)23, (short)34);
   }

   public FLOAD(int var1) {
      super((short)23, (short)34, var1);
   }

   @Override
   public void accept(Visitor var1) {
      super.accept(var1);
      var1.visitFLOAD(this);
   }
}
