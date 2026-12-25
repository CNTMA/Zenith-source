package org.apache.bcel.classfile;

import java.io.DataInput;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;

public class ParameterAnnotationEntry implements Node {
   static final ParameterAnnotationEntry[] EMPTY_ARRAY = new ParameterAnnotationEntry[0];
   private final AnnotationEntry[] annotationTable;

   public static ParameterAnnotationEntry[] createParameterAnnotationEntries(Attribute[] var0) {
      ArrayList var1 = new ArrayList(var0.length);

      for (Attribute var5 : var0) {
         if (var5 instanceof ParameterAnnotations) {
            ParameterAnnotations var6 = (ParameterAnnotations)var5;
            Collections.addAll(var1, var6.getParameterAnnotationEntries());
         }
      }

      return var1.toArray(EMPTY_ARRAY);
   }

   ParameterAnnotationEntry(DataInput var1, ConstantPool var2) throws IOException {
      int var3 = var1.readUnsignedShort();
      this.annotationTable = new AnnotationEntry[var3];

      for (int var4 = 0; var4 < var3; var4++) {
         this.annotationTable[var4] = AnnotationEntry.read(var1, var2, false);
      }
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitParameterAnnotationEntry(this);
   }

   public void dump(DataOutputStream var1) throws IOException {
      var1.writeShort(this.annotationTable.length);

      for (AnnotationEntry var5 : this.annotationTable) {
         var5.dump(var1);
      }
   }

   public AnnotationEntry[] getAnnotationEntries() {
      return this.annotationTable;
   }
}
