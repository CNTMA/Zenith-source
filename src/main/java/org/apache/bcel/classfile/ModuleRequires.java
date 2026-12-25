package org.apache.bcel.classfile;

import java.io.DataInput;
import java.io.DataOutputStream;
import java.io.IOException;

public final class ModuleRequires implements Cloneable, Node {
   private final int requiresIndex;
   private final int requiresFlags;
   private final int requiresVersionIndex;

   ModuleRequires(DataInput var1) throws IOException {
      this.requiresIndex = var1.readUnsignedShort();
      this.requiresFlags = var1.readUnsignedShort();
      this.requiresVersionIndex = var1.readUnsignedShort();
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitModuleRequires(this);
   }

   public ModuleRequires copy() {
      try {
         return (ModuleRequires)this.clone();
      } catch (CloneNotSupportedException var2) {
         return null;
      }
   }

   public void dump(DataOutputStream var1) throws IOException {
      var1.writeShort(this.requiresIndex);
      var1.writeShort(this.requiresFlags);
      var1.writeShort(this.requiresVersionIndex);
   }

   @Override
   public String toString() {
      return "requires(" + this.requiresIndex + ", " + String.format("%04x", this.requiresFlags) + ", " + this.requiresVersionIndex + ")";
   }

   public String toString(ConstantPool var1) {
      StringBuilder var2 = new StringBuilder();
      String var3 = var1.constantToString(this.requiresIndex, (byte)19);
      var2.append(Utility.compactClassName(var3, false));
      var2.append(", ").append(String.format("%04x", this.requiresFlags));
      String var4 = this.requiresVersionIndex == 0 ? "0" : var1.getConstantString(this.requiresVersionIndex, (byte)1);
      var2.append(", ").append(var4);
      return var2.toString();
   }
}
