package org.mozilla.classfile;

import org.mozilla.javascript.ObjToIntMap;
import org.mozilla.javascript.UintMap;

final class ConstantPool {
   private static final int ConstantPoolSize = 256;
   static final byte CONSTANT_Class = 7;
   static final byte CONSTANT_Fieldref = 9;
   static final byte CONSTANT_Methodref = 10;
   static final byte CONSTANT_InterfaceMethodref = 11;
   static final byte CONSTANT_String = 8;
   static final byte CONSTANT_Integer = 3;
   static final byte CONSTANT_Float = 4;
   static final byte CONSTANT_Long = 5;
   static final byte CONSTANT_Double = 6;
   static final byte CONSTANT_NameAndType = 12;
   static final byte CONSTANT_Utf8 = 1;
   static final byte CONSTANT_MethodType = 16;
   static final byte CONSTANT_MethodHandle = 15;
   static final byte CONSTANT_InvokeDynamic = 18;
   private ClassFileWriter cfw;
   private static final int MAX_UTF_ENCODING_SIZE = 65535;
   private UintMap itsStringConstHash = new UintMap();
   private ObjToIntMap itsUtf8Hash = new ObjToIntMap();
   private ObjToIntMap itsFieldRefHash = new ObjToIntMap();
   private ObjToIntMap itsMethodRefHash = new ObjToIntMap();
   private ObjToIntMap itsClassHash = new ObjToIntMap();
   private ObjToIntMap itsConstantHash = new ObjToIntMap();
   private int itsTop;
   private int itsTopIndex;
   private UintMap itsConstantData = new UintMap();
   private UintMap itsPoolTypes = new UintMap();
   private byte[] itsPool;

   ConstantPool(ClassFileWriter var1) {
      this.cfw = var1;
      this.itsTopIndex = 1;
      this.itsPool = new byte[256];
      this.itsTop = 0;
   }

   int write(byte[] var1, int var2) {
      var2 = ClassFileWriter.putInt16((short)this.itsTopIndex, var1, var2);
      System.arraycopy(this.itsPool, 0, var1, var2, this.itsTop);
      return var2 + this.itsTop;
   }

   int getWriteSize() {
      return 2 + this.itsTop;
   }

   int addConstant(int var1) {
      this.ensure(5);
      this.itsPool[this.itsTop++] = 3;
      this.itsTop = ClassFileWriter.putInt32(var1, this.itsPool, this.itsTop);
      this.itsPoolTypes.put(this.itsTopIndex, 3);
      return (short)(this.itsTopIndex++);
   }

   int addConstant(long var1) {
      this.ensure(9);
      this.itsPool[this.itsTop++] = 5;
      this.itsTop = ClassFileWriter.putInt64(var1, this.itsPool, this.itsTop);
      int var3 = this.itsTopIndex;
      this.itsTopIndex += 2;
      this.itsPoolTypes.put(var3, 5);
      return var3;
   }

   int addConstant(float var1) {
      this.ensure(5);
      this.itsPool[this.itsTop++] = 4;
      int var2 = Float.floatToIntBits(var1);
      this.itsTop = ClassFileWriter.putInt32(var2, this.itsPool, this.itsTop);
      this.itsPoolTypes.put(this.itsTopIndex, 4);
      return this.itsTopIndex++;
   }

   int addConstant(double var1) {
      this.ensure(9);
      this.itsPool[this.itsTop++] = 6;
      long var3 = Double.doubleToLongBits(var1);
      this.itsTop = ClassFileWriter.putInt64(var3, this.itsPool, this.itsTop);
      int var5 = this.itsTopIndex;
      this.itsTopIndex += 2;
      this.itsPoolTypes.put(var5, 6);
      return var5;
   }

   int addConstant(String var1) {
      int var2 = '\uffff' & this.addUtf8(var1);
      int var3 = this.itsStringConstHash.getInt(var2, -1);
      if (var3 == -1) {
         var3 = this.itsTopIndex++;
         this.ensure(3);
         this.itsPool[this.itsTop++] = 8;
         this.itsTop = ClassFileWriter.putInt16(var2, this.itsPool, this.itsTop);
         this.itsStringConstHash.put(var2, var3);
      }

      this.itsPoolTypes.put(var3, 8);
      return var3;
   }

   int addConstant(Object var1) {
      if (var1 instanceof Integer || var1 instanceof Byte || var1 instanceof Short) {
         return this.addConstant(((Number)var1).intValue());
      } else if (var1 instanceof Character) {
         return this.addConstant(((Character)var1).charValue());
      } else if (var1 instanceof Boolean) {
         return this.addConstant((Boolean)var1 ? 1 : 0);
      } else if (var1 instanceof Float) {
         return this.addConstant(((Float)var1).floatValue());
      } else if (var1 instanceof Long) {
         return this.addConstant(((Long)var1).longValue());
      } else if (var1 instanceof Double) {
         return this.addConstant(((Double)var1).doubleValue());
      } else if (var1 instanceof String) {
         return this.addConstant((String)var1);
      } else if (var1 instanceof ClassFileWriter.MHandle) {
         return this.addMethodHandle((ClassFileWriter.MHandle)var1);
      } else {
         throw new IllegalArgumentException("value " + var1);
      }
   }

