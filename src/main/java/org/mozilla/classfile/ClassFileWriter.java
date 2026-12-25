package org.mozilla.classfile;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Arrays;
import org.mozilla.javascript.Kit;
import org.mozilla.javascript.ObjArray;
import org.mozilla.javascript.UintMap;

public class ClassFileWriter {
   public static final short ACC_PUBLIC = 1;
   public static final short ACC_PRIVATE = 2;
   public static final short ACC_PROTECTED = 4;
   public static final short ACC_STATIC = 8;
   public static final short ACC_FINAL = 16;
   public static final short ACC_SUPER = 32;
   public static final short ACC_SYNCHRONIZED = 32;
   public static final short ACC_VOLATILE = 64;
   public static final short ACC_TRANSIENT = 128;
   public static final short ACC_NATIVE = 256;
   public static final short ACC_ABSTRACT = 1024;
   private int[] itsSuperBlockStarts = null;
   private int itsSuperBlockStartsTop = 0;
   private static final int SuperBlockStartsSize = 4;
   private UintMap itsJumpFroms = null;
   private static final int LineNumberTableSize = 16;
   private static final int ExceptionTableSize = 4;
   private static final int MajorVersion;
   private static final int MinorVersion;
   private static final boolean GenerateStackMap;
   private static final int FileHeaderConstant = -889275714;
   private static final boolean DEBUGSTACK = false;
   private static final boolean DEBUGLABELS = false;
   private static final boolean DEBUGCODE = false;
   private String generatedClassName;
   private ExceptionTableEntry[] itsExceptionTable;
   private int itsExceptionTableTop;
   private int[] itsLineNumberTable;
   private int itsLineNumberTableTop;
   private byte[] itsCodeBuffer = new byte[256];
   private int itsCodeBufferTop;
   private ConstantPool itsConstantPool;
   private ClassFileMethod itsCurrentMethod;
   private short itsStackTop;
   private short itsMaxStack;
   private short itsMaxLocals;
   private ObjArray itsMethods = new ObjArray();
   private ObjArray itsFields = new ObjArray();
   private ObjArray itsInterfaces = new ObjArray();
   private short itsFlags;
   private short itsThisClassIndex;
   private short itsSuperClassIndex;
   private short itsSourceFileNameIndex;
   private static final int MIN_LABEL_TABLE_SIZE = 32;
   private int[] itsLabelTable;
   private int itsLabelTableTop;
   private static final int MIN_FIXUP_TABLE_SIZE = 40;
   private long[] itsFixupTable;
   private int itsFixupTableTop;
   private ObjArray itsVarDescriptors;
   private ObjArray itsBootstrapMethods;
   private int itsBootstrapMethodsLength = 0;
   private char[] tmpCharBuffer = new char[64];

   public ClassFileWriter(String var1, String var2, String var3) {
      this.generatedClassName = var1;
      this.itsConstantPool = new ConstantPool(this);
      this.itsThisClassIndex = this.itsConstantPool.addClass(var1);
      this.itsSuperClassIndex = this.itsConstantPool.addClass(var2);
      if (var3 != null) {
         this.itsSourceFileNameIndex = this.itsConstantPool.addUtf8(var3);
      }

      this.itsFlags = 33;
   }

   public final String getClassName() {
      return this.generatedClassName;
   }

   public void addInterface(String var1) {
      short var2 = this.itsConstantPool.addClass(var1);
      this.itsInterfaces.add(var2);
   }

   public void setFlags(short var1) {
      this.itsFlags = var1;
   }

   static String getSlashedForm(String var0) {
      return var0.replace('.', '/');
   }

   public static String classNameToSignature(String var0) {
      int var1 = var0.length();
      int var2 = 1 + var1;
      char[] var3 = new char[var2 + 1];
      var3[0] = 'L';
      var3[var2] = ';';
      var0.getChars(0, var1, var3, 1);

      for (int var4 = 1; var4 != var2; var4++) {
         if (var3[var4] == '.') {
            var3[var4] = '/';
         }
      }

      return new String(var3, 0, var2 + 1);
   }

   public void addField(String var1, String var2, short var3) {
      short var4 = this.itsConstantPool.addUtf8(var1);
      short var5 = this.itsConstantPool.addUtf8(var2);
      this.itsFields.add(new ClassFileField(var4, var5, var3));
   }

   public void addField(String var1, String var2, short var3, int var4) {
      short var5 = this.itsConstantPool.addUtf8(var1);
      short var6 = this.itsConstantPool.addUtf8(var2);
      ClassFileField var7 = new ClassFileField(var5, var6, var3);
      var7.setAttributes(this.itsConstantPool.addUtf8("ConstantValue"), (short)0, (short)0, this.itsConstantPool.addConstant(var4));
      this.itsFields.add(var7);
   }

   public void addField(String var1, String var2, short var3, long var4) {
      short var6 = this.itsConstantPool.addUtf8(var1);
      short var7 = this.itsConstantPool.addUtf8(var2);
      ClassFileField var8 = new ClassFileField(var6, var7, var3);
      var8.setAttributes(this.itsConstantPool.addUtf8("ConstantValue"), (short)0, (short)2, this.itsConstantPool.addConstant(var4));
      this.itsFields.add(var8);
   }

   public void addField(String var1, String var2, short var3, double var4) {
      short var6 = this.itsConstantPool.addUtf8(var1);
      short var7 = this.itsConstantPool.addUtf8(var2);
      ClassFileField var8 = new ClassFileField(var6, var7, var3);
      var8.setAttributes(this.itsConstantPool.addUtf8("ConstantValue"), (short)0, (short)2, this.itsConstantPool.addConstant(var4));
      this.itsFields.add(var8);
   }

   public void addVariableDescriptor(String var1, String var2, int var3, int var4) {
      short var5 = this.itsConstantPool.addUtf8(var1);
      short var6 = this.itsConstantPool.addUtf8(var2);
      int[] var7 = new int[]{var5, var6, var3, var4};
      if (this.itsVarDescriptors == null) {
         this.itsVarDescriptors = new ObjArray();
      }

      this.itsVarDescriptors.add(var7);
   }

   public void startMethod(String var1, String var2, short var3) {
      short var4 = this.itsConstantPool.addUtf8(var1);
      short var5 = this.itsConstantPool.addUtf8(var2);
      this.itsCurrentMethod = new ClassFileMethod(var1, var4, var2, var5, var3);
      this.itsJumpFroms = new UintMap();
      this.itsMethods.add(this.itsCurrentMethod);
      this.addSuperBlockStart(0);
   }

   public void stopMethod(short var1) {
      if (this.itsCurrentMethod == null) {
         throw new IllegalStateException("No method to stop");
      }

      this.fixLabelGotos();
      this.itsMaxLocals = var1;
      ClassFileWriter.StackMapTable var2 = null;
      if (GenerateStackMap) {
         this.finalizeSuperBlockStarts();
         var2 = new ClassFileWriter.StackMapTable();
         var2.generate();
      }

      int var3 = 0;
      if (this.itsLineNumberTable != null) {
         var3 = 8 + this.itsLineNumberTableTop * 4;
      }

      int var4 = 0;
      if (this.itsVarDescriptors != null) {
         var4 = 8 + this.itsVarDescriptors.size() * 10;
      }

      int var5 = 0;
      if (var2 != null) {
         int var6 = var2.computeWriteSize();
         if (var6 > 0) {
            var5 = 6 + var6;
         }
      }

      int var21 = 14 + this.itsCodeBufferTop + 2 + this.itsExceptionTableTop * 8 + 2 + var3 + var4 + var5;
      if (var21 > 65536) {
         throw new ClassFileWriter.ClassFileFormatException("generated bytecode for method exceeds 64K limit.");
      }

      byte[] var7 = new byte[var21];
      int var8 = 0;
      short var9 = this.itsConstantPool.addUtf8("Code");
      var8 = putInt16(var9, var7, var8);
      var21 -= 6;
      var8 = putInt32(var21, var7, var8);
      var8 = putInt16(this.itsMaxStack, var7, var8);
      var8 = putInt16(this.itsMaxLocals, var7, var8);
      var8 = putInt32(this.itsCodeBufferTop, var7, var8);
      System.arraycopy(this.itsCodeBuffer, 0, var7, var8, this.itsCodeBufferTop);
      var8 += this.itsCodeBufferTop;
      if (this.itsExceptionTableTop > 0) {
         var8 = putInt16(this.itsExceptionTableTop, var7, var8);

         for (int var10 = 0; var10 < this.itsExceptionTableTop; var10++) {
            ExceptionTableEntry var11 = this.itsExceptionTable[var10];
            int var12 = this.getLabelPC(var11.itsStartLabel);
            int var13 = this.getLabelPC(var11.itsEndLabel);
            int var14 = this.getLabelPC(var11.itsHandlerLabel);
            short var15 = var11.itsCatchType;
            if (var12 == -1) {
               throw new IllegalStateException("start label not defined");
            }

            if (var13 == -1) {
               throw new IllegalStateException("end label not defined");
            }

            if (var14 == -1) {
               throw new IllegalStateException("handler label not defined");
            }

            var8 = putInt16(var12, var7, var8);
            var8 = putInt16(var13, var7, var8);
            var8 = putInt16(var14, var7, var8);
            var8 = putInt16(var15, var7, var8);
         }
      } else {
         var8 = putInt16(0, var7, var8);
      }

      int var44 = 0;
      if (this.itsLineNumberTable != null) {
         var44++;
      }

      if (this.itsVarDescriptors != null) {
         var44++;
      }

      if (var5 > 0) {
         var44++;
      }

      var8 = putInt16(var44, var7, var8);
      if (this.itsLineNumberTable != null) {
         short var45 = this.itsConstantPool.addUtf8("LineNumberTable");
         var8 = putInt16(var45, var7, var8);
         int var48 = 2 + this.itsLineNumberTableTop * 4;
         var8 = putInt32(var48, var7, var8);
         var8 = putInt16(this.itsLineNumberTableTop, var7, var8);

         for (int var50 = 0; var50 < this.itsLineNumberTableTop; var50++) {
            var8 = putInt32(this.itsLineNumberTable[var50], var7, var8);
         }
      }

      if (this.itsVarDescriptors != null) {
         short var46 = this.itsConstantPool.addUtf8("LocalVariableTable");
         var8 = putInt16(var46, var7, var8);
         int var49 = this.itsVarDescriptors.size();
         int var51 = 2 + var49 * 10;
         var8 = putInt32(var51, var7, var8);
         var8 = putInt16(var49, var7, var8);

         for (int var52 = 0; var52 < var49; var52++) {
            int[] var53 = (int[])this.itsVarDescriptors.get(var52);
            int var16 = var53[0];
            int var17 = var53[1];
            int var18 = var53[2];
            int var19 = var53[3];
            int var20 = this.itsCodeBufferTop - var18;
            var8 = putInt16(var18, var7, var8);
            var8 = putInt16(var20, var7, var8);
            var8 = putInt16(var16, var7, var8);
            var8 = putInt16(var17, var7, var8);
            var8 = putInt16(var19, var7, var8);
         }
      }

      if (var5 > 0) {
         short var47 = this.itsConstantPool.addUtf8("StackMapTable");
         var8 = putInt16(var47, var7, var8);
         var8 = var2.write(var7, var8);
      }

      this.itsCurrentMethod.setCodeAttribute(var7);
      this.itsExceptionTable = null;
      this.itsExceptionTableTop = 0;
      this.itsLineNumberTableTop = 0;
      this.itsCodeBufferTop = 0;
      this.itsCurrentMethod = null;
      this.itsMaxStack = 0;
      this.itsStackTop = 0;
      this.itsLabelTableTop = 0;
      this.itsFixupTableTop = 0;
      this.itsVarDescriptors = null;
      this.itsSuperBlockStarts = null;
      this.itsSuperBlockStartsTop = 0;
      this.itsJumpFroms = null;
   }

