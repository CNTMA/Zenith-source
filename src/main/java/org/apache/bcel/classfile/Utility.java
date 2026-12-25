package org.apache.bcel.classfile;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.CharArrayReader;
import java.io.CharArrayWriter;
import java.io.FilterReader;
import java.io.FilterWriter;
import java.io.IOException;
import java.io.PrintStream;
import java.io.PrintWriter;
import java.io.Reader;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import org.apache.bcel.Const;
import org.apache.bcel.util.ByteSequence;
import org.apache.commons.lang3.ArrayUtils;

public abstract class Utility {
   private static final ThreadLocal<Integer> CONSUMER_CHARS = ThreadLocal.withInitial(() -> 0);
   private static boolean wide;
   private static final int FREE_CHARS = 48;
   private static final int[] CHAR_MAP = new int[48];
   private static final int[] MAP_CHAR = new int[256];
   private static final char ESCAPE_CHAR = '$';

   public static String accessToString(int var0) {
      return accessToString(var0, false);
   }

   public static String accessToString(int var0, boolean var1) {
      StringBuilder var2 = new StringBuilder();
      int var3 = 0;

      for (int var4 = 0; var3 < 32768; var4++) {
         var3 = pow2(var4);
         if ((var0 & var3) != 0 && (!var1 || var3 != 32 && var3 != 512)) {
            var2.append(Const.getAccessName(var4)).append(" ");
         }
      }

      return var2.toString().trim();
   }

   private static short byteToShort(byte var0) {
      return var0 < 0 ? (short)(256 + var0) : var0;
   }

   public static String classOrInterface(int var0) {
      return (var0 & 512) != 0 ? "interface" : "class";
   }

   public static int clearBit(int var0, int var1) {
      int var2 = pow2(var1);
      return (var0 & var2) == 0 ? var0 : var0 ^ var2;
   }

   public static String codeToString(byte[] var0, ConstantPool var1, int var2, int var3) {
      return codeToString(var0, var1, var2, var3, true);
   }

   public static String codeToString(byte[] var0, ConstantPool var1, int var2, int var3, boolean var4) {
      StringBuilder var5 = new StringBuilder(var0.length * 20);

      try (ByteSequence var6 = new ByteSequence(var0)) {
         for (int var8 = 0; var8 < var2; var8++) {
            codeToString(var6, var1, var4);
         }

         for (int var21 = 0; var6.available() > 0; var21++) {
            if (var3 < 0 || var21 < var3) {
               String var9 = fillup(var6.getIndex() + ":", 6, true, ' ');
               var5.append(var9).append(codeToString(var6, var1, var4)).append('\n');
            }
         }
      } catch (IOException var20) {
         throw new ClassFormatException("Byte code error: " + var5.toString(), var20);
      }

      return var5.toString();
   }

   public static String codeToString(ByteSequence var0, ConstantPool var1) throws IOException {
      return codeToString(var0, var1, true);
   }

