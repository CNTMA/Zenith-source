package org.apache.bcel.generic;

import java.io.DataOutputStream;
import java.io.IOException;
import org.apache.bcel.classfile.ClassElementValue;
import org.apache.bcel.classfile.ConstantUtf8;
import org.apache.bcel.classfile.ElementValue;

public class ClassElementValueGen extends ElementValueGen {
   private final int idx;

   public ClassElementValueGen(ClassElementValue var1, ConstantPoolGen var2, boolean var3) {
      super(99, var2);
      if (var3) {
         this.idx = var2.addUtf8(var1.getClassString());
      } else {
         this.idx = var1.getIndex();
      }
   }

   protected ClassElementValueGen(int var1, ConstantPoolGen var2) {
      super(99, var2);
      this.idx = var1;
   }

   public ClassElementValueGen(ObjectType var1, ConstantPoolGen var2) {
      super(99, var2);
      this.idx = var2.addUtf8(var1.getSignature());
   }

   @Override
   public void dump(DataOutputStream var1) throws IOException {
      var1.writeByte(super.getElementValueType());
      var1.writeShort(this.idx);
   }

   public String getClassString() {
      ConstantUtf8 var1 = (ConstantUtf8)this.getConstantPool().getConstant(this.idx);
      return var1.getBytes();
   }

   @Override
   public ElementValue getElementValue() {
      return new ClassElementValue(super.getElementValueType(), this.idx, this.getConstantPool().getConstantPool());
   }

   public int getIndex() {
      return this.idx;
   }

   @Override
   public String stringifyValue() {
      return this.getClassString();
   }
}
