package org.apache.bcel.generic;

import java.io.IOException;
import org.apache.bcel.util.ByteSequence;

public class LDC_W extends LDC {
   LDC_W() {
   }

   public LDC_W(int var1) {
      super(var1);
   }

   @Override
   protected void initFromFile(ByteSequence var1, boolean var2) throws IOException {
      this.setIndex(var1.readUnsignedShort());
      super.setOpcode((short)19);
      super.setLength(3);
   }
}