   public static String codeToString(ByteSequence var0, ConstantPool var1, boolean var2) throws IOException {
      short var3 = (short)var0.readUnsignedByte();
      int var4 = 0;
      byte var13 = 0;
      StringBuilder var15 = new StringBuilder(Const.getOpcodeName(var3));
      if (var3 == 170 || var3 == 171) {
         int var16 = var0.getIndex() % 4;
         var13 = (byte)(var16 == 0 ? 0 : 4 - var16);

         for (int var17 = 0; var17 < var13; var17++) {
            byte var18;
            if ((var18 = var0.readByte()) != 0) {
               System.err.println("Warning: Padding byte != 0 in " + Const.getOpcodeName(var3) + ":" + var18);
            }
         }

         var4 = var0.readInt();
      }

      switch (var3) {
         case 18:
            int var29 = var0.readUnsignedByte();
            var15.append("\t\t").append(var1.constantToString(var29, var1.<Constant>getConstant(var29).getTag())).append(var2 ? " (" + var29 + ")" : "");
            break;
         case 19:
         case 20:
            int var28 = var0.readUnsignedShort();
            var15.append("\t\t").append(var1.constantToString(var28, var1.<Constant>getConstant(var28).getTag())).append(var2 ? " (" + var28 + ")" : "");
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
            int var30;
            if (wide) {
               var30 = var0.readUnsignedShort();
               wide = false;
            } else {
               var30 = var0.readUnsignedByte();
            }

            var15.append("\t\t%").append(var30);
            break;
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
         default:
            if (Const.getNoOfOperands(var3) > 0) {
               for (int var38 = 0; var38 < Const.getOperandTypeCount(var3); var38++) {
                  var15.append("\t\t");
                  switch (Const.getOperandType(var3, var38)) {
                     case 8:
                        var15.append(var0.readByte());
                        break;
                     case 9:
                        var15.append(var0.readShort());
                        break;
                     case 10:
                        var15.append(var0.readInt());
                        break;
                     default:
                        throw new IllegalStateException("Unreachable default case reached!");
                  }
               }
            }
            break;
         case 132:
            int var9;
            short var10;
            if (wide) {
               var9 = var0.readUnsignedShort();
               var10 = var0.readShort();
               wide = false;
            } else {
               var9 = var0.readUnsignedByte();
               var10 = var0.readByte();
            }

            var15.append("\t\t%").append(var9).append("\t").append(var10);
            break;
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
         case 198:
         case 199:
            var15.append("\t\t#").append(var0.getIndex() - 1 + var0.readShort());
            break;
         case 170:
            int var5 = var0.readInt();
            int var6 = var0.readInt();
            int var32 = var0.getIndex() - 12 - var13 - 1;
            var4 += var32;
            var15.append("\tdefault = ").append(var4).append(", low = ").append(var5).append(", high = ").append(var6).append("(");
            int[] var31 = new int[var6 - var5 + 1];

            for (int var35 = 0; var35 < var31.length; var35++) {
               var31[var35] = var32 + var0.readInt();
               var15.append(var31[var35]);
               if (var35 < var31.length - 1) {
                  var15.append(", ");
               }
            }

            var15.append(")");
            break;
         case 171:
            int var7 = var0.readInt();
            int var14 = var0.getIndex() - 8 - var13 - 1;
            int[] var11 = new int[var7];
            int[] var12 = new int[var7];
            var4 += var14;
            var15.append("\tdefault = ").append(var4).append(", npairs = ").append(var7).append(" (");

            for (int var34 = 0; var34 < var7; var34++) {
               var11[var34] = var0.readInt();
               var12[var34] = var14 + var0.readInt();
               var15.append("(").append(var11[var34]).append(", ").append(var12[var34]).append(")");
               if (var34 < var7 - 1) {
                  var15.append(", ");
               }
            }

            var15.append(")");
            break;
         case 178:
         case 179:
         case 180:
         case 181:
            int var27 = var0.readUnsignedShort();
            var15.append("\t\t").append(var1.constantToString(var27, (byte)9)).append(var2 ? " (" + var27 + ")" : "");
            break;
         case 182:
            int var26 = var0.readUnsignedShort();
            var15.append("\t").append(var1.constantToString(var26, (byte)10)).append(var2 ? " (" + var26 + ")" : "");
            break;
         case 183:
         case 184:
            int var25 = var0.readUnsignedShort();
            Constant var33 = var1.getConstant(var25);
            var15.append("\t").append(var1.constantToString(var25, var33.getTag())).append(var2 ? " (" + var25 + ")" : "");
            break;
         case 185:
            int var24 = var0.readUnsignedShort();
            int var36 = var0.readUnsignedByte();
            var15.append("\t")
               .append(var1.constantToString(var24, (byte)11))
               .append(var2 ? " (" + var24 + ")\t" : "")
               .append(var36)
               .append("\t")
               .append(var0.readUnsignedByte());
            break;
         case 186:
            int var23 = var0.readUnsignedShort();
            var15.append("\t")
               .append(var1.constantToString(var23, (byte)18))
               .append(var2 ? " (" + var23 + ")\t" : "")
               .append(var0.readUnsignedByte())
               .append(var0.readUnsignedByte());
            break;
         case 187:
         case 192:
            var15.append("\t");
         case 193:
            int var22 = var0.readUnsignedShort();
            var15.append("\t<").append(var1.constantToString(var22, (byte)7)).append(">").append(var2 ? " (" + var22 + ")" : "");
            break;
         case 188:
            var15.append("\t\t<").append(Const.getTypeName(var0.readByte())).append(">");
            break;
         case 189:
            int var21 = var0.readUnsignedShort();
            var15.append("\t\t<").append(compactClassName(var1.getConstantString(var21, (byte)7), false)).append(">").append(var2 ? " (" + var21 + ")" : "");
            break;
         case 196:
            wide = true;
            var15.append("\t(wide)");
            break;
         case 197:
            int var8 = var0.readUnsignedShort();
            int var37 = var0.readUnsignedByte();
            var15.append("\t<")
               .append(compactClassName(var1.getConstantString(var8, (byte)7), false))
               .append(">\t")
               .append(var37)
               .append(var2 ? " (" + var8 + ")" : "");
            break;
         case 200:
         case 201:
            var15.append("\t\t#").append(var0.getIndex() - 1 + var0.readInt());
      }

      return var15.toString();
   }

