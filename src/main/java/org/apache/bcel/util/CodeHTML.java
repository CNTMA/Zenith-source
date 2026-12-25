package org.apache.bcel.util;

import java.io.IOException;
import java.io.PrintWriter;
import java.nio.charset.Charset;
import java.util.BitSet;
import org.apache.bcel.Const;
import org.apache.bcel.classfile.Attribute;
import org.apache.bcel.classfile.Code;
import org.apache.bcel.classfile.CodeException;
import org.apache.bcel.classfile.Constant;
import org.apache.bcel.classfile.ConstantFieldref;
import org.apache.bcel.classfile.ConstantInterfaceMethodref;
import org.apache.bcel.classfile.ConstantInvokeDynamic;
import org.apache.bcel.classfile.ConstantMethodref;
import org.apache.bcel.classfile.ConstantNameAndType;
import org.apache.bcel.classfile.ConstantPool;
import org.apache.bcel.classfile.LocalVariableTable;
import org.apache.bcel.classfile.Method;
import org.apache.bcel.classfile.Utility;

final class CodeHTML {
   private static boolean wide;
   private final String className;
   private final PrintWriter printWriter;
   private BitSet gotoSet;
   private final ConstantPool constantPool;
   private final ConstantHTML constantHtml;

   CodeHTML(String var1, String var2, Method[] var3, ConstantPool var4, ConstantHTML var5, Charset var6) throws IOException {
      this.className = var2;
      this.constantPool = var4;
      this.constantHtml = var5;

      try (PrintWriter var7 = new PrintWriter(var1 + var2 + "_code.html", var6.name())) {
         this.printWriter = var7;
         this.printWriter.print("<HTML><head><meta charset=\"");
         this.printWriter.print(var6.name());
         this.printWriter.println("\"></head>");
         this.printWriter.println("<BODY BGCOLOR=\"#C0C0C0\">");

         for (int var9 = 0; var9 < var3.length; var9++) {
            this.writeMethod(var3[var9], var9);
         }

         this.printWriter.println("</BODY></HTML>");
      }
   }

