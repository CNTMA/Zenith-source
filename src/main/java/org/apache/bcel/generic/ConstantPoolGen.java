package org.apache.bcel.generic;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import org.apache.bcel.classfile.Constant;
import org.apache.bcel.classfile.ConstantCP;
import org.apache.bcel.classfile.ConstantClass;
import org.apache.bcel.classfile.ConstantDouble;
import org.apache.bcel.classfile.ConstantDynamic;
import org.apache.bcel.classfile.ConstantFieldref;
import org.apache.bcel.classfile.ConstantFloat;
import org.apache.bcel.classfile.ConstantInteger;
import org.apache.bcel.classfile.ConstantInterfaceMethodref;
import org.apache.bcel.classfile.ConstantInvokeDynamic;
import org.apache.bcel.classfile.ConstantLong;
import org.apache.bcel.classfile.ConstantMethodref;
import org.apache.bcel.classfile.ConstantNameAndType;
import org.apache.bcel.classfile.ConstantPool;
import org.apache.bcel.classfile.ConstantString;
import org.apache.bcel.classfile.ConstantUtf8;
import org.apache.bcel.classfile.Utility;

public class ConstantPoolGen {
   private static final int DEFAULT_BUFFER_SIZE = 256;
   private static final String METHODREF_DELIM = ":";
   private static final String IMETHODREF_DELIM = "#";
   private static final String FIELDREF_DELIM = "&";
   private static final String NAT_DELIM = "%";
   @Deprecated
   protected int size;
   @Deprecated
   protected Constant[] constants;
   @Deprecated
   protected int index = 1;
   private final Map<String, Integer> stringTable = new HashMap<>();
   private final Map<String, Integer> classTable = new HashMap<>();
   private final Map<String, Integer> utf8Table = new HashMap<>();
   private final Map<String, Integer> natTable = new HashMap<>();
   private final Map<String, Integer> cpTable = new HashMap<>();

   public ConstantPoolGen() {
      this.size = 256;
      this.constants = new Constant[this.size];
   }

   public ConstantPoolGen(Constant[] var1) {
      StringBuilder var2 = new StringBuilder(256);
      this.size = Math.min(Math.max(256, var1.length + 64), 65536);
      this.constants = new Constant[this.size];
      System.arraycopy(var1, 0, this.constants, 0, var1.length);
      if (var1.length > 0) {
         this.index = var1.length;
      }

      for (int var3 = 1; var3 < this.index; var3++) {
         Constant var4 = this.constants[var3];
         if (var4 instanceof ConstantString) {
            ConstantString var5 = (ConstantString)var4;
            ConstantUtf8 var6 = (ConstantUtf8)this.constants[var5.getStringIndex()];
            String var7 = var6.getBytes();
            if (!this.stringTable.containsKey(var7)) {
               this.stringTable.put(var7, var3);
            }
         } else if (var4 instanceof ConstantClass) {
            ConstantClass var13 = (ConstantClass)var4;
            ConstantUtf8 var17 = (ConstantUtf8)this.constants[var13.getNameIndex()];
            String var21 = var17.getBytes();
            if (!this.classTable.containsKey(var21)) {
               this.classTable.put(var21, var3);
            }
         } else if (var4 instanceof ConstantNameAndType) {
            ConstantNameAndType var14 = (ConstantNameAndType)var4;
            ConstantUtf8 var18 = (ConstantUtf8)this.constants[var14.getNameIndex()];
            ConstantUtf8 var22 = (ConstantUtf8)this.constants[var14.getSignatureIndex()];
            var2.append(var18.getBytes());
            var2.append("%");
            var2.append(var22.getBytes());
            String var8 = var2.toString();
            var2.delete(0, var2.length());
            if (!this.natTable.containsKey(var8)) {
               this.natTable.put(var8, var3);
            }
         } else if (var4 instanceof ConstantUtf8) {
            ConstantUtf8 var15 = (ConstantUtf8)var4;
            String var19 = var15.getBytes();
            if (!this.utf8Table.containsKey(var19)) {
               this.utf8Table.put(var19, var3);
            }
         } else if (var4 instanceof ConstantCP) {
            ConstantCP var16 = (ConstantCP)var4;
            String var20;
            if (var4 instanceof ConstantInvokeDynamic) {
               var20 = Integer.toString(((ConstantInvokeDynamic)var16).getBootstrapMethodAttrIndex());
            } else if (var4 instanceof ConstantDynamic) {
               var20 = Integer.toString(((ConstantDynamic)var16).getBootstrapMethodAttrIndex());
            } else {
               ConstantClass var26 = (ConstantClass)this.constants[var16.getClassIndex()];
               ConstantUtf8 var23 = (ConstantUtf8)this.constants[var26.getNameIndex()];
               var20 = Utility.pathToPackage(var23.getBytes());
            }

            ConstantNameAndType var27 = (ConstantNameAndType)this.constants[var16.getNameAndTypeIndex()];
            ConstantUtf8 var24 = (ConstantUtf8)this.constants[var27.getNameIndex()];
            String var9 = var24.getBytes();
            var24 = (ConstantUtf8)this.constants[var27.getSignatureIndex()];
            String var10 = var24.getBytes();
            String var11 = ":";
            if (var4 instanceof ConstantInterfaceMethodref) {
               var11 = "#";
            } else if (var4 instanceof ConstantFieldref) {
               var11 = "&";
            }

            var2.append(var20);
            var2.append(var11);
            var2.append(var9);
            var2.append(var11);
            var2.append(var10);
            String var12 = var2.toString();
            var2.delete(0, var2.length());
            if (!this.cpTable.containsKey(var12)) {
               this.cpTable.put(var12, var3);
            }
         }
      }
   }