   public static String compactClassName(String var0) {
      return compactClassName(var0, true);
   }

   public static String compactClassName(String var0, boolean var1) {
      return compactClassName(var0, "java.lang.", var1);
   }

   public static String compactClassName(String var0, String var1, boolean var2) {
      int var3 = var1.length();
      var0 = pathToPackage(var0);
      if (var2 && var0.startsWith(var1) && var0.substring(var3).indexOf(46) == -1) {
         var0 = var0.substring(var3);
      }

      return var0;
   }

   public static String pathToPackage(String var0) {
      return var0.replace('/', '.');
   }

   public static String convertString(String var0) {
      char[] var1 = var0.toCharArray();
      StringBuilder var2 = new StringBuilder();

      for (char var6 : var1) {
         switch (var6) {
            case '\n':
               var2.append("\\n");
               break;
            case '\r':
               var2.append("\\r");
               break;
            case '"':
               var2.append("\\\"");
               break;
            case '\'':
               var2.append("\\'");
               break;
            case '\\':
               var2.append("\\\\");
               break;
            default:
               var2.append(var6);
         }
      }

      return var2.toString();
   }

   private static int countBrackets(String var0) {
      char[] var1 = var0.toCharArray();
      int var2 = 0;
      boolean var3 = false;

      for (char var7 : var1) {
         switch (var7) {
            case '[':
               if (var3) {
                  throw new IllegalArgumentException("Illegally nested brackets:" + var0);
               }

               var3 = true;
               break;
            case ']':
               if (!var3) {
                  throw new IllegalArgumentException("Illegally nested brackets:" + var0);
               }

               var3 = false;
               var2++;
         }
      }

      if (var3) {
         throw new IllegalArgumentException("Illegally nested brackets:" + var0);
      } else {
         return var2;
      }
   }

   public static byte[] decode(String var0, boolean var1) throws IOException {
      byte[] var2;
      try (
         Utility.JavaReader var3 = new Utility.JavaReader(new CharArrayReader(var0.toCharArray()));
         ByteArrayOutputStream var5 = new ByteArrayOutputStream();
      ) {
         int var7;
         while ((var7 = var3.read()) >= 0) {
            var5.write(var7);
         }

         var2 = var5.toByteArray();
      }

      if (var1) {
         GZIPInputStream var33 = new GZIPInputStream(new ByteArrayInputStream(var2));
         byte[] var34 = new byte[var2.length * 3];
         int var35 = 0;

         int var36;
         while ((var36 = var33.read()) >= 0) {
            var34[var35++] = (byte)var36;
         }

         var2 = Arrays.copyOf(var34, var35);
      }

      return var2;
   }

   public static String encode(byte[] var0, boolean var1) throws IOException {
      if (var1) {
         try (
            ByteArrayOutputStream var2 = new ByteArrayOutputStream();
            GZIPOutputStream var4 = new GZIPOutputStream(var2);
         ) {
            var4.write(var0, 0, var0.length);
            var4.close();
            var0 = var2.toByteArray();
         }
      }

      CharArrayWriter var55 = new CharArrayWriter();

      try (Utility.JavaWriter var56 = new Utility.JavaWriter(var55)) {
         for (byte var8 : var0) {
            int var9 = var8 & 255;
            var56.write(var9);
         }
      }

      return var55.toString();
   }

