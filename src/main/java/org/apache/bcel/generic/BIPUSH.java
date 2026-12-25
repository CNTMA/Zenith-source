package org.apache.bcel.generic;

import java.io.DataOutputStream;
import java.io.IOException;
import org.apache.bcel.util.ByteSequence;

public class BIPUSH extends Instruction implements ConstantPushInstruction {
   private byte b;

   BIPUSH() {
   }

   public BIPUSH(byte var1) {
      super((short)16, (short)2);
      this.b = var1;
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitPushInstruction(this);
      var1.visitStackProducer(this);
      var1.visitTypedInstruction(this);
      var1.visitConstantPushInstruction(this);
      var1.visitBIPUSH(this);
   }

   @Override
   public void dump(DataOutputStream var1) throws IOException {
      super.dump(var1);
      var1.writeByte(this.b);
   }

   @Override
   public Type getType(ConstantPoolGen var1) {
      return Type.BYTE;
   }

   @Override
   public Number getValue() {
      return Integer.valueOf(this.b);
   }

   @Override
   protected void initFromFile(ByteSequence var1, boolean var2) throws IOException {
      super.setLength(2);
      this.b = var1.readByte();
   }

   @Override
   public String toString(boolean var1) {
      return super.toString(var1) + " " + this.b;
   }
}