   public void add(int var1) {
      if (opcodeCount(var1) != 0) {
         throw new IllegalArgumentException("Unexpected operands");
      }

      int var2 = this.itsStackTop + stackChange(var1);
      if (var2 < 0 || 32767 < var2) {
         badStack(var2);
      }

      this.addToCodeBuffer(var1);
      this.itsStackTop = (short)var2;
      if (var2 > this.itsMaxStack) {
         this.itsMaxStack = (short)var2;
      }

      if (var1 == 191) {
         this.addSuperBlockStart(this.itsCodeBufferTop);
      }
   }

   public void add(int var1, int var2) {
      int var3 = this.itsStackTop + stackChange(var1);
      if (var3 < 0 || 32767 < var3) {
         badStack(var3);
      }

      switch (var1) {
         case 16:
            if ((byte)var2 != var2) {
               throw new IllegalArgumentException("out of range byte");
            }

            this.addToCodeBuffer(var1);
            this.addToCodeBuffer((byte)var2);
            break;
         case 17:
            if ((short)var2 != var2) {
               throw new IllegalArgumentException("out of range short");
            }

            this.addToCodeBuffer(var1);
            this.addToCodeInt16(var2);
            break;
         case 18:
         case 19:
         case 20:
            if (0 > var2 || var2 >= 65536) {
               throw new ClassFileWriter.ClassFileFormatException("out of range index");
            }

            if (var2 < 256 && var1 != 19 && var1 != 20) {
               this.addToCodeBuffer(var1);
               this.addToCodeBuffer(var2);
            } else {
               if (var1 == 18) {
                  this.addToCodeBuffer(19);
               } else {
                  this.addToCodeBuffer(var1);
               }

               this.addToCodeInt16(var2);
            }
            break;
         case 21:
         case 22:
         case 23:
         case 24:
         case 25:
         case 54:
         case 55:
         case 56:
         case 57:
         case 58:
         case 169:
            if (var2 < 0 || 65536 <= var2) {
               throw new ClassFileWriter.ClassFileFormatException("out of range variable");
            }

            if (var2 >= 256) {
               this.addToCodeBuffer(196);
               this.addToCodeBuffer(var1);
               this.addToCodeInt16(var2);
            } else {
               this.addToCodeBuffer(var1);
               this.addToCodeBuffer(var2);
            }
            break;
         case 167:
            this.addSuperBlockStart(this.itsCodeBufferTop + 3);
         case 153:
         case 154:
         case 155:
         case 156:
         case 157:
         case 158:
         case 159:
         case 160:
         case 161:
         case 162:
         case 163:
         case 164:
         case 165:
         case 166:
         case 168:
         case 198:
         case 199:
            if ((var2 & -2147483648) != Integer.MIN_VALUE && (var2 < 0 || var2 > 65535)) {
               throw new IllegalArgumentException("Bad label for branch");
            }

            int var4 = this.itsCodeBufferTop;
            this.addToCodeBuffer(var1);
            if ((var2 & -2147483648) != Integer.MIN_VALUE) {
               this.addToCodeInt16(var2);
               int var5 = var2 + var4;
               this.addSuperBlockStart(var5);
               this.itsJumpFroms.put(var5, var4);
            } else {
               int var7 = this.getLabelPC(var2);
               if (var7 != -1) {
                  int var6 = var7 - var4;
                  this.addToCodeInt16(var6);
                  this.addSuperBlockStart(var7);
                  this.itsJumpFroms.put(var7, var4);
               } else {
                  this.addLabelFixup(var2, var4 + 1);
                  this.addToCodeInt16(0);
               }
            }
            break;
         case 180:
         case 181:
            if (0 > var2 || var2 >= 65536) {
               throw new IllegalArgumentException("out of range field");
            }

            this.addToCodeBuffer(var1);
            this.addToCodeInt16(var2);
            break;
         case 188:
            if (0 > var2 || var2 >= 256) {
               throw new IllegalArgumentException("out of range index");
            }

            this.addToCodeBuffer(var1);
            this.addToCodeBuffer(var2);
            break;
         default:
            throw new IllegalArgumentException("Unexpected opcode for 1 operand");
      }

      this.itsStackTop = (short)var3;
      if (var3 > this.itsMaxStack) {
         this.itsMaxStack = (short)var3;
      }
   }

   public void addLoadConstant(int var1) {
      switch (var1) {
         case 0:
            this.add(3);
            break;
         case 1:
            this.add(4);
            break;
         case 2:
            this.add(5);
            break;
         case 3:
            this.add(6);
            break;
         case 4:
            this.add(7);
            break;
         case 5:
            this.add(8);
            break;
         default:
            this.add(18, this.itsConstantPool.addConstant(var1));
      }
   }

   public void addLoadConstant(long var1) {
      this.add(20, this.itsConstantPool.addConstant(var1));
   }

   public void addLoadConstant(float var1) {
      this.add(18, this.itsConstantPool.addConstant(var1));
   }

   public void addLoadConstant(double var1) {
      this.add(20, this.itsConstantPool.addConstant(var1));
   }

   public void addLoadConstant(String var1) {
      this.add(18, this.itsConstantPool.addConstant(var1));
   }

   public void add(int var1, int var2, int var3) {
      int var4 = this.itsStackTop + stackChange(var1);
      if (var4 < 0 || 32767 < var4) {
         badStack(var4);
      }

      if (var1 == 132) {
         if (var2 < 0 || 65536 <= var2) {
            throw new ClassFileWriter.ClassFileFormatException("out of range variable");
         }

         if (var3 < 0 || 65536 <= var3) {
            throw new ClassFileWriter.ClassFileFormatException("out of range increment");
         }

         if (var2 <= 255 && var3 <= 127) {
            this.addToCodeBuffer(132);
            this.addToCodeBuffer(var2);
            this.addToCodeBuffer(var3);
         } else {
            this.addToCodeBuffer(196);
            this.addToCodeBuffer(132);
            this.addToCodeInt16(var2);
            this.addToCodeInt16(var3);
         }
      } else {
         if (var1 != 197) {
            throw new IllegalArgumentException("Unexpected opcode for 2 operands");
         }

         if (0 > var2 || var2 >= 65536) {
            throw new IllegalArgumentException("out of range index");
         }

         if (0 > var3 || var3 >= 256) {
            throw new IllegalArgumentException("out of range dimensions");
         }

         this.addToCodeBuffer(197);
         this.addToCodeInt16(var2);
         this.addToCodeBuffer(var3);
      }

      this.itsStackTop = (short)var4;
      if (var4 > this.itsMaxStack) {
         this.itsMaxStack = (short)var4;
      }
   }

   public void add(int var1, String var2) {
      int var3 = this.itsStackTop + stackChange(var1);
      if (var3 < 0 || 32767 < var3) {
         badStack(var3);
      }

      switch (var1) {
         case 187:
         case 189:
         case 192:
         case 193:
            short var4 = this.itsConstantPool.addClass(var2);
            this.addToCodeBuffer(var1);
            this.addToCodeInt16(var4);
            this.itsStackTop = (short)var3;
            if (var3 > this.itsMaxStack) {
               this.itsMaxStack = (short)var3;
            }

            return;
         case 188:
         case 190:
         case 191:
         default:
            throw new IllegalArgumentException("bad opcode for class reference");
      }
   }

   public void add(int var1, String var2, String var3, String var4) {
      int var5 = this.itsStackTop + stackChange(var1);
      char var6 = var4.charAt(0);
      int var7 = var6 != 'J' && var6 != 'D' ? 1 : 2;
      switch (var1) {
         case 178:
         case 180:
            var5 += var7;
            break;
         case 179:
         case 181:
            var5 -= var7;
            break;
         default:
            throw new IllegalArgumentException("bad opcode for field reference");
      }

      if (var5 < 0 || 32767 < var5) {
         badStack(var5);
      }

      short var8 = this.itsConstantPool.addFieldRef(var2, var3, var4);
      this.addToCodeBuffer(var1);
      this.addToCodeInt16(var8);
      this.itsStackTop = (short)var5;
      if (var5 > this.itsMaxStack) {
         this.itsMaxStack = (short)var5;
      }
   }

   public void addInvoke(int var1, String var2, String var3, String var4) {
      int var5 = sizeOfParameters(var4);
      int var6 = var5 >>> 16;
      short var7 = (short)var5;
      int var8 = this.itsStackTop + var7;
      var8 += stackChange(var1);
      if (var8 < 0 || 32767 < var8) {
         badStack(var8);
      }

      switch (var1) {
         case 182:
         case 183:
         case 184:
         case 185:
            this.addToCodeBuffer(var1);
            if (var1 == 185) {
               short var9 = this.itsConstantPool.addInterfaceMethodRef(var2, var3, var4);
               this.addToCodeInt16(var9);
               this.addToCodeBuffer(var6 + 1);
               this.addToCodeBuffer(0);
            } else {
               short var11 = this.itsConstantPool.addMethodRef(var2, var3, var4);
               this.addToCodeInt16(var11);
            }

            this.itsStackTop = (short)var8;
            if (var8 > this.itsMaxStack) {
               this.itsMaxStack = (short)var8;
            }

            return;
         default:
            throw new IllegalArgumentException("bad opcode for method reference");
      }
   }

   public void addInvokeDynamic(String var1, String var2, ClassFileWriter.MHandle var3, Object... var4) {
      if (MajorVersion < 51) {
         throw new RuntimeException("Please build and run with JDK 1.7 for invokedynamic support");
      }

      int var5 = sizeOfParameters(var2);
      short var6 = (short)var5;
      int var7 = this.itsStackTop + var6;
      if (var7 < 0 || 32767 < var7) {
         badStack(var7);
      }

      ClassFileWriter.BootstrapEntry var8 = new ClassFileWriter.BootstrapEntry(var3, var4);
      if (this.itsBootstrapMethods == null) {
         this.itsBootstrapMethods = new ObjArray();
      }

      int var9 = this.itsBootstrapMethods.indexOf(var8);
      if (var9 == -1) {
         var9 = this.itsBootstrapMethods.size();
         this.itsBootstrapMethods.add(var8);
         this.itsBootstrapMethodsLength = this.itsBootstrapMethodsLength + var8.code.length;
      }

      short var10 = this.itsConstantPool.addInvokeDynamic(var1, var2, var9);
      this.addToCodeBuffer(186);
      this.addToCodeInt16(var10);
      this.addToCodeInt16(0);
      this.itsStackTop = (short)var7;
      if (var7 > this.itsMaxStack) {
         this.itsMaxStack = (short)var7;
      }
   }

   public void addPush(int var1) {
      if ((byte)var1 == var1) {
         if (var1 == -1) {
            this.add(2);
         } else if (0 <= var1 && var1 <= 5) {
            this.add((byte)(3 + var1));
         } else {
            this.add(16, (byte)var1);
         }
      } else if ((short)var1 == var1) {
         this.add(17, (short)var1);
      } else {
         this.addLoadConstant(var1);
      }
   }

   public void addPush(boolean var1) {
      this.add(var1 ? 4 : 3);
   }

   public void addPush(long var1) {
      int var3 = (int)var1;
      if (var3 == var1) {
         this.addPush(var3);
         this.add(133);
      } else {
         this.addLoadConstant(var1);
      }
   }

   public void addPush(double var1) {
      if (var1 == 0.0) {
         this.add(14);
         if (1.0 / var1 < 0.0) {
            this.add(119);
         }
      } else if (var1 != 1.0 && var1 != -1.0) {
         this.addLoadConstant(var1);
      } else {
         this.add(15);
         if (var1 < 0.0) {
            this.add(119);
         }
      }
   }