   static boolean equals(byte[] var0, byte[] var1) {
      int var2;
      if ((var2 = var0.length) != var1.length) {
         return false;
      }

      for (int var3 = 0; var3 < var2; var3++) {
         if (var0[var3] != var1[var3]) {
            return false;
         }
      }

      return true;
   }

   public static String fillup(String var0, int var1, boolean var2, char var3) {
      int var4 = var1 - var0.length();
      char[] var5 = new char[Math.max(var4, 0)];
      Arrays.fill(var5, var3);
      return var2 ? var0 + new String(var5) : new String(var5) + var0;
   }

   public static String format(int var0, int var1, boolean var2, char var3) {
      return fillup(Integer.toString(var0), var1, var2, var3);
   }

   public static String getSignature(String var0) {
      StringBuilder var1 = new StringBuilder();
      char[] var2 = var0.toCharArray();
      boolean var3 = false;
      boolean var4 = false;
      int var5 = -1;

      label58:
      for (int var6 = 0; var6 < var2.length; var6++) {
         switch (var2[var6]) {
            case '\t':
            case '\n':
            case '\f':
            case '\r':
            case ' ':
               if (var3) {
                  var4 = true;
               }
               break;
            case '[':
               if (!var3) {
                  throw new IllegalArgumentException("Illegal type: " + var0);
               }

               var5 = var6;
               break label58;
            default:
               var3 = true;
               if (!var4) {
                  var1.append(var2[var6]);
               }
         }
      }

      int var10 = 0;
      if (var5 > 0) {
         var10 = countBrackets(var0.substring(var5));
      }

      var0 = var1.toString();
      var1.setLength(0);

      for (int var7 = 0; var7 < var10; var7++) {
         var1.append('[');
      }

      boolean var11 = false;

      for (int var8 = 4; var8 <= 12 && !var11; var8++) {
         if (Const.getTypeName(var8).equals(var0)) {
            var11 = true;
            var1.append(Const.getShortTypeName(var8));
         }
      }

      if (!var11) {
         var1.append('L').append(var0.replace('.', '/')).append(';');
      }

      return var1.toString();
   }

   public static boolean isJavaIdentifierPart(char var0) {
      return var0 >= 'a' && var0 <= 'z' || var0 >= 'A' && var0 <= 'Z' || var0 >= '0' && var0 <= '9' || var0 == '_';
   }

   public static boolean isSet(int var0, int var1) {
      return (var0 & pow2(var1)) != 0;
   }

   public static String[] methodSignatureArgumentTypes(String var0) throws ClassFormatException {
      return methodSignatureArgumentTypes(var0, true);
   }

   public static String[] methodSignatureArgumentTypes(String var0, boolean var1) throws ClassFormatException {
      ArrayList var2 = new ArrayList();

      try {
         int var3 = var0.indexOf(40) + 1;
         if (var3 <= 0) {
            throw new ClassFormatException("Invalid method signature: " + var0);
         }

         while (var0.charAt(var3) != ')') {
            var2.add(typeSignatureToString(var0.substring(var3), var1));
            var3 += unwrap(CONSUMER_CHARS);
         }
      } catch (StringIndexOutOfBoundsException var5) {
         throw new ClassFormatException("Invalid method signature: " + var0, var5);
      }

      return var2.toArray(ArrayUtils.EMPTY_STRING_ARRAY);
   }

   public static String methodSignatureReturnType(String var0) throws ClassFormatException {
      return methodSignatureReturnType(var0, true);
   }

   public static String methodSignatureReturnType(String var0, boolean var1) throws ClassFormatException {
      try {
         int var2 = var0.lastIndexOf(41) + 1;
         if (var2 <= 0) {
            throw new ClassFormatException("Invalid method signature: " + var0);
         } else {
            return typeSignatureToString(var0.substring(var2), var1);
         }
      } catch (StringIndexOutOfBoundsException var5) {
         throw new ClassFormatException("Invalid method signature: " + var0, var5);
      }
   }

   public static String methodSignatureToString(String var0, String var1, String var2) {
      return methodSignatureToString(var0, var1, var2, true);
   }

   public static String methodSignatureToString(String var0, String var1, String var2, boolean var3) {
      return methodSignatureToString(var0, var1, var2, var3, null);
   }

