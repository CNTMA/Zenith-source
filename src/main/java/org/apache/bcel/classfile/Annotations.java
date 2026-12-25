package org.apache.bcel.classfile;

import java.io.DataInput;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.Iterator;
import java.util.stream.Stream;
import org.apache.bcel.Const;

public abstract class Annotations extends Attribute implements Iterable<AnnotationEntry> {
   private AnnotationEntry[] annotationTable;
   private final boolean isRuntimeVisible;

   public Annotations(byte var1, int var2, int var3, AnnotationEntry[] var4, ConstantPool var5, boolean var6) {
      super(var1, var2, var3, var5);
      this.annotationTable = var4;
      this.isRuntimeVisible = var6;
   }

   Annotations(byte var1, int var2, int var3, DataInput var4, ConstantPool var5, boolean var6) throws IOException {
      this(var1, var2, var3, (AnnotationEntry[])null, var5, var6);
      int var7 = var4.readUnsignedShort();
      this.annotationTable = new AnnotationEntry[var7];

      for (int var8 = 0; var8 < var7; var8++) {
         this.annotationTable[var8] = AnnotationEntry.read(var4, var5, var6);
      }
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitAnnotation(this);
   }

   @Override
   public Attribute copy(ConstantPool var1) {
      return null;
   }

   public AnnotationEntry[] getAnnotationEntries() {
      return this.annotationTable;
   }

   public final int getNumAnnotations() {
      return this.annotationTable == null ? 0 : this.annotationTable.length;
   }

   public boolean isRuntimeVisible() {
      return this.isRuntimeVisible;
   }

   @Override
   public Iterator<AnnotationEntry> iterator() {
      return Stream.of(this.annotationTable).iterator();
   }

   public final void setAnnotationTable(AnnotationEntry[] var1) {
      this.annotationTable = var1;
   }

   @Override
   public final String toString() {
      StringBuilder var1 = new StringBuilder(Const.getAttributeName(this.getTag()));
      var1.append(":\n");

      for (int var2 = 0; var2 < this.annotationTable.length; var2++) {
         var1.append("  ").append(this.annotationTable[var2]);
         if (var2 < this.annotationTable.length - 1) {
            var1.append('\n');
         }
      }

      return var1.toString();
   }

   protected void writeAnnotations(DataOutputStream var1) throws IOException {
      if (this.annotationTable != null) {
         var1.writeShort(this.annotationTable.length);

         for (AnnotationEntry var5 : this.annotationTable) {
            var5.dump(var1);
         }
      }
   }
}
