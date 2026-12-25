package org.apache.bcel.classfile;

import java.io.DataInput;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.stream.Stream;

public class LocalVariableTable extends Attribute implements Iterable<LocalVariable> {
   private LocalVariable[] localVariableTable;

   LocalVariableTable(int var1, int var2, DataInput var3, ConstantPool var4) throws IOException {
      this(var1, var2, (LocalVariable[])null, var4);
      int var5 = var3.readUnsignedShort();
      this.localVariableTable = new LocalVariable[var5];

      for (int var6 = 0; var6 < var5; var6++) {
         this.localVariableTable[var6] = new LocalVariable(var3, var4);
      }
   }

   public LocalVariableTable(int var1, int var2, LocalVariable[] var3, ConstantPool var4) {
      super((byte)5, var1, var2, var4);
      this.localVariableTable = var3;
   }

   public LocalVariableTable(LocalVariableTable var1) {
      this(var1.getNameIndex(), var1.getLength(), var1.getLocalVariableTable(), var1.getConstantPool());
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitLocalVariableTable(this);
   }

   @Override
   public Attribute copy(ConstantPool var1) {
      LocalVariableTable var2 = (LocalVariableTable)this.clone();
      var2.localVariableTable = new LocalVariable[this.localVariableTable.length];
      Arrays.setAll(var2.localVariableTable, var1x -> this.localVariableTable[var1x].copy());
      var2.setConstantPool(var1);
      return var2;
   }

   @Override
   public final void dump(DataOutputStream var1) throws IOException {
      super.dump(var1);
      var1.writeShort(this.localVariableTable.length);

      for (LocalVariable var5 : this.localVariableTable) {
         var5.dump(var1);
      }
   }

   @java.lang.Deprecated
   public final LocalVariable getLocalVariable(int var1) {
      for (LocalVariable var5 : this.localVariableTable) {
         if (var5.getIndex() == var1) {
            return var5;
         }
      }

      return null;
   }

   public final LocalVariable getLocalVariable(int var1, int var2) {
      for (LocalVariable var6 : this.localVariableTable) {
         if (var6.getIndex() == var1) {
            int var7 = var6.getStartPC();
            int var8 = var7 + var6.getLength();
            if (var2 >= var7 && var2 <= var8) {
               return var6;
            }
         }
      }

      return null;
   }

   public final LocalVariable[] getLocalVariableTable() {
      return this.localVariableTable;
   }

   public final int getTableLength() {
      return this.localVariableTable == null ? 0 : this.localVariableTable.length;
   }

   @Override
   public Iterator<LocalVariable> iterator() {
      return Stream.of(this.localVariableTable).iterator();
   }

   public final void setLocalVariableTable(LocalVariable[] var1) {
      this.localVariableTable = var1;
   }

   @Override
   public final String toString() {
      StringBuilder var1 = new StringBuilder();

      for (int var2 = 0; var2 < this.localVariableTable.length; var2++) {
         var1.append(this.localVariableTable[var2]);
         if (var2 < this.localVariableTable.length - 1) {
            var1.append('\n');
         }
      }

      return var1.toString();
   }
}
