package org.apache.bcel.classfile;

import java.io.DataInput;
import java.io.DataOutputStream;
import java.io.IOException;
import org.apache.bcel.Const;

public final class StackMapType implements Cloneable {
   private byte type;
   private int index = -1;
   private ConstantPool constantPool;

   public StackMapType(byte var1, int var2, ConstantPool var3) {
      if (var1 >= 0 && var1 <= 8) {
         this.type = var1;
         this.index = var2;
         this.constantPool = var3;
      } else {
         throw new IllegalArgumentException("Illegal type for StackMapType: " + var1);
      }
   }

   StackMapType(DataInput var1, ConstantPool var2) throws IOException {
      this(var1.readByte(), -1, var2);
      if (this.hasIndex()) {
         this.index = var1.readShort();
      }

      this.constantPool = var2;
   }

   public StackMapType copy() {
      try {
         return (StackMapType)this.clone();
      } catch (CloneNotSupportedException var2) {
         return null;
      }
   }

   public void dump(DataOutputStream var1) throws IOException {
      var1.writeByte(this.type);
      if (this.hasIndex()) {
         var1.writeShort(this.getIndex());
      }
   }

   public ConstantPool getConstantPool() {
      return this.constantPool;
   }

   public int getIndex() {
      return this.index;
   }

   public byte getType() {
      return this.type;
   }

   public boolean hasIndex() {
      return this.type == 7 || this.type == 8;
   }

   private String printIndex() {
      if (this.type == 7) {
         return this.index < 0 ? ", class=<unknown>" : ", class=" + this.constantPool.constantToString(this.index, (byte)7);
      } else {
         return this.type == 8 ? ", offset=" + this.index : "";
      }
   }

   public void setConstantPool(ConstantPool var1) {
      this.constantPool = var1;
   }

   public void setIndex(int var1) {
      this.index = var1;
   }

   public void setType(byte var1) {
      if (var1 >= 0 && var1 <= 8) {
         this.type = var1;
      } else {
         throw new IllegalArgumentException("Illegal type for StackMapType: " + var1);
      }
   }

   @Override
   public String toString() {
      return "(type=" + Const.getItemName(this.type) + this.printIndex() + ")";
   }
}
