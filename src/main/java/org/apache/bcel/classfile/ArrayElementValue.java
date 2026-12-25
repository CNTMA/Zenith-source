package org.apache.bcel.classfile;

import java.io.DataOutputStream;
import java.io.IOException;

public class ArrayElementValue extends ElementValue {
   private final ElementValue[] elementValues;

   public ArrayElementValue(int var1, ElementValue[] var2, ConstantPool var3) {
      super(var1, var3);
      if (var1 != 91) {
         throw new IllegalArgumentException("Only element values of type array can be built with this ctor - type specified: " + var1);
      }

      this.elementValues = var2;
   }

   @Override
   public void dump(DataOutputStream var1) throws IOException {
      var1.writeByte(super.getType());
      var1.writeShort(this.elementValues.length);

      for (ElementValue var5 : this.elementValues) {
         var5.dump(var1);
      }
   }

   public ElementValue[] getElementValuesArray() {
      return this.elementValues;
   }

   public int getElementValuesArraySize() {
      return this.elementValues.length;
   }

   @Override
   public String stringifyValue() {
      StringBuilder var1 = new StringBuilder();
      var1.append("[");

      for (int var2 = 0; var2 < this.elementValues.length; var2++) {
         var1.append(this.elementValues[var2].stringifyValue());
         if (var2 + 1 < this.elementValues.length) {
            var1.append(",");
         }
      }

      var1.append("]");
      return var1.toString();
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("{");

      for (int var2 = 0; var2 < this.elementValues.length; var2++) {
         var1.append(this.elementValues[var2]);
         if (var2 + 1 < this.elementValues.length) {
            var1.append(",");
         }
      }

      var1.append("}");
      return var1.toString();
   }
}
