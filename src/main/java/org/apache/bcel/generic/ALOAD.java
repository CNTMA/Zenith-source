package org.apache.bcel.generic;

public class ALOAD extends LoadInstruction {
   ALOAD() {
      super((short)25, (short)42);
   }

   public ALOAD(int var1) {
      super((short)25, (short)42, var1);
   }

   @Override
   public void accept(Visitor var1) {
      super.accept(var1);
      var1.visitALOAD(this);
   }
}
