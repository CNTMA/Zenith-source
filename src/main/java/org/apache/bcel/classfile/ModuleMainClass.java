package org.apache.bcel.classfile;

import java.io.DataInput;
import java.io.DataOutputStream;
import java.io.IOException;

public final class ModuleMainClass extends Attribute {
   private int mainClassIndex;

   ModuleMainClass(int var1, int var2, DataInput var3, ConstantPool var4) throws IOException {
      this(var1, var2, 0, var4);
      this.mainClassIndex = var3.readUnsignedShort();
   }

   public ModuleMainClass(int var1, int var2, int var3, ConstantPool var4) {
      super((byte)26, var1, var2, var4);
      this.mainClassIndex = var3;
   }

   public ModuleMainClass(ModuleMainClass var1) {
      this(var1.getNameIndex(), var1.getLength(), var1.getHostClassIndex(), var1.getConstantPool());
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitModuleMainClass(this);
   }

   @Override
   public Attribute copy(ConstantPool var1) {
      ModuleMainClass var2 = (ModuleMainClass)this.clone();
      var2.setConstantPool(var1);
      return var2;
   }

   @Override
   public void dump(DataOutputStream var1) throws IOException {
      super.dump(var1);
      var1.writeShort(this.mainClassIndex);
   }

   public int getHostClassIndex() {
      return this.mainClassIndex;
   }

   public void setHostClassIndex(int var1) {
      this.mainClassIndex = var1;
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("ModuleMainClass: ");
      String var2 = super.getConstantPool().getConstantString(this.mainClassIndex, (byte)7);
      var1.append(Utility.compactClassName(var2, false));
      return var1.toString();
   }
}
