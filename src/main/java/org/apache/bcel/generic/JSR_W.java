package org.apache.bcel.generic;

import java.io.DataOutputStream;
import java.io.IOException;
import org.apache.bcel.util.ByteSequence;

public class JSR_W extends JsrInstruction {
   JSR_W() {
   }

   public JSR_W(InstructionHandle var1) {
      super((short)201, var1);
      super.setLength(5);
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitStackProducer(this);
      var1.visitBranchInstruction(this);
      var1.visitJsrInstruction(this);
      var1.visitJSR_W(this);
   }

   @Override
   public void dump(DataOutputStream var1) throws IOException {
      super.setIndex(this.getTargetOffset());
      var1.writeByte(super.getOpcode());
      var1.writeInt(super.getIndex());
   }

   @Override
   protected void initFromFile(ByteSequence var1, boolean var2) throws IOException {
      super.setIndex(var1.readInt());
      super.setLength(5);
   }
}