   public ConstantPoolGen(ConstantPool var1) {
      this(var1.getConstantPool());
   }

   public int addArrayClass(ArrayType var1) {
      return this.addClass_(var1.getSignature());
   }

   public int addClass(ObjectType var1) {
      return this.addClass(var1.getClassName());
   }

   public int addClass(String var1) {
      return this.addClass_(var1.replace((char)46, (char)47));
   }

   private int addClass_(String var1) {
      int var2;
      if ((var2 = this.lookupClass(var1)) != -1) {
         return var2;
      }

      this.adjustSize();
      ConstantClass var3 = new ConstantClass(this.addUtf8(var1));
      int var4 = this.index;
      this.constants[this.index++] = var3;
      return this.computeIfAbsent(this.classTable, var1, var4);
   }

   public int addConstant(Constant var1, ConstantPoolGen var2) {
      Constant[] var3 = var2.getConstantPool().getConstantPool();
      switch (var1.getTag()) {
         case 1:
            return this.addUtf8(((ConstantUtf8)var1).getBytes());
         case 2:
         default:
            throw new IllegalArgumentException("Unknown constant type " + var1);
         case 3:
            return this.addInteger(((ConstantInteger)var1).getBytes());
         case 4:
            return this.addFloat(((ConstantFloat)var1).getBytes());
         case 5:
            return this.addLong(((ConstantLong)var1).getBytes());
         case 6:
            return this.addDouble(((ConstantDouble)var1).getBytes());
         case 7:
            ConstantClass var13 = (ConstantClass)var1;
            ConstantUtf8 var16 = (ConstantUtf8)var3[var13.getNameIndex()];
            return this.addClass(var16.getBytes());
         case 8:
            ConstantString var12 = (ConstantString)var1;
            ConstantUtf8 var15 = (ConstantUtf8)var3[var12.getStringIndex()];
            return this.addString(var15.getBytes());
         case 9:
         case 10:
         case 11:
            ConstantCP var11 = (ConstantCP)var1;
            ConstantClass var14 = (ConstantClass)var3[var11.getClassIndex()];
            ConstantNameAndType var17 = (ConstantNameAndType)var3[var11.getNameAndTypeIndex()];
            ConstantUtf8 var7 = (ConstantUtf8)var3[var14.getNameIndex()];
            String var8 = Utility.pathToPackage(var7.getBytes());
            var7 = (ConstantUtf8)var3[var17.getNameIndex()];
            String var9 = var7.getBytes();
            var7 = (ConstantUtf8)var3[var17.getSignatureIndex()];
            String var10 = var7.getBytes();
            switch (var1.getTag()) {
               case 9:
                  return this.addFieldref(var8, var9, var10);
               case 10:
                  return this.addMethodref(var8, var9, var10);
               case 11:
                  return this.addInterfaceMethodref(var8, var9, var10);
               default:
                  throw new IllegalArgumentException("Unknown constant type " + var1);
            }
         case 12:
            ConstantNameAndType var4 = (ConstantNameAndType)var1;
            ConstantUtf8 var5 = (ConstantUtf8)var3[var4.getNameIndex()];
            ConstantUtf8 var6 = (ConstantUtf8)var3[var4.getSignatureIndex()];
            return this.addNameAndType(var5.getBytes(), var6.getBytes());
      }
   }

