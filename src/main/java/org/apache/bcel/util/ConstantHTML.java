package org.apache.bcel.util;

import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import org.apache.bcel.Const;
import org.apache.bcel.classfile.Constant;
import org.apache.bcel.classfile.ConstantClass;
import org.apache.bcel.classfile.ConstantFieldref;
import org.apache.bcel.classfile.ConstantInterfaceMethodref;
import org.apache.bcel.classfile.ConstantMethodref;
import org.apache.bcel.classfile.ConstantNameAndType;
import org.apache.bcel.classfile.ConstantPool;
import org.apache.bcel.classfile.ConstantString;
import org.apache.bcel.classfile.Method;
import org.apache.bcel.classfile.Utility;

final class ConstantHTML {
   private final String className;
   private final String classPackage;
   private final ConstantPool constantPool;
   private final PrintWriter printWriter;
   private final String[] constantRef;
   private final Constant[] constants;
   private final Method[] methods;

   ConstantHTML(String var1, String var2, String var3, Method[] var4, ConstantPool var5, Charset var6) throws FileNotFoundException, UnsupportedEncodingException {
      this.className = var2;
      this.classPackage = var3;
      this.constantPool = var5;
      this.methods = var4;
      this.constants = var5.getConstantPool();

      try (PrintWriter var7 = new PrintWriter(var1 + var2 + "_cp.html", var6.name())) {
         this.printWriter = var7;
         this.constantRef = new String[this.constants.length];
         this.constantRef[0] = "&lt;unknown&gt;";
         this.printWriter.print("<HTML><head><meta charset=\"");
         this.printWriter.print(var6.name());
         this.printWriter.println("\"></head>");
         this.printWriter.println("<BODY BGCOLOR=\"#C0C0C0\"><TABLE BORDER=0>");

         for (int var9 = 1; var9 < this.constants.length; var9++) {
            if (var9 % 2 == 0) {
               this.printWriter.print("<TR BGCOLOR=\"#C0C0C0\"><TD>");
            } else {
               this.printWriter.print("<TR BGCOLOR=\"#A0A0A0\"><TD>");
            }

            if (this.constants[var9] != null) {
               this.writeConstant(var9);
            }

            this.printWriter.print("</TD></TR>\n");
         }

         this.printWriter.println("</TABLE></BODY></HTML>");
      }
   }

   private int getMethodNumber(String var1) {
      for (int var2 = 0; var2 < this.methods.length; var2++) {
         String var3 = this.methods[var2].getName() + this.methods[var2].getSignature();
         if (var3.equals(var1)) {
            return var2;
         }
      }

      return -1;
   }

   String referenceConstant(int var1) {
      return this.constantRef[var1];
   }