   public void addPush(String var1) {
      int var2 = var1.length();
      int var3 = this.itsConstantPool.getUtfEncodingLimit(var1, 0, var2);
      if (var3 == var2) {
         this.addLoadConstant(var1);
      } else {
         String var4 = "java/lang/StringBuilder";
         this.add(187, "java/lang/StringBuilder");
         this.add(89);
         this.addPush(var2);
         this.addInvoke(183, "java/lang/StringBuilder", "<init>", "(I)V");
         int var5 = 0;

         while (true) {
            this.add(89);
            String var6 = var1.substring(var5, var3);
            this.addLoadConstant(var6);
            this.addInvoke(182, "java/lang/StringBuilder", "append", "(Ljava/lang/String;)Ljava/lang/StringBuilder;");
            this.add(87);
            if (var3 == var2) {
               this.addInvoke(182, "java/lang/StringBuilder", "toString", "()Ljava/lang/String;");
               return;
            }

            var5 = var3;
            var3 = this.itsConstantPool.getUtfEncodingLimit(var1, var3, var2);
         }
      }
   }

   public boolean isUnderStringSizeLimit(String var1) {
      return this.itsConstantPool.isUnderUtfEncodingLimit(var1);
   }

   public void addIStore(int var1) {
      this.xop(59, 54, var1);
   }

   public void addLStore(int var1) {
      this.xop(63, 55, var1);
   }

   public void addFStore(int var1) {
      this.xop(67, 56, var1);
   }

   public void addDStore(int var1) {
      this.xop(71, 57, var1);
   }

   public void addAStore(int var1) {
      this.xop(75, 58, var1);
   }

   public void addILoad(int var1) {
      this.xop(26, 21, var1);
   }

   public void addLLoad(int var1) {
      this.xop(30, 22, var1);
   }

   public void addFLoad(int var1) {
      this.xop(34, 23, var1);
   }

   public void addDLoad(int var1) {
      this.xop(38, 24, var1);
   }

   public void addALoad(int var1) {
      this.xop(42, 25, var1);
   }

   public void addLoadThis() {
      this.add(42);
   }

   private void xop(int var1, int var2, int var3) {
      switch (var3) {
         case 0:
            this.add(var1);
            break;
         case 1:
            this.add(var1 + 1);
            break;
         case 2:
            this.add(var1 + 2);
            break;
         case 3:
            this.add(var1 + 3);
            break;
         default:
            this.add(var2, var3);
      }
   }

   public int addTableSwitch(int var1, int var2) {
      if (var1 > var2) {
         throw new ClassFileWriter.ClassFileFormatException("Bad bounds: " + var1 + 32 + var2);
      }

      int var3 = this.itsStackTop + stackChange(170);
      if (var3 < 0 || 32767 < var3) {
         badStack(var3);
      }

      int var4 = var2 - var1 + 1;
      int var5 = 3 & ~this.itsCodeBufferTop;
      int var6 = this.addReservedCodeSpace(1 + var5 + 4 * (3 + var4));
      int var7 = var6;

      for (this.itsCodeBuffer[var6++] = -86; var5 != 0; var5--) {
         this.itsCodeBuffer[var6++] = 0;
      }

      var6 += 4;
      var6 = putInt32(var1, this.itsCodeBuffer, var6);
      putInt32(var2, this.itsCodeBuffer, var6);
      this.itsStackTop = (short)var3;
      if (var3 > this.itsMaxStack) {
         this.itsMaxStack = (short)var3;
      }

      return var7;
   }

   public final void markTableSwitchDefault(int var1) {
      this.addSuperBlockStart(this.itsCodeBufferTop);
      this.itsJumpFroms.put(this.itsCodeBufferTop, var1);
      this.setTableSwitchJump(var1, -1, this.itsCodeBufferTop);
   }

   public final void markTableSwitchCase(int var1, int var2) {
      this.addSuperBlockStart(this.itsCodeBufferTop);
      this.itsJumpFroms.put(this.itsCodeBufferTop, var1);
      this.setTableSwitchJump(var1, var2, this.itsCodeBufferTop);
   }

   public final void markTableSwitchCase(int var1, int var2, int var3) {
      if (0 <= var3 && var3 <= this.itsMaxStack) {
         this.itsStackTop = (short)var3;
         this.addSuperBlockStart(this.itsCodeBufferTop);
         this.itsJumpFroms.put(this.itsCodeBufferTop, var1);
         this.setTableSwitchJump(var1, var2, this.itsCodeBufferTop);
      } else {
         throw new IllegalArgumentException("Bad stack index: " + var3);
      }
   }

   public void setTableSwitchJump(int var1, int var2, int var3) {
      if (var3 < 0 || this.itsCodeBufferTop < var3) {
         throw new IllegalArgumentException("Bad jump target: " + var3);
      }

      if (var2 < -1) {
         throw new IllegalArgumentException("Bad case index: " + var2);
      }

      int var4 = 3 & ~var1;
      int var5;
      if (var2 < 0) {
         var5 = var1 + 1 + var4;
      } else {
         var5 = var1 + 1 + var4 + 4 * (3 + var2);
      }

      if (var1 < 0 || this.itsCodeBufferTop - 16 - var4 - 1 < var1) {
         throw new IllegalArgumentException(var1 + " is outside a possible range of tableswitch in already generated code");
      }

      if ((255 & this.itsCodeBuffer[var1]) != 170) {
         throw new IllegalArgumentException(var1 + " is not offset of tableswitch statement");
      }

      if (var5 >= 0 && this.itsCodeBufferTop >= var5 + 4) {
         putInt32(var3 - var1, this.itsCodeBuffer, var5);
      } else {
         throw new ClassFileWriter.ClassFileFormatException("Too big case index: " + var2);
      }
   }

   public int acquireLabel() {
      int var1 = this.itsLabelTableTop;
      if (this.itsLabelTable == null || var1 == this.itsLabelTable.length) {
         if (this.itsLabelTable == null) {
            this.itsLabelTable = new int[32];
         } else {
            int[] var2 = new int[this.itsLabelTable.length * 2];
            System.arraycopy(this.itsLabelTable, 0, var2, 0, var1);
            this.itsLabelTable = var2;
         }
      }

      this.itsLabelTableTop = var1 + 1;
      this.itsLabelTable[var1] = -1;
      return var1 | -2147483648;
   }

   public void markLabel(int var1) {
      if (var1 >= 0) {
         throw new IllegalArgumentException("Bad label, no biscuit");
      }

      var1 &= Integer.MAX_VALUE;
      if (var1 > this.itsLabelTableTop) {
         throw new IllegalArgumentException("Bad label");
      }

      if (this.itsLabelTable[var1] != -1) {
         throw new IllegalStateException("Can only mark label once");
      }

      this.itsLabelTable[var1] = this.itsCodeBufferTop;
   }

   public void markLabel(int var1, short var2) {
      this.markLabel(var1);
      this.itsStackTop = var2;
   }

   public void markHandler(int var1) {
      this.itsStackTop = 1;
      this.markLabel(var1);
   }

   public int getLabelPC(int var1) {
      if (var1 >= 0) {
         throw new IllegalArgumentException("Bad label, no biscuit");
      } else {
         var1 &= Integer.MAX_VALUE;
         if (var1 >= this.itsLabelTableTop) {
            throw new IllegalArgumentException("Bad label");
         } else {
            return this.itsLabelTable[var1];
         }
      }
   }

   private void addLabelFixup(int var1, int var2) {
      if (var1 >= 0) {
         throw new IllegalArgumentException("Bad label, no biscuit");
      }

      var1 &= Integer.MAX_VALUE;
      if (var1 >= this.itsLabelTableTop) {
         throw new IllegalArgumentException("Bad label");
      }

      int var3 = this.itsFixupTableTop;
      if (this.itsFixupTable == null || var3 == this.itsFixupTable.length) {
         if (this.itsFixupTable == null) {
            this.itsFixupTable = new long[40];
         } else {
            long[] var4 = new long[this.itsFixupTable.length * 2];
            System.arraycopy(this.itsFixupTable, 0, var4, 0, var3);
            this.itsFixupTable = var4;
         }
      }

      this.itsFixupTableTop = var3 + 1;
      this.itsFixupTable[var3] = (long)var1 << 32 | var2;
   }

   private void fixLabelGotos() {
      byte[] var1 = this.itsCodeBuffer;

      for (int var2 = 0; var2 < this.itsFixupTableTop; var2++) {
         long var3 = this.itsFixupTable[var2];
         int var5 = (int)(var3 >> 32);
         int var6 = (int)var3;
         int var7 = this.itsLabelTable[var5];
         if (var7 == -1) {
            throw new RuntimeException("unlocated label");
         }

         this.addSuperBlockStart(var7);
         this.itsJumpFroms.put(var7, var6 - 1);
         int var8 = var7 - (var6 - 1);
         if ((short)var8 != var8) {
            throw new ClassFileWriter.ClassFileFormatException("Program too complex: too big jump offset");
         }

         var1[var6] = (byte)(var8 >> 8);
         var1[var6 + 1] = (byte)var8;
      }

      this.itsFixupTableTop = 0;
   }

   public int getCurrentCodeOffset() {
      return this.itsCodeBufferTop;
   }

   public short getStackTop() {
      return this.itsStackTop;
   }

   public void setStackTop(short var1) {
      this.itsStackTop = var1;
   }

   public void adjustStackTop(int var1) {
      int var2 = this.itsStackTop + var1;
      if (var2 < 0 || 32767 < var2) {
         badStack(var2);
      }

      this.itsStackTop = (short)var2;
      if (var2 > this.itsMaxStack) {
         this.itsMaxStack = (short)var2;
      }
   }

   private void addToCodeBuffer(int var1) {
      int var2 = this.addReservedCodeSpace(1);
      this.itsCodeBuffer[var2] = (byte)var1;
   }

   private void addToCodeInt16(int var1) {
      int var2 = this.addReservedCodeSpace(2);
      putInt16(var1, this.itsCodeBuffer, var2);
   }

   private int addReservedCodeSpace(int var1) {
      if (this.itsCurrentMethod == null) {
         throw new IllegalArgumentException("No method to add to");
      }

      int var2 = this.itsCodeBufferTop;
      int var3 = var2 + var1;
      if (var3 > this.itsCodeBuffer.length) {
         int var4 = this.itsCodeBuffer.length * 2;
         if (var3 > var4) {
            var4 = var3;
         }

         byte[] var5 = new byte[var4];
         System.arraycopy(this.itsCodeBuffer, 0, var5, 0, var2);
         this.itsCodeBuffer = var5;
      }

      this.itsCodeBufferTop = var3;
      return var2;
   }

   public void addExceptionHandler(int var1, int var2, int var3, String var4) {
      if ((var1 & -2147483648) != Integer.MIN_VALUE) {
         throw new IllegalArgumentException("Bad startLabel");
      }

      if ((var2 & -2147483648) != Integer.MIN_VALUE) {
         throw new IllegalArgumentException("Bad endLabel");
      }

      if ((var3 & -2147483648) != Integer.MIN_VALUE) {
         throw new IllegalArgumentException("Bad handlerLabel");
      }

      short var5 = var4 == null ? 0 : this.itsConstantPool.addClass(var4);
      ExceptionTableEntry var6 = new ExceptionTableEntry(var1, var2, var3, var5);
      int var7 = this.itsExceptionTableTop;
      if (var7 == 0) {
         this.itsExceptionTable = new ExceptionTableEntry[4];
      } else if (var7 == this.itsExceptionTable.length) {
         ExceptionTableEntry[] var8 = new ExceptionTableEntry[var7 * 2];
         System.arraycopy(this.itsExceptionTable, 0, var8, 0, var7);
         this.itsExceptionTable = var8;
      }

      this.itsExceptionTable[var7] = var6;
      this.itsExceptionTableTop = var7 + 1;
   }

