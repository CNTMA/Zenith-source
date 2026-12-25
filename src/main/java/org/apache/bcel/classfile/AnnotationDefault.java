package org.apache.bcel.classfile;

import java.io.DataInput;
import java.io.DataOutputStream;
import java.io.IOException;

public class AnnotationDefault extends Attribute {
   private ElementValue defaultValue;

   AnnotationDefault(int var1, int var2, DataInput var3, ConstantPool var4) throws IOException {
      this(var1, var2, (ElementValue)null, var4);
      this.defaultValue = ElementValue.readElementValue(var3, var4);
   }

   public AnnotationDefault(int var1, int var2, ElementValue var3, ConstantPool var4) {
      super((byte)16, var1, var2, var4);
      this.defaultValue = var3;
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitAnnotationDefault(this);
   }

   @Override
   public Attribute copy(ConstantPool var1) {
      return (Attribute)this.clone();
   }

   @Override
   public final void dump(DataOutputStream var1) throws IOException {
      super.dump(var1);
      this.defaultValue.dump(var1);
   }

   public final ElementValue getDefaultValue() {
      return this.defaultValue;
   }

   public final void setDefaultValue(ElementValue var1) {
      this.defaultValue = var1;
   }
}
