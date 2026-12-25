package org.apache.bcel.classfile;

import java.io.DataInput;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.Arrays;
import org.apache.commons.lang3.ArrayUtils;

public final class Code extends Attribute {
   private int maxStack;
   private int maxLocals;
   private byte[] code;
   private CodeException[] exceptionTable;
   private Attribute[] attributes;

   public Code(Code var1) {
      this(
         var1.getNameIndex(),
         var1.getLength(),
         var1.getMaxStack(),
         var1.getMaxLocals(),
         var1.getCode(),
         var1.getExceptionTable(),
         var1.getAttributes(),
         var1.getConstantPool()
      );
   }

   Code(int var1, int var2, DataInput var3, ConstantPool var4) throws IOException {
      this(var1, var2, var3.readUnsignedShort(), var3.readUnsignedShort(), (byte[])null, (CodeException[])null, (Attribute[])null, var4);
      int var5 = var3.readInt();
      this.code = new byte[var5];
      var3.readFully(this.code);
      int var6 = var3.readUnsignedShort();
      this.exceptionTable = new CodeException[var6];

      for (int var7 = 0; var7 < var6; var7++) {
         this.exceptionTable[var7] = new CodeException(var3);
      }

      int var9 = var3.readUnsignedShort();
      this.attributes = new Attribute[var9];

      for (int var8 = 0; var8 < var9; var8++) {
         this.attributes[var8] = Attribute.readAttribute(var3, var4);
      }

      super.setLength(var2);
   }

   public Code(int var1, int var2, int var3, int var4, byte[] var5, CodeException[] var6, Attribute[] var7, ConstantPool var8) {
      super((byte)2, var1, var2, var8);
      this.maxStack = var3;
      this.maxLocals = var4;
      this.code = var5 != null ? var5 : ArrayUtils.EMPTY_BYTE_ARRAY;
      this.exceptionTable = var6 != null ? var6 : CodeException.EMPTY_CODE_EXCEPTION_ARRAY;
      this.attributes = var7 != null ? var7 : EMPTY_ARRAY;
      super.setLength(this.calculateLength());
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitCode(this);
   }

   private int calculateLength() {
      int var1 = 0;
      if (this.attributes != null) {
         for (Attribute var5 : this.attributes) {
            var1 += var5.getLength() + 6;
         }
      }

      return var1 + this.getInternalLength();
   }

   @Override
   public Attribute copy(ConstantPool var1) {
      Code var2 = (Code)this.clone();
      if (this.code != null) {
         var2.code = (byte[])this.code.clone();
      }

      var2.setConstantPool(var1);
      var2.exceptionTable = new CodeException[this.exceptionTable.length];
      Arrays.setAll(var2.exceptionTable, var1x -> this.exceptionTable[var1x].copy());
      var2.attributes = new Attribute[this.attributes.length];
      Arrays.setAll(var2.attributes, var2x -> this.attributes[var2x].copy(var1));
      return var2;
   }

   @Override
   public void dump(DataOutputStream var1) throws IOException {
      super.dump(var1);
      var1.writeShort(this.maxStack);
      var1.writeShort(this.maxLocals);
      var1.writeInt(this.code.length);
      var1.write(this.code, 0, this.code.length);
      var1.writeShort(this.exceptionTable.length);

      for (CodeException var5 : this.exceptionTable) {
         var5.dump(var1);
      }

      var1.writeShort(this.attributes.length);

      for (Attribute var9 : this.attributes) {
         var9.dump(var1);
      }
   }

   public Attribute[] getAttributes() {
      return this.attributes;
   }

   public byte[] getCode() {
      return this.code;
   }

   public CodeException[] getExceptionTable() {
      return this.exceptionTable;
   }

   private int getInternalLength() {
      return 8 + this.code.length + 2 + 8 * (this.exceptionTable == null ? 0 : this.exceptionTable.length) + 2;
   }

   public LineNumberTable getLineNumberTable() {
      for (Attribute var4 : this.attributes) {
         if (var4 instanceof LineNumberTable) {
            return (LineNumberTable)var4;
         }
      }

      return null;
   }

   public LocalVariableTable getLocalVariableTable() {
      for (Attribute var4 : this.attributes) {
         if (var4 instanceof LocalVariableTable) {
            return (LocalVariableTable)var4;
         }
      }

      return null;
   }

   public int getMaxLocals() {
      return this.maxLocals;
   }

   public int getMaxStack() {
      return this.maxStack;
   }

   public void setAttributes(Attribute[] var1) {
      this.attributes = var1 != null ? var1 : EMPTY_ARRAY;
      super.setLength(this.calculateLength());
   }

   public void setCode(byte[] var1) {
      this.code = var1 != null ? var1 : ArrayUtils.EMPTY_BYTE_ARRAY;
      super.setLength(this.calculateLength());
   }

   public void setExceptionTable(CodeException[] var1) {
      this.exceptionTable = var1 != null ? var1 : CodeException.EMPTY_CODE_EXCEPTION_ARRAY;
      super.setLength(this.calculateLength());
   }

   public void setMaxLocals(int var1) {
      this.maxLocals = var1;
   }

   public void setMaxStack(int var1) {
      this.maxStack = var1;
   }

   @Override
   public String toString() {
      return this.toString(true);
   }

   public String toString(boolean var1) {
      StringBuilder var2 = new StringBuilder(100);
      var2.append("Code(maxStack = ")
         .append(this.maxStack)
         .append(", maxLocals = ")
         .append(this.maxLocals)
         .append(", code_length = ")
         .append(this.code.length)
         .append(")\n")
         .append(Utility.codeToString(this.code, super.getConstantPool(), 0, -1, var1));
      if (this.exceptionTable.length > 0) {
         var2.append("\nException handler(s) = \n").append("From\tTo\tHandler\tType\n");

         for (CodeException var6 : this.exceptionTable) {
            var2.append(var6.toString(super.getConstantPool(), var1)).append("\n");
         }
      }

      if (this.attributes.length > 0) {
         var2.append("\nAttribute(s) = ");

         for (Attribute var10 : this.attributes) {
            var2.append("\n").append(var10.getName()).append(":");
            var2.append("\n").append(var10);
         }
      }

      return var2.toString();
   }
}
