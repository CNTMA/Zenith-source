package org.apache.bcel.generic;

import java.io.DataOutputStream;
import java.io.IOException;
import org.apache.bcel.classfile.AnnotationElementValue;
import org.apache.bcel.classfile.ElementValue;

public class AnnotationElementValueGen extends ElementValueGen {
   private final AnnotationEntryGen a;

   public AnnotationElementValueGen(AnnotationElementValue var1, ConstantPoolGen var2, boolean var3) {
      super(64, var2);
      this.a = new AnnotationEntryGen(var1.getAnnotationEntry(), var2, var3);
   }

   public AnnotationElementValueGen(AnnotationEntryGen var1, ConstantPoolGen var2) {
      super(64, var2);
      this.a = var1;
   }

   public AnnotationElementValueGen(int var1, AnnotationEntryGen var2, ConstantPoolGen var3) {
      super(var1, var3);
      if (var1 != 64) {
         throw new IllegalArgumentException("Only element values of type annotation can be built with this ctor - type specified: " + var1);
      }

      this.a = var2;
   }

   @Override
   public void dump(DataOutputStream var1) throws IOException {
      var1.writeByte(super.getElementValueType());
      this.a.dump(var1);
   }

   public AnnotationEntryGen getAnnotation() {
      return this.a;
   }

   @Override
   public ElementValue getElementValue() {
      return new AnnotationElementValue(super.getElementValueType(), this.a.getAnnotation(), this.getConstantPool().getConstantPool());
   }

   @Override
   public String stringifyValue() {
      throw new UnsupportedOperationException("Not implemented yet");
   }
}