   boolean isUnderUtfEncodingLimit(String var1) {
      int var2 = var1.length();
      if (var2 * 3 <= 65535) {
         return true;
      } else {
         return var2 > 65535 ? false : var2 == this.getUtfEncodingLimit(var1, 0, var2);
      }
   }

   int getUtfEncodingLimit(String var1, int var2, int var3) {
      if ((var3 - var2) * 3 <= 65535) {
         return var3;
      }

      int var4 = 65535;

      for (int var5 = var2; var5 != var3; var5++) {
         char var6 = var1.charAt(var5);
         if (0 != var6 && var6 <= 127) {
            var4--;
         } else if (var6 < 2047) {
            var4 -= 2;
         } else {
            var4 -= 3;
         }

         if (var4 < 0) {
            return var5;
         }
      }

      return var3;
   }

   short addUtf8(String var1) {
      int var2 = this.itsUtf8Hash.get(var1, -1);
      if (var2 == -1) {
         int var3 = var1.length();
         boolean var4;
         if (var3 > 65535) {
            var4 = true;
         } else {
            var4 = false;
            this.ensure(3 + var3 * 3);
            int var5 = this.itsTop;
            this.itsPool[var5++] = 1;
            var5 += 2;
            char[] var6 = this.cfw.getCharBuffer(var3);
            var1.getChars(0, var3, var6, 0);

            for (int var7 = 0; var7 != var3; var7++) {
               char var8 = var6[var7];
               if (var8 != 0 && var8 <= 127) {
                  this.itsPool[var5++] = (byte)var8;
               } else if (var8 > 2047) {
                  this.itsPool[var5++] = (byte)(224 | var8 >> '\f');
                  this.itsPool[var5++] = (byte)(128 | var8 >> 6 & 63);
                  this.itsPool[var5++] = (byte)(128 | var8 & 63);
               } else {
                  this.itsPool[var5++] = (byte)(192 | var8 >> 6);
                  this.itsPool[var5++] = (byte)(128 | var8 & 63);
               }
            }

            int var14 = var5 - (this.itsTop + 1 + 2);
            if (var14 > 65535) {
               var4 = true;
            } else {
               this.itsPool[this.itsTop + 1] = (byte)(var14 >>> 8);
               this.itsPool[this.itsTop + 2] = (byte)var14;
               this.itsTop = var5;
               var2 = this.itsTopIndex++;
               this.itsUtf8Hash.put(var1, var2);
            }
         }

         if (var4) {
            throw new IllegalArgumentException("Too big string");
         }
      }

      this.setConstantData(var2, var1);
      this.itsPoolTypes.put(var2, 1);
      return (short)var2;
   }

   private short addNameAndType(String var1, String var2) {
      short var3 = this.addUtf8(var1);
      short var4 = this.addUtf8(var2);
      this.ensure(5);
      this.itsPool[this.itsTop++] = 12;
      this.itsTop = ClassFileWriter.putInt16(var3, this.itsPool, this.itsTop);
      this.itsTop = ClassFileWriter.putInt16(var4, this.itsPool, this.itsTop);
      this.itsPoolTypes.put(this.itsTopIndex, 12);
      return (short)(this.itsTopIndex++);
   }

   short addClass(String var1) {
      int var2 = this.itsClassHash.get(var1, -1);
      if (var2 == -1) {
         String var3 = var1;
         if (var1.indexOf(46) > 0) {
            var3 = ClassFileWriter.getSlashedForm(var1);
            var2 = this.itsClassHash.get(var3, -1);
            if (var2 != -1) {
               this.itsClassHash.put(var1, var2);
            }
         }

         if (var2 == -1) {
            short var4 = this.addUtf8(var3);
            this.ensure(3);
            this.itsPool[this.itsTop++] = 7;
            this.itsTop = ClassFileWriter.putInt16(var4, this.itsPool, this.itsTop);
            var2 = this.itsTopIndex++;
            this.itsClassHash.put(var3, var2);
            if (!var1.equals(var3)) {
               this.itsClassHash.put(var1, var2);
            }
         }
      }

      this.setConstantData(var2, var1);
      this.itsPoolTypes.put(var2, 7);
      return (short)var2;
   }

