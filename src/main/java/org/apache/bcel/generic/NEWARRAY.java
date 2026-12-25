package org.apache.bcel.generic;

import java.io.DataOutputStream;
import java.io.IOException;
import org.apache.bcel.Const;
import org.apache.bcel.ExceptionConst;
import org.apache.bcel.util.ByteSequence;

public class NEWARRAY extends Instruction implements AllocationInstruction, ExceptionThrower, StackProducer {
   private byte type;

   NEWARRAY() {
   }

   public NEWARRAY(BasicType var1) {
      this(var1.getType());
   }

   public NEWARRAY(byte var1) {
      super((short)188, (short)2);
      this.type = var1;
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitAllocationInstruction(this);
      var1.visitExceptionThrower(this);
      var1.visitStackProducer(this);
      var1.visitNEWARRAY(this);
   }

   @Override
   public void dump(DataOutputStream var1) throws IOException {
      var1.writeByte(super.getOpcode());
      var1.writeByte(this.type);
   }

   @Override
   public Class<?>[] getExceptions() {
      return new Class[]{ExceptionConst.NEGATIVE_ARRAY_SIZE_EXCEPTION};
   }

   public final Type getType() {
      return new ArrayType(BasicType.getType(this.type), 1);
   }

   public final byte getTypecode() {
      return this.type;
   }

   @Override
   protected void initFromFile(ByteSequence var1, boolean var2) throws IOException {
      this.type = var1.readByte();
      super.setLength(2);
   }

   @Override
   public String toString(boolean var1) {
      return super.toString(var1) + " " + Const.getTypeName(this.type);
   }
}
