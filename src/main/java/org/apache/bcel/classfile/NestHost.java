package org.apache.bcel.classfile;

import java.io.DataInput;
import java.io.DataOutputStream;
import java.io.IOException;

public final class NestHost extends Attribute {
   private int hostClassIndex;

   NestHost(int var1, int var2, DataInput var3, ConstantPool var4) throws IOException {
      this(var1, var2, 0, var4);
      this.hostClassIndex = var3.readUnsignedShort();
   }

   public NestHost(int var1, int var2, int var3, ConstantPool var4) {
      super((byte)26, var1, var2, var4);
      this.hostClassIndex = var3;
   }

   public NestHost(NestHost var1) {
      this(var1.getNameIndex(), var1.getLength(), var1.getHostClassIndex(), var1.getConstantPool());
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitNestHost(this);
   }

   @Override
   public Attribute copy(ConstantPool var1) {
      NestHost var2 = (NestHost)this.clone();
      var2.setConstantPool(var1);
      return var2;
   }

   @Override
   public void dump(DataOutputStream var1) throws IOException {
      super.dump(var1);
      var1.writeShort(this.hostClassIndex);
   }

   public int getHostClassIndex() {
      return this.hostClassIndex;
   }

   public void setHostClassIndex(int var1) {
      this.hostClassIndex = var1;
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("NestHost: ");
      String var2 = super.getConstantPool().getConstantString(this.hostClassIndex, (byte)7);
      var1.append(Utility.compactClassName(var2, false));
      return var1.toString();
   }
}
