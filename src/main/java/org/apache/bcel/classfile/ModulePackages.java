package org.apache.bcel.classfile;

import java.io.DataInput;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.Arrays;
import org.apache.commons.lang3.ArrayUtils;

public final class ModulePackages extends Attribute {
   private int[] packageIndexTable;

   ModulePackages(int var1, int var2, DataInput var3, ConstantPool var4) throws IOException {
      this(var1, var2, (int[])null, var4);
      int var5 = var3.readUnsignedShort();
      this.packageIndexTable = new int[var5];

      for (int var6 = 0; var6 < var5; var6++) {
         this.packageIndexTable[var6] = var3.readUnsignedShort();
      }
   }

   public ModulePackages(int var1, int var2, int[] var3, ConstantPool var4) {
      super((byte)23, var1, var2, var4);
      this.packageIndexTable = var3 != null ? var3 : ArrayUtils.EMPTY_INT_ARRAY;
   }

   public ModulePackages(ModulePackages var1) {
      this(var1.getNameIndex(), var1.getLength(), var1.getPackageIndexTable(), var1.getConstantPool());
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitModulePackages(this);
   }

   @Override
   public Attribute copy(ConstantPool var1) {
      ModulePackages var2 = (ModulePackages)this.clone();
      if (this.packageIndexTable != null) {
         var2.packageIndexTable = (int[])this.packageIndexTable.clone();
      }

      var2.setConstantPool(var1);
      return var2;
   }

   @Override
   public void dump(DataOutputStream var1) throws IOException {
      super.dump(var1);
      var1.writeShort(this.packageIndexTable.length);

      for (int var5 : this.packageIndexTable) {
         var1.writeShort(var5);
      }
   }

   public int getNumberOfPackages() {
      return this.packageIndexTable == null ? 0 : this.packageIndexTable.length;
   }

   public int[] getPackageIndexTable() {
      return this.packageIndexTable;
   }

   public String[] getPackageNames() {
      String[] var1 = new String[this.packageIndexTable.length];
      Arrays.setAll(var1, var1x -> Utility.pathToPackage(super.getConstantPool().getConstantString(this.packageIndexTable[var1x], (byte)20)));
      return var1;
   }

   public void setPackageIndexTable(int[] var1) {
      this.packageIndexTable = var1 != null ? var1 : ArrayUtils.EMPTY_INT_ARRAY;
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("ModulePackages(");
      var1.append(this.packageIndexTable.length);
      var1.append("):\n");

      for (int var5 : this.packageIndexTable) {
         String var6 = super.getConstantPool().getConstantString(var5, (byte)20);
         var1.append("  ").append(Utility.compactClassName(var6, false)).append("\n");
      }

      return var1.substring(0, var1.length() - 1);
   }
}
