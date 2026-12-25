package org.apache.bcel.classfile;

import java.io.DataInput;
import java.io.DataOutputStream;
import java.io.IOException;

public final class ModuleOpens implements Cloneable, Node {
   private final int opensIndex;
   private final int opensFlags;
   private final int opensToCount;
   private final int[] opensToIndex;

   ModuleOpens(DataInput var1) throws IOException {
      this.opensIndex = var1.readUnsignedShort();
      this.opensFlags = var1.readUnsignedShort();
      this.opensToCount = var1.readUnsignedShort();
      this.opensToIndex = new int[this.opensToCount];

      for (int var2 = 0; var2 < this.opensToCount; var2++) {
         this.opensToIndex[var2] = var1.readUnsignedShort();
      }
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitModuleOpens(this);
   }

   public ModuleOpens copy() {
      try {
         return (ModuleOpens)this.clone();
      } catch (CloneNotSupportedException var2) {
         return null;
      }
   }

   public void dump(DataOutputStream var1) throws IOException {
      var1.writeShort(this.opensIndex);
      var1.writeShort(this.opensFlags);
      var1.writeShort(this.opensToCount);

      for (int var5 : this.opensToIndex) {
         var1.writeShort(var5);
      }
   }

   @Override
   public String toString() {
      return "opens(" + this.opensIndex + ", " + this.opensFlags + ", " + this.opensToCount + ", ...)";
   }

   public String toString(ConstantPool var1) {
      StringBuilder var2 = new StringBuilder();
      String var3 = var1.constantToString(this.opensIndex, (byte)20);
      var2.append(Utility.compactClassName(var3, false));
      var2.append(", ").append(String.format("%04x", this.opensFlags));
      var2.append(", to(").append(this.opensToCount).append("):\n");

      for (int var7 : this.opensToIndex) {
         String var8 = var1.getConstantString(var7, (byte)19);
         var2.append("      ").append(Utility.compactClassName(var8, false)).append("\n");
      }

      return var2.substring(0, var2.length() - 1);
   }
}
