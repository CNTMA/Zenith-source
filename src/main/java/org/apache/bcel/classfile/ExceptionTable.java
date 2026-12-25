package org.apache.bcel.classfile;

import java.io.DataInput;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.Arrays;
import org.apache.commons.lang3.ArrayUtils;

public final class ExceptionTable extends Attribute {
   private int[] exceptionIndexTable;

   public ExceptionTable(ExceptionTable var1) {
      this(var1.getNameIndex(), var1.getLength(), var1.getExceptionIndexTable(), var1.getConstantPool());
   }

   ExceptionTable(int var1, int var2, DataInput var3, ConstantPool var4) throws IOException {
      this(var1, var2, (int[])null, var4);
      int var5 = var3.readUnsignedShort();
      this.exceptionIndexTable = new int[var5];

      for (int var6 = 0; var6 < var5; var6++) {
         this.exceptionIndexTable[var6] = var3.readUnsignedShort();
      }
   }

   public ExceptionTable(int var1, int var2, int[] var3, ConstantPool var4) {
      super((byte)3, var1, var2, var4);
      this.exceptionIndexTable = var3 != null ? var3 : ArrayUtils.EMPTY_INT_ARRAY;
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitExceptionTable(this);
   }

   @Override
   public Attribute copy(ConstantPool var1) {
      ExceptionTable var2 = (ExceptionTable)this.clone();
      if (this.exceptionIndexTable != null) {
         var2.exceptionIndexTable = (int[])this.exceptionIndexTable.clone();
      }

      var2.setConstantPool(var1);
      return var2;
   }

   @Override
   public void dump(DataOutputStream var1) throws IOException {
      super.dump(var1);
      var1.writeShort(this.exceptionIndexTable.length);

      for (int var5 : this.exceptionIndexTable) {
         var1.writeShort(var5);
      }
   }

   public int[] getExceptionIndexTable() {
      return this.exceptionIndexTable;
   }

   public String[] getExceptionNames() {
      String[] var1 = new String[this.exceptionIndexTable.length];
      Arrays.setAll(var1, var1x -> Utility.pathToPackage(super.getConstantPool().getConstantString(this.exceptionIndexTable[var1x], (byte)7)));
      return var1;
   }

   public int getNumberOfExceptions() {
      return this.exceptionIndexTable == null ? 0 : this.exceptionIndexTable.length;
   }

   public void setExceptionIndexTable(int[] var1) {
      this.exceptionIndexTable = var1 != null ? var1 : ArrayUtils.EMPTY_INT_ARRAY;
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("Exceptions: ");

      for (int var3 = 0; var3 < this.exceptionIndexTable.length; var3++) {
         String var2 = super.getConstantPool().getConstantString(this.exceptionIndexTable[var3], (byte)7);
         var1.append(Utility.compactClassName(var2, false));
         if (var3 < this.exceptionIndexTable.length - 1) {
            var1.append(", ");
         }
      }

      return var1.toString();
   }
}
