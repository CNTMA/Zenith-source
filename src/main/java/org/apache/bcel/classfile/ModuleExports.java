package org.apache.bcel.classfile;

import java.io.DataInput;
import java.io.DataOutputStream;
import java.io.IOException;

public final class ModuleExports implements Cloneable, Node {
   private final int exportsIndex;
   private final int exportsFlags;
   private final int exportsToCount;
   private final int[] exportsToIndex;

   ModuleExports(DataInput var1) throws IOException {
      this.exportsIndex = var1.readUnsignedShort();
      this.exportsFlags = var1.readUnsignedShort();
      this.exportsToCount = var1.readUnsignedShort();
      this.exportsToIndex = new int[this.exportsToCount];

      for (int var2 = 0; var2 < this.exportsToCount; var2++) {
         this.exportsToIndex[var2] = var1.readUnsignedShort();
      }
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitModuleExports(this);
   }

   public ModuleExports copy() {
      try {
         return (ModuleExports)this.clone();
      } catch (CloneNotSupportedException var2) {
         return null;
      }
   }

   public void dump(DataOutputStream var1) throws IOException {
      var1.writeShort(this.exportsIndex);
      var1.writeShort(this.exportsFlags);
      var1.writeShort(this.exportsToCount);

      for (int var5 : this.exportsToIndex) {
         var1.writeShort(var5);
      }
   }

   @Override
   public String toString() {
      return "exports(" + this.exportsIndex + ", " + this.exportsFlags + ", " + this.exportsToCount + ", ...)";
   }

   public String toString(ConstantPool var1) {
      StringBuilder var2 = new StringBuilder();
      String var3 = var1.constantToString(this.exportsIndex, (byte)20);
      var2.append(Utility.compactClassName(var3, false));
      var2.append(", ").append(String.format("%04x", this.exportsFlags));
      var2.append(", to(").append(this.exportsToCount).append("):\n");

      for (int var7 : this.exportsToIndex) {
         String var8 = var1.getConstantString(var7, (byte)19);
         var2.append("      ").append(Utility.compactClassName(var8, false)).append("\n");
      }

      return var2.substring(0, var2.length() - 1);
   }
}
