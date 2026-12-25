package org.apache.bcel.classfile;

import java.io.DataInput;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.Arrays;

public class BootstrapMethod implements Cloneable {
   private int bootstrapMethodRef;
   private int[] bootstrapArguments;

   public BootstrapMethod(BootstrapMethod var1) {
      this(var1.getBootstrapMethodRef(), var1.getBootstrapArguments());
   }

   BootstrapMethod(DataInput var1) throws IOException {
      this(var1.readUnsignedShort(), var1.readUnsignedShort());

      for (int var2 = 0; var2 < this.bootstrapArguments.length; var2++) {
         this.bootstrapArguments[var2] = var1.readUnsignedShort();
      }
   }

   private BootstrapMethod(int var1, int var2) {
      this(var1, new int[var2]);
   }

   public BootstrapMethod(int var1, int[] var2) {
      this.bootstrapMethodRef = var1;
      this.bootstrapArguments = var2;
   }

   public BootstrapMethod copy() {
      try {
         return (BootstrapMethod)this.clone();
      } catch (CloneNotSupportedException var2) {
         return null;
      }
   }

   public final void dump(DataOutputStream var1) throws IOException {
      var1.writeShort(this.bootstrapMethodRef);
      var1.writeShort(this.bootstrapArguments.length);

      for (int var5 : this.bootstrapArguments) {
         var1.writeShort(var5);
      }
   }

   public int[] getBootstrapArguments() {
      return this.bootstrapArguments;
   }

   public int getBootstrapMethodRef() {
      return this.bootstrapMethodRef;
   }

   public int getNumBootstrapArguments() {
      return this.bootstrapArguments.length;
   }

   public void setBootstrapArguments(int[] var1) {
      this.bootstrapArguments = var1;
   }

   public void setBootstrapMethodRef(int var1) {
      this.bootstrapMethodRef = var1;
   }

   @Override
   public final String toString() {
      return "BootstrapMethod(" + this.bootstrapMethodRef + ", " + this.bootstrapArguments.length + ", " + Arrays.toString(this.bootstrapArguments) + ")";
   }

   public final String toString(ConstantPool var1) {
      StringBuilder var2 = new StringBuilder();
      String var3 = var1.constantToString(this.bootstrapMethodRef, (byte)15);
      var2.append(Utility.compactClassName(var3, false));
      int var4 = this.bootstrapArguments.length;
      if (var4 > 0) {
         var2.append("\nMethod Arguments:");

         for (int var5 = 0; var5 < var4; var5++) {
            var2.append("\n  ").append(var5).append(": ");
            var2.append(var1.constantToString(var1.getConstant(this.bootstrapArguments[var5])));
         }
      }

      return var2.toString();
   }
}
