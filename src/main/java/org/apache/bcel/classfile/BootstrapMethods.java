package org.apache.bcel.classfile;

import java.io.DataInput;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.Iterator;
import java.util.stream.Stream;

public class BootstrapMethods extends Attribute implements Iterable<BootstrapMethod> {
   private BootstrapMethod[] bootstrapMethods;

   public BootstrapMethods(BootstrapMethods var1) {
      this(var1.getNameIndex(), var1.getLength(), var1.getBootstrapMethods(), var1.getConstantPool());
   }

   public BootstrapMethods(int var1, int var2, BootstrapMethod[] var3, ConstantPool var4) {
      super((byte)20, var1, var2, var4);
      this.bootstrapMethods = var3;
   }

   BootstrapMethods(int var1, int var2, DataInput var3, ConstantPool var4) throws IOException {
      this(var1, var2, (BootstrapMethod[])null, var4);
      int var5 = var3.readUnsignedShort();
      this.bootstrapMethods = new BootstrapMethod[var5];

      for (int var6 = 0; var6 < var5; var6++) {
         this.bootstrapMethods[var6] = new BootstrapMethod(var3);
      }
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitBootstrapMethods(this);
   }

   public BootstrapMethods copy(ConstantPool var1) {
      BootstrapMethods var2 = (BootstrapMethods)this.clone();
      var2.bootstrapMethods = new BootstrapMethod[this.bootstrapMethods.length];

      for (int var3 = 0; var3 < this.bootstrapMethods.length; var3++) {
         var2.bootstrapMethods[var3] = this.bootstrapMethods[var3].copy();
      }

      var2.setConstantPool(var1);
      return var2;
   }

   @Override
   public final void dump(DataOutputStream var1) throws IOException {
      super.dump(var1);
      var1.writeShort(this.bootstrapMethods.length);

      for (BootstrapMethod var5 : this.bootstrapMethods) {
         var5.dump(var1);
      }
   }

   public final BootstrapMethod[] getBootstrapMethods() {
      return this.bootstrapMethods;
   }

   @Override
   public Iterator<BootstrapMethod> iterator() {
      return Stream.of(this.bootstrapMethods).iterator();
   }

   public final void setBootstrapMethods(BootstrapMethod[] var1) {
      this.bootstrapMethods = var1;
   }

   @Override
   public final String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("BootstrapMethods(");
      var1.append(this.bootstrapMethods.length);
      var1.append("):");

      for (int var2 = 0; var2 < this.bootstrapMethods.length; var2++) {
         var1.append("\n");
         int var3 = var1.length();
         var1.append("  ").append(var2).append(": ");
         int var4 = var1.length() - var3;
         String[] var5 = this.bootstrapMethods[var2].toString(super.getConstantPool()).split("\\r?\\n");
         var1.append(var5[0]);

         for (int var6 = 1; var6 < var5.length; var6++) {
            var1.append("\n").append("          ", 0, var4).append(var5[var6]);
         }
      }

      return var1.toString();
   }
}