   public static String methodSignatureToString(String var0, String var1, String var2, boolean var3, LocalVariableTable var4) throws ClassFormatException {
      StringBuilder var5 = new StringBuilder("(");
      int var8 = var2.contains("static") ? 0 : 1;

      String var6;
      try {
         int var7 = var0.indexOf(40) + 1;
         if (var7 <= 0) {
            throw new ClassFormatException("Invalid method signature: " + var0);
         }

         while (var0.charAt(var7) != ')') {
            String var9 = typeSignatureToString(var0.substring(var7), var3);
            var5.append(var9);
            if (var4 != null) {
               LocalVariable var10 = var4.getLocalVariable(var8, 0);
               if (var10 != null) {
                  var5.append(" ").append(var10.getName());
               }
            } else {
               var5.append(" arg").append(var8);
            }

            if (!"double".equals(var9) && !"long".equals(var9)) {
               var8++;
            } else {
               var8 += 2;
            }

            var5.append(", ");
            var7 += unwrap(CONSUMER_CHARS);
         }

         var6 = typeSignatureToString(var0.substring(++var7), var3);
      } catch (StringIndexOutOfBoundsException var11) {
         throw new ClassFormatException("Invalid method signature: " + var0, var11);
      }

      if (var5.length() > 1) {
         var5.setLength(var5.length() - 2);
      }

      var5.append(")");
      return var2 + (!var2.isEmpty() ? " " : "") + var6 + " " + var1 + var5.toString();
   }

   public static String methodTypeToSignature(String var0, String[] var1) throws ClassFormatException {
      StringBuilder var2 = new StringBuilder("(");
      if (var1 != null) {
         for (String var7 : var1) {
            String var3 = getSignature(var7);
            if (var3.endsWith("V")) {
               throw new ClassFormatException("Invalid type: " + var7);
            }

            var2.append(var3);
         }
      }

      String var8 = getSignature(var0);
      var2.append(")").append(var8);
      return var2.toString();
   }

   private static int pow2(int var0) {
      return 1 << var0;
   }

   public static String printArray(Object[] var0) {
      return printArray(var0, true);
   }

   public static String printArray(Object[] var0, boolean var1) {
      return printArray(var0, var1, false);
   }

   public static String printArray(Object[] var0, boolean var1, boolean var2) {
      if (var0 == null) {
         return null;
      }

      StringBuilder var3 = new StringBuilder();
      if (var1) {
         var3.append('{');
      }

      for (int var4 = 0; var4 < var0.length; var4++) {
         if (var0[var4] != null) {
            var3.append(var2 ? "\"" : "").append(var0[var4]).append(var2 ? "\"" : "");
         } else {
            var3.append("null");
         }

         if (var4 < var0.length - 1) {
            var3.append(", ");
         }
      }

      if (var1) {
         var3.append('}');
      }

      return var3.toString();
   }

   public static void printArray(PrintStream var0, Object[] var1) {
      var0.println(printArray(var1, true));
   }

   public static void printArray(PrintWriter var0, Object[] var1) {
      var0.println(printArray(var1, true));
   }

   public static String replace(String var0, String var1, String var2) {
      try {
         if (var0.contains(var1)) {
            StringBuilder var5 = new StringBuilder();
            int var4 = 0;

            int var3;
            while ((var3 = var0.indexOf(var1, var4)) != -1) {
               var5.append(var0, var4, var3);
               var5.append(var2);
               var4 = var3 + var1.length();
            }

            var5.append(var0.substring(var4));
            var0 = var5.toString();
         }
      } catch (StringIndexOutOfBoundsException var6) {
         System.err.println(var6);
      }

      return var0;
   }

   public static short searchOpcode(String var0) {
      var0 = var0.toLowerCase(Locale.ENGLISH);

      for (short var1 = 0; var1 < Const.OPCODE_NAMES_LENGTH; var1++) {
         if (Const.getOpcodeName(var1).equals(var0)) {
            return var1;
         }
      }

      return -1;
   }

   public static int setBit(int var0, int var1) {
      return var0 | pow2(var1);
   }

   public static String signatureToString(String var0) {
      return signatureToString(var0, true);
   }

