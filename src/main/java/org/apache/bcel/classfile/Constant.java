package org.apache.bcel.classfile;

import java.io.DataInput;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.Objects;
import org.apache.bcel.Const;
import org.apache.bcel.util.BCELComparator;

public abstract class Constant implements Cloneable, Node {
   private static BCELComparator bcelComparator = new BCELComparator() {
      @Override
      public boolean equals(Object var1, Object var2) {
         Constant var3 = (Constant)var1;
         Constant var4 = (Constant)var2;
         return Objects.equals(var3.toString(), var4.toString());
      }

      @Override
      public int hashCode(Object var1) {
         Constant var2 = (Constant)var1;
         return var2.toString().hashCode();
      }
   };
   @java.lang.Deprecated
   protected byte tag;

   public static BCELComparator getComparator() {
      return bcelComparator;
   }

   public static Constant readConstant(DataInput var0) throws IOException, ClassFormatException {
      byte var1 = var0.readByte();
      switch (var1) {
         case 1:
            return ConstantUtf8.getInstance(var0);
         case 2:
         case 13:
         case 14:
         default:
            throw new ClassFormatException("Invalid byte tag in constant pool: " + var1);
         case 3:
            return new ConstantInteger(var0);
         case 4:
            return new ConstantFloat(var0);
         case 5:
            return new ConstantLong(var0);
         case 6:
            return new ConstantDouble(var0);
         case 7:
            return new ConstantClass(var0);
         case 8:
            return new ConstantString(var0);
         case 9:
            return new ConstantFieldref(var0);
         case 10:
            return new ConstantMethodref(var0);
         case 11:
            return new ConstantInterfaceMethodref(var0);
         case 12:
            return new ConstantNameAndType(var0);
         case 15:
            return new ConstantMethodHandle(var0);
         case 16:
            return new ConstantMethodType(var0);
         case 17:
            return new ConstantDynamic(var0);
         case 18:
            return new ConstantInvokeDynamic(var0);
         case 19:
            return new ConstantModule(var0);
         case 20:
            return new ConstantPackage(var0);
      }
   }

   public static void setComparator(BCELComparator var0) {
      bcelComparator = var0;
   }

   Constant(byte var1) {
      this.tag = var1;
   }

   @Override
   public abstract void accept(Visitor var1);

   @Override
   public Object clone() {
      try {
         return super.clone();
      } catch (CloneNotSupportedException var2) {
         throw new Error("Clone Not Supported");
      }
   }

   public Constant copy() {
      try {
         return (Constant)super.clone();
      } catch (CloneNotSupportedException var2) {
         return null;
      }
   }

   public abstract void dump(DataOutputStream var1) throws IOException;

   @Override
   public boolean equals(Object var1) {
      return bcelComparator.equals(this, var1);
   }

   public final byte getTag() {
      return this.tag;
   }

   @Override
   public int hashCode() {
      return bcelComparator.hashCode(this);
   }

   @Override
   public String toString() {
      return Const.getConstantName(this.tag) + "[" + this.tag + "]";
   }
}
