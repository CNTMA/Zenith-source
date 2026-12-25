package org.apache.bcel.classfile;

import java.io.DataInput;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.stream.Stream;

public class LocalVariableTypeTable extends Attribute implements Iterable<LocalVariable> {
   private LocalVariable[] localVariableTypeTable;

   LocalVariableTypeTable(int var1, int var2, DataInput var3, ConstantPool var4) throws IOException {
      this(var1, var2, (LocalVariable[])null, var4);
      int var5 = var3.readUnsignedShort();
      this.localVariableTypeTable = new LocalVariable[var5];

      for (int var6 = 0; var6 < var5; var6++) {
         this.localVariableTypeTable[var6] = new LocalVariable(var3, var4);
      }
   }

   public LocalVariableTypeTable(int var1, int var2, LocalVariable[] var3, ConstantPool var4) {
      super((byte)17, var1, var2, var4);
      this.localVariableTypeTable = var3;
   }

   public LocalVariableTypeTable(LocalVariableTypeTable var1) {
      this(var1.getNameIndex(), var1.getLength(), var1.getLocalVariableTypeTable(), var1.getConstantPool());
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitLocalVariableTypeTable(this);
   }

   @Override
   public Attribute copy(ConstantPool var1) {
      LocalVariableTypeTable var2 = (LocalVariableTypeTable)this.clone();
      var2.localVariableTypeTable = new LocalVariable[this.localVariableTypeTable.length];
      Arrays.setAll(var2.localVariableTypeTable, var1x -> this.localVariableTypeTable[var1x].copy());
      var2.setConstantPool(var1);
      return var2;
   }

   @Override
   public final void dump(DataOutputStream var1) throws IOException {
      super.dump(var1);
      var1.writeShort(this.localVariableTypeTable.length);

      for (LocalVariable var5 : this.localVariableTypeTable) {
         var5.dump(var1);
      }
   }

   public final LocalVariable getLocalVariable(int var1) {
      for (LocalVariable var5 : this.localVariableTypeTable) {
         if (var5.getIndex() == var1) {
            return var5;
         }
      }

      return null;
   }

   public final LocalVariable[] getLocalVariableTypeTable() {
      return this.localVariableTypeTable;
   }

   public final int getTableLength() {
      return this.localVariableTypeTable == null ? 0 : this.localVariableTypeTable.length;
   }

   @Override
   public Iterator<LocalVariable> iterator() {
      return Stream.of(this.localVariableTypeTable).iterator();
   }

   public final void setLocalVariableTable(LocalVariable[] var1) {
      this.localVariableTypeTable = var1;
   }

   @Override
   public final String toString() {
      StringBuilder var1 = new StringBuilder();

      for (int var2 = 0; var2 < this.localVariableTypeTable.length; var2++) {
         var1.append(this.localVariableTypeTable[var2].toStringShared(true));
         if (var2 < this.localVariableTypeTable.length - 1) {
            var1.append('\n');
         }
      }

      return var1.toString();
   }
}