   public void addLineNumberEntry(short var1) {
      if (this.itsCurrentMethod == null) {
         throw new IllegalArgumentException("No method to stop");
      }

      int var2 = this.itsLineNumberTableTop;
      if (var2 == 0) {
         this.itsLineNumberTable = new int[16];
      } else if (var2 == this.itsLineNumberTable.length) {
         int[] var3 = new int[var2 * 2];
         System.arraycopy(this.itsLineNumberTable, 0, var3, 0, var2);
         this.itsLineNumberTable = var3;
      }

      this.itsLineNumberTable[var2] = (this.itsCodeBufferTop << 16) + var1;
      this.itsLineNumberTableTop = var2 + 1;
   }

   private static char arrayTypeToName(int var0) {
      switch (var0) {
         case 4:
            return 'Z';
         case 5:
            return 'C';
         case 6:
            return 'F';
         case 7:
            return 'D';
         case 8:
            return 'B';
         case 9:
            return 'S';
         case 10:
            return 'I';
         case 11:
            return 'J';
         default:
            throw new IllegalArgumentException("bad operand");
      }
   }

   private static String classDescriptorToInternalName(String var0) {
      return var0.substring(1, var0.length() - 1);
   }

   private static String descriptorToInternalName(String var0) {
      switch (var0.charAt(0)) {
         case 'B':
         case 'C':
         case 'D':
         case 'F':
         case 'I':
         case 'J':
         case 'S':
         case 'V':
         case 'Z':
         case '[':
            return var0;
         case 'E':
         case 'G':
         case 'H':
         case 'K':
         case 'M':
         case 'N':
         case 'O':
         case 'P':
         case 'Q':
         case 'R':
         case 'T':
         case 'U':
         case 'W':
         case 'X':
         case 'Y':
         default:
            throw new IllegalArgumentException("bad descriptor:" + var0);
         case 'L':
            return classDescriptorToInternalName(var0);
      }
   }

   private int[] createInitialLocals() {
      int[] var1 = new int[this.itsMaxLocals];
      int var2 = 0;
      if ((this.itsCurrentMethod.getFlags() & 8) == 0) {
         if ("<init>".equals(this.itsCurrentMethod.getName())) {
            var1[var2++] = 6;
         } else {
            var1[var2++] = TypeInfo.OBJECT(this.itsThisClassIndex);
         }
      }

      String var3 = this.itsCurrentMethod.getType();
      int var4 = var3.indexOf(40);
      int var5 = var3.indexOf(41);
      if (var4 == 0 && var5 >= 0) {
         int var6 = var4 + 1;
         StringBuilder var7 = new StringBuilder();

         while (var6 < var5) {
            switch (var3.charAt(var6)) {
               case 'B':
               case 'C':
               case 'D':
               case 'F':
               case 'I':
               case 'J':
               case 'S':
               case 'Z':
                  var7.append(var3.charAt(var6));
                  var6++;
               case 'E':
               case 'G':
               case 'H':
               case 'K':
               case 'M':
               case 'N':
               case 'O':
               case 'P':
               case 'Q':
               case 'R':
               case 'T':
               case 'U':
               case 'V':
               case 'W':
               case 'X':
               case 'Y':
               default:
                  break;
               case 'L':
                  int var8 = var3.indexOf(59, var6) + 1;
                  String var9 = var3.substring(var6, var8);
                  var7.append(var9);
                  var6 = var8;
                  break;
               case '[':
                  var7.append('[');
                  var6++;
                  continue;
            }

            String var10 = descriptorToInternalName(var7.toString());
            int var11 = TypeInfo.fromType(var10, this.itsConstantPool);
            var1[var2++] = var11;
            if (TypeInfo.isTwoWords(var11)) {
               var2++;
            }

            var7.setLength(0);
         }

         return var1;
      } else {
         throw new IllegalArgumentException("bad method type");
      }
   }

   public void write(OutputStream var1) throws IOException {
      byte[] var2 = this.toByteArray();
      var1.write(var2);
   }

   private int getWriteSize() {
      int var1 = 0;
      if (this.itsSourceFileNameIndex != 0) {
         this.itsConstantPool.addUtf8("SourceFile");
      }

      var1 += 8;
      var1 += this.itsConstantPool.getWriteSize();
      var1 += 2;
      var1 += 2;
      var1 += 2;
      var1 += 2;
      var1 += 2 * this.itsInterfaces.size();
      var1 += 2;

      for (int var2 = 0; var2 < this.itsFields.size(); var2++) {
         var1 += ((ClassFileField)this.itsFields.get(var2)).getWriteSize();
      }

      var1 += 2;

      for (int var18 = 0; var18 < this.itsMethods.size(); var18++) {
         var1 += ((ClassFileMethod)this.itsMethods.get(var18)).getWriteSize();
      }

      var1 += 2;
      if (this.itsSourceFileNameIndex != 0) {
         var1 += 2;
         var1 += 4;
         var1 += 2;
      }

      if (this.itsBootstrapMethods != null) {
         var1 += 2;
         var1 += 4;
         var1 += 2;
         var1 += this.itsBootstrapMethodsLength;
      }

      return var1;
   }

   public byte[] toByteArray() {
      short var1 = 0;
      int var2 = 0;
      short var3 = 0;
      if (this.itsBootstrapMethods != null) {
         var2++;
         var1 = this.itsConstantPool.addUtf8("BootstrapMethods");
      }

      if (this.itsSourceFileNameIndex != 0) {
         var2++;
         var3 = this.itsConstantPool.addUtf8("SourceFile");
      }

      int var4 = 0;
      int var5 = this.getWriteSize();
      byte[] var6 = new byte[var5];
      var4 = putInt32(-889275714, var6, var4);
      var4 = putInt16(MinorVersion, var6, var4);
      var4 = putInt16(MajorVersion, var6, var4);
      var4 = this.itsConstantPool.write(var6, var4);
      var4 = putInt16(this.itsFlags, var6, var4);
      var4 = putInt16(this.itsThisClassIndex, var6, var4);
      var4 = putInt16(this.itsSuperClassIndex, var6, var4);
      var4 = putInt16(this.itsInterfaces.size(), var6, var4);

      for (int var7 = 0; var7 < this.itsInterfaces.size(); var7++) {
         short var8 = (Short)this.itsInterfaces.get(var7);
         var4 = putInt16(var8, var6, var4);
      }

      var4 = putInt16(this.itsFields.size(), var6, var4);

      for (int var24 = 0; var24 < this.itsFields.size(); var24++) {
         ClassFileField var27 = (ClassFileField)this.itsFields.get(var24);
         var4 = var27.write(var6, var4);
      }

      var4 = putInt16(this.itsMethods.size(), var6, var4);

      for (int var25 = 0; var25 < this.itsMethods.size(); var25++) {
         ClassFileMethod var28 = (ClassFileMethod)this.itsMethods.get(var25);
         var4 = var28.write(var6, var4);
      }

      var4 = putInt16(var2, var6, var4);
      if (this.itsBootstrapMethods != null) {
         var4 = putInt16(var1, var6, var4);
         var4 = putInt32(this.itsBootstrapMethodsLength + 2, var6, var4);
         var4 = putInt16(this.itsBootstrapMethods.size(), var6, var4);

         for (int var26 = 0; var26 < this.itsBootstrapMethods.size(); var26++) {
            ClassFileWriter.BootstrapEntry var29 = (ClassFileWriter.BootstrapEntry)this.itsBootstrapMethods.get(var26);
            System.arraycopy(var29.code, 0, var6, var4, var29.code.length);
            var4 += var29.code.length;
         }
      }

      if (this.itsSourceFileNameIndex != 0) {
         var4 = putInt16(var3, var6, var4);
         var4 = putInt32(2, var6, var4);
         var4 = putInt16(this.itsSourceFileNameIndex, var6, var4);
      }

      if (var4 != var5) {
         throw new RuntimeException();
      } else {
         return var6;
      }
   }

   static int putInt64(long var0, byte[] var2, int var3) {
      var3 = putInt32((int)(var0 >>> 32), var2, var3);
      return putInt32((int)var0, var2, var3);
   }

   private static void badStack(int var0) {
      String var1;
      if (var0 < 0) {
         var1 = "Stack underflow: " + var0;
      } else {
         var1 = "Too big stack: " + var0;
      }

      throw new IllegalStateException(var1);
   }

   private static int sizeOfParameters(String var0) {
      int var1 = var0.length();
      int var2 = var0.lastIndexOf(41);
      if (3 <= var1 && var0.charAt(0) == '(' && 1 <= var2 && var2 + 1 < var1) {
         boolean var3 = true;
         int var4 = 1;
         int var5 = 0;
         int var6 = 0;

         label53:
         while (var4 != var2) {
            switch (var0.charAt(var4)) {
               case 'D':
               case 'J':
                  var5--;
               case 'B':
               case 'C':
               case 'F':
               case 'I':
               case 'S':
               case 'Z':
                  var5--;
                  var6++;
                  var4++;
                  break;
               case 'E':
               case 'G':
               case 'H':
               case 'K':
               case 'M':
               case 'N':
               case 'O':
               case 'P':
               case 'Q':
               case 'R':
               case 'T':
               case 'U':
               case 'V':
               case 'W':
               case 'X':
               case 'Y':
               default:
                  var3 = false;
                  break label53;
               case '[':
                  char var7 = var0.charAt(++var4);

                  while (var7 == '[') {
                     var7 = var0.charAt(++var4);
                  }

                  switch (var7) {
                     case 'B':
                     case 'C':
                     case 'D':
                     case 'F':
                     case 'I':
                     case 'J':
                     case 'S':
                     case 'Z':
                        var5--;
                        var6++;
                        var4++;
                        continue;
                     case 'E':
                     case 'G':
                     case 'H':
                     case 'K':
                     case 'M':
                     case 'N':
                     case 'O':
                     case 'P':
                     case 'Q':
                     case 'R':
                     case 'T':
                     case 'U':
                     case 'V':
                     case 'W':
                     case 'X':
                     case 'Y':
                     default:
                        var3 = false;
                        break label53;
                     case 'L':
                  }
               case 'L':
                  var5--;
                  var6++;
                  int var8 = var0.indexOf(59, ++var4);
                  if (var4 + 1 > var8 || var8 >= var2) {
                     var3 = false;
                     break label53;
                  }

                  var4 = var8 + 1;
            }
         }

         if (var3) {
            switch (var0.charAt(var2 + 1)) {
               case 'D':
               case 'J':
                  var5++;
               case 'B':
               case 'C':
               case 'F':
               case 'I':
               case 'L':
               case 'S':
               case 'Z':
               case '[':
                  var5++;
                  break;
               case 'E':
               case 'G':
               case 'H':
               case 'K':
               case 'M':
               case 'N':
               case 'O':
               case 'P':
               case 'Q':
               case 'R':
               case 'T':
               case 'U':
               case 'W':
               case 'X':
               case 'Y':
               default:
                  var3 = false;
               case 'V':
            }

            if (var3) {
               return var6 << 16 | 65535 & var5;
            }
         }
      }

      throw new IllegalArgumentException("Bad parameter signature: " + var0);
   }

   static int putInt16(int var0, byte[] var1, int var2) {
      var1[var2 + 0] = (byte)(var0 >>> 8);
      var1[var2 + 1] = (byte)var0;
      return var2 + 2;
   }

   static int putInt32(int var0, byte[] var1, int var2) {
      var1[var2 + 0] = (byte)(var0 >>> 24);
      var1[var2 + 1] = (byte)(var0 >>> 16);
      var1[var2 + 2] = (byte)(var0 >>> 8);
      var1[var2 + 3] = (byte)var0;
      return var2 + 4;
   }

