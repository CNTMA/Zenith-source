package org.apache.bcel.classfile;

import java.io.DataInput;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.Arrays;
import java.util.Iterator;
import org.apache.bcel.Const;

public class ConstantPool implements Cloneable, Iterable<Constant>, Node {
   private Constant[] constantPool;

   private static String escape(String var0) {
      int var1 = var0.length();
      StringBuilder var2 = new StringBuilder(var1 + 5);
      char[] var3 = var0.toCharArray();

      for (int var4 = 0; var4 < var1; var4++) {
         switch (var3[var4]) {
            case '\b':
               var2.append("\\b");
               break;
            case '\t':
               var2.append("\\t");
               break;
            case '\n':
               var2.append("\\n");
               break;
            case '\r':
               var2.append("\\r");
               break;
            case '"':
               var2.append("\\\"");
               break;
            default:
               var2.append(var3[var4]);
         }
      }

      return var2.toString();
   }

   public ConstantPool(Constant[] var1) {
      this.constantPool = var1;
   }

   public ConstantPool(DataInput var1) throws IOException {
      int var3 = var1.readUnsignedShort();
      this.constantPool = new Constant[var3];

      for (int var4 = 1; var4 < var3; var4++) {
         this.constantPool[var4] = Constant.readConstant(var1);
         byte var2 = this.constantPool[var4].getTag();
         if (var2 == 6 || var2 == 5) {
            var4++;
         }
      }
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitConstantPool(this);
   }

   public String constantToString(Constant var1) throws IllegalArgumentException {
      byte var4 = var1.getTag();
      String var2;
      switch (var4) {
         case 1:
            var2 = var1.getBytes();
            break;
         case 2:
         case 13:
         case 14:
         default:
            throw new IllegalArgumentException("Unknown constant type " + var4);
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
            int var15 = ((ConstantClass)var1).getNameIndex();
            var1 = this.getConstantUtf8(var15);
            var2 = Utility.compactClassName(var1.getBytes(), false);
            break;
         case 8:
            int var14 = ((ConstantString)var1).getStringIndex();
            var1 = this.getConstantUtf8(var14);
            var2 = "\"" + escape(var1.getBytes()) + "\"";
            break;
         case 9:
         case 10:
         case 11:
            var2 = this.constantToString(((ConstantCP)var1).getClassIndex(), (byte)7)
               + "."
               + this.constantToString(((ConstantCP)var1).getNameAndTypeIndex(), (byte)12);
            break;
         case 12:
            var2 = this.constantToString(((ConstantNameAndType)var1).getNameIndex(), (byte)1)
               + " "
               + this.constantToString(((ConstantNameAndType)var1).getSignatureIndex(), (byte)1);
            break;
         case 15:
            ConstantMethodHandle var5 = (ConstantMethodHandle)var1;
            var2 = Const.getMethodHandleName(var5.getReferenceKind())
               + " "
               + this.constantToString(var5.getReferenceIndex(), this.<Constant>getConstant(var5.getReferenceIndex()).getTag());
            break;
         case 16:
            ConstantMethodType var6 = (ConstantMethodType)var1;
            var2 = this.constantToString(var6.getDescriptorIndex(), (byte)1);
            break;
         case 17:
            ConstantDynamic var8 = (ConstantDynamic)var1;
            var2 = var8.getBootstrapMethodAttrIndex() + ":" + this.constantToString(var8.getNameAndTypeIndex(), (byte)12);
            break;
         case 18:
            ConstantInvokeDynamic var7 = (ConstantInvokeDynamic)var1;
            var2 = var7.getBootstrapMethodAttrIndex() + ":" + this.constantToString(var7.getNameAndTypeIndex(), (byte)12);
            break;
         case 19:
            int var13 = ((ConstantModule)var1).getNameIndex();
            var1 = this.getConstantUtf8(var13);
            var2 = Utility.compactClassName(var1.getBytes(), false);
            break;
         case 20:
            int var3 = ((ConstantPackage)var1).getNameIndex();
            var1 = this.getConstantUtf8(var3);
            var2 = Utility.compactClassName(var1.getBytes(), false);
      }

      return var2;
   }