   public static String signatureToString(String var0, boolean var1) {
      String var2 = "";
      String var3 = "";
      int var4 = 0;
      if (var0.charAt(0) == '<') {
         var3 = typeParamTypesToString(var0, var1);
         var4 += unwrap(CONSUMER_CHARS);
      }

      if (var0.charAt(var4) == '(') {
         var2 = var3 + typeSignaturesToString(var0.substring(var4), var1, ')');
         var4 += unwrap(CONSUMER_CHARS);
         var2 = var2 + typeSignatureToString(var0.substring(var4), var1);
         var4 += unwrap(CONSUMER_CHARS);
         return var2;
      }

      var2 = typeSignatureToString(var0.substring(var4), var1);
      var4 += unwrap(CONSUMER_CHARS);
      if (var3.isEmpty() && var4 == var0.length()) {
         return var2;
      }

      StringBuilder var5 = new StringBuilder(var3);
      var5.append(" extends ");
      var5.append(var2);
      if (var4 < var0.length()) {
         var5.append(" implements ");
         var5.append(typeSignatureToString(var0.substring(var4), var1));
         var4 += unwrap(CONSUMER_CHARS);
      }

      while (var4 < var0.length()) {
         var5.append(", ");
         var5.append(typeSignatureToString(var0.substring(var4), var1));
         var4 += unwrap(CONSUMER_CHARS);
      }

      return var5.toString();
   }

   public static String toHexString(byte[] var0) {
      StringBuilder var1 = new StringBuilder();

      for (int var2 = 0; var2 < var0.length; var2++) {
         short var3 = byteToShort(var0[var2]);
         String var4 = Integer.toHexString(var3);
         if (var3 < 16) {
            var1.append('0');
         }

         var1.append(var4);
         if (var2 < var0.length - 1) {
            var1.append(' ');
         }
      }

      return var1.toString();
   }

   public static byte typeOfMethodSignature(String var0) throws ClassFormatException {
      try {
         if (var0.charAt(0) != '(') {
            throw new ClassFormatException("Invalid method signature: " + var0);
         }

         int var1 = var0.lastIndexOf(41) + 1;
         return typeOfSignature(var0.substring(var1));
      } catch (StringIndexOutOfBoundsException var3) {
         throw new ClassFormatException("Invalid method signature: " + var0, var3);
      }
   }

   public static byte typeOfSignature(String var0) throws ClassFormatException {
      try {
         switch (var0.charAt(0)) {
            case '!':
            case '*':
            case '+':
               return typeOfSignature(var0.substring(1));
            case '"':
            case '#':
            case '$':
            case '%':
            case '&':
            case '\'':
            case '(':
            case ')':
            case ',':
            case '-':
            case '.':
            case '/':
            case '0':
            case '1':
            case '2':
            case '3':
            case '4':
            case '5':
            case '6':
            case '7':
            case '8':
            case '9':
            case ':':
            case ';':
            case '<':
            case '=':
            case '>':
            case '?':
            case '@':
            case 'A':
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
            case 'U':
            case 'W':
            case 'X':
            case 'Y':
            default:
               throw new ClassFormatException("Invalid method signature: " + var0);
            case 'B':
               return 8;
            case 'C':
               return 5;
            case 'D':
               return 7;
            case 'F':
               return 6;
            case 'I':
               return 10;
            case 'J':
               return 11;
            case 'L':
            case 'T':
               return 14;
            case 'S':
               return 9;
            case 'V':
               return 12;
            case 'Z':
               return 4;
            case '[':
               return 13;
         }
      } catch (StringIndexOutOfBoundsException var2) {
         throw new ClassFormatException("Invalid method signature: " + var0, var2);
      }
   }

   private static String typeParamTypesToString(String var0, boolean var1) {
      StringBuilder var2 = new StringBuilder("<");
      int var3 = 1;
      var2.append(typeParamTypeToString(var0.substring(var3), var1));

      for (var3 += unwrap(CONSUMER_CHARS); var0.charAt(var3) != '>'; var3 += unwrap(CONSUMER_CHARS)) {
         var2.append(", ");
         var2.append(typeParamTypeToString(var0.substring(var3), var1));
      }

      wrap(CONSUMER_CHARS, var3 + 1);
      return var2.append(">").toString();
   }