   private static int opcodeLength(int var0, boolean var1) {
      switch (var0) {
         case 0:
         case 1:
         case 2:
         case 3:
         case 4:
         case 5:
         case 6:
         case 7:
         case 8:
         case 9:
         case 10:
         case 11:
         case 12:
         case 13:
         case 14:
         case 15:
         case 26:
         case 27:
         case 28:
         case 29:
         case 30:
         case 31:
         case 32:
         case 33:
         case 34:
         case 35:
         case 36:
         case 37:
         case 38:
         case 39:
         case 40:
         case 41:
         case 42:
         case 43:
         case 44:
         case 45:
         case 46:
         case 47:
         case 48:
         case 49:
         case 50:
         case 51:
         case 52:
         case 53:
         case 59:
         case 60:
         case 61:
         case 62:
         case 63:
         case 64:
         case 65:
         case 66:
         case 67:
         case 68:
         case 69:
         case 70:
         case 71:
         case 72:
         case 73:
         case 74:
         case 75:
         case 76:
         case 77:
         case 78:
         case 79:
         case 80:
         case 81:
         case 82:
         case 83:
         case 84:
         case 85:
         case 86:
         case 87:
         case 88:
         case 89:
         case 90:
         case 91:
         case 92:
         case 93:
         case 94:
         case 95:
         case 96:
         case 97:
         case 98:
         case 99:
         case 100:
         case 101:
         case 102:
         case 103:
         case 104:
         case 105:
         case 106:
         case 107:
         case 108:
         case 109:
         case 110:
         case 111:
         case 112:
         case 113:
         case 114:
         case 115:
         case 116:
         case 117:
         case 118:
         case 119:
         case 120:
         case 121:
         case 122:
         case 123:
         case 124:
         case 125:
         case 126:
         case 127:
         case 128:
         case 129:
         case 130:
         case 131:
         case 133:
         case 134:
         case 135:
         case 136:
         case 137:
         case 138:
         case 139:
         case 140:
         case 141:
         case 142:
         case 143:
         case 144:
         case 145:
         case 146:
         case 147:
         case 148:
         case 149:
         case 150:
         case 151:
         case 152:
         case 172:
         case 173:
         case 174:
         case 175:
         case 176:
         case 177:
         case 190:
         case 191:
         case 194:
         case 195:
         case 196:
         case 202:
         case 254:
         case 255:
            return 1;
         case 16:
         case 18:
         case 188:
            return 2;
         case 17:
         case 19:
         case 20:
         case 153:
         case 154:
         case 155:
         case 156:
         case 157:
         case 158:
         case 159:
         case 160:
         case 161:
         case 162:
         case 163:
         case 164:
         case 165:
         case 166:
         case 167:
         case 168:
         case 178:
         case 179:
         case 180:
         case 181:
         case 182:
         case 183:
         case 184:
         case 187:
         case 189:
         case 192:
         case 193:
         case 198:
         case 199:
            return 3;
         case 21:
         case 22:
         case 23:
         case 24:
         case 25:
         case 54:
         case 55:
         case 56:
         case 57:
         case 58:
         case 169:
            return var1 ? 3 : 2;
         case 132:
            return var1 ? 5 : 3;
         case 170:
         case 171:
         case 203:
         case 204:
         case 205:
         case 206:
         case 207:
         case 208:
         case 209:
         case 210:
         case 211:
         case 212:
         case 213:
         case 214:
         case 215:
         case 216:
         case 217:
         case 218:
         case 219:
         case 220:
         case 221:
         case 222:
         case 223:
         case 224:
         case 225:
         case 226:
         case 227:
         case 228:
         case 229:
         case 230:
         case 231:
         case 232:
         case 233:
         case 234:
         case 235:
         case 236:
         case 237:
         case 238:
         case 239:
         case 240:
         case 241:
         case 242:
         case 243:
         case 244:
         case 245:
         case 246:
         case 247:
         case 248:
         case 249:
         case 250:
         case 251:
         case 252:
         case 253:
         default:
            throw new IllegalArgumentException("Bad opcode: " + var0);
         case 185:
         case 186:
         case 200:
         case 201:
            return 5;
         case 197:
            return 4;
      }
   }

   private static int opcodeCount(int var0) {
      switch (var0) {
         case 0:
         case 1:
         case 2:
         case 3:
         case 4:
         case 5:
         case 6:
         case 7:
         case 8:
         case 9:
         case 10:
         case 11:
         case 12:
         case 13:
         case 14:
         case 15:
         case 26:
         case 27:
         case 28:
         case 29:
         case 30:
         case 31:
         case 32:
         case 33:
         case 34:
         case 35:
         case 36:
         case 37:
         case 38:
         case 39:
         case 40:
         case 41:
         case 42:
         case 43:
         case 44:
         case 45:
         case 46:
         case 47:
         case 48:
         case 49:
         case 50:
         case 51:
         case 52:
         case 53:
         case 59:
         case 60:
         case 61:
         case 62:
         case 63:
         case 64:
         case 65:
         case 66:
         case 67:
         case 68:
         case 69:
         case 70:
         case 71:
         case 72:
         case 73:
         case 74:
         case 75:
         case 76:
         case 77:
         case 78:
         case 79:
         case 80:
         case 81:
         case 82:
         case 83:
         case 84:
         case 85:
         case 86:
         case 87:
         case 88:
         case 89:
         case 90:
         case 91:
         case 92:
         case 93:
         case 94:
         case 95:
         case 96:
         case 97:
         case 98:
         case 99:
         case 100:
         case 101:
         case 102:
         case 103:
         case 104:
         case 105:
         case 106:
         case 107:
         case 108:
         case 109:
         case 110:
         case 111:
         case 112:
         case 113:
         case 114:
         case 115:
         case 116:
         case 117:
         case 118:
         case 119:
         case 120:
         case 121:
         case 122:
         case 123:
         case 124:
         case 125:
         case 126:
         case 127:
         case 128:
         case 129:
         case 130:
         case 131:
         case 133:
         case 134:
         case 135:
         case 136:
         case 137:
         case 138:
         case 139:
         case 140:
         case 141:
         case 142:
         case 143:
         case 144:
         case 145:
         case 146:
         case 147:
         case 148:
         case 149:
         case 150:
         case 151:
         case 152:
         case 172:
         case 173:
         case 174:
         case 175:
         case 176:
         case 177:
         case 190:
         case 191:
         case 194:
         case 195:
         case 196:
         case 202:
         case 254:
         case 255:
            return 0;
         case 16:
         case 17:
         case 18:
         case 19:
         case 20:
         case 21:
         case 22:
         case 23:
         case 24:
         case 25:
         case 54:
         case 55:
         case 56:
         case 57:
         case 58:
         case 153:
         case 154:
         case 155:
         case 156:
         case 157:
         case 158:
         case 159:
         case 160:
         case 161:
         case 162:
         case 163:
         case 164:
         case 165:
         case 166:
         case 167:
         case 168:
         case 169:
         case 178:
         case 179:
         case 180:
         case 181:
         case 182:
         case 183:
         case 184:
         case 185:
         case 187:
         case 188:
         case 189:
         case 192:
         case 193:
         case 198:
         case 199:
         case 200:
         case 201:
            return 1;
         case 132:
         case 197:
            return 2;
         case 170:
         case 171:
            return -1;
         case 186:
         case 203:
         case 204:
         case 205:
         case 206:
         case 207:
         case 208:
         case 209:
         case 210:
         case 211:
         case 212:
         case 213:
         case 214:
         case 215:
         case 216:
         case 217:
         case 218:
         case 219:
         case 220:
         case 221:
         case 222:
         case 223:
         case 224:
         case 225:
         case 226:
         case 227:
         case 228:
         case 229:
         case 230:
         case 231:
         case 232:
         case 233:
         case 234:
         case 235:
         case 236:
         case 237:
         case 238:
         case 239:
         case 240:
         case 241:
         case 242:
         case 243:
         case 244:
         case 245:
         case 246:
         case 247:
         case 248:
         case 249:
         case 250:
         case 251:
         case 252:
         case 253:
         default:
            throw new IllegalArgumentException("Bad opcode: " + var0);
      }
   }

   private static int stackChange(int var0) {
      switch (var0) {
         case 0:
         case 47:
         case 49:
         case 95:
         case 116:
         case 117:
         case 118:
         case 119:
         case 132:
         case 134:
         case 138:
         case 139:
         case 143:
         case 145:
         case 146:
         case 147:
         case 167:
         case 169:
         case 177:
         case 178:
         case 179:
         case 184:
         case 186:
         case 188:
         case 189:
         case 190:
         case 192:
         case 193:
         case 196:
         case 200:
         case 202:
         case 254:
         case 255:
            return 0;
         case 1:
         case 2:
         case 3:
         case 4:
         case 5:
         case 6:
         case 7:
         case 8:
         case 11:
         case 12:
         case 13:
         case 16:
         case 17:
         case 18:
         case 19:
         case 21:
         case 23:
         case 25:
         case 26:
         case 27:
         case 28:
         case 29:
         case 34:
         case 35:
         case 36:
         case 37:
         case 42:
         case 43:
         case 44:
         case 45:
         case 89:
         case 90:
         case 91:
         case 133:
         case 135:
         case 140:
         case 141:
         case 168:
         case 187:
         case 197:
         case 201:
            return 1;
         case 9:
         case 10:
         case 14:
         case 15:
         case 20:
         case 22:
         case 24:
         case 30:
         case 31:
         case 32:
         case 33:
         case 38:
         case 39:
         case 40:
         case 41:
         case 92:
         case 93:
         case 94:
            return 2;
         case 46:
         case 48:
         case 50:
         case 51:
         case 52:
         case 53:
         case 54:
         case 56:
         case 58:
         case 59:
         case 60:
         case 61:
         case 62:
         case 67:
         case 68:
         case 69:
         case 70:
         case 75:
         case 76:
         case 77:
         case 78:
         case 87:
         case 96:
         case 98:
         case 100:
         case 102:
         case 104:
         case 106:
         case 108:
         case 110:
         case 112:
         case 114:
         case 120:
         case 121:
         case 122:
         case 123:
         case 124:
         case 125:
         case 126:
         case 128:
         case 130:
         case 136:
         case 137:
         case 142:
         case 144:
         case 149:
         case 150:
         case 153:
         case 154:
         case 155:
         case 156:
         case 157:
         case 158:
         case 170:
         case 171:
         case 172:
         case 174:
         case 176:
         case 180:
         case 181:
         case 182:
         case 183:
         case 185:
         case 191:
         case 194:
         case 195:
         case 198:
         case 199:
            return -1;
         case 55:
         case 57:
         case 63:
         case 64:
         case 65:
         case 66:
         case 71:
         case 72:
         case 73:
         case 74:
         case 88:
         case 97:
         case 99:
         case 101:
         case 103:
         case 105:
         case 107:
         case 109:
         case 111:
         case 113:
         case 115:
         case 127:
         case 129:
         case 131:
         case 159:
         case 160:
         case 161:
         case 162:
         case 163:
         case 164:
         case 165:
         case 166:
         case 173:
         case 175:
            return -2;
         case 79:
         case 81:
         case 83:
         case 84:
         case 85:
         case 86:
         case 148:
         case 151:
         case 152:
            return -3;
         case 80:
         case 82:
            return -4;
         case 203:
         case 204:
         case 205:
         case 206:
         case 207:
         case 208:
         case 209:
         case 210:
         case 211:
         case 212:
         case 213:
         case 214:
         case 215:
         case 216:
         case 217:
         case 218:
         case 219:
         case 220:
         case 221:
         case 222:
         case 223:
         case 224:
         case 225:
         case 226:
         case 227:
         case 228:
         case 229:
         case 230:
         case 231:
         case 232:
         case 233:
         case 234:
         case 235:
         case 236:
         case 237:
         case 238:
         case 239:
         case 240:
         case 241:
         case 242:
         case 243:
         case 244:
         case 245:
         case 246:
         case 247:
         case 248:
         case 249:
         case 250:
         case 251:
         case 252:
         case 253:
         default:
            throw new IllegalArgumentException("Bad opcode: " + var0);
      }
   }

