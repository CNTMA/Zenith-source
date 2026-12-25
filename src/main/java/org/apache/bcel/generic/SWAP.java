package org.apache.bcel.generic;

public class SWAP extends StackInstruction implements StackConsumer, StackProducer {
   public SWAP() {
      super((short)95);
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitStackConsumer(this);
      var1.visitStackProducer(this);
      var1.visitStackInstruction(this);
      var1.visitSWAP(this);
   }
}