   private static String typeParamTypeToString(String var0, boolean var1) {
      int var2 = var0.indexOf(58);
      if (var2 <= 0) {
         throw new ClassFormatException("Invalid type parameter signature: " + var0);
      }

      StringBuilder var3 = new StringBuilder(var0.substring(0, var2));
      if (var0.charAt(++var2) != ':') {
         var3.append(" extends ");
         var3.append(typeSignatureToString(var0.substring(var2), var1));
         var2 += unwrap(CONSUMER_CHARS);
      }

      while (var0.charAt(var2) == ':') {
         var2++;
         var3.append(" & ");
         var3.append(typeSignatureToString(var0.substring(var2), var1));
         var2 += unwrap(CONSUMER_CHARS);
      }

      wrap(CONSUMER_CHARS, var2);
      return var3.toString();
   }

   private static String typeSignaturesToString(String var0, boolean var1, char var2) {
      StringBuilder var3 = new StringBuilder(var0.substring(0, 1));
      int var4 = 1;
      if (var0.charAt(var4) != var2) {
         var3.append(typeSignatureToString(var0.substring(var4), var1));
         var4 += unwrap(CONSUMER_CHARS);
      }

      while (var0.charAt(var4) != var2) {
         var3.append(", ");
         var3.append(typeSignatureToString(var0.substring(var4), var1));
         var4 += unwrap(CONSUMER_CHARS);
      }

      wrap(CONSUMER_CHARS, var4 + 1);
      return var3.append(var2).toString();
   }

   public static String typeSignatureToString(String var0, boolean var1) throws ClassFormatException {
      wrap(CONSUMER_CHARS, 1);

      try {
         switch (var0.charAt(0)) {
            case 'B':
               return "byte";
            case 'C':
               return "char";
            case 'D':
               return "double";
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
            case 'U':
            case 'W':
            case 'X':
            case 'Y':
            default:
               throw new ClassFormatException("Invalid signature: `" + var0 + "'");
            case 'F':
               return "float";
            case 'I':
               return "int";
            case 'J':
               return "long";
            case 'L':
               int var9 = var0.indexOf(60);
               if (var9 < 0) {
                  var9 = 0;
               } else {
                  var9 = var0.indexOf(62, var9);
                  if (var9 < 0) {
                     throw new ClassFormatException("Invalid signature: " + var0);
                  }
               }

               int var12 = var0.indexOf(59, var9);
               if (var12 < 0) {
                  throw new ClassFormatException("Invalid signature: " + var0);
               } else {
                  int var13 = var0.substring(0, var12).indexOf(60);
                  if (var13 < 0) {
                     wrap(CONSUMER_CHARS, var12 + 1);
                     return compactClassName(var0.substring(1, var12), var1);
                  } else {
                     var9 = var0.indexOf(59);
                     if (var9 < 0) {
                        throw new ClassFormatException("Invalid signature: " + var0);
                     } else if (var9 < var13) {
                        wrap(CONSUMER_CHARS, var9 + 1);
                        return compactClassName(var0.substring(1, var9), var1);
                     } else {
                        StringBuilder var14 = new StringBuilder(compactClassName(var0.substring(1, var13), var1)).append("<");
                        int var15 = var13 + 1;
                        if (var0.charAt(var15) == '+') {
                           var14.append("? extends ");
                           var15++;
                        } else if (var0.charAt(var15) == '-') {
                           var14.append("? super ");
                           var15++;
                        }

                        if (var0.charAt(var15) == '*') {
                           var14.append("?");
                           var15++;
                        } else {
                           var14.append(typeSignatureToString(var0.substring(var15), var1));
                           var15 += unwrap(CONSUMER_CHARS);
                           wrap(CONSUMER_CHARS, var15);
                        }

                        while (var0.charAt(var15) != '>') {
                           var14.append(", ");
                           if (var0.charAt(var15) == '+') {
                              var14.append("? extends ");
                              var15++;
                           } else if (var0.charAt(var15) == '-') {
                              var14.append("? super ");
                              var15++;
                           }

                           if (var0.charAt(var15) == '*') {
                              var14.append("?");
                              var15++;
                           } else {
                              var14.append(typeSignatureToString(var0.substring(var15), var1));
                              var15 += unwrap(CONSUMER_CHARS);
                              wrap(CONSUMER_CHARS, var15);
                           }
                        }

                        var15++;
                        var14.append(">");
                        if (var0.charAt(var15) == '.') {
                           var14.append(".");
                           var14.append(typeSignatureToString("L" + var0.substring(var15 + 1), var1));
                           var15 = unwrap(CONSUMER_CHARS) + var15;
                           wrap(CONSUMER_CHARS, var15);
                           return var14.toString();
                        } else {
                           if (var0.charAt(var15) != ';') {
                              throw new ClassFormatException("Invalid signature: " + var0);
                           }

                           wrap(CONSUMER_CHARS, var15 + 1);
                           return var14.toString();
                        }
                     }
                  }
               }
            case 'S':
               return "short";
            case 'T':
               int var8 = var0.indexOf(59);
               if (var8 < 0) {
                  throw new ClassFormatException("Invalid type variable signature: " + var0);
               }

               wrap(CONSUMER_CHARS, var8 + 1);
               return compactClassName(var0.substring(1, var8), var1);
            case 'V':
               return "void";
            case 'Z':
               return "boolean";
            case '[':
               StringBuilder var3 = new StringBuilder();

               int var2;
               for (var2 = 0; var0.charAt(var2) == '['; var2++) {
                  var3.append("[]");
               }

               int var5 = var2;
               String var4 = typeSignatureToString(var0.substring(var2), var1);
               int var6 = unwrap(CONSUMER_CHARS) + var5;
               wrap(CONSUMER_CHARS, var6);
               return var4 + var3.toString();
         }
      } catch (StringIndexOutOfBoundsException var7) {
         throw new ClassFormatException("Invalid signature: " + var0, var7);
      }
   }