   public String constantToString(int var1, byte var2) {
      return this.constantToString(this.getConstant(var1, var2));
   }

   public ConstantPool copy() {
      ConstantPool var1 = null;

      try {
         var1 = (ConstantPool)this.clone();
         var1.constantPool = new Constant[this.constantPool.length];

         for (int var2 = 1; var2 < this.constantPool.length; var2++) {
            if (this.constantPool[var2] != null) {
               var1.constantPool[var2] = this.constantPool[var2].copy();
            }
         }
      } catch (CloneNotSupportedException var3) {
      }

      return var1;
   }

   public void dump(DataOutputStream var1) throws IOException {
      int var2 = Math.min(this.constantPool.length, 65535);
      var1.writeShort(var2);

      for (int var3 = 1; var3 < var2; var3++) {
         if (this.constantPool[var3] != null) {
            this.constantPool[var3].dump(var1);
         }
      }
   }

   public <T extends Constant> T getConstant(int var1) throws ClassFormatException {
      return this.getConstant(var1, (Class<T>)Constant.class);
   }

   public <T extends Constant> T getConstant(int var1, byte var2) throws ClassFormatException {
      return this.getConstant(var1, var2, (Class<T>)Constant.class);
   }

   public <T extends Constant> T getConstant(int var1, byte var2, Class<T> var3) throws ClassFormatException {
      Constant var4 = this.getConstant(var1);
      if (var4.getTag() != var2) {
         throw new ClassFormatException("Expected class `" + Const.getConstantName(var2) + "' at index " + var1 + " and got " + var4);
      } else {
         return (T)var4;
      }
   }

   public <T extends Constant> T getConstant(int var1, Class<T> var2) throws ClassFormatException {
      if (var1 < this.constantPool.length && var1 >= 0) {
         Constant var3 = (Constant)var2.cast(this.constantPool[var1]);
         if (var3 == null && var1 != 0) {
            Constant var4 = this.constantPool[var1 - 1];
            if (var4 == null || var4.getTag() != 6 && var4.getTag() != 5) {
               throw new ClassFormatException("Constant pool at index " + var1 + " is null.");
            }
         }

         return (T)var3;
      } else {
         throw new ClassFormatException("Invalid constant pool reference: " + var1 + ". Constant pool size is: " + this.constantPool.length);
      }
   }

   public ConstantInteger getConstantInteger(int var1) {
      return this.getConstant(var1, (byte)3, ConstantInteger.class);
   }

   public Constant[] getConstantPool() {
      return this.constantPool;
   }

   public String getConstantString(int var1, byte var2) throws IllegalArgumentException {
      int var3;
      switch (var2) {
         case 1:
            return this.getConstantUtf8(var1).getBytes();
         case 7:
            var3 = this.getConstant(var1, ConstantClass.class).getNameIndex();
            break;
         case 8:
            var3 = this.getConstant(var1, ConstantString.class).getStringIndex();
            break;
         case 19:
            var3 = this.getConstant(var1, ConstantModule.class).getNameIndex();
            break;
         case 20:
            var3 = this.getConstant(var1, ConstantPackage.class).getNameIndex();
            break;
         default:
            throw new IllegalArgumentException("getConstantString called with illegal tag " + var2);
      }

      return this.getConstantUtf8(var3).getBytes();
   }

   public ConstantUtf8 getConstantUtf8(int var1) throws ClassFormatException {
      return this.getConstant(var1, (byte)1, ConstantUtf8.class);
   }

   public int getLength() {
      return this.constantPool == null ? 0 : this.constantPool.length;
   }

   @Override
   public Iterator<Constant> iterator() {
      return Arrays.stream(this.constantPool).iterator();
   }

   public void setConstant(int var1, Constant var2) {
      this.constantPool[var1] = var2;
   }

   public void setConstantPool(Constant[] var1) {
      this.constantPool = var1;
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();

      for (int var2 = 1; var2 < this.constantPool.length; var2++) {
         var1.append(var2).append(")").append(this.constantPool[var2]).append("\n");
      }

      return var1.toString();
   }
}
