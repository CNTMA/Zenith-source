package org.apache.bcel.generic;

public class LLOAD extends LoadInstruction {
   LLOAD() {
      super((short)22, (short)30);
   }

   public LLOAD(int var1) {
      super((short)22, (short)30, var1);
   }

   @Override
   public void accept(Visitor var1) {
      super.accept(var1);
      var1.visitLLOAD(this);
   }
}