   private String codeToHTML(ByteSequence var1, int var2) throws IOException {
      short var3 = (short)var1.readUnsignedByte();
      int var6 = 0;
      byte var14 = 0;
      StringBuilder var16 = new StringBuilder(256);
      var16.append("<TT>").append(Const.getOpcodeName(var3)).append("</TT></TD><TD>");
      if (var3 == 170 || var3 == 171) {
         int var17 = var1.getIndex() % 4;
         var14 = (byte)(var17 == 0 ? 0 : 4 - var17);

         for (int var18 = 0; var18 < var14; var18++) {
            var1.readByte();
         }

         var6 = var1.readInt();
      }

      switch (var3) {
         case 18:
            int var39 = var1.readUnsignedByte();
            var16.append("<A HREF=\"")
               .append(this.className)
               .append("_cp.html#cp")
               .append(var39)
               .append("\" TARGET=\"ConstantPool\">")
               .append(Class2HTML.toHTML(this.constantPool.constantToString(var39, this.constantPool.<Constant>getConstant(var39).getTag())))
               .append("</a>");
            break;
         case 19:
         case 20:
            short var38 = var1.readShort();
            var16.append("<A HREF=\"")
               .append(this.className)
               .append("_cp.html#cp")
               .append(var38)
               .append("\" TARGET=\"ConstantPool\">")
               .append(Class2HTML.toHTML(this.constantPool.constantToString(var38, this.constantPool.<Constant>getConstant(var38).getTag())))
               .append("</a>");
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
            int var42;
            if (wide) {
               var42 = var1.readShort();
               wide = false;
            } else {
               var42 = var1.readUnsignedByte();
            }

            var16.append("%").append(var42);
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
               for (int var27 = 0; var27 < Const.getOperandTypeCount(var3); var27++) {
                  switch (Const.getOperandType(var3, var27)) {
                     case 8:
                        var16.append(var1.readUnsignedByte());
                        break;
                     case 9:
                        var16.append(var1.readShort());
                        break;
                     case 10:
                        var16.append(var1.readInt());
                        break;
                     default:
                        throw new IllegalStateException("Unreachable default case reached! " + Const.getOperandType(var3, var27));
                  }

                  var16.append("&nbsp;");
               }
            }
            break;
         case 132:
            int var11;
            short var12;
            if (wide) {
               var11 = var1.readShort();
               var12 = var1.readShort();
               wide = false;
            } else {
               var11 = var1.readUnsignedByte();
               var12 = var1.readByte();
            }

            var16.append("%").append(var11).append(" ").append(var12);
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
            int var37 = var1.getIndex() + var1.readShort() - 1;
            var16.append("<A HREF=\"#code").append(var2).append("@").append(var37).append("\">").append(var37).append("</A>");
            break;
         case 170:
            int var7 = var1.readInt();
            int var8 = var1.readInt();
            int var44 = var1.getIndex() - 12 - var14 - 1;
            var6 += var44;
            var16.append("<TABLE BORDER=1><TR>");
            int[] var43 = new int[var8 - var7 + 1];

            for (int var46 = 0; var46 < var43.length; var46++) {
               var43[var46] = var44 + var1.readInt();
               var16.append("<TH>").append(var7 + var46).append("</TH>");
            }

            var16.append("<TH>default</TH></TR>\n<TR>");

            for (int var54 : var43) {
               var16.append("<TD><A HREF=\"#code").append(var2).append("@").append(var54).append("\">").append(var54).append("</A></TD>");
            }

            var16.append("<TD><A HREF=\"#code").append(var2).append("@").append(var6).append("\">").append(var6).append("</A></TD></TR>\n</TABLE>\n");
            break;
         case 171:
            int var45 = var1.readInt();
            int var15 = var1.getIndex() - 8 - var14 - 1;
            int[] var13 = new int[var45];
            var6 += var15;
            var16.append("<TABLE BORDER=1><TR>");

            for (int var49 = 0; var49 < var45; var49++) {
               int var52 = var1.readInt();
               var13[var49] = var15 + var1.readInt();
               var16.append("<TH>").append(var52).append("</TH>");
            }

            var16.append("<TH>default</TH></TR>\n<TR>");

            for (int var50 = 0; var50 < var45; var50++) {
               var16.append("<TD><A HREF=\"#code").append(var2).append("@").append(var13[var50]).append("\">").append(var13[var50]).append("</A></TD>");
            }

            var16.append("<TD><A HREF=\"#code").append(var2).append("@").append(var6).append("\">").append(var6).append("</A></TD></TR>\n</TABLE>\n");
            break;
         case 178:
         case 179:
         case 180:
         case 181:
            int var35 = var1.readShort();
            ConstantFieldref var19 = this.constantPool.getConstant(var35, (byte)9, ConstantFieldref.class);
            int var41 = var19.getClassIndex();
            String var28 = this.constantPool.getConstantString(var41, (byte)7);
            var28 = Utility.compactClassName(var28, false);
            var35 = var19.getNameAndTypeIndex();
            String var20 = this.constantPool.constantToString(var35, (byte)12);
            if (var28.equals(this.className)) {
               var16.append("<A HREF=\"")
                  .append(this.className)
                  .append("_methods.html#field")
                  .append(var20)
                  .append("\" TARGET=Methods>")
                  .append(var20)
                  .append("</A>\n");
            } else {
               var16.append(this.constantHtml.referenceConstant(var41)).append(".").append(var20);
            }
            break;
         case 182:
         case 183:
         case 184:
         case 185:
         case 186:
            short var21 = var1.readShort();
            String var4;
            int var34;
            if (var3 == 185) {
               var1.readUnsignedByte();
               var1.readUnsignedByte();
               ConstantInterfaceMethodref var23 = this.constantPool.getConstant(var21, (byte)11, ConstantInterfaceMethodref.class);
               int var10 = var23.getClassIndex();
               var34 = var23.getNameAndTypeIndex();
               var4 = Class2HTML.referenceClass(var10);
            } else if (var3 == 186) {
               var1.readUnsignedByte();
               var1.readUnsignedByte();
               ConstantInvokeDynamic var55 = this.constantPool.getConstant(var21, (byte)18, ConstantInvokeDynamic.class);
               var34 = var55.getNameAndTypeIndex();
               var4 = "#" + var55.getBootstrapMethodAttrIndex();
            } else {
               ConstantMethodref var56 = this.constantPool.getConstant(var21, (byte)10, ConstantMethodref.class);
               int var40 = var56.getClassIndex();
               var34 = var56.getNameAndTypeIndex();
               var4 = Class2HTML.referenceClass(var40);
            }

            String var22 = Class2HTML.toHTML(this.constantPool.constantToString(this.constantPool.getConstant(var34, (byte)12)));
            ConstantNameAndType var57 = this.constantPool.getConstant(var34, (byte)12, ConstantNameAndType.class);
            String var5 = this.constantPool.constantToString(var57.getSignatureIndex(), (byte)1);
            String[] var24 = Utility.methodSignatureArgumentTypes(var5, false);
            String var25 = Utility.methodSignatureReturnType(var5, false);
            var16.append(var4)
               .append(".<A HREF=\"")
               .append(this.className)
               .append("_cp.html#cp")
               .append(var21)
               .append("\" TARGET=ConstantPool>")
               .append(var22)
               .append("</A>")
               .append("(");

            for (int var58 = 0; var58 < var24.length; var58++) {
               var16.append(Class2HTML.referenceType(var24[var58]));
               if (var58 < var24.length - 1) {
                  var16.append(", ");
               }
            }

            var16.append("):").append(Class2HTML.referenceType(var25));
            break;
         case 187:
         case 192:
         case 193:
            short var33 = var1.readShort();
            var16.append(this.constantHtml.referenceConstant(var33));
            break;
         case 188:
            var16.append("<FONT COLOR=\"#00FF00\">").append(Const.getTypeName(var1.readByte())).append("</FONT>");
            break;
         case 189:
            short var32 = var1.readShort();
            var16.append(this.constantHtml.referenceConstant(var32));
            break;
         case 196:
            wide = true;
            var16.append("(wide)");
            break;
         case 197:
            short var9 = var1.readShort();
            byte var26 = var1.readByte();
            var16.append(this.constantHtml.referenceConstant(var9)).append(":").append(var26).append("-dimensional");
            break;
         case 200:
         case 201:
            int var48 = var1.getIndex() + var1.readInt() - 1;
            var16.append("<A HREF=\"#code").append(var2).append("@").append(var48).append("\">").append(var48).append("</A>");
      }

