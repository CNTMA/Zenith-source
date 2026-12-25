package org.apache.bcel.generic;

public abstract class StoreInstruction extends LocalVariableInstruction implements PopInstruction {
   StoreInstruction(short var1, short var2) {
      super(var1, var2);
   }

   protected StoreInstruction(short var1, short var2, int var3) {
      super(var1, var2, var3);
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitStackConsumer(this);
      var1.visitPopInstruction(this);
      var1.visitTypedInstruction(this);
      var1.visitLocalVariableInstruction(this);
      var1.visitStoreInstruction(this);
   }
}
