package org.apache.bcel.classfile;

import java.io.DataInput;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.stream.Stream;

public final class InnerClasses extends Attribute implements Iterable<InnerClass> {
   private static final InnerClass[] EMPTY_INNER_CLASSE_ARRAY = new InnerClass[0];
   private InnerClass[] innerClasses;

   public InnerClasses(InnerClasses var1) {
      this(var1.getNameIndex(), var1.getLength(), var1.getInnerClasses(), var1.getConstantPool());
   }

   InnerClasses(int var1, int var2, DataInput var3, ConstantPool var4) throws IOException {
      this(var1, var2, (InnerClass[])null, var4);
      int var5 = var3.readUnsignedShort();
      this.innerClasses = new InnerClass[var5];

      for (int var6 = 0; var6 < var5; var6++) {
         this.innerClasses[var6] = new InnerClass(var3);
      }
   }

   public InnerClasses(int var1, int var2, InnerClass[] var3, ConstantPool var4) {
      super((byte)6, var1, var2, var4);
      this.innerClasses = var3 != null ? var3 : EMPTY_INNER_CLASSE_ARRAY;
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitInnerClasses(this);
   }

   @Override
   public Attribute copy(ConstantPool var1) {
      InnerClasses var2 = (InnerClasses)this.clone();
      var2.innerClasses = new InnerClass[this.innerClasses.length];
      Arrays.setAll(var2.innerClasses, var1x -> this.innerClasses[var1x].copy());
      var2.setConstantPool(var1);
      return var2;
   }

   @Override
   public void dump(DataOutputStream var1) throws IOException {
      super.dump(var1);
      var1.writeShort(this.innerClasses.length);

      for (InnerClass var5 : this.innerClasses) {
         var5.dump(var1);
      }
   }

   public InnerClass[] getInnerClasses() {
      return this.innerClasses;
   }

   @Override
   public Iterator<InnerClass> iterator() {
      return Stream.of(this.innerClasses).iterator();
   }

   public void setInnerClasses(InnerClass[] var1) {
      this.innerClasses = var1 != null ? var1 : EMPTY_INNER_CLASSE_ARRAY;
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("InnerClasses(");
      var1.append(this.innerClasses.length);
      var1.append("):\n");

      for (InnerClass var5 : this.innerClasses) {
         var1.append(var5.toString(super.getConstantPool())).append("\n");
      }

      return var1.substring(0, var1.length() - 1);
   }
}
