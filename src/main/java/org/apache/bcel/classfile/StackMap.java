package org.apache.bcel.classfile;

import java.io.DataInput;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.Arrays;

public final class StackMap extends Attribute {
   private StackMapEntry[] table;

   StackMap(int var1, int var2, DataInput var3, ConstantPool var4) throws IOException {
      this(var1, var2, (StackMapEntry[])null, var4);
      int var5 = var3.readUnsignedShort();
      this.table = new StackMapEntry[var5];

      for (int var6 = 0; var6 < var5; var6++) {
         this.table[var6] = new StackMapEntry(var3, var4);
      }
   }

   public StackMap(int var1, int var2, StackMapEntry[] var3, ConstantPool var4) {
      super((byte)11, var1, var2, var4);
      this.table = var3;
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitStackMap(this);
   }

   @Override
   public Attribute copy(ConstantPool var1) {
      StackMap var2 = (StackMap)this.clone();
      var2.table = new StackMapEntry[this.table.length];
      Arrays.setAll(var2.table, var1x -> this.table[var1x].copy());
      var2.setConstantPool(var1);
      return var2;
   }

   @Override
   public void dump(DataOutputStream var1) throws IOException {
      super.dump(var1);
      var1.writeShort(this.table.length);

      for (StackMapEntry var5 : this.table) {
         var5.dump(var1);
      }
   }

   public int getMapLength() {
      return this.table == null ? 0 : this.table.length;
   }

   public StackMapEntry[] getStackMap() {
      return this.table;
   }

   public void setStackMap(StackMapEntry[] var1) {
      this.table = var1;
      int var2 = 2;

      for (StackMapEntry var6 : var1) {
         var2 += var6.getMapEntrySize();
      }

      this.setLength(var2);
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder("StackMap(");
      int var2 = -1;

      for (int var3 = 0; var3 < this.table.length; var3++) {
         var2 = this.table[var3].getByteCodeOffset() + var2 + 1;
         var1.append(String.format("%n@%03d %s", var2, this.table[var3]));
         if (var3 < this.table.length - 1) {
            var1.append(", ");
         }
      }

      var1.append(')');
      return var1.toString();
   }
}
