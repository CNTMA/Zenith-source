package org.apache.bcel.util;

import java.io.Closeable;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import org.apache.bcel.Const;
import org.apache.bcel.classfile.Attribute;
import org.apache.bcel.classfile.Code;
import org.apache.bcel.classfile.CodeException;
import org.apache.bcel.classfile.ConstantPool;
import org.apache.bcel.classfile.ConstantValue;
import org.apache.bcel.classfile.ExceptionTable;
import org.apache.bcel.classfile.InnerClass;
import org.apache.bcel.classfile.InnerClasses;
import org.apache.bcel.classfile.LineNumber;
import org.apache.bcel.classfile.LineNumberTable;
import org.apache.bcel.classfile.LocalVariableTable;
import org.apache.bcel.classfile.SourceFile;
import org.apache.bcel.classfile.Utility;

final class AttributeHTML implements Closeable {
   private final String className;
   private final PrintWriter printWriter;
   private int attrCount;
   private final ConstantHTML constantHtml;
   private final ConstantPool constantPool;

   AttributeHTML(String var1, String var2, ConstantPool var3, ConstantHTML var4, Charset var5) throws FileNotFoundException, UnsupportedEncodingException {
      this.className = var2;
      this.constantPool = var3;
      this.constantHtml = var4;
      this.printWriter = new PrintWriter(var1 + var2 + "_attributes.html", var5.name());
      this.printWriter.print("<HTML><head><meta charset=\"");
      this.printWriter.print(var5.name());
      this.printWriter.println("\"></head>");
      this.printWriter.println("<BODY BGCOLOR=\"#C0C0C0\"><TABLE BORDER=0>");
   }

   @Override
   public void close() {
      this.printWriter.println("</TABLE></BODY></HTML>");
      this.printWriter.close();
   }

   private String codeLink(int var1, int var2) {
      return "<A HREF=\"" + this.className + "_code.html#code" + var2 + "@" + var1 + "\" TARGET=Code>" + var1 + "</A>";
   }

   void writeAttribute(Attribute var1, String var2) {
      this.writeAttribute(var1, var2, 0);
   }

