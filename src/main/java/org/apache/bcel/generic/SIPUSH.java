package org.apache.bcel.generic;

import java.io.DataOutputStream;
import java.io.IOException;
import org.apache.bcel.util.ByteSequence;

public class SIPUSH extends Instruction implements ConstantPushInstruction {
   private short b;

   SIPUSH() {
   }

   public SIPUSH(short var1) {
      super((short)17, (short)3);
      this.b = var1;
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitPushInstruction(this);
      var1.visitStackProducer(this);
      var1.visitTypedInstruction(this);
      var1.visitConstantPushInstruction(this);
      var1.visitSIPUSH(this);
   }

   @Override
   public void dump(DataOutputStream var1) throws IOException {
      super.dump(var1);
      var1.writeShort(this.b);
   }

   @Override
   public Type getType(ConstantPoolGen var1) {
      return Type.SHORT;
   }

   @Override
   public Number getValue() {
      return Integer.valueOf(this.b);
   }

   @Override
   protected void initFromFile(ByteSequence var1, boolean var2) throws IOException {
      super.setLength(3);
      this.b = var1.readShort();
   }

   @Override
   public String toString(boolean var1) {
      return super.toString(var1) + " " + this.b;
   }
}