   private static String bytecodeStr(int var0) {
      return "";
   }

   final char[] getCharBuffer(int var1) {
      if (var1 > this.tmpCharBuffer.length) {
         int var2 = this.tmpCharBuffer.length * 2;
         if (var1 > var2) {
            var2 = var1;
         }

         this.tmpCharBuffer = new char[var2];
      }

      return this.tmpCharBuffer;
   }

   private void addSuperBlockStart(int var1) {
      if (GenerateStackMap) {
         if (this.itsSuperBlockStarts == null) {
            this.itsSuperBlockStarts = new int[4];
         } else if (this.itsSuperBlockStarts.length == this.itsSuperBlockStartsTop) {
            int[] var2 = new int[this.itsSuperBlockStartsTop * 2];
            System.arraycopy(this.itsSuperBlockStarts, 0, var2, 0, this.itsSuperBlockStartsTop);
            this.itsSuperBlockStarts = var2;
         }

         this.itsSuperBlockStarts[this.itsSuperBlockStartsTop++] = var1;
      }
   }

   private void finalizeSuperBlockStarts() {
      if (GenerateStackMap) {
         for (int var1 = 0; var1 < this.itsExceptionTableTop; var1++) {
            ExceptionTableEntry var2 = this.itsExceptionTable[var1];
            int var3 = this.getLabelPC(var2.itsHandlerLabel);
            this.addSuperBlockStart(var3);
         }

         Arrays.sort(this.itsSuperBlockStarts, 0, this.itsSuperBlockStartsTop);
         int var5 = this.itsSuperBlockStarts[0];
         int var6 = 1;

         for (int var7 = 1; var7 < this.itsSuperBlockStartsTop; var7++) {
            int var4 = this.itsSuperBlockStarts[var7];
            if (var5 != var4) {
               if (var6 != var7) {
                  this.itsSuperBlockStarts[var6] = var4;
               }

               var6++;
               var5 = var4;
            }
         }

         this.itsSuperBlockStartsTop = var6;
         if (this.itsSuperBlockStarts[var6 - 1] == this.itsCodeBufferTop) {
            this.itsSuperBlockStartsTop--;
         }
      }
   }

   static {
      InputStream var0 = null;
      int var1 = 48;
      int var2 = 0;

      try {
         var0 = ClassFileWriter.class.getResourceAsStream("ClassFileWriter.class");
         if (var0 == null) {
            var0 = ClassLoader.getSystemResourceAsStream("org/mozilla/classfile/ClassFileWriter.class");
         }

         byte[] var3 = new byte[8];
         int var4 = 0;

         while (var4 < 8) {
            int var5 = var0.read(var3, var4, 8 - var4);
            if (var5 < 0) {
               throw new IOException();
            }

            var4 += var5;
         }

         var2 = var3[4] << 8 | var3[5] & 255;
         var1 = var3[6] << 8 | var3[7] & 255;
      } catch (Exception var14) {
      } finally {
         MinorVersion = var2;
         MajorVersion = var1;
         GenerateStackMap = var1 >= 50;
         if (var0 != null) {
            try {
               var0.close();
            } catch (IOException var13) {
            }
         }
      }
   }

   final class BootstrapEntry {
      final byte[] code;

      BootstrapEntry(ClassFileWriter.MHandle var2, Object... var3) {
         int var4 = 4 + var3.length * 2;
         this.code = new byte[var4];
         ClassFileWriter.putInt16(ClassFileWriter.this.itsConstantPool.addMethodHandle(var2), this.code, 0);
         ClassFileWriter.putInt16(var3.length, this.code, 2);

         for (int var5 = 0; var5 < var3.length; var5++) {
            ClassFileWriter.putInt16(ClassFileWriter.this.itsConstantPool.addConstant(var3[var5]), this.code, 4 + var5 * 2);
         }
      }

      @Override
      public boolean equals(Object var1) {
         return var1 instanceof ClassFileWriter.BootstrapEntry && Arrays.equals(this.code, ((ClassFileWriter.BootstrapEntry)var1).code);
      }

      @Override
      public int hashCode() {
         return ~Arrays.hashCode(this.code);
      }
   }

   public static class ClassFileFormatException extends RuntimeException {
      private static final long serialVersionUID = 1263998431033790599L;

      ClassFileFormatException(String var1) {
         super(var1);
      }
   }

   public static final class MHandle {
      final byte tag;
      final String owner;
      final String name;
      final String desc;

      public MHandle(byte var1, String var2, String var3, String var4) {
         this.tag = var1;
         this.owner = var2;
         this.name = var3;
         this.desc = var4;
      }

      @Override
      public boolean equals(Object var1) {
         if (var1 == this) {
            return true;
         }

         if (!(var1 instanceof ClassFileWriter.MHandle)) {
            return false;
         }

         ClassFileWriter.MHandle var2 = (ClassFileWriter.MHandle)var1;
         return this.tag == var2.tag && this.owner.equals(var2.owner) && this.name.equals(var2.name) && this.desc.equals(var2.desc);
      }

      @Override
      public int hashCode() {
         return this.tag + this.owner.hashCode() * this.name.hashCode() * this.desc.hashCode();
      }

      @Override
      public String toString() {
         return this.owner + '.' + this.name + this.desc + " (" + this.tag + ')';
      }
   }

   final class StackMapTable {
      private int[] locals;
      private int localsTop;
      private int[] stack;
      private int stackTop;
      private SuperBlock[] workList;
      private int workListTop;
      private SuperBlock[] superBlocks = null;
      private byte[] rawStackMap;
      private int rawStackMapTop;
      private boolean wide;
      static final boolean DEBUGSTACKMAP = false;

      StackMapTable() {
         this.locals = this.stack = null;
         this.workList = null;
         this.rawStackMap = null;
         this.localsTop = 0;
         this.stackTop = 0;
         this.workListTop = 0;
         this.rawStackMapTop = 0;
         this.wide = false;
      }

      void generate() {
         this.superBlocks = new SuperBlock[ClassFileWriter.this.itsSuperBlockStartsTop];
         int[] var1 = ClassFileWriter.this.createInitialLocals();

         for (int var2 = 0; var2 < ClassFileWriter.this.itsSuperBlockStartsTop; var2++) {
            int var3 = ClassFileWriter.this.itsSuperBlockStarts[var2];
            int var4;
            if (var2 == ClassFileWriter.this.itsSuperBlockStartsTop - 1) {
               var4 = ClassFileWriter.this.itsCodeBufferTop;
            } else {
               var4 = ClassFileWriter.this.itsSuperBlockStarts[var2 + 1];
            }

            this.superBlocks[var2] = new SuperBlock(var2, var3, var4, var1);
         }

         this.verify();
      }

      private SuperBlock getSuperBlockFromOffset(int var1) {
         int var2 = Arrays.binarySearch(ClassFileWriter.this.itsSuperBlockStarts, 0, ClassFileWriter.this.itsSuperBlockStartsTop, var1);
         if (var2 < 0) {
            var2 = -var2 - 2;
         }

         if (var2 >= ClassFileWriter.this.itsSuperBlockStartsTop) {
            throw new IllegalArgumentException("bad offset: " + var1);
         }

         SuperBlock var3 = this.superBlocks[var2];
         if (var1 < var3.getStart() || var1 >= var3.getEnd()) {
            Kit.codeBug();
         }

         return var3;
      }

      private boolean isSuperBlockEnd(int var1) {
         switch (var1) {
            case 167:
            case 170:
            case 171:
            case 172:
            case 173:
            case 174:
            case 176:
            case 177:
            case 191:
            case 200:
               return true;
            case 168:
            case 169:
            case 175:
            case 178:
            case 179:
            case 180:
            case 181:
            case 182:
            case 183:
            case 184:
            case 185:
            case 186:
            case 187:
            case 188:
            case 189:
            case 190:
            case 192:
            case 193:
            case 194:
            case 195:
            case 196:
            case 197:
            case 198:
            case 199:
            default:
               return false;
         }
      }

      private SuperBlock getBranchTarget(int var1) {
         int var2;
         if ((ClassFileWriter.this.itsCodeBuffer[var1] & 255) == 200) {
            var2 = var1 + this.getOperand(var1 + 1, 4);
         } else {
            var2 = var1 + (short)this.getOperand(var1 + 1, 2);
         }

         return this.getSuperBlockFromOffset(var2);
      }

      private boolean isBranch(int var1) {
         switch (var1) {
            case 153:
            case 154:
            case 155:
            case 156:
            case 157:
            case 158:
            case 159:
            case 160:
            case 161:
            case 162:
            case 163:
            case 164:
            case 165:
            case 166:
            case 167:
            case 198:
            case 199:
            case 200:
               return true;
            case 168:
            case 169:
            case 170:
            case 171:
            case 172:
            case 173:
            case 174:
            case 175:
            case 176:
            case 177:
            case 178:
            case 179:
            case 180:
            case 181:
            case 182:
            case 183:
            case 184:
            case 185:
            case 186:
            case 187:
            case 188:
            case 189:
            case 190:
            case 191:
            case 192:
            case 193:
            case 194:
            case 195:
            case 196:
            case 197:
            default:
               return false;
         }
      }

      private int getOperand(int var1) {
         return this.getOperand(var1, 1);
      }

      private int getOperand(int var1, int var2) {
         int var3 = 0;
         if (var2 > 4) {
            throw new IllegalArgumentException("bad operand size");
         }

         for (int var4 = 0; var4 < var2; var4++) {
            var3 = var3 << 8 | ClassFileWriter.this.itsCodeBuffer[var1 + var4] & 255;
         }

         return var3;
      }

      private void verify() {
         int[] var1 = ClassFileWriter.this.createInitialLocals();
         this.superBlocks[0].merge(var1, var1.length, new int[0], 0, ClassFileWriter.this.itsConstantPool);
         this.workList = new SuperBlock[]{this.superBlocks[0]};
         this.workListTop = 1;
         this.executeWorkList();

         for (SuperBlock var5 : this.superBlocks) {
            if (!var5.isInitialized()) {
               this.killSuperBlock(var5);
            }
         }

         this.executeWorkList();
      }

