package org.apache.bcel.classfile;

import java.io.DataOutputStream;
import java.io.IOException;

public class AnnotationElementValue extends ElementValue {
   private final AnnotationEntry annotationEntry;

   public AnnotationElementValue(int var1, AnnotationEntry var2, ConstantPool var3) {
      super(var1, var3);
      if (var1 != 64) {
         throw new IllegalArgumentException("Only element values of type annotation can be built with this ctor - type specified: " + var1);
      }

      this.annotationEntry = var2;
   }

   @Override
   public void dump(DataOutputStream var1) throws IOException {
      var1.writeByte(super.getType());
      this.annotationEntry.dump(var1);
   }

   public AnnotationEntry getAnnotationEntry() {
      return this.annotationEntry;
   }

   @Override
   public String stringifyValue() {
      return this.annotationEntry.toString();
   }

   @Override
   public String toString() {
      return this.stringifyValue();
   }
}
