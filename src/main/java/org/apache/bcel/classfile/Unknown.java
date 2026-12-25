package org.apache.bcel.classfile;

import java.io.DataInput;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public final class Unknown extends Attribute {
   private static final Unknown[] EMPTY_ARRAY = new Unknown[0];
   private static final Map<String, Unknown> UNKNOWN_ATTRIBUTES = new HashMap<>();
   private byte[] bytes;
   private final String name;

   static Unknown[] getUnknownAttributes() {
      try {
         return UNKNOWN_ATTRIBUTES.values().toArray(EMPTY_ARRAY);
      } finally {
         UNKNOWN_ATTRIBUTES.clear();
      }
   }

   public Unknown(int var1, int var2, byte[] var3, ConstantPool var4) {
      super((byte)-1, var1, var2, var4);
      this.bytes = var3;
      this.name = var4.getConstantUtf8(var1).getBytes();
      UNKNOWN_ATTRIBUTES.put(this.name, this);
   }

   Unknown(int var1, int var2, DataInput var3, ConstantPool var4) throws IOException {
      this(var1, var2, (byte[])null, var4);
      if (var2 > 0) {
         this.bytes = new byte[var2];
         var3.readFully(this.bytes);
      }
   }

   public Unknown(Unknown var1) {
      this(var1.getNameIndex(), var1.getLength(), var1.getBytes(), var1.getConstantPool());
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitUnknown(this);
   }

   @Override
   public Attribute copy(ConstantPool var1) {
      Unknown var2 = (Unknown)this.clone();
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

   @Override
   public String getName() {
      return this.name;
   }

   public void setBytes(byte[] var1) {
      this.bytes = var1;
   }

   @Override
   public String toString() {
      if (super.getLength() != 0 && this.bytes != null) {
         byte var2 = 10;
         String var1;
         if (super.getLength() > 10) {
            byte[] var3 = Arrays.copyOf(this.bytes, 10);
            var1 = Utility.toHexString(var3) + "... (truncated)";
         } else {
            var1 = Utility.toHexString(this.bytes);
         }

         return "(Unknown attribute " + this.name + ": " + var1 + ")";
      } else {
         return "(Unknown attribute " + this.name + ")";
      }
   }
}