      private void killSuperBlock(SuperBlock var1) {
         int[] var2 = new int[0];
         int[] var3 = new int[]{TypeInfo.OBJECT("java/lang/Throwable", ClassFileWriter.this.itsConstantPool)};
         int var4 = var1.getStart();

         for (int var5 = 0; var5 < ClassFileWriter.this.itsExceptionTableTop; var5++) {
            ExceptionTableEntry var6 = ClassFileWriter.this.itsExceptionTable[var5];
            int var7 = ClassFileWriter.this.getLabelPC(var6.itsStartLabel);
            if (var4 > var7 && var4 < ClassFileWriter.this.getLabelPC(var6.itsEndLabel)) {
               int var15 = ClassFileWriter.this.getLabelPC(var6.itsHandlerLabel);
               SuperBlock var17 = this.getSuperBlockFromOffset(var15);
               var2 = var17.getLocals();
               if (var17.isInitialized()) {
                  break;
               }
            } else if (var7 > var4 && var7 < var1.getEnd()) {
               int var8 = ClassFileWriter.this.getLabelPC(var6.itsHandlerLabel);
               SuperBlock var9 = this.getSuperBlockFromOffset(var8);
               if (var9.isInitialized()) {
                  var2 = var9.getLocals();
                  break;
               }
            }
         }

         for (int var10 = 0; var10 < ClassFileWriter.this.itsExceptionTableTop; var10++) {
            ExceptionTableEntry var12 = ClassFileWriter.this.itsExceptionTable[var10];
            int var14 = ClassFileWriter.this.getLabelPC(var12.itsStartLabel);
            if (var14 == var1.getStart() || ClassFileWriter.this.getLabelPC(var12.itsHandlerLabel) == var1.getStart()) {
               for (int var16 = var10 + 1; var16 < ClassFileWriter.this.itsExceptionTableTop; var16++) {
                  ClassFileWriter.this.itsExceptionTable[var16 - 1] = ClassFileWriter.this.itsExceptionTable[var16];
               }

               ClassFileWriter.this.itsExceptionTableTop--;
               var10--;
            }
         }

         var1.merge(var2, var2.length, var3, var3.length, ClassFileWriter.this.itsConstantPool);
         int var11 = var1.getEnd() - 1;
         ClassFileWriter.this.itsCodeBuffer[var11] = -65;

         for (int var13 = var1.getStart(); var13 < var11; var13++) {
            ClassFileWriter.this.itsCodeBuffer[var13] = 0;
         }
      }

      private void executeWorkList() {
         while (this.workListTop > 0) {
            SuperBlock var1 = this.workList[--this.workListTop];
            var1.setInQueue(false);
            this.locals = var1.getLocals();
            this.stack = var1.getStack();
            this.localsTop = this.locals.length;
            this.stackTop = this.stack.length;
            this.executeBlock(var1);
         }
      }

      private void executeBlock(SuperBlock var1) {
         int var2 = 0;
         int var3 = 0;
         int var4 = 0;
         int var5 = ClassFileWriter.this.itsExceptionTableTop;
         if (ClassFileWriter.this.itsExceptionTableTop > 1) {
            var4 = Integer.MAX_VALUE;
            var5 = 0;

            for (int var6 = 0; var6 < ClassFileWriter.this.itsExceptionTableTop; var6++) {
               ExceptionTableEntry var7 = ClassFileWriter.this.itsExceptionTable[var6];
               if (var1.getEnd() >= ClassFileWriter.this.getLabelPC(var7.itsStartLabel) && var1.getStart() < ClassFileWriter.this.getLabelPC(var7.itsEndLabel)) {
                  var4 = Math.min(var4, var6);
                  var5 = Math.max(var5, var6 + 1);
               }
            }
         }

         int var17 = var1.getStart();

         while (var17 < var1.getEnd()) {
            var2 = ClassFileWriter.this.itsCodeBuffer[var17] & 255;
            var3 = this.execute(var17);
            if (this.isBranch(var2)) {
               SuperBlock var20 = this.getBranchTarget(var17);
               this.flowInto(var20);
            } else if (var2 == 170) {
               int var19 = var17 + 1 + (3 & ~var17);
               int var8 = this.getOperand(var19, 4);
               SuperBlock var9 = this.getSuperBlockFromOffset(var17 + var8);
               this.flowInto(var9);
               int var10 = this.getOperand(var19 + 4, 4);
               int var11 = this.getOperand(var19 + 8, 4);
               int var12 = var11 - var10 + 1;
               int var13 = var19 + 12;

               for (int var14 = 0; var14 < var12; var14++) {
                  int var15 = var17 + this.getOperand(var13 + 4 * var14, 4);
                  var9 = this.getSuperBlockFromOffset(var15);
                  this.flowInto(var9);
               }
            }

            for (int var21 = var4; var21 < var5; var21++) {
               ExceptionTableEntry var22 = ClassFileWriter.this.itsExceptionTable[var21];
               int var24 = ClassFileWriter.this.getLabelPC(var22.itsStartLabel);
               int var25 = ClassFileWriter.this.getLabelPC(var22.itsEndLabel);
               if (var17 >= var24 && var17 < var25) {
                  int var26 = ClassFileWriter.this.getLabelPC(var22.itsHandlerLabel);
                  SuperBlock var27 = this.getSuperBlockFromOffset(var26);
                  int var28;
                  if (var22.itsCatchType == 0) {
                     var28 = TypeInfo.OBJECT(ClassFileWriter.this.itsConstantPool.addClass("java/lang/Throwable"));
                  } else {
                     var28 = TypeInfo.OBJECT(var22.itsCatchType);
                  }

                  var27.merge(this.locals, this.localsTop, new int[]{var28}, 1, ClassFileWriter.this.itsConstantPool);
                  this.addToWorkList(var27);
               }
            }

            var17 += var3;
         }

         if (!this.isSuperBlockEnd(var2)) {
            var17 = var1.getIndex() + 1;
            if (var17 < this.superBlocks.length) {
               this.flowInto(this.superBlocks[var17]);
            }
         }
      }

      private void flowInto(SuperBlock var1) {
         if (var1.merge(this.locals, this.localsTop, this.stack, this.stackTop, ClassFileWriter.this.itsConstantPool)) {
            this.addToWorkList(var1);
         }
      }

      private void addToWorkList(SuperBlock var1) {
         if (!var1.isInQueue()) {
            var1.setInQueue(true);
            var1.setInitialized(true);
            if (this.workListTop == this.workList.length) {
               SuperBlock[] var2 = new SuperBlock[this.workListTop * 2];
               System.arraycopy(this.workList, 0, var2, 0, this.workListTop);
               this.workList = var2;
            }

            this.workList[this.workListTop++] = var1;
         }
      }

      private int execute(int var1) {
         int var2;
         int var6;
         var2 = ClassFileWriter.this.itsCodeBuffer[var1] & 255;
         var6 = 0;
         label156:
         switch (var2) {
            case 0:
            case 132:
            case 167:
            case 200:
               break;
            case 1:
               this.push(5);
               break;
            case 18:
            case 19:
            case 20:
               int var39;
               if (var2 == 18) {
                  var39 = this.getOperand(var1 + 1);
               } else {
                  var39 = this.getOperand(var1 + 1, 2);
               }

               byte var12 = ClassFileWriter.this.itsConstantPool.getConstantType(var39);
               switch (var12) {
                  case 3:
                     this.push(1);
                     break label156;
                  case 4:
                     this.push(2);
                     break label156;
                  case 5:
                     this.push(4);
                     break label156;
                  case 6:
                     this.push(3);
                     break label156;
                  case 7:
                  default:
                     throw new IllegalArgumentException("bad const type " + var12);
                  case 8:
                     this.push(TypeInfo.OBJECT("java/lang/String", ClassFileWriter.this.itsConstantPool));
                     break label156;
               }
            case 25:
               this.executeALoad(this.getOperand(var1 + 1, this.wide ? 2 : 1));
               break;
            case 42:
            case 43:
            case 44:
            case 45:
               this.executeALoad(var2 - 42);
               break;
            case 46:
            case 51:
            case 52:
            case 53:
            case 96:
            case 100:
            case 104:
            case 108:
            case 112:
            case 120:
            case 122:
            case 124:
            case 126:
            case 128:
            case 130:
            case 148:
            case 149:
            case 150:
            case 151:
            case 152:
               this.pop();
            case 116:
            case 136:
            case 139:
            case 142:
            case 145:
            case 146:
            case 147:
            case 190:
            case 193:
               this.pop();
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 16:
            case 17:
            case 21:
            case 26:
            case 27:
            case 28:
            case 29:
               this.push(1);
               break;
            case 47:
            case 97:
            case 101:
            case 105:
            case 109:
            case 113:
            case 121:
            case 123:
            case 125:
            case 127:
            case 129:
            case 131:
               this.pop();
            case 117:
            case 133:
            case 140:
            case 143:
               this.pop();
            case 9:
            case 10:
            case 22:
            case 30:
            case 31:
            case 32:
            case 33:
               this.push(4);
               break;
            case 48:
            case 98:
            case 102:
            case 106:
            case 110:
            case 114:
               this.pop();
            case 118:
            case 134:
            case 137:
            case 144:
               this.pop();
            case 11:
            case 12:
            case 13:
            case 23:
            case 34:
            case 35:
            case 36:
            case 37:
               this.push(2);
               break;
            case 49:
            case 99:
            case 103:
            case 107:
            case 111:
            case 115:
               this.pop();
            case 119:
            case 135:
            case 138:
            case 141:
               this.pop();
            case 14:
            case 15:
            case 24:
            case 38:
            case 39:
            case 40:
            case 41:
               this.push(3);
               break;
            case 50:
               this.pop();
               int var25 = this.pop() >>> 8;
               String var43 = (String)ClassFileWriter.this.itsConstantPool.getConstantData(var25);
               String var26 = var43;
               if (var26.charAt(0) != '[') {
                  throw new IllegalStateException("bad array type");
               }

               String var27 = var26.substring(1);
               String var28 = ClassFileWriter.descriptorToInternalName(var27);
               short var55 = ClassFileWriter.this.itsConstantPool.addClass(var28);
               this.push(TypeInfo.OBJECT(var55));
               break;
            case 54:
               this.executeStore(this.getOperand(var1 + 1, this.wide ? 2 : 1), 1);
               break;
            case 55:
               this.executeStore(this.getOperand(var1 + 1, this.wide ? 2 : 1), 4);
               break;
            case 56:
               this.executeStore(this.getOperand(var1 + 1, this.wide ? 2 : 1), 2);
               break;
            case 57:
               this.executeStore(this.getOperand(var1 + 1, this.wide ? 2 : 1), 3);
               break;
            case 58:
               this.executeAStore(this.getOperand(var1 + 1, this.wide ? 2 : 1));
               break;
            case 59:
            case 60:
            case 61:
            case 62:
               this.executeStore(var2 - 59, 1);
               break;
            case 63:
            case 64:
            case 65:
            case 66:
               this.executeStore(var2 - 63, 4);
               break;
            case 67:
            case 68:
            case 69:
            case 70:
               this.executeStore(var2 - 67, 2);
               break;
            case 71:
            case 72:
            case 73:
            case 74:
               this.executeStore(var2 - 71, 3);
               break;
            case 75:
            case 76:
            case 77:
            case 78:
               this.executeAStore(var2 - 75);
               break;
            case 79:
            case 80:
            case 81:
            case 82:
            case 83:
            case 84:
            case 85:
            case 86:
               this.pop();
            case 159:
            case 160:
            case 161:
            case 162:
            case 163:
            case 164:
            case 165:
            case 166:
            case 181:
               this.pop();
            case 87:
            case 153:
            case 154:
            case 155:
            case 156:
            case 157:
            case 158:
            case 179:
            case 194:
            case 195:
            case 198:
            case 199:
               this.pop();
               break;
            case 88:
               this.pop2();
               break;
            case 89:
               int var33 = this.pop();
               this.push(var33);
               this.push(var33);
               break;
            case 90:
               int var32 = this.pop();
               int var34 = this.pop();
               this.push(var32);
               this.push(var34);
               this.push(var32);
               break;
            case 91:
               int var31 = this.pop();
               long var42 = this.pop2();
               this.push(var31);
               this.push2(var42);
               this.push(var31);
               break;
            case 92:
               long var41 = this.pop2();
               this.push2(var41);
               this.push2(var41);
               break;
            case 93:
               long var40 = this.pop2();
               int var30 = this.pop();
               this.push2(var40);
               this.push(var30);
               this.push2(var40);
               break;
            case 94:
               long var7 = this.pop2();
               long var9 = this.pop2();
               this.push2(var7);
               this.push2(var9);
               this.push2(var7);
               break;
            case 95:
               int var29 = this.pop();
               int var4 = this.pop();
               this.push(var29);
               this.push(var4);
               break;
            case 168:
            case 169:
            case 171:
            case 197:
            case 201:
            default:
               throw new IllegalArgumentException("bad opcode: " + var2);
            case 170:
               int var22 = var1 + 1 + (3 & ~var1);
               int var23 = this.getOperand(var22 + 4, 4);
               int var24 = this.getOperand(var22 + 8, 4);
               var6 = 4 * (var24 - var23 + 4) + var22 - var1;
               this.pop();
               break;
            case 172:
            case 173:
            case 174:
            case 175:
            case 176:
            case 177:
               this.clearStack();
               break;
            case 180:
               this.pop();
            case 178:
               int var38 = this.getOperand(var1 + 1, 2);
               FieldOrMethodRef var54 = (FieldOrMethodRef)ClassFileWriter.this.itsConstantPool.getConstantData(var38);
               String var21 = ClassFileWriter.descriptorToInternalName(var54.getType());
               this.push(TypeInfo.fromType(var21, ClassFileWriter.this.itsConstantPool));
               break;
            case 182:
            case 183:
            case 184:
            case 185:
               int var37 = this.getOperand(var1 + 1, 2);
               FieldOrMethodRef var14 = (FieldOrMethodRef)ClassFileWriter.this.itsConstantPool.getConstantData(var37);
               String var44 = var14.getType();
               String var16 = var14.getName();
               int var45 = ClassFileWriter.sizeOfParameters(var44) >>> 16;

               for (int var46 = 0; var46 < var45; var46++) {
                  this.pop();
               }

               if (var2 != 184) {
                  int var47 = this.pop();
                  int var50 = TypeInfo.getTag(var47);
                  if (var50 == TypeInfo.UNINITIALIZED_VARIABLE(0) || var50 == 6) {
                     if (!"<init>".equals(var16)) {
                        throw new IllegalStateException("bad instance");
                     }

                     int var53;
                     if (var50 == TypeInfo.UNINITIALIZED_VARIABLE(0)) {
                        var53 = TypeInfo.OBJECT(var14.getClassName(), ClassFileWriter.this.itsConstantPool);
                     } else {
                        var53 = TypeInfo.OBJECT(ClassFileWriter.this.itsThisClassIndex);
                     }

                     this.initializeTypeInfo(var47, var53);
                  }
               }

               int var48 = var44.indexOf(41);
               String var51 = var44.substring(var48 + 1);
               var51 = ClassFileWriter.descriptorToInternalName(var51);
               if (!var51.equals("V")) {
                  this.push(TypeInfo.fromType(var51, ClassFileWriter.this.itsConstantPool));
               }
               break;
            case 186:
               int var36 = this.getOperand(var1 + 1, 2);
               String var15 = (String)ClassFileWriter.this.itsConstantPool.getConstantData(var36);
               int var17 = ClassFileWriter.sizeOfParameters(var15) >>> 16;

               for (int var20 = 0; var20 < var17; var20++) {
                  this.pop();
               }

               int var18 = var15.indexOf(41);
               String var19 = var15.substring(var18 + 1);
               var19 = ClassFileWriter.descriptorToInternalName(var19);
               if (!var19.equals("V")) {
                  this.push(TypeInfo.fromType(var19, ClassFileWriter.this.itsConstantPool));
               }
               break;
            case 187:
               this.push(TypeInfo.UNINITIALIZED_VARIABLE(var1));
               break;
            case 188:
               this.pop();
               char var13 = ClassFileWriter.arrayTypeToName(ClassFileWriter.this.itsCodeBuffer[var1 + 1]);
               short var35 = ClassFileWriter.this.itsConstantPool.addClass("[" + var13);
               this.push(TypeInfo.OBJECT((short)var35));
               break;
            case 189:
               int var5 = this.getOperand(var1 + 1, 2);
               String var11 = (String)ClassFileWriter.this.itsConstantPool.getConstantData(var5);
               this.pop();
               this.push(TypeInfo.OBJECT("[L" + var11 + ';', ClassFileWriter.this.itsConstantPool));
               break;
            case 191:
               int var3 = this.pop();
               this.clearStack();
               this.push(var3);
               break;
            case 192:
               this.pop();
               this.push(TypeInfo.OBJECT(this.getOperand(var1 + 1, 2)));
               break;
            case 196:
               this.wide = true;
         }

         if (var6 == 0) {
            var6 = ClassFileWriter.opcodeLength(var2, this.wide);
         }

         if (this.wide && var2 != 196) {
            this.wide = false;
         }

         return var6;
      }

