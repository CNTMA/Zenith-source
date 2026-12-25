package org.apache.bcel.classfile;

import java.io.DataInput;
import java.io.DataOutputStream;
import java.io.IOException;

public final class ModuleProvides implements Cloneable, Node {
   private final int providesIndex;
   private final int providesWithCount;
   private final int[] providesWithIndex;

   ModuleProvides(DataInput var1) throws IOException {
      this.providesIndex = var1.readUnsignedShort();
      this.providesWithCount = var1.readUnsignedShort();
      this.providesWithIndex = new int[this.providesWithCount];

      for (int var2 = 0; var2 < this.providesWithCount; var2++) {
         this.providesWithIndex[var2] = var1.readUnsignedShort();
      }
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitModuleProvides(this);
   }

   public ModuleProvides copy() {
      try {
         return (ModuleProvides)this.clone();
      } catch (CloneNotSupportedException var2) {
         return null;
      }
   }

   public void dump(DataOutputStream var1) throws IOException {
      var1.writeShort(this.providesIndex);
      var1.writeShort(this.providesWithCount);

      for (int var5 : this.providesWithIndex) {
         var1.writeShort(var5);
      }
   }

   @Override
   public String toString() {
      return "provides(" + this.providesIndex + ", " + this.providesWithCount + ", ...)";
   }

   public String toString(ConstantPool var1) {
      StringBuilder var2 = new StringBuilder();
      String var3 = var1.constantToString(this.providesIndex, (byte)7);
      var2.append(Utility.compactClassName(var3, false));
      var2.append(", with(").append(this.providesWithCount).append("):\n");

      for (int var7 : this.providesWithIndex) {
         String var8 = var1.getConstantString(var7, (byte)7);
         var2.append("      ").append(Utility.compactClassName(var8, false)).append("\n");
      }

      return var2.substring(0, var2.length() - 1);
   }
}
