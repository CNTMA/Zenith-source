package org.apache.bcel.classfile;

import java.io.DataInput;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.stream.Stream;

public final class LineNumberTable extends Attribute implements Iterable<LineNumber> {
   private static final int MAX_LINE_LENGTH = 72;
   private LineNumber[] lineNumberTable;

   LineNumberTable(int var1, int var2, DataInput var3, ConstantPool var4) throws IOException {
      this(var1, var2, (LineNumber[])null, var4);
      int var5 = var3.readUnsignedShort();
      this.lineNumberTable = new LineNumber[var5];

      for (int var6 = 0; var6 < var5; var6++) {
         this.lineNumberTable[var6] = new LineNumber(var3);
      }
   }

   public LineNumberTable(int var1, int var2, LineNumber[] var3, ConstantPool var4) {
      super((byte)4, var1, var2, var4);
      this.lineNumberTable = var3;
   }

   public LineNumberTable(LineNumberTable var1) {
      this(var1.getNameIndex(), var1.getLength(), var1.getLineNumberTable(), var1.getConstantPool());
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitLineNumberTable(this);
   }

   @Override
   public Attribute copy(ConstantPool var1) {
      LineNumberTable var2 = (LineNumberTable)this.clone();
      var2.lineNumberTable = new LineNumber[this.lineNumberTable.length];
      Arrays.setAll(var2.lineNumberTable, var1x -> this.lineNumberTable[var1x].copy());
      var2.setConstantPool(var1);
      return var2;
   }

   @Override
   public void dump(DataOutputStream var1) throws IOException {
      super.dump(var1);
      var1.writeShort(this.lineNumberTable.length);

      for (LineNumber var5 : this.lineNumberTable) {
         var5.dump(var1);
      }
   }

   public LineNumber[] getLineNumberTable() {
      return this.lineNumberTable;
   }

   public int getSourceLine(int var1) {
      int var2 = 0;
      int var3 = this.lineNumberTable.length - 1;
      if (var3 < 0) {
         return -1;
      }

      int var4 = -1;
      int var5 = -1;

      do {
         int var6 = var2 + var3 >>> 1;
         int var7 = this.lineNumberTable[var6].getStartPC();
         if (var7 == var1) {
            return this.lineNumberTable[var6].getLineNumber();
         }

         if (var1 < var7) {
            var3 = var6 - 1;
         } else {
            var2 = var6 + 1;
         }

         if (var7 < var1 && var7 > var5) {
            var5 = var7;
            var4 = var6;
         }
      } while (var2 <= var3);

      return var4 < 0 ? -1 : this.lineNumberTable[var4].getLineNumber();
   }

   public int getTableLength() {
      return this.lineNumberTable == null ? 0 : this.lineNumberTable.length;
   }

   @Override
   public Iterator<LineNumber> iterator() {
      return Stream.of(this.lineNumberTable).iterator();
   }

   public void setLineNumberTable(LineNumber[] var1) {
      this.lineNumberTable = var1;
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      StringBuilder var2 = new StringBuilder();
      String var3 = System.getProperty("line.separator", "\n");

      for (int var4 = 0; var4 < this.lineNumberTable.length; var4++) {
         var2.append(this.lineNumberTable[var4].toString());
         if (var4 < this.lineNumberTable.length - 1) {
            var2.append(", ");
         }

         if (var2.length() > 72 && var4 < this.lineNumberTable.length - 1) {
            var2.append(var3);
            var1.append(var2);
            var2.setLength(0);
         }
      }

      var1.append(var2);
      return var1.toString();
   }
}