      var16.append("</TD>");
      return var16.toString();
   }

   private void findGotos(ByteSequence var1, Code var2) throws IOException {
      this.gotoSet = new BitSet(var1.available());
      if (var2 != null) {
         CodeException[] var5 = var2.getExceptionTable();

         for (CodeException var9 : var5) {
            this.gotoSet.set(var9.getStartPC());
            this.gotoSet.set(var9.getEndPC());
            this.gotoSet.set(var9.getHandlerPC());
         }

         Attribute[] var16 = var2.getAttributes();

         for (Attribute var10 : var16) {
            if (var10.getTag() == 5) {
               ((LocalVariableTable)var10).forEach(var1x -> {
                  int var2x = var1x.getStartPC();
                  this.gotoSet.set(var2x);
                  this.gotoSet.set(var2x + var1x.getLength());
               });
               break;
            }
         }
      }

      while (var1.available() > 0) {
         int var4 = var1.readUnsignedByte();
         switch (var4) {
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
               int var14 = var1.getIndex() + var1.readShort() - 1;
               this.gotoSet.set(var14);
               break;
            case 169:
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
               var1.unreadByte();
               this.codeToHTML(var1, 0);
               break;
            case 170:
            case 171:
               int var15 = var1.getIndex() % 4;
               int var17 = var15 == 0 ? 0 : 4 - var15;

               for (int var26 = 0; var26 < var17; var26++) {
                  var1.readByte();
               }

               int var19 = var1.readInt();
               if (var4 == 170) {
                  int var28 = var1.readInt();
                  int var30 = var1.readInt();
                  int var24 = var1.getIndex() - 12 - var17 - 1;
                  var19 += var24;
                  this.gotoSet.set(var19);

                  for (int var11 = 0; var11 < var30 - var28 + 1; var11++) {
                     int var13 = var24 + var1.readInt();
                     this.gotoSet.set(var13);
                  }
               } else {
                  int var27 = var1.readInt();
                  int var23 = var1.getIndex() - 8 - var17 - 1;
                  var19 += var23;
                  this.gotoSet.set(var19);

                  for (int var29 = 0; var29 < var27; var29++) {
                     var1.readInt();
                     int var12 = var23 + var1.readInt();
                     this.gotoSet.set(var12);
                  }
               }
               break;
            case 200:
            case 201:
               int var3 = var1.getIndex() + var1.readInt() - 1;
               this.gotoSet.set(var3);
         }
      }
   }

   private void writeMethod(Method var1, int var2) throws IOException {
      String var3 = var1.getSignature();
      String[] var4 = Utility.methodSignatureArgumentTypes(var3, false);
      String var5 = Utility.methodSignatureReturnType(var3, false);
      String var6 = var1.getName();
      String var7 = Class2HTML.toHTML(var6);
      String var8 = Utility.accessToString(var1.getAccessFlags());
      var8 = Utility.replace(var8, " ", "&nbsp;");
      Attribute[] var9 = var1.getAttributes();
      this.printWriter
         .print(
            "<P><B><FONT COLOR=\"#FF0000\">"
               + var8
               + "</FONT>&nbsp;<A NAME=method"
               + var2
               + ">"
               + Class2HTML.referenceType(var5)
               + "</A>&nbsp<A HREF=\""
               + this.className
               + "_methods.html#method"
               + var2
               + "\" TARGET=Methods>"
               + var7
               + "</A>("
         );

      for (int var10 = 0; var10 < var4.length; var10++) {
         this.printWriter.print(Class2HTML.referenceType(var4[var10]));
         if (var10 < var4.length - 1) {
            this.printWriter.print(",&nbsp;");
         }
      }

      this.printWriter.println(")</B></P>");
      Code var28 = null;
      byte[] var11 = null;
      if (var9.length > 0) {
         this.printWriter.print("<H4>Attributes</H4><UL>\n");

         for (int var12 = 0; var12 < var9.length; var12++) {
            byte var13 = var9[var12].getTag();
            if (var13 != -1) {
               this.printWriter
                  .print(
                     "<LI><A HREF=\""
                        + this.className
                        + "_attributes.html#method"
                        + var2
                        + "@"
                        + var12
                        + "\" TARGET=Attributes>"
                        + Const.getAttributeName(var13)
                        + "</A></LI>\n"
                  );
            } else {
               this.printWriter.print("<LI>" + var9[var12] + "</LI>");
            }

            if (var13 == 2) {
               var28 = (Code)var9[var12];
               Attribute[] var14 = var28.getAttributes();
               var11 = var28.getCode();
               this.printWriter.print("<UL>");

               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = var14[var15].getTag();
                  this.printWriter
                     .print(
                        "<LI><A HREF=\""
                           + this.className
                           + "_attributes.html#method"
                           + var2
                           + "@"
                           + var12
                           + "@"
                           + var15
                           + "\" TARGET=Attributes>"
                           + Const.getAttributeName(var13)
                           + "</A></LI>\n"
                     );
               }

               this.printWriter.print("</UL>");
            }
         }

         this.printWriter.println("</UL>");
      }

      if (var11 != null) {
         try (ByteSequence var29 = new ByteSequence(var11)) {
            var29.mark(var29.available());
            this.findGotos(var29, var28);
            var29.reset();
            this.printWriter.println("<TABLE BORDER=0><TR><TH ALIGN=LEFT>Byte<BR>offset</TH><TH ALIGN=LEFT>Instruction</TH><TH ALIGN=LEFT>Argument</TH>");

            while (var29.available() > 0) {
               int var32 = var29.getIndex();
               String var33 = this.codeToHTML(var29, var2);
               String var16 = "";
               if (this.gotoSet.get(var32)) {
                  var16 = "<A NAME=code" + var2 + "@" + var32 + "></A>";
               }

               String var17;
               if (var29.getIndex() == var11.length) {
                  var17 = "<A NAME=code" + var2 + "@" + var11.length + ">" + var32 + "</A>";
               } else {
                  var17 = "" + var32;
               }

               this.printWriter.println("<TR VALIGN=TOP><TD>" + var17 + "</TD><TD>" + var16 + var33 + "</TR>");
            }
         }

         this.printWriter.println("<TR><TD> </A></TD></TR>");
         this.printWriter.println("</TABLE>");
      }
   }
}
