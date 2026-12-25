package org.apache.bcel.classfile;

import java.io.DataInput;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.Iterator;
import java.util.stream.Stream;

public abstract class ParameterAnnotations extends Attribute implements Iterable<ParameterAnnotationEntry> {
   private ParameterAnnotationEntry[] parameterAnnotationTable;

   ParameterAnnotations(byte var1, int var2, int var3, DataInput var4, ConstantPool var5) throws IOException {
      this(var1, var2, var3, (ParameterAnnotationEntry[])null, var5);
      int var6 = var4.readUnsignedByte();
      this.parameterAnnotationTable = new ParameterAnnotationEntry[var6];

      for (int var7 = 0; var7 < var6; var7++) {
         this.parameterAnnotationTable[var7] = new ParameterAnnotationEntry(var4, var5);
      }
   }

   public ParameterAnnotations(byte var1, int var2, int var3, ParameterAnnotationEntry[] var4, ConstantPool var5) {
      super(var1, var2, var3, var5);
      this.parameterAnnotationTable = var4;
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitParameterAnnotation(this);
   }

   @Override
   public Attribute copy(ConstantPool var1) {
      return (Attribute)this.clone();
   }

   @Override
   public void dump(DataOutputStream var1) throws IOException {
      super.dump(var1);
      var1.writeByte(this.parameterAnnotationTable.length);

      for (ParameterAnnotationEntry var5 : this.parameterAnnotationTable) {
         var5.dump(var1);
      }
   }

   public ParameterAnnotationEntry[] getParameterAnnotationEntries() {
      return this.parameterAnnotationTable;
   }

   public final ParameterAnnotationEntry[] getParameterAnnotationTable() {
      return this.parameterAnnotationTable;
   }

   @Override
   public Iterator<ParameterAnnotationEntry> iterator() {
      return Stream.of(this.parameterAnnotationTable).iterator();
   }

   public final void setParameterAnnotationTable(ParameterAnnotationEntry[] var1) {
      this.parameterAnnotationTable = var1;
   }
}