   public int addDouble(double var1) {
      int var3;
      if ((var3 = this.lookupDouble(var1)) != -1) {
         return var3;
      }

      this.adjustSize();
      var3 = this.index;
      this.constants[this.index] = new ConstantDouble(var1);
      this.index += 2;
      return var3;
   }

   public int addFieldref(String var1, String var2, String var3) {
      int var4;
      if ((var4 = this.lookupFieldref(var1, var2, var3)) != -1) {
         return var4;
      }

      this.adjustSize();
      int var5 = this.addClass(var1);
      int var6 = this.addNameAndType(var2, var3);
      int var7 = this.index;
      this.constants[this.index++] = new ConstantFieldref(var5, var6);
      return this.computeIfAbsent(this.cpTable, var1 + "&" + var2 + "&" + var3, var7);
   }

   public int addFloat(float var1) {
      int var2;
      if ((var2 = this.lookupFloat(var1)) != -1) {
         return var2;
      }

      this.adjustSize();
      var2 = this.index;
      this.constants[this.index++] = new ConstantFloat(var1);
      return var2;
   }

   public int addInteger(int var1) {
      int var2;
      if ((var2 = this.lookupInteger(var1)) != -1) {
         return var2;
      }

      this.adjustSize();
      var2 = this.index;
      this.constants[this.index++] = new ConstantInteger(var1);
      return var2;
   }

   public int addInterfaceMethodref(MethodGen var1) {
      return this.addInterfaceMethodref(var1.getClassName(), var1.getName(), var1.getSignature());
   }

   public int addInterfaceMethodref(String var1, String var2, String var3) {
      int var4;
      if ((var4 = this.lookupInterfaceMethodref(var1, var2, var3)) != -1) {
         return var4;
      }

      this.adjustSize();
      int var5 = this.addClass(var1);
      int var6 = this.addNameAndType(var2, var3);
      int var7 = this.index;
      this.constants[this.index++] = new ConstantInterfaceMethodref(var5, var6);
      return this.computeIfAbsent(this.cpTable, var1 + "#" + var2 + "#" + var3, var7);
   }

   public int addLong(long var1) {
      int var3;
      if ((var3 = this.lookupLong(var1)) != -1) {
         return var3;
      }

      this.adjustSize();
      var3 = this.index;
      this.constants[this.index] = new ConstantLong(var1);
      this.index += 2;
      return var3;
   }

   public int addMethodref(MethodGen var1) {
      return this.addMethodref(var1.getClassName(), var1.getName(), var1.getSignature());
   }

   public int addMethodref(String var1, String var2, String var3) {
      int var4;
      if ((var4 = this.lookupMethodref(var1, var2, var3)) != -1) {
         return var4;
      }

      this.adjustSize();
      int var5 = this.addNameAndType(var2, var3);
      int var6 = this.addClass(var1);
      int var7 = this.index;
      this.constants[this.index++] = new ConstantMethodref(var6, var5);
      return this.computeIfAbsent(this.cpTable, var1 + ":" + var2 + ":" + var3, var7);
   }

   public int addNameAndType(String var1, String var2) {
      int var3;
      if ((var3 = this.lookupNameAndType(var1, var2)) != -1) {
         return var3;
      }

      this.adjustSize();
      int var4 = this.addUtf8(var1);
      int var5 = this.addUtf8(var2);
      var3 = this.index;
      this.constants[this.index++] = new ConstantNameAndType(var4, var5);
      return this.computeIfAbsent(this.natTable, var1 + "%" + var2, var3);
   }

   public int addString(String var1) {
      int var2;
      if ((var2 = this.lookupString(var1)) != -1) {
         return var2;
      }

      int var3 = this.addUtf8(var1);
      this.adjustSize();
      ConstantString var4 = new ConstantString(var3);
      var2 = this.index;
      this.constants[this.index++] = var4;
      return this.computeIfAbsent(this.stringTable, var1, var2);
   }

   public int addUtf8(String var1) {
      int var2;
      if ((var2 = this.lookupUtf8(var1)) != -1) {
         return var2;
      }

      this.adjustSize();
      var2 = this.index;
      this.constants[this.index++] = new ConstantUtf8(var1);
      return this.computeIfAbsent(this.utf8Table, var1, var2);
   }

