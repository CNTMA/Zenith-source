package org.apache.bcel.generic;

public class DUP2 extends StackInstruction implements PushInstruction {
   public DUP2() {
      super((short)92);
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitStackProducer(this);
      var1.visitPushInstruction(this);
      var1.visitStackInstruction(this);
      var1.visitDUP2(this);
   }
}
