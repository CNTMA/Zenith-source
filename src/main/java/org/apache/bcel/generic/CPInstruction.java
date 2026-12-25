package org.apache.bcel.generic;

import java.io.DataOutputStream;
import java.io.IOException;
import org.apache.bcel.Const;
import org.apache.bcel.classfile.Constant;
import org.apache.bcel.classfile.ConstantClass;
import org.apache.bcel.classfile.ConstantPool;
import org.apache.bcel.util.ByteSequence;

public abstract class CPInstruction extends Instruction implements IndexedInstruction, TypedInstruction {
   @Deprecated
   protected int index;

   CPInstruction() {
   }

   protected CPInstruction(short var1, int var2) {
      super(var1, (short)3);
      this.setIndex(var2);
   }

   @Override
   public void dump(DataOutputStream var1) throws IOException {
      var1.writeByte(super.getOpcode());
      var1.writeShort(this.index);
   }

   @Override
   public final int getIndex() {
      return this.index;
   }

   @Override
   public Type getType(ConstantPoolGen var1) {
      ConstantPool var2 = var1.getConstantPool();
      String var3 = var2.getConstantString(this.index, (byte)7);
      if (!var3.startsWith("[")) {
         var3 = "L" + var3 + ";";
      }

      return Type.getType(var3);
   }

   @Override
   protected void initFromFile(ByteSequence var1, boolean var2) throws IOException {
      this.setIndex(var1.readUnsignedShort());
      super.setLength(3);
   }

   @Override
   public void setIndex(int var1) {
      if (var1 < 0) {
         throw new ClassGenException("Negative index value: " + var1);
      }

      this.index = var1;
   }

   @Override
   public String toString(boolean var1) {
      return super.toString(var1) + " " + this.index;
   }

   @Override
   public String toString(ConstantPool var1) {
      Constant var2 = var1.getConstant(this.index);
      String var3 = var1.constantToString(var2);
      if (var2 instanceof ConstantClass) {
         var3 = var3.replace('.', '/');
      }

      return Const.getOpcodeName(super.getOpcode()) + " " + var3;
   }
}
