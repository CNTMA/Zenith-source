package org.apache.bcel.classfile;

import java.io.DataInput;
import java.io.DataOutputStream;
import java.io.IOException;

public final class PMGClass extends Attribute {
   private int pmgClassIndex;
   private int pmgIndex;

   PMGClass(int var1, int var2, DataInput var3, ConstantPool var4) throws IOException {
      this(var1, var2, var3.readUnsignedShort(), var3.readUnsignedShort(), var4);
   }

   public PMGClass(int var1, int var2, int var3, int var4, ConstantPool var5) {
      super((byte)9, var1, var2, var5);
      this.pmgIndex = var3;
      this.pmgClassIndex = var4;
   }

   public PMGClass(PMGClass var1) {
      this(var1.getNameIndex(), var1.getLength(), var1.getPMGIndex(), var1.getPMGClassIndex(), var1.getConstantPool());
   }

   @Override
   public void accept(Visitor var1) {
      println("Visiting non-standard PMGClass object");
   }

   @Override
   public Attribute copy(ConstantPool var1) {
      return (Attribute)this.clone();
   }

   @Override
   public void dump(DataOutputStream var1) throws IOException {
      super.dump(var1);
      var1.writeShort(this.pmgIndex);
      var1.writeShort(this.pmgClassIndex);
   }

   public int getPMGClassIndex() {
      return this.pmgClassIndex;
   }

   public String getPMGClassName() {
      return super.getConstantPool().getConstantUtf8(this.pmgClassIndex).getBytes();
   }

   public int getPMGIndex() {
      return this.pmgIndex;
   }

   public String getPMGName() {
      return super.getConstantPool().getConstantUtf8(this.pmgIndex).getBytes();
   }

   public void setPMGClassIndex(int var1) {
      this.pmgClassIndex = var1;
   }

   public void setPMGIndex(int var1) {
      this.pmgIndex = var1;
   }

   @Override
   public String toString() {
      return "PMGClass(" + this.getPMGName() + ", " + this.getPMGClassName() + ")";
   }
}
