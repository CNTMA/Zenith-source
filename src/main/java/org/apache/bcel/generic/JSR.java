package org.apache.bcel.generic;

import java.io.DataOutputStream;
import java.io.IOException;

public class JSR extends JsrInstruction implements VariableLengthInstruction {
   JSR() {
   }

   public JSR(InstructionHandle var1) {
      super((short)168, var1);
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitStackProducer(this);
      var1.visitVariableLengthInstruction(this);
      var1.visitBranchInstruction(this);
      var1.visitJsrInstruction(this);
      var1.visitJSR(this);
   }

   @Override
   public void dump(DataOutputStream var1) throws IOException {
      super.setIndex(this.getTargetOffset());
      if (super.getOpcode() == 168) {
         super.dump(var1);
      } else {
         super.setIndex(this.getTargetOffset());
         var1.writeByte(super.getOpcode());
         var1.writeInt(super.getIndex());
      }
   }

   @Override
   protected int updatePosition(int var1, int var2) {
      int var3 = this.getTargetOffset();
      this.setPosition(this.getPosition() + var1);
      if (Math.abs(var3) >= 32767 - var2) {
         super.setOpcode((short)201);
         short var4 = (short)super.getLength();
         super.setLength(5);
         return super.getLength() - var4;
      } else {
         return 0;
      }
   }
}
