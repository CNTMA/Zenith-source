package org.apache.bcel.util;

import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import org.apache.bcel.classfile.Attribute;
import org.apache.bcel.classfile.Code;
import org.apache.bcel.classfile.ExceptionTable;
import org.apache.bcel.classfile.Field;
import org.apache.bcel.classfile.Method;
import org.apache.bcel.classfile.Utility;

final class MethodHTML {
   private final String className;
   private final PrintWriter printWriter;
   private final ConstantHTML constantHtml;
   private final AttributeHTML attributeHtml;

   MethodHTML(String var1, String var2, Method[] var3, Field[] var4, ConstantHTML var5, AttributeHTML var6, Charset var7) throws FileNotFoundException, UnsupportedEncodingException {
      this.className = var2;
      this.attributeHtml = var6;
      this.constantHtml = var5;

      try (PrintWriter var8 = new PrintWriter(var1 + var2 + "_methods.html", var7.name())) {
         this.printWriter = var8;
         this.printWriter.print("<HTML><head><meta charset=\"");
         this.printWriter.print(var7.name());
         this.printWriter.println("\"></head>");
         this.printWriter.println("<BODY BGCOLOR=\"#C0C0C0\"><TABLE BORDER=0>");
         this.printWriter.println("<TR><TH ALIGN=LEFT>Access&nbsp;flags</TH><TH ALIGN=LEFT>Type</TH><TH ALIGN=LEFT>Field&nbsp;name</TH></TR>");

         for (Field var13 : var4) {
            this.writeField(var13);
         }

         this.printWriter.println("</TABLE>");
         this.printWriter
            .println(
               "<TABLE BORDER=0><TR><TH ALIGN=LEFT>Access&nbsp;flags</TH><TH ALIGN=LEFT>Return&nbsp;type</TH><TH ALIGN=LEFT>Method&nbsp;name</TH><TH ALIGN=LEFT>Arguments</TH></TR>"
            );

         for (int var23 = 0; var23 < var3.length; var23++) {
            this.writeMethod(var3[var23], var23);
         }

         this.printWriter.println("</TABLE></BODY></HTML>");
      }
   }

   private void writeField(Field var1) {
      String var2 = Utility.signatureToString(var1.getSignature());
      String var3 = var1.getName();
      String var4 = Utility.accessToString(var1.getAccessFlags());
      var4 = Utility.replace(var4, " ", "&nbsp;");
      this.printWriter
         .print(
            "<TR><TD><FONT COLOR=\"#FF0000\">"
               + var4
               + "</FONT></TD>\n<TD>"
               + Class2HTML.referenceType(var2)
               + "</TD><TD><A NAME=\"field"
               + var3
               + "\">"
               + var3
               + "</A></TD>"
         );
      Attribute[] var5 = var1.getAttributes();

      for (int var6 = 0; var6 < var5.length; var6++) {
         this.attributeHtml.writeAttribute(var5[var6], var3 + "@" + var6);
      }

      for (int var9 = 0; var9 < var5.length; var9++) {
         if (var5[var9].getTag() == 1) {
            String var7 = var5[var9].toString();
            this.printWriter
               .print("<TD>= <A HREF=\"" + this.className + "_attributes.html#" + var3 + "@" + var9 + "\" TARGET=\"Attributes\">" + var7 + "</TD>\n");
            break;
         }
      }

      this.printWriter.println("</TR>");
   }

   private void writeMethod(Method var1, int var2) {
      String var3 = var1.getSignature();
      String[] var4 = Utility.methodSignatureArgumentTypes(var3, false);
      String var5 = Utility.methodSignatureReturnType(var3, false);
      String var6 = var1.getName();
      String var8 = Utility.accessToString(var1.getAccessFlags());
      Attribute[] var9 = var1.getAttributes();
      var8 = Utility.replace(var8, " ", "&nbsp;");
      String var7 = Class2HTML.toHTML(var6);
      this.printWriter.print("<TR VALIGN=TOP><TD><FONT COLOR=\"#FF0000\"><A NAME=method" + var2 + ">" + var8 + "</A></FONT></TD>");
      this.printWriter
         .print(
            "<TD>"
               + Class2HTML.referenceType(var5)
               + "</TD><TD><A HREF="
               + this.className
               + "_code.html#method"
               + var2
               + " TARGET=Code>"
               + var7
               + "</A></TD>\n<TD>("
         );

      for (int var10 = 0; var10 < var4.length; var10++) {
         this.printWriter.print(Class2HTML.referenceType(var4[var10]));
         if (var10 < var4.length - 1) {
            this.printWriter.print(", ");
         }
      }

      this.printWriter.print(")</TD></TR>");

      for (int var15 = 0; var15 < var9.length; var15++) {
         this.attributeHtml.writeAttribute(var9[var15], "method" + var2 + "@" + var15, var2);
         byte var11 = var9[var15].getTag();
         if (var11 != 3) {
            if (var11 == 2) {
               Attribute[] var16 = ((Code)var9[var15]).getAttributes();

               for (int var17 = 0; var17 < var16.length; var17++) {
                  this.attributeHtml.writeAttribute(var16[var17], "method" + var2 + "@" + var15 + "@" + var17, var2);
               }
            }
         } else {
            this.printWriter.print("<TR VALIGN=TOP><TD COLSPAN=2></TD><TH ALIGN=LEFT>throws</TH><TD>");
            int[] var12 = ((ExceptionTable)var9[var15]).getExceptionIndexTable();

            for (int var13 = 0; var13 < var12.length; var13++) {
               this.printWriter.print(this.constantHtml.referenceConstant(var12[var13]));
               if (var13 < var12.length - 1) {
                  this.printWriter.print(", ");
               }
            }

            this.printWriter.println("</TD></TR>");
         }
      }
   }
}
