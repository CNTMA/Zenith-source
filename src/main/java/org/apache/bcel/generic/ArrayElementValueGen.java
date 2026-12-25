package org.apache.bcel.generic;

import java.io.DataOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.apache.bcel.classfile.ArrayElementValue;
import org.apache.bcel.classfile.ElementValue;

public class ArrayElementValueGen extends ElementValueGen {
   private final List<ElementValueGen> evalues;

   public ArrayElementValueGen(ArrayElementValue var1, ConstantPoolGen var2, boolean var3) {
      super(91, var2);
      this.evalues = new ArrayList<>();
      ElementValue[] var4 = var1.getElementValuesArray();

      for (ElementValue var8 : var4) {
         this.evalues.add(ElementValueGen.copy(var8, var2, var3));
      }
   }

   public ArrayElementValueGen(ConstantPoolGen var1) {
      super(91, var1);
      this.evalues = new ArrayList<>();
   }

   public ArrayElementValueGen(int var1, ElementValue[] var2, ConstantPoolGen var3) {
      super(var1, var3);
      if (var1 != 91) {
         throw new IllegalArgumentException("Only element values of type array can be built with this ctor - type specified: " + var1);
      }

      this.evalues = new ArrayList<>();

      for (ElementValue var7 : var2) {
         this.evalues.add(ElementValueGen.copy(var7, var3, true));
      }
   }

   public void addElement(ElementValueGen var1) {
      this.evalues.add(var1);
   }

   @Override
   public void dump(DataOutputStream var1) throws IOException {
      var1.writeByte(super.getElementValueType());
      var1.writeShort(this.evalues.size());

      for (ElementValueGen var3 : this.evalues) {
         var3.dump(var1);
      }
   }

   @Override
   public ElementValue getElementValue() {
      ElementValue[] var1 = new ElementValue[this.evalues.size()];
      int var2 = 0;

      for (ElementValueGen var4 : this.evalues) {
         var1[var2++] = var4.getElementValue();
      }

      return new ArrayElementValue(super.getElementValueType(), var1, this.getConstantPool().getConstantPool());
   }

   public List<ElementValueGen> getElementValues() {
      return this.evalues;
   }

   public int getElementValuesSize() {
      return this.evalues.size();
   }

   @Override
   public String stringifyValue() {
      StringBuilder var1 = new StringBuilder();
      var1.append("[");
      String var2 = "";

      for (ElementValueGen var4 : this.evalues) {
         var1.append(var2);
         var2 = ",";
         var1.append(var4.stringifyValue());
      }

      var1.append("]");
      return var1.toString();
   }
}
