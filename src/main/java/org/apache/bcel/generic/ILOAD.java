package org.apache.bcel.generic;

public class ILOAD extends LoadInstruction {
   ILOAD() {
      super((short)21, (short)26);
   }

   public ILOAD(int var1) {
      super((short)21, (short)26, var1);
   }

   @Override
   public void accept(Visitor var1) {
      super.accept(var1);
      var1.visitILOAD(this);
   }
}
