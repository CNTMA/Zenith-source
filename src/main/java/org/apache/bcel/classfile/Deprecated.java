package org.apache.bcel.classfile;

import java.io.DataInput;
import java.io.DataOutputStream;
import java.io.IOException;
import org.apache.bcel.Const;

public final class Deprecated extends Attribute {
   private byte[] bytes;

   public Deprecated(Deprecated var1) {
      this(var1.getNameIndex(), var1.getLength(), var1.getBytes(), var1.getConstantPool());
   }

   public Deprecated(int var1, int var2, byte[] var3, ConstantPool var4) {
      super((byte)8, var1, var2, var4);
      this.bytes = var3;
   }

   Deprecated(int var1, int var2, DataInput var3, ConstantPool var4) throws IOException {
      this(var1, var2, (byte[])null, var4);
      if (var2 > 0) {
         this.bytes = new byte[var2];
         var3.readFully(this.bytes);
         println("Deprecated attribute with length > 0");
      }
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitDeprecated(this);
   }

   @Override
   public Attribute copy(ConstantPool var1) {
      Deprecated var2 = (Deprecated)this.clone();
      if (this.bytes != null) {
         var2.bytes = (byte[])this.bytes.clone();
      }

      var2.setConstantPool(var1);
      return var2;
   }

   @Override
   public void dump(DataOutputStream var1) throws IOException {
      super.dump(var1);
      if (super.getLength() > 0) {
         var1.write(this.bytes, 0, super.getLength());
      }
   }

   public byte[] getBytes() {
      return this.bytes;
   }

   public void setBytes(byte[] var1) {
      this.bytes = var1;
   }

   @Override
   public String toString() {
      return Const.getAttributeName(8) + ": true";
   }
}