   short addFieldRef(String var1, String var2, String var3) {
      FieldOrMethodRef var4 = new FieldOrMethodRef(var1, var2, var3);
      int var5 = this.itsFieldRefHash.get(var4, -1);
      if (var5 == -1) {
         short var6 = this.addNameAndType(var2, var3);
         short var7 = this.addClass(var1);
         this.ensure(5);
         this.itsPool[this.itsTop++] = 9;
         this.itsTop = ClassFileWriter.putInt16(var7, this.itsPool, this.itsTop);
         this.itsTop = ClassFileWriter.putInt16(var6, this.itsPool, this.itsTop);
         var5 = this.itsTopIndex++;
         this.itsFieldRefHash.put(var4, var5);
      }

      this.setConstantData(var5, var4);
      this.itsPoolTypes.put(var5, 9);
      return (short)var5;
   }

   short addMethodRef(String var1, String var2, String var3) {
      FieldOrMethodRef var4 = new FieldOrMethodRef(var1, var2, var3);
      int var5 = this.itsMethodRefHash.get(var4, -1);
      if (var5 == -1) {
         short var6 = this.addNameAndType(var2, var3);
         short var7 = this.addClass(var1);
         this.ensure(5);
         this.itsPool[this.itsTop++] = 10;
         this.itsTop = ClassFileWriter.putInt16(var7, this.itsPool, this.itsTop);
         this.itsTop = ClassFileWriter.putInt16(var6, this.itsPool, this.itsTop);
         var5 = this.itsTopIndex++;
         this.itsMethodRefHash.put(var4, var5);
      }

      this.setConstantData(var5, var4);
      this.itsPoolTypes.put(var5, 10);
      return (short)var5;
   }

   short addInterfaceMethodRef(String var1, String var2, String var3) {
      short var4 = this.addNameAndType(var2, var3);
      short var5 = this.addClass(var1);
      this.ensure(5);
      this.itsPool[this.itsTop++] = 11;
      this.itsTop = ClassFileWriter.putInt16(var5, this.itsPool, this.itsTop);
      this.itsTop = ClassFileWriter.putInt16(var4, this.itsPool, this.itsTop);
      FieldOrMethodRef var6 = new FieldOrMethodRef(var1, var2, var3);
      this.setConstantData(this.itsTopIndex, var6);
      this.itsPoolTypes.put(this.itsTopIndex, 11);
      return (short)(this.itsTopIndex++);
   }

   short addInvokeDynamic(String var1, String var2, int var3) {
      ConstantEntry var4 = new ConstantEntry(18, var3, var1, var2);
      int var5 = this.itsConstantHash.get(var4, -1);
      if (var5 == -1) {
         short var6 = this.addNameAndType(var1, var2);
         this.ensure(5);
         this.itsPool[this.itsTop++] = 18;
         this.itsTop = ClassFileWriter.putInt16(var3, this.itsPool, this.itsTop);
         this.itsTop = ClassFileWriter.putInt16(var6, this.itsPool, this.itsTop);
         var5 = this.itsTopIndex++;
         this.itsConstantHash.put(var4, var5);
         this.setConstantData(var5, var2);
         this.itsPoolTypes.put(var5, 18);
      }

      return (short)var5;
   }

   short addMethodHandle(ClassFileWriter.MHandle var1) {
      int var2 = this.itsConstantHash.get(var1, -1);
      if (var2 == -1) {
         short var3;
         if (var1.tag <= 4) {
            var3 = this.addFieldRef(var1.owner, var1.name, var1.desc);
         } else if (var1.tag == 9) {
            var3 = this.addInterfaceMethodRef(var1.owner, var1.name, var1.desc);
         } else {
            var3 = this.addMethodRef(var1.owner, var1.name, var1.desc);
         }

         this.ensure(4);
         this.itsPool[this.itsTop++] = 15;
         this.itsPool[this.itsTop++] = var1.tag;
         this.itsTop = ClassFileWriter.putInt16(var3, this.itsPool, this.itsTop);
         var2 = this.itsTopIndex++;
         this.itsConstantHash.put(var1, var2);
         this.itsPoolTypes.put(var2, 15);
      }

      return (short)var2;
   }

   Object getConstantData(int var1) {
      return this.itsConstantData.getObject(var1);
   }

   void setConstantData(int var1, Object var2) {
      this.itsConstantData.put(var1, var2);
   }

   byte getConstantType(int var1) {
      return (byte)this.itsPoolTypes.getInt(var1, 0);
   }

   private void ensure(int var1) {
      if (this.itsTop + var1 > this.itsPool.length) {
         int var2 = this.itsPool.length * 2;
         if (this.itsTop + var1 > var2) {
            var2 = this.itsTop + var1;
         }

         byte[] var3 = new byte[var2];
         System.arraycopy(this.itsPool, 0, var3, 0, this.itsTop);
         this.itsPool = var3;
      }
   }
}
