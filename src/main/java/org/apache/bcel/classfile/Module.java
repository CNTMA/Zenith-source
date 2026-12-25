package org.apache.bcel.classfile;

import java.io.DataInput;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.Arrays;

public final class Module extends Attribute {
   private final int moduleNameIndex;
   private final int moduleFlags;
   private final int moduleVersionIndex;
   private ModuleRequires[] requiresTable;
   private ModuleExports[] exportsTable;
   private ModuleOpens[] opensTable;
   private final int usesCount;
   private final int[] usesIndex;
   private ModuleProvides[] providesTable;

   Module(int var1, int var2, DataInput var3, ConstantPool var4) throws IOException {
      super((byte)22, var1, var2, var4);
      this.moduleNameIndex = var3.readUnsignedShort();
      this.moduleFlags = var3.readUnsignedShort();
      this.moduleVersionIndex = var3.readUnsignedShort();
      int var5 = var3.readUnsignedShort();
      this.requiresTable = new ModuleRequires[var5];

      for (int var6 = 0; var6 < var5; var6++) {
         this.requiresTable[var6] = new ModuleRequires(var3);
      }

      int var10 = var3.readUnsignedShort();
      this.exportsTable = new ModuleExports[var10];

      for (int var7 = 0; var7 < var10; var7++) {
         this.exportsTable[var7] = new ModuleExports(var3);
      }

      int var11 = var3.readUnsignedShort();
      this.opensTable = new ModuleOpens[var11];

      for (int var8 = 0; var8 < var11; var8++) {
         this.opensTable[var8] = new ModuleOpens(var3);
      }

      this.usesCount = var3.readUnsignedShort();
      this.usesIndex = new int[this.usesCount];

      for (int var12 = 0; var12 < this.usesCount; var12++) {
         this.usesIndex[var12] = var3.readUnsignedShort();
      }

      int var13 = var3.readUnsignedShort();
      this.providesTable = new ModuleProvides[var13];

      for (int var9 = 0; var9 < var13; var9++) {
         this.providesTable[var9] = new ModuleProvides(var3);
      }
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitModule(this);
   }

   @Override
   public Attribute copy(ConstantPool var1) {
      Module var2 = (Module)this.clone();
      var2.requiresTable = new ModuleRequires[this.requiresTable.length];
      Arrays.setAll(var2.requiresTable, var1x -> this.requiresTable[var1x].copy());
      var2.exportsTable = new ModuleExports[this.exportsTable.length];
      Arrays.setAll(var2.exportsTable, var1x -> this.exportsTable[var1x].copy());
      var2.opensTable = new ModuleOpens[this.opensTable.length];
      Arrays.setAll(var2.opensTable, var1x -> this.opensTable[var1x].copy());
      var2.providesTable = new ModuleProvides[this.providesTable.length];
      Arrays.setAll(var2.providesTable, var1x -> this.providesTable[var1x].copy());
      var2.setConstantPool(var1);
      return var2;
   }

   @Override
   public void dump(DataOutputStream var1) throws IOException {
      super.dump(var1);
      var1.writeShort(this.moduleNameIndex);
      var1.writeShort(this.moduleFlags);
      var1.writeShort(this.moduleVersionIndex);
      var1.writeShort(this.requiresTable.length);

      for (ModuleRequires var5 : this.requiresTable) {
         var5.dump(var1);
      }

      var1.writeShort(this.exportsTable.length);

      for (ModuleExports var18 : this.exportsTable) {
         var18.dump(var1);
      }

      var1.writeShort(this.opensTable.length);

      for (ModuleOpens var19 : this.opensTable) {
         var19.dump(var1);
      }

      var1.writeShort(this.usesIndex.length);

      for (int var20 : this.usesIndex) {
         var1.writeShort(var20);
      }

      var1.writeShort(this.providesTable.length);

      for (ModuleProvides var21 : this.providesTable) {
         var21.dump(var1);
      }
   }

   public ModuleExports[] getExportsTable() {
      return this.exportsTable;
   }

   public ModuleOpens[] getOpensTable() {
      return this.opensTable;
   }

   public ModuleProvides[] getProvidesTable() {
      return this.providesTable;
   }

   public ModuleRequires[] getRequiresTable() {
      return this.requiresTable;
   }

   @Override
   public String toString() {
      ConstantPool var1 = super.getConstantPool();
      StringBuilder var2 = new StringBuilder();
      var2.append("Module:\n");
      var2.append("  name:    ").append(Utility.pathToPackage(var1.getConstantString(this.moduleNameIndex, (byte)19))).append("\n");
      var2.append("  flags:   ").append(String.format("%04x", this.moduleFlags)).append("\n");
      String var3 = this.moduleVersionIndex == 0 ? "0" : var1.getConstantString(this.moduleVersionIndex, (byte)1);
      var2.append("  version: ").append(var3).append("\n");
      var2.append("  requires(").append(this.requiresTable.length).append("):\n");

      for (ModuleRequires var7 : this.requiresTable) {
         var2.append("    ").append(var7.toString(var1)).append("\n");
      }

      var2.append("  exports(").append(this.exportsTable.length).append("):\n");

      for (ModuleExports var21 : this.exportsTable) {
         var2.append("    ").append(var21.toString(var1)).append("\n");
      }

      var2.append("  opens(").append(this.opensTable.length).append("):\n");

      for (ModuleOpens var22 : this.opensTable) {
         var2.append("    ").append(var22.toString(var1)).append("\n");
      }

      var2.append("  uses(").append(this.usesIndex.length).append("):\n");

      for (int var23 : this.usesIndex) {
         String var8 = var1.getConstantString(var23, (byte)7);
         var2.append("    ").append(Utility.compactClassName(var8, false)).append("\n");
      }

      var2.append("  provides(").append(this.providesTable.length).append("):\n");

      for (ModuleProvides var24 : this.providesTable) {
         var2.append("    ").append(var24.toString(var1)).append("\n");
      }

      return var2.substring(0, var2.length() - 1);
   }
}