   void writeAttribute(Attribute var1, String var2, int var3) {
      byte var4 = var1.getTag();
      if (var4 != -1) {
         this.attrCount++;
         if (this.attrCount % 2 == 0) {
            this.printWriter.print("<TR BGCOLOR=\"#C0C0C0\"><TD>");
         } else {
            this.printWriter.print("<TR BGCOLOR=\"#A0A0A0\"><TD>");
         }

         this.printWriter.println("<H4><A NAME=\"" + var2 + "\">" + this.attrCount + " " + Const.getAttributeName(var4) + "</A></H4>");
         switch (var4) {
            case 0:
               int var18 = ((SourceFile)var1).getSourceFileIndex();
               this.printWriter
                  .print(
                     "<UL><LI><A HREF=\"" + this.className + "_cp.html#cp" + var18 + "\" TARGET=\"ConstantPool\">Source file index(" + var18 + ")</A></UL>\n"
                  );
               break;
            case 1:
               int var17 = ((ConstantValue)var1).getConstantValueIndex();
               this.printWriter
                  .print(
                     "<UL><LI><A HREF=\""
                        + this.className
                        + "_cp.html#cp"
                        + var17
                        + "\" TARGET=\"ConstantPool\">Constant value index("
                        + var17
                        + ")</A></UL>\n"
                  );
               break;
            case 2:
               Code var6 = (Code)var1;
               this.printWriter
                  .print(
                     "<UL><LI>Maximum stack size = "
                        + var6.getMaxStack()
                        + "</LI>\n<LI>Number of local variables = "
                        + var6.getMaxLocals()
                        + "</LI>\n<LI><A HREF=\""
                        + this.className
                        + "_code.html#method"
                        + var3
                        + "\" TARGET=Code>Byte code</A></LI></UL>\n"
                  );
               CodeException[] var7 = var6.getExceptionTable();
               int var8 = var7.length;
               if (var8 > 0) {
                  this.printWriter.print("<P><B>Exceptions handled</B><UL>");

                  for (CodeException var26 : var7) {
                     int var28 = var26.getCatchType();
                     this.printWriter.print("<LI>");
                     if (var28 != 0) {
                        this.printWriter.print(this.constantHtml.referenceConstant(var28));
                     } else {
                        this.printWriter.print("Any Exception");
                     }

                     this.printWriter
                        .print(
                           "<BR>(Ranging from lines "
                              + this.codeLink(var26.getStartPC(), var3)
                              + " to "
                              + this.codeLink(var26.getEndPC(), var3)
                              + ", handled at line "
                              + this.codeLink(var26.getHandlerPC(), var3)
                              + ")</LI>"
                        );
                  }

                  this.printWriter.print("</UL>");
               }
               break;
            case 3:
               int[] var9 = ((ExceptionTable)var1).getExceptionIndexTable();
               this.printWriter.print("<UL>");

               for (int var27 : var9) {
                  this.printWriter
                     .print("<LI><A HREF=\"" + this.className + "_cp.html#cp" + var27 + "\" TARGET=\"ConstantPool\">Exception class index(" + var27 + ")</A>\n");
               }

               this.printWriter.print("</UL>\n");
               break;
            case 4:
               LineNumber[] var10 = ((LineNumberTable)var1).getLineNumberTable();
               this.printWriter.print("<P>");

               for (int var22 = 0; var22 < var10.length; var22++) {
                  this.printWriter.print("(" + var10[var22].getStartPC() + ",&nbsp;" + var10[var22].getLineNumber() + ")");
                  if (var22 < var10.length - 1) {
                     this.printWriter.print(", ");
                  }
               }
               break;
            case 5:
               this.printWriter.print("<UL>");
               ((LocalVariableTable)var1)
                  .forEach(
                     var2x -> {
                        int var3x = var2x.getSignatureIndex();
                        String var4x = this.constantPool.getConstantUtf8(var3x).getBytes();
                        var4x = Utility.signatureToString(var4x, false);
                        int var5x = var2x.getStartPC();
                        int var6x = var5x + var2x.getLength();
                        this.printWriter
                           .println(
                              "<LI>"
                                 + Class2HTML.referenceType(var4x)
                                 + "&nbsp;<B>"
                                 + var2x.getName()
                                 + "</B> in slot %"
                                 + var2x.getIndex()
                                 + "<BR>Valid from lines <A HREF=\""
                                 + this.className
                                 + "_code.html#code"
                                 + var3
                                 + "@"
                                 + var5x
                                 + "\" TARGET=Code>"
                                 + var5x
                                 + "</A> to <A HREF=\""
                                 + this.className
                                 + "_code.html#code"
                                 + var3
                                 + "@"
                                 + var6x
                                 + "\" TARGET=Code>"
                                 + var6x
                                 + "</A></LI>"
                           );
                     }
                  );
               this.printWriter.print("</UL>\n");
               break;
            case 6:
               this.printWriter.print("<UL>");

               for (InnerClass var14 : ((InnerClasses)var1).getInnerClasses()) {
                  int var5 = var14.getInnerNameIndex();
                  String var15;
                  if (var5 > 0) {
                     var15 = this.constantPool.getConstantUtf8(var5).getBytes();
                  } else {
                     var15 = "&lt;anonymous&gt;";
                  }

                  String var16 = Utility.accessToString(var14.getInnerAccessFlags());
                  this.printWriter
                     .print(
                        "<LI><FONT COLOR=\"#FF0000\">"
                           + var16
                           + "</FONT> "
                           + this.constantHtml.referenceConstant(var14.getInnerClassIndex())
                           + " in&nbsp;class "
                           + this.constantHtml.referenceConstant(var14.getOuterClassIndex())
                           + " named "
                           + var15
                           + "</LI>\n"
                     );
               }

               this.printWriter.print("</UL>\n");
               break;
            default:
               this.printWriter.print("<P>" + var1);
         }

         this.printWriter.println("</TD></TR>");
         this.printWriter.flush();
      }
   }
}