   private static int unwrap(ThreadLocal<Integer> var0) {
      return (Integer)var0.get();
   }

   private static void wrap(ThreadLocal<Integer> var0, int var1) {
      var0.set(var1);
   }

   static {
      int var0 = 0;

      for (int var1 = 65; var1 <= 90; var1++) {
         CHAR_MAP[var0] = var1;
         MAP_CHAR[var1] = var0++;
      }

      for (int var3 = 103; var3 <= 122; var3++) {
         CHAR_MAP[var0] = var3;
         MAP_CHAR[var3] = var0++;
      }

      CHAR_MAP[var0] = 36;
      MAP_CHAR[36] = var0++;
      CHAR_MAP[var0] = 95;
      MAP_CHAR[95] = var0;
   }

   private static class JavaReader extends FilterReader {
      public JavaReader(Reader var1) {
         super(var1);
      }

      @Override
      public int read() throws IOException {
         int var1 = this.in.read();
         if (var1 != 36) {
            return var1;
         }

         int var2 = this.in.read();
         if (var2 < 0) {
            return -1;
         }

         if (var2 >= 48 && var2 <= 57 || var2 >= 97 && var2 <= 102) {
            int var3 = this.in.read();
            if (var3 < 0) {
               return -1;
            }

            char[] var4 = new char[]{(char)var2, (char)var3};
            return Integer.parseInt(new String(var4), 16);
         } else {
            return Utility.MAP_CHAR[var2];
         }
      }

      @Override
      public int read(char[] var1, int var2, int var3) throws IOException {
         for (int var4 = 0; var4 < var3; var4++) {
            var1[var2 + var4] = (char)this.read();
         }

         return var3;
      }
   }

   private static class JavaWriter extends FilterWriter {
      public JavaWriter(Writer var1) {
         super(var1);
      }

      @Override
      public void write(char[] var1, int var2, int var3) throws IOException {
         for (int var4 = 0; var4 < var3; var4++) {
            this.write(var1[var2 + var4]);
         }
      }

      @Override
      public void write(int var1) throws IOException {
         if (Utility.isJavaIdentifierPart((char)var1) && var1 != 36) {
            this.out.write(var1);
         } else {
            this.out.write(36);
            if (var1 >= 0 && var1 < 48) {
               this.out.write(Utility.CHAR_MAP[var1]);
            } else {
               char[] var2 = Integer.toHexString(var1).toCharArray();
               if (var2.length == 1) {
                  this.out.write(48);
                  this.out.write(var2[0]);
               } else {
                  this.out.write(var2[0]);
                  this.out.write(var2[1]);
               }
            }
         }
      }

      @Override
      public void write(String var1, int var2, int var3) throws IOException {
         this.write(var1.toCharArray(), var2, var3);
      }
   }
}
