package org.apache.bcel.classfile;

import java.io.DataInput;
import java.io.DataOutputStream;
import java.io.IOException;

public final class ConstantValue extends Attribute {
   private int constantValueIndex;

   public ConstantValue(ConstantValue var1) {
      this(var1.getNameIndex(), var1.getLength(), var1.getConstantValueIndex(), var1.getConstantPool());
   }

   ConstantValue(int var1, int var2, DataInput var3, ConstantPool var4) throws IOException {
      this(var1, var2, var3.readUnsignedShort(), var4);
   }

   public ConstantValue(int var1, int var2, int var3, ConstantPool var4) {
      super((byte)1, var1, var2, var4);
      this.constantValueIndex = var3;
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitConstantValue(this);
   }

   @Override
   public Attribute copy(ConstantPool var1) {
      ConstantValue var2 = (ConstantValue)this.clone();
      var2.setConstantPool(var1);
      return var2;
   }

   @Override
   public void dump(DataOutputStream var1) throws IOException {
      super.dump(var1);
      var1.writeShort(this.constantValueIndex);
   }

   public int getConstantValueIndex() {
      return this.constantValueIndex;
   }

   public void setConstantValueIndex(int var1) {
      this.constantValueIndex = var1;
   }

   @Override
   public String toString() {
      Constant var1 = super.getConstantPool().getConstant(this.constantValueIndex);
      String var2;
      switch (var1.getTag()) {
         case 3:
            var2 = String.valueOf(((ConstantInteger)var1).getBytes());
            break;
         case 4:
            var2 = String.valueOf(((ConstantFloat)var1).getBytes());
            break;
         case 5:
            var2 = String.valueOf(((ConstantLong)var1).getBytes());
            break;
         case 6:
            var2 = String.valueOf(((ConstantDouble)var1).getBytes());
            break;
         case 7:
         default:
            throw new IllegalStateException("Type of ConstValue invalid: " + var1);
         case 8:
            int var3 = ((ConstantString)var1).getStringIndex();
            ConstantUtf8 var4 = super.getConstantPool().getConstantUtf8(var3);
            var2 = "\"" + Utility.convertString(var4.getBytes()) + "\"";
      }

      return var2;
   }
}