      private void executeALoad(int var1) {
         int var2 = this.getLocal(var1);
         int var3 = TypeInfo.getTag(var2);
         if (var3 != 7 && var3 != 6 && var3 != 8 && var3 != 5) {
            throw new IllegalStateException("bad local variable type: " + var2 + " at index: " + var1);
         }

         this.push(var2);
      }

      private void executeAStore(int var1) {
         this.setLocal(var1, this.pop());
      }

      private void executeStore(int var1, int var2) {
         this.pop();
         this.setLocal(var1, var2);
      }

      private void initializeTypeInfo(int var1, int var2) {
         this.initializeTypeInfo(var1, var2, this.locals, this.localsTop);
         this.initializeTypeInfo(var1, var2, this.stack, this.stackTop);
      }

      private void initializeTypeInfo(int var1, int var2, int[] var3, int var4) {
         for (int var5 = 0; var5 < var4; var5++) {
            if (var3[var5] == var1) {
               var3[var5] = var2;
            }
         }
      }

      private int getLocal(int var1) {
         return var1 < this.localsTop ? this.locals[var1] : 0;
      }

      private void setLocal(int var1, int var2) {
         if (var1 >= this.localsTop) {
            int[] var3 = new int[var1 + 1];
            System.arraycopy(this.locals, 0, var3, 0, this.localsTop);
            this.locals = var3;
            this.localsTop = var1 + 1;
         }

         this.locals[var1] = var2;
      }

      private void push(int var1) {
         if (this.stackTop == this.stack.length) {
            int[] var2 = new int[Math.max(this.stackTop * 2, 4)];
            System.arraycopy(this.stack, 0, var2, 0, this.stackTop);
            this.stack = var2;
         }

         this.stack[this.stackTop++] = var1;
      }

      private int pop() {
         return this.stack[--this.stackTop];
      }

      private void push2(long var1) {
         this.push((int)(var1 & 16777215L));
         var1 >>>= 32;
         if (var1 != 0L) {
            this.push((int)(var1 & 16777215L));
         }
      }

      private long pop2() {
         long var1 = this.pop();
         return TypeInfo.isTwoWords((int)var1) ? var1 : var1 << 32 | this.pop() & 16777215;
      }

      private void clearStack() {
         this.stackTop = 0;
      }

      int computeWriteSize() {
         int var1 = this.getWorstCaseWriteSize();
         this.rawStackMap = new byte[var1];
         this.computeRawStackMap();
         return this.rawStackMapTop + 2;
      }

      int write(byte[] var1, int var2) {
         var2 = ClassFileWriter.putInt32(this.rawStackMapTop + 2, var1, var2);
         var2 = ClassFileWriter.putInt16(this.superBlocks.length - 1, var1, var2);
         System.arraycopy(this.rawStackMap, 0, var1, var2, this.rawStackMapTop);
         return var2 + this.rawStackMapTop;
      }

      private void computeRawStackMap() {
         SuperBlock var1 = this.superBlocks[0];
         int[] var2 = var1.getTrimmedLocals();
         int var3 = -1;

         for (int var4 = 1; var4 < this.superBlocks.length; var4++) {
            SuperBlock var5 = this.superBlocks[var4];
            int[] var6 = var5.getTrimmedLocals();
            int[] var7 = var5.getStack();
            int var8 = var5.getStart() - var3 - 1;
            if (var7.length != 0) {
               if (var7.length == 1) {
                  if (Arrays.equals(var2, var6)) {
                     this.writeSameLocalsOneStackItemFrame(var7, var8);
                  } else {
                     this.writeFullFrame(var6, var7, var8);
                  }
               } else {
                  this.writeFullFrame(var6, var7, var8);
               }
            } else {
               int var9 = var2.length > var6.length ? var6.length : var2.length;
               int var10 = Math.abs(var2.length - var6.length);
               int var11 = 0;

               while (var11 < var9 && var2[var11] == var6[var11]) {
                  var11++;
               }

               if (var11 == var6.length && var10 == 0) {
                  this.writeSameFrame(var8);
               } else if (var11 == var6.length && var10 <= 3) {
                  this.writeChopFrame(var10, var8);
               } else if (var11 == var2.length && var10 <= 3) {
                  this.writeAppendFrame(var6, var10, var8);
               } else {
                  this.writeFullFrame(var6, var7, var8);
               }
            }

            var2 = var6;
            var3 = var5.getStart();
         }
      }

      private int getWorstCaseWriteSize() {
         return (this.superBlocks.length - 1) * (7 + ClassFileWriter.this.itsMaxLocals * 3 + ClassFileWriter.this.itsMaxStack * 3);
      }

      private void writeSameFrame(int var1) {
         if (var1 <= 63) {
            this.rawStackMap[this.rawStackMapTop++] = (byte)var1;
         } else {
            this.rawStackMap[this.rawStackMapTop++] = -5;
            this.rawStackMapTop = ClassFileWriter.putInt16(var1, this.rawStackMap, this.rawStackMapTop);
         }
      }

      private void writeSameLocalsOneStackItemFrame(int[] var1, int var2) {
         if (var2 <= 63) {
            this.rawStackMap[this.rawStackMapTop++] = (byte)(64 + var2);
         } else {
            this.rawStackMap[this.rawStackMapTop++] = -9;
            this.rawStackMapTop = ClassFileWriter.putInt16(var2, this.rawStackMap, this.rawStackMapTop);
         }

         this.writeType(var1[0]);
      }

      private void writeFullFrame(int[] var1, int[] var2, int var3) {
         this.rawStackMap[this.rawStackMapTop++] = -1;
         this.rawStackMapTop = ClassFileWriter.putInt16(var3, this.rawStackMap, this.rawStackMapTop);
         this.rawStackMapTop = ClassFileWriter.putInt16(var1.length, this.rawStackMap, this.rawStackMapTop);
         this.writeTypes(var1);
         this.rawStackMapTop = ClassFileWriter.putInt16(var2.length, this.rawStackMap, this.rawStackMapTop);
         this.writeTypes(var2);
      }

      private void writeAppendFrame(int[] var1, int var2, int var3) {
         int var4 = var1.length - var2;
         this.rawStackMap[this.rawStackMapTop++] = (byte)(251 + var2);
         this.rawStackMapTop = ClassFileWriter.putInt16(var3, this.rawStackMap, this.rawStackMapTop);
         this.rawStackMapTop = this.writeTypes(var1, var4);
      }

      private void writeChopFrame(int var1, int var2) {
         this.rawStackMap[this.rawStackMapTop++] = (byte)(251 - var1);
         this.rawStackMapTop = ClassFileWriter.putInt16(var2, this.rawStackMap, this.rawStackMapTop);
      }

      private int writeTypes(int[] var1) {
         return this.writeTypes(var1, 0);
      }

      private int writeTypes(int[] var1, int var2) {
         for (int var3 = var2; var3 < var1.length; var3++) {
            this.rawStackMapTop = this.writeType(var1[var3]);
         }

         return this.rawStackMapTop;
      }

      private int writeType(int var1) {
         int var2 = var1 & 0xFF;
         this.rawStackMap[this.rawStackMapTop++] = (byte)var2;
         if (var2 == 7 || var2 == 8) {
            this.rawStackMapTop = ClassFileWriter.putInt16(var1 >>> 8, this.rawStackMap, this.rawStackMapTop);
         }

         return this.rawStackMapTop;
      }
   }
}
