package org.apache.bcel.generic;

public abstract class LoadInstruction extends LocalVariableInstruction implements PushInstruction {
   LoadInstruction(short var1, short var2) {
      super(var1, var2);
   }

   protected LoadInstruction(short var1, short var2, int var3) {
      super(var1, var2, var3);
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitStackProducer(this);
      var1.visitPushInstruction(this);
      var1.visitTypedInstruction(this);
      var1.visitLocalVariableInstruction(this);
      var1.visitLoadInstruction(this);
   }
}
