package org.apache.bcel.generic;

import java.io.DataOutputStream;
import java.io.IOException;
import org.apache.bcel.ExceptionConst;
import org.apache.bcel.classfile.ConstantPool;
import org.apache.bcel.util.ByteSequence;

public class MULTIANEWARRAY extends CPInstruction implements AllocationInstruction, ExceptionThrower, LoadClass {
   private short dimensions;

   MULTIANEWARRAY() {
   }

   public MULTIANEWARRAY(int var1, short var2) {
      super((short)197, var1);
      if (var2 < 1) {
         throw new ClassGenException("Invalid dimensions value: " + var2);
      }

      this.dimensions = var2;
      super.setLength(4);
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitLoadClass(this);
      var1.visitAllocationInstruction(this);
      var1.visitExceptionThrower(this);
      var1.visitTypedInstruction(this);
      var1.visitCPInstruction(this);
      var1.visitMULTIANEWARRAY(this);
   }

   @Override
   public int consumeStack(ConstantPoolGen var1) {
      return this.dimensions;
   }

   @Override
   public void dump(DataOutputStream var1) throws IOException {
      var1.writeByte(super.getOpcode());
      var1.writeShort(super.getIndex());
      var1.writeByte(this.dimensions);
   }

   public final short getDimensions() {
      return this.dimensions;
   }

   @Override
   public Class<?>[] getExceptions() {
      return ExceptionConst.createExceptions(
         ExceptionConst.EXCS.EXCS_CLASS_AND_INTERFACE_RESOLUTION, ExceptionConst.ILLEGAL_ACCESS_ERROR, ExceptionConst.NEGATIVE_ARRAY_SIZE_EXCEPTION
      );
   }

   @Override
   public ObjectType getLoadClassType(ConstantPoolGen var1) {
      Type var2 = this.getType(var1);
      if (var2 instanceof ArrayType) {
         var2 = ((ArrayType)var2).getBasicType();
      }

      return var2 instanceof ObjectType ? (ObjectType)var2 : null;
   }

   @Override
   protected void initFromFile(ByteSequence var1, boolean var2) throws IOException {
      super.initFromFile(var1, var2);
      this.dimensions = var1.readByte();
      super.setLength(4);
   }

   @Override
   public String toString(boolean var1) {
      return super.toString(var1) + " " + super.getIndex() + " " + this.dimensions;
   }

   @Override
   public String toString(ConstantPool var1) {
      return super.toString(var1) + " " + this.dimensions;
   }
}
