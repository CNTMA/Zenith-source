package org.apache.bcel.classfile;

import java.io.DataInput;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.Arrays;
import org.apache.commons.lang3.ArrayUtils;

public final class NestMembers extends Attribute {
   private int[] classes;

   NestMembers(int var1, int var2, DataInput var3, ConstantPool var4) throws IOException {
      this(var1, var2, (int[])null, var4);
      int var5 = var3.readUnsignedShort();
      this.classes = new int[var5];

      for (int var6 = 0; var6 < var5; var6++) {
         this.classes[var6] = var3.readUnsignedShort();
      }
   }

   public NestMembers(int var1, int var2, int[] var3, ConstantPool var4) {
      super((byte)26, var1, var2, var4);
      this.classes = var3 != null ? var3 : ArrayUtils.EMPTY_INT_ARRAY;
   }

   public NestMembers(NestMembers var1) {
      this(var1.getNameIndex(), var1.getLength(), var1.getClasses(), var1.getConstantPool());
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitNestMembers(this);
   }

   @Override
   public Attribute copy(ConstantPool var1) {
      NestMembers var2 = (NestMembers)this.clone();
      if (this.classes != null) {
         var2.classes = (int[])this.classes.clone();
      }

      var2.setConstantPool(var1);
      return var2;
   }

   @Override
   public void dump(DataOutputStream var1) throws IOException {
      super.dump(var1);
      var1.writeShort(this.classes.length);

      for (int var5 : this.classes) {
         var1.writeShort(var5);
      }
   }

   public int[] getClasses() {
      return this.classes;
   }

   public String[] getClassNames() {
      String[] var1 = new String[this.classes.length];
      Arrays.setAll(var1, var1x -> Utility.pathToPackage(super.getConstantPool().getConstantString(this.classes[var1x], (byte)7)));
      return var1;
   }

   public int getNumberClasses() {
      return this.classes == null ? 0 : this.classes.length;
   }

   public void setClasses(int[] var1) {
      this.classes = var1 != null ? var1 : ArrayUtils.EMPTY_INT_ARRAY;
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("NestMembers(");
      var1.append(this.classes.length);
      var1.append("):\n");

      for (int var5 : this.classes) {
         String var6 = super.getConstantPool().getConstantString(var5, (byte)7);
         var1.append("  ").append(Utility.compactClassName(var6, false)).append("\n");
      }

      return var1.substring(0, var1.length() - 1);
   }
}
