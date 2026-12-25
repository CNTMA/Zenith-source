package org.apache.bcel.classfile;

import java.io.DataOutputStream;
import java.io.IOException;

public class ElementValuePair {
   static final ElementValuePair[] EMPTY_ARRAY = new ElementValuePair[0];
   private final ElementValue elementValue;
   private final ConstantPool constantPool;
   private final int elementNameIndex;

   public ElementValuePair(int var1, ElementValue var2, ConstantPool var3) {
      this.elementValue = var2;
      this.elementNameIndex = var1;
      this.constantPool = var3;
   }

   protected void dump(DataOutputStream var1) throws IOException {
      var1.writeShort(this.elementNameIndex);
      this.elementValue.dump(var1);
   }

   public int getNameIndex() {
      return this.elementNameIndex;
   }

   public String getNameString() {
      return this.constantPool.getConstantUtf8(this.elementNameIndex).getBytes();
   }

   public final ElementValue getValue() {
      return this.elementValue;
   }

   public String toShortString() {
      StringBuilder var1 = new StringBuilder();
      var1.append(this.getNameString()).append("=").append(this.getValue().toShortString());
      return var1.toString();
   }
}