   private void writeConstant(int var1) {
      byte var2 = this.constants[var1].getTag();
      this.printWriter.println("<H4> <A NAME=cp" + var1 + ">" + var1 + "</A> " + Const.getConstantName(var2) + "</H4>");
      switch (var2) {
         case 7:
            ConstantClass var21 = this.constantPool.getConstant(var1, (byte)7, ConstantClass.class);
            int var32 = var21.getNameIndex();
            String var22 = this.constantPool.constantToString(var1, var2);
            String var23 = Utility.compactClassName(var22);
            var23 = Utility.compactClassName(var23, this.classPackage + ".", true);
            String var34 = "<A HREF=\"" + var22 + ".html\" TARGET=_top>" + var23 + "</A>";
            this.constantRef[var1] = "<A HREF=\"" + this.className + "_cp.html#cp" + var1 + "\" TARGET=ConstantPool>" + var23 + "</A>";
            this.printWriter.println("<P><TT>" + var34 + "</TT><UL><LI><A HREF=\"#cp" + var32 + "\">Name index(" + var32 + ")</A></UL>\n");
            break;
         case 8:
            ConstantString var24 = this.constantPool.getConstant(var1, (byte)8, ConstantString.class);
            int var31 = var24.getStringIndex();
            String var25 = Class2HTML.toHTML(this.constantPool.constantToString(var1, var2));
            this.printWriter.println("<P><TT>" + var25 + "</TT><UL><LI><A HREF=\"#cp" + var31 + "\">Name index(" + var31 + ")</A></UL>\n");
            break;
         case 9:
            ConstantFieldref var17 = this.constantPool.getConstant(var1, (byte)9, ConstantFieldref.class);
            int var28 = var17.getClassIndex();
            int var30 = var17.getNameAndTypeIndex();
            String var18 = this.constantPool.constantToString(var28, (byte)7);
            String var19 = Utility.compactClassName(var18);
            var19 = Utility.compactClassName(var19, this.classPackage + ".", true);
            String var20 = this.constantPool.constantToString(var30, (byte)12);
            String var33;
            if (var18.equals(this.className)) {
               var33 = "<A HREF=\"" + var18 + "_methods.html#field" + var20 + "\" TARGET=Methods>" + var20 + "</A>";
            } else {
               var33 = "<A HREF=\"" + var18 + ".html\" TARGET=_top>" + var19 + "</A>." + var20 + "\n";
            }

            this.constantRef[var1] = "<A HREF=\""
               + this.className
               + "_cp.html#cp"
               + var28
               + "\" TARGET=Constants>"
               + var19
               + "</A>.<A HREF=\""
               + this.className
               + "_cp.html#cp"
               + var1
               + "\" TARGET=ConstantPool>"
               + var20
               + "</A>";
            this.printWriter
               .println(
                  "<P><TT>"
                     + var33
                     + "</TT><BR>\n<UL><LI><A HREF=\"#cp"
                     + var28
                     + "\">Class("
                     + var28
                     + ")</A><BR>\n<LI><A HREF=\"#cp"
                     + var30
                     + "\">NameAndType("
                     + var30
                     + ")</A></UL>"
               );
            break;
         case 10:
         case 11:
            int var3;
            int var29;
            if (var2 == 10) {
               ConstantMethodref var6 = this.constantPool.getConstant(var1, (byte)10, ConstantMethodref.class);
               var3 = var6.getClassIndex();
               var29 = var6.getNameAndTypeIndex();
            } else {
               ConstantInterfaceMethodref var35 = this.constantPool.getConstant(var1, (byte)11, ConstantInterfaceMethodref.class);
               var3 = var35.getClassIndex();
               var29 = var35.getNameAndTypeIndex();
            }

            String var36 = this.constantPool.constantToString(var29, (byte)12);
            String var7 = Class2HTML.toHTML(var36);
            String var8 = this.constantPool.constantToString(var3, (byte)7);
            String var9 = Utility.compactClassName(var8);
            var9 = Utility.compactClassName(var9, this.classPackage + ".", true);
            ConstantNameAndType var10 = this.constantPool.getConstant(var29, (byte)12, ConstantNameAndType.class);
            String var11 = this.constantPool.constantToString(var10.getSignatureIndex(), (byte)1);
            String[] var12 = Utility.methodSignatureArgumentTypes(var11, false);
            String var13 = Utility.methodSignatureReturnType(var11, false);
            String var14 = Class2HTML.referenceType(var13);
            StringBuilder var15 = new StringBuilder("(");

            for (int var16 = 0; var16 < var12.length; var16++) {
               var15.append(Class2HTML.referenceType(var12[var16]));
               if (var16 < var12.length - 1) {
                  var15.append(",&nbsp;");
               }
            }

            var15.append(")");
            String var38 = var15.toString();
            String var5;
            if (var8.equals(this.className)) {
               var5 = "<A HREF=\"" + this.className + "_code.html#method" + this.getMethodNumber(var36 + var11) + "\" TARGET=Code>" + var7 + "</A>";
            } else {
               var5 = "<A HREF=\"" + var8 + ".html\" TARGET=_top>" + var9 + "</A>." + var7;
            }

            this.constantRef[var1] = var14
               + "&nbsp;<A HREF=\""
               + this.className
               + "_cp.html#cp"
               + var3
               + "\" TARGET=Constants>"
               + var9
               + "</A>.<A HREF=\""
               + this.className
               + "_cp.html#cp"
               + var1
               + "\" TARGET=ConstantPool>"
               + var7
               + "</A>&nbsp;"
               + var38;
            this.printWriter
               .println(
                  "<P><TT>"
                     + var14
                     + "&nbsp;"
                     + var5
                     + var38
                     + "&nbsp;</TT>\n<UL><LI><A HREF=\"#cp"
                     + var3
                     + "\">Class index("
                     + var3
                     + ")</A>\n<LI><A HREF=\"#cp"
                     + var29
                     + "\">NameAndType index("
                     + var29
                     + ")</A></UL>"
               );
            break;
         case 12:
            ConstantNameAndType var26 = this.constantPool.getConstant(var1, (byte)12, ConstantNameAndType.class);
            int var4 = var26.getNameIndex();
            int var27 = var26.getSignatureIndex();
            this.printWriter
               .println(
                  "<P><TT>"
                     + Class2HTML.toHTML(this.constantPool.constantToString(var1, var2))
                     + "</TT><UL><LI><A HREF=\"#cp"
                     + var4
                     + "\">Name index("
                     + var4
                     + ")</A>\n<LI><A HREF=\"#cp"
                     + var27
                     + "\">Signature index("
                     + var27
                     + ")</A></UL>\n"
               );
            break;
         default:
            this.printWriter.println("<P><TT>" + Class2HTML.toHTML(this.constantPool.constantToString(var1, var2)) + "</TT>\n");
      }
   }
}
