package org.apache.bcel.generic;

import java.io.DataOutputStream;
import java.io.IOException;
import org.apache.bcel.classfile.ConstantUtf8;
import org.apache.bcel.classfile.ElementValue;
import org.apache.bcel.classfile.ElementValuePair;

public class ElementValuePairGen {
   private final int nameIdx;
   private final ElementValueGen value;
   private final ConstantPoolGen constantPoolGen;

   public ElementValuePairGen(ElementValuePair var1, ConstantPoolGen var2, boolean var3) {
      this.constantPoolGen = var2;
      if (var3) {
         this.nameIdx = var2.addUtf8(var1.getNameString());
      } else {
         this.nameIdx = var1.getNameIndex();
      }

      this.value = ElementValueGen.copy(var1.getValue(), var2, var3);
   }

   protected ElementValuePairGen(int var1, ElementValueGen var2, ConstantPoolGen var3) {
      this.nameIdx = var1;
      this.value = var2;
      this.constantPoolGen = var3;
   }

   public ElementValuePairGen(String var1, ElementValueGen var2, ConstantPoolGen var3) {
      this.nameIdx = var3.addUtf8(var1);
      this.value = var2;
      this.constantPoolGen = var3;
   }

   protected void dump(DataOutputStream var1) throws IOException {
      var1.writeShort(this.nameIdx);
      this.value.dump(var1);
   }

   public ElementValuePair getElementNameValuePair() {
      ElementValue var1 = this.value.getElementValue();
      return new ElementValuePair(this.nameIdx, var1, this.constantPoolGen.getConstantPool());
   }

   public int getNameIndex() {
      return this.nameIdx;
   }

   public final String getNameString() {
      return ((ConstantUtf8)this.constantPoolGen.getConstant(this.nameIdx)).getBytes();
   }

   public final ElementValueGen getValue() {
      return this.value;
   }

   @Override
   public String toString() {
      return "ElementValuePair:[" + this.getNameString() + "=" + this.value.stringifyValue() + "]";
   }
}