   protected void adjustSize() {
      if (this.index + 3 >= 65536) {
         throw new IllegalStateException("The number of constants " + (this.index + 3) + " is over the size of the constant pool: " + 65535);
      }

      if (this.index + 3 >= this.size) {
         Constant[] var1 = this.constants;
         this.size *= 2;
         this.size = Math.min(this.size, 65536);
         this.constants = new Constant[this.size];
         System.arraycopy(var1, 0, this.constants, 0, this.index);
      }
   }

   private int computeIfAbsent(Map<String, Integer> var1, String var2, int var3) {
      return var1.computeIfAbsent(var2, var1x -> var3);
   }

   public Constant getConstant(int var1) {
      return this.constants[var1];
   }

   public ConstantPool getConstantPool() {
      return new ConstantPool(this.constants);
   }

   public ConstantPool getFinalConstantPool() {
      return new ConstantPool(Arrays.copyOf(this.constants, this.index));
   }

   private int getIndex(Map<String, Integer> var1, String var2) {
      return this.toIndex((Integer)var1.get(var2));
   }

   public int getSize() {
      return this.index;
   }

   public int lookupClass(String var1) {
      return this.getIndex(this.classTable, var1.replace((char)46, (char)47));
   }

   public int lookupDouble(double var1) {
      long var3 = Double.doubleToLongBits(var1);

      for (int var5 = 1; var5 < this.index; var5++) {
         if (this.constants[var5] instanceof ConstantDouble) {
            ConstantDouble var6 = (ConstantDouble)this.constants[var5];
            if (Double.doubleToLongBits(var6.getBytes()) == var3) {
               return var5;
            }
         }
      }

      return -1;
   }

   public int lookupFieldref(String var1, String var2, String var3) {
      return this.getIndex(this.cpTable, var1 + "&" + var2 + "&" + var3);
   }

   public int lookupFloat(float var1) {
      int var2 = Float.floatToIntBits(var1);

      for (int var3 = 1; var3 < this.index; var3++) {
         if (this.constants[var3] instanceof ConstantFloat) {
            ConstantFloat var4 = (ConstantFloat)this.constants[var3];
            if (Float.floatToIntBits(var4.getBytes()) == var2) {
               return var3;
            }
         }
      }

      return -1;
   }

   public int lookupInteger(int var1) {
      for (int var2 = 1; var2 < this.index; var2++) {
         if (this.constants[var2] instanceof ConstantInteger) {
            ConstantInteger var3 = (ConstantInteger)this.constants[var2];
            if (var3.getBytes() == var1) {
               return var2;
            }
         }
      }

      return -1;
   }

   public int lookupInterfaceMethodref(MethodGen var1) {
      return this.lookupInterfaceMethodref(var1.getClassName(), var1.getName(), var1.getSignature());
   }

   public int lookupInterfaceMethodref(String var1, String var2, String var3) {
      return this.getIndex(this.cpTable, var1 + "#" + var2 + "#" + var3);
   }

   public int lookupLong(long var1) {
      for (int var3 = 1; var3 < this.index; var3++) {
         if (this.constants[var3] instanceof ConstantLong) {
            ConstantLong var4 = (ConstantLong)this.constants[var3];
            if (var4.getBytes() == var1) {
               return var3;
            }
         }
      }

      return -1;
   }

   public int lookupMethodref(MethodGen var1) {
      return this.lookupMethodref(var1.getClassName(), var1.getName(), var1.getSignature());
   }

   public int lookupMethodref(String var1, String var2, String var3) {
      return this.getIndex(this.cpTable, var1 + ":" + var2 + ":" + var3);
   }

   public int lookupNameAndType(String var1, String var2) {
      return this.getIndex(this.natTable, var1 + "%" + var2);
   }

   public int lookupString(String var1) {
      return this.getIndex(this.stringTable, var1);
   }

   public int lookupUtf8(String var1) {
      return this.getIndex(this.utf8Table, var1);
   }

   public void setConstant(int var1, Constant var2) {
      this.constants[var1] = var2;
   }

   private int toIndex(Integer var1) {
      return var1 != null ? var1 : -1;
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();

      for (int var2 = 1; var2 < this.index; var2++) {
         var1.append(var2).append(")").append(this.constants[var2]).append("\n");
      }

      return var1.toString();
   }
}
