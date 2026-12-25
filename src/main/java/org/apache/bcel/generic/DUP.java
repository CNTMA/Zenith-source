package org.apache.bcel.generic;

public class DUP extends StackInstruction implements PushInstruction {
   public DUP() {
      super((short)89);
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitStackProducer(this);
      var1.visitPushInstruction(this);
      var1.visitStackInstruction(this);
      var1.visitDUP(this);
   }
}
