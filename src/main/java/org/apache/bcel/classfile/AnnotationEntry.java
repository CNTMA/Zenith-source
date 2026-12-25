package org.apache.bcel.classfile;

import java.io.DataInput;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

public class AnnotationEntry implements Node {
   public static final AnnotationEntry[] EMPTY_ARRAY = new AnnotationEntry[0];
   private final int typeIndex;
   private final ConstantPool constantPool;
   private final boolean isRuntimeVisible;
   private List<ElementValuePair> elementValuePairs;

   public static AnnotationEntry[] createAnnotationEntries(Attribute[] var0) {
      return Stream.of(var0)
         .filter(Annotations.class::isInstance)
         .flatMap(var0x -> Stream.of(((Annotations)var0x).getAnnotationEntries()))
         .toArray(AnnotationEntry[]::new);
   }

   public static AnnotationEntry read(DataInput var0, ConstantPool var1, boolean var2) throws IOException {
      AnnotationEntry var3 = new AnnotationEntry(var0.readUnsignedShort(), var1, var2);
      int var4 = var0.readUnsignedShort();
      var3.elementValuePairs = new ArrayList<>();

      for (int var5 = 0; var5 < var4; var5++) {
         var3.elementValuePairs.add(new ElementValuePair(var0.readUnsignedShort(), ElementValue.readElementValue(var0, var1), var1));
      }

      return var3;
   }

   public AnnotationEntry(int var1, ConstantPool var2, boolean var3) {
      this.typeIndex = var1;
      this.constantPool = var2;
      this.isRuntimeVisible = var3;
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitAnnotationEntry(this);
   }

   public void addElementNameValuePair(ElementValuePair var1) {
      this.elementValuePairs.add(var1);
   }

   public void dump(DataOutputStream var1) throws IOException {
      var1.writeShort(this.typeIndex);
      var1.writeShort(this.elementValuePairs.size());

      for (ElementValuePair var3 : this.elementValuePairs) {
         var3.dump(var1);
      }
   }

   public String getAnnotationType() {
      return this.constantPool.getConstantUtf8(this.typeIndex).getBytes();
   }

   public int getAnnotationTypeIndex() {
      return this.typeIndex;
   }

   public ConstantPool getConstantPool() {
      return this.constantPool;
   }

   public ElementValuePair[] getElementValuePairs() {
      return this.elementValuePairs.toArray(ElementValuePair.EMPTY_ARRAY);
   }

   public final int getNumElementValuePairs() {
      return this.elementValuePairs.size();
   }

   public int getTypeIndex() {
      return this.typeIndex;
   }

   public boolean isRuntimeVisible() {
      return this.isRuntimeVisible;
   }

   public String toShortString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("@");
      var1.append(this.getAnnotationType());
      ElementValuePair[] var2 = this.getElementValuePairs();
      if (var2.length > 0) {
         var1.append("(");

         for (ElementValuePair var6 : var2) {
            var1.append(var6.toShortString());
            var1.append(", ");
         }

         var1.setLength(var1.length() - 2);
         var1.append(")");
      }

      return var1.toString();
   }

   @Override
   public String toString() {
      return this.toShortString();
   }
}
